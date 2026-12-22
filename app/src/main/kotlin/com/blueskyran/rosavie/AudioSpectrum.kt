package com.blueskyran.rosavie

import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.log10
import kotlin.math.log2
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sin

/**
 * In-place radix-2 Cooley-Tukey FFT for real-valued inputs of power-of-two size [n].
 */
internal class RealFft(val n: Int) {
    init {
        require(n > 0 && (n and (n - 1)) == 0) { "FFT size must be a power of 2, got $n" }
    }

    private val half = n / 2
    private val bitReversed = IntArray(n) { i ->
        var x = i
        var rev = 0
        var bits = Integer.numberOfTrailingZeros(n)
        while (bits > 0) {
            rev = (rev shl 1) or (x and 1)
            x = x ushr 1
            bits--
        }
        rev
    }

    private val cosTable = DoubleArray(half) { k -> cos(-2.0 * PI * k / n) }
    private val sinTable = DoubleArray(half) { k -> sin(-2.0 * PI * k / n) }

    /**
     * Computes the complex spectrum of [input] (length [n]).
     * Writes real parts to [outRe] and imaginary parts to [outIm], each of length `n / 2 + 1`.
     */
    fun forward(input: FloatArray, outRe: FloatArray, outIm: FloatArray) {
        val re = DoubleArray(n)
        val im = DoubleArray(n)
        for (i in 0 until n) {
            re[bitReversed[i]] = input[i].toDouble()
        }

        var len = 2
        while (len <= n) {
            val halfLen = len / 2
            val step = n / len
            var i = 0
            while (i < n) {
                var k = 0
                for (j in 0 until halfLen) {
                    val wr = cosTable[k]
                    val wi = sinTable[k]
                    val idx1 = i + j
                    val idx2 = idx1 + halfLen
                    val tr = wr * re[idx2] - wi * im[idx2]
                    val ti = wr * im[idx2] + wi * re[idx2]
                    re[idx2] = re[idx1] - tr
                    im[idx2] = im[idx1] - ti
                    re[idx1] += tr
                    im[idx1] += ti
                    k += step
                }
                i += len
            }
            len = len shl 1
        }

        val bins = half + 1
        for (i in 0 until bins) {
            outRe[i] = re[i].toFloat()
            outIm[i] = im[i].toFloat()
        }
    }
}

/**
 * 24-band logarithmic audio spectrum meter (60 Hz – 12 kHz, Hann window N=2048, -70 dB to -12 dB),
 * ported from ytm-rs's `recognize/meter.rs`.
 */
internal class SpectrumMeter(val barsCount: Int = DEFAULT_BARS) {
    private val fft = RealFft(WINDOW_SIZE)
    private val window = FloatArray(WINDOW_SIZE) { i ->
        (0.5 - 0.5 * cos(2.0 * PI * i / WINDOW_SIZE)).toFloat()
    }
    private val input = FloatArray(WINDOW_SIZE)
    private val outRe = FloatArray(WINDOW_SIZE / 2 + 1)
    private val outIm = FloatArray(WINDOW_SIZE / 2 + 1)

    fun computeBars(samples: FloatArray, sampleRateHz: Int): FloatArray? {
        if (samples.size < WINDOW_SIZE || sampleRateHz <= 0) return null
        val offset = samples.size - WINDOW_SIZE
        for (i in 0 until WINDOW_SIZE) {
            input[i] = samples[offset + i] * window[i]
        }
        fft.forward(input, outRe, outIm)

        val hzPerBin = sampleRateHz.toFloat() / WINDOW_SIZE
        val topHz = min(HIGH_HZ, sampleRateHz / 2f)
        val binsCount = outRe.size
        val result = FloatArray(barsCount)

        for (b in 0 until barsCount) {
            val lo = LOW_HZ * (topHz / LOW_HZ).pow(b.toFloat() / barsCount)
            val hi = LOW_HZ * (topHz / LOW_HZ).pow((b + 1).toFloat() / barsCount)
            val i0 = (lo / hzPerBin).toInt().coerceIn(0, binsCount - 1)
            val i1 = (hi / hzPerBin).toInt().coerceIn(i0 + 1, binsCount)

            var maxMag = 0f
            for (bin in i0 until i1) {
                val mag = hypot(outRe[bin], outIm[bin])
                if (mag > maxMag) maxMag = mag
            }

            val normMag = max(maxMag / (WINDOW_SIZE / 4f), 1e-9f)
            val db = 20f * log10(normMag) + 3f * log2(lo / 1000f)
            result[b] = ((db - FLOOR_DB) / (CEILING_DB - FLOOR_DB)).coerceIn(0f, 1f)
        }
        return result
    }

    companion object {
        const val DEFAULT_BARS = 24
        const val WINDOW_SIZE = 2048
        private const val LOW_HZ = 60f
        private const val HIGH_HZ = 12_000f
        private const val FLOOR_DB = -70f
        private const val CEILING_DB = -12f
    }
}

internal object PcmMonoConverter {
    /**
     * Converts interleaved little-endian 16-bit or 24-bit stereo PCM bytes into mono floats in [-1, 1].
     */
    fun toMonoFloats(
        bytes: ByteArray,
        length: Int,
        bitsPerSample: Int,
        channels: Int,
    ): FloatArray {
        val bytesPerSample = bitsPerSample / 8
        val frameSize = bytesPerSample * channels
        if (frameSize <= 0 || length < frameSize) return FloatArray(0)
        val frames = length / frameSize
        val out = FloatArray(frames)
        var pos = 0
        for (f in 0 until frames) {
            var sum = 0f
            for (c in 0 until channels) {
                val sample = when (bitsPerSample) {
                    16 -> {
                        val lo = bytes[pos].toInt() and 0xff
                        val hi = bytes[pos + 1].toInt()
                        ((hi shl 8) or lo).toFloat() / 32768f
                    }
                    24 -> {
                        val b0 = bytes[pos].toInt() and 0xff
                        val b1 = bytes[pos + 1].toInt() and 0xff
                        val b2 = bytes[pos + 2].toInt()
                        ((b2 shl 16) or (b1 shl 8) or b0).toFloat() / 8388608f
                    }
                    else -> 0f
                }
                sum += sample
                pos += bytesPerSample
            }
            out[f] = sum / channels
        }
        return out
    }
}
