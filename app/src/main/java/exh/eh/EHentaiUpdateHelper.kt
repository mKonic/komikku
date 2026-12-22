package exh.eh

import android.content.Context
import eu.kanade.domain.manga.interactor.UpdateManga
import exh.metadata.metadata.EHentaiSearchMetadata
import kotlinx.serialization.json.JsonObject
import mihon.core.common.extensions.EMPTY
import tachiyomi.domain.category.interactor.GetCategories
import tachiyomi.domain.category.interactor.SetMangaCategories
import tachiyomi.domain.chapter.interactor.GetChapterByUrl
import tachiyomi.domain.chapter.interactor.GetChaptersByMangaId
import tachiyomi.domain.chapter.model.Chapter
import tachiyomi.domain.chapter.model.ChapterUpdate
import tachiyomi.domain.chapter.repository.ChapterRepository
import tachiyomi.domain.history.interactor.GetHistory
import tachiyomi.domain.history.interactor.RemoveHistory
import tachiyomi.domain.history.interactor.UpsertHistory
import tachiyomi.domain.history.model.History
import tachiyomi.domain.history.model.HistoryUpdate
import tachiyomi.domain.manga.interactor.GetManga
import tachiyomi.domain.manga.interactor.InsertFavoriteEntryAlternative
import tachiyomi.domain.manga.model.FavoriteEntryAlternative
import tachiyomi.domain.manga.model.Manga
import tachiyomi.domain.manga.model.MangaUpdate
import uy.kohesive.injekt.injectLazy
import java.io.File

data class ChapterChain(val manga: Manga, val chapters: List<Chapter>)

class EHentaiUpdateHelper(context: Context) {
    val parentLookupTable by lazy {
        MemAutoFlushingLookupTable(
            File(context.filesDir, "exh-plt.maftable"),
            GalleryEntry.Serializer(),
        )
    }
    private val getChapterByUrl: GetChapterByUrl by injectLazy()
    private val getChaptersByMangaId: GetChaptersByMangaId by injectLazy()
    private val getManga: GetManga by injectLazy()
    private val updateManga: UpdateManga by injectLazy()
    private val setMangaCategories: SetMangaCategories by injectLazy()
    private val getCategories: GetCategories by injectLazy()
    private val chapterRepository: ChapterRepository by injectLazy()
    private val upsertHistory: UpsertHistory by injectLazy()
    private val removeHistory: RemoveHistory by injectLazy()
    private val getHistory: GetHistory by injectLazy()
    private val insertFavoriteEntryAlternative: InsertFavoriteEntryAlternative by injectLazy()

    /**
     * @param chapters Cannot be an empty list!
     *
     * @return Triple<Accepted, Discarded, AddedChapters>
     */
    suspend fun findAcceptedRootAndDiscardOthers(
        sourceId: Long,
        chapters: List<Chapter>,
    ): Triple<ChapterChain, List<ChapterChain>, List<Chapter>> {
        // Find other chains
        val chains = chapters
            .flatMap { chapter ->
                getChapterByUrl.await(chapter.url).map { it.mangaId }
            }
            .distinct()
            .mapNotNull { mangaId ->
                val manga = getManga.await(mangaId)?.takeIf { it.source == sourceId } ?: return@mapNotNull null
                ChapterChain(manga, getChaptersByMangaId.await(mangaId))
            }

        // Accept oldest chain
        val accepted = chains.minBy { it.manga.id }

        val toDiscard = chains.filter { it.manga.favorite && it.manga.id != accepted.manga.id }
        if (toDiscard.isEmpty()) return Triple(accepted, emptyList(), emptyList())

        val mangaUpdates = mutableListOf<MangaUpdate>()
        val chainsAsChapters = chains.flatMap { it.chapters }
        val chainsAsHistory = chains.flatMap { getHistory.await(it.manga.id) }
        val (chapterUpdates, newChapters) = mergeGalleryChapters(
            accepted,
            toDiscard,
            chainsAsChapters.maxOfOrNull { it.lastPageRead } ?: 0L,
        )

        toDiscard.forEach {
            mangaUpdates += MangaUpdate(
                id = it.manga.id,
                favorite = false,
                dateAdded = 0,
            )
        }
        if (!accepted.manga.favorite) {
            mangaUpdates += MangaUpdate(
                id = accepted.manga.id,
                favorite = true,
                dateAdded = System.currentTimeMillis(),
            )
        }

        val newAccepted = ChapterChain(accepted.manga, newChapters)
        val rootsToMutate = toDiscard + newAccepted

        // Apply changes to all manga
        updateManga.awaitAll(mangaUpdates)
        // Insert new chapters for accepted manga
        chapterRepository.updateAll(chapterUpdates)
        chapterRepository.addAll(newChapters)

        val (newHistory, deleteHistory) = getHistory(
            getChaptersByMangaId.await(accepted.manga.id),
            chainsAsChapters,
            chainsAsHistory,
        )

        // Delete the duplicate history first
        // KMK -->
        removeHistory.await(deleteHistory)
        // KMK <--

        // Insert new history
        upsertHistory.awaitAll(newHistory)

        // Update favorites entry database
        val favoriteEntryUpdate = getFavoriteEntryAlternative(accepted, toDiscard)
        if (favoriteEntryUpdate != null) {
            insertFavoriteEntryAlternative.await(favoriteEntryUpdate)
        }

        // Copy categories from all chains to accepted manga

        val newCategories = rootsToMutate.flatMap { chapterChain ->
            getCategories.await(chapterChain.manga.id).map { it.id }
        }.distinct()
        rootsToMutate.forEach {
            setMangaCategories.await(it.manga.id, newCategories)
        }

        return Triple(newAccepted, toDiscard, newChapters)
    }

