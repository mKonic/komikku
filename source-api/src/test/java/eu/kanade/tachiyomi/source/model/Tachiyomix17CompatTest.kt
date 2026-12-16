package eu.kanade.tachiyomi.source.model

import io.kotest.matchers.shouldBe
import kotlinx.serialization.json.Json
import org.junit.jupiter.api.Test
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.ObjectInputStream
import java.io.ObjectOutputStream
import kotlin.time.Instant

@Suppress("DEPRECATION")
class Tachiyomix17CompatTest {

    @Test
    fun `chapter_number and number stay in step both ways`() {
        val chapter = SChapter.create()
        chapter.chapter_number = 12.5f
        chapter.number shouldBe "12.5"
        chapter.chapter_number = 3f
        chapter.number shouldBe "3"
        chapter.chapter_number = -1f
        chapter.number shouldBe "nan"
        chapter.chapter_number shouldBe -1f

        chapter.number = "10a"
        chapter.chapter_number shouldBe 10.1f
        chapter.number = null
        chapter.chapter_number shouldBe -1f
    }

    @Test
    fun `scanlator and genre read the lists an extension on 1_7 fills`() {
        val chapter = SChapter.create().apply { scanlators = listOf("A", "B") }
        chapter.scanlator shouldBe "A, B"
        chapter.scanlator = " Group "
        chapter.scanlators shouldBe listOf("Group")

        val manga = SManga.create().apply { genres = listOf("Action", "Drama") }
        manga.genre shouldBe "Action, Drama"
        manga.genre = "Comedy, , Comedy, Romance"
        manga.genres shouldBe listOf("Comedy", "Romance")
    }

    @Test
    fun `a page made the old way keeps its index through the page list cache`() {
        val page = Page(4, "/p/5", "https://img/5")
        val restored = Json.decodeFromString<Page>(Json.encodeToString(page))
        restored.index shouldBe 4
        restored.number shouldBe 5
        restored.imageUrl shouldBe "https://img/5"
    }

    @Test
    fun `an SManga holding 1_7 details survives saved state`() {
        val manga = SManga.create().apply {
            url = "/m/1"
            title = "Title"
            rating = SManga.Rating(80, 12)
            externalLinks = listOf(SManga.ExternalLink("Official", "https://example.org"))
            extraInfo = listOf(SManga.ExtraInfo("Serialization", "Weekly"))
            trackers = mapOf(SManga.Tracker.AniList to "42")
            stats = SManga.Stats(views = 10)
            contentRating = SManga.ContentRating.Teen
        }
        val chapter = SChapter.create().apply {
            url = "/c/1"
            name = "Chapter 1"
            thumbnail = SChapter.Thumbnail("https://img/t")
            contentAccess = SChapter.ContentAccess.Scheduled(Instant.fromEpochSeconds(1_800_000_000))
        }

        val restoredManga = roundTrip(manga)
        restoredManga.rating?.score shouldBe 80
        restoredManga.externalLinks.single().url shouldBe "https://example.org"
        restoredManga.trackers[SManga.Tracker.AniList] shouldBe "42"
        restoredManga.contentRating shouldBe SManga.ContentRating.Teen
        val restoredChapter = roundTrip(chapter)
        restoredChapter.contentAccess shouldBe SChapter.ContentAccess.Scheduled(Instant.fromEpochSeconds(1_800_000_000))
        restoredChapter.thumbnail?.url shouldBe "https://img/t"
    }

    @Suppress("UNCHECKED_CAST")
    private fun <T> roundTrip(value: T): T {
        val bytes = ByteArrayOutputStream().also { ObjectOutputStream(it).use { out -> out.writeObject(value) } }
        return ObjectInputStream(ByteArrayInputStream(bytes.toByteArray())).use { it.readObject() } as T
    }
}
