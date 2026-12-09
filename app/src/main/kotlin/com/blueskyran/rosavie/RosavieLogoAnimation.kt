package com.blueskyran.rosavie

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
internal fun RosavieLogoAnimation() {
    var logoDrawProgress by remember { mutableFloatStateOf(0f) }
    var brandAlpha by remember { mutableFloatStateOf(0f) }
    var brandOffset by remember { mutableFloatStateOf(30f) }
    var taglineAlpha by remember { mutableFloatStateOf(0f) }
    var taglineOffset by remember { mutableFloatStateOf(30f) }
    var fadeOutProgress by remember { mutableFloatStateOf(0f) }
    
    val infiniteTransition = rememberInfiniteTransition(label = "glowTransition")
    val glowPulse by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "glowPulse",
    )

    val rPath = remember {
        Path().apply {
            moveTo(0.22f, 0.88f)
            lineTo(0.22f, 0.14f)
            cubicTo(0.22f, 0.14f, 0.76f, 0.12f, 0.76f, 0.34f)
            cubicTo(0.76f, 0.52f, 0.48f, 0.52f, 0.22f, 0.52f)
            moveTo(0.42f, 0.52f)
            lineTo(0.80f, 0.88f)
        }
    }

    val sparkles = remember {
        listOf(
            Offset(0.12f, 0.25f),
            Offset(0.88f, 0.18f),
            Offset(0.92f, 0.72f),
            Offset(0.08f, 0.75f),
            Offset(0.72f, 0.85f),
            Offset(0.35f, 0.12f),
        )
    }

    LaunchedEffect(Unit) {
        logoDrawProgress = 0f
        var elapsed = 0L
        val startTime = System.currentTimeMillis()
        while (elapsed < 1500) {
            elapsed = System.currentTimeMillis() - startTime
            logoDrawProgress = (elapsed / 1500f).coerceIn(0f, 1f)
            delay(16)
        }
        
        delay(800)
        
        brandAlpha = 0f
        brandOffset = 30f
        val brandStart = System.currentTimeMillis()
        while (true) {
            elapsed = System.currentTimeMillis() - brandStart
            val progress = (elapsed / 800f).coerceIn(0f, 1f)
            val eased = 1f - (1f - progress) * (1f - progress)
            brandAlpha = eased
            brandOffset = 30f * (1f - eased)
            if (progress >= 1f) break
            delay(16)
        }
        
        taglineAlpha = 0f
        taglineOffset = 30f
        val taglineStart = System.currentTimeMillis()
        while (true) {
            elapsed = System.currentTimeMillis() - taglineStart
            val progress = (elapsed / 600f).coerceIn(0f, 1f)
            val eased = 1f - (1f - progress) * (1f - progress)
            taglineAlpha = eased
            taglineOffset = 30f * (1f - eased)
            if (progress >= 1f) break
            delay(16)
        }
        
        delay(1300)
        
        fadeOutProgress = 0f
        val fadeStart = System.currentTimeMillis()
        while (true) {
            elapsed = System.currentTimeMillis() - fadeStart
            val progress = (elapsed / 1000f).coerceIn(0f, 1f)
            val eased = progress * progress
            fadeOutProgress = eased
            if (progress >= 1f) break
            delay(16)
        }
    }

    val combinedAlpha = (1f - fadeOutProgress).coerceIn(0f, 1f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Transparent)
            .graphicsLayer { alpha = combinedAlpha }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            val centerX = width / 2f
            val centerY = height / 2f - 40.dp.toPx()
            
            val logoSize = minOf(width, height) * 0.55f
            val scale = logoSize / 200f
            
            val strokeWidth = 10.dp.toPx() * scale
            val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            
            val strokeBrush = Brush.linearGradient(
                colors = listOf(
                    RosavieColors.peachGlow,
                    RosavieColors.blushRose,
                    RosavieColors.sunsetCoral
                ),
                start = Offset(centerX - logoSize * 0.5f, centerY - logoSize * 0.5f),
                end = Offset(centerX + logoSize * 0.5f, centerY + logoSize * 0.5f)
            )

            drawGlowAndSparkles(centerX, centerY, logoSize, scale, glowPulse, combinedAlpha, logoDrawProgress, sparkles)
            drawAnimatedRPath(rPath, centerX, centerY, logoSize, stroke, strokeBrush, logoDrawProgress)
        }

        BrandTextContent(brandAlpha, brandOffset, taglineAlpha, taglineOffset, combinedAlpha)
    }
}

