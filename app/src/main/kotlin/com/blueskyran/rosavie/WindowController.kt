package com.blueskyran.rosavie

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.awt.ComposeWindow
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowState
import java.awt.Dimension
import java.awt.Frame
import java.awt.GraphicsEnvironment
import java.awt.Insets
import java.awt.Rectangle
import java.awt.Toolkit
import java.awt.event.ComponentAdapter
import java.awt.event.ComponentEvent
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import java.awt.event.WindowStateListener
import javax.swing.SwingUtilities

internal enum class RosavieWindowState {
    NORMAL,
    MAXIMIZED,
    MINIMIZED,
    CLOSED,
}

internal data class WindowBounds(
    val x: Int,
    val y: Int,
    val width: Int,
    val height: Int,
) {
    fun isValid(minWidth: Int = 1, minHeight: Int = 1): Boolean =
        width >= minWidth && height >= minHeight

    fun toRectangle(): Rectangle = Rectangle(x, y, width, height)
}

internal class WindowStateTracker(
    private val defaultSize: Dimension = Dimension(1440, 900),
    private val minimumSize: Dimension = Dimension(960, 620),
) {
    var state: RosavieWindowState = RosavieWindowState.NORMAL
        private set

    var normalBounds: WindowBounds? = null
        private set

    var wasMaximizedBeforeMinimize: Boolean = false
        private set

    fun syncFromNative(
        extendedState: Int,
        currentBounds: WindowBounds,
        isClosed: Boolean = false,
    ): RosavieWindowState {
        if (isClosed) {
            state = RosavieWindowState.CLOSED
            return state
        }

        val isMinimized = (extendedState and Frame.ICONIFIED) != 0
        val isMaximized = (extendedState and Frame.MAXIMIZED_BOTH) != 0

        val nextState = when {
            isMinimized -> {
                if (state == RosavieWindowState.MAXIMIZED || isMaximized) {
                    wasMaximizedBeforeMinimize = true
                } else if (state == RosavieWindowState.NORMAL) {
                    wasMaximizedBeforeMinimize = false
                }
                RosavieWindowState.MINIMIZED
            }
            isMaximized -> {
                wasMaximizedBeforeMinimize = false
                RosavieWindowState.MAXIMIZED
            }
            else -> {
                wasMaximizedBeforeMinimize = false
                RosavieWindowState.NORMAL
            }
        }

        state = nextState
        if (nextState == RosavieWindowState.NORMAL && currentBounds.isValid(minimumSize.width, minimumSize.height)) {
            normalBounds = currentBounds
        }
        return state
    }

    fun captureNormalBoundsIfNormal(currentBounds: WindowBounds) {
        if (state == RosavieWindowState.NORMAL && currentBounds.isValid(minimumSize.width, minimumSize.height)) {
            normalBounds = currentBounds
        }
    }

    fun resolveRestoreBounds(workArea: Rectangle): WindowBounds {
        val saved = normalBounds
        if (saved != null && saved.isValid(minimumSize.width, minimumSize.height)) {
            return clampBoundsToWorkArea(saved, workArea, minimumSize)
        }
        val width = defaultSize.width.coerceIn(minimumSize.width, workArea.width.coerceAtLeast(minimumSize.width))
        val height = defaultSize.height.coerceIn(minimumSize.height, workArea.height.coerceAtLeast(minimumSize.height))
        val x = workArea.x + ((workArea.width - width) / 2).coerceAtLeast(0)
        val y = workArea.y + ((workArea.height - height) / 2).coerceAtLeast(0)
        return WindowBounds(x = x, y = y, width = width, height = height)
    }

    fun markClosed() {
        state = RosavieWindowState.CLOSED
    }

    companion object {
        fun computeWorkArea(screenBounds: Rectangle, screenInsets: Insets): Rectangle {
            val left = screenInsets.left.coerceAtLeast(0)
            val top = screenInsets.top.coerceAtLeast(0)
            val right = screenInsets.right.coerceAtLeast(0)
            val bottom = screenInsets.bottom.coerceAtLeast(0)
            return Rectangle(
                screenBounds.x + left,
                screenBounds.y + top,
                (screenBounds.width - left - right).coerceAtLeast(1),
                (screenBounds.height - top - bottom).coerceAtLeast(1),
            )
        }

        fun clampBoundsToWorkArea(
            bounds: WindowBounds,
            workArea: Rectangle,
            minimumSize: Dimension,
        ): WindowBounds {
            val maxW = workArea.width.coerceAtLeast(minimumSize.width)
            val maxH = workArea.height.coerceAtLeast(minimumSize.height)
            val width = bounds.width.coerceIn(minimumSize.width, maxW)
            val height = bounds.height.coerceIn(minimumSize.height, maxH)
            val minX = workArea.x
            val maxX = (workArea.x + workArea.width - width).coerceAtLeast(minX)
            val minY = workArea.y
            val maxY = (workArea.y + workArea.height - height).coerceAtLeast(minY)
            return WindowBounds(
                x = bounds.x.coerceIn(minX, maxX),
                y = bounds.y.coerceIn(minY, maxY),
                width = width,
                height = height,
            )
        }
    }
}

