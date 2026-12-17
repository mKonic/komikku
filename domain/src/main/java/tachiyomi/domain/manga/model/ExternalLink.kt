package tachiyomi.domain.manga.model

import kotlinx.serialization.Serializable
import java.io.Serializable as JavaSerializable

@Serializable
data class ExternalLink(val label: String, val url: String, val language: String? = null) : JavaSerializable
