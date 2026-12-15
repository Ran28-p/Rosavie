package com.blueskyran.rosavie

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Face
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.nio.file.Path
import javax.swing.JFileChooser
import javax.swing.filechooser.FileNameExtensionFilter

@Composable
internal fun CustomizePanel(
    initialSpec: ThemeSpec,
    storageLocation: Path,
    onPreviewSpec: (ThemeSpec) -> Unit,
    onCommitSpec: (ThemeSpec) -> Unit,
    onCancel: () -> Unit,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings

    var draft by remember(initialSpec) { mutableStateOf(initialSpec) }
    var uploadError by remember { mutableStateOf<String?>(null) }

    fun updateDraft(transform: (ThemeSpec) -> ThemeSpec) {
        val next = transform(draft).sanitized()
        draft = next
        onPreviewSpec(next)
    }

    fun pickAndImport(category: String, onSuccess: (String) -> Unit) {
        val filter = if (category == "characters") {
            FileNameExtensionFilter("PNG image", "png")
        } else {
            FileNameExtensionFilter("Images (PNG, WebP, JPG)", "png", "webp", "jpg", "jpeg")
        }
        val chooser = JFileChooser().apply {
            fileFilter = filter
        }
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            val result = ThemeAssetStorage.importAsset(chooser.selectedFile.toPath(), category, storageLocation)
            result.onSuccess { path ->
                uploadError = null
                onSuccess(path)
            }.onFailure { err ->
                uploadError = err.message ?: "Gagal mengunggah gambar."
            }
        }
    }

    Surface(
        color = palette.surfacePanel,
        shape = RoundedCornerShape(RosavieRadii.card),
        border = BorderStroke(1.dp, palette.accent.copy(alpha = 0.30f)),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    "Animasi",
                    color = palette.textPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Switch(
                    checked = draft.animationEnabled,
                    onCheckedChange = { enabled ->
                        updateDraft { it.copy(animationEnabled = enabled) }
                    },
                )
            }

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val threeColumns = maxWidth >= 920.dp
                if (threeColumns) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        ColorPaletteColumn(
                            draft = draft,
                            onUpdate = ::updateDraft,
                            modifier = Modifier.weight(1.1f),
                        )
                        BackgroundThemeColumn(
                            draft = draft,
                            onUpdate = ::updateDraft,
                            onUploadBg = { pickAndImport("backgrounds") { path -> updateDraft { it.copy(heroBackgroundId = path) } } },
                            modifier = Modifier.weight(1f),
                        )
                        CharactersColumn(
                            draft = draft,
                            onUpdate = ::updateDraft,
                            onUploadCharacter = { pickAndImport("characters") { path -> updateDraft { it.copy(heroCharacterId = path) } } },
                            onUploadCompanion = { pickAndImport("companions") { path -> updateDraft { it.copy(companionId = "custom:$path") } } },
                            modifier = Modifier.weight(1.1f),
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        ColorPaletteColumn(draft = draft, onUpdate = ::updateDraft, modifier = Modifier.fillMaxWidth())
                        BackgroundThemeColumn(
                            draft = draft,
                            onUpdate = ::updateDraft,
                            onUploadBg = { pickAndImport("backgrounds") { path -> updateDraft { it.copy(heroBackgroundId = path) } } },
                            modifier = Modifier.fillMaxWidth(),
                        )
                        CharactersColumn(
                            draft = draft,
                            onUpdate = ::updateDraft,
                            onUploadCharacter = { pickAndImport("characters") { path -> updateDraft { it.copy(heroCharacterId = path) } } },
                            onUploadCompanion = { pickAndImport("companions") { path -> updateDraft { it.copy(companionId = "custom:$path") } } },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            }

            uploadError?.let { err ->
                Text(err, color = palette.accent, fontSize = 12.sp)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                TextButton(onClick = {
                    val resetSpec = ThemeSpec(language = draft.language)
                    draft = resetSpec
                    onPreviewSpec(resetSpec)
                    onCommitSpec(resetSpec)
                }) {
                    Text(strings.reset, color = palette.textSecondary)
                }
                Spacer(Modifier.width(8.dp))
                OutlinedButton(
                    onClick = {
                        onPreviewSpec(initialSpec)
                        onCancel()
                    },
                    shape = CircleShape,
                    border = BorderStroke(1.dp, palette.outline),
                ) {
                    Text(strings.cancel, color = palette.textPrimary)
                }
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = { onCommitSpec(draft) },
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = palette.accent, contentColor = palette.onAccent),
                ) {
                    Text(strings.save, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun PanelColumnBox(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    Surface(
        color = palette.surface,
        shape = RoundedCornerShape(RosavieRadii.card),
        border = BorderStroke(1.dp, palette.outline),
        modifier = modifier,
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(icon, contentDescription = null, tint = palette.accent, modifier = Modifier.size(18.dp))
                Text(title, style = RosavieTypography.cardTitle, color = palette.textPrimary)
            }
            content()
        }
    }
}

