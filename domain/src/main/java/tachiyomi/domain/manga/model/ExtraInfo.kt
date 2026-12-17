package tachiyomi.domain.manga.model

import kotlinx.serialization.Serializable
import java.io.Serializable as JavaSerializable

@Serializable
data class ExtraInfo(val label: String, val value: String) : JavaSerializable
