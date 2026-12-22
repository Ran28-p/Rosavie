package com.blueskyran.rosavie

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
internal fun AudioSettingsPanel(
    preferences: AudioPreferences,
    streamInfo: AudioStreamInfo?,
    audioEngine: AudioEngine?,
    integratedLufs: Double?,
    truePeakDbtp: Double?,
    analysisPending: Boolean,
    analysisError: String?,
    normalizationApplied: Boolean,
    equalizerError: String?,
    onPreview: (AudioPreferences) -> Unit,
    onCommit: (AudioPreferences) -> Unit,
) {
    val theme = LocalRosavieTheme.current
    val palette = theme.palette
    val copy = audioSettingsCopy(theme.spec.language == "id")
    var dspSupport by remember { mutableStateOf<FfmpegDspSupport?>(null) }
    LaunchedEffect(Unit) {
        dspSupport = withContext(Dispatchers.IO) {
            try {
                FfmpegDspSupportDetector.detect()
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (failure: Exception) {
                FfmpegDspSupport.unavailable(failure.message ?: "FFmpeg filter detection failed.")
            }
        }
    }
    val commit: (AudioPreferences) -> Unit = { updated ->
        onPreview(updated)
        onCommit(updated)
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            copy.audioSettingsTitle,
            modifier = Modifier.semantics { heading() },
            color = palette.textPrimary,
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold,
        )
        Text(copy.audioSettingsDescription, color = palette.textSecondary, fontSize = 12.sp)
        AudioSectionHeader(copy.qualityTitle)
        AudioQualityPreset.entries.forEach { preset ->
            val available = streamInfo == null || preset.supports(streamInfo)
            val selected = preferences.qualityPreset == preset
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(RosavieRadii.card))
                    .background(palette.surface)
                    .border(1.dp, if (selected) palette.accent else palette.outline, RoundedCornerShape(RosavieRadii.card))
                    .clickable(enabled = available) {
                        commit(preferences.copy(qualityPreset = preset))
                    }
                    .padding(horizontal = 14.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RadioButton(
                    selected = selected,
                    enabled = available,
                    onClick = {
                        if (available) commit(preferences.copy(qualityPreset = preset))
                    },
                )
                Column(modifier = Modifier.weight(1f).padding(start = 4.dp)) {
                    Text(presetLabel(preset), color = palette.textPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text(qualityDescription(preset, theme.spec.language == "id"), color = palette.textSecondary, fontSize = 11.sp)
                }
                Text(
                    when {
                        !available -> copy.unavailable
                        preset == AudioQualityPreset.HI_FI -> copy.sourceBased
                        else -> copy.available
                    },
                    color = if (available) palette.accent else palette.textSecondary,
                    fontSize = 10.sp,
                )
            }
        }
        if (streamInfo != null && !preferences.qualityPreset.supports(streamInfo)) {
            Text(
                qualityUnavailableReason(preferences.qualityPreset, streamInfo, theme.spec.language == "id"),
                color = palette.textSecondary,
                fontSize = 11.sp,
            )
        }

        EqualizerSection(
            preferences = preferences,
            copy = copy,
            onPreview = onPreview,
            onCommit = commit,
        )

        AudioSectionHeader(copy.processingTitle)
        DspProfile.entries.forEach { profile ->
            val available = profile == DspProfile.DIRECT || dspSupport?.let(profile::isAvailable) == true
            val selected = preferences.dspProfile == profile
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(RosavieRadii.card))
                    .background(palette.surface)
                    .border(1.dp, if (selected) palette.accent else palette.outline, RoundedCornerShape(RosavieRadii.card))
                    .clickable(enabled = available) {
                        commit(preferences.copy(dspProfile = profile))
                    }
                    .padding(horizontal = 14.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RadioButton(
                    selected = selected,
                    enabled = available,
                    onClick = {
                        if (available) commit(preferences.copy(dspProfile = profile))
                    },
                )
                Column(modifier = Modifier.weight(1f).padding(start = 4.dp)) {
                    Text(dspProfileLabel(profile), color = palette.textPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text(dspProfileDescription(profile, theme.spec.language == "id"), color = palette.textSecondary, fontSize = 11.sp)
                }
                Text(
                    when {
                        profile == DspProfile.DIRECT -> copy.available
                        dspSupport == null -> copy.detecting
                        dspSupport?.detectionError != null -> copy.dspCheckFailed
                        available -> copy.filtersReady
                        else -> dspSupport?.let {
                            "${copy.missingFilters}: ${profile.missingFilters(it).joinToString("/")}"
                        } ?: copy.unavailable
                    },
                    color = if (available) palette.accent else palette.textSecondary,
                    fontSize = 10.sp,
                )
            }
        }
        SettingsCard(copy.limiterTitle, limiterStatus(preferences.dspProfile, dspSupport, audioEngine, copy))
        Text(
            dspSupportStatus(dspSupport, theme.spec.language == "id"),
            color = if (dspSupport?.detectionError == null) palette.textSecondary else palette.error,
            fontSize = 11.sp,
        )
        Text(copy.dspRuntimeNote, color = palette.textSecondary, fontSize = 11.sp)
        equalizerError?.let { Text(it, color = palette.error, fontSize = 11.sp) }

        AudioSectionHeader(copy.loudnessTitle)
        SettingsCard(copy.normalization, copy.normalizationDescription) {
            Switch(
                checked = preferences.loudnessNormalizationEnabled,
                onCheckedChange = { commit(preferences.copy(loudnessNormalizationEnabled = it)) },
            )
        }
        Text(
            when {
                analysisPending -> copy.analyzing
                integratedLufs != null && truePeakDbtp != null -> {
                    "${copy.integrated}: ${"%.1f".format(Locale.ROOT, integratedLufs)} LUFS · " +
                        "${copy.truePeak}: ${"%.1f".format(Locale.ROOT, truePeakDbtp)} dBTP"
                }
                else -> copy.measurementUnavailable
            },
            color = palette.textSecondary,
            fontSize = 12.sp,
        )
        if (normalizationApplied) {
            Text(copy.normalizationActive, color = palette.accent, fontSize = 11.sp)
        }
        analysisError?.let { Text("${copy.analysisError}: $it", color = palette.error, fontSize = 11.sp) }
        Text(
            "${copy.targetLoudness}: ${"%.1f".format(Locale.ROOT, preferences.targetLufs)} LUFS",
            color = palette.textSecondary,
            fontSize = 12.sp,
        )
        var targetDraft by remember(preferences) { mutableStateOf(preferences) }
        Slider(
            value = targetDraft.targetLufs.toFloat(),
            onValueChange = { target ->
                targetDraft = targetDraft.copy(
                    targetLufs = target.toDouble().coerceIn(
                        AudioPreferences.MIN_TARGET_LUFS,
                        AudioPreferences.MAX_TARGET_LUFS,
                    ),
                )
                onPreview(targetDraft)
            },
            valueRange = AudioPreferences.MIN_TARGET_LUFS.toFloat()..AudioPreferences.MAX_TARGET_LUFS.toFloat(),
            steps = 8,
            onValueChangeFinished = { onCommit(targetDraft) },
        )

        AudioSectionHeader(if (theme.spec.language == "id") "Pemutaran & Cache Lanjutan" else "Advanced Playback & Cache")
        SettingsCard(
            if (theme.spec.language == "id") "Lewati segmen SponsorBlock" else "Skip SponsorBlock segments",
            if (theme.spec.language == "id") "Lewati otomatis intro, outro, dan jeda non-musik." else "Automatically skip non-music intros, outros, and intermissions.",
        ) {
            Switch(
                checked = preferences.sponsorBlockEnabled,
                onCheckedChange = { commit(preferences.copy(sponsorBlockEnabled = it)) },
            )
        }
        SettingsCard(
            if (theme.spec.language == "id") "Mode Karaoke (Reduksi Vokal)" else "Karaoke Mode (Vocal Reduction)",
            if (theme.spec.language == "id") "Kurangi vokal tengah menggunakan filter stereo FFmpeg." else "Attenuate center-panned vocals via FFmpeg stereo filter.",
        ) {
            Switch(
                checked = preferences.karaokeModeEnabled,
                onCheckedChange = { commit(preferences.copy(karaokeModeEnabled = it)) },
            )
        }
        SettingsCard(
            if (theme.spec.language == "id") "Lewati keheningan" else "Skip silence",
            if (theme.spec.language == "id") "Memangkas jeda sunyi panjang lewat filter FFmpeg PCM." else "Trim long silent sections via FFmpeg PCM filter.",
        ) {
            Switch(
                checked = preferences.skipSilenceEnabled,
                onCheckedChange = { commit(preferences.copy(skipSilenceEnabled = it)) },
            )
        }
        var crossfadeDraft by remember(preferences) { mutableStateOf(preferences) }
        Text(
            if (theme.spec.language == "id") {
                "Crossfade: ${"%.1f".format(Locale.ROOT, crossfadeDraft.crossfadeMs / 1000.0)} dtk"
            } else {
                "Crossfade: ${"%.1f".format(Locale.ROOT, crossfadeDraft.crossfadeMs / 1000.0)} s"
            },
            color = palette.textSecondary,
            fontSize = 12.sp,
        )
        Slider(
            value = crossfadeDraft.crossfadeMs.toFloat(),
            onValueChange = { value ->
                crossfadeDraft = crossfadeDraft.copy(crossfadeMs = value.toInt().coerceIn(0, AudioPreferences.MAX_CROSSFADE_MS))
                onPreview(crossfadeDraft)
            },
            valueRange = 0f..AudioPreferences.MAX_CROSSFADE_MS.toFloat(),
            steps = 23,
            onValueChangeFinished = { onCommit(crossfadeDraft) },
        )
        var pitchDraft by remember(preferences) { mutableStateOf(preferences) }
        Text(
            if (theme.spec.language == "id") {
                "Geser pitch (semitone): ${"%+.1f".format(Locale.ROOT, pitchDraft.semitoneShift)}"
            } else {
                "Pitch shift (semitones): ${"%+.1f".format(Locale.ROOT, pitchDraft.semitoneShift)}"
            },
            color = palette.textSecondary,
            fontSize = 12.sp,
        )
        Slider(
            value = pitchDraft.semitoneShift.toFloat(),
            onValueChange = { value ->
                val snapped = (kotlin.math.round(value * 2.0) / 2.0)
                    .coerceIn(AudioPreferences.MIN_SEMITONE_SHIFT, AudioPreferences.MAX_SEMITONE_SHIFT)
                pitchDraft = pitchDraft.copy(semitoneShift = snapped)
                onPreview(pitchDraft)
            },
            valueRange = AudioPreferences.MIN_SEMITONE_SHIFT.toFloat()..AudioPreferences.MAX_SEMITONE_SHIFT.toFloat(),
            steps = 47,
            onValueChangeFinished = { onCommit(pitchDraft) },
        )
        if (pitchDraft.semitoneShift != 0.0) {
            TextButton(onClick = { commit(preferences.copy(semitoneShift = 0.0)) }) {
                Text(if (theme.spec.language == "id") "Reset pitch ke 0" else "Reset pitch to 0")
            }
        }
        SettingsCard(
            if (theme.spec.language == "id") "Cache audio lokal" else "Local audio cache",
            if (theme.spec.language == "id") "Simpan stream yang sudah diputar agar putar ulang instan." else "Keep played streams on disk for instant replay.",
        ) {
            Switch(
                checked = preferences.audioCacheEnabled,
                onCheckedChange = { commit(preferences.copy(audioCacheEnabled = it)) },
            )
        }
        if (preferences.audioCacheEnabled) {
            var cacheCapDraft by remember(preferences) { mutableStateOf(preferences) }
            Text(
                if (theme.spec.language == "id") {
                    "Batas cache audio: ${cacheCapDraft.audioCacheCapGb} GB"
                } else {
                    "Audio cache limit: ${cacheCapDraft.audioCacheCapGb} GB"
                },
                color = palette.textSecondary,
                fontSize = 12.sp,
            )
            Slider(
                value = cacheCapDraft.audioCacheCapGb.toFloat(),
                onValueChange = { value ->
                    cacheCapDraft = cacheCapDraft.copy(
                        audioCacheCapGb = value.toInt().coerceIn(
                            AudioPreferences.MIN_AUDIO_CACHE_CAP_GB,
                            AudioPreferences.MAX_AUDIO_CACHE_CAP_GB,
                        ),
                    )
                    onPreview(cacheCapDraft)
                },
                valueRange = AudioPreferences.MIN_AUDIO_CACHE_CAP_GB.toFloat()..AudioPreferences.MAX_AUDIO_CACHE_CAP_GB.toFloat(),
                steps = AudioPreferences.MAX_AUDIO_CACHE_CAP_GB - AudioPreferences.MIN_AUDIO_CACHE_CAP_GB - 1,
                onValueChangeFinished = { onCommit(cacheCapDraft) },
            )
        }

        AudioSectionHeader(copy.playbackInformationTitle)
        SettingsCard(copy.sourceFormat, streamInfo?.formatLabel ?: copy.waitingForStream)
        SettingsCard(
            copy.sourceDetails,
            streamInfo?.let {
                "${it.bitrateLabel()} · ${it.bitDepthLabel()} · ${it.sampleRateLabel()}"
            } ?: copy.sourceDetailsUnavailable,
        )
        SettingsCard(copy.processingOutput, processingOutputFormat(audioEngine, copy))
        SettingsCard(copy.activeEngine, activeEngineLabel(audioEngine, copy))
    }
}

