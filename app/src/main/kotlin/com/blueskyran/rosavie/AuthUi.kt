package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.window.WindowDraggableArea
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CropSquare
import androidx.compose.material.icons.filled.FilterNone
import androidx.compose.material.icons.filled.Minimize
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.WindowScope
import kotlinx.coroutines.launch

@Composable
internal fun WindowScope.SeamlessTopBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    onHomeClick: () -> Unit,
    isMaximized: Boolean,
    onMinimize: () -> Unit,
    onToggleMaximize: () -> Unit,
    onCloseWindow: () -> Unit,
    auth: @Composable () -> Unit,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings

    val barContent: @Composable () -> Unit = {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .pointerInput(onToggleMaximize) {
                    detectTapGestures(onDoubleTap = { onToggleMaximize() })
                }
                .padding(start = 32.dp, end = 16.dp, top = 16.dp, bottom = 8.dp),
        ) {
            // Pill search bar (476x42dp max)
            Row(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .widthIn(max = 476.dp)
                    .fillMaxWidth(0.55f)
                    .height(42.dp)
                    .clip(CircleShape)
                    .background(palette.surfaceInput.copy(alpha = 0.85f))
                    .border(1.dp, palette.outline, CircleShape)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = null,
                    tint = palette.textSecondary,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(Modifier.width(10.dp))
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    cursorBrush = SolidColor(palette.accent),
                    textStyle = TextStyle(
                        color = palette.textPrimary,
                        fontFamily = RosavieTypography.bodyFamily,
                        fontSize = 14.sp,
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                    decorationBox = { inner ->
                        Box {
                            if (query.isEmpty()) {
                                Text(
                                    text = strings.searchPlaceholder,
                                    color = palette.textSecondary.copy(alpha = 0.8f),
                                    fontSize = 13.sp,
                                    maxLines = 1,
                                )
                            }
                            inner()
                        }
                    },
                )
                if (query.isNotEmpty()) {
                    IconButton(onClick = onHomeClick, modifier = Modifier.size(26.dp)) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = strings.clearSearch,
                            tint = palette.textSecondary,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
            }

            // Right: window buttons on top, ProfileAvatar below
            Column(
                modifier = Modifier.align(Alignment.TopEnd),
                horizontalAlignment = Alignment.End,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = onMinimize, modifier = Modifier.size(30.dp)) {
                        Icon(Icons.Default.Minimize, "Minimize", tint = palette.textSecondary, modifier = Modifier.size(16.dp))
                    }
                    IconButton(onClick = onToggleMaximize, modifier = Modifier.size(30.dp)) {
                        Icon(
                            imageVector = if (isMaximized) Icons.Default.FilterNone else Icons.Default.CropSquare,
                            contentDescription = if (isMaximized) "Restore" else "Maximize",
                            tint = palette.textSecondary,
                            modifier = Modifier.size(if (isMaximized) 13.dp else 15.dp),
                        )
                    }
                    IconButton(onClick = onCloseWindow, modifier = Modifier.size(30.dp)) {
                        Icon(Icons.Default.Close, "Close", tint = palette.textSecondary, modifier = Modifier.size(16.dp))
                    }
                }
                Spacer(Modifier.height(6.dp))
                Box(modifier = Modifier.padding(end = 6.dp)) {
                    auth()
                }
            }
        }
    }

    if (isMaximized) {
        Box(modifier = Modifier.fillMaxWidth()) {
            barContent()
        }
    } else {
        WindowDraggableArea(modifier = Modifier.fillMaxWidth()) {
            barContent()
        }
    }
}

@Composable
internal fun AuthControls(
    user: RosavieUser?,
    syncStatus: String,
    googleYouTubeSession: GoogleYouTubeSession? = null,
    onOpenCustomize: () -> Unit = {},
    onGoogleSignIn: suspend () -> Unit,
    onSignOut: () -> Unit,
    onGoogleYouTubeSignOut: () -> Unit = {},
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings
    var showDialog by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }

    Box {
        ProfileAvatar(
            spec = theme.spec,
            size = 40.dp,
            onClick = { expanded = true },
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = palette.surfacePanel,
        ) {
            if (googleYouTubeSession != null) {
                DropdownMenuItem(
                    text = {
                        Column {
                            Text(googleYouTubeSession.displayName, color = palette.textPrimary, fontWeight = FontWeight.SemiBold)
                            if (googleYouTubeSession.email.isNotBlank()) {
                                Text(googleYouTubeSession.email, color = palette.textSecondary, fontSize = 12.sp)
                            }
                            Text("YouTube Connected", color = palette.accent, fontSize = 11.sp)
                        }
                    },
                    onClick = {},
                )
                DropdownMenuItem(
                    text = { Text("Keluar Google YouTube", color = palette.textPrimary) },
                    onClick = { expanded = false; onGoogleYouTubeSignOut() },
                )
            }
            if (googleYouTubeSession == null && user == null) {
                DropdownMenuItem(
                    text = { Text(strings.signIn, color = palette.textPrimary, fontWeight = FontWeight.SemiBold) },
                    onClick = { expanded = false; showDialog = true },
                )
            } else if (user != null) {
                DropdownMenuItem(
                    text = {
                        Column {
                            Text(user.displayName, color = palette.textPrimary, fontWeight = FontWeight.SemiBold)
                            Text(user.email, color = palette.textSecondary, fontSize = 12.sp)
                        }
                    },
                    onClick = {},
                )
                DropdownMenuItem(
                    text = { Text(syncStatus, color = palette.accent, fontSize = 12.sp) },
                    onClick = {},
                )
                DropdownMenuItem(
                    text = { Text("Keluar", color = palette.textPrimary) },
                    onClick = { expanded = false; onSignOut() },
                )
            }
            HorizontalDivider(color = palette.outline)
            DropdownMenuItem(
                text = { Text(strings.appearanceCustomizeTitle, color = palette.textPrimary) },
                onClick = { expanded = false; onOpenCustomize() },
            )
        }
    }

    if (showDialog) LoginDialog({ showDialog = false }, onGoogleSignIn)
}

@Composable
private fun LoginDialog(
    onDismiss: () -> Unit,
    onGoogleSignIn: suspend () -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    var error by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            color = palette.surfacePanel,
            shape = RoundedCornerShape(RosavieRadii.panel),
            border = BorderStroke(1.dp, palette.outline),
        ) {
            Column(Modifier.width(390.dp).padding(28.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Masuk ke ${RosavieBranding.DISPLAY_NAME}",
                    style = RosavieTypography.sectionTitle,
                    color = palette.textPrimary,
                )
                Text(
                    text = "Masuk dengan Google untuk memuat playlist & lagu disukai YouTube kamu.",
                    color = palette.textSecondary,
                    fontSize = 13.sp,
                )
                error?.let { Text(it, color = palette.accent, fontSize = 12.sp) }
                Button(
                    onClick = {
                        busy = true; error = null
                        scope.launch {
                            try {
                                onGoogleSignIn()
                                onDismiss()
                            } catch (failure: Exception) {
                                error = failure.message ?: "Login Google gagal."
                            } finally {
                                busy = false
                            }
                        }
                    },
                    enabled = !busy,
                    modifier = Modifier.fillMaxWidth(),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = palette.accent, contentColor = palette.onAccent),
                ) {
                    Text(if (busy) "Menunggu browser…" else "Masuk dengan Google", fontWeight = FontWeight.SemiBold)
                }
                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
                    Text("Batal", color = palette.textSecondary)
                }
            }
        }
    }
}