@Composable
private fun ColorPaletteColumn(
    draft: ThemeSpec,
    onUpdate: ((ThemeSpec) -> ThemeSpec) -> Unit,
    modifier: Modifier = Modifier,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings

    var editingTarget by remember { mutableIntStateOf(0) } // 0 = Accent, 1 = Background
    var selectedStopIndex by remember { mutableIntStateOf(0) }
    var showCustomGradient by remember { mutableStateOf(false) }

    val activeStops = if (editingTarget == 0) draft.accentStops else draft.backgroundStops
    val safeStopIndex = selectedStopIndex.coerceIn(0, (activeStops.size - 1).coerceAtLeast(0))
    val activeHex = activeStops.getOrElse(safeStopIndex) { "#E180B6" }

    fun applyHexToActiveStop(hex: String) {
        onUpdate { spec ->
            val current = (if (editingTarget == 0) spec.accentStops else spec.backgroundStops).toMutableList()
            if (safeStopIndex in current.indices) {
                current[safeStopIndex] = hex
            }
            if (editingTarget == 0) {
                spec.copy(presetId = "custom", accentStops = current)
            } else {
                spec.copy(presetId = "custom", backgroundStops = current)
            }
        }
    }

    PanelColumnBox(title = strings.customizeColorPalette, icon = Icons.Outlined.Palette, modifier = modifier) {
        // Preset chips
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            ThemeCatalog.presets.forEach { preset ->
                val selected = draft.presetId == preset.id
                SearchChip(preset.name, selected) {
                    onUpdate {
                        it.copy(
                            presetId = preset.id,
                            accentStops = preset.accentStops,
                            backgroundStops = preset.backgroundStops,
                            angleDeg = preset.angleDeg,
                        )
                    }
                }
            }
        }

        // 8 Swatches with name and hex
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeCatalog.swatches.chunked(4).forEach { rowSwatches ->
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    rowSwatches.forEach { swatch ->
                        val isSelected = activeHex.equals(swatch.hex, ignoreCase = true)
                        Column(
                            modifier = Modifier
                                .width(72.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { applyHexToActiveStop(swatch.hex) }
                                .padding(2.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(swatch.color)
                                    .border(
                                        width = if (isSelected) 2.dp else 1.dp,
                                        color = if (isSelected) palette.accent else palette.outline,
                                        shape = RoundedCornerShape(8.dp),
                                    ),
                            )
                            Spacer(Modifier.height(3.dp))
                            Text(
                                text = swatch.name,
                                color = palette.textPrimary,
                                fontSize = 10.sp,
                                lineHeight = 12.sp,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                softWrap = false,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = swatch.hex,
                                color = palette.textSecondary,
                                fontSize = 9.sp,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }

        // Custom gradient toggle + controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(strings.customizeCustomGradient, color = palette.textPrimary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            Switch(checked = showCustomGradient, onCheckedChange = { showCustomGradient = it })
        }

        if (showCustomGradient) {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                SearchChip("Accent", editingTarget == 0) { editingTarget = 0; selectedStopIndex = 0 }
                SearchChip("Background", editingTarget == 1) { editingTarget = 1; selectedStopIndex = 0 }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                activeStops.forEachIndexed { idx, hex ->
                    val c = parseHexColor(hex, palette.accent)
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(c)
                            .border(if (idx == safeStopIndex) 2.dp else 1.dp, if (idx == safeStopIndex) palette.accent else palette.outline, CircleShape)
                            .clickable { selectedStopIndex = idx },
                    )
                }
                if (activeStops.size < 3) {
                    Icon(
                        Icons.Outlined.Add,
                        contentDescription = "Add stop",
                        tint = palette.accent,
                        modifier = Modifier.size(20.dp).clickable {
                            onUpdate { spec ->
                                if (editingTarget == 0) spec.copy(presetId = "custom", accentStops = spec.accentStops + "#F2B99C")
                                else spec.copy(presetId = "custom", backgroundStops = spec.backgroundStops + "#332338")
                            }
                        },
                    )
                }
            }

            // Hex input + HSV sliders
            var hexInput by remember(activeHex, editingTarget, safeStopIndex) { mutableStateOf(activeHex) }
            val activeColor = parseHexColor(activeHex, palette.accent)
            val hsv = remember(activeColor) {
                val arr = FloatArray(3)
                java.awt.Color.RGBtoHSB(
                    (activeColor.red * 255).toInt(),
                    (activeColor.green * 255).toInt(),
                    (activeColor.blue * 255).toInt(),
                    arr,
                )
                arr
            }

            BasicTextField(
                value = hexInput,
                onValueChange = { next ->
                    hexInput = next
                    val parsed = runCatching { parseHexColor(next, Color.Unspecified) }.getOrNull()
                    if (parsed != null && parsed != Color.Unspecified) {
                        applyHexToActiveStop(parsed.toHexRgb())
                    }
                },
                singleLine = true,
                cursorBrush = SolidColor(palette.accent),
                textStyle = TextStyle(color = palette.textPrimary, fontSize = 12.sp),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(palette.surfaceInput)
                    .padding(horizontal = 10.dp, vertical = 7.dp),
            )

            LabeledSlider("Hue", hsv[0], 0f..1f) { h ->
                val rgb = java.awt.Color.HSBtoRGB(h, hsv[1], hsv[2])
                applyHexToActiveStop(Color(rgb).toHexRgb())
            }
            LabeledSlider("Sat", hsv[1], 0f..1f) { s ->
                val rgb = java.awt.Color.HSBtoRGB(hsv[0], s, hsv[2])
                applyHexToActiveStop(Color(rgb).toHexRgb())
            }
            LabeledSlider("Val", hsv[2], 0f..1f) { v ->
                val rgb = java.awt.Color.HSBtoRGB(hsv[0], hsv[1], v)
                applyHexToActiveStop(Color(rgb).toHexRgb())
            }
            LabeledSlider("${strings.customizeAngle}: ${draft.angleDeg.toInt()}°", draft.angleDeg, 0f..360f) { deg ->
                onUpdate { it.copy(angleDeg = deg) }
            }
        }
    }
}