@Composable
private fun EqualizerSection(
    preferences: AudioPreferences,
    copy: AudioSettingsCopy,
    onPreview: (AudioPreferences) -> Unit,
    onCommit: (AudioPreferences) -> Unit,
) {
    val palette = RosavieThemeTokens.colors
    AudioSectionHeader(copy.equalizerTitle)
    SettingsCard(copy.equalizerEnabled, copy.equalizerDescription) {
        Switch(
            checked = preferences.equalizerEnabled,
            onCheckedChange = { onCommit(preferences.copy(equalizerEnabled = it)) },
        )
    }
    if (!preferences.equalizerEnabled) return

    EqualizerCurve(preferences.bandGainsDb)
    LazyRow(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
        items(EqualizerPreset.entries.filterNot { it == EqualizerPreset.CUSTOM }, key = EqualizerPreset::settingKey) { preset ->
            SearchChip(
                label = presetLabel(preset),
                selected = preferences.equalizerPreset == preset,
            ) {
                onCommit(preferences.withPreset(preset))
            }
        }
        if (preferences.equalizerPreset == EqualizerPreset.CUSTOM) {
            item {
                Text(copy.customCurve, color = palette.accent, fontSize = 11.sp)
            }
        }
    }
    var bandDraft by remember(preferences) { mutableStateOf(preferences) }
    EQUALIZER_FREQUENCIES_HZ.chunked(5).forEachIndexed { rowIndex, frequencies ->
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            frequencies.forEachIndexed { columnIndex, frequency ->
                val bandIndex = rowIndex * 5 + columnIndex
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        frequencyLabel(frequency),
                        color = palette.textSecondary,
                        fontSize = 10.sp,
                    )
                    Slider(
                        value = bandDraft.bandGainsDb[bandIndex].toFloat(),
                        onValueChange = { gain ->
                            bandDraft = bandDraft.withBandGain(bandIndex, gain.toDouble())
                            onPreview(bandDraft)
                        },
                        valueRange = AudioPreferences.MIN_BAND_GAIN_DB.toFloat()..
                            AudioPreferences.MAX_BAND_GAIN_DB.toFloat(),
                        steps = 23,
                        onValueChangeFinished = { onCommit(bandDraft) },
                    )
                    Text(
                        "${bandDraft.bandGainsDb[bandIndex].toInt()} dB",
                        color = palette.textSecondary,
                        fontSize = 10.sp,
                    )
                }
            }
        }
    }
    var preampDraft by remember(preferences) { mutableStateOf(preferences) }
    Text(
        "${copy.preamp}: ${"%.1f".format(Locale.ROOT, preampDraft.preampDb)} dB",
        color = palette.textSecondary,
        fontSize = 12.sp,
    )
    Slider(
        value = preampDraft.preampDb.toFloat(),
        onValueChange = { gain ->
            preampDraft = preampDraft.copy(
                preampDb = gain.toDouble().coerceIn(
                    AudioPreferences.MIN_PREAMP_DB,
                    AudioPreferences.MAX_PREAMP_DB,
                ),
            )
            onPreview(preampDraft)
        },
        valueRange = AudioPreferences.MIN_PREAMP_DB.toFloat()..AudioPreferences.MAX_PREAMP_DB.toFloat(),
        steps = 23,
        onValueChangeFinished = { onCommit(preampDraft) },
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
    ) {
        TextButton(onClick = {
            onCommit(
                preferences.copy(
                    equalizerEnabled = true,
                    equalizerPreset = EqualizerPreset.FLAT,
                    bandGainsDb = EqualizerPreset.FLAT.gainsDb,
                    preampDb = 0.0,
                ),
            )
        }) {
            Text(copy.resetEqualizer)
        }
    }
}

