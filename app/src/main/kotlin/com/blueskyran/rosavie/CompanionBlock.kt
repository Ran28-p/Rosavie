package com.blueskyran.rosavie

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.TooltipArea
import androidx.compose.foundation.TooltipPlacement
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asComposeImageBitmap
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.Canvas as SkiaCanvas
import org.jetbrains.skia.Image as SkiaImage
import org.jetbrains.skia.Rect as SkiaRect
import java.nio.file.Files
import java.nio.file.Path as JPath
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.roundToInt

internal enum class RovieVoiceState(val key: String) {
    IDLE("idle"),
    LISTENING("listening"),
    THINKING("thinking"),
    SPEAKING("speaking"),
    HAPPY("happy"),
    ERROR("error"),
}

internal enum class BubbleTailDirection(val id: String, val label: String) {
    BOTTOM_LEFT("BottomLeft", "Bottom Left"),
    BOTTOM_RIGHT("BottomRight", "Bottom Right"),
    LEFT("Left", "Left"),
    BOTTOM("Bottom", "Bottom");

    companion object {
        fun fromId(id: String): BubbleTailDirection =
            entries.firstOrNull { it.id.equals(id, ignoreCase = true) } ?: BOTTOM_LEFT
    }
}

internal data class CompanionAnchor(val x: Float, val y: Float)

internal data class CompanionHeadCrop(val x: Float, val y: Float, val size: Float)

internal data class CompanionManifest(
    val id: String,
    val name: String,
    val anchor: CompanionAnchor,
    val tail: BubbleTailDirection,
    val headCrop: CompanionHeadCrop,
    val states: Map<String, String>,
    val isCustomFile: Boolean = false,
) {
    fun imagePathFor(voiceState: RovieVoiceState): String =
        states[voiceState.key] ?: states[RovieVoiceState.IDLE.key].orEmpty()
}

internal object CompanionCatalog {
    val builtIn: List<CompanionManifest> = listOf(
        CompanionManifest(
            id = "rovie_default",
            name = "Rovie Cozy",
            anchor = CompanionAnchor(0.65f, 0.05f),
            tail = BubbleTailDirection.BOTTOM_LEFT,
            headCrop = CompanionHeadCrop(0.22f, 0.05f, 0.56f),
            states = mapOf(
                "idle" to "themes/companions/rovie_default.png",
                "happy" to "themes/companions/rovie_happy.png",
            ),
        ),
        CompanionManifest(
            id = "rovie_love",
            name = "Rovie Love",
            anchor = CompanionAnchor(0.65f, 0.05f),
            tail = BubbleTailDirection.BOTTOM_LEFT,
            headCrop = CompanionHeadCrop(0.16f, 0.06f, 0.68f),
            states = mapOf("idle" to "themes/companions/rovie_love.png"),
        ),
        CompanionManifest(
            id = "rovie_happy",
            name = "Rovie Happy",
            anchor = CompanionAnchor(0.65f, 0.05f),
            tail = BubbleTailDirection.BOTTOM_LEFT,
            headCrop = CompanionHeadCrop(0.16f, 0.06f, 0.68f),
            states = mapOf("idle" to "themes/companions/rovie_happy.png"),
        ),
        CompanionManifest(
            id = "rovie_shy",
            name = "Rovie Shy",
            anchor = CompanionAnchor(0.65f, 0.05f),
            tail = BubbleTailDirection.BOTTOM_LEFT,
            headCrop = CompanionHeadCrop(0.16f, 0.06f, 0.68f),
            states = mapOf("idle" to "themes/companions/rovie_shy.png"),
        ),
        CompanionManifest(
            id = "rovie_wink",
            name = "Rovie Wink",
            anchor = CompanionAnchor(0.65f, 0.05f),
            tail = BubbleTailDirection.BOTTOM_LEFT,
            headCrop = CompanionHeadCrop(0.16f, 0.06f, 0.68f),
            states = mapOf("idle" to "themes/companions/rovie_wink.png"),
        ),
    )

