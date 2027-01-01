package tachiyomi.data.chapter

import kotlinx.serialization.json.JsonObject
import tachiyomi.domain.chapter.model.Chapter
import tachiyomi.domain.chapter.model.ChapterDetails
import tachiyomi.domain.chapter.model.ChapterStats
import tachiyomi.domain.chapter.model.ChapterThumbnail
import tachiyomi.domain.chapter.model.ContentAccess
import kotlin.time.Instant

object ChapterMapper {
    fun mapChapter(
        id: Long,
        mangaId: Long,
        url: String,
        name: String,
        scanlator: String?,
        read: Boolean,
        bookmark: Boolean,
        lastPageRead: Long,
        chapterNumber: Double,
        sourceOrder: Long,
        dateFetch: Long,
        dateUpload: Long,
        lastModifiedAt: Long,
        version: Long,
        @Suppress("UNUSED_PARAMETER")
        isSyncing: Long,
        memo: JsonObject,
        volume: String?,
        language: String?,
        contentAccess: Long,
        unlockAt: Long?,
        note: String?,
        thumbnailUrl: String?,
        thumbnailAspectRatio: Double?,
        views: Long?,
        likes: Long?,
        hasMusic: Boolean,
        number: String?,
    ): Chapter = Chapter(
        id = id,
        mangaId = mangaId,
        read = read,
        bookmark = bookmark,
        lastPageRead = lastPageRead,
        dateFetch = dateFetch,
        sourceOrder = sourceOrder,
        url = url,
        name = name,
        dateUpload = dateUpload,
        chapterNumber = chapterNumber,
        scanlator = scanlator,
        lastModifiedAt = lastModifiedAt,
        version = version,
        memo = memo,
        details = ChapterDetails(
            number = number,
            volume = volume,
            language = language,
            contentAccess = ContentAccess.of(contentAccess.toInt(), unlockAt?.let(Instant::fromEpochMilliseconds)),
            note = note,
            thumbnail = ChapterThumbnail.of(thumbnailUrl, thumbnailAspectRatio ?: 1.0),
            stats = ChapterStats(views, likes),
            hasMusic = hasMusic,
        ),
    )
}

internal val ChapterDetails.unlockAtMillis: Long?
    get() = (contentAccess as? ContentAccess.Scheduled)?.unlockAt?.toEpochMilliseconds()
