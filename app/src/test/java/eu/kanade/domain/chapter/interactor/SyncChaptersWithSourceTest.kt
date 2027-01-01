package eu.kanade.domain.chapter.interactor

import eu.kanade.domain.manga.interactor.GetExcludedScanlators
import eu.kanade.domain.manga.interactor.UpdateManga
import eu.kanade.tachiyomi.data.download.DownloadManager
import eu.kanade.tachiyomi.data.download.DownloadProvider
import eu.kanade.tachiyomi.data.download.model.Download
import eu.kanade.tachiyomi.source.Source
import eu.kanade.tachiyomi.source.model.SChapter
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.coVerifyOrder
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import tachiyomi.domain.chapter.interactor.GetChaptersByMangaId
import tachiyomi.domain.chapter.interactor.ShouldUpdateDbChapter
import tachiyomi.domain.chapter.model.Chapter
import tachiyomi.domain.chapter.model.ChapterDetails
import tachiyomi.domain.chapter.model.ContentAccess
import tachiyomi.domain.chapter.repository.ChapterRepository
import tachiyomi.domain.library.service.LibraryPreferences
import tachiyomi.domain.manga.model.Manga

class SyncChaptersWithSourceTest {

    private lateinit var downloadManager: DownloadManager
    private lateinit var chapterRepository: ChapterRepository
    private lateinit var libraryPreferences: LibraryPreferences
    private lateinit var getChaptersByMangaId: GetChaptersByMangaId
    private lateinit var syncChaptersWithSource: SyncChaptersWithSource

    // Not a favorite, so no custom manga info is looked up through Injekt.
    private val manga = Manga.create().copy(
        id = MANGA_ID,
        source = SOURCE_ID,
        ogTitle = "Test Manga",
        fetchInterval = 1,
        nextUpdate = Long.MAX_VALUE,
    )
    private val source = mockk<Source> {
        every { id } returns SOURCE_ID
    }
    private val presentChapter = chapter(id = 1, url = "/chapter-1", name = "Chapter 1", number = 1.0, sourceOrder = 0)
    private val removedChapter = chapter(id = 2, url = "/chapter-2", name = "Chapter 2", number = 2.0, sourceOrder = 1)
    private val sourceChapters = listOf(
        sourceChapter(
            url = presentChapter.url,
            name = presentChapter.name,
            number = presentChapter.chapterNumber.toFloat(),
        ),
    )

    @BeforeEach
    fun setUp() {
        downloadManager = mockk(relaxed = true)
        chapterRepository = mockk(relaxed = true)
        coEvery { chapterRepository.updateFromRemote(any(), any(), any()) } returns emptyList()
        getChaptersByMangaId = mockk()

        libraryPreferences = mockk()
        every { libraryPreferences.markDuplicateReadChapterAsRead().get() } returns emptySet()

        val getExcludedScanlators = mockk<GetExcludedScanlators>()
        coEvery { getExcludedScanlators.await(any()) } returns emptySet()

        every { downloadManager.getQueuedDownloadOrNull(any()) } returns null
        every {
            downloadManager.isChapterDownloaded(any(), any(), any(), any(), any(), any())
        } returns false
        coEvery { getChaptersByMangaId.await(MANGA_ID) } returns listOf(presentChapter, removedChapter)

        syncChaptersWithSource = SyncChaptersWithSource(
            downloadManager = downloadManager,
            downloadProvider = mockk<DownloadProvider>(relaxed = true),
            chapterRepository = chapterRepository,
            shouldUpdateDbChapter = ShouldUpdateDbChapter(),
            updateManga = mockk<UpdateManga>(relaxed = true),
            getChaptersByMangaId = getChaptersByMangaId,
            getExcludedScanlators = getExcludedScanlators,
            libraryPreferences = libraryPreferences,
        )
    }

    @Test
    fun `keeps a downloaded chapter that is missing from the source`() = runTest {
        every {
            downloadManager.isChapterDownloaded(
                removedChapter.name,
                removedChapter.scanlator,
                removedChapter.url,
                manga.ogTitle,
                manga.source,
                false,
            )
        } returns true

        syncChaptersWithSource.await(sourceChapters, manga, source)

        coVerify(exactly = 0) { chapterRepository.updateFromRemote(any(), any(), any()) }
        verify(exactly = 0) { downloadManager.cancelQueuedDownloads(any()) }
    }

