package com.blueskyran.rosavie

internal enum class AudioQualityPreset(val settingKey: String) {
    STANDARD("standard"),
    HI_FI("hi-fi"),
    ;

    fun supports(stream: AudioStreamInfo): Boolean {
        val mime = stream.mimeType?.takeIf(String::isNotBlank) ?: return false
        val isSupportedContainer = mime.contains("audio/mp4", ignoreCase = true) ||
            mime.contains("audio/webm", ignoreCase = true)
        return isSupportedContainer && stream.sampleRateHz?.let { it > 0 } == true
    }

    companion object {
        fun fromSetting(value: String?): AudioQualityPreset = when (value) {
            STANDARD.settingKey -> STANDARD
            HI_FI.settingKey, "very-high", "lossless", "hi-res" -> HI_FI
            else -> HI_FI
        }
    }
}

internal enum class AudioEngine {
    JAVA_FX,
    FFMPEG_PCM,
}

internal enum class EqualizerPreset(val settingKey: String) {
    FLAT("flat"),
    POP("pop"),
    ROCK("rock"),
    JAZZ("jazz"),
    CLASSICAL("classical"),
    ACOUSTIC("acoustic"),
    BASS_BOOST("bass-boost"),
    TREBLE_BOOST("treble-boost"),
    VOCAL("vocal"),
    CUSTOM("custom"),
    ;

    val gainsDb: List<Double>
        get() = CURVES.getValue(this)

    companion object {
        fun fromSetting(value: String?): EqualizerPreset =
            entries.firstOrNull { it.settingKey == value } ?: FLAT

        private val CURVES = mapOf(
            FLAT to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0),
            POP to listOf(-1.0, 1.0, 3.0, 4.0, 2.0, 0.0, -0.5, 0.0, 1.5, 2.0),
            ROCK to listOf(4.0, 3.0, 1.0, -1.0, -1.0, 1.0, 3.0, 4.0, 4.5, 5.0),
            JAZZ to listOf(3.0, 2.0, 1.0, 2.0, -1.0, -1.0, 0.5, 2.0, 3.0, 4.0),
            CLASSICAL to listOf(4.0, 3.0, 2.0, 1.0, -1.0, -1.0, 0.0, 2.0, 3.0, 4.0),
            ACOUSTIC to listOf(3.0, 2.0, 0.0, 1.0, 0.0, 1.0, 2.0, 3.0, 3.5, 3.0),
            BASS_BOOST to listOf(6.0, 5.0, 4.0, 2.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0),
            TREBLE_BOOST to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 3.0, 5.0, 6.0),
            VOCAL to listOf(-3.0, -2.0, -1.0, 1.0, 3.0, 4.0, 3.0, 1.0, 0.0, -1.0),
            CUSTOM to listOf(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0),
        )
    }
}

internal enum class DspProfile(val settingKey: String) {
    DIRECT("direct"),
    HI_RES_UPSAMPLING("hi-res-upsampling"),
    ACOUSTIC_CLARITY("acoustic-clarity"),
    ;

    fun requiredFilters(support: FfmpegDspSupport): List<String> = when (this) {
        DIRECT -> emptyList()
        HI_RES_UPSAMPLING -> listOfNotNull("aresample", support.limiterFilter)
        ACOUSTIC_CLARITY -> listOfNotNull("aresample", "crystalizer", support.limiterFilter)
    }

    fun missingFilters(support: FfmpegDspSupport): List<String> {
        if (this == DIRECT) return emptyList()
        val required = requiredFilters(support).filterNot(support.filters::contains)
        return if (support.limiterFilter == null) required + "alimiter/acompressor" else required
    }

    fun isAvailable(support: FfmpegDspSupport): Boolean =
        this == DIRECT || missingFilters(support).isEmpty()

    companion object {
        fun fromSetting(value: String?): DspProfile = when (value) {
            DIRECT.settingKey, "standard", "headphone-soundstage" -> DIRECT
            HI_RES_UPSAMPLING.settingKey, "hi-fi-resampling" -> HI_RES_UPSAMPLING
            ACOUSTIC_CLARITY.settingKey -> ACOUSTIC_CLARITY
            else -> DIRECT
        }
    }
}

