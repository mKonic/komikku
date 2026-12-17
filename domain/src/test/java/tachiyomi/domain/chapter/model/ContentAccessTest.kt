package tachiyomi.domain.chapter.model

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import kotlin.time.Duration.Companion.days
import kotlin.time.Instant

class ContentAccessTest {

    private val now = Instant.fromEpochSeconds(1_800_000_000)

    @Test
    fun `only a locked chapter, or one scheduled for later, is locked`() {
        ContentAccess.Open.isLocked(now) shouldBe false
        ContentAccess.Unlocked.isLocked(now) shouldBe false
        ContentAccess.Locked.isLocked(now) shouldBe true
        ContentAccess.Scheduled(now + 1.days).isLocked(now) shouldBe true
        ContentAccess.Scheduled(now - 1.days).isLocked(now) shouldBe false
    }

    @Test
    fun `what can't be read back is locked, never open`() {
        ContentAccess.of(3, null) shouldBe ContentAccess.Locked
        ContentAccess.of(9, null) shouldBe ContentAccess.Locked
        ContentAccess.of(ContentAccess.Scheduled(now).code, now) shouldBe ContentAccess.Scheduled(now)
    }
}
