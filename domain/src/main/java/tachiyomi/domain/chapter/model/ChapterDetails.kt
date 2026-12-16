package tachiyomi.domain.chapter.model

/**
 * What a tachiyomix 1.7 source tells about a chapter beyond its name and number. Grouped so the chapter's other
 * fields and their many constructors stay as they were.
 */
data class ChapterDetails(
    val volume: String? = null,
    val language: String? = null,
    val contentAccess: ContentAccess = ContentAccess.Open,
    val note: String? = null,
    val thumbnail: ChapterThumbnail? = null,
    val stats: ChapterStats = ChapterStats(),
    val hasMusic: Boolean = false,
) {
    companion object {
        /** tachiyomix's "unknown, the app may work it out", as opposed to `null` for a chapter not in a volume. */
        const val UNKNOWN_VOLUME = "nan"
    }
}
