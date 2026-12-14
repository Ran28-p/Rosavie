package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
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
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Minimize
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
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
    val barContent: @Composable () -> Unit = {
        Row(
            Modifier
                .fillMaxWidth()
                .pointerInput(onToggleMaximize) {
                    detectTapGestures(onDoubleTap = { onToggleMaximize() })
                }
                .padding(start = 24.dp, end = 14.dp, top = 12.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(
                onClick = onHomeClick,
                modifier = Modifier.size(40.dp).clip(CircleShape).background(RosavieColors.raised.copy(alpha = .82f)),
            ) {
                Icon(Icons.Default.Home, "Beranda", tint = RosavieColors.text, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(10.dp))
            Row(
                Modifier.weight(1f).height(42.dp).clip(CircleShape).background(RosavieColors.raised.copy(alpha = .82f)).padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Default.Search, null, tint = RosavieColors.muted, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(10.dp))
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(color = RosavieColors.text, fontSize = 14.sp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { onSearch() }),
                    decorationBox = { inner ->
                        Box {
                            if (query.isEmpty()) Text("Cari lagu, album, artis, playlist, atau video", color = RosavieColors.muted, fontSize = 14.sp)
                            inner()
                        }
                    },
                )
                if (query.isNotEmpty()) {
                    IconButton(onClick = onHomeClick, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.Close, "Bersihkan pencarian", tint = RosavieColors.muted, modifier = Modifier.size(16.dp))
                    }
                }
                TextButton(onClick = onSearch) { Text("Cari", color = RosavieColors.accent, fontWeight = FontWeight.SemiBold) }
            }
            Spacer(Modifier.width(14.dp))
            auth()
            Spacer(Modifier.width(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(2.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onMinimize, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Minimize, "Perkecil", tint = RosavieColors.muted, modifier = Modifier.size(17.dp))
                }
                IconButton(onClick = onToggleMaximize, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = if (isMaximized) Icons.Default.FilterNone else Icons.Default.CropSquare,
                        contentDescription = if (isMaximized) "Pulihkan" else "Perbesar",
                        tint = RosavieColors.muted,
                        modifier = Modifier.size(if (isMaximized) 14.dp else 16.dp),
                    )
                }
                IconButton(onClick = onCloseWindow, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Close, "Tutup", tint = RosavieColors.muted, modifier = Modifier.size(17.dp))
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
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) { Text(label, color = RosavieColors.muted, fontSize = 12.sp); BasicTextField(value, onValueChange, modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(11.dp)).background(RosavieColors.raised).padding(13.dp), singleLine = true, visualTransformation = if (password) PasswordVisualTransformation() else androidx.compose.ui.text.input.VisualTransformation.None, textStyle = androidx.compose.ui.text.TextStyle(color = RosavieColors.text, fontSize = 14.sp)) }
}

@Composable
internal fun AuthControls(
    user: RosavieUser?,
    syncStatus: String,
    onAuthenticate: suspend (String, String, String, Boolean) -> Unit,
    onGoogleSignIn: suspend () -> Unit,
    onSignOut: () -> Unit,
) {
    var showDialog by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    if (user == null) {
        Button(onClick = { showDialog = true }, shape = CircleShape, colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.text, contentColor = RosavieColors.background)) { Text("Masuk", fontWeight = FontWeight.SemiBold) }
    } else {
        Surface(Modifier.size(38.dp).clip(CircleShape).clickable { expanded = true }, color = RosavieColors.accent, shape = CircleShape) {
            Box(contentAlignment = Alignment.Center) { Text(user.displayName.firstOrNull()?.uppercase() ?: "A", color = RosavieColors.background, fontWeight = FontWeight.Bold) }
        }
        DropdownMenu(expanded, onDismissRequest = { expanded = false }, containerColor = RosavieColors.surface) {
            DropdownMenuItem(text = { Column { Text(user.displayName, color = RosavieColors.text); Text(user.email, color = RosavieColors.muted, fontSize = 12.sp) } }, onClick = {})
            DropdownMenuItem(text = { Text(syncStatus, color = RosavieColors.accent) }, onClick = {})
            DropdownMenuItem(text = { Text("Pengaturan Akun", color = RosavieColors.text) }, onClick = { expanded = false })
            DropdownMenuItem(text = { Text("Keluar", color = RosavieColors.text) }, onClick = { expanded = false; onSignOut() })
        }
    }
    if (showDialog) LoginDialog({ showDialog = false }, onAuthenticate, onGoogleSignIn)
}

@Composable
private fun LoginDialog(
    onDismiss: () -> Unit,
    onAuthenticate: suspend (String, String, String, Boolean) -> Unit,
    onGoogleSignIn: suspend () -> Unit,
) {
    var registering by remember { mutableStateOf(false) }; var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }; var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }; var busy by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Dialog(onDismissRequest = onDismiss) {
        Surface(color = RosavieColors.surface, shape = RoundedCornerShape(24.dp), border = androidx.compose.foundation.BorderStroke(1.dp, RosavieColors.outline)) {
            Column(Modifier.width(390.dp).padding(28.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(if (registering) "Buat akun R.O.S.A.V.I.E" else "Selamat datang kembali", color = RosavieColors.text, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                Text("Sinkronkan playlist, suka, dan pengaturan di semua perangkat.", color = RosavieColors.muted, fontSize = 13.sp)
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
                    shape = RoundedCornerShape(13.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.raised, contentColor = RosavieColors.text),
                ) {
                    Text(if (busy) "Menunggu browser…" else "Masuk dengan Google", fontWeight = FontWeight.SemiBold)
                }
                HorizontalDivider(color = RosavieColors.outline)
                if (registering) AuthInput("Nama", name, { name = it })
                AuthInput("Email", email, { email = it }); AuthInput("Kata sandi", password, { password = it }, true)
                error?.let { Text(it, color = Color(0xFFFF9A8B), fontSize = 12.sp) }
                Button(onClick = {
                    if (!email.contains('@') || password.length < 6) { error = "Masukkan email valid dan kata sandi minimal 6 karakter."; return@Button }
                    busy = true; error = null
                    scope.launch { try { onAuthenticate(email.trim(), password, name.trim(), registering); onDismiss() } catch (failure: Exception) { error = failure.message ?: "Autentikasi gagal." } finally { busy = false } }
                }, enabled = !busy, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(13.dp), colors = ButtonDefaults.buttonColors(containerColor = RosavieColors.accent, contentColor = RosavieColors.background)) { Text(if (busy) "Menghubungkan…" else if (registering) "Daftar" else "Masuk") }
                TextButton(onClick = { registering = !registering; error = null }, modifier = Modifier.align(Alignment.CenterHorizontally)) { Text(if (registering) "Sudah punya akun? Masuk" else "Belum punya akun? Daftar", color = RosavieColors.muted) }
                TextButton(onClick = onDismiss, modifier = Modifier.align(Alignment.End)) { Text("Batal", color = RosavieColors.muted) }
            }
        }
    }
}