@Composable
private fun AudioSectionHeader(title: String) {
    val palette = RosavieThemeTokens.colors
    Text(
        title,
        modifier = Modifier.semantics { heading() },
        color = palette.textPrimary,
        fontSize = 17.sp,
        fontWeight = FontWeight.SemiBold,
    )
}

@Composable
private fun EqualizerCurve(gainsDb: List<Double>) {
    val palette = RosavieThemeTokens.colors
    val animatedGains = gainsDb.map { gain ->
        animateFloatAsState(gain.toFloat(), animationSpec = tween(160), label = "equalizer-gain").value
    }
    Canvas(Modifier.fillMaxWidth().height(76.dp).padding(horizontal = 8.dp)) {
        val centerY = size.height / 2f
        drawLine(
            color = palette.outline,
            start = Offset(0f, centerY),
            end = Offset(size.width, centerY),
            strokeWidth = 1.dp.toPx(),
        )
        val points = animatedGains.mapIndexed { index, gain ->
            val x = size.width * index / (animatedGains.lastIndex.coerceAtLeast(1))
            val y = centerY - (gain.coerceIn(-12f, 12f) / 12f * size.height * 0.42f)
            Offset(x, y)
        }
        val curve = Path().apply {
            points.forEachIndexed { index, point ->
                if (index == 0) moveTo(point.x, point.y) else lineTo(point.x, point.y)
            }
        }
        drawPath(curve, palette.accent, style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round))
        points.forEach { drawCircle(palette.accent, radius = 3.dp.toPx(), center = it) }
    }
}