    @Test
    fun `cancels a queued chapter before removing it when it is missing from the source`() = runTest {
        val download = mockk<Download>()
        every { downloadManager.getQueuedDownloadOrNull(removedChapter.id) } returns download

        syncChaptersWithSource.await(sourceChapters, manga, source)

        coVerifyOrder {
            downloadManager.cancelQueuedDownloads(listOf(download))
            chapterRepository.updateFromRemote(listOf(removedChapter.id), emptyList(), emptyList())
        }
    }

    @Test
    fun `removes a missing chapter that is neither downloaded nor queued`() = runTest {
        syncChaptersWithSource.await(sourceChapters, manga, source)

        coVerify { chapterRepository.updateFromRemote(listOf(removedChapter.id), emptyList(), emptyList()) }
        verify(exactly = 0) { downloadManager.cancelQueuedDownloads(any()) }
    }

    @Test
    fun `keeps downloaded chapters while cancelling and removing queued ones in the same sync`() = runTest {
        val queuedChapter = chapter(id = 3, url = "/chapter-3", name = "Chapter 3", number = 3.0, sourceOrder = 2)
        val queuedDownload = mockk<Download>()
        coEvery { getChaptersByMangaId.await(MANGA_ID) } returns listOf(presentChapter, removedChapter, queuedChapter)
        every { downloadManager.getQueuedDownloadOrNull(queuedChapter.id) } returns queuedDownload
        every {
            downloadManager.isChapterDownloaded(
                removedChapter.name,
                removedChapter.scanlator,
                removedChapter.url,
                manga.ogTitle,
                manga.source,
                false,
            )
        } returns true

        syncChaptersWithSource.await(sourceChapters, manga, source)

        coVerifyOrder {
            downloadManager.cancelQueuedDownloads(listOf(queuedDownload))
            chapterRepository.updateFromRemote(listOf(queuedChapter.id), emptyList(), emptyList())
        }
    }

    @Test
    fun `applies additions removals and updates in one repository call`() = runTest {
        val chapters = listOf(
            sourceChapter(presentChapter.url, "Chapter 1 (updated)", 1f),
            sourceChapter("/chapter-3", "Chapter 3", 3f),
        )

        syncChaptersWithSource.await(chapters, manga, source)

        coVerify(exactly = 1) {
            chapterRepository.updateFromRemote(
                listOf(removedChapter.id),
                match { it.single().url == "/chapter-3" },
                match { it.single().id == presentChapter.id && it.single().name == "Chapter 1 (updated)" },
            )
        }
    }

    @Test
    fun `marks a new chapter read when a sibling source has read its number`() = runTest {
        coEvery { getChaptersByMangaId.await(MANGA_ID) } returns listOf(presentChapter)
        every { libraryPreferences.markDuplicateReadChapterAsRead().get() } returns
            setOf(LibraryPreferences.MARK_DUPLICATE_CHAPTER_READ_NEW)

        syncChaptersWithSource.await(
            sourceChapters + sourceChapter("/chapter-2", "Chapter 2", 2f),
            manga,
            source,
            siblingReadChapters = listOf(removedChapter.copy(read = true, chapterNumber = 2.0)),
        )

        coVerify { chapterRepository.updateFromRemote(emptyList(), match { it.single().read }, emptyList()) }
    }

    @Test
    fun `a new chapter is not marked read for the same number in another volume`() = runTest {
        val readInVolume1 = presentChapter.copy(read = true, details = ChapterDetails(volume = "1"))
        coEvery { getChaptersByMangaId.await(MANGA_ID) } returns listOf(readInVolume1)
        every { libraryPreferences.markDuplicateReadChapterAsRead().get() } returns
            setOf(LibraryPreferences.MARK_DUPLICATE_CHAPTER_READ_NEW)

        syncChaptersWithSource.await(
            listOf(
                sourceChapter("/v2-c1", "Vol. 2 Chapter 1", 1f),
                sourceChapter("/v1-c1", "Vol. 1 Chapter 1 (other group)", 1f),
                sourceChapter(presentChapter.url, "Vol. 1 Chapter 1", 1f),
            ),
            manga,
            source,
        )

        coVerify {
            chapterRepository.updateFromRemote(
                any(),
                match { added -> added.associate { it.url to it.read } == mapOf("/v2-c1" to false, "/v1-c1" to true) },
                any(),
            )
        }
    }

