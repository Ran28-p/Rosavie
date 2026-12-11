package com.blueskyran.rosavie

import androidx.compose.ui.graphics.luminance
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ArtworkPaletteTest {
    @Test
    fun `empty pixel buffer returns default palette`() {
        assertEquals(ArtworkPalette.Default, ArtworkPaletteExtractor.fromPixels(IntArray(0), 0, 0))
    }

    @Test
    fun `solid saturated image produces dark background and high contrast accent`() {
        val width = 32
        val height = 32
        val vibrantCoral = (0xFF shl 24) or (0xE8 shl 16) or (0x5D shl 8) or 0x75
        val pixels = IntArray(width * height) { vibrantCoral }

        val palette = ArtworkPaletteExtractor.fromPixels(pixels, width, height)

        assertTrue(palette.background.luminance() < 0.15f)
        assertTrue(
            ArtworkPaletteExtractor.contrastRatio(palette.accent, palette.background) >= 4.2f,
            "Expected accent/background contrast >= 4.2",
        )
    }

    @Test
    fun `invalid encoded bytes fall back to default palette`() {
        val result = ArtworkPaletteExtractor.fromEncodedBytes(byteArrayOf(1, 2, 3, 4))
        assertEquals(ArtworkPalette.Default, result)
    }
}
