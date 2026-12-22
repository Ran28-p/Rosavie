package com.blueskyran.rosavie

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
internal fun AudioSpectrumVisualizer(
    bars: FloatArray,
    isPlaying: Boolean,
    accentColor: Color,
    secondaryColor: Color = accentColor.copy(alpha = 0.45f),
    modifier: Modifier = Modifier,
    height: Dp = 44.dp,
) {
    val barCount = bars.size.coerceAtLeast(1)
    val animated = Array(barCount) { i ->
        val target = if (isPlaying) bars.getOrElse(i) { 0f }.coerceIn(0.04f, 1f) else 0.04f
        val state by animateFloatAsState(
            targetValue = target,
            animationSpec = tween(durationMillis = 75),
            label = "spectrumBar$i",
        )
        state
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(height),
    ) {
        val gapPx = 3.dp.toPx()
        val totalGap = gapPx * (barCount - 1)
        val barWidth = ((size.width - totalGap) / barCount).coerceAtLeast(2f)
        val corner = CornerRadius(barWidth / 2f, barWidth / 2f)
        val brush = Brush.verticalGradient(listOf(accentColor, secondaryColor))

        for (i in 0 until barCount) {
            val h = (size.height * animated[i]).coerceAtLeast(3f)
            val x = i * (barWidth + gapPx)
            val y = size.height - h
            drawRoundRect(
                brush = brush,
                topLeft = Offset(x, y),
                size = Size(barWidth, h),
                cornerRadius = corner,
            )
        }
    }
}