    @Test
    fun `chapter 1_10 is not chapter 1_1, and an exact decimal needs no text`() = runTest {
        coEvery { getChaptersByMangaId.await(MANGA_ID) } returns listOf(presentChapter.copy(read = true, chapterNumber = 1.1))
        every { libraryPreferences.markDuplicateReadChapterAsRead().get() } returns
            setOf(LibraryPreferences.MARK_DUPLICATE_CHAPTER_READ_NEW)

        syncChaptersWithSource.await(
            listOf(
                sourceChapter("/chapter-1-10", "Chapter 1.10", -1f),
                sourceChapter(presentChapter.url, "Chapter 1.1", -1f),
            ),
            manga,
            source,
        )

        coVerify {
            chapterRepository.updateFromRemote(
                any(),
                match { added -> added.single().let { it.details.number == "1.10" && it.chapterNumber == 1.1 && !it.read } },
                match { updated -> updated.all { it.details?.number == null } },
            )
        }
    }

    @Test
    fun `stores what a tachiyomix 1_7 source tells about a chapter, working out an unknown volume`() = runTest {
        coEvery { getChaptersByMangaId.await(MANGA_ID) } returns listOf(presentChapter)
        val locked = sourceChapter("/chapter-3", "Vol. 2 Chapter 3", 3f).apply {
            contentAccess = SChapter.ContentAccess.Locked
            note = "Early access"
        }
        val unnumbered = sourceChapter("/chapter-4", "Vol. 2 Chapter 4", 4f).apply { volume = null }
        val updated = sourceChapter(presentChapter.url, presentChapter.name, 1f).apply { language = "en" }

        syncChaptersWithSource.await(listOf(unnumbered, locked, updated), manga, source)

        coVerify {
            chapterRepository.updateFromRemote(
                emptyList(),
                match { added ->
                    val byUrl = added.associateBy { it.url }
                    byUrl.getValue("/chapter-3").details == ChapterDetails(
                        volume = "2",
                        contentAccess = ContentAccess.Locked,
                        note = "Early access",
                    ) &&
                        byUrl.getValue("/chapter-4").details.volume == null
                },
                match { it.single().details == ChapterDetails(language = "en") },
            )
        }
    }

    @Test
    fun `updates a chapter in place when only its link changed`() = runTest {
        val read = removedChapter.copy(read = true, lastPageRead = 7)
        coEvery { getChaptersByMangaId.await(MANGA_ID) } returns listOf(presentChapter, read)

        syncChaptersWithSource.await(sourceChapters + sourceChapter("/new/2", read.name, 2f), manga, source)

        coVerify(exactly = 1) {
            chapterRepository.updateFromRemote(
                emptyList(),
                emptyList(),
                match {
                    val update = it.single()
                    update.id == read.id && update.url == "/new/2" && update.lastPageRead == 7L && update.read == true
                },
            )
        }
    }

    @Test
    fun `keeps no link for chapters that cannot be told apart`() = runTest {
        val copy = removedChapter.copy(id = 3, url = "/chapter-2b")
        coEvery { getChaptersByMangaId.await(MANGA_ID) } returns listOf(presentChapter, removedChapter, copy)

        syncChaptersWithSource.await(sourceChapters + sourceChapter("/new/2", copy.name, 2f), manga, source)

        coVerify(exactly = 1) {
            chapterRepository.updateFromRemote(
                listOf(removedChapter.id, copy.id),
                match { it.single().url == "/new/2" },
                emptyList(),
            )
        }
    }

    private companion object {
        const val MANGA_ID = 1L
        const val SOURCE_ID = 2L

        fun chapter(id: Long, url: String, name: String, number: Double, sourceOrder: Long) =
            Chapter.create().copy(
                id = id,
                mangaId = MANGA_ID,
                url = url,
                name = name,
                chapterNumber = number,
                dateUpload = 1_000,
                sourceOrder = sourceOrder,
            )

        fun sourceChapter(url: String, name: String, number: Float) = SChapter.create().apply {
            this.url = url
            this.name = name
            chapter_number = number
            date_upload = 1_000
        }
    }
}
