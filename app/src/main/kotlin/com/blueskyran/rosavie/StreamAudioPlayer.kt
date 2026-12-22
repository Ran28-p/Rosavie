package com.blueskyran.rosavie

import javafx.application.Platform
import javafx.scene.media.EqualizerBand
import javafx.scene.media.Media
import javafx.scene.media.MediaPlayer
import javafx.util.Duration
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import kotlin.math.max
import kotlin.math.pow

internal interface AudioPlayer {
    val activeEngine: AudioEngine
        get() = AudioEngine.JAVA_FX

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
    fun stop() = Unit
    fun seekTo(positionMs: Long)
    fun setVolume(level: Double) = Unit
    fun setRate(rate: Double) = Unit
    fun setEqualizer(preferences: AudioPreferences, onError: (String) -> Unit = {}) = Unit
    fun setDspProfile(profile: DspProfile, onError: (String) -> Unit = {}) = Unit
    fun setNormalizationGainDb(gainDb: Double) = Unit
    fun setSpectrumListener(listener: ((FloatArray) -> Unit)?) = Unit
    fun close()
}

internal class StreamAudioPlayer(private val deleteMediaFiles: Boolean = true) : AudioPlayer {
    private val startupLock = Any()
    @Volatile
    private var platformStarted = false
    private var mediaPlayer: MediaPlayer? = null
    private var mediaFile: Path? = null
    @Volatile
    private var volumeLevel = 1.0
    @Volatile
    private var normalizationGainDb = 0.0
    @Volatile
    private var preampDb = 0.0
    @Volatile
    private var equalizerHeadroomDb = 0.0
    @Volatile
    private var audioPreferences = AudioPreferences()
    @Volatile
    private var equalizerErrorHandler: (String) -> Unit = {}
    @Volatile
    private var spectrumListener: ((FloatArray) -> Unit)? = null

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
                applyVolume(nextPlayer)
                mediaPlayer = nextPlayer
                mediaFile = file
                nextPlayer.setOnReady {
                    applyEqualizer(nextPlayer)
                    applySpectrumListener(nextPlayer)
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
                        if (deleteMediaFiles) deleteMediaFile(file)
                    }
                    onError(message)
                }
            } catch (failure: Exception) {
                if (deleteMediaFiles) deleteMediaFile(file)
                onError(failure.message ?: "Pemutaran audio gagal.")
            }
        }
    }

    override fun pause() = runOnFxThread { mediaPlayer?.pause() }

    override fun resume() = runOnFxThread { mediaPlayer?.play() }

    override fun stop() = runOnFxThread { disposeCurrentMedia() }

    fun stopAndDelete(file: Path? = null) = runOnFxThread {
        val filesToDelete = listOfNotNull(mediaFile, file).distinct()
        disposeCurrentMedia(deleteCurrentFile = false)
        filesToDelete.forEach(::deleteMediaFile)
    }

    override fun seekTo(positionMs: Long) = runOnFxThread {
        mediaPlayer?.seek(Duration.millis(positionMs.coerceAtLeast(0).toDouble()))
    }

    override fun setVolume(level: Double) {
        val clamped = level.coerceIn(0.0, 1.0)
        volumeLevel = clamped
        if (!platformStarted) return
        Platform.runLater { applyVolume(mediaPlayer) }
    }

    override fun setRate(rate: Double) {
        val clamped = rate.coerceIn(0.5, 2.0)
        if (!platformStarted) return
        Platform.runLater { mediaPlayer?.rate = clamped }
    }

    override fun setEqualizer(preferences: AudioPreferences, onError: (String) -> Unit) {
        audioPreferences = preferences
        equalizerErrorHandler = onError
        preampDb = preferences.preampDb
        equalizerHeadroomDb = if (preferences.equalizerEnabled) {
            -max(0.0, preferences.bandGainsDb.maxOrNull() ?: 0.0)
        } else {
            0.0
        }
        if (platformStarted) {
            Platform.runLater {
                mediaPlayer?.let(::applyEqualizer)
                applyVolume(mediaPlayer)
            }
        }
    }

    override fun setNormalizationGainDb(gainDb: Double) {
        require(gainDb.isFinite()) { "Gain normalisasi harus berupa angka terbatas." }
        normalizationGainDb = gainDb.coerceIn(
            LoudnessMeasurement.MIN_NORMALIZATION_GAIN_DB,
            LoudnessMeasurement.MAX_NORMALIZATION_GAIN_DB,
        )
        if (platformStarted) Platform.runLater { applyVolume(mediaPlayer) }
    }

    override fun setSpectrumListener(listener: ((FloatArray) -> Unit)?) {
        spectrumListener = listener
        if (platformStarted) {
            Platform.runLater { mediaPlayer?.let(::applySpectrumListener) }
        }
    }

    private fun applySpectrumListener(player: MediaPlayer) {
        val listener = spectrumListener
        if (listener == null) {
            player.audioSpectrumListener = null
            return
        }
        player.audioSpectrumNumBands = SpectrumMeter.DEFAULT_BARS
        player.audioSpectrumInterval = 0.04
        player.audioSpectrumThreshold = -70
        player.setAudioSpectrumListener { _, _, magnitudes, _ ->
            val bars = FloatArray(SpectrumMeter.DEFAULT_BARS) { i ->
                val db = magnitudes.getOrElse(i) { -70f }
                ((db + 70f) / 58f).coerceIn(0f, 1f)
            }
            listener(bars)
        }
    }

    override fun close() {
        if (!platformStarted) return
        Platform.runLater {
            disposeCurrentMedia()
        }
    }

    private fun disposeCurrentMedia(deleteCurrentFile: Boolean = deleteMediaFiles) {
        mediaPlayer?.stop()
        mediaPlayer?.dispose()
        mediaPlayer = null
        if (deleteCurrentFile) mediaFile?.let(::deleteMediaFile)
        mediaFile = null
    }

    private fun applyEqualizer(player: MediaPlayer) {
        val equalizer = player.audioEqualizer
        val bands = equalizer.bands
        if (bands.isEmpty()) {
            EQUALIZER_FREQUENCIES_HZ.forEachIndexed { index, frequency ->
                val centerFrequency = frequency.toDouble()
                bands.add(
                    EqualizerBand(
                        centerFrequency,
                        (centerFrequency / 3.0).coerceAtLeast(1.0),
                        audioPreferences.bandGainsDb[index],
                    ),
                )
            }
        }
        if (bands.size != EQUALIZER_FREQUENCIES_HZ.size) {
            equalizerErrorHandler("Equalizer JavaFX menyediakan ${bands.size} band; Rosavie memerlukan 10.")
            return
        }
        bands.forEachIndexed { index, band ->
            band.centerFrequency = EQUALIZER_FREQUENCIES_HZ[index].toDouble()
            band.bandwidth = (EQUALIZER_FREQUENCIES_HZ[index] / 3.0).coerceAtLeast(1.0)
            band.gain = audioPreferences.bandGainsDb[index]
        }
        equalizer.isEnabled = audioPreferences.equalizerEnabled
    }

    private fun applyVolume(player: MediaPlayer?) {
        val totalGainDb = normalizationGainDb + preampDb + equalizerHeadroomDb
        val linearGain = 10.0.pow(totalGainDb / 20.0)
        player?.volume = (volumeLevel * linearGain).coerceIn(0.0, 1.0)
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