    fun resolve(spec: ThemeSpec): CompanionManifest {
        val found = builtIn.firstOrNull { it.id == spec.companionId }
        if (found != null) return found
        val path = spec.companionId
        return if (path.startsWith("custom:") || Files.isRegularFile(JPath.of(path))) {
            val cleanPath = path.removePrefix("custom:")
            CompanionManifest(
                id = spec.companionId,
                name = "Custom Chibi",
                anchor = CompanionAnchor(0.65f, 0.05f),
                tail = BubbleTailDirection.fromId(spec.tailDirection),
                headCrop = CompanionHeadCrop(
                    spec.customCompanionCropX,
                    spec.customCompanionCropY,
                    spec.customCompanionCropSize,
                ),
                states = mapOf("idle" to cleanPath),
                isCustomFile = true,
            )
        } else {
            builtIn.first()
        }
    }
}

internal object ThemeImageCache {
    private val bitmapCache = ConcurrentHashMap<String, ImageBitmap>()
    private val avatarCache = ConcurrentHashMap<String, ImageBitmap>()

    fun loadBitmap(path: String, isCustomFile: Boolean): ImageBitmap? {
        if (path.isBlank()) return null
        val key = "${if (isCustomFile) "file" else "res"}:$path"
        bitmapCache[key]?.let { return it }
        val loaded = runCatching {
            val bytes = if (isCustomFile) {
                val p = JPath.of(path)
                if (!Files.isRegularFile(p)) return null
                Files.readAllBytes(p)
            } else {
                val stream = ThemeImageCache::class.java.classLoader.getResourceAsStream(path) ?: return null
                stream.use { it.readBytes() }
            }
            val img = SkiaImage.makeFromEncoded(bytes)
            try {
                img.toComposeImageBitmap()
            } finally {
                img.close()
            }
        }.getOrNull() ?: return null
        bitmapCache[key] = loaded
        return loaded
    }

    fun loadCroppedAvatar(
        path: String,
        isCustomFile: Boolean,
        crop: CompanionHeadCrop,
    ): ImageBitmap? {
        if (path.isBlank()) return null
        val key = "${if (isCustomFile) "file" else "res"}:$path:${crop.x}:${crop.y}:${crop.size}"
        avatarCache[key]?.let { return it }
        val loaded = runCatching {
            val bytes = if (isCustomFile) {
                val p = JPath.of(path)
                if (!Files.isRegularFile(p)) return null
                Files.readAllBytes(p)
            } else {
                val stream = ThemeImageCache::class.java.classLoader.getResourceAsStream(path) ?: return null
                stream.use { it.readBytes() }
            }
            val img = SkiaImage.makeFromEncoded(bytes)
            try {
                val w = img.width.toFloat()
                val h = img.height.toFloat()
                val cropSizePx = (crop.size.coerceIn(0.1f, 1f) * minOf(w, h)).roundToInt().coerceAtLeast(16)
                val srcX = (crop.x.coerceIn(0f, 0.9f) * w).coerceIn(0f, (w - cropSizePx).coerceAtLeast(0f))
                val srcY = (crop.y.coerceIn(0f, 0.9f) * h).coerceIn(0f, (h - cropSizePx).coerceAtLeast(0f))
                val dst = Bitmap().apply { allocN32Pixels(cropSizePx, cropSizePx) }
                SkiaCanvas(dst).drawImageRect(
                    img,
                    SkiaRect.makeXYWH(srcX, srcY, cropSizePx.toFloat(), cropSizePx.toFloat()),
                    SkiaRect.makeWH(cropSizePx.toFloat(), cropSizePx.toFloat()),
                )
                dst.asComposeImageBitmap()
            } finally {
                img.close()
            }
        }.getOrNull() ?: return null
        avatarCache[key] = loaded
        return loaded
    }
}

