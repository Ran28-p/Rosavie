package com.blueskyran.rosavie

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.jetbrains.skia.Image as SkiaImage
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.util.UUID
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

internal const val MAX_UPLOAD_BYTES = 5L * 1024L * 1024L
internal const val MAX_UPLOAD_DIMENSION = 2048

@Serializable
internal data class ThemeSpec(
    val presetId: String = "rosavie",
    val accentStops: List<String> = listOf("#E180B6", "#DD7AB3"),
    val backgroundStops: List<String> = listOf("#1C0F20", "#2A192C"),
    val angleDeg: Float = 135f,
    val heroBackgroundId: String = "sunset_city",
    val heroFocusX: Float = 0.5f,
    val heroFocusY: Float = 0.45f,
    val heroZoom: Float = 1.0f,
    val heroCharacterId: String? = "default_placeholder",
    val characterOffsetX: Float = 0f,
    val characterOffsetY: Float = 0f,
    val characterScale: Float = 1.0f,
    val overlayId: String? = "petals",
    val overlayAlpha: Float = 0.45f,
    val companionId: String = "rovie_default",
    val animationEnabled: Boolean = true,
    val userName: String = "Music Lover ♡",
    val bubbleTitle: String = "Hey Rovie ♥",
    val bubbleText: String = "I'm here for you...",
    val tailDirection: String = "BottomLeft",
    val customCompanionCropX: Float = 0.20f,
    val customCompanionCropY: Float = 0.00f,
    val customCompanionCropSize: Float = 0.60f,
    val language: String = "en",
)

internal data class ThemeColorSwatch(
    val id: String,
    val name: String,
    val hex: String,
) {
    val color: Color get() = parseHexColor(hex, RosavieColors.accent)
}

internal data class ThemePreset(
    val id: String,
    val name: String,
    val accentStops: List<String>,
    val backgroundStops: List<String>,
    val angleDeg: Float = 135f,
)

internal data class HeroBackgroundOption(
    val id: String,
    val name: String,
    val resourcePath: String?,
    val filePath: String? = null,
)

internal data class HeroOverlayOption(
    val id: String,
    val name: String,
)

internal data class RosavieThemePalette(
    val bgBase: Color,
    val bgSidebar: Color,
    val bgPlayer: Color,
    val surface: Color,
    val surfacePanel: Color,
    val surfaceInput: Color,
    val navActive: Color,
    val navActiveEnd: Color,
    val accent: Color,
    val accentEnd: Color,
    val onAccent: Color,
    val bubble: Color,
    val onBubble: Color,
    val favorite: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val outline: Color,
    val error: Color,
    val accentStops: List<Color>,
    val backgroundStops: List<Color>,
    val angleDeg: Float,
    val isLightBackground: Boolean,
) {
    fun accentBrush(width: Float = 300f, height: Float = 100f): Brush =
        angledBrush(accentStops, angleDeg, width, height)

    fun backgroundBrush(width: Float = 1344f, height: Float = 756f): Brush =
        angledBrush(backgroundStops, angleDeg, width, height)

    fun navActiveBrush(width: Float = 180f, height: Float = 42f): Brush =
        Brush.horizontalGradient(listOf(navActive, navActiveEnd))
}

internal object ThemeCatalog {
    val swatches: List<ThemeColorSwatch> = listOf(
        ThemeColorSwatch("midnight_plum", "Midnight Plum", "#241A2B"),
        ThemeColorSwatch("deep_aubergine", "Deep Aubergine", "#332338"),
        ThemeColorSwatch("dusky_violet", "Dusky Violet", "#51405D"),
        ThemeColorSwatch("blush_rose", "Blush Rose", "#E7A9BC"),
        ThemeColorSwatch("sunset_coral", "Sunset Coral", "#E98D97"),
        ThemeColorSwatch("peach_glow", "Peach Glow", "#F2B99C"),
        ThemeColorSwatch("lavender_mist", "Lavender Mist", "#C4AEDB"),
        ThemeColorSwatch("cloud_cream", "Cloud Cream", "#F5E9E5"),
    )