private fun presetLabel(preset: AudioQualityPreset): String = when (preset) {
    AudioQualityPreset.STANDARD -> "Standard"
    AudioQualityPreset.HI_FI -> "Hi-Fi (Best Source)"
}

private fun dspProfileLabel(profile: DspProfile): String = when (profile) {
    DspProfile.DIRECT -> "Direct (Native Playback)"
    DspProfile.HI_RES_UPSAMPLING -> "Hi-Res Upsampling (24-bit / 96 kHz PCM)"
    DspProfile.ACOUSTIC_CLARITY -> "Acoustic Clarity (24-bit / 96 kHz + Crystalizer)"
}

private fun dspProfileDescription(profile: DspProfile, indonesian: Boolean): String = when (profile) {
    DspProfile.DIRECT -> if (indonesian) {
        "Pemutaran langsung tanpa resampling atau DSP tambahan (JavaFX untuk MP4/AAC, FFmpeg PCM untuk Opus WebM)."
    } else {
        "Direct playback without resampling or extra DSP (JavaFX for MP4/AAC, FFmpeg PCM for Opus WebM)."
    }
    DspProfile.HI_RES_UPSAMPLING -> if (indonesian) {
        "Resampling SoXR ke PCM 24-bit/96kHz; tidak menambah detail asli dari sumber lossy."
    } else {
        "SoXR resampling to 24-bit/96kHz PCM; does not restore lost detail from lossy sources."
    }
    DspProfile.ACOUSTIC_CLARITY -> if (indonesian) {
        "Crystalizer halus + SoXR 24-bit/96kHz untuk menonjolkan detail transien."
    } else {
        "Subtle crystalizer + SoXR 24-bit/96kHz to reveal transient detail."
    }
}

