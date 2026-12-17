package tachiyomi.domain.manga.model

import kotlinx.serialization.Serializable
import java.io.Serializable as JavaSerializable

/** [score] is from 0 to 100. */
@Serializable
data class MangaRating(val score: Int, val votes: Int? = null) : JavaSerializable
