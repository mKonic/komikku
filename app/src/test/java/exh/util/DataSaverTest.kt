package exh.util

import eu.kanade.domain.source.service.SourcePreferences
import eu.kanade.tachiyomi.source.Source
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import okhttp3.HttpUrl.Companion.toHttpUrl
import org.junit.jupiter.api.Test
import tachiyomi.core.common.preference.InMemoryPreferenceStore
import tachiyomi.core.common.preference.InMemoryPreferenceStore.InMemoryPreference
import eu.kanade.domain.source.service.SourcePreferences.DataSaver as Provider

class DataSaverTest {
    private val image = "https://example.org/a b.png?w=42&v=a+b#page"

    private fun saver(provider: Provider, jpeg: Boolean = false): DataSaver {
        val store = InMemoryPreferenceStore(
            sequenceOf(
                InMemoryPreference("data_saver", null, provider),
                InMemoryPreference("data_saver_server", null, "https://proxy.example/"),
                InMemoryPreference("data_saver_imagor_server", null, "https://proxy.example/"),
                InMemoryPreference("data_saver_image_format_jpeg", null, jpeg),
            ),
        )
        val source = mockk<Source> { every { id } returns 1L }
        return DataSaver(source, SourcePreferences(store))
    }

    @Test
    fun `proxy query parameters cannot swallow part of a signed image URL`() {
        for (provider in listOf(Provider.BANDWIDTH_HERO, Provider.WSRV_NL)) {
            val proxy = saver(provider).compress(image).toHttpUrl()
            proxy.queryParameter("url") shouldBe image
            proxy.queryParameter("jpeg") shouldBe null
        }
        saver(Provider.BANDWIDTH_HERO, jpeg = true).compress(image).toHttpUrl().queryParameter("jpeg") shouldBe "1"
    }

    @Test
    fun `Imagor keeps the image URL in one path segment and skips excluded formats`() {
        val saver = saver(Provider.IMAGOR)
        val proxy = saver.compress(image).toHttpUrl()
        proxy.pathSegments.last() shouldBe image
        proxy.query shouldBe null
        saver.compress("https://example.org/a.gif") shouldBe "https://example.org/a.gif"
    }
}
