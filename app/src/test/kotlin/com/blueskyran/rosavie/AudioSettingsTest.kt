package com.blueskyran.rosavie

import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class AudioSettingsTest {
    @Test
    fun `loudness analyzer reads integrated LUFS and true peak from FFmpeg summary`() {
        val output = """
            Summary:
              Integrated loudness:
                I:         -21.1 LUFS
                Threshold: -31.1 LUFS
                LRA:         0.0 LU
              True peak:
                Peak:      -18.1 dBFS
        """.trimIndent()

        assertEquals(
            LoudnessMeasurement(-21.1, -18.1),
            FfmpegLoudnessAnalyzer.parseMeasurement(output),
        )
    }

    @Test
    fun `custom equalizer gains persist and select custom preset`() {
        val settings = AudioPreferences()
            .withPreset(EqualizerPreset.ROCK)
            .withBandGain(2, 8.0)
            .copy(preampDb = -3.0, targetLufs = -16.0, loudnessNormalizationEnabled = true)

        val restored = AudioPreferences.fromSettings(settings.toSettings())

        assertEquals(EqualizerPreset.CUSTOM, restored.equalizerPreset)
        assertEquals(8.0, restored.bandGainsDb[2])
        assertEquals(-3.0, restored.preampDb)
        assertEquals(-16.0, restored.targetLufs)
        assertTrue(restored.loudnessNormalizationEnabled)
    }

    @Test
    fun `audio preferences persist through the library store`() {
        val directory = Files.createTempDirectory("rosavie-audio-settings")
        val path = directory.resolve("library.json")
        val preferences = AudioPreferences()
            .withPreset(EqualizerPreset.JAZZ)
            .withBandGain(4, -2.5)
            .copy(
                dspProfile = DspProfile.HI_RES_UPSAMPLING,
                qualityPreset = AudioQualityPreset.STANDARD,
                targetLufs = -18.0,
            )

        try {
            SessionLibrary(path).setSettings(preferences.toSettings())

            val restored = AudioPreferences.fromSettings(SessionLibrary(path).state.value.settings)
            assertEquals(preferences, restored)
        } finally {
            Files.deleteIfExists(path.resolveSibling("library.json.bak"))
            Files.deleteIfExists(path)
            Files.deleteIfExists(directory)
        }
    }

    @Test
    fun `invalid and unsupported stored values fall back safely`() {
        val settings = AudioPreferences.fromSettings(
            mapOf(
                AudioPreferences.EQUALIZER_GAINS_KEY to "1,2,invalid",
                AudioPreferences.EQUALIZER_PREAMP_KEY to "NaN",
                AudioPreferences.LOUDNESS_TARGET_KEY to "-80",
                AudioPreferences.QUALITY_KEY to "unknown",
            ),
        )

        assertEquals(EqualizerPreset.FLAT.gainsDb, settings.bandGainsDb)
        assertEquals(0.0, settings.preampDb)
        assertEquals(AudioPreferences.DEFAULT_TARGET_LUFS, settings.targetLufs)
        assertEquals(AudioQualityPreset.HI_FI, settings.qualityPreset)
        assertEquals(DspProfile.DIRECT, settings.dspProfile)
    }

    @Test
    fun `quality presets support MP4 and WebM streams with valid sample rate`() {
        val aacStream = AudioStreamInfo(
            mimeType = "audio/mp4",
            codecs = "mp4a.40.2",
            bitrateBps = 256_000,
            sampleRateHz = 44_100,
        )
        val opusStream = AudioStreamInfo(
            mimeType = "audio/webm",
            codecs = "opus",
            bitrateBps = 160_000,
            sampleRateHz = 48_000,
        )
        val incompleteStream = aacStream.copy(sampleRateHz = null)
        val unsupportedStream = aacStream.copy(mimeType = "audio/ogg")

        assertTrue(AudioQualityPreset.STANDARD.supports(aacStream))
        assertTrue(AudioQualityPreset.HI_FI.supports(aacStream))
        assertTrue(AudioQualityPreset.HI_FI.supports(opusStream))
        assertFalse(AudioQualityPreset.HI_FI.supports(incompleteStream))
        assertFalse(AudioQualityPreset.HI_FI.supports(unsupportedStream))
        assertEquals("Bit depth unknown", aacStream.bitDepthLabel())
    }

    @Test
    fun `legacy setting keys migrate cleanly to new presets`() {
        assertEquals(AudioQualityPreset.HI_FI, AudioQualityPreset.fromSetting("very-high"))
        assertEquals(AudioQualityPreset.HI_FI, AudioQualityPreset.fromSetting("lossless"))
        assertEquals(AudioQualityPreset.HI_FI, AudioQualityPreset.fromSetting("hi-res"))
        assertEquals(AudioQualityPreset.STANDARD, AudioQualityPreset.fromSetting("standard"))

        assertEquals(DspProfile.DIRECT, DspProfile.fromSetting("standard"))
        assertEquals(DspProfile.DIRECT, DspProfile.fromSetting("headphone-soundstage"))
        assertEquals(DspProfile.HI_RES_UPSAMPLING, DspProfile.fromSetting("hi-fi-resampling"))
        assertEquals(DspProfile.ACOUSTIC_CLARITY, DspProfile.fromSetting("acoustic-clarity"))
    }

    @Test
    fun `normalization gain respects true peak ceiling`() {
        assertEquals(-0.5, LoudnessMeasurement(-18.0, -0.5).gainForTarget(-14.0))
        assertEquals(3.0, LoudnessMeasurement(-18.0, -4.0).gainForTarget(-14.0))
        assertEquals(9.0, LoudnessMeasurement(-18.0, -4.0).gainForTarget(-14.0, equalizerBoostDb = 6.0))
    }

    @Test
    fun `DSP profiles require their filters and a limiter`() {
        val supported = FfmpegDspSupport(
            filters = setOf("aresample", "crystalizer", "alimiter"),
            soxrResampler = true,
        )

        assertTrue(DspProfile.HI_RES_UPSAMPLING.isAvailable(supported))
        assertTrue(DspProfile.ACOUSTIC_CLARITY.isAvailable(supported))
        assertFalse(
            DspProfile.ACOUSTIC_CLARITY.isAvailable(
                supported.copy(filters = supported.filters - "crystalizer"),
            ),
        )
        assertEquals(
            listOf("crystalizer"),
            DspProfile.ACOUSTIC_CLARITY.missingFilters(
                supported.copy(filters = supported.filters - "crystalizer"),
            ),
        )
        assertFalse(
            DspProfile.ACOUSTIC_CLARITY.isAvailable(
                supported.copy(filters = supported.filters - "alimiter"),
            ),
        )
        assertEquals(
            listOf("alimiter/acompressor"),
            DspProfile.ACOUSTIC_CLARITY.missingFilters(
                supported.copy(filters = supported.filters - "alimiter"),
            ),
        )
        assertTrue(
            DspProfile.ACOUSTIC_CLARITY.isAvailable(
                supported.copy(filters = supported.filters - "alimiter" + "acompressor"),
            ),
        )
        assertTrue(DspProfile.DIRECT.isAvailable(supported.copy(filters = emptySet())))
    }

    @Test
    fun `FFmpeg filter listing parser reads bundled filter names`() {
        val output = """
             T. alimiter          A->A       Audio lookahead limiter.
             .. aresample         A->A       Resample audio data.
             TS crystalizer       A->A       Simple audio noise sharpening filter.
             T.. crossfeed        A->A       Apply headphone crossfeed.
        """.trimIndent()

        assertEquals(
            setOf("alimiter", "aresample", "crystalizer", "crossfeed"),
            FfmpegDspSupportDetector.parseFilters(output),
        )
    }

    @Test
    fun `bundled FFmpeg runtime reports actual DSP filters on Windows x64`() {
        val windowsX64 = System.getProperty("os.name").startsWith("Windows", ignoreCase = true) &&
            System.getProperty("os.arch").lowercase() in setOf("amd64", "x86_64")
        if (!windowsX64) return

        val support = FfmpegDspSupportDetector.detect()
        val executable = assertNotNull(support.binaryPath).let(java.nio.file.Path::of)

        assertTrue(java.nio.file.Files.isRegularFile(executable))
        assertTrue(setOf("aresample", "crystalizer", "crossfeed").all(support.filters::contains))
        assertNotNull(support.limiterFilter)
    }

    @Test
    fun `priority 1 audio preferences round-trip through settings`() {
        val prefs = AudioPreferences(
            sponsorBlockEnabled = false,
            audioCacheEnabled = false,
            audioCacheCapGb = 5,
            skipSilenceEnabled = true,
            crossfadeMs = 3000,
        )
        val restored = AudioPreferences.fromSettings(prefs.toSettings())
        assertFalse(restored.sponsorBlockEnabled)
        assertFalse(restored.audioCacheEnabled)
        assertEquals(5, restored.audioCacheCapGb)
        assertTrue(restored.skipSilenceEnabled)
        assertEquals(3000, restored.crossfadeMs)
    }
}