private fun DrawScope.drawGlowAndSparkles(
    centerX: Float,
    centerY: Float,
    logoSize: Float,
    scale: Float,
    glowPulse: Float,
    combinedAlpha: Float,
    logoDrawProgress: Float,
    sparkles: List<Offset>,
) {
    val glowAlpha = (0.25f + 0.15f * glowPulse) * combinedAlpha
    val glowRadius = logoSize * 0.65f
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                RosavieColors.blushRose.copy(alpha = glowAlpha * 0.5f),
                RosavieColors.peachGlow.copy(alpha = glowAlpha * 0.3f),
                Color.Transparent,
            ),
            center = Offset(centerX, centerY),
            radius = glowRadius,
        ),
        radius = glowRadius,
        center = Offset(centerX, centerY),
    )

    val outerGlowAlpha = (0.1f + 0.08f * glowPulse) * combinedAlpha
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                RosavieColors.blushRose.copy(alpha = outerGlowAlpha),
                Color.Transparent,
            ),
            center = Offset(centerX, centerY),
            radius = glowRadius * 1.4f,
        ),
        radius = glowRadius * 1.4f,
        center = Offset(centerX, centerY),
    )

    sparkles.forEachIndexed { index, offset ->
        val sparkleProgress = (logoDrawProgress - index * 0.08f).coerceIn(0f, 1f)
        val sparkleAlpha = sparkleProgress * combinedAlpha * (0.6f + 0.4f * glowPulse)
        if (sparkleAlpha > 0.01f) {
            val x = centerX + (offset.x - 0.5f) * logoSize
            val y = centerY + (offset.y - 0.5f) * logoSize
            val sparkleSize = (2.5f + (index % 3) * 1.2f) * scale

            drawLine(
                color = RosavieColors.cloudCream.copy(alpha = sparkleAlpha),
                start = Offset(x - sparkleSize * 2.5f, y),
                end = Offset(x + sparkleSize * 2.5f, y),
                strokeWidth = 1.5.dp.toPx(),
                cap = StrokeCap.Round,
            )
            drawLine(
                color = RosavieColors.cloudCream.copy(alpha = sparkleAlpha),
                start = Offset(x, y - sparkleSize * 2.5f),
                end = Offset(x, y + sparkleSize * 2.5f),
                strokeWidth = 1.5.dp.toPx(),
                cap = StrokeCap.Round,
            )
            drawLine(
                color = RosavieColors.peachGlow.copy(alpha = sparkleAlpha * 0.7f),
                start = Offset(x - sparkleSize * 1.8f, y - sparkleSize * 1.8f),
                end = Offset(x + sparkleSize * 1.8f, y + sparkleSize * 1.8f),
                strokeWidth = 1.dp.toPx(),
                cap = StrokeCap.Round,
            )
        }
    }
}

private fun DrawScope.drawAnimatedRPath(
    rPath: Path,
    centerX: Float,
    centerY: Float,
    logoSize: Float,
    stroke: Stroke,
    strokeBrush: Brush,
    logoDrawProgress: Float,
) {
    val transformedPath = Path().apply {
        addPath(rPath)
        val matrix = Matrix()
        matrix.scale(logoSize, logoSize)
        transform(matrix)
        translate(Offset(centerX - logoSize * 0.5f, centerY - logoSize * 0.5f))
    }

    val pathMeasure = PathMeasure()
    pathMeasure.setPath(transformedPath, false)
    val totalLength = pathMeasure.length

    if (logoDrawProgress > 0f && logoDrawProgress < 1f) {
        val trimmedPath = Path()
        pathMeasure.getSegment(0f, totalLength * logoDrawProgress, trimmedPath, true)
        drawPath(
            path = trimmedPath,
            brush = strokeBrush,
            style = stroke,
        )
    } else if (logoDrawProgress >= 1f) {
        drawPath(
            path = transformedPath,
            brush = strokeBrush,
            style = stroke,
        )
    }
}

@Composable
private fun BrandTextContent(
    brandAlpha: Float,
    brandOffset: Float,
    taglineAlpha: Float,
    taglineOffset: Float,
    combinedAlpha: Float,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 40.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = RosavieBranding.DISPLAY_NAME,
            color = RosavieColors.cloudCream.copy(alpha = brandAlpha * combinedAlpha),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .graphicsLayer {
                    alpha = brandAlpha * combinedAlpha
                    translationY = brandOffset
                }
                .padding(top = 120.dp),
        )

        Text(
            text = RosavieBranding.TAGLINE,
            color = RosavieColors.mutedRose.copy(alpha = taglineAlpha * combinedAlpha),
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .graphicsLayer {
                    alpha = taglineAlpha * combinedAlpha
                    translationY = taglineOffset
                }
                .padding(top = 8.dp),
        )
    }
}