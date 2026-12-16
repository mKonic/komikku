package mihon.domain.manga.model

import eu.kanade.tachiyomi.source.model.SManga
import tachiyomi.domain.manga.model.ContentRating
import tachiyomi.domain.manga.model.Manga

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
    )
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
