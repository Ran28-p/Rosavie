package com.blueskyran.rosavie

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

internal object RosavieColors {
    val midnightPlum = Color(0xFF241A2B)
    val deepAubergine = Color(0xFF332338)
    val duskyViolet = Color(0xFF51405D)
    val blushRose = Color(0xFFE7A9BC)
    val sunsetCoral = Color(0xFFE98D87)
    val peachGlow = Color(0xFFF2B99C)
    val lavenderMist = Color(0xFFC4AEDB)
    val cloudCream = Color(0xFFF5E9E5)
    val mutedRose = Color(0xFFB98D9F)

    val background = midnightPlum
    val sidebar = deepAubergine
    val surface = deepAubergine
    val raised = duskyViolet
    val outline = duskyViolet
    val text = cloudCream
    val muted = mutedRose
    val accent = blushRose
    val accentDeep = sunsetCoral
}

@Composable
internal fun RosavieTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = RosavieColors.accent,
            onPrimary = RosavieColors.midnightPlum,
            secondary = RosavieColors.sunsetCoral,
            background = RosavieColors.background,
            surface = RosavieColors.surface,
            onSurface = RosavieColors.text,
            onBackground = RosavieColors.text,
            outline = RosavieColors.outline,
        ),
        content = content,
    )
}

