package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

private const val ROVIE_SEARCH_QUEUE_SIZE = 10
private val rovieSearchScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
private val rovieRepository by lazy { YouTubeMusicRepository() }
private var rovieSearchJob: Job? = null

/**
 * Searches songs and plays the top results as a queue; a newer request cancels an older one still searching.
 * shortcut: a failed or empty search is silent because executeRovieCommand is not suspend; make the
 * executeCommand lambda suspend if Rovie should say "I couldn't find it".
 */
@Synchronized
private fun searchAndPlay(playback: MusicPlayback, query: String) {
    rovieSearchJob?.cancel()
    rovieSearchJob = rovieSearchScope.launch {
        val tracks = try {
            rovieRepository.search(query, MusicSearchCategory.SONGS)
                .mapNotNull { it.track }
                .take(ROVIE_SEARCH_QUEUE_SIZE)
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (failure: Exception) {
            emptyList()
        }
        if (tracks.isNotEmpty()) playback.playQueue(tracks, startAt = 0)
    }
}

internal fun executeRovieCommand(
    command: RovieCommand,
    playback: MusicPlayback,
    playQuery: (String) -> Unit = { searchAndPlay(playback, it) },
    openNowPlaying: () -> Unit,
): String? = when (command) {
    RovieCommand.PLAY -> {
        if (!playback.state.value.isPlaying) playback.togglePlayback()
        "Okay, resuming."
    }
    RovieCommand.PAUSE -> {
        if (playback.state.value.isPlaying) playback.togglePlayback()
        "Okay, paused."
    }
    RovieCommand.NEXT -> {
        playback.next()
        "Playing the next song."
    }
    RovieCommand.PREVIOUS -> {
        playback.previous()
        "Playing the previous song."
    }
    RovieCommand.OPEN_NOW_PLAYING -> {
        openNowPlaying()
        "Opening now playing."
    }
    is RovieCommand.SetVolume -> {
        playback.setVolume(command.percent / 100.0)
        "Volume ${command.percent} percent."
    }
    is RovieCommand.PlayQuery -> {
        playQuery(command.query)
        "Looking for ${command.query}."
    }
    RovieCommand.UNKNOWN -> null
}

@Composable
internal fun RovieStatusIndicator(state: RovieVoiceState, onClick: () -> Unit) {
    val indicatorColor = when {
        state.phase == RovieVoicePhase.ERROR -> Color(0xFFFF9A8B)
        state.phase == RovieVoicePhase.SPEAKING -> RosavieColors.accent
        state.microphoneActive -> Color(0xFF79D4A5)
        else -> RosavieColors.muted
    }
    val indicatorLabel = when {
        state.phase == RovieVoicePhase.ERROR -> "Rovie bermasalah"
        state.microphoneActive -> "Mikrofon aktif"
        state.phase == RovieVoicePhase.SPEAKING -> "Rovie berbicara"
        else -> state.phase.label
    }
    Row(
        modifier = Modifier.clip(CircleShape).background(RosavieColors.raised)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(7.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(8.dp).clip(CircleShape).background(indicatorColor))
        Text(indicatorLabel, color = RosavieColors.text, fontSize = 11.sp)
    }
    Spacer(Modifier.width(10.dp))
}
