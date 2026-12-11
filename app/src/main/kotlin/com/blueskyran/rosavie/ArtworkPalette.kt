package com.blueskyran.rosavie

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.Canvas
import org.jetbrains.skia.Image as SkiaImage
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.file.Files
import java.nio.file.Path
import java.time.Duration
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.max
import kotlin.math.min

@Immutable
internal data class ArtworkPalette(
    val background: Color,
    val wash: Color,
    val elevated: Color,
    val accent: Color,
    val onBackground: Color,
    val onBackgroundVariant: Color,
    val divider: Color,
) {
    companion object {
        val Default = ArtworkPalette(
            background = RosavieColors.background,
            wash = RosavieColors.sidebar,
            elevated = RosavieColors.raised,
            accent = RosavieColors.accent,
            onBackground = RosavieColors.text,
            onBackgroundVariant = RosavieColors.muted,
            divider = RosavieColors.outline,
        )
    }
}

internal object ArtworkPaletteExtractor {
    private val paletteCache = ConcurrentHashMap<String, ArtworkPalette>()
    private val httpClient: HttpClient by lazy {
        HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(4))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build()
    }

    fun fromPixels(argbPixels: IntArray, width: Int, height: Int): ArtworkPalette {
        if (argbPixels.isEmpty() || width <= 0 || height <= 0) return ArtworkPalette.Default
        val swatches = PaletteQuantizer.swatches(argbPixels, width, height, maxColors = 16)
        if (swatches.isEmpty()) return ArtworkPalette.Default
        val dominant = swatches.maxByOrNull { it.population } ?: return ArtworkPalette.Default
        val vibrant = swatches
            .filter { it.hsl[1] >= 0.28f && it.hsl[2] in 0.25f..0.78f }
            .maxByOrNull { it.population * (0.6f + it.hsl[1]) }
            ?: dominant

        val baseColor = Color(dominant.rgb)
        val rawAccent = Color(vibrant.rgb)
        val bg = darkenAndDesaturate(baseColor, targetLuminance = 0.06f)
        val wash = darkenAndDesaturate(baseColor, targetLuminance = 0.11f)
        val elevated = darkenAndDesaturate(baseColor, targetLuminance = 0.15f)
        val accent = ensureContrast(rawAccent, bg, minContrast = 4.2f)
        val divider = accent.copy(alpha = 0.22f)

        return ArtworkPalette(
            background = bg,
            wash = wash,
            elevated = elevated,
            accent = accent,
            onBackground = RosavieColors.text,
            onBackgroundVariant = RosavieColors.muted,
            divider = divider,
        )
    }

    fun fromEncodedBytes(bytes: ByteArray): ArtworkPalette {
        if (bytes.isEmpty()) return ArtworkPalette.Default
        return runCatching {
            val image = SkiaImage.makeFromEncoded(bytes)
            val bitmap = Bitmap().apply { allocN32Pixels(image.width, image.height) }
            Canvas(bitmap).drawImage(image, 0f, 0f)
            val rawBytes = bitmap.readPixels() ?: return ArtworkPalette.Default
            val pixels = IntArray(image.width * image.height)
            var p = 0
            var i = 0
            while (p + 3 < rawBytes.size && i < pixels.size) {
                val b = rawBytes[p].toInt() and 0xFF
                val g = rawBytes[p + 1].toInt() and 0xFF
                val r = rawBytes[p + 2].toInt() and 0xFF
                val a = rawBytes[p + 3].toInt() and 0xFF
                pixels[i++] = (a shl 24) or (r shl 16) or (g shl 8) or b
                p += 4
            }
            fromPixels(pixels, image.width, image.height)
        }.getOrDefault(ArtworkPalette.Default)
    }

    suspend fun load(url: String?): ArtworkPalette {
        if (url.isNullOrBlank()) return ArtworkPalette.Default
        paletteCache[url]?.let { return it }
        val resolved = withContext(Dispatchers.IO) {
            runCatching {
                val bytes = if (url.startsWith("http://") || url.startsWith("https://")) {
                    val req = HttpRequest.newBuilder(URI.create(url))
                        .timeout(Duration.ofSeconds(5))
                        .GET()
                        .build()
                    val resp = httpClient.send(req, HttpResponse.BodyHandlers.ofByteArray())
                    if (resp.statusCode() in 200..299) resp.body() else ByteArray(0)
                } else {
                    val path = Path.of(url)
                    if (Files.isRegularFile(path)) Files.readAllBytes(path) else ByteArray(0)
                }
                fromEncodedBytes(bytes)
            }.getOrDefault(ArtworkPalette.Default)
        }
        paletteCache[url] = resolved
        return resolved
    }

    private fun darkenAndDesaturate(color: Color, targetLuminance: Float): Color {
        val currentLum = color.luminance().coerceAtLeast(0.001f)
        val scale = (targetLuminance / currentLum).coerceIn(0.08f, 0.45f)
        return Color(
            red = (color.red * scale).coerceIn(0.03f, 0.22f),
            green = (color.green * scale).coerceIn(0.03f, 0.22f),
            blue = (color.blue * scale).coerceIn(0.04f, 0.26f),
            alpha = 1f,
        )
    }

    private fun ensureContrast(foreground: Color, background: Color, minContrast: Float): Color {
        var r = foreground.red
        var g = foreground.green
        var b = foreground.blue
        var candidate = Color(r, g, b, 1f)
        var step = 0
        while (contrastRatio(candidate, background) < minContrast && step < 12) {
            r = (r + (1f - r) * 0.18f).coerceIn(0f, 1f)
            g = (g + (1f - g) * 0.18f).coerceIn(0f, 1f)
            b = (b + (1f - b) * 0.18f).coerceIn(0f, 1f)
            candidate = Color(r, g, b, 1f)
            step++
        }
        return if (contrastRatio(candidate, background) >= minContrast) candidate else RosavieColors.accent
    }

    internal fun contrastRatio(a: Color, b: Color): Float {
        val l1 = max(a.luminance(), b.luminance())
        val l2 = min(a.luminance(), b.luminance())
        return (l1 + 0.05f) / (l2 + 0.05f)
    }
}

@Composable
internal fun rememberArtworkPalette(imageUrl: String?): ArtworkPalette {
    var target by remember(imageUrl) { mutableStateOf(ArtworkPalette.Default) }
    LaunchedEffect(imageUrl) {
        target = ArtworkPaletteExtractor.load(imageUrl)
    }
    val bg by animateColorAsState(target.background, tween(420), label = "paletteBg")
    val wash by animateColorAsState(target.wash, tween(420), label = "paletteWash")
    val elevated by animateColorAsState(target.elevated, tween(420), label = "paletteElevated")
    val accent by animateColorAsState(target.accent, tween(420), label = "paletteAccent")
    val divider by animateColorAsState(target.divider, tween(420), label = "paletteDivider")
    return ArtworkPalette(
        background = bg,
        wash = wash,
        elevated = elevated,
        accent = accent,
        onBackground = target.onBackground,
        onBackgroundVariant = target.onBackgroundVariant,
        divider = divider,
    )
}

internal fun Modifier.frostedSurface(
    shape: Shape,
    palette: ArtworkPalette,
    alpha: Float = 0.88f,
): Modifier = this
    .background(
        brush = Brush.verticalGradient(
            listOf(
                palette.wash.copy(alpha = alpha),
                palette.background.copy(alpha = (alpha + 0.06f).coerceAtMost(0.98f)),
            ),
        ),
        shape = shape,
    )
    .border(1.dp, palette.divider.copy(alpha = 0.45f), shape)
