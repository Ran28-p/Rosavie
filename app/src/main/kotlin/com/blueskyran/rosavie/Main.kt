package com.blueskyran.rosavie

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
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
    val windowState = rememberWindowState(size = DpSize(1344.dp, 756.dp))
    var windowVisible by remember { mutableStateOf(true) }
    var activeWindowController by remember { mutableStateOf<WindowController?>(null) }
    LaunchedEffect(Unit) {
        WindowsDesktopIntegration.installTray(
            onShow = {
                windowVisible = true
                val controller = activeWindowController
                if (controller != null) {
                    controller.restoreFromTray()
                } else {
                    windowState.isMinimized = false
                }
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
            val controller = remember(window, windowState) {
                window.minimumSize = java.awt.Dimension(960, 640)
                WindowController(
                    window = window,
                    composeWindowState = windowState,
                    onExitApplication = ::exitApplication,
                )
            }
            DisposableEffect(controller) {
                activeWindowController = controller
                onDispose {
                    if (activeWindowController === controller) {
                        activeWindowController = null
                    }
                    controller.dispose()
                }
            }
            RosavieStartupHost(
                isMaximized = controller.currentState == RosavieWindowState.MAXIMIZED,
                isMinimized = controller.currentState == RosavieWindowState.MINIMIZED,
                onMinimize = controller::minimize,
                onToggleMaximize = controller::toggleMaximize,
                onCloseWindow = controller::close,
            )
        }
    }
}
