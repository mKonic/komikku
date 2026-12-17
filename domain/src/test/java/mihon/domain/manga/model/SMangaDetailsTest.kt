package mihon.domain.manga.model

import eu.kanade.tachiyomi.source.model.SManga
import io.kotest.matchers.shouldBe
import kotlinx.serialization.json.Json
import org.junit.jupiter.api.Test
import tachiyomi.domain.manga.model.ContentRating
import tachiyomi.domain.manga.model.ExternalLink
import tachiyomi.domain.manga.model.ExtraInfo
import tachiyomi.domain.manga.model.MangaDetails
import tachiyomi.domain.manga.model.MangaRating
import tachiyomi.domain.manga.model.MangaStats
import tachiyomi.domain.manga.model.MangaTracker
import tachiyomi.domain.manga.model.PreferredReadingMode

class SMangaDetailsTest {

    private fun manga(block: SManga.() -> Unit = {}) =
        SManga.create().apply {
            title = "Solo Leveling"
            url = "/1"
        }.apply(block)

    private val details = MangaDetails(
        altTitles = listOf("나 혼자만 레벨업"),
        banner = "https://example.org/banner.jpg",
        language = "en",
        originalLanguage = "ko",
        contentRating = ContentRating.Teen,
        rating = MangaRating(87, 1200),
        readingMode = PreferredReadingMode.LongStrip,
        externalLinks = listOf(ExternalLink("Official", "https://example.org", "ko")),
        extraInfo = listOf(ExtraInfo("Serialization", "KakaoPage")),
        trackers = mapOf(MangaTracker.AniList to "105398", MangaTracker.MangaUpdates to "151025"),
        stats = MangaStats(views = 10, followers = 3),
    )

    @Test
    fun `an older source's entry has no details`() {
        manga().toMangaDetails() shouldBe MangaDetails()
    }

    @Test
    fun `what the source gives is cleaned up and kept`() {
        manga {
            altTitles = listOf(" 나 혼자만 레벨업 ", "Solo Leveling", "", "나 혼자만 레벨업")
            banner = "https://example.org/banner.jpg"
            language = "EN"
            originalLanguage = "ko"
            contentRating = SManga.ContentRating.Teen
            rating = SManga.Rating(87, 1200)
            readingMode = SManga.ReadingMode.LongStrip
            externalLinks = listOf(
                SManga.ExternalLink("Official", "https://example.org", "KO"),
                SManga.ExternalLink("Broken", " "),
            )
            extraInfo = listOf(SManga.ExtraInfo("Serialization", "KakaoPage"), SManga.ExtraInfo("Empty", ""))
            trackers = mapOf(
                SManga.Tracker.AniList to "105398",
                SManga.Tracker.MangaUpdates to "151025",
                SManga.Tracker.Kitsu to "",
            )
            stats = SManga.Stats(views = 10, likes = -1, followers = 3)
        }.toMangaDetails() shouldBe details
    }

    @Test
    fun `details survive a source and the database column`() {
        manga().apply { setDetails(details) }.toMangaDetails() shouldBe details

        val json = Json {
            ignoreUnknownKeys = true
            explicitNulls = false
            coerceInputValues = true
        }
        json.decodeFromString<MangaDetails>(json.encodeToString(details)) shouldBe details
        json.decodeFromString<MangaDetails>("{}") shouldBe MangaDetails()
    }
}
