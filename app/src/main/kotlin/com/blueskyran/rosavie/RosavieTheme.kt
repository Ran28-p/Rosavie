package com.blueskyran.rosavie

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.platform.Font
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

internal object RosavieColors {
    // Section 1.1 default tokens
    val bgBase = Color(0xFF1C0F20)
    val bgSidebar = Color(0xFF2A192C)
    val bgPlayer = Color(0xFF27182B)
    val surface = Color(0xFF2B1A2D)
    val surfacePanel = Color(0xFF311E32)
    val surfaceInput = Color(0xFF4B2E4A)
    val navActive = Color(0xFF522B4A)
    val navActiveEnd = Color(0xFF8A4A76)
    val accent = Color(0xFFE180B6)
    val accentEnd = Color(0xFFDD7AB3)
    val bubble = Color(0xFFEFB1E0)
    val onBubble = Color(0xFF2A192C)
    val favorite = Color(0xFF931056)
    val textPrimary = Color(0xFFF5E9E5)
    val textSecondary = Color(0xFFC4AEDB)
    val outline = Color(0xFFF5E9E5).copy(alpha = 0.12f)

    // Section 1.2 palette swatches
    val midnightPlum = Color(0xFF241A2B)
    val deepAubergine = Color(0xFF332338)
    val duskyViolet = Color(0xFF51405D)
    val blushRose = Color(0xFFE7A9BC)
    val sunsetCoral = Color(0xFFE98D97)
    val peachGlow = Color(0xFFF2B99C)
    val lavenderMist = Color(0xFFC4AEDB)
    val cloudCream = Color(0xFFF5E9E5)
    val mutedRose = textSecondary

    // Backward-compatible aliases used by non-composable utilities (e.g. ArtworkPalette)
    val background = bgBase
    val sidebar = bgSidebar
    val raised = surfacePanel
    val text = textPrimary
    val muted = textSecondary
    val accentDeep = sunsetCoral

    // Contrast colors for overlays/badges
    val scrimDark = Color(0xFF120816)
    val scrimMid = Color(0xFF1C0F20)
    val onLightText = Color(0xFF1C0F20)
    val error = Color(0xFFFF9A8B)
}

internal object RosavieTypography {
    val displayFamily: FontFamily by lazy {
        runCatching {
            FontFamily(
                Font("fonts/CormorantGaramond.ttf", FontWeight.SemiBold),
                Font("fonts/CormorantGaramond.ttf", FontWeight.Bold),
            )
        }.getOrDefault(FontFamily.Serif)
    }

    val bodyFamily: FontFamily by lazy {
        runCatching {
            FontFamily(
                Font("fonts/NunitoSans.ttf", FontWeight.Normal),
                Font("fonts/NunitoSans.ttf", FontWeight.Medium),
                Font("fonts/NunitoSans.ttf", FontWeight.SemiBold),
                Font("fonts/NunitoSans.ttf", FontWeight.Bold),
            )
        }.getOrDefault(FontFamily.SansSerif)
    }

    val heroGreeting = TextStyle(
        fontFamily = displayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 50.sp,
        lineHeight = 58.sp,
    )
    val logo = TextStyle(
        fontFamily = displayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        letterSpacing = 1.6.sp,
    )
    val sectionTitle = TextStyle(
        fontFamily = displayFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp,
    )
    val cardTitle = TextStyle(
        fontFamily = bodyFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 19.sp,
    )
    val menu = TextStyle(
        fontFamily = bodyFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
    )
    val metadata = TextStyle(
        fontFamily = bodyFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
    )

    fun toMaterialTypography(): Typography = Typography(
        displayLarge = heroGreeting,
        headlineMedium = sectionTitle,
        titleMedium = cardTitle,
        bodyLarge = TextStyle(fontFamily = bodyFamily, fontSize = 14.sp),
        bodyMedium = TextStyle(fontFamily = bodyFamily, fontSize = 13.sp),
        bodySmall = metadata,
        labelLarge = menu,
        labelSmall = TextStyle(fontFamily = bodyFamily, fontSize = 11.sp),
    )
}

internal object RosavieRadii {
    val nav = 8.dp
    val card = 12.dp
    val panel = 14.dp
    val thumbnail = 6.dp
}

internal data class RosavieThemeContext(
    val spec: ThemeSpec,
    val palette: RosavieThemePalette,
    val strings: RosavieStrings,
    val onPreviewSpec: (ThemeSpec) -> Unit,
    val onCommitSpec: (ThemeSpec) -> Unit,
)

internal val LocalRosavieTheme = staticCompositionLocalOf {
    RosavieThemeContext(
        spec = ThemeSpec(),
        palette = resolveThemePalette(ThemeSpec()),
        strings = stringsForLanguage("en"),
        onPreviewSpec = {},
        onCommitSpec = {},
    )
}

internal object RosavieThemeTokens {
    val colors: RosavieThemePalette
        @Composable
        @ReadOnlyComposable
        get() = LocalRosavieTheme.current.palette

    val strings: RosavieStrings
        @Composable
        @ReadOnlyComposable
        get() = LocalRosavieTheme.current.strings
}

@Composable
internal fun RosavieTheme(
    spec: ThemeSpec = ThemeSpec(),
    onPreviewSpec: (ThemeSpec) -> Unit = {},
    onCommitSpec: (ThemeSpec) -> Unit = {},
    content: @Composable () -> Unit,
) {
    val palette = remember(spec) { resolveThemePalette(spec) }
    val strings = remember(spec.language) { stringsForLanguage(spec.language) }
    val themeContext = remember(spec, palette, strings, onPreviewSpec, onCommitSpec) {
        RosavieThemeContext(
            spec = spec,
            palette = palette,
            strings = strings,
            onPreviewSpec = onPreviewSpec,
            onCommitSpec = onCommitSpec,
        )
    }
    val colorScheme = if (palette.isLightBackground) {
        lightColorScheme(
            primary = palette.accent,
            onPrimary = palette.onAccent,
            secondary = palette.accentEnd,
            background = palette.bgBase,
            surface = palette.surface,
            surfaceVariant = palette.surfacePanel,
            onSurface = palette.textPrimary,
            onBackground = palette.textPrimary,
            outline = palette.outline,
        )
    } else {
        darkColorScheme(
            primary = palette.accent,
            onPrimary = palette.onAccent,
            secondary = palette.accentEnd,
            background = palette.bgBase,
            surface = palette.surface,
            surfaceVariant = palette.surfacePanel,
            onSurface = palette.textPrimary,
            onBackground = palette.textPrimary,
            outline = palette.outline,
        )
    }

    CompositionLocalProvider(LocalRosavieTheme provides themeContext) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = remember { RosavieTypography.toMaterialTypography() },
            content = content,
        )
    }
}
