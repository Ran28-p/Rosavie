package com.blueskyran.rosavie

import java.awt.Dimension
import java.awt.Frame
import java.awt.Insets
import java.awt.Rectangle
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WindowStateTrackerTest {

    @Test
    fun `normal manual resize then maximize then restore preserves manual bounds`() {
        val tracker = WindowStateTracker(
            defaultSize = Dimension(1440, 900),
            minimumSize = Dimension(960, 620),
        )
        val initial = WindowBounds(100, 80, 1440, 900)
        assertEquals(RosavieWindowState.NORMAL, tracker.syncFromNative(Frame.NORMAL, initial))

        // Simulate manual resize & move
        val resized = WindowBounds(220, 140, 1120, 700)
        assertEquals(RosavieWindowState.NORMAL, tracker.syncFromNative(Frame.NORMAL, resized))
        assertEquals(resized, tracker.normalBounds)

        // Maximize: native bounds become full work area, must NOT overwrite normalBounds
        val maximizedBounds = WindowBounds(0, 0, 1920, 1032)
        assertEquals(RosavieWindowState.MAXIMIZED, tracker.syncFromNative(Frame.MAXIMIZED_BOTH, maximizedBounds))
        assertEquals(resized, tracker.normalBounds)

        // Restore down: resolves back to manually resized bounds
        val workArea = Rectangle(0, 0, 1920, 1032)
        assertEquals(resized, tracker.resolveRestoreBounds(workArea))
    }

    @Test
    fun `normal to minimized to normal preserves normal bounds`() {
        val tracker = WindowStateTracker()
        val normal = WindowBounds(150, 90, 1200, 760)
        tracker.syncFromNative(Frame.NORMAL, normal)

        assertEquals(RosavieWindowState.MINIMIZED, tracker.syncFromNative(Frame.ICONIFIED, normal))
        assertFalse(tracker.wasMaximizedBeforeMinimize)

        assertEquals(RosavieWindowState.NORMAL, tracker.syncFromNative(Frame.NORMAL, normal))
        assertEquals(normal, tracker.normalBounds)
    }

    @Test
    fun `maximized to minimized to maximized keeps maximized history`() {
        val tracker = WindowStateTracker()
        val normal = WindowBounds(120, 80, 1280, 800)
        tracker.syncFromNative(Frame.NORMAL, normal)

        val maxBounds = WindowBounds(0, 0, 1920, 1032)
        assertEquals(RosavieWindowState.MAXIMIZED, tracker.syncFromNative(Frame.MAXIMIZED_BOTH, maxBounds))

        assertEquals(
            RosavieWindowState.MINIMIZED,
            tracker.syncFromNative(Frame.MAXIMIZED_BOTH or Frame.ICONIFIED, maxBounds),
        )
        assertTrue(tracker.wasMaximizedBeforeMinimize)

        assertEquals(RosavieWindowState.MAXIMIZED, tracker.syncFromNative(Frame.MAXIMIZED_BOTH, maxBounds))
        assertFalse(tracker.wasMaximizedBeforeMinimize)
        assertEquals(normal, tracker.normalBounds)
    }

    @Test
    fun `computeWorkArea excludes windows taskbar on any edge`() {
        val screen = Rectangle(0, 0, 1920, 1080)
        val bottomTaskbar = Insets(0, 0, 48, 0)
        assertEquals(Rectangle(0, 0, 1920, 1032), WindowStateTracker.computeWorkArea(screen, bottomTaskbar))

        val leftTaskbar = Insets(0, 64, 0, 0)
        assertEquals(Rectangle(64, 0, 1856, 1080), WindowStateTracker.computeWorkArea(screen, leftTaskbar))

        val secondaryMonitor = Rectangle(1920, 0, 2560, 1440)
        val topTaskbar = Insets(40, 0, 0, 0)
        assertEquals(Rectangle(1920, 40, 2560, 1400), WindowStateTracker.computeWorkArea(secondaryMonitor, topTaskbar))
    }

    @Test
    fun `resolveRestoreBounds clamps off-screen bounds into work area`() {
        val tracker = WindowStateTracker(
            defaultSize = Dimension(1440, 900),
            minimumSize = Dimension(960, 620),
        )
        tracker.syncFromNative(Frame.NORMAL, WindowBounds(2500, 1200, 1300, 820))

        val workArea = Rectangle(0, 0, 1920, 1032)
        val restored = tracker.resolveRestoreBounds(workArea)
        assertTrue(restored.x >= workArea.x)
        assertTrue(restored.y >= workArea.y)
        assertTrue(restored.x + restored.width <= workArea.x + workArea.width)
        assertTrue(restored.y + restored.height <= workArea.y + workArea.height)
    }

    @Test
    fun `resolveRestoreBounds falls back to centered default when no normal bounds recorded`() {
        val tracker = WindowStateTracker(
            defaultSize = Dimension(1440, 900),
            minimumSize = Dimension(960, 620),
        )
        val workArea = Rectangle(0, 0, 1920, 1032)
        val fallback = tracker.resolveRestoreBounds(workArea)
        assertEquals(WindowBounds(240, 66, 1440, 900), fallback)
    }

    @Test
    fun `markClosed transitions state to CLOSED`() {
        val tracker = WindowStateTracker()
        tracker.markClosed()
        assertEquals(RosavieWindowState.CLOSED, tracker.state)
    }
}
