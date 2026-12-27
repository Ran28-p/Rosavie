package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.QueueMusic
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LibraryMusic
import androidx.compose.material.icons.outlined.MusicNote
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun Sidebar(
    selected: AppPage,
    searchActive: Boolean,
    canGoBack: Boolean,
    compact: Boolean,
    showCompanion: Boolean,
    isMinimized: Boolean,
    voiceState: RovieVoiceState = RovieVoiceState.IDLE,
    onBack: () -> Unit,
    onSelect: (AppPage) -> Unit,
    onOpenSearch: () -> Unit,
    onCompanionClick: () -> Unit,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings
    val sidebarWidth = if (compact) 72.dp else 200.dp

    Row(modifier = Modifier.width(sidebarWidth).fillMaxHeight().background(palette.bgSidebar)) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .padding(horizontal = if (compact) 12.dp else 20.dp, vertical = 16.dp),
            horizontalAlignment = if (compact) Alignment.CenterHorizontally else Alignment.Start,
        ) {
            // Back button + Brand header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconButton(
                    onClick = onBack,
                    enabled = canGoBack,
                    modifier = Modifier.size(28.dp),
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ChevronLeft,
                        contentDescription = strings.backTooltip,
                        tint = if (canGoBack) palette.textPrimary else palette.textSecondary.copy(alpha = 0.38f),
                        modifier = Modifier.size(20.dp),
                    )
                }
            }

            if (!compact) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "R✦",
                        style = RosavieTypography.logo.copy(fontSize = 28.sp),
                        color = palette.accent,
                    )
                    Text(
                        text = RosavieBranding.DISPLAY_NAME,
                        style = RosavieTypography.logo,
                        color = palette.textPrimary,
                        maxLines = 1,
                    )
                }
            } else {
                Text(
                    text = "R✦",
                    style = RosavieTypography.logo.copy(fontSize = 22.sp),
                    color = palette.accent,
                    modifier = Modifier.padding(top = 4.dp, bottom = 16.dp),
                )
            }

            // Primary navigation
            NavigationItem(
                label = strings.navHome,
                icon = Icons.Outlined.Home,
                selected = selected == AppPage.HOME && !searchActive,
                compact = compact,
                onClick = { onSelect(AppPage.HOME) },
            )
            NavigationItem(
                label = strings.navSearch,
                icon = Icons.Outlined.Search,
                selected = searchActive || selected == AppPage.EXPLORE,
                compact = compact,
                onClick = onOpenSearch,
            )
            NavigationItem(
                label = strings.navLibrary,
                icon = Icons.Outlined.LibraryMusic,
                selected = selected == AppPage.LIBRARY,
                compact = compact,
                onClick = { onSelect(AppPage.LIBRARY) },
            )
            NavigationItem(
                label = strings.navPlaylists,
                icon = Icons.AutoMirrored.Outlined.QueueMusic,
                selected = selected == AppPage.PLAYLISTS || selected == AppPage.PLAYLIST_DETAIL,
                compact = compact,
                onClick = { onSelect(AppPage.PLAYLISTS) },
            )
            NavigationItem(
                label = strings.navLiked,
                icon = Icons.Outlined.FavoriteBorder,
                selected = selected == AppPage.LIKED,
                compact = compact,
                onClick = { onSelect(AppPage.LIKED) },
            )
            NavigationItem(
                label = strings.navDownloads,
                icon = Icons.Outlined.Download,
                selected = selected == AppPage.DOWNLOADS,
                compact = compact,
                onClick = { onSelect(AppPage.DOWNLOADS) },
            )

            Spacer(Modifier.height(16.dp))

            NavigationItem(
                label = strings.navStats,
                icon = Icons.Outlined.BarChart,
                selected = selected == AppPage.STATS,
                compact = compact,
                onClick = { onSelect(AppPage.STATS) },
            )
            NavigationItem(
                label = "Monthly Wrapped",
                icon = Icons.Outlined.AutoAwesome,
                selected = selected == AppPage.MONTHLY_WRAPPED,
                compact = compact,
                onClick = { onSelect(AppPage.MONTHLY_WRAPPED) },
            )
            NavigationItem(
                label = strings.navSettings,
                icon = Icons.Outlined.Settings,
                selected = selected == AppPage.SETTINGS,
                compact = compact,
                onClick = { onSelect(AppPage.SETTINGS) },
            )

            Spacer(Modifier.weight(1f))

            if (!compact && showCompanion) {
                CompanionBlock(
                    spec = theme.spec,
                    voiceState = voiceState,
                    isMinimized = isMinimized,
                    onClick = onCompanionClick,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                )
            }
        }

        // Right hairline divider
        Box(
            modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(palette.outline),
        )
    }
}

@Composable
private fun NavigationItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    compact: Boolean,
    onClick: () -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    val interactionSource = remember { MutableInteractionSource() }
    val hovered by interactionSource.collectIsHoveredAsState()

    val itemModifier = Modifier
        .then(if (compact) Modifier.size(44.dp) else Modifier.fillMaxWidth().height(42.dp))
        .padding(vertical = 2.dp)
        .clip(RoundedCornerShape(RosavieRadii.nav))
        .then(
            when {
                selected -> Modifier.background(palette.navActiveBrush())
                hovered -> Modifier.background(palette.textPrimary.copy(alpha = 0.08f))
                else -> Modifier
            },
        )
        .hoverable(interactionSource)
        .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
        .padding(horizontal = if (compact) 0.dp else 12.dp)

    Row(
        modifier = itemModifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = if (compact) Arrangement.Center else Arrangement.Start,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) palette.textPrimary else palette.textSecondary,
            modifier = Modifier.size(20.dp),
        )
        if (!compact) {
            Spacer(Modifier.width(12.dp))
            Text(
                text = label,
                style = RosavieTypography.menu,
                color = if (selected) palette.textPrimary else palette.textSecondary,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
