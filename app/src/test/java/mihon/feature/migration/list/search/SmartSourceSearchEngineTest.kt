package mihon.feature.migration.list.search

import eu.kanade.tachiyomi.source.Source
import eu.kanade.tachiyomi.source.model.FilterList
import eu.kanade.tachiyomi.source.model.MangasPage
import eu.kanade.tachiyomi.source.model.SManga
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import tachiyomi.domain.manga.model.Manga
import tachiyomi.domain.manga.model.MangaDetails
import java.io.IOException

class SmartSourceSearchEngineTest {

    private val engine = SmartSourceSearchEngine(null)

    @Test
    fun `a deep search finds an entry listed under another title`() = runTest {
        val source = source { query ->
            if (query == "Solo Leveling") listOf(result("/solo", "Solo Leveling"), result("/other", "Solo Camping")) else emptyList()
        }

        engine.search(source, manga("Na Honjaman Level Up", "Solo Leveling"), deepSearchMode = true)?.url shouldBe "/solo"
    }

    @Test
    fun `a result is compared to every title`() = runTest {
        val source = source { listOf(result("/wrong", "Level Up Alone Now"), result("/solo", "SOLO LEVELING")) }

        engine.search(source, manga("Na Honjaman Level Up", "Solo Leveling"), deepSearchMode = false)?.url shouldBe "/solo"
    }

    @Test
    fun `text in brackets doesn't hide a match in a deep search`() = runTest {
        val source = source {
            listOf(result("/a", "[Some Long Group Name] Blue Box (Official Colored)"), result("/b", "Red Fox"))
        }

        engine.search(source, manga("Blue Box"), deepSearchMode = true)?.url shouldBe "/a"
    }

    @Test
    fun `a failed query doesn't lose the results of the others`() = runTest {
        val source = source { query ->
            if (query == "Solo Leveling") listOf(result("/solo", "Solo Leveling")) else throw IOException("HTTP 500")
        }

        engine.search(source, manga("Na Honjaman Level Up", "Solo Leveling"), deepSearchMode = true)?.url shouldBe "/solo"
    }

    @Test
    fun `a source that only fails is not taken for one without the entry`() = runTest {
        val source = source { throw IOException("HTTP 500") }

        shouldThrow<IOException> { engine.search(source, manga("Blue Box"), deepSearchMode = true) }
    }

    private fun source(search: (String) -> List<SManga>) = mockk<Source> {
        every { id } returns 1L
        every { getFilterList() } returns FilterList()
        coEvery { getSearchManga(any(), any(), any()) } answers { MangasPage(search(secondArg()), false) }
    }

    private fun result(url: String, title: String) = SManga.create().also {
        it.url = url
        it.title = title
    }

    private fun manga(title: String, vararg altTitles: String) =
        Manga.create().copy(ogTitle = title, details = MangaDetails(altTitles = altTitles.toList()))
}
