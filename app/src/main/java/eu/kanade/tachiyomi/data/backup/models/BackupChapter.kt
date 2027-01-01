package eu.kanade.tachiyomi.data.backup.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.protobuf.ProtoNumber
import mihon.core.common.MangaOrdinal
import mihon.core.common.extensions.JsonObjectEmptyBytes
import tachiyomi.data.MemoColumnAdapter
import tachiyomi.domain.chapter.model.Chapter
import tachiyomi.domain.chapter.model.ChapterDetails
import tachiyomi.domain.chapter.model.ChapterStats
import tachiyomi.domain.chapter.model.ChapterThumbnail
import tachiyomi.domain.chapter.model.ContentAccess
import tachiyomi.domain.chapter.model.exactText
import kotlin.time.Instant

@Serializable
class BackupChapter(
    // in 1.x some of these values have different names
    // url is called key in 1.x
    @ProtoNumber(1) var url: String,
    @ProtoNumber(2) var name: String,
    @ProtoNumber(3) var scanlator: String? = null,
    @ProtoNumber(4) var read: Boolean = false,
    @ProtoNumber(5) var bookmark: Boolean = false,
    // lastPageRead is called progress in 1.x
    @ProtoNumber(6) var lastPageRead: Long = 0,
    @ProtoNumber(7) var dateFetch: Long = 0,
    @ProtoNumber(8) var dateUpload: Long = 0,
    // chapterNumber is called number is 1.x
    @ProtoNumber(9) var chapterNumber: Float = 0F,
    @ProtoNumber(10) var sourceOrder: Long = 0,
    @ProtoNumber(11) var lastModifiedAt: Long = 0,
    @ProtoNumber(12) var version: Long = 0,
    @ProtoNumber(13) var memo: ByteArray = JsonObjectEmptyBytes,
    // KMK --> tachiyomix 1.7 details, at Mihon's numbers so backups stay interchangeable. Mihon's 16
    // (scanlators) is left out, and 15 is only there when 9 isn't exact: it reads 3 and 9 when they're missing.
    @ProtoNumber(14) var volume: String? = null,
    @ProtoNumber(15) var number: String? = null,
    @ProtoNumber(17) var language: String? = null,
    @ProtoNumber(18) var contentAccess: Int = 0,
    @ProtoNumber(19) var note: String? = null,
    @ProtoNumber(20) var unlockAt: Long? = null,
    @ProtoNumber(21) var thumbnailUrl: String? = null,
    @ProtoNumber(22) var thumbnailAspectRatio: Double = 1.0,
    @ProtoNumber(23) var views: Long? = null,
    @ProtoNumber(24) var likes: Long? = null,
    @ProtoNumber(25) var hasMusic: Boolean = false,
    // KMK <--
) {
    fun toChapterImpl(): Chapter {
        return Chapter.create().copy(
            url = this@BackupChapter.url,
            name = this@BackupChapter.name,
            chapterNumber = this@BackupChapter.chapterNumber.toDouble(),
            scanlator = this@BackupChapter.scanlator,
            read = this@BackupChapter.read,
            bookmark = this@BackupChapter.bookmark,
            lastPageRead = this@BackupChapter.lastPageRead,
            dateFetch = this@BackupChapter.dateFetch,
            dateUpload = this@BackupChapter.dateUpload,
            sourceOrder = this@BackupChapter.sourceOrder,
            lastModifiedAt = this@BackupChapter.lastModifiedAt,
            version = this@BackupChapter.version,
            memo = MemoColumnAdapter.decode(this@BackupChapter.memo),
            // KMK -->
            details = ChapterDetails(
                number = number?.let(MangaOrdinal::parse).exactText(),
                volume = volume,
                language = language,
                contentAccess = ContentAccess.of(contentAccess, unlockAt?.let(Instant::fromEpochMilliseconds)),
                note = note,
                thumbnail = ChapterThumbnail.of(thumbnailUrl, thumbnailAspectRatio),
                stats = ChapterStats(views, likes),
                hasMusic = hasMusic,
            ),
            // KMK <--
        )
    }
}

val backupChapterMapper = {
        _: Long,
        _: Long,
        url: String,
        name: String,
        scanlator: String?,
        read: Boolean,
        bookmark: Boolean,
        lastPageRead: Long,
        chapterNumber: Double,
        sourceOrder: Long,
        dateFetch: Long,
        dateUpload: Long,
        lastModifiedAt: Long,
        version: Long,
        _: Long,
        memo: JsonObject,
        // KMK -->
        volume: String?,
        language: String?,
        contentAccess: Long,
        unlockAt: Long?,
        note: String?,
        thumbnailUrl: String?,
        thumbnailAspectRatio: Double?,
        views: Long?,
        likes: Long?,
        hasMusic: Boolean,
        number: String?,
    // KMK <--
    ->
    BackupChapter(
        url = url,
        name = name,
        chapterNumber = chapterNumber.toFloat(),
        scanlator = scanlator,
        read = read,
        bookmark = bookmark,
        lastPageRead = lastPageRead,
        dateFetch = dateFetch,
        dateUpload = dateUpload,
        sourceOrder = sourceOrder,
        lastModifiedAt = lastModifiedAt,
        version = version,
        memo = MemoColumnAdapter.encode(memo),
        // KMK -->
        volume = volume,
        language = language,
        contentAccess = contentAccess.toInt(),
        unlockAt = unlockAt,
        note = note,
        thumbnailUrl = thumbnailUrl,
        thumbnailAspectRatio = thumbnailAspectRatio ?: 1.0,
        views = views,
        likes = likes,
        hasMusic = hasMusic,
        number = number,
        // KMK <--
    )
}
