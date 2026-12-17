package mihon.domain.manga.model

import eu.kanade.tachiyomi.source.model.SManga
import tachiyomi.domain.manga.model.ContentRating
import tachiyomi.domain.manga.model.ExternalLink
import tachiyomi.domain.manga.model.ExtraInfo
import tachiyomi.domain.manga.model.Manga
import tachiyomi.domain.manga.model.MangaDetails
import tachiyomi.domain.manga.model.MangaRating
import tachiyomi.domain.manga.model.MangaStats
import tachiyomi.domain.manga.model.MangaTracker
import tachiyomi.domain.manga.model.PreferredReadingMode

fun SManga.toDomainManga(sourceId: Long): Manga {
    return Manga.create().copy(
        url = url,
        // SY -->
        ogTitle = title,
        ogArtist = artist,
        ogAuthor = author,
        ogDescription = description,
        ogGenre = genres.ifEmpty { null },
        ogStatus = status.toLong(),
        ogThumbnailUrl = thumbnail_url,
        // SY <--
        updateStrategy = update_strategy,
        initialized = initialized,
        memo = memo,
        source = sourceId,
        // KMK -->
        details = toMangaDetails(),
        // KMK <--
    )
}

// KMK -->
/** What a tachiyomix 1.7 source tells about the entry beyond the fields every source has. */
fun SManga.toMangaDetails(): MangaDetails = MangaDetails(
    altTitles = altTitles.map { it.trim() }.filter { it.isNotEmpty() && it != title }.distinct(),
    banner = banner?.ifBlank { null },
    language = language?.ifEmpty { null }?.lowercase(),
    originalLanguage = originalLanguage?.ifEmpty { null }?.lowercase(),
    contentRating = contentRating?.toDomain(),
    rating = rating?.toDomain(),
    readingMode = readingMode?.toDomain(),
    externalLinks = externalLinks.toDomain(),
    extraInfo = extraInfo.toDomain(),
    trackers = trackers.toDomain(),
    stats = stats.toDomain(),
)

/** Gives [this] the [details], so an entry passed back to a source keeps them. */
fun SManga.setDetails(details: MangaDetails) {
    altTitles = details.altTitles
    banner = details.banner
    language = details.language
    originalLanguage = details.originalLanguage
    contentRating = details.contentRating?.toSManga()
    rating = details.rating?.toSManga()
    readingMode = details.readingMode?.toSManga()
    externalLinks = details.externalLinks.toSManga()
    extraInfo = details.extraInfo.toSManga()
    trackers = details.trackers.toSManga()
    stats = details.stats.toSManga()
}
// KMK <--

fun SManga.Rating.toDomain(): MangaRating = MangaRating(score.coerceIn(0, 100), votes?.takeIf { it >= 0 })

fun MangaRating.toSManga(): SManga.Rating = SManga.Rating(score, votes)

@JvmName("externalLinksToDomain")
fun List<SManga.ExternalLink>.toDomain(): List<ExternalLink> = filter { it.url.isNotBlank() }
    .map { ExternalLink(it.label, it.url, it.language?.lowercase()) }

@JvmName("externalLinksToSManga")
fun List<ExternalLink>.toSManga(): List<SManga.ExternalLink> = map {
    SManga.ExternalLink(it.label, it.url, it.language)
}

@JvmName("extraInfoToDomain")
fun List<SManga.ExtraInfo>.toDomain(): List<ExtraInfo> = filter { it.label.isNotBlank() && it.value.isNotBlank() }
    .map { ExtraInfo(it.label, it.value) }

@JvmName("extraInfoToSManga")
fun List<ExtraInfo>.toSManga(): List<SManga.ExtraInfo> = map { SManga.ExtraInfo(it.label, it.value) }

fun Map<SManga.Tracker, String>.toDomain(): Map<MangaTracker, String> = filterValues { it.isNotBlank() }
    .mapKeys { (tracker, _) -> tracker.toDomain() }

fun Map<MangaTracker, String>.toSManga(): Map<SManga.Tracker, String> =
    mapKeys { (tracker, _) -> tracker.toSManga() }

fun SManga.Tracker.toDomain(): MangaTracker = when (this) {
    SManga.Tracker.AniList -> MangaTracker.AniList
    SManga.Tracker.Bangumi -> MangaTracker.Bangumi
    SManga.Tracker.Comick -> MangaTracker.Comick
    SManga.Tracker.Hikka -> MangaTracker.Hikka
    SManga.Tracker.Kitsu -> MangaTracker.Kitsu
    SManga.Tracker.MangaBaka -> MangaTracker.MangaBaka
    SManga.Tracker.MangaUpdates -> MangaTracker.MangaUpdates
    SManga.Tracker.MyAnimeList -> MangaTracker.MyAnimeList
    SManga.Tracker.Shikimori -> MangaTracker.Shikimori
    SManga.Tracker.AnimePlanet -> MangaTracker.AnimePlanet
    SManga.Tracker.NovelUpdates -> MangaTracker.NovelUpdates
}

fun MangaTracker.toSManga(): SManga.Tracker = when (this) {
    MangaTracker.AniList -> SManga.Tracker.AniList
    MangaTracker.Bangumi -> SManga.Tracker.Bangumi
    MangaTracker.Comick -> SManga.Tracker.Comick
    MangaTracker.Hikka -> SManga.Tracker.Hikka
    MangaTracker.Kitsu -> SManga.Tracker.Kitsu
    MangaTracker.MangaBaka -> SManga.Tracker.MangaBaka
    MangaTracker.MangaUpdates -> SManga.Tracker.MangaUpdates
    MangaTracker.MyAnimeList -> SManga.Tracker.MyAnimeList
    MangaTracker.Shikimori -> SManga.Tracker.Shikimori
    MangaTracker.AnimePlanet -> SManga.Tracker.AnimePlanet
    MangaTracker.NovelUpdates -> SManga.Tracker.NovelUpdates
}

fun SManga.ContentRating.toDomain(): ContentRating = when (this) {
    SManga.ContentRating.Everyone -> ContentRating.Everyone
    SManga.ContentRating.Teen -> ContentRating.Teen
    SManga.ContentRating.Mature -> ContentRating.Mature
    SManga.ContentRating.Adults -> ContentRating.Adults
}

fun ContentRating.toSManga(): SManga.ContentRating = when (this) {
    ContentRating.Everyone -> SManga.ContentRating.Everyone
    ContentRating.Teen -> SManga.ContentRating.Teen
    ContentRating.Mature -> SManga.ContentRating.Mature
    ContentRating.Adults -> SManga.ContentRating.Adults
}

fun SManga.ReadingMode.toDomain(): PreferredReadingMode = when (this) {
    SManga.ReadingMode.RightToLeft -> PreferredReadingMode.RightToLeft
    SManga.ReadingMode.LeftToRight -> PreferredReadingMode.LeftToRight
    SManga.ReadingMode.LongStrip -> PreferredReadingMode.LongStrip
}

fun PreferredReadingMode.toSManga(): SManga.ReadingMode = when (this) {
    PreferredReadingMode.RightToLeft -> SManga.ReadingMode.RightToLeft
    PreferredReadingMode.LeftToRight -> SManga.ReadingMode.LeftToRight
    PreferredReadingMode.LongStrip -> SManga.ReadingMode.LongStrip
}

fun SManga.Stats.toDomain(): MangaStats = MangaStats(
    views = views?.takeIf { it >= 0 },
    likes = likes?.takeIf { it >= 0 },
    followers = followers?.takeIf { it >= 0 },
)

fun MangaStats.toSManga(): SManga.Stats = SManga.Stats(views, likes, followers)
