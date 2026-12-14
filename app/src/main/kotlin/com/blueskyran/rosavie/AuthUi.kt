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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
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
private fun AuthInput(label: String, value: String, onValueChange: (String) -> Unit, password: Boolean = false) {
    val palette = RosavieThemeTokens.colors
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(label, color = palette.textSecondary, fontSize = 12.sp)
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(RosavieRadii.nav))
                .background(palette.surfaceInput)
                .border(1.dp, palette.outline, RoundedCornerShape(RosavieRadii.nav))
                .padding(13.dp),
            singleLine = true,
            cursorBrush = SolidColor(palette.accent),
            visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None,
            textStyle = TextStyle(color = palette.textPrimary, fontSize = 14.sp),
        )
    }
}

@Composable
internal fun AuthControls(
    user: RosavieUser?,
    syncStatus: String,
    googleYouTubeSession: GoogleYouTubeSession? = null,
    googleClientId: String = "",
    onOpenCustomize: () -> Unit = {},
    onAuthenticate: suspend (String, String, String, Boolean) -> Unit,
    onGoogleSignIn: suspend (String) -> Unit,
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
            if (user == null) {
                DropdownMenuItem(
                    text = { Text(strings.signIn, color = palette.textPrimary, fontWeight = FontWeight.SemiBold) },
                    onClick = { expanded = false; showDialog = true },
                )
            } else {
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

    if (showDialog) LoginDialog(googleClientId, { showDialog = false }, onAuthenticate, onGoogleSignIn)
}

@Composable
private fun LoginDialog(
    initialGoogleClientId: String,
    onDismiss: () -> Unit,
    onAuthenticate: suspend (String, String, String, Boolean) -> Unit,
    onGoogleSignIn: suspend (String) -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    var registering by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var googleClientId by remember(initialGoogleClientId) { mutableStateOf(initialGoogleClientId) }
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
                    text = if (registering) "Buat akun R.O.S.A.V.I.E" else "Selamat datang kembali",
                    style = RosavieTypography.sectionTitle,
                    color = palette.textPrimary,
                )
                Text(
                    text = "Masuk dengan Google untuk memuat playlist & lagu disukai YouTube kamu.",
                    color = palette.textSecondary,
                    fontSize = 13.sp,
                )
                if (initialGoogleClientId.isBlank()) {
                    AuthInput("Google OAuth Client ID (Desktop)", googleClientId, { googleClientId = it })
                }
                Button(
                    onClick = {
                        busy = true; error = null
                        scope.launch {
                            try {
                                onGoogleSignIn(googleClientId.trim())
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
                    colors = ButtonDefaults.buttonColors(containerColor = palette.surfaceInput, contentColor = palette.textPrimary),
                ) {
                    Text(if (busy) "Menunggu browser…" else "Masuk dengan Google (YouTube)", fontWeight = FontWeight.SemiBold)
                }
                HorizontalDivider(color = palette.outline)
                if (registering) AuthInput("Nama", name, { name = it })
                AuthInput("Email", email, { email = it })
                AuthInput("Kata sandi", password, { password = it }, true)
                error?.let { Text(it, color = palette.accent, fontSize = 12.sp) }
                Button(
                    onClick = {
                        if (!email.contains('@') || password.length < 6) {
                            error = "Masukkan email valid dan kata sandi minimal 6 karakter."
                            return@Button
                        }
                        busy = true; error = null
                        scope.launch {
                            try {
                                onAuthenticate(email.trim(), password, name.trim(), registering)
                                onDismiss()
                            } catch (failure: Exception) {
                                error = failure.message ?: "Autentikasi gagal."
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
                    Text(if (busy) "Menghubungkan…" else if (registering) "Daftar" else "Masuk")
                }
                TextButton(
                    onClick = { registering = !registering; error = null },
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                ) {
                    Text(if (registering) "Sudah punya akun? Masuk" else "Belum punya akun? Daftar", color = palette.textSecondary)
                }
                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) {
                    Text("Batal", color = palette.textSecondary)
                }
            }
        }
    }
}
