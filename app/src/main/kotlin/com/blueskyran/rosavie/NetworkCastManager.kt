package com.blueskyran.rosavie

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.nio.file.Path

internal data class CastOutputUiState(
    val scanning: Boolean = false,
    val speakers: List<DiscoveredCastSpeaker> = emptyList(),
    val activeSpeaker: DiscoveredCastSpeaker? = null,
    val status: String? = null,
    val error: String? = null,
)

internal class NetworkCastManager(
    private val scope: CoroutineScope,
) {
    private val mutableState = MutableStateFlow(CastOutputUiState())
    val state: StateFlow<CastOutputUiState> = mutableState

    private var castSession: ChromecastSession? = null
    private var airPlaySession: AirPlaySession? = null

    fun scanSpeakers() {
        if (mutableState.value.scanning) return
        mutableState.update { it.copy(scanning = true, error = null, status = "Memindai speaker di jaringan...") }
        scope.launch {
            val found = withContext(Dispatchers.IO) {
                runCatching { MdnsCastDiscovery.discover(timeoutMs = 2500) }
            }
            found.onSuccess { list ->
                mutableState.update {
                    it.copy(
                        scanning = false,
                        speakers = list,
                        status = if (list.isEmpty()) "Tidak ada speaker Cast/AirPlay ditemukan." else "Ditemukan ${list.size} speaker.",
                    )
                }
            }.onFailure { err ->
                mutableState.update {
                    it.copy(
                        scanning = false,
                        error = err.message ?: "Gagal memindai speaker jaringan.",
                    )
                }
            }
        }
    }

    fun startCasting(speaker: DiscoveredCastSpeaker, audioFile: Path, title: String) {
        stopCasting()
        mutableState.update { it.copy(status = "Menghubungkan ke ${speaker.name}...", error = null) }
        scope.launch {
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    when (speaker.protocol) {
                        CastProtocol.CHROMECAST -> {
                            castSession = ChromecastSession.castAudioFile(speaker, audioFile, title)
                        }
                        CastProtocol.AIRPLAY -> {
                            airPlaySession = AirPlaySession.castAudioFile(speaker, audioFile)
                        }
                    }
                }
            }
            result.onSuccess {
                mutableState.update {
                    it.copy(activeSpeaker = speaker, status = "Memutar di ${speaker.name}", error = null)
                }
            }.onFailure { err ->
                mutableState.update {
                    it.copy(activeSpeaker = null, status = null, error = err.message ?: "Gagal menghubungkan ke ${speaker.name}.")
                }
            }
        }
    }

    fun setVolume(level: Double) {
        scope.launch(Dispatchers.IO) {
            castSession?.setVolume(level)
            airPlaySession?.setVolume(level)
        }
    }

    fun stopCasting() {
        val prevCast = castSession
        val prevAirPlay = airPlaySession
        castSession = null
        airPlaySession = null
        if (prevCast != null || prevAirPlay != null) {
            scope.launch(Dispatchers.IO) {
                prevCast?.stopPlayback()
                prevAirPlay?.stopPlayback()
            }
        }
        mutableState.update { it.copy(activeSpeaker = null, status = null) }
    }
}
