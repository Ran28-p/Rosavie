package com.blueskyran.rosavie

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.ChevronLeft
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.YearMonth

@Composable
internal fun MonthlyWrappedScreen(modifier: Modifier, report: MonthlyWrappedReport, availableMonths: List<YearMonth>, storyState: WrappedStoryState, onMonthChange: (YearMonth) -> Unit, onOpenStory: () -> Unit, onCloseStory: () -> Unit, onStoryPrevious: () -> Unit, onStoryNext: () -> Unit, onPlayTopSongs: () -> Unit) {
    val model = MonthlyWrappedUiModel.from(report)
    val today = YearMonth.now()
    Box(modifier.background(RosavieThemeTokens.colors.backgroundBrush()).onKeyEvent { event ->
        if (!storyState.isOpen || event.type != androidx.compose.ui.input.key.KeyEventType.KeyUp) false else when (event.key) {
            Key.Escape -> { onCloseStory(); true }
            Key.DirectionLeft -> { onStoryPrevious(); true }
            Key.DirectionRight -> { onStoryNext(); true }
            else -> false
        }
    }) {
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("MONTHLY WRAPPED", color = RosavieColors.accent, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text("${model.monthLabel} in music", color = RosavieColors.text, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                }
                IconButton(onClick = { onMonthChange(moveWrappedMonth(model.month, -1, today)) }) { Icon(Icons.Outlined.ChevronLeft, "Bulan sebelumnya") }
                IconButton(onClick = { onMonthChange(moveWrappedMonth(model.month, 1, today)) }, enabled = model.month < today) { Icon(Icons.Outlined.ChevronRight, "Bulan berikutnya") }
            }
            Spacer(Modifier.height(18.dp))
            if (!model.hasEnoughData) EmptyWrappedState(model, availableMonths, onMonthChange) else WrappedDashboard(model, onOpenStory)
        }
        if (storyState.isOpen) StoryOverlay(model, storyState, onCloseStory, onStoryPrevious, onStoryNext, onPlayTopSongs)
    }
}

@Composable private fun Panel(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(RosavieColors.surface).padding(18.dp), content = content)
}

@Composable private fun Metric(label: String, value: String, modifier: Modifier = Modifier) = Panel(modifier) {
    Text(label, color = RosavieColors.muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(8.dp))
    Text(value, color = RosavieColors.text, fontSize = 20.sp, fontWeight = FontWeight.Bold)
}

@Composable private fun EmptyWrappedState(model: MonthlyWrappedUiModel, months: List<YearMonth>, onMonthChange: (YearMonth) -> Unit) {
    Panel {
        Text(if (model.isPartialData) "Perjalanan bulan ini baru dimulai" else "Belum ada cerita bulan ini", color = RosavieColors.text, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(if (model.isPartialData) "Kamu sudah mendengarkan ${model.totalListeningLabel}. Ranking lagu dan artis menunggu pemutaran yang memenuhi syarat." else "Putar musik, lalu kembali untuk melihat ringkasan bulananmu.", color = RosavieColors.muted)
        if (months.any { it < model.month }) {
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = { onMonthChange(months.first { it < model.month }) }) { Text("Lihat bulan dengan data") }
        }
    }
}

@Composable private fun WrappedDashboard(model: MonthlyWrappedUiModel, onOpenStory: () -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Metric("WAKTU", model.totalListeningLabel, Modifier.weight(1f))
        Metric("PEMUTARAN", model.qualifiedPlayCount.toString(), Modifier.weight(1f))
        Metric("MOOD", model.mood.hashtag, Modifier.weight(1f))
    }
    Spacer(Modifier.height(14.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Panel(Modifier.weight(1.2f)) {
            Text("Lagu teratas", color = RosavieColors.muted, fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
            model.topSong?.let { top ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    TrackArtwork(top.track.thumbnailUrl, Modifier.size(68.dp), RoundedCornerShape(10.dp))
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(top.track.title, color = RosavieColors.text, fontWeight = FontWeight.Bold)
                        Text(top.track.artist, color = RosavieColors.muted, fontSize = 12.sp)
                        Text("${top.playCount} kali diputar", color = RosavieColors.accent, fontSize = 11.sp)
                    }
                }
            }
        }
        Panel(Modifier.weight(.8f)) {
            Text("Artis teratas", color = RosavieColors.muted, fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
            Text(model.topArtist?.artist ?: "—", color = RosavieColors.text, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("${model.topArtist?.playCount ?: 0} pemutaran", color = RosavieColors.accent, fontSize = 12.sp)
        }
    }
    Spacer(Modifier.height(14.dp))
    Panel {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Aktivitas harian", color = RosavieColors.text, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                Text(model.mostActiveDay?.let { "Hari paling aktif · ${wrappedDayLabel(it.date)}" } ?: "Aktivitas belum tersedia", color = RosavieColors.muted, fontSize = 12.sp)
            }
            Button(onClick = onOpenStory) { Text("Lihat cerita lengkap") }
        }
        Spacer(Modifier.height(14.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.Bottom) {
            model.dailyActivity.forEach { day ->
                val height = if (model.maxDailySeconds > 0) 12 + (day.listeningSeconds.toFloat() / model.maxDailySeconds * 50) else 12f
                Box(Modifier.weight(1f).height(height.dp).clip(RoundedCornerShape(4.dp)).background(if (day == model.mostActiveDay) RosavieColors.accent else RosavieColors.accent.copy(alpha = .4f)))
            }
        }
    }
}


