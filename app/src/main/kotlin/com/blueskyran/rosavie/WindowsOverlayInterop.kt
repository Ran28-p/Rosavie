package com.blueskyran.rosavie

import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.platform.win32.GDI32
import com.sun.jna.platform.win32.User32
import com.sun.jna.platform.win32.WinDef.HWND
import com.sun.jna.platform.win32.WinUser
import java.awt.Component
import kotlin.math.roundToInt

internal data class RoundedRegionSpec(
    val widthPx: Int,
    val heightPx: Int,
    val ellipseWidthPx: Int,
    val ellipseHeightPx: Int,
)

/** Applies tool-window styles, z-order, and rounded hit-test regions to the floating overlay on Windows. */
internal object WindowsOverlayInterop {
    private const val WS_EX_NOACTIVATE = 0x08000000
    private const val WS_EX_TOOLWINDOW = 0x00000080
    private const val GWL_EXSTYLE = -20

    internal fun computeRoundedRegion(
        width: Int,
        height: Int,
        cornerRadiusDp: Int,
        scaleX: Double = 1.0,
        scaleY: Double = 1.0,
    ): RoundedRegionSpec {
        val safeScaleX = scaleX.takeIf { it > 0.0 } ?: 1.0
        val safeScaleY = scaleY.takeIf { it > 0.0 } ?: 1.0
        val widthPx = (width * safeScaleX).roundToInt().coerceAtLeast(1)
        val heightPx = (height * safeScaleY).roundToInt().coerceAtLeast(1)
        val ellipseWidthPx = (cornerRadiusDp * 2 * safeScaleX).roundToInt().coerceIn(0, widthPx)
        val ellipseHeightPx = (cornerRadiusDp * 2 * safeScaleY).roundToInt().coerceIn(0, heightPx)
        return RoundedRegionSpec(
            widthPx = widthPx,
            heightPx = heightPx,
            ellipseWidthPx = ellipseWidthPx,
            ellipseHeightPx = ellipseHeightPx,
        )
    }

    fun keepAboveWithoutActivation(component: Component) {
        if (!isWindows() || !component.isDisplayable) return
        runCatching {
            val hwnd = HWND(Pointer(Native.getComponentID(component)))
            User32.INSTANCE.SetWindowPos(
                hwnd,
                HWND(Pointer.createConstant(-1)),
                0, 0, 0, 0,
                WinUser.SWP_NOMOVE or WinUser.SWP_NOSIZE or WinUser.SWP_NOACTIVATE,
            )
        }.onFailure { logFailure("keepAboveWithoutActivation", it) }
    }

    fun apply(component: Component) {
        if (!isWindows() || !component.isDisplayable) return
        runCatching {
            val hwnd = HWND(Pointer(Native.getComponentID(component)))
            val current = User32.INSTANCE.GetWindowLong(hwnd, GWL_EXSTYLE)
            User32.INSTANCE.SetWindowLong(
                hwnd,
                GWL_EXSTYLE,
                current or WS_EX_NOACTIVATE or WS_EX_TOOLWINDOW,
            )
            User32.INSTANCE.SetWindowPos(
                hwnd,
                HWND(Pointer.createConstant(-1)),
                0, 0, 0, 0,
                WinUser.SWP_NOMOVE or WinUser.SWP_NOSIZE or WinUser.SWP_NOACTIVATE,
            )
        }.onFailure { logFailure("apply", it) }
    }

    fun applyRoundedRegion(component: Component, cornerRadiusDp: Int) {
        if (!isWindows() || !component.isDisplayable) return
        if (component.width <= 0 || component.height <= 0) return
        runCatching {
            val hwnd = HWND(Pointer(Native.getComponentID(component)))
            val transform = component.graphicsConfiguration?.defaultTransform
            val spec = computeRoundedRegion(
                width = component.width,
                height = component.height,
                cornerRadiusDp = cornerRadiusDp,
                scaleX = transform?.scaleX ?: 1.0,
                scaleY = transform?.scaleY ?: 1.0,
            )
            val region = GDI32.INSTANCE.CreateRoundRectRgn(
                0,
                0,
                spec.widthPx,
                spec.heightPx,
                spec.ellipseWidthPx,
                spec.ellipseHeightPx,
            ) ?: error("CreateRoundRectRgn returned null")
            val applied = User32.INSTANCE.SetWindowRgn(hwnd, region, true)
            if (applied == 0) {
                // Windows only takes ownership of the HRGN when SetWindowRgn succeeds.
                GDI32.INSTANCE.DeleteObject(region)
                error("SetWindowRgn returned 0")
            }
        }.onFailure { logFailure("applyRoundedRegion", it) }
    }

    private fun isWindows(): Boolean =
        System.getProperty("os.name").contains("Windows", ignoreCase = true)

    private fun logFailure(action: String, error: Throwable) {
        System.err.println("[WindowsOverlayInterop] $action failed: ${error.message}")
        error.printStackTrace()
    }
}
