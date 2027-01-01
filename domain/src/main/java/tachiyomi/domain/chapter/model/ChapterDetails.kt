package tachiyomi.domain.chapter.model

import mihon.core.common.MangaOrdinal

/**
 * What a tachiyomix 1.7 source tells about a chapter beyond its name and number. Grouped so the chapter's other
 * fields and their many constructors stay as they were.
 */
data class ChapterDetails(
    /** The chapter number as written, only when it isn't what the chapter's decimal number says, e.g. 1.10 or 19a. */
    val number: String? = null,
    val volume: String? = null,
    val language: String? = null,
    val contentAccess: ContentAccess = ContentAccess.Open,
    val note: String? = null,
    val thumbnail: ChapterThumbnail? = null,
    val stats: ChapterStats = ChapterStats(),
    val hasMusic: Boolean = false,
) {
    val knownVolume: MangaOrdinal?
        get() = volume?.let(MangaOrdinal::parse)?.takeIf { it.isKnown }

    companion object {
        /** tachiyomix's "unknown, the app may work it out", as opposed to `null` for a chapter not in a volume. */
        const val UNKNOWN_VOLUME = "nan"
    }
}