internal data class FfmpegDspSupport(
    val filters: Set<String>,
    val soxrResampler: Boolean,
    val binaryPath: String? = null,
    val detectionError: String? = null,
) {
    val limiterFilter: String?
        get() = when {
            "alimiter" in filters -> "alimiter"
            "acompressor" in filters -> "acompressor"
            else -> null
        }

    companion object {
        fun unavailable(error: String): FfmpegDspSupport =
            FfmpegDspSupport(emptySet(), soxrResampler = false, detectionError = error)
    }
}

internal data class AudioStreamInfo(
    val mimeType: String?,
    val codecs: String?,
    val bitrateBps: Int?,
    val sampleRateHz: Int?,
    val bitDepth: Int? = null,
) {
    val formatLabel: String
        get() = listOfNotNull(
            mimeType?.takeIf(String::isNotBlank),
            codecs?.takeIf(String::isNotBlank),
        ).joinToString(" · ").ifEmpty { "Unknown format" }

    fun bitrateLabel(): String = bitrateBps
        ?.takeIf { it > 0 }
        ?.let { "${it / 1000} kbps" }
        ?: "Unknown bitrate"

    fun sampleRateLabel(): String = sampleRateHz
        ?.takeIf { it > 0 }
        ?.let { "${it / 1000.0} kHz" }
        ?: "Unknown sample rate"

    fun bitDepthLabel(): String = bitDepth
        ?.takeIf { it > 0 }
        ?.let { "$it-bit" }
        ?: "Bit depth unknown"
}