@Composable
private fun BackgroundThemeColumn(
    draft: ThemeSpec,
    onUpdate: ((ThemeSpec) -> ThemeSpec) -> Unit,
    onUploadBg: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings

    PanelColumnBox(title = strings.customizeBgAndTheme, icon = Icons.Outlined.Image, modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            ThemeCatalog.builtInBackgrounds.forEach { bg ->
                val selected = draft.heroBackgroundId == bg.id
                val bmp = remember(bg.resourcePath) {
                    bg.resourcePath?.let { ThemeImageCache.loadBitmap(it, isCustomFile = false) }
                }
                Box(
                    modifier = Modifier
                        .width(68.dp)
                        .height(54.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .border(if (selected) 2.dp else 1.dp, if (selected) palette.accent else palette.outline, RoundedCornerShape(8.dp))
                        .clickable { onUpdate { it.copy(heroBackgroundId = bg.id) } },
                ) {
                    if (bmp != null) {
                        Image(bitmap = bmp, contentDescription = bg.name, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                    }
                }
            }
            // Upload [+] tile
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(palette.surfaceInput)
                    .border(1.dp, palette.outline, RoundedCornerShape(8.dp))
                    .clickable(onClick = onUploadBg),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Outlined.Add, contentDescription = strings.customizeUpload, tint = palette.accent)
            }
        }

        // Overlay options
        Text(strings.customizeOverlays, color = palette.textSecondary, fontSize = 11.sp)
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            ThemeCatalog.builtInOverlays.forEach { ov ->
                val selected = (draft.overlayId ?: "none") == ov.id
                SearchChip(ov.name, selected) {
                    onUpdate { it.copy(overlayId = if (ov.id == "none") null else ov.id) }
                }
            }
        }

        if (draft.overlayId != null) {
            LabeledSlider(strings.customizeOpacity, draft.overlayAlpha, 0f..1f) { v ->
                onUpdate { it.copy(overlayAlpha = v) }
            }
        }

        LabeledSlider(strings.customizeZoom, draft.heroZoom, 1f..2f) { z ->
            onUpdate { it.copy(heroZoom = z) }
        }
        LabeledSlider(strings.customizeFocusX, draft.heroFocusX, 0f..1f) { fx ->
            onUpdate { it.copy(heroFocusX = fx) }
        }
        LabeledSlider(strings.customizeFocusY, draft.heroFocusY, 0f..1f) { fy ->
            onUpdate { it.copy(heroFocusY = fy) }
        }
    }
}

