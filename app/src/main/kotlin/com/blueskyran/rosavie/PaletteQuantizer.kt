package com.blueskyran.rosavie

import java.util.PriorityQueue
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sqrt

internal object PaletteQuantizer {
    private const val RESIZE_BITMAP_AREA = 112 * 112
    private const val QUANTIZE_WORD_WIDTH = 5
    private const val QUANTIZE_WORD_MASK = (1 shl QUANTIZE_WORD_WIDTH) - 1
    private const val COMPONENT_RED = -3
    private const val COMPONENT_GREEN = -2
    private const val COMPONENT_BLUE = -1

    data class Swatch(val rgb: Int, val population: Int) {
        val hsl: FloatArray by lazy { rgbToHsl(rgb) }
    }

    fun swatches(pixels: IntArray, width: Int, height: Int, maxColors: Int): List<Swatch> {
        val scaled = scaledPixels(pixels, width, height)
        return Quantizer(scaled, maxColors).quantizedColors
    }

    private fun scaledPixels(source: IntArray, width: Int, height: Int): IntArray {
        val area = width * height
        if (area <= RESIZE_BITMAP_AREA) return source.copyOf()
        val ratio = sqrt(RESIZE_BITMAP_AREA / area.toDouble())
        val scaledWidth = ceil(width * ratio).toInt().coerceAtLeast(1)
        val scaledHeight = ceil(height * ratio).toInt().coerceAtLeast(1)
        val out = IntArray(scaledWidth * scaledHeight)
        for (y in 0 until scaledHeight) {
            val sy = ((y + 0.5) * height / scaledHeight).toInt().coerceIn(0, height - 1)
            for (x in 0 until scaledWidth) {
                val sx = ((x + 0.5) * width / scaledWidth).toInt().coerceIn(0, width - 1)
                out[y * scaledWidth + x] = source[sy * width + sx]
            }
        }
        return out
    }

    private class Quantizer(pixels: IntArray, maxColors: Int) {
        private val histogram = IntArray(1 shl (QUANTIZE_WORD_WIDTH * 3))
        private val colors: IntArray
        val quantizedColors: List<Swatch>

        init {
            for (i in pixels.indices) {
                val q = quantizeFromRgb888(pixels[i])
                pixels[i] = q
                histogram[q]++
            }
            var distinct = 0
            for (color in histogram.indices) {
                if (histogram[color] > 0 && shouldIgnoreColor(approximateToRgb888(color))) histogram[color] = 0
                if (histogram[color] > 0) distinct++
            }
            colors = IntArray(distinct)
            var idx = 0
            for (color in histogram.indices) {
                if (histogram[color] > 0) colors[idx++] = color
            }
            quantizedColors = if (distinct <= maxColors) {
                colors.map { Swatch(approximateToRgb888(it), histogram[it]) }
            } else {
                quantizePixels(maxColors)
            }
        }

        private fun quantizePixels(maxColors: Int): List<Swatch> {
            val queue = PriorityQueue<Vbox>(maxColors) { a, b -> b.volume - a.volume }
            queue.offer(Vbox(0, colors.size - 1))
            while (queue.size < maxColors) {
                val vbox = queue.poll()
                if (vbox != null && vbox.canSplit()) {
                    queue.offer(vbox.splitBox())
                    queue.offer(vbox)
                } else {
                    break
                }
            }
            return queue.mapNotNull { vbox ->
                vbox.averageColor().takeUnless { shouldIgnoreColor(it.rgb) }
            }
        }

        private inner class Vbox(private val lowerIndex: Int, private var upperIndex: Int) {
            private var population = 0
            private var minRed = 0
            private var maxRed = 0
            private var minGreen = 0
            private var maxGreen = 0
            private var minBlue = 0
            private var maxBlue = 0

            init {
                fitBox()
            }

            val volume: Int
                get() = (maxRed - minRed + 1) * (maxGreen - minGreen + 1) * (maxBlue - minBlue + 1)

            fun canSplit(): Boolean = upperIndex > lowerIndex

            private fun fitBox() {
                minRed = Int.MAX_VALUE
                minGreen = Int.MAX_VALUE
                minBlue = Int.MAX_VALUE
                maxRed = Int.MIN_VALUE
                maxGreen = Int.MIN_VALUE
                maxBlue = Int.MIN_VALUE
                population = 0
                for (i in lowerIndex..upperIndex) {
                    val color = colors[i]
                    population += histogram[color]
                    val r = quantizedRed(color)
                    val g = quantizedGreen(color)
                    val b = quantizedBlue(color)
                    if (r > maxRed) maxRed = r
                    if (r < minRed) minRed = r
                    if (g > maxGreen) maxGreen = g
                    if (g < minGreen) minGreen = g
                    if (b > maxBlue) maxBlue = b
                    if (b < minBlue) minBlue = b
                }
            }

            fun splitBox(): Vbox {
                val splitPoint = findSplitPoint()
                val newBox = Vbox(splitPoint + 1, upperIndex)
                upperIndex = splitPoint
                fitBox()
                return newBox
            }

            private fun longestColorDimension(): Int {
                val redLen = maxRed - minRed
                val greenLen = maxGreen - minGreen
                val blueLen = maxBlue - minBlue
                return when {
                    redLen >= greenLen && redLen >= blueLen -> COMPONENT_RED
                    greenLen >= redLen && greenLen >= blueLen -> COMPONENT_GREEN
                    else -> COMPONENT_BLUE
                }
            }

            private fun findSplitPoint(): Int {
                val dim = longestColorDimension()
                modifySignificantOctet(colors, dim, lowerIndex, upperIndex)
                colors.sort(lowerIndex, upperIndex + 1)
                modifySignificantOctet(colors, dim, lowerIndex, upperIndex)
                val midPoint = population / 2
                var count = 0
                for (i in lowerIndex..upperIndex) {
                    count += histogram[colors[i]]
                    if (count >= midPoint) return (upperIndex - 1).coerceAtMost(i)
                }
                return lowerIndex
            }
            fun averageColor(): Swatch {
                var redSum = 0
                var greenSum = 0
                var blueSum = 0
                var totalPop = 0
                for (i in lowerIndex..upperIndex) {
                    val color = colors[i]
                    val colorPop = histogram[color]
                    totalPop += colorPop
                    redSum += colorPop * quantizedRed(color)
                    greenSum += colorPop * quantizedGreen(color)
                    blueSum += colorPop * quantizedBlue(color)
                }
                if (totalPop == 0) return Swatch(0, 0)
                val r = (redSum / totalPop.toFloat()).roundToInt()
                val g = (greenSum / totalPop.toFloat()).roundToInt()
                val b = (blueSum / totalPop.toFloat()).roundToInt()
                return Swatch(approximateToRgb888(r, g, b), totalPop)
            }
        }

