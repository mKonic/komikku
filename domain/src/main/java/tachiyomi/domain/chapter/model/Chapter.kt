package tachiyomi.domain.chapter.model

import kotlinx.serialization.json.JsonObject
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

    /**
     * Whether this and [other] are the same chapter, e.g. from two scanlators. Numbers may start over in each volume, so
     * the volumes have to match too when both are known.
     */
    fun isDuplicateOf(other: Chapter): Boolean {
        if (!isRecognizedNumber || chapterNumber != other.chapterNumber) return false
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