private fun dspSupportStatus(support: FfmpegDspSupport?, indonesian: Boolean): String {
    if (support == null) return if (indonesian) "Memeriksa filter FFmpeg..." else "Checking FFmpeg filters..."
    support.detectionError?.let {
        return if (indonesian) "Pemeriksaan filter FFmpeg gagal: $it" else "FFmpeg filter check failed: $it"
    }
    val required = listOf("aresample", "crystalizer", "alimiter", "acompressor")
    val filters = required.joinToString(" · ") { name ->
        "$name: ${if (name in support.filters) "OK" else if (indonesian) "tidak tersedia" else "unavailable"}"
    }
    val resampler = when {
        "aresample" !in support.filters -> if (indonesian) "resampler tidak tersedia" else "resampler unavailable"
        support.soxrResampler -> "SoXR"
        indonesian -> "SWR internal"
        else -> "internal SWR"
    }
    val binary = support.binaryPath ?: if (indonesian) "FFmpeg tidak ditemukan" else "FFmpeg not found"
    return "$binary · $filters · $resampler"
}

private fun limiterStatus(
    profile: DspProfile,
    support: FfmpegDspSupport?,
    audioEngine: AudioEngine?,
    copy: AudioSettingsCopy,
): String {
    if (profile == DspProfile.DIRECT) return copy.limiterStandard
    if (support == null) return copy.detecting
    support.detectionError?.let { return "${copy.dspCheckFailed}: $it" }
    val limiter = support.limiterFilter ?: return "${copy.unavailable}: alimiter/acompressor"
    if (!profile.isAvailable(support)) {
        return "${copy.unavailable}: ${profile.missingFilters(support).joinToString("/")}"
    }
    return when (audioEngine) {
        AudioEngine.FFMPEG_PCM -> "${copy.limiterActive}: $limiter"
        AudioEngine.JAVA_FX -> copy.limiterFallback
        null -> "${copy.limiterReady}: $limiter"
    }
}