@Composable
private fun CharactersColumn(
    draft: ThemeSpec,
    onUpdate: ((ThemeSpec) -> ThemeSpec) -> Unit,
    onUploadCharacter: () -> Unit,
    onUploadCompanion: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val strings = theme.strings
    var tab by remember { mutableIntStateOf(1) } // 0 = Hero Character, 1 = Chibi

    PanelColumnBox(title = strings.customizeIllustrations, icon = Icons.Outlined.AutoAwesome, modifier = modifier) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            SearchChip(strings.customizeTabCharacter, tab == 0) { tab = 0 }
            SearchChip(strings.customizeTabChibi, tab == 1) { tab = 1 }
        }

        if (tab == 0) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    strings.customizeShowCharacter,
                    color = palette.textPrimary,
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                )
                Switch(
                    checked = draft.heroCharacterId != null,
                    onCheckedChange = { show ->
                        onUpdate { it.copy(heroCharacterId = if (show) "default_placeholder" else null) }
                    },
                )
            }
            OutlinedButton(
                onClick = onUploadCharacter,
                shape = CircleShape,
                border = BorderStroke(1.dp, palette.outline),
            ) {
                Icon(Icons.Outlined.Add, contentDescription = null, tint = palette.accent, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    "${strings.customizeUpload} PNG",
                    color = palette.textPrimary,
                    fontSize = 12.sp,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(strings.heroCharacterUploadLimit, color = palette.textSecondary, fontSize = 11.sp)
                Text(strings.heroCharacterUploadRecommendation, color = palette.textSecondary, fontSize = 11.sp)
                Text(
                    strings.heroCharacterUploadGuidance,
                    color = palette.textSecondary,
                    fontSize = 11.sp,
                    lineHeight = 15.sp,
                )
            }
            if (draft.heroCharacterId != null) {
                LabeledSlider(strings.customizeScale, draft.characterScale, 0.5f..1.5f) { s ->
                    onUpdate { it.copy(characterScale = s) }
                }
                LabeledSlider(strings.customizeOffsetX, draft.characterOffsetX, -0.4f..0.4f) { ox ->
                    onUpdate { it.copy(characterOffsetX = ox) }
                }
                LabeledSlider(strings.customizeOffsetY, draft.characterOffsetY, -0.4f..0.4f) { oy ->
                    onUpdate { it.copy(characterOffsetY = oy) }
                }
            }
        } else {
            // Chibi preview + derived ProfileAvatar preview
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 110.dp, height = 104.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(palette.surfaceInput.copy(alpha = 0.5f)),
                    contentAlignment = Alignment.Center,
                ) {
                    val manifest = remember(draft) { CompanionCatalog.resolve(draft) }
                    val bmp = remember(manifest) {
                        ThemeImageCache.loadBitmap(manifest.imagePathFor(RovieVoiceState.IDLE), manifest.isCustomFile)
                    }
                    if (bmp != null) {
                        Image(bitmap = bmp, contentDescription = manifest.name, contentScale = ContentScale.Fit, modifier = Modifier.fillMaxSize().padding(4.dp))
                    } else {
                        Icon(Icons.Outlined.Face, contentDescription = null, tint = palette.accent)
                    }
                }
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ProfileAvatar(spec = draft, size = 34.dp)
                        Text("Avatar", color = palette.textSecondary, fontSize = 11.sp)
                    }
                    // Built-in chibis + upload
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        CompanionCatalog.builtIn.take(3).forEach { item ->
                            ChibiThumb(
                                path = item.states["idle"].orEmpty(),
                                selected = draft.companionId == item.id,
                                onClick = { onUpdate { it.copy(companionId = item.id) } },
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        CompanionCatalog.builtIn.drop(3).forEach { item ->
                            ChibiThumb(
                                path = item.states["idle"].orEmpty(),
                                selected = draft.companionId == item.id,
                                onClick = { onUpdate { it.copy(companionId = item.id) } },
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(palette.surfaceInput)
                                .border(1.dp, palette.outline, CircleShape)
                                .clickable(onClick = onUploadCompanion),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Outlined.Add, contentDescription = strings.customizeUpload, tint = palette.accent, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }

            // Bubble title & text
            CompactTextField(
                label = strings.customizeBubbleTitle,
                value = draft.bubbleTitle,
                onValueChange = { v -> onUpdate { it.copy(bubbleTitle = v) } },
            )
            CompactTextField(
                label = strings.customizeBubbleText,
                value = draft.bubbleText,
                onValueChange = { v -> onUpdate { it.copy(bubbleText = v) } },
            )

            // Custom companion tail & headCrop controls
            if (draft.companionId.startsWith("custom:")) {
                Text(strings.customizeTailDirection, color = palette.textSecondary, fontSize = 11.sp)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    BubbleTailDirection.entries.forEach { dir ->
                        SearchChip(dir.label, draft.tailDirection == dir.id) {
                            onUpdate { it.copy(tailDirection = dir.id) }
                        }
                    }
                }
                Text(strings.customizeHeadCrop, color = palette.textSecondary, fontSize = 11.sp)
                LabeledSlider("X", draft.customCompanionCropX, 0f..0.8f) { x ->
                    onUpdate { it.copy(customCompanionCropX = x) }
                }
                LabeledSlider("Y", draft.customCompanionCropY, 0f..0.8f) { y ->
                    onUpdate { it.copy(customCompanionCropY = y) }
                }
                LabeledSlider("Size", draft.customCompanionCropSize, 0.2f..1f) { s ->
                    onUpdate { it.copy(customCompanionCropSize = s) }
                }
            }
        }
    }
}

