@file:Suppress("PropertyName")

package eu.kanade.tachiyomi.source.model

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import mihon.core.common.extensions.EMPTY
import java.io.ObjectInputStream
import java.io.ObjectOutputStream

class SMangaImpl : SManga {

    override lateinit var url: String

    // SY -->
    override var title: String = ""
    // SY <--

    override var altTitles: List<String> = emptyList()

    override var thumbnail_url: String? = null

    override var banner: String? = null

    override var artist: String? = null

    override var author: String? = null

    override var status: Int = 0

    override var language: String? = null

    override var originalLanguage: String? = null

    override var contentRating: SManga.ContentRating? = null

    override var rating: SManga.Rating? = null

    override var externalLinks: List<SManga.ExternalLink> = emptyList()

    override var extraInfo: List<SManga.ExtraInfo> = emptyList()

    override var trackers: Map<SManga.Tracker, String> = emptyMap()

    override var stats: SManga.Stats = SManga.Stats()

    override var description: String? = null

    @Deprecated("Provide SManga.genres instead")
    override var genre: String?
        get() = genres.joinToString().ifEmpty { null }
        set(value) {
            genres = value.orEmpty().split(", ").map { it.trim() }.filterNot { it.isBlank() }.distinct()
        }

    override var genres: List<String> = emptyList()

    override var readingMode: SManga.ReadingMode? = null

    override var update_strategy: UpdateStrategy = UpdateStrategy.ALWAYS_UPDATE

    override var initialized: Boolean = false

    // SY -->
    // JsonObject is not java.io.Serializable; writeObject/readObject below carry it as a string
    // so screens holding SManga in their saved state can be restored
    @Transient
    // SY <--
    override var memo: JsonObject = JsonObject.EMPTY

    // SY -->
    private fun writeObject(out: ObjectOutputStream) {
        out.defaultWriteObject()
        out.writeObject(memo.toString())
    }

    private fun readObject(input: ObjectInputStream) {
        input.defaultReadObject()
        memo = Json.parseToJsonElement(input.readObject() as String).jsonObject
    }

    override val originalTitle: String
        get() = title
    override val originalAuthor: String?
        get() = author
    override val originalArtist: String?
        get() = artist
    override val originalThumbnailUrl: String?
        get() = thumbnail_url
    override val originalDescription: String?
        get() = description
    override val originalGenre: String?
        get() = genre
    override val originalStatus: Int
        get() = status
    // SY <--
}
