package com.blueskyran.rosavie

import javafx.application.Platform
import javafx.scene.media.Media
import javafx.scene.media.MediaPlayer
import javafx.util.Duration
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path

internal interface AudioPlayer {
    fun prepare(onReady: () -> Unit = {}, onError: (String) -> Unit = {})
    fun play(
        file: Path,
        onReady: (durationMs: Long) -> Unit,
        onPosition: (positionMs: Long) -> Unit,
        onFinished: () -> Unit,
        onError: (message: String) -> Unit,
    )
    fun pause()
    fun resume()
    fun seekTo(positionMs: Long)
    fun setVolume(level: Double) = Unit
    fun setRate(rate: Double) = Unit
    fun close()
}

internal class StreamAudioPlayer : AudioPlayer {
    private val startupLock = Any()
    @Volatile
    private var platformStarted = false
    private var mediaPlayer: MediaPlayer? = null
    private var mediaFile: Path? = null
    @Volatile
    private var volumeLevel = 1.0

    override fun prepare(onReady: () -> Unit, onError: (String) -> Unit) {
        runOnFxThread(onReady)
    }

    override fun play(
        file: Path,
        onReady: (durationMs: Long) -> Unit,
        onPosition: (positionMs: Long) -> Unit,
        onFinished: () -> Unit,
        onError: (message: String) -> Unit,
    ) {
        runOnFxThread {
            disposeCurrentMedia()
            try {
                val nextPlayer = MediaPlayer(Media(file.toUri().toString()))
                nextPlayer.volume = volumeLevel
                mediaPlayer = nextPlayer
                mediaFile = file
                nextPlayer.setOnReady {
                    onReady(nextPlayer.totalDuration.toMillis().toLong())
                    nextPlayer.play()
                }
                nextPlayer.currentTimeProperty().addListener { _, _, time: Duration ->
                    onPosition(time.toMillis().toLong())
                }
                nextPlayer.setOnEndOfMedia(onFinished)
                nextPlayer.setOnError {
                    val message = nextPlayer.error?.message ?: "Pemutaran audio gagal."
                    if (mediaPlayer === nextPlayer) {
                        mediaPlayer = null
                        mediaFile = null
                        nextPlayer.dispose()
                        deleteMediaFile(file)
                    }
                    onError(message)
                }
            } catch (failure: Exception) {
                deleteMediaFile(file)
                onError(failure.message ?: "Pemutaran audio gagal.")
            }
        }
    }

    override fun pause() = runOnFxThread { mediaPlayer?.pause() }

    override fun resume() = runOnFxThread { mediaPlayer?.play() }

    override fun seekTo(positionMs: Long) = runOnFxThread {
        mediaPlayer?.seek(Duration.millis(positionMs.coerceAtLeast(0).toDouble()))
    }

    override fun setVolume(level: Double) {
        val clamped = level.coerceIn(0.0, 1.0)
        volumeLevel = clamped
        if (!platformStarted) return
        Platform.runLater { mediaPlayer?.volume = clamped }
    }

    override fun setRate(rate: Double) {
        val clamped = rate.coerceIn(0.5, 2.0)
        if (!platformStarted) return
        Platform.runLater { mediaPlayer?.rate = clamped }
    }

    override fun close() {
        if (!platformStarted) return
        Platform.runLater {
            disposeCurrentMedia()
        }
    }

    private fun disposeCurrentMedia() {
        mediaPlayer?.stop()
        mediaPlayer?.dispose()
        mediaPlayer = null
        mediaFile?.let(::deleteMediaFile)
        mediaFile = null
    }

    private fun deleteMediaFile(file: Path) {
        try {
            Files.deleteIfExists(file)
        } catch (failure: IOException) {
            System.getLogger("Rosavie.Playback").log(
                System.Logger.Level.WARNING,
                "Could not remove temporary playback buffer: $file",
                failure,
            )
        }
    }

    private fun runOnFxThread(action: () -> Unit) {
        if (platformStarted) {
            Platform.runLater(action)
            return
        }

        synchronized(startupLock) {
            if (platformStarted) {
                Platform.runLater(action)
                return
            }

            try {
                Platform.startup {
                    platformStarted = true
                    action()
                }
                platformStarted = true
            } catch (alreadyStarted: IllegalStateException) {
                platformStarted = true
                Platform.runLater(action)
            }
        }
    }
}