internal class WindowController(
    private val window: ComposeWindow,
    private val composeWindowState: WindowState,
    private val onExitApplication: () -> Unit,
    defaultSize: Dimension = Dimension(1440, 900),
    private val minimumSize: Dimension = Dimension(960, 620),
) {
    private val tracker = WindowStateTracker(defaultSize = defaultSize, minimumSize = minimumSize)

    var currentState by mutableStateOf(RosavieWindowState.NORMAL)
        private set

    private var disposed = false
    private var restoringNormalBounds = false

    private val windowStateListener = WindowStateListener {
        syncFromWindow()
    }

    private val componentListener = object : ComponentAdapter() {
        override fun componentResized(e: ComponentEvent) {
            if (!restoringNormalBounds) {
                syncFromWindow()
            }
        }

        override fun componentMoved(e: ComponentEvent) {
            if (!restoringNormalBounds) {
                syncFromWindow()
            }
        }
    }

    private val windowListener = object : WindowAdapter() {
        override fun windowIconified(e: WindowEvent) {
            syncFromWindow()
        }

        override fun windowDeiconified(e: WindowEvent) {
            syncFromWindow()
        }

        override fun windowClosed(e: WindowEvent) {
            tracker.markClosed()
            currentState = RosavieWindowState.CLOSED
        }
    }

    init {
        window.minimumSize = minimumSize
        window.addWindowStateListener(windowStateListener)
        window.addComponentListener(componentListener)
        window.addWindowListener(windowListener)
        syncFromWindow()
    }

    fun syncFromWindow() {
        if (disposed) return
        val bounds = WindowBounds(window.x, window.y, window.width, window.height)
        val synced = tracker.syncFromNative(
            extendedState = window.extendedState,
            currentBounds = bounds,
            isClosed = currentState == RosavieWindowState.CLOSED && !window.isDisplayable,
        )
        currentState = synced
        window.undecoratedResizerThickness = if (synced == RosavieWindowState.MAXIMIZED) 0.dp else 8.dp
    }

    fun minimize() {
        if (disposed || currentState == RosavieWindowState.CLOSED) return
        tracker.captureNormalBoundsIfNormal(WindowBounds(window.x, window.y, window.width, window.height))
        composeWindowState.isMinimized = true
        window.extendedState = window.extendedState or Frame.ICONIFIED
        syncFromWindow()
    }

    fun maximize() {
        if (disposed || currentState == RosavieWindowState.CLOSED) return
        tracker.captureNormalBoundsIfNormal(WindowBounds(window.x, window.y, window.width, window.height))
        val workArea = currentWorkArea()
        window.maximizedBounds = workArea
        composeWindowState.isMinimized = false
        composeWindowState.placement = WindowPlacement.Maximized
        window.extendedState = (window.extendedState and Frame.ICONIFIED.inv()) or Frame.MAXIMIZED_BOTH
        syncFromWindow()
    }

    fun restoreDown() {
        if (disposed || currentState == RosavieWindowState.CLOSED) return
        val target = tracker.resolveRestoreBounds(currentWorkArea())
        restoringNormalBounds = true
        try {
            composeWindowState.isMinimized = false
            composeWindowState.placement = WindowPlacement.Floating
            window.extendedState = window.extendedState and Frame.MAXIMIZED_BOTH.inv() and Frame.ICONIFIED.inv()
            window.bounds = target.toRectangle()
            composeWindowState.size = DpSize(target.width.dp, target.height.dp)
            composeWindowState.position = WindowPosition.Absolute(target.x.dp, target.y.dp)
        } finally {
            SwingUtilities.invokeLater {
                if (!disposed) {
                    if ((window.extendedState and Frame.MAXIMIZED_BOTH) == 0 &&
                        (window.bounds.width != target.width || window.bounds.height != target.height ||
                            window.bounds.x != target.x || window.bounds.y != target.y)
                    ) {
                        window.bounds = target.toRectangle()
                    }
                    restoringNormalBounds = false
                    syncFromWindow()
                } else {
                    restoringNormalBounds = false
                }
            }
        }
    }

    fun toggleMaximize() {
        if (currentState == RosavieWindowState.MAXIMIZED) {
            restoreDown()
        } else {
            maximize()
        }
    }

    fun restoreFromTray() {
        if (disposed || currentState == RosavieWindowState.CLOSED) return
        SwingUtilities.invokeLater {
            if (disposed) return@invokeLater
            composeWindowState.isMinimized = false
            window.extendedState = window.extendedState and Frame.ICONIFIED.inv()
            window.isVisible = true
            window.toFront()
            window.requestFocus()
            syncFromWindow()
        }
    }

    fun close() {
        if (disposed) return
        tracker.markClosed()
        currentState = RosavieWindowState.CLOSED
        dispose()
        onExitApplication()
    }

    fun dispose() {
        if (disposed) return
        disposed = true
        window.removeWindowStateListener(windowStateListener)
        window.removeComponentListener(componentListener)
        window.removeWindowListener(windowListener)
    }

    private fun currentWorkArea(): Rectangle {
        val gc = window.graphicsConfiguration
            ?: GraphicsEnvironment.getLocalGraphicsEnvironment().defaultScreenDevice.defaultConfiguration
        val screenBounds = gc.bounds
        val insets = Toolkit.getDefaultToolkit().getScreenInsets(gc)
        return WindowStateTracker.computeWorkArea(screenBounds, insets)
    }
}
