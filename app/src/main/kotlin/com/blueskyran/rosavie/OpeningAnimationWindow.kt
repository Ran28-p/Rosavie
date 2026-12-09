package com.blueskyran.rosavie

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.rememberWindowState
import java.awt.GraphicsDevice
import java.awt.GraphicsEnvironment
import kotlinx.coroutines.delay

@Composable
internal fun OpeningAnimationWindow(onAnimationComplete: () -> Unit) {
    val supportsPerPixel = remember {
        try {
            GraphicsEnvironment.getLocalGraphicsEnvironment()
                .defaultScreenDevice
                .isWindowTranslucencySupported(GraphicsDevice.WindowTranslucency.PERPIXEL_TRANSLUCENT)
        } catch (_: Exception) {
            false
        }
    }

    val windowState = rememberWindowState(
        position = WindowPosition(Alignment.Center),
        size = DpSize(480.dp, 360.dp),
    )

    var animationFinished by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(6000)
        animationFinished = true
    }

    LaunchedEffect(animationFinished) {
        if (animationFinished) {
            onAnimationComplete()
        }
    }

    Window(
        onCloseRequest = onAnimationComplete,
        state = windowState,
        transparent = supportsPerPixel,
        undecorated = true,
        title = "",
        resizable = false,
        visible = true,
    ) {
        RosavieLogoAnimation()
    }
}