@Composable
internal fun CompanionBlock(
    spec: ThemeSpec,
    voiceState: RovieVoiceState = RovieVoiceState.IDLE,
    isMinimized: Boolean = false,
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val manifest = remember(spec) { CompanionCatalog.resolve(spec) }
    val imagePath = manifest.imagePathFor(voiceState)
    val bitmap = remember(imagePath, manifest.isCustomFile) {
        ThemeImageCache.loadBitmap(imagePath, manifest.isCustomFile)
    }
    val companionTransition = rememberInfiniteTransition(label = "companion-motion")
    val companionPhase by companionTransition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "companion-phase",
    )
    val bubbleTransition = rememberInfiniteTransition(label = "speech-bubble-motion")
    val bubblePhase by bubbleTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "speech-bubble-phase",
    )
    val motionEnabled = spec.animationEnabled && !isMinimized
    val sway = if (motionEnabled) companionPhase * 3f else 0f
    val tilt = if (motionEnabled) companionPhase * 1.5f else 0f
    val bubbleGlow = if (motionEnabled) 0.6f + bubblePhase * 0.4f else 1f

    BoxWithConstraints(
        modifier = modifier
            .size(width = 184.dp, height = 176.dp)
            .clickable(onClick = onClick),
    ) {
        val density = LocalDensity.current
        val blockW = with(density) { 184.dp.toPx() }
        val blockH = with(density) { 176.dp.toPx() }
        val charW = with(density) { 132.dp.toPx() }
        val charH = with(density) { 120.dp.toPx() }
        val bubbleMaxW = with(density) { 112.dp.toPx() }
        val bubbleMaxH = with(density) { 56.dp.toPx() }

        // CompanionCharacter: bottom-start 132x120dp zone
        CompanionCharacter(
            bitmap = bitmap,
            name = manifest.name,
            sway = sway,
            tilt = tilt,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .size(width = 132.dp, height = 120.dp),
        )

        // SpeechBubble: anchored relative to character frame, coerced inside CompanionBlock top zone
        val charTop = blockH - charH
        val anchorPxX = manifest.anchor.x.coerceIn(0f, 1f) * charW
        val anchorPxY = charTop + manifest.anchor.y.coerceIn(0f, 1f) * charH
        val targetX = (anchorPxX - bubbleMaxW * 0.25f).coerceIn(0f, (blockW - bubbleMaxW).coerceAtLeast(0f))
        val targetY = (anchorPxY - bubbleMaxH - with(density) { 4.dp.toPx() })
            .coerceIn(0f, (charTop - with(density) { 2.dp.toPx() }).coerceAtLeast(0f))

        SpeechBubble(
            title = spec.bubbleTitle,
            text = spec.bubbleText,
            tail = if (manifest.isCustomFile) BubbleTailDirection.fromId(spec.tailDirection) else manifest.tail,
            glowAlpha = bubbleGlow,
            modifier = Modifier
                .offset { IntOffset(targetX.roundToInt(), targetY.roundToInt()) }
                .widthIn(max = 112.dp)
                .heightIn(max = 56.dp),
        )
    }
}

