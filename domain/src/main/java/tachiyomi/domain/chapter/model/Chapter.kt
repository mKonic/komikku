package tachiyomi.domain.chapter.model

import kotlinx.serialization.json.JsonObject
import mihon.core.common.MangaOrdinal
import mihon.core.common.extensions.EMPTY

data class Chapter(
    val id: Long,
    val mangaId: Long,
    val read: Boolean,
    val bookmark: Boolean,
    val lastPageRead: Long,
    val dateFetch: Long,
    val sourceOrder: Long,
    val url: String,
    val name: String,
    val dateUpload: Long,
    val chapterNumber: Double,
    val scanlator: String?,
    val lastModifiedAt: Long,
    val version: Long,
    val memo: JsonObject,
    val details: ChapterDetails = ChapterDetails(),
) {
    val isRecognizedNumber: Boolean
        get() = chapterNumber >= 0f

    /** The chapter number that tells 1.10 from 1.1, or `null` when it isn't recognized. */
    val ordinal: MangaOrdinal? by lazy(LazyThreadSafetyMode.NONE) {
        if (isRecognizedNumber) details.number?.let(MangaOrdinal::parse) ?: MangaOrdinal.of(chapterNumber) else null
    }

    /** Returns a copy with [number], which the source may have left out on purpose ([UNNUMBERED]). */
    fun withNumber(number: MangaOrdinal?): Chapter = copy(
        chapterNumber = number?.value ?: chapterNumber.takeIf { it == UNNUMBERED } ?: -1.0,
        details = details.copy(number = number.exactText()),
    )

    /**
     * Whether this and [other] are the same chapter, e.g. from two scanlators. Numbers may start over in each volume, so
     * the volumes have to match too when both are known.
     */
    fun isDuplicateOf(other: Chapter): Boolean {
        if (ordinal == null || ordinal != other.ordinal) return false
        val volume = details.knownVolume ?: return true
        val otherVolume = other.details.knownVolume ?: return true
        return volume == otherVolume
    }

    fun copyFrom(other: Chapter): Chapter {
        return copy(
            name = other.name,
            url = other.url,
            dateUpload = other.dateUpload,
            chapterNumber = other.chapterNumber,
            scanlator = other.scanlator?.ifBlank { null },
            details = other.details,
        )
    }

    companion object {
        /** What some sources give as the number of a chapter that has none. */
        const val UNNUMBERED = -2.0

        /** Chapters without a number first. The volume only settles ties, since not every source gives it. */
        val numberOrder: Comparator<Chapter> = compareBy(Chapter::ordinal).thenBy(nullsLast()) { it.details.knownVolume }

        fun create() = Chapter(
            id = -1,
            mangaId = -1,
            read = false,
            bookmark = false,
            lastPageRead = 0,
            dateFetch = 0,
            sourceOrder = 0,
            url = "",
            name = "",
            dateUpload = -1,
            chapterNumber = -1.0,
            scanlator = null,
            lastModifiedAt = 0,
            version = 1,
            memo = JsonObject.EMPTY,
        )
    }
}

/** The text of a number that its decimal [MangaOrdinal.value] doesn't give back. */
fun MangaOrdinal?.exactText(): String? = this?.takeIf { it.isKnown && it != MangaOrdinal.of(it.value) }?.toString()