private fun processingOutputFormat(
    audioEngine: AudioEngine?,
    copy: AudioSettingsCopy,
): String =
    when (audioEngine) {
        AudioEngine.FFMPEG_PCM -> copy.ffmpegOutputFormat
        AudioEngine.JAVA_FX -> copy.javaFxOutputUnknown
        null -> copy.engineInactive
    }

private fun activeEngineLabel(audioEngine: AudioEngine?, copy: AudioSettingsCopy): String =
    when (audioEngine) {
        AudioEngine.FFMPEG_PCM -> "FFmpeg PCM"
        AudioEngine.JAVA_FX -> "JavaFX"
        null -> copy.engineInactive
    }

private fun qualityDescription(preset: AudioQualityPreset, indonesian: Boolean): String = when (preset) {
    AudioQualityPreset.STANDARD -> if (indonesian) {
        "Memprioritaskan stream audio standar (MP4/AAC ~128 kbps) agar lebih hemat kuota."
    } else {
        "Prioritizes standard audio streams (MP4/AAC ~128 kbps) for lower bandwidth."
    }
    AudioQualityPreset.HI_FI -> if (indonesian) {
        "Memprioritaskan stream sumber terbaik yang tersedia (Opus WebM atau AAC bitrate tertinggi)."
    } else {
        "Prioritizes the highest-quality source stream available (Opus WebM or highest-bitrate AAC)."
    }
}

