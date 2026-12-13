package com.blueskyran.rosavie

import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.platform.win32.User32
import com.sun.jna.platform.win32.WinDef.HWND
import com.sun.jna.platform.win32.WinUser
import java.awt.Component

/** Applies non-activating, tool-window styles to the floating overlay on Windows. */
internal object WindowsOverlayInterop {
    private const val WS_EX_NOACTIVATE = 0x08000000
    private const val WS_EX_TOOLWINDOW = 0x00000080
    private const val GWL_EXSTYLE = -20

    fun keepAboveWithoutActivation(component: Component) {
        if (!System.getProperty("os.name").contains("Windows", ignoreCase = true)) return
        if (!component.isDisplayable) return
        runCatching {
            val hwnd = HWND(Pointer(Native.getComponentID(component)))
            User32.INSTANCE.SetWindowPos(
                hwnd,
                HWND(Pointer.createConstant(-1)),
                0, 0, 0, 0,
                WinUser.SWP_NOMOVE or WinUser.SWP_NOSIZE or WinUser.SWP_NOACTIVATE,
            )
        }
    }

    fun apply(component: Component) {
        if (!System.getProperty("os.name").contains("Windows", ignoreCase = true)) return
        if (!component.isDisplayable) return
        runCatching {
            val hwnd = HWND(Pointer(Native.getComponentID(component)))
            val current = User32.INSTANCE.GetWindowLong(hwnd, GWL_EXSTYLE)
            User32.INSTANCE.SetWindowLong(hwnd, GWL_EXSTYLE, current or WS_EX_NOACTIVATE or WS_EX_TOOLWINDOW)
            User32.INSTANCE.SetWindowPos(
                hwnd,
                HWND(Pointer.createConstant(-1)),
                0, 0, 0, 0,
                WinUser.SWP_NOMOVE or WinUser.SWP_NOSIZE or WinUser.SWP_NOACTIVATE,
            )
        }
    }
}