        private fun shouldIgnoreColor(rgb: Int): Boolean {
            val hsl = rgbToHsl(rgb)
            return hsl[2] >= 0.95f || hsl[2] <= 0.05f
        }
    }

    private fun modifySignificantOctet(a: IntArray, dimension: Int, lower: Int, upper: Int) {
        when (dimension) {
            COMPONENT_RED -> Unit
            COMPONENT_GREEN -> for (i in lower..upper) {
                val c = a[i]
                a[i] = (quantizedGreen(c) shl (QUANTIZE_WORD_WIDTH * 2)) or
                    (quantizedRed(c) shl QUANTIZE_WORD_WIDTH) or
                    quantizedBlue(c)
            }
            COMPONENT_BLUE -> for (i in lower..upper) {
                val c = a[i]
                a[i] = (quantizedBlue(c) shl (QUANTIZE_WORD_WIDTH * 2)) or
                    (quantizedGreen(c) shl QUANTIZE_WORD_WIDTH) or
                    quantizedRed(c)
            }
        }
    }

    private fun quantizeFromRgb888(rgb: Int): Int {
        val r = modifyWordWidth((rgb shr 16) and 0xFF, 8, QUANTIZE_WORD_WIDTH)
        val g = modifyWordWidth((rgb shr 8) and 0xFF, 8, QUANTIZE_WORD_WIDTH)
        val b = modifyWordWidth(rgb and 0xFF, 8, QUANTIZE_WORD_WIDTH)
        return (r shl (QUANTIZE_WORD_WIDTH * 2)) or (g shl QUANTIZE_WORD_WIDTH) or b
    }

    private fun approximateToRgb888(r: Int, g: Int, b: Int): Int {
        val r8 = modifyWordWidth(r, QUANTIZE_WORD_WIDTH, 8)
        val g8 = modifyWordWidth(g, QUANTIZE_WORD_WIDTH, 8)
        val b8 = modifyWordWidth(b, QUANTIZE_WORD_WIDTH, 8)
        return (0xFF shl 24) or (r8 shl 16) or (g8 shl 8) or b8
    }

    private fun approximateToRgb888(color: Int): Int =
        approximateToRgb888(quantizedRed(color), quantizedGreen(color), quantizedBlue(color))

    private fun quantizedRed(color: Int): Int = (color shr (QUANTIZE_WORD_WIDTH * 2)) and QUANTIZE_WORD_MASK
    private fun quantizedGreen(color: Int): Int = (color shr QUANTIZE_WORD_WIDTH) and QUANTIZE_WORD_MASK
    private fun quantizedBlue(color: Int): Int = color and QUANTIZE_WORD_MASK

    private fun modifyWordWidth(value: Int, currentWidth: Int, targetWidth: Int): Int =
        if (targetWidth > currentWidth) value shl (targetWidth - currentWidth)
        else value shr (currentWidth - targetWidth)

    private fun rgbToHsl(rgb: Int): FloatArray {
        val r = ((rgb shr 16) and 0xFF) / 255f
        val g = ((rgb shr 8) and 0xFF) / 255f
        val b = (rgb and 0xFF) / 255f
        val max = max(r, max(g, b))
        val min = min(r, min(g, b))
        val l = (max + min) / 2f
        val d = max - min
        if (d == 0f) return floatArrayOf(0f, 0f, l)
        val s = if (l > 0.5f) d / (2f - max - min) else d / (max + min)
        val h = when (max) {
            r -> ((g - b) / d + (if (g < b) 6f else 0f)) / 6f
            g -> ((b - r) / d + 2f) / 6f
            else -> ((r - g) / d + 4f) / 6f
        }
        return floatArrayOf(h * 360f, s, l)
    }
}