private fun qualityUnavailableReason(
    @Suppress("UNUSED_PARAMETER") preset: AudioQualityPreset,
    streamInfo: AudioStreamInfo?,
    indonesian: Boolean,
): String {
    if (streamInfo == null) {
        return if (indonesian) {
            "Belum ada stream. Format dan kualitas sumber belum dapat diverifikasi."
        } else {
            "No stream loaded. Source format and quality cannot be verified yet."
        }
    }
    val mime = streamInfo.mimeType.orEmpty()
    val isSupportedContainer = mime.contains("audio/mp4", ignoreCase = true) ||
        mime.contains("audio/webm", ignoreCase = true)
    return if (!isSupportedContainer) {
        if (indonesian) {
            "Decoder saat ini hanya menerima stream MP4/AAC atau WebM/Opus; format sumber ini tidak kompatibel."
        } else {
            "The current decoder accepts MP4/AAC or WebM/Opus streams only; this source format is incompatible."
        }
    } else if (indonesian) {
        "Sample rate sumber belum lengkap; kualitas belum terverifikasi."
    } else {
        "Source sample rate is missing; quality is unverified."
    }
}

private fun presetLabel(preset: EqualizerPreset): String = when (preset) {
    EqualizerPreset.FLAT -> "Flat"
    EqualizerPreset.POP -> "Pop"
    EqualizerPreset.ROCK -> "Rock"
    EqualizerPreset.JAZZ -> "Jazz"
    EqualizerPreset.CLASSICAL -> "Classical"
    EqualizerPreset.ACOUSTIC -> "Acoustic"
    EqualizerPreset.BASS_BOOST -> "Bass Boost"
    EqualizerPreset.TREBLE_BOOST -> "Treble Boost"
    EqualizerPreset.VOCAL -> "Vocal"
    EqualizerPreset.CUSTOM -> "Custom"
}

private fun frequencyLabel(frequency: Int): String =
    if (frequency >= 1_000) "${frequency / 1_000} kHz" else "$frequency Hz"

private data class AudioSettingsCopy(
    val audioSettingsTitle: String,
    val audioSettingsDescription: String,
    val detecting: String,
    val dspCheckFailed: String,
    val dspRuntimeNote: String,
    val filtersReady: String,
    val qualityTitle: String,
    val processingTitle: String,
    val limiterTitle: String,
    val limiterStandard: String,
    val limiterActive: String,
    val limiterReady: String,
    val limiterFallback: String,
    val playbackInformationTitle: String,
    val sourceFormat: String,
    val sourceDetails: String,
    val processingOutput: String,
    val activeEngine: String,
    val engineInactive: String,
    val javaFxOutputUnknown: String,
    val ffmpegOutputFormat: String,
    val available: String,
    val unavailable: String,
    val sourceBased: String,
    val checkingSource: String,
    val waitingForStream: String,
    val sourceDetailsUnavailable: String,
    val missingFilters: String,
    val equalizerTitle: String,
    val equalizerEnabled: String,
    val equalizerDescription: String,
    val customCurve: String,
    val preamp: String,
    val resetEqualizer: String,
    val loudnessTitle: String,
    val normalization: String,
    val normalizationDescription: String,
    val integrated: String,
    val truePeak: String,
    val analyzing: String,
    val measurementUnavailable: String,
    val analysisError: String,
    val normalizationActive: String,
    val targetLoudness: String,
)

