package eu.kanade.tachiyomi.ui.reader.music

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import androidx.core.content.getSystemService
import eu.kanade.tachiyomi.ui.reader.model.ReaderPage
import eu.kanade.tachiyomi.util.lang.Hash
import eu.kanade.tachiyomi.util.storage.saveTo
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runInterruptible
import logcat.LogPriority
import tachiyomi.core.common.util.lang.launchIO
import tachiyomi.core.common.util.lang.withIOContext
import tachiyomi.core.common.util.system.logcat
import java.io.File
import kotlin.time.Duration.Companion.milliseconds

/**
 * Plays the music a tachiyomix 1.7 source gives its pages, looping a track for as long as the pages shown share its
 * [key][ReaderPage.musicKey]. Main thread only.
 */
class ReaderMusicPlayer(
    context: Context,
    private val scope: CoroutineScope,
) {
    private val audioManager = context.getSystemService<AudioManager>()!!

    /** The tracks of this reading session, so going back to one doesn't fetch it again. */
    private val directory = File(context.cacheDir, "reader_music")

    private val attributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_MEDIA)
        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
        .build()

    private val focusRequest = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
        .setAudioAttributes(attributes)
        .setOnAudioFocusChangeListener { change ->
            hasFocus = change == AudioManager.AUDIOFOCUS_GAIN
            update()
        }
        .build()

    private var key: String? = null
    private var job: Job? = null
    private var player: MediaPlayer? = null
    private var hasFocus = false
    private var resumed = true

    /** The page now shown, or null to play nothing. */
    fun onPage(page: ReaderPage?) {
        val newKey = page?.musicKey?.ifBlank { null }
        if (newKey == key) return
        stop()
        key = newKey
        if (page == null || newKey == null) return

        job = scope.launch {
            // Pages skipped over on the way to another don't each fetch their music
            delay(SETTLE_TIME)
            var prepared: MediaPlayer? = null
            try {
                val file = getFile(page, newKey) ?: return@launch
                val next = MediaPlayer()
                prepared = next
                next.setAudioAttributes(attributes)
                next.isLooping = true
                next.setDataSource(file.path)
                withIOContext { runInterruptible { next.prepare() } }
                player = next
                prepared = null
                hasFocus = audioManager.requestAudioFocus(focusRequest) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
                update()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                // Throwable: an Error from the extension shouldn't end the reader over its music
                logcat(LogPriority.ERROR, e) { "Failed to play the music of page ${page.number}" }
                // Asked for again when a page with it is next shown
                key = null
            } finally {
                prepared?.release()
            }
        }
    }

    fun onPause() {
        resumed = false
        update()
    }

    fun onResume() {
        resumed = true
        update()
    }

    fun release() {
        stop()
        key = null
        launchIO { directory.deleteRecursively() }
    }

    private fun stop() {
        job?.cancel()
        job = null
        player?.release()
        player = null
        hasFocus = false
        audioManager.abandonAudioFocusRequest(focusRequest)
    }

    private fun update() {
        val player = player ?: return
        if (resumed && hasFocus) {
            player.start()
        } else if (player.isPlaying) {
            player.pause()
        }
    }

    private suspend fun getFile(page: ReaderPage, key: String): File? = withIOContext {
        val file = File(directory, Hash.md5(key))
        if (file.exists()) return@withIOContext file

        val response = page.chapter.pageLoader?.getMusic(page) ?: return@withIOContext null
        val partial = File(directory, "${file.name}.tmp")
        directory.mkdirs()
        response.use { it.body.source().saveTo(partial) }
        check(partial.renameTo(file)) { "Failed to save the music" }
        file
    }
}

private val SETTLE_TIME = 300.milliseconds
