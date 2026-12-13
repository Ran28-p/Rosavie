package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals

class WindowsOverlayInteropTest {
    @Test
    fun `computes rounded region dimensions at 100 percent scale`() {
        val spec = WindowsOverlayInterop.computeRoundedRegion(
            width = 410,
            height = 76,
            cornerRadiusDp = 20,
            scaleX = 1.0,
            scaleY = 1.0,
        )

        assertEquals(410, spec.widthPx)
        assertEquals(76, spec.heightPx)
        assertEquals(40, spec.ellipseWidthPx)
        assertEquals(40, spec.ellipseHeightPx)
    }

    @Test
    fun `scales rounded region dimensions for HiDPI displays`() {
        val spec = WindowsOverlayInterop.computeRoundedRegion(
            width = 480,
            height = 112,
            cornerRadiusDp = 24,
            scaleX = 1.5,
            scaleY = 1.5,
        )

        assertEquals(720, spec.widthPx)
        assertEquals(168, spec.heightPx)
        assertEquals(72, spec.ellipseWidthPx)
        assertEquals(72, spec.ellipseHeightPx)
    }

    @Test
    fun `clamps ellipse dimensions and falls back on non-positive scale`() {
        val spec = WindowsOverlayInterop.computeRoundedRegion(
            width = 30,
            height = 20,
            cornerRadiusDp = 24,
            scaleX = 0.0,
            scaleY = -1.0,
        )

        assertEquals(30, spec.widthPx)
        assertEquals(20, spec.heightPx)
        assertEquals(30, spec.ellipseWidthPx)
        assertEquals(20, spec.ellipseHeightPx)
    }
}