internal data class AudioPreferences(
    val dspProfile: DspProfile = DspProfile.DIRECT,
    val qualityPreset: AudioQualityPreset = AudioQualityPreset.HI_FI,
    val equalizerEnabled: Boolean = true,
    val equalizerPreset: EqualizerPreset = EqualizerPreset.FLAT,
    val bandGainsDb: List<Double> = EqualizerPreset.FLAT.gainsDb,
    val preampDb: Double = 0.0,
    val loudnessNormalizationEnabled: Boolean = false,
    val targetLufs: Double = DEFAULT_TARGET_LUFS,
    val sponsorBlockEnabled: Boolean = true,
    val audioCacheEnabled: Boolean = true,
    val audioCacheCapGb: Int = DEFAULT_AUDIO_CACHE_CAP_GB,
    val skipSilenceEnabled: Boolean = false,
    val crossfadeMs: Int = 0,
    val semitoneShift: Double = 0.0,
    val karaokeModeEnabled: Boolean = false,
) {
    init {
        require(bandGainsDb.size == EQUALIZER_FREQUENCIES_HZ.size) { "Equalizer harus memiliki 10 band." }
        require(bandGainsDb.all { it.isFinite() && it in MIN_BAND_GAIN_DB..MAX_BAND_GAIN_DB }) {
            "Gain equalizer berada di luar rentang."
        }
        require(preampDb.isFinite() && preampDb in MIN_PREAMP_DB..MAX_PREAMP_DB) {
            "Preamp berada di luar rentang."
        }
        require(targetLufs.isFinite() && targetLufs in MIN_TARGET_LUFS..MAX_TARGET_LUFS) {
            "Target loudness berada di luar rentang."
        }
        require(audioCacheCapGb in MIN_AUDIO_CACHE_CAP_GB..MAX_AUDIO_CACHE_CAP_GB) {
            "Kapasitas cache audio berada di luar rentang."
        }
        require(crossfadeMs in 0..MAX_CROSSFADE_MS) {
            "Durasi crossfade berada di luar rentang."
        }
        require(semitoneShift.isFinite() && semitoneShift in MIN_SEMITONE_SHIFT..MAX_SEMITONE_SHIFT) {
            "Pergeseran pitch berada di luar rentang."
        }
    }

    fun withPreset(preset: EqualizerPreset): AudioPreferences = copy(
        equalizerPreset = preset,
        bandGainsDb = preset.gainsDb,
    )

    fun withBandGain(index: Int, gainDb: Double): AudioPreferences {
        require(index in bandGainsDb.indices) { "Indeks band equalizer tidak valid." }
        val updated = bandGainsDb.toMutableList()
        updated[index] = gainDb.coerceIn(MIN_BAND_GAIN_DB, MAX_BAND_GAIN_DB)
        return copy(equalizerPreset = EqualizerPreset.CUSTOM, bandGainsDb = updated)
    }

    fun toSettings(): Map<String, String> = mapOf(
        DSP_PROFILE_KEY to dspProfile.settingKey,
        QUALITY_KEY to qualityPreset.settingKey,
        EQUALIZER_ENABLED_KEY to equalizerEnabled.toString(),
        EQUALIZER_PRESET_KEY to equalizerPreset.settingKey,
        EQUALIZER_GAINS_KEY to bandGainsDb.joinToString(","),
        EQUALIZER_PREAMP_KEY to preampDb.toString(),
        LOUDNESS_ENABLED_KEY to loudnessNormalizationEnabled.toString(),
        LOUDNESS_TARGET_KEY to targetLufs.toString(),
        SPONSORBLOCK_ENABLED_KEY to sponsorBlockEnabled.toString(),
        AUDIO_CACHE_ENABLED_KEY to audioCacheEnabled.toString(),
        AUDIO_CACHE_CAP_GB_KEY to audioCacheCapGb.toString(),
        SKIP_SILENCE_ENABLED_KEY to skipSilenceEnabled.toString(),
        CROSSFADE_MS_KEY to crossfadeMs.toString(),
        SEMITONE_SHIFT_KEY to semitoneShift.toString(),
        KARAOKE_MODE_ENABLED_KEY to karaokeModeEnabled.toString(),
    )

    companion object {
        const val DEFAULT_TARGET_LUFS = -14.0
        const val MIN_TARGET_LUFS = -23.0
        const val MAX_TARGET_LUFS = -14.0
        const val MIN_BAND_GAIN_DB = -12.0
        const val MAX_BAND_GAIN_DB = 12.0
        const val MIN_PREAMP_DB = -12.0
        const val MAX_PREAMP_DB = 0.0
        const val DEFAULT_AUDIO_CACHE_CAP_GB = 2
        const val MIN_AUDIO_CACHE_CAP_GB = 1
        const val MAX_AUDIO_CACHE_CAP_GB = 20
        const val MAX_CROSSFADE_MS = 12_000
        const val MIN_SEMITONE_SHIFT = -12.0
        const val MAX_SEMITONE_SHIFT = 12.0

        const val QUALITY_KEY = "audio.quality"
        const val DSP_PROFILE_KEY = "audio.dsp.profile"
        const val EQUALIZER_ENABLED_KEY = "audio.equalizer.enabled"
        const val EQUALIZER_PRESET_KEY = "audio.equalizer.preset"
        const val EQUALIZER_GAINS_KEY = "audio.equalizer.gains"
        const val EQUALIZER_PREAMP_KEY = "audio.equalizer.preamp"
        const val LOUDNESS_ENABLED_KEY = "audio.loudness.enabled"
        const val LOUDNESS_TARGET_KEY = "audio.loudness.target"
        const val SPONSORBLOCK_ENABLED_KEY = "audio.sponsorblock.enabled"
        const val AUDIO_CACHE_ENABLED_KEY = "audio.cache.enabled"
        const val AUDIO_CACHE_CAP_GB_KEY = "audio.cache.cap_gb"
        const val SKIP_SILENCE_ENABLED_KEY = "audio.skip_silence.enabled"
        const val CROSSFADE_MS_KEY = "audio.crossfade.ms"
        const val SEMITONE_SHIFT_KEY = "audio.pitch.semitones"
        const val KARAOKE_MODE_ENABLED_KEY = "audio.karaoke.enabled"

        fun fromSettings(settings: Map<String, String>): AudioPreferences {
            val preset = EqualizerPreset.fromSetting(settings[EQUALIZER_PRESET_KEY])
            val parsedGains = settings[EQUALIZER_GAINS_KEY]?.split(',')
            val gains = parsedGains
                ?.takeIf { it.size == EQUALIZER_FREQUENCIES_HZ.size }
                ?.mapNotNull(String::toDoubleOrNull)
                ?.takeIf { it.size == EQUALIZER_FREQUENCIES_HZ.size && it.all(Double::isFinite) }
                ?.map { it.coerceIn(MIN_BAND_GAIN_DB, MAX_BAND_GAIN_DB) }
                ?: preset.gainsDb

            return AudioPreferences(
                dspProfile = DspProfile.fromSetting(settings[DSP_PROFILE_KEY]),
                qualityPreset = AudioQualityPreset.fromSetting(settings[QUALITY_KEY]),
                equalizerEnabled = settings[EQUALIZER_ENABLED_KEY]?.toBooleanStrictOrNull() ?: true,
                equalizerPreset = preset,
                bandGainsDb = gains,
                preampDb = settings[EQUALIZER_PREAMP_KEY]
                    ?.toDoubleOrNull()
                    ?.takeIf { it.isFinite() && it in MIN_PREAMP_DB..MAX_PREAMP_DB }
                    ?: 0.0,
                loudnessNormalizationEnabled = settings[LOUDNESS_ENABLED_KEY]?.toBooleanStrictOrNull() ?: false,
                targetLufs = settings[LOUDNESS_TARGET_KEY]
                    ?.toDoubleOrNull()
                    ?.takeIf { it.isFinite() && it in MIN_TARGET_LUFS..MAX_TARGET_LUFS }
                    ?: DEFAULT_TARGET_LUFS,
                sponsorBlockEnabled = settings[SPONSORBLOCK_ENABLED_KEY]?.toBooleanStrictOrNull() ?: true,
                audioCacheEnabled = settings[AUDIO_CACHE_ENABLED_KEY]?.toBooleanStrictOrNull() ?: true,
                audioCacheCapGb = settings[AUDIO_CACHE_CAP_GB_KEY]
                    ?.toIntOrNull()
                    ?.coerceIn(MIN_AUDIO_CACHE_CAP_GB, MAX_AUDIO_CACHE_CAP_GB)
                    ?: DEFAULT_AUDIO_CACHE_CAP_GB,
                skipSilenceEnabled = settings[SKIP_SILENCE_ENABLED_KEY]?.toBooleanStrictOrNull() ?: false,
                crossfadeMs = settings[CROSSFADE_MS_KEY]
                    ?.toIntOrNull()
                    ?.coerceIn(0, MAX_CROSSFADE_MS)
                    ?: 0,
                semitoneShift = settings[SEMITONE_SHIFT_KEY]
                    ?.toDoubleOrNull()
                    ?.takeIf { it.isFinite() }
                    ?.coerceIn(MIN_SEMITONE_SHIFT, MAX_SEMITONE_SHIFT)
                    ?: 0.0,
                karaokeModeEnabled = settings[KARAOKE_MODE_ENABLED_KEY]?.toBooleanStrictOrNull() ?: false,
            )
        }
    }
}