    val presets: List<ThemePreset> = listOf(
        ThemePreset(
            id = "rosavie",
            name = "Rosavie",
            accentStops = listOf("#E180B6", "#DD7AB3"),
            backgroundStops = listOf("#1C0F20", "#2A192C"),
        ),
        ThemePreset(
            id = "sunset",
            name = "Sunset",
            accentStops = listOf("#E98D97", "#F2B99C"),
            backgroundStops = listOf("#241A2B", "#332338"),
        ),
        ThemePreset(
            id = "lavender_dream",
            name = "Lavender Dream",
            accentStops = listOf("#C4AEDB", "#E7A9BC"),
            backgroundStops = listOf("#241A2B", "#51405D"),
        ),
        ThemePreset(
            id = "midnight_bloom",
            name = "Midnight Bloom",
            accentStops = listOf("#E7A9BC", "#C4AEDB"),
            backgroundStops = listOf("#1C0F20", "#241A2B"),
        ),
    )

    val builtInBackgrounds: List<HeroBackgroundOption> = listOf(
        HeroBackgroundOption("sunset_city", "Sunset City", "themes/backgrounds/sunset_city.jpg"),
        HeroBackgroundOption("iceberg_sunset", "Iceberg Sunset", "themes/backgrounds/iceberg_sunset.jpg"),
        HeroBackgroundOption("sunny_hills", "Cloud Sky", "themes/backgrounds/sunny_hills.jpg"),
        HeroBackgroundOption("moonlight_beach", "Moonlight", "themes/backgrounds/moonlight_beach.jpg"),
    )

    val builtInOverlays: List<HeroOverlayOption> = listOf(
        HeroOverlayOption("petals", "Sakura Petals"),
        HeroOverlayOption("waves", "Ambient Glow"),
        HeroOverlayOption("none", "None"),
    )
}

internal fun parseHexColor(hex: String, fallback: Color): Color {
    val cleaned = hex.trim().removePrefix("#")
    if (cleaned.length != 6 && cleaned.length != 8) return fallback
    val value = cleaned.toLongOrNull(16) ?: return fallback
    val argb = if (cleaned.length == 6) (0xFF000000L or value) else value
    return Color(argb.toInt())
}

internal fun Color.toHexRgb(): String {
    val r = (red * 255f + 0.5f).toInt().coerceIn(0, 255)
    val g = (green * 255f + 0.5f).toInt().coerceIn(0, 255)
    val b = (blue * 255f + 0.5f).toInt().coerceIn(0, 255)
    return "#%02X%02X%02X".format(r, g, b)
}

internal fun contrastRatio(foreground: Color, background: Color): Float {
    val l1 = foreground.luminance()
    val l2 = background.luminance()
    val lighter = max(l1, l2)
    val darker = min(l1, l2)
    return (lighter + 0.05f) / (darker + 0.05f)
}

internal fun bestContrastText(background: Color): Color {
    val light = RosavieColors.cloudCream
    val dark = RosavieColors.bgBase
    return if (contrastRatio(light, background) >= contrastRatio(dark, background)) light else dark
}

internal fun ensureReadableText(candidate: Color, background: Color, minContrast: Float = 4.5f): Color {
    if (contrastRatio(candidate, background) >= minContrast) return candidate
    return bestContrastText(background)
}

internal fun angledBrush(colors: List<Color>, angleDeg: Float, width: Float, height: Float): Brush {
    val safeColors = when {
        colors.isEmpty() -> listOf(RosavieColors.bgBase, RosavieColors.bgSidebar)
        colors.size == 1 -> listOf(colors.first(), colors.first())
        else -> colors
    }
    val rad = angleDeg * (PI / 180.0)
    val dx = cos(rad).toFloat()
    val dy = sin(rad).toFloat()
    val cx = width / 2f
    val cy = height / 2f
    val halfSpan = max(width, height) / 2f
    return Brush.linearGradient(
        colors = safeColors,
        start = Offset(cx - dx * halfSpan, cy - dy * halfSpan),
        end = Offset(cx + dx * halfSpan, cy + dy * halfSpan),
    )
}

