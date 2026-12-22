package exh.eh

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import tachiyomi.domain.chapter.model.Chapter
import tachiyomi.domain.manga.model.Manga

class GalleryMergeTest {
    @Test
    fun `two copies of a new version are added once and existing progress is updated`() {
        val root = Manga.create().copy(id = 1L)
        val old = Chapter.create().copy(id = 2L, mangaId = root.id, url = "one", dateUpload = 1, lastPageRead = 3)
        val fresh = old.copy(id = 3L, url = "two", dateUpload = 2, mangaId = 5L, bookmark = true)
        val (updates, added) = mergeGalleryChapters(
            ChapterChain(root, listOf(old)),
            listOf(
                ChapterChain(root.copy(id = 5L), listOf(old.copy(read = true, lastPageRead = 8), fresh)),
                ChapterChain(root.copy(id = 6L), listOf(fresh.copy(id = 4L, bookmark = false, read = true))),
            ),
            furthestPage = 8L,
        )
        updates.single().read shouldBe true
        updates.single().lastPageRead shouldBe 8L
        added.single().mangaId shouldBe root.id
        added.single().chapterNumber shouldBe 2.0
        added.single().bookmark shouldBe true
        added.single().read shouldBe true
    }
}
