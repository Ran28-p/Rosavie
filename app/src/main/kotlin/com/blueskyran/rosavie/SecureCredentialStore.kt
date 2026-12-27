package com.blueskyran.rosavie

import com.sun.jna.platform.win32.Crypt32Util
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.IOException
import java.nio.channels.FileChannel
import java.nio.charset.StandardCharsets
import java.nio.file.AtomicMoveNotSupportedException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.nio.file.StandardOpenOption

@Serializable
internal data class StoredFirebaseSession(
    val uid: String,
    val email: String,
    val displayName: String = "",
    val idToken: String,
    val refreshToken: String = "",
    val expiresAtEpochMs: Long = 0L,
) {
    fun toRosavieUser(): RosavieUser = RosavieUser(
        uid = uid,
        email = email,
        displayName = displayName,
        idToken = idToken,
        refreshToken = refreshToken,
    )
}

internal fun RosavieUser.toStoredSession(expiresAtEpochMs: Long = 0L): StoredFirebaseSession = StoredFirebaseSession(
    uid = uid,
    email = email,
    displayName = displayName,
    idToken = idToken,
    refreshToken = refreshToken,
    expiresAtEpochMs = expiresAtEpochMs,
)

@Serializable
internal data class StoredAuthBundle(
    val schemaVersion: Int = AUTH_BUNDLE_SCHEMA_VERSION,
    val firebaseSession: StoredFirebaseSession? = null,
    val googleYouTubeSession: GoogleYouTubeSession? = null,
)

private const val AUTH_BUNDLE_SCHEMA_VERSION = 1

internal interface SecureCredentialStore {
    fun load(): StoredAuthBundle?
    fun save(bundle: StoredAuthBundle)
    fun clear()
}

internal class DpapiCredentialStore(
    private val path: Path = defaultPath(),
    private val protect: (ByteArray) -> ByteArray = defaultProtect(),
    private val unprotect: (ByteArray) -> ByteArray = defaultUnprotect(),
) : SecureCredentialStore {
    private val lock = Any()
    private val json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    override fun load(): StoredAuthBundle? = synchronized(lock) {
        if (!Files.isRegularFile(path)) return@synchronized null
        return@synchronized runCatching {
            val encrypted = Files.readAllBytes(path)
            if (encrypted.isEmpty()) return@runCatching null
            val decrypted = unprotect(encrypted)
            val decoded = json.decodeFromString(StoredAuthBundle.serializer(), String(decrypted, StandardCharsets.UTF_8))
            val validFirebase = decoded.firebaseSession?.takeIf { it.uid.isNotBlank() && it.idToken.isNotBlank() }
            val validYouTube = decoded.googleYouTubeSession?.takeIf { it.accessToken.isNotBlank() }
            if (validFirebase == null && validYouTube == null) null
            else decoded.copy(firebaseSession = validFirebase, googleYouTubeSession = validYouTube)
        }.getOrNull()
    }

    override fun save(bundle: StoredAuthBundle) = synchronized(lock) {
        val normalized = bundle.copy(
            firebaseSession = bundle.firebaseSession?.takeIf { it.uid.isNotBlank() && it.idToken.isNotBlank() },
            googleYouTubeSession = bundle.googleYouTubeSession?.takeIf { it.accessToken.isNotBlank() },
        )
        if (normalized.firebaseSession == null && normalized.googleYouTubeSession == null) {
            clear()
            return@synchronized
        }
        val parent = path.toAbsolutePath().parent
        if (parent != null) Files.createDirectories(parent)
        val plainBytes = json.encodeToString(normalized).toByteArray(StandardCharsets.UTF_8)
        val protectedBytes = protect(plainBytes)
        val temp = path.resolveSibling("${path.fileName}.tmp")
        try {
            Files.write(temp, protectedBytes, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)
            FileChannel.open(temp, StandardOpenOption.WRITE).use { it.force(true) }
            try {
                Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
            } catch (_: AtomicMoveNotSupportedException) {
                Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING)
            }
        } catch (failure: IOException) {
            runCatching { Files.deleteIfExists(temp) }
            throw IOException("Sesi login gagal disimpan dengan aman.", failure)
        }
    }

    override fun clear() = synchronized(lock) {
        runCatching { Files.deleteIfExists(path) }
        runCatching { Files.deleteIfExists(path.resolveSibling("${path.fileName}.tmp")) }
        Unit
    }

    companion object {
        fun defaultPath(): Path = Path.of(
            System.getenv("APPDATA")?.takeIf(String::isNotBlank) ?: System.getProperty("user.home"),
        ).resolve("Rosavie").resolve("auth-session.dat")

        private fun defaultProtect(): (ByteArray) -> ByteArray = { bytes ->
            if (isWindows()) {
                Crypt32Util.cryptProtectData(bytes)
            } else {
                bytes
            }
        }

        private fun defaultUnprotect(): (ByteArray) -> ByteArray = { bytes ->
            if (isWindows()) {
                Crypt32Util.cryptUnprotectData(bytes)
            } else {
                bytes
            }
        }

        private fun isWindows(): Boolean =
            System.getProperty("os.name").contains("Windows", ignoreCase = true)
    }
}