internal fun resolveThemePalette(spec: ThemeSpec): RosavieThemePalette {
    val rawAccentStops = spec.accentStops.mapNotNull { hex ->
        runCatching { parseHexColor(hex, Color.Unspecified) }.getOrNull()?.takeIf { it != Color.Unspecified }
    }.ifEmpty { listOf(RosavieColors.accent, RosavieColors.accentEnd) }
    val normalizedAccentStops = if (rawAccentStops.size == 1) listOf(rawAccentStops[0], rawAccentStops[0]) else rawAccentStops.take(3)

    val rawBgStops = spec.backgroundStops.mapNotNull { hex ->
        runCatching { parseHexColor(hex, Color.Unspecified) }.getOrNull()?.takeIf { it != Color.Unspecified }
    }.ifEmpty { listOf(RosavieColors.bgBase, RosavieColors.bgSidebar) }
    val normalizedBgStops = if (rawBgStops.size == 1) listOf(rawBgStops[0], rawBgStops[0]) else rawBgStops.take(3)

    val isDefaultRosavie = spec.presetId == "rosavie" &&
        spec.accentStops == listOf("#E180B6", "#DD7AB3") &&
        spec.backgroundStops == listOf("#1C0F20", "#2A192C")

    if (isDefaultRosavie) {
        return RosavieThemePalette(
            bgBase = RosavieColors.bgBase,
            bgSidebar = RosavieColors.bgSidebar,
            bgPlayer = RosavieColors.bgPlayer,
            surface = RosavieColors.surface,
            surfacePanel = RosavieColors.surfacePanel,
            surfaceInput = RosavieColors.surfaceInput,
            navActive = RosavieColors.navActive,
            navActiveEnd = RosavieColors.navActiveEnd,
            accent = RosavieColors.accent,
            accentEnd = RosavieColors.accentEnd,
            onAccent = bestContrastText(RosavieColors.accent),
            bubble = RosavieColors.bubble,
            onBubble = RosavieColors.onBubble,
            favorite = RosavieColors.favorite,
            textPrimary = RosavieColors.textPrimary,
            textSecondary = RosavieColors.textSecondary,
            outline = RosavieColors.outline,
            error = RosavieColors.error,
            accentStops = normalizedAccentStops,
            backgroundStops = normalizedBgStops,
            angleDeg = spec.angleDeg,
            isLightBackground = false,
        )
    }

    val bgBase = normalizedBgStops.first()
    val bgSecond = normalizedBgStops.last()
    val isLight = bgBase.luminance() > 0.35f
    val shiftTarget = if (isLight) Color.Black else Color.White

    val bgSidebar = lerp(bgSecond, shiftTarget, if (isLight) 0.04f else 0.05f)
    val bgPlayer = lerp(bgBase, bgSecond, 0.55f)
    val surface = lerp(bgBase, shiftTarget, if (isLight) 0.06f else 0.07f)
    val surfacePanel = lerp(bgSecond, shiftTarget, if (isLight) 0.08f else 0.09f)
    val surfaceInput = lerp(bgSecond, shiftTarget, if (isLight) 0.14f else 0.16f)

    val accent = normalizedAccentStops.first()
    val accentEnd = normalizedAccentStops.last()
    val navActive = lerp(bgSecond, accent, 0.25f)
    val navActiveEnd = lerp(bgSecond, accentEnd, 0.45f)

    val textPrimary = bestContrastText(bgBase)
    val rawSecondary = if (isLight) lerp(textPrimary, bgBase, 0.32f) else RosavieColors.lavenderMist
    val textSecondary = ensureReadableText(rawSecondary, bgBase, minContrast = 4.5f)
    val onAccent = bestContrastText(accent)
    val bubble = lerp(accent, Color.White, 0.35f)
    val onBubble = bestContrastText(bubble)
    val outline = textPrimary.copy(alpha = if (isLight) 0.18f else 0.12f)

    return RosavieThemePalette(
        bgBase = bgBase,
        bgSidebar = bgSidebar,
        bgPlayer = bgPlayer,
        surface = surface,
        surfacePanel = surfacePanel,
        surfaceInput = surfaceInput,
        navActive = navActive,
        navActiveEnd = navActiveEnd,
        accent = accent,
        accentEnd = accentEnd,
        onAccent = onAccent,
        bubble = bubble,
        onBubble = onBubble,
        favorite = RosavieColors.favorite,
        textPrimary = textPrimary,
        textSecondary = textSecondary,
        outline = outline,
        error = RosavieColors.error,
        accentStops = normalizedAccentStops,
        backgroundStops = normalizedBgStops,
        angleDeg = spec.angleDeg,
        isLightBackground = isLight,
    )
}

