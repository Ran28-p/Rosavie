package com.blueskyran.rosavie

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

fun main() = application {
    var showOpening by remember { mutableStateOf(true) }
    val windowState = rememberWindowState(size = DpSize(1440.dp, 900.dp))
    var windowVisible by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        WindowsDesktopIntegration.installTray(
            onShow = {
                windowVisible = true
                windowState.isMinimized = false
            },
            onExit = ::exitApplication,
        )
    }
    DisposableEffect(Unit) {
        onDispose { WindowsDesktopIntegration.removeTray() }
    }
    if (showOpening) {
        OpeningAnimationWindow(
            onAnimationComplete = { showOpening = false },
        )
    } else {
        Window(
            visible = windowVisible,
            onCloseRequest = { windowVisible = false },
            title = RosavieBranding.DISPLAY_NAME,
            state = windowState,
            undecorated = true,
            resizable = true,
        ) {
            RosavieStartupHost(
                isMaximized = windowState.placement == WindowPlacement.Maximized,
                isMinimized = windowState.isMinimized,
                onMinimize = { windowState.isMinimized = true },
                onToggleMaximize = {
                    windowState.placement = if (windowState.placement == WindowPlacement.Maximized) {
                        WindowPlacement.Floating
                    } else {
                        WindowPlacement.Maximized
                    }
                },
                onCloseWindow = ::exitApplication,
            )
        }
    }
}
