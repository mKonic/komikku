package tachiyomi.domain.manga.model

import kotlinx.serialization.Serializable
import java.io.Serializable as JavaSerializable

/**
 * What a tachiyomix 1.7 source tells about an entry beyond its title, authors, description, genres and status. Kept
 * together, as one column, since nothing filters on them in SQL.
 */
@Serializable
data class MangaDetails(
    val altTitles: List<String> = emptyList(),
    val banner: String? = null,
    val language: String? = null,
    val originalLanguage: String? = null,
    val contentRating: ContentRating? = null,
    val rating: MangaRating? = null,
    val readingMode: PreferredReadingMode? = null,
    val externalLinks: List<ExternalLink> = emptyList(),
    val extraInfo: List<ExtraInfo> = emptyList(),
    val trackers: Map<MangaTracker, String> = emptyMap(),
    val stats: MangaStats = MangaStats(),
) : JavaSerializable