internal object ThemeSpecStorage {
    const val SETTING_KEY = "theme.spec"
    private val json = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
    }

    fun load(settings: Map<String, String>): ThemeSpec {
        val raw = settings[SETTING_KEY] ?: return ThemeSpec()
        return runCatching {
            val decoded = json.decodeFromString<ThemeSpec>(raw)
            decoded.sanitized()
        }.getOrDefault(ThemeSpec())
    }

    fun encode(spec: ThemeSpec): String = json.encodeToString(spec.sanitized())
}

internal fun ThemeSpec.sanitized(): ThemeSpec {
    val default = ThemeSpec()
    return copy(
        presetId = presetId.ifBlank { default.presetId },
        accentStops = accentStops.ifEmpty { default.accentStops }.take(3),
        backgroundStops = backgroundStops.ifEmpty { default.backgroundStops }.take(3),
        angleDeg = angleDeg.coerceIn(0f, 360f),
        heroBackgroundId = heroBackgroundId.ifBlank { default.heroBackgroundId },
        heroFocusX = heroFocusX.coerceIn(0f, 1f),
        heroFocusY = heroFocusY.coerceIn(0f, 1f),
        heroZoom = heroZoom.coerceIn(1f, 2f),
        characterOffsetX = characterOffsetX.coerceIn(-0.4f, 0.4f),
        characterOffsetY = characterOffsetY.coerceIn(-0.4f, 0.4f),
        characterScale = characterScale.coerceIn(0.5f, 1.5f),
        overlayAlpha = overlayAlpha.coerceIn(0f, 1f),
        companionId = companionId.ifBlank { default.companionId },
        userName = userName.ifBlank { default.userName },
        bubbleTitle = bubbleTitle.ifBlank { default.bubbleTitle },
        bubbleText = bubbleText.ifBlank { default.bubbleText },
        tailDirection = tailDirection.takeIf { it in setOf("BottomLeft", "BottomRight", "Left", "Bottom") } ?: default.tailDirection,
        customCompanionCropX = customCompanionCropX.coerceIn(0f, 0.9f),
        customCompanionCropY = customCompanionCropY.coerceIn(0f, 0.9f),
        customCompanionCropSize = customCompanionCropSize.coerceIn(0.1f, 1f),
        language = if (language == "id") "id" else "en",
    )
}

internal object ThemeAssetStorage {
    private val allowedExtensions = setOf("png", "webp", "jpg", "jpeg")
    private val pngSignature = byteArrayOf(
        0x89.toByte(), 0x50, 0x4E, 0x47, 0x0D, 0x0A, 0x1A, 0x0A,
    )

    fun uploadsDir(sessionStorageLocation: Path): Path =
        sessionStorageLocation.parent.resolve("themes").resolve("uploads")

    fun importAsset(source: Path, category: String, sessionStorageLocation: Path): Result<String> = runCatching {
        require(Files.isRegularFile(source)) { "File tidak ditemukan." }
        val ext = source.fileName.toString().substringAfterLast('.', "").lowercase()
        require(if (category == "characters") ext == "png" else ext in allowedExtensions) {
            if (category == "characters") "Hero Character harus berformat PNG." else "Format harus PNG, WebP, atau JPG."
        }
        val size = Files.size(source)
        require(size <= MAX_UPLOAD_BYTES) { "Ukuran file maksimal 5 MB." }

        val bytes = Files.readAllBytes(source)
        if (category == "characters") {
            require(bytes.size >= pngSignature.size && bytes.copyOfRange(0, pngSignature.size).contentEquals(pngSignature)) {
                "File Hero Character bukan PNG yang valid."
            }
        }
        val decoded = SkiaImage.makeFromEncoded(bytes)
        try {
            require(decoded.width <= MAX_UPLOAD_DIMENSION && decoded.height <= MAX_UPLOAD_DIMENSION) {
                "Dimensi gambar maksimal ${MAX_UPLOAD_DIMENSION}px."
            }
        } finally {
            decoded.close()
        }

        val targetDir = uploadsDir(sessionStorageLocation).resolve(category)
        Files.createDirectories(targetDir)
        val fileName = "${UUID.randomUUID()}.$ext"
        val dest = targetDir.resolve(fileName)
        Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING)
        dest.toAbsolutePath().toString()
    }
}
