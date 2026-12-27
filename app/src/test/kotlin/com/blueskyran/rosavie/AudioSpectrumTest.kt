package com.blueskyran.rosavie

import kotlin.math.PI
import kotlin.math.pow
import kotlin.math.sin
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class AudioSpectrumTest {
    @Test
    fun `1 kHz tone fills its corresponding logarithmic bar and leaves low bars near zero`() {
        val rate = 48_000
        val n = SpectrumMeter.WINDOW_SIZE
        val tone = FloatArray(n) { i ->
            (sin(2.0 * PI * 1000.0 * i / rate) * 0.5).toFloat()
        }

        val meter = SpectrumMeter()
        val bars = meter.computeBars(tone, rate)
        assertNotNull(bars)
        assertEquals(SpectrumMeter.DEFAULT_BARS, bars.size)

        val loudest = bars.indices.maxBy { bars[it] }
        val edge: (Int) -> Float = { b -> 60f * (12_000f / 60f).pow(b.toFloat() / SpectrumMeter.DEFAULT_BARS) }
        assertTrue(edge(loudest) <= 1000f * 1.1f && 1000f <= edge(loudest + 1) * 1.1f, "loudest=$loudest")
        assertTrue(bars[loudest] > 0.8f, "expected peak > 0.8, was ${bars[loudest]}")
        assertTrue(bars[0] < 0.2f, "expected bass bar < 0.2, was ${bars[0]}")
    }

    @Test
    fun `silence produces all zero bars`() {
        val meter = SpectrumMeter()
        val bars = meter.computeBars(FloatArray(SpectrumMeter.WINDOW_SIZE), 48_000)
        assertNotNull(bars)
        assertTrue(bars.all { it == 0f })
    }
}
