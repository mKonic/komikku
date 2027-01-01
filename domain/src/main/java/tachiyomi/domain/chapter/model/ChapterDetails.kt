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
    /** [volume] without what doesn't tell volumes apart, e.g. 02 and 2.0 are both 2, or `null` when it isn't known. */
    val knownVolume: String?
        get() = volume?.takeIf { it != UNKNOWN_VOLUME }?.let { volume ->
            val whole = volume.substringBefore('.').trimStart('0').ifEmpty { "0" }
            val decimals = volume.substringAfter('.', "").trimEnd('0')
            if (decimals.isEmpty()) whole else "$whole.$decimals"
        }

    companion object {
        /** tachiyomix's "unknown, the app may work it out", as opposed to `null` for a chapter not in a volume. */
        const val UNKNOWN_VOLUME = "nan"
    }
}
