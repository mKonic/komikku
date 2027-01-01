package mihon.domain.chapter.model

import eu.kanade.tachiyomi.source.model.SChapter
import mihon.core.common.MangaOrdinal
import tachiyomi.domain.chapter.model.ChapterDetails
import tachiyomi.domain.chapter.model.ChapterStats
import tachiyomi.domain.chapter.model.ChapterThumbnail
import tachiyomi.domain.chapter.model.ContentAccess
import tachiyomi.domain.chapter.model.exactText

/**
 * What a tachiyomix 1.7 source said about the chapter beyond its name and number; defaults for an older source. A
 * volume of [ChapterDetails.UNKNOWN_VOLUME] is left for chapter recognition to work out.
 */
fun SChapter.toChapterDetails(): ChapterDetails = ChapterDetails(
    number = number?.trim()?.let(MangaOrdinal::parse).exactText(),
    volume = volume?.trim()?.let { text ->
        if (text == ChapterDetails.UNKNOWN_VOLUME) text else MangaOrdinal.parse(text).takeIf { it.isKnown }?.toString()
    },
    language = language?.trim()?.ifEmpty { null }?.lowercase(),
    contentAccess = when (val access = contentAccess) {
        SChapter.ContentAccess.Open -> ContentAccess.Open
        SChapter.ContentAccess.Unlocked -> ContentAccess.Unlocked
        SChapter.ContentAccess.Locked -> ContentAccess.Locked
        is SChapter.ContentAccess.Scheduled -> ContentAccess.Scheduled(access.unlockAt)
    },
    note = note?.trim()?.ifEmpty { null },
    thumbnail = thumbnail?.let { ChapterThumbnail.of(it.url, it.aspectRatio) },
    stats = ChapterStats(stats.views, stats.likes),
    hasMusic = hasMusic,
)

/** Gives [this] the [details], so a chapter passed back through a source keeps them. */
fun SChapter.setDetails(details: ChapterDetails) {
    details.number?.let { number = it }
    volume = details.volume
    language = details.language
    contentAccess = when (val access = details.contentAccess) {
        ContentAccess.Open -> SChapter.ContentAccess.Open
        ContentAccess.Unlocked -> SChapter.ContentAccess.Unlocked
        ContentAccess.Locked -> SChapter.ContentAccess.Locked
        is ContentAccess.Scheduled -> SChapter.ContentAccess.Scheduled(access.unlockAt)
    }
    note = details.note
    thumbnail = details.thumbnail?.let { SChapter.Thumbnail(it.url, it.aspectRatio) }
    stats = SChapter.Stats(details.stats.views, details.stats.likes)
    hasMusic = details.hasMusic
}