internal data class LoudnessMeasurement(
    val integratedLufs: Double,
    val truePeakDbtp: Double,
) {
    init {
        require(integratedLufs.isFinite()) { "Integrated LUFS harus berupa angka terbatas." }
        require(truePeakDbtp.isFinite()) { "True peak harus berupa angka terbatas." }
    }

    fun gainForTarget(
        targetLufs: Double,
        peakCeilingDbtp: Double = -1.0,
        preampDb: Double = 0.0,
        equalizerBoostDb: Double = 0.0,
    ): Double {
        require(targetLufs.isFinite()) { "Target loudness harus berupa angka terbatas." }
        require(peakCeilingDbtp.isFinite()) { "Batas true peak harus berupa angka terbatas." }
        require(preampDb.isFinite()) { "Preamp harus berupa angka terbatas." }
        require(equalizerBoostDb.isFinite()) { "Gain equalizer harus berupa angka terbatas." }
        val downstreamGainDb = preampDb - equalizerBoostDb.coerceAtLeast(0.0)
        return minOf(
            targetLufs - integratedLufs - downstreamGainDb,
            peakCeilingDbtp - truePeakDbtp - downstreamGainDb,
        )
            .coerceIn(MIN_NORMALIZATION_GAIN_DB, MAX_NORMALIZATION_GAIN_DB)
    }

    companion object {
        const val MIN_NORMALIZATION_GAIN_DB = -24.0
        const val MAX_NORMALIZATION_GAIN_DB = 12.0
    }
}

internal val EQUALIZER_FREQUENCIES_HZ = listOf(31, 62, 125, 250, 500, 1_000, 2_000, 4_000, 8_000, 16_000)
