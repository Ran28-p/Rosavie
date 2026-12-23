package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PitchSpeedFilterTest {
    @Test
    fun `semitone shift persists through AudioPreferences settings`() {
        val prefs = AudioPreferences(semitoneShift = -3.5)
        val restored = AudioPreferences.fromSettings(prefs.toSettings())
        assertEquals(-3.5, restored.semitoneShift)
    }

    @Test
    fun `buildFilterGraph uses rubberband when available`() {
        val support = FfmpegDspSupport(filters = setOf("rubberband", "alimiter"), soxrResampler = false)
        val graph = FfmpegPcmPipeline.buildFilterGraph(
            profile = DspProfile.DIRECT,
            detected = support,
            sampleRateHz = 48_000,
            preferences = AudioPreferences(equalizerEnabled = false, semitoneShift = 2.0),
            normalizationGainDb = 0.0,
            rate = 1.25,
        )
        assertTrue(graph.any { it.startsWith("rubberband=pitch=") && it.contains(":tempo=1.250000") })
    }

    @Test
    fun `buildFilterGraph falls back to asetrate aresample atempo when rubberband missing`() {
        val support = FfmpegDspSupport(filters = setOf("aresample", "alimiter"), soxrResampler = false)
        val graph = FfmpegPcmPipeline.buildFilterGraph(
            profile = DspProfile.DIRECT,
            detected = support,
            sampleRateHz = 48_000,
            preferences = AudioPreferences(equalizerEnabled = false, semitoneShift = 12.0),
            normalizationGainDb = 0.0,
            rate = 1.0,
        )
        assertTrue(graph.any { it == "asetrate=96000" })
        assertTrue(graph.any { it == "aresample=48000" })
        assertTrue(graph.any { it.startsWith("atempo=") })
    }

    @Test
    fun `karaoke preference toggle updates the active playback filter`() {
        val player = RecordingAudioPlayer()
        player.setEqualizer(AudioPreferences(equalizerEnabled = false, karaokeModeEnabled = false))
        assertFalse(player.preferences.karaokeModeEnabled)

        player.setEqualizer(AudioPreferences(equalizerEnabled = false, karaokeModeEnabled = true))

        assertTrue(player.preferences.karaokeModeEnabled)
    }

    @Test
    fun `karaoke mode adds stereotools or pan filter`() {
        val prefs = AudioPreferences(karaokeModeEnabled = true)
        val withStereotools = FfmpegDspSupport(filters = setOf("stereotools", "alimiter"), soxrResampler = false)
        val graph1 = FfmpegPcmPipeline.buildFilterGraph(
            profile = DspProfile.DIRECT,
            detected = withStereotools,
            sampleRateHz = 48_000,
            preferences = prefs,
            normalizationGainDb = 0.0,
            rate = 1.0,
        )
        assertTrue(graph1.any { it.startsWith("stereotools=") })

        val withoutStereotools = FfmpegDspSupport(filters = setOf("pan", "alimiter"), soxrResampler = false)
        val graph2 = FfmpegPcmPipeline.buildFilterGraph(
            profile = DspProfile.DIRECT,
            detected = withoutStereotools,
            sampleRateHz = 48_000,
            preferences = prefs,
            normalizationGainDb = 0.0,
            rate = 1.0,
        )
        assertTrue(graph2.any { it.startsWith("pan=") })
    }
}
