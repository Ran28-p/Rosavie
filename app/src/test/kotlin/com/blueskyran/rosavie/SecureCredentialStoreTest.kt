package com.blueskyran.rosavie

import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull

class SecureCredentialStoreTest {
    @Test
    fun `round trips encrypted auth bundle and clear removes credential`() {
        val directory = Files.createTempDirectory("rosavie-auth-test")
        val path = directory.resolve("auth-session.dat")
        val store = DpapiCredentialStore(
            path = path,
            protect = { bytes -> bytes.reversedArray().map { (it.toInt() xor 0x5a).toByte() }.toByteArray() },
            unprotect = { bytes -> bytes.reversedArray().map { (it.toInt() xor 0x5a).toByte() }.toByteArray() },
        )
        val bundle = StoredAuthBundle(
            firebaseSession = StoredFirebaseSession("uid-1", "user@example.com", "User", "firebase-id", "firebase-refresh"),
            googleYouTubeSession = GoogleYouTubeSession("user@example.com", "User", "youtube-access", "youtube-refresh", 1234L),
        )

        store.save(bundle)

        val bytes = Files.readAllBytes(path)
        assertFalse(String(bytes).contains("youtube-access"))
        assertEquals(bundle, store.load())
        store.clear()
        assertNull(store.load())
        assertFalse(Files.exists(path))
        Files.deleteIfExists(directory)
    }

    @Test
    fun `saving bundle without Google session removes persisted Google credentials`() {
        val directory = Files.createTempDirectory("rosavie-auth-clear-test")
        val path = directory.resolve("auth-session.dat")
        val store = DpapiCredentialStore(path = path, protect = { it }, unprotect = { it })
        store.save(StoredAuthBundle(googleYouTubeSession = GoogleYouTubeSession("", "", "access", "refresh")))

        store.save(StoredAuthBundle())

        assertNull(store.load())
        assertFalse(Files.exists(path))
        Files.deleteIfExists(directory)
    }
}