@Composable private fun StoryOverlay(model: MonthlyWrappedUiModel, state: WrappedStoryState, onClose: () -> Unit, onPrevious: () -> Unit, onNext: () -> Unit, onPlay: () -> Unit) {
    val card = state.currentCard
    val title = when (card) {
        WrappedStoryCard.INTRO -> "${model.monthLabel} in music"
        WrappedStoryCard.TOTAL_LISTENING -> "Kamu hadir untuk musik"
        WrappedStoryCard.TOP_SONG -> "Lagu yang paling sering kembali"
        WrappedStoryCard.TOP_ARTIST -> "Suara yang paling dekat"
        WrappedStoryCard.MOOD -> "Mood bulan ini"
        WrappedStoryCard.ACTIVE_DAY -> "Satu hari paling aktif"
        WrappedStoryCard.CLOSING -> "Sampai jumpa bulan depan"
    }
    val detail = when (card) {
        WrappedStoryCard.INTRO -> "Potret musikmu selama ${model.monthLabel}."
        WrappedStoryCard.TOTAL_LISTENING -> "${model.totalListeningLabel} · ${model.qualifiedPlayCount} pemutaran memenuhi syarat"
        WrappedStoryCard.TOP_SONG -> model.topSong?.let { "${it.track.title} — ${it.track.artist}\n${it.playCount} kali diputar" } ?: "Belum ada lagu teratas."
        WrappedStoryCard.TOP_ARTIST -> model.topArtist?.let { "${it.artist}\n${it.playCount} pemutaran" } ?: "Belum ada artis teratas."
        WrappedStoryCard.MOOD -> "${model.mood.hashtag}\nWarna musik yang mengisi bulanmu."
        WrappedStoryCard.ACTIVE_DAY -> model.mostActiveDay?.let { "${wrappedDayLabel(it.date)}\n${formatListeningDuration(it.listeningSeconds)} mendengarkan" } ?: "Aktivitas harian belum tersedia."
        WrappedStoryCard.CLOSING -> "Tujuh kartu, satu bulan penuh musik."
    }
    Box(Modifier.fillMaxSize().background(Color(0xF20B0A10)), contentAlignment = Alignment.Center) {
        Column(Modifier.fillMaxWidth(.82f).fillMaxHeight(.82f).clip(RoundedCornerShape(26.dp)).background(RosavieColors.surface).padding(24.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                repeat(state.cardCount) { index ->
                    LinearProgressIndicator(progress = { if (index < state.cardIndex) 1f else 0f }, modifier = Modifier.weight(1f).height(4.dp), color = RosavieColors.accent, trackColor = RosavieColors.raised)
                }
                IconButton(onClick = onClose) { Icon(Icons.Outlined.Close, "Tutup cerita", tint = RosavieColors.text) }
            }
            Spacer(Modifier.weight(1f))
            if (card == WrappedStoryCard.TOP_SONG) model.topSong?.let { TrackArtwork(it.track.thumbnailUrl, Modifier.size(160.dp), RoundedCornerShape(20.dp)) }
            Text(title, color = RosavieColors.text, fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text(detail, color = RosavieColors.muted, fontSize = 17.sp, lineHeight = 25.sp)
            Spacer(Modifier.weight(1f))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(onClick = onPrevious, enabled = state.canGoPrevious) {
                    Icon(Icons.AutoMirrored.Outlined.ArrowBack, null); Spacer(Modifier.width(5.dp)); Text("Kembali")
                }
                if (card == WrappedStoryCard.CLOSING) {
                    Button(onClick = onPlay) { Icon(Icons.Outlined.PlayArrow, null); Text("Putar lagu teratas") }
                } else {
                    Button(onClick = onNext) { Text("Lanjut"); Spacer(Modifier.width(5.dp)); Icon(Icons.AutoMirrored.Outlined.ArrowForward, null) }
                }
            }
        }
    }
}