    private fun getFavoriteEntryAlternative(
        accepted: ChapterChain,
        toDiscard: List<ChapterChain>,
    ): FavoriteEntryAlternative? {
        val favorite = toDiscard.find { it.manga.favorite } ?: return null

        val gid = EHentaiSearchMetadata.galleryId(accepted.manga.url)
        val token = EHentaiSearchMetadata.galleryToken(accepted.manga.url)

        return FavoriteEntryAlternative(
            otherGid = gid,
            otherToken = token,
            gid = EHentaiSearchMetadata.galleryId(favorite.manga.url),
            token = EHentaiSearchMetadata.galleryToken(favorite.manga.url),
        )
    }

    private fun getHistory(
        currentChapters: List<Chapter>,
        chainsAsChapters: List<Chapter>,
        chainsAsHistory: List<History>,
    ): Pair<List<HistoryUpdate>, List<Long>> {
        val urlByChapterId = chainsAsChapters.associate { it.id to it.url }
        val history = chainsAsHistory.groupBy { urlByChapterId[it.chapterId] }
        val newHistory = currentChapters.mapNotNull { chapter ->
            val newHistory = history[chapter.url]
                ?.maxByOrNull {
                    it.readAt?.time ?: 0
                }
                ?.takeIf { it.chapterId != chapter.id && it.readAt != null }
            if (newHistory != null) {
                HistoryUpdate(chapter.id, newHistory.readAt!!, newHistory.readDuration)
            } else {
                null
            }
        }
        val currentChapterIds = currentChapters.mapTo(mutableSetOf()) { it.id }
        val historyToDelete = chainsAsHistory.filterNot { it.chapterId in currentChapterIds }
            .map { it.id }
        return newHistory to historyToDelete
    }
}

/** Merge every version of a gallery once, including changes to an existing chapter's progress. */
internal fun mergeGalleryChapters(
    accepted: ChapterChain,
    toDiscard: List<ChapterChain>,
    furthestPage: Long,
): Pair<List<ChapterUpdate>, List<Chapter>> {
    val original = accepted.chapters.associateBy { it.url }
    val byUrl = original.toMutableMap()
    for (chain in toDiscard) {
        for (chapter in chain.chapters) {
            val existing = byUrl[chapter.url]
            val progress = maxOf(existing?.lastPageRead ?: 0L, chapter.lastPageRead)
            val base = existing ?: chapter.copy(
                id = -1,
                mangaId = accepted.manga.id,
                scanlator = null,
                lastModifiedAt = 0,
                version = 0,
                memo = JsonObject.EMPTY,
            )
            byUrl[chapter.url] = base.copy(
                read = base.read || chapter.read,
                bookmark = base.bookmark || chapter.bookmark,
                lastPageRead = if (progress > 0) progress else furthestPage,
            )
        }
    }
    val chapters = byUrl.values.sortedBy { it.dateUpload }
    val updates = mutableListOf<ChapterUpdate>()
    val added = mutableListOf<Chapter>()
    chapters.forEachIndexed { index, chapter ->
        val name = "v${index + 1}: " + chapter.name.substringAfter(" ")
        val number = index + 1.0
        val order = chapters.lastIndex - index.toLong()
        val old = original[chapter.url]
        if (old == null) {
            added += chapter.copy(name = name, chapterNumber = number, sourceOrder = order)
        } else {
            updates += ChapterUpdate(
                id = old.id,
                name = name.takeUnless { it == old.name },
                chapterNumber = number.takeUnless { it == old.chapterNumber },
                sourceOrder = order.takeUnless { it == old.sourceOrder },
                read = chapter.read.takeUnless { it == old.read },
                bookmark = chapter.bookmark.takeUnless { it == old.bookmark },
                lastPageRead = chapter.lastPageRead.takeUnless { it == old.lastPageRead },
            )
        }
    }
    return updates to added
}

data class GalleryEntry(val gId: String, val gToken: String) {
    class Serializer : MemAutoFlushingLookupTable.EntrySerializer<GalleryEntry> {
        /**
         * Serialize an entry as a String.
         */
        override fun write(entry: GalleryEntry) = with(entry) { "$gId:$gToken" }

        /**
         * Read an entry from a String.
         */
        override fun read(string: String): GalleryEntry {
            val colonIndex = string.indexOf(':')
            return GalleryEntry(
                string.substring(0, colonIndex),
                string.substring(colonIndex + 1, string.length),
            )
        }
    }
}
