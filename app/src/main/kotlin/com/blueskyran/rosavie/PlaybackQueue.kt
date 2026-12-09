package com.blueskyran.rosavie

import kotlin.random.Random

internal enum class RepeatMode {
    OFF,
    ALL,
    ONE,
}

internal data class QueueSnapshot(
    val queue: List<MusicTrack> = emptyList(),
    val currentIndex: Int = -1,
    val repeatMode: RepeatMode = RepeatMode.OFF,
    val shuffleEnabled: Boolean = false,
    val unshuffledQueue: List<MusicTrack>? = null,
) {
    val current: MusicTrack?
        get() = queue.getOrNull(currentIndex)
}

internal enum class PreviousAction {
    NONE,
    RESTART,
    STEP_BACK,
}

internal object PlaybackQueue {
    const val PREVIOUS_RESTART_THRESHOLD_MS: Long = 3_000L

    fun moveItem(snapshot: QueueSnapshot, fromIndex: Int, toIndex: Int): QueueSnapshot {
        if (
            fromIndex == toIndex ||
            fromIndex !in snapshot.queue.indices ||
            toIndex !in snapshot.queue.indices
        ) return snapshot

        val updated = snapshot.queue.toMutableList()
        val moved = updated.removeAt(fromIndex)
        updated.add(toIndex, moved)

        val newCurrentIndex = when (snapshot.currentIndex) {
            fromIndex -> toIndex
            in (minOf(fromIndex, toIndex)..maxOf(fromIndex, toIndex)) -> {
                if (fromIndex < toIndex) snapshot.currentIndex - 1 else snapshot.currentIndex + 1
            }
            else -> snapshot.currentIndex
        }
        return snapshot.copy(queue = updated, currentIndex = newCurrentIndex)
    }

    fun removeItem(snapshot: QueueSnapshot, index: Int): QueueSnapshot {
        if (index !in snapshot.queue.indices) return snapshot
        val updated = snapshot.queue.toMutableList().apply { removeAt(index) }
        if (updated.isEmpty()) {
            return snapshot.copy(queue = emptyList(), currentIndex = -1)
        }
        val newCurrentIndex = when {
            index == snapshot.currentIndex -> index.coerceAtMost(updated.lastIndex)
            index < snapshot.currentIndex -> snapshot.currentIndex - 1
            else -> snapshot.currentIndex
        }
        return snapshot.copy(queue = updated, currentIndex = newCurrentIndex)
    }

    fun nextIndex(snapshot: QueueSnapshot, fromCompletion: Boolean): Int? {
        if (snapshot.queue.isEmpty() || snapshot.currentIndex !in snapshot.queue.indices) return null
        if (fromCompletion && snapshot.repeatMode == RepeatMode.ONE) {
            return snapshot.currentIndex
        }
        val candidate = snapshot.currentIndex + 1
        if (candidate in snapshot.queue.indices) return candidate
        return if (snapshot.repeatMode == RepeatMode.ALL) 0 else null
    }

    fun previousAction(
        snapshot: QueueSnapshot,
        positionMs: Long,
        restartThresholdMs: Long = PREVIOUS_RESTART_THRESHOLD_MS,
    ): Pair<PreviousAction, Int> {
        if (snapshot.current == null) return PreviousAction.NONE to -1
        if (positionMs > restartThresholdMs) {
            return PreviousAction.RESTART to snapshot.currentIndex
        }
        if (snapshot.currentIndex > 0) {
            return PreviousAction.STEP_BACK to (snapshot.currentIndex - 1)
        }
        if (snapshot.repeatMode == RepeatMode.ALL && snapshot.queue.size > 1) {
            return PreviousAction.STEP_BACK to snapshot.queue.lastIndex
        }
        return PreviousAction.RESTART to 0
    }

    fun toggleShuffle(snapshot: QueueSnapshot, random: Random = Random.Default): QueueSnapshot {
        val nextShuffle = !snapshot.shuffleEnabled
        if (!nextShuffle) {
            val original = snapshot.unshuffledQueue ?: snapshot.queue
            val currentId = snapshot.current?.videoId
            return snapshot.copy(
                queue = original,
                currentIndex = original.indexOfFirst { it.videoId == currentId }.takeIf { it >= 0 } ?: -1,
                shuffleEnabled = false,
                unshuffledQueue = null,
            )
        }
        if (snapshot.queue.size <= 1 || snapshot.current == null) {
            return snapshot.copy(shuffleEnabled = true, unshuffledQueue = snapshot.queue)
        }
        val current = snapshot.current ?: return snapshot.copy(shuffleEnabled = true)
        val remaining = snapshot.queue.filterIndexed { index, _ -> index != snapshot.currentIndex }.shuffled(random)
        return snapshot.copy(
            queue = listOf(current) + remaining,
            currentIndex = 0,
            shuffleEnabled = true,
            unshuffledQueue = snapshot.unshuffledQueue ?: snapshot.queue,
        )
    }

    fun cycleRepeat(mode: RepeatMode): RepeatMode = when (mode) {
        RepeatMode.OFF -> RepeatMode.ALL
        RepeatMode.ALL -> RepeatMode.ONE
        RepeatMode.ONE -> RepeatMode.OFF
    }
}