@Composable
private fun ChibiThumb(
    path: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    val bmp = remember(path) { ThemeImageCache.loadBitmap(path, isCustomFile = false) }
    Box(
        modifier = Modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(palette.surfaceInput)
            .border(if (selected) 2.dp else 1.dp, if (selected) palette.accent else palette.outline, CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (bmp != null) {
            Image(bitmap = bmp, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        }
    }
}

@Composable
private fun LabeledSlider(
    label: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            label,
            color = palette.textSecondary,
            fontSize = 11.sp,
            modifier = Modifier.width(88.dp),
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
        )
        Slider(
            value = value.coerceIn(range.start, range.endInclusive),
            onValueChange = onValueChange,
            valueRange = range,
            colors = SliderDefaults.colors(
                thumbColor = palette.accent,
                activeTrackColor = palette.accent,
                inactiveTrackColor = palette.textPrimary.copy(alpha = 0.2f),
            ),
            modifier = Modifier.weight(1f).height(24.dp),
        )
    }
}

@Composable
private fun CompactTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(label, color = palette.textSecondary, fontSize = 11.sp)
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            cursorBrush = SolidColor(palette.accent),
            textStyle = TextStyle(color = palette.textPrimary, fontSize = 12.sp),
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(palette.surfaceInput)
                .border(1.dp, palette.outline, RoundedCornerShape(8.dp))
                .padding(horizontal = 10.dp, vertical = 7.dp),
        )
    }
}