private fun audioSettingsCopy(indonesian: Boolean) = if (indonesian) {
    AudioSettingsCopy(
        audioSettingsTitle = "Pengaturan audio",
        audioSettingsDescription = "Kualitas sumber, pemrosesan, loudness, dan jalur playback aktual.",
        detecting = "Memeriksa",
        dspCheckFailed = "Gagal memeriksa",
        dspRuntimeNote = "Status filter belum menjamin decoder dan perangkat PCM kompatibel; jika DSP gagal, pemutar kembali ke JavaFX.",
        filtersReady = "Filter siap",
        qualityTitle = "Kualitas audio",
        processingTitle = "Pemrosesan audio",
        limiterTitle = "Limiter",
        limiterStandard = "Tidak aktif pada mode Direct.",
        limiterActive = "Aktif pada output DSP",
        limiterReady = "Siap; aktif saat DSP PCM diputar",
        limiterFallback = "Tidak aktif: playback memakai fallback JavaFX.",
        playbackInformationTitle = "Informasi pemutaran",
        sourceFormat = "Format sumber aktual",
        sourceDetails = "Bitrate · bit depth · sample rate",
        processingOutput = "Format output pemrosesan",
        activeEngine = "Engine audio aktif",
        engineInactive = "Belum ada stream aktif.",
        javaFxOutputUnknown = "Format output tidak dilaporkan oleh JavaFX.",
        ffmpegOutputFormat = "PCM stereo 24-bit / 96 kHz dari FFmpeg; perangkat audio dapat mengonversi format.",
        available = "Tersedia",
        unavailable = "Tidak tersedia",
        sourceBased = "Sesuai sumber",
        checkingSource = "Menunggu sumber",
        waitingForStream = "Menunggu stream",
        sourceDetailsUnavailable = "Format belum diketahui · bitrate belum diketahui · bit depth belum diketahui",
        missingFilters = "Filter tidak tersedia",
        equalizerTitle = "Equalizer",
        equalizerEnabled = "Aktifkan equalizer",
        equalizerDescription = "Perubahan gain diterapkan langsung ke pemutar aktif.",
        customCurve = "Kurva kustom",
        preamp = "Preamp",
        resetEqualizer = "Reset equalizer",
        loudnessTitle = "Loudness",
        normalization = "Normalisasi loudness",
        normalizationDescription = "Analisis EBU R128 membatasi gain agar true peak tidak melewati -1 dBTP.",
        integrated = "Integrated",
        truePeak = "True peak",
        analyzing = "Menganalisis loudness...",
        measurementUnavailable = "Integrated LUFS belum tersedia untuk stream ini.",
        analysisError = "Analisis tidak tersedia",
        normalizationActive = "Normalisasi aktif untuk stream ini.",
        targetLoudness = "Target loudness",
    )
} else {
    AudioSettingsCopy(
        audioSettingsTitle = "Audio Settings",
        audioSettingsDescription = "Source quality, processing, loudness, and active playback route.",
        detecting = "Checking",
        dspCheckFailed = "Check failed",
        dspRuntimeNote = "Filter support does not guarantee source-decoder or PCM-device compatibility; DSP failure falls back to JavaFX.",
        filtersReady = "Filters ready",
        qualityTitle = "Audio quality",
        processingTitle = "Audio Processing",
        limiterTitle = "Limiter",
        limiterStandard = "Inactive in Direct mode.",
        limiterActive = "Active on DSP output",
        limiterReady = "Ready; activates during DSP PCM playback",
        limiterFallback = "Inactive: playback fell back to JavaFX.",
        playbackInformationTitle = "Playback information",
        sourceFormat = "Actual source format",
        sourceDetails = "Bitrate · bit depth · sample rate",
        processingOutput = "Processing output format",
        activeEngine = "Active audio engine",
        engineInactive = "No active stream.",
        javaFxOutputUnknown = "JavaFX does not report its output format.",
        ffmpegOutputFormat = "24-bit / 96 kHz stereo PCM from FFmpeg; the audio device may convert it.",
        available = "Available",
        unavailable = "Unavailable",
        sourceBased = "Source based",
        checkingSource = "Waiting for source",
        waitingForStream = "Waiting for stream",
        sourceDetailsUnavailable = "Format unknown · bitrate unknown · bit depth unknown",
        missingFilters = "Missing filters",
        equalizerTitle = "Equalizer",
        equalizerEnabled = "Enable equalizer",
        equalizerDescription = "Gain changes apply to the active player in real time.",
        customCurve = "Custom curve",
        preamp = "Preamp",
        resetEqualizer = "Reset equalizer",
        loudnessTitle = "Loudness",
        normalization = "Loudness normalization",
        normalizationDescription = "EBU R128 analysis limits gain to keep true peak at or below -1 dBTP.",
        integrated = "Integrated",
        truePeak = "True peak",
        analyzing = "Analyzing loudness...",
        measurementUnavailable = "Integrated LUFS is unavailable for this stream.",
        analysisError = "Analysis unavailable",
        normalizationActive = "Normalization applied to this stream.",
        targetLoudness = "Target loudness",
    )
}
