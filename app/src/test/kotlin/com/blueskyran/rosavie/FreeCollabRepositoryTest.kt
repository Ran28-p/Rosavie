package com.blueskyran.rosavie

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

class FreeCollabRepositoryTest {
    private fun baseRoom() = CollabRoomState(
        roomId = "room_123",
        name = "Playlist Bersama",
        ownerUid = "owner-1",
        revision = 1L,
        members = mapOf(
            "owner-1" to CollabRoomMember("owner-1", "Owner", CollaborativeRole.OWNER),
            "editor-1" to CollabRoomMember("editor-1", "Editor", CollaborativeRole.EDITOR),
            "viewer-1" to CollabRoomMember("viewer-1", "Viewer", CollaborativeRole.VIEWER),
        ),
    )

    private fun track(id: String, title: String) = SharedPlaylistTrack(
        videoId = id,
        title = title,
        artist = "Artist",
        durationSeconds = 200,
    )

    @Test
    fun `collab reducer enforces roles revision checks and idempotency`() {
        val room = baseRoom()
        val t1 = track("dQw4w9WgXcQ", "Song 1")

        // Non-member rejected
        assertIs<CollabMutationResult.Rejected>(
            CollabRoomReducer.apply(room, "stranger", 1L, "op-0", CollabMutation.AddTrack(t1), 1000L),
        )
        // Viewer rejected
        assertIs<CollabMutationResult.Rejected>(
            CollabRoomReducer.apply(room, "viewer-1", 1L, "op-1", CollabMutation.AddTrack(t1), 1000L),
        )
        // Editor cannot rename
        assertIs<CollabMutationResult.Rejected>(
            CollabRoomReducer.apply(room, "editor-1", 1L, "op-2", CollabMutation.Rename("New", ""), 1000L),
        )
        // Editor can add track
        val added = CollabRoomReducer.apply(room, "editor-1", 1L, "op-3", CollabMutation.AddTrack(t1), 1000L)
        assertIs<CollabMutationResult.Applied>(added)
        assertEquals(2L, added.state.revision)
        assertEquals(1, added.state.tracks.size)

        // Duplicate operation ID ignored idempotently
        val duplicate = CollabRoomReducer.apply(added.state, "editor-1", 2L, "op-3", CollabMutation.AddTrack(t1), 2000L)
        assertIs<CollabMutationResult.DuplicateIgnored>(duplicate)
        assertEquals(2L, duplicate.state.revision)

        // Stale revision rejected
        assertIs<CollabMutationResult.Rejected>(
            CollabRoomReducer.apply(added.state, "owner-1", 1L, "op-4", CollabMutation.Rename("Final", "Desc"), 2000L),
        )

        // Owner can rename on current revision
        val renamed = CollabRoomReducer.apply(added.state, "owner-1", 2L, "op-4", CollabMutation.Rename("Final", "Desc"), 2000L)
        assertIs<CollabMutationResult.Applied>(renamed)
        assertEquals("Final", renamed.state.name)
        assertEquals(3L, renamed.state.revision)
    }

    @Test
    fun `spark group session estimates position with bounded drift and expiry`() {
        val session = SparkGroupSessionState(
            sessionId = "sess_1",
            hostUid = "owner-1",
            currentTrack = track("dQw4w9WgXcQ", "Song 1"),
            isPlaying = true,
            positionMs = 10_000L,
            updatedAtEpochMs = 100_000L,
            expiresAtEpochMs = 200_000L,
        )
        assertEquals(15_000L, session.estimatedPositionMs(105_000L))
        // Drift capped at maxDriftMs (15s)
        assertEquals(25_000L, session.estimatedPositionMs(150_000L))
        assertFalse(session.isExpired(150_000L))
        assertTrue(session.isExpired(200_000L))
    }
}
