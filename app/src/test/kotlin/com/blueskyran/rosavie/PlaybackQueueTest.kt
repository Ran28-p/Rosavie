package com.blueskyran.rosavie

import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PlaybackQueueTest {
    private val one = MusicTrack("1", "One", "A", 180, null)
    private val two = MusicTrack("2", "Two", "A", 180, null)
    private val three = MusicTrack("3", "Three", "A", 180, null)

    @Test
    fun nextRespectsRepeatOffAllAndOne() {
        val last = QueueSnapshot(queue = listOf(one, two), currentIndex = 1, repeatMode = RepeatMode.OFF)
        assertNull(PlaybackQueue.nextIndex(last, fromCompletion = true))

        val repeatAll = last.copy(repeatMode = RepeatMode.ALL)
        assertEquals(0, PlaybackQueue.nextIndex(repeatAll, fromCompletion = true))

        val repeatOne = last.copy(repeatMode = RepeatMode.ONE)
        assertEquals(1, PlaybackQueue.nextIndex(repeatOne, fromCompletion = true))
        assertNull(PlaybackQueue.nextIndex(repeatOne, fromCompletion = false))
    }

    @Test
    fun previousRestartsAboveThresholdOrStepsBack() {
        val mid = QueueSnapshot(queue = listOf(one, two, three), currentIndex = 1)
        assertEquals(PreviousAction.RESTART to 1, PlaybackQueue.previousAction(mid, 4_500L))
        assertEquals(PreviousAction.STEP_BACK to 0, PlaybackQueue.previousAction(mid, 1_000L))

        val firstWrap = QueueSnapshot(queue = listOf(one, two, three), currentIndex = 0, repeatMode = RepeatMode.ALL)
        assertEquals(PreviousAction.STEP_BACK to 2, PlaybackQueue.previousAction(firstWrap, 500L))
    }

    @Test
    fun shufflePreservesCurrentTrackAtFrontWithoutDroppingItems() {
        val snapshot = QueueSnapshot(queue = listOf(one, two, three), currentIndex = 1)
        val shuffled = PlaybackQueue.toggleShuffle(snapshot, Random(42))

        assertTrue(shuffled.shuffleEnabled)
        assertEquals(two, shuffled.current)
        assertEquals(0, shuffled.currentIndex)
        assertEquals(setOf(one, two, three), shuffled.queue.toSet())
        assertEquals(3, shuffled.queue.size)
    }

    @Test
    fun disablingShuffleRestoresOriginalOrderAndCurrentTrack() {
        val initial = QueueSnapshot(queue = listOf(one, two, three), currentIndex = 1)
        val shuffled = PlaybackQueue.toggleShuffle(initial, Random(42))
        val restored = PlaybackQueue.toggleShuffle(shuffled, Random(42))

        assertEquals(listOf(one, two, three), restored.queue)
        assertEquals(1, restored.currentIndex)
        assertEquals(two, restored.current)
        assertTrue(!restored.shuffleEnabled)
    }

    @Test
    fun moveAndRemoveKeepCurrentIndexConsistent() {
        val initial = QueueSnapshot(queue = listOf(one, two, three), currentIndex = 1)
        val moved = PlaybackQueue.moveItem(initial, fromIndex = 2, toIndex = 0)
        assertEquals(listOf(three, one, two), moved.queue)
        assertEquals(2, moved.currentIndex)
        assertEquals(two, moved.current)

        val removedBefore = PlaybackQueue.removeItem(moved, 0)
        assertEquals(listOf(one, two), removedBefore.queue)
        assertEquals(1, removedBefore.currentIndex)
        assertEquals(two, removedBefore.current)
    }
}