@Composable
private fun CompanionCharacter(
    bitmap: ImageBitmap?,
    name: String,
    sway: Float,
    tilt: Float,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier, contentAlignment = Alignment.BottomCenter) {
        if (bitmap != null) {
            Image(
                bitmap = bitmap,
                contentDescription = name,
                contentScale = ContentScale.Fit,
                alignment = Alignment.BottomCenter,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        translationX = sway
                        rotationZ = tilt
                        transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0.5f, 1f)
                    },
            )
        } else {
            val palette = RosavieThemeTokens.colors
            Box(
                modifier = Modifier
                    .size(96.dp)
                    .clip(CircleShape)
                    .background(palette.surfacePanel)
                    .border(1.dp, palette.outline, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Outlined.Person, contentDescription = name, tint = palette.accent, modifier = Modifier.size(36.dp))
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun SpeechBubble(
    title: String,
    text: String,
    tail: BubbleTailDirection,
    glowAlpha: Float,
    modifier: Modifier = Modifier,
) {
    val palette = RosavieThemeTokens.colors
    val fullTooltip = "$title — $text"

    TooltipArea(
        tooltip = {
            Surface(
                color = palette.surfacePanel,
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, palette.outline),
            ) {
                Text(
                    text = fullTooltip,
                    color = palette.textPrimary,
                    fontSize = 11.sp,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                )
            }
        },
        tooltipPlacement = TooltipPlacement.CursorPoint(offset = androidx.compose.ui.unit.DpOffset(0.dp, (-8).dp)),
    ) {
        Box(modifier = modifier) {
            Column(
                modifier = Modifier
                    .padding(
                        bottom = if (tail == BubbleTailDirection.BOTTOM_LEFT || tail == BubbleTailDirection.BOTTOM_RIGHT || tail == BubbleTailDirection.BOTTOM) 6.dp else 0.dp,
                        start = if (tail == BubbleTailDirection.LEFT) 6.dp else 0.dp,
                    )
                    .clip(RoundedCornerShape(12.dp))
                    .background(palette.bubble)
                    .border(1.dp, palette.accent.copy(alpha = glowAlpha), RoundedCornerShape(12.dp))
                    .padding(horizontal = 10.dp, vertical = 6.dp),
            ) {
                Text(
                    text = title,
                    color = palette.onBubble,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = text,
                    color = palette.onBubble.copy(alpha = 0.88f),
                    fontSize = 10.sp,
                    lineHeight = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            // Tail triangle
            Canvas(
                modifier = Modifier
                    .size(10.dp)
                    .align(
                        when (tail) {
                            BubbleTailDirection.BOTTOM_LEFT -> Alignment.BottomStart
                            BubbleTailDirection.BOTTOM_RIGHT -> Alignment.BottomEnd
                            BubbleTailDirection.BOTTOM -> Alignment.BottomCenter
                            BubbleTailDirection.LEFT -> Alignment.CenterStart
                        },
                    )
                    .offset(
                        x = when (tail) {
                            BubbleTailDirection.BOTTOM_LEFT -> 12.dp
                            BubbleTailDirection.BOTTOM_RIGHT -> (-12).dp
                            else -> 0.dp
                        },
                    ),
            ) {
                val path = Path().apply {
                    when (tail) {
                        BubbleTailDirection.BOTTOM_LEFT -> {
                            moveTo(0f, 0f)
                            lineTo(size.width, 0f)
                            lineTo(0f, size.height)
                            close()
                        }
                        BubbleTailDirection.BOTTOM_RIGHT -> {
                            moveTo(0f, 0f)
                            lineTo(size.width, 0f)
                            lineTo(size.width, size.height)
                            close()
                        }
                        BubbleTailDirection.BOTTOM -> {
                            moveTo(0f, 0f)
                            lineTo(size.width, 0f)
                            lineTo(size.width / 2f, size.height)
                            close()
                        }
                        BubbleTailDirection.LEFT -> {
                            moveTo(size.width, 0f)
                            lineTo(size.width, size.height)
                            lineTo(0f, size.height / 2f)
                            close()
                        }
                    }
                }
                drawPath(path, color = palette.bubble)
            }
        }
    }
}

@Composable
internal fun ProfileAvatar(
    spec: ThemeSpec,
    size: Dp = 40.dp,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val palette = RosavieThemeTokens.colors
    val manifest = remember(spec) { CompanionCatalog.resolve(spec) }
    val idlePath = manifest.imagePathFor(RovieVoiceState.IDLE)
    val avatarBitmap = remember(idlePath, manifest.isCustomFile, manifest.headCrop) {
        ThemeImageCache.loadCroppedAvatar(idlePath, manifest.isCustomFile, manifest.headCrop)
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(palette.surfacePanel)
            .border(1.5.dp, palette.accent.copy(alpha = 0.7f), CircleShape)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        contentAlignment = Alignment.Center,
    ) {
        if (avatarBitmap != null) {
            Image(
                bitmap = avatarBitmap,
                contentDescription = manifest.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        } else {
            Icon(Icons.Outlined.Person, contentDescription = manifest.name, tint = palette.accent, modifier = Modifier.size(size * 0.55f))
        }
    }
}
