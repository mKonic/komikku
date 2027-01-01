package mihon.domain.chapter.model

import eu.kanade.tachiyomi.source.model.SChapter
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import tachiyomi.domain.chapter.model.ChapterDetails
import tachiyomi.domain.chapter.model.ChapterStats
import tachiyomi.domain.chapter.model.ChapterThumbnail
import tachiyomi.domain.chapter.model.ContentAccess
import kotlin.time.Instant

class SChapterDetailsTest {

    private fun chapter(name: String = "Chapter 1", block: SChapter.() -> Unit = {}) =
        SChapter.create().apply {
            this.name = name
            url = "/1"
        }.apply(block)

    @Test
    fun `an older source's chapter has no details`() {
        chapter().toChapterDetails() shouldBe ChapterDetails(volume = ChapterDetails.UNKNOWN_VOLUME)
    }

    @Test
    fun `an unknown volume is left to recognition, a malformed one is dropped`() {
        chapter().toChapterDetails().volume shouldBe ChapterDetails.UNKNOWN_VOLUME
        chapter { volume = null }.toChapterDetails().volume shouldBe null
        chapter { volume = "4b" }.toChapterDetails().volume shouldBe "4b"
        chapter { volume = "four" }.toChapterDetails().volume shouldBe null
    }

    @Test
    fun `what the source gives is kept`() {
        val unlockAt = Instant.fromEpochSeconds(1_800_000_000)
        val source = chapter {
            number = "1.10"
            volume = "02"
            language = " EN "
            contentAccess = SChapter.ContentAccess.Scheduled(unlockAt)
            note = "  Season finale "
            thumbnail = SChapter.Thumbnail("https://example.org/t.jpg", 9.0)
            stats = SChapter.Stats(views = 10, likes = 2)
            hasMusic = true
        }
        val details = source.toChapterDetails()
        details shouldBe ChapterDetails(
            number = "1.10",
            volume = "2",
            language = "en",
            contentAccess = ContentAccess.Scheduled(unlockAt),
            note = "Season finale",
            thumbnail = ChapterThumbnail("https://example.org/t.jpg", 2.0),
            stats = ChapterStats(10, 2),
            hasMusic = true,
        )
        // Through a source and back, as when it prepares a new chapter
        chapter().apply { setDetails(details) }.toChapterDetails() shouldBe details
    }
}
