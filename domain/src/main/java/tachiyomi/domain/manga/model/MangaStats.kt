package tachiyomi.domain.manga.model

import kotlinx.serialization.Serializable
import java.io.Serializable as JavaSerializable

@Serializable
data class MangaStats(val views: Long? = null, val likes: Long? = null, val followers: Long? = null) : JavaSerializable
