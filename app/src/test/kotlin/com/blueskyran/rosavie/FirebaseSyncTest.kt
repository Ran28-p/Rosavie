package com.blueskyran.rosavie

import com.sun.net.httpserver.HttpServer
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import java.net.InetSocketAddress
import java.nio.charset.StandardCharsets
import java.nio.file.Files
import java.util.concurrent.atomic.AtomicReference

class FirebaseSyncTest {
    @Test
    fun `project-local firebase config takes precedence over appdata config`() {
        val root = Files.createTempDirectory("rosavie-config-test")
        try {
            val projectConfig = root.resolve("firebase-config.json")
            val appDataConfig = root.resolve("appdata").resolve("Rosavie").resolve("firebase-config.json")
            Files.createDirectories(appDataConfig.parent)
            Files.writeString(projectConfig, """
                {"apiKey":"local-api","projectId":"local-project"}
            """.trimIndent())
            Files.writeString(appDataConfig, """
                {"apiKey":"appdata-api","projectId":"appdata-project"}
            """.trimIndent())

            val config = FirebaseSync.loadConfig(FirebaseSync.configPath(root, root.resolve("appdata")))

            assertEquals("local-api", config.apiKey)
            assertEquals("local-project", config.projectId)
        } finally {
            root.toFile().deleteRecursively()
        }
    }

    @Test
    fun `appdata firebase config is used when project-local config is absent`() {
        val root = Files.createTempDirectory("rosavie-config-test")
        try {
            val appDataConfig = root.resolve("appdata").resolve("Rosavie").resolve("firebase-config.json")
            Files.createDirectories(appDataConfig.parent)
            Files.writeString(appDataConfig, """
                {"apiKey":"appdata-api","projectId":"appdata-project"}
            """.trimIndent())

            val config = FirebaseSync.loadConfig(FirebaseSync.configPath(root, root.resolve("appdata")))

            assertEquals("appdata-api", config.apiKey)
            assertEquals("appdata-project", config.projectId)
        } finally {
            root.toFile().deleteRecursively()
        }
    }

    @Test
    fun `project config is found in an ancestor of the working directory`() {
        val root = Files.createTempDirectory("rosavie-config-test")
        try {
            val workingDirectory = root.resolve("app")
            val projectConfig = root.resolve("firebase-config.json")
            Files.createDirectories(workingDirectory)
            Files.writeString(projectConfig, """
                {"apiKey":"root-api","projectId":"root-project"}
            """.trimIndent())

            val configPath = FirebaseSync.configPath(workingDirectory, root.resolve("appdata"))

            assertEquals(projectConfig, configPath)
        } finally {
            root.toFile().deleteRecursively()
        }
    }

    @Test
    fun `firebase standard databaseURL key is loaded as database url`() {
        val root = Files.createTempDirectory("rosavie-config-test")
        try {
            val configFile = root.resolve("firebase-config.json")
            Files.writeString(configFile, """
                {
                  "apiKey":"api-key",
                  "projectId":"project-id",
                  "databaseURL":"https://project-id-default-rtdb.example.com",
                  "googleClientId":"client-id.apps.googleusercontent.com"
                }
            """.trimIndent())

            val config = FirebaseSync.loadConfig(configFile)

            assertEquals("https://project-id-default-rtdb.example.com", config.databaseUrl)
        } finally {
            root.toFile().deleteRecursively()
        }
    }

    @Test
    fun `missing firebase config produces an empty config`() {
        val root = Files.createTempDirectory("rosavie-config-test")
        try {
            val config = FirebaseSync.loadConfig(FirebaseSync.configPath(root, root.resolve("appdata")))

            assertEquals(FirebaseConfig(), config)
        } finally {
            root.toFile().deleteRecursively()
        }
    }

    @Test
    fun `firebase is not configured when values are blank`() {
        assertFalse(FirebaseSync(FirebaseConfig()).configured)
    }

    @Test
    fun `firebase is not configured when template placeholders remain`() {
        val config = FirebaseConfig(
            apiKey = "YOUR_FIREBASE_WEB_API_KEY",
            projectId = "YOUR_FIREBASE_PROJECT_ID",
            databaseUrl = "https://YOUR_FIREBASE_PROJECT_ID-default-rtdb.REGION.firebasedatabase.app",
            googleClientId = "YOUR_GOOGLE_OAUTH_DESKTOP_CLIENT_ID",
        )

        assertFalse(FirebaseSync(config).configured)
    }

    @Test
    fun `firebase is not configured when database url is missing`() {
        val config = FirebaseConfig(
            apiKey = "AIza-valid",
            projectId = "rosavie-valid",
            googleClientId = "client-id.apps.googleusercontent.com",
        )

        assertFalse(FirebaseSync(config).configured)
    }

    @Test
    fun `firebase is configured when all required values are real`() {
        val config = FirebaseConfig(
            apiKey = "AIza-valid",
            projectId = "rosavie-valid",
            databaseUrl = "https://rosavie-valid-default-rtdb.europe-west1.firebasedatabase.app",
            googleClientId = "client-id.apps.googleusercontent.com",
        )

        assertTrue(FirebaseSync(config).configured)
    }

    @Test
    fun `firebase config with utf8 bom is loaded`() {
        val root = Files.createTempDirectory("rosavie-config-test")
        try {
            val configFile = root.resolve("firebase-config.json")
            val json = """
                {
                  "apiKey":"api-key",
                  "projectId":"project-id",
                  "databaseURL":"https://project-id-default-rtdb.example.com",
                  "googleClientId":"client-id.apps.googleusercontent.com",
                  "clientSecret":"GOCSPX-test-secret"
                }
            """.trimIndent()
            val bomBytes = byteArrayOf(0xEF.toByte(), 0xBB.toByte(), 0xBF.toByte()) + json.toByteArray(Charsets.UTF_8)
            Files.write(configFile, bomBytes)

            val config = FirebaseSync.loadConfig(configFile)

            assertEquals("client-id.apps.googleusercontent.com", config.googleClientId)
            assertEquals("GOCSPX-test-secret", config.clientSecret)
            assertTrue(FirebaseSync(config).configured)
        } finally {
            root.toFile().deleteRecursively()
        }
    }

    @Test
    fun `database url passes firebase id token as auth query parameter`() {
        val sync = FirebaseSync(
            FirebaseConfig(
                apiKey = "AIza-valid",
                projectId = "rosavie-valid",
                databaseUrl = "https://rosavie-valid-default-rtdb.asia-southeast1.firebasedatabase.app/",
                googleClientId = "client-id.apps.googleusercontent.com",
            ),
        )
        try {
            assertEquals(
                "https://rosavie-valid-default-rtdb.asia-southeast1.firebasedatabase.app/users/uid-1/library/state.json?auth=tok%2B1",
                sync.databaseUrl("uid-1", "tok+1"),
            )
        } finally {
            sync.close()
        }
    }

    @Test
    fun `cloud key encoding strips firebase-forbidden characters and roundtrips`() {
        val sync = FirebaseSync(
            FirebaseConfig(
                apiKey = "AIza-valid",
                projectId = "rosavie-valid",
                databaseUrl = "https://rosavie-valid-default-rtdb.asia-southeast1.firebasedatabase.app",
                googleClientId = "client-id.apps.googleusercontent.com",
            ),
        )
        try {
            val original = SessionLibraryState(
                settings = mapOf(
                    "island.enabled" to "true",
                    "playback.volume" to "0.85",
                    "custom/a[0]#$%2E" to "val",
                    "" to "ignored-blank",
                ),
            )
            val encoded = sync.encodeStateForCloud(original)
            assertFalse(encoded.settings.keys.any { it.isEmpty() || it.any { ch -> ch in ".$#[]/" } })

            val decoded = sync.decodeStateFromCloud(encoded)
            assertEquals("true", decoded.settings["island.enabled"])
            assertEquals("0.85", decoded.settings["playback.volume"])
            assertEquals("val", decoded.settings["custom/a[0]#$%2E"])
            assertFalse(decoded.settings.containsKey(""))
        } finally {
            sync.close()
        }
    }

    @Test
    fun `push and pull roundtrip dotted settings through firebase rest endpoint`() = runBlocking {
        val storedJson = AtomicReference<String?>(null)
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext("/users/uid-1/library/state.json") { exchange ->
            when (exchange.requestMethod) {
                "PUT" -> {
                    val body = exchange.requestBody.readAllBytes().toString(StandardCharsets.UTF_8)
                    storedJson.set(body)
                    val ok = "{}".toByteArray(StandardCharsets.UTF_8)
                    exchange.sendResponseHeaders(200, ok.size.toLong())
                    exchange.responseBody.use { it.write(ok) }
                }
                "GET" -> {
                    val body = (storedJson.get() ?: "null").toByteArray(StandardCharsets.UTF_8)
                    exchange.sendResponseHeaders(200, body.size.toLong())
                    exchange.responseBody.use { it.write(body) }
                }
                else -> exchange.sendResponseHeaders(405, -1)
            }
        }
        server.start()
        val sync = FirebaseSync(
            FirebaseConfig(
                apiKey = "AIza-valid",
                projectId = "rosavie-valid",
                databaseUrl = "http://127.0.0.1:${server.address.port}",
                googleClientId = "client-id.apps.googleusercontent.com",
            ),
        )
        try {
            val user = RosavieUser(uid = "uid-1", email = "a@example.com", idToken = "tok")
            val state = SessionLibraryState(
                settings = mapOf("island.enabled" to "true", "lyrics.source" to "BetterLyrics"),
            )
            sync.push(user, state)
            val rawSent = storedJson.get().orEmpty()
            assertFalse(rawSent.contains("island.enabled"))

            val (_, pulled) = sync.pull(user)
            assertEquals("true", pulled?.settings?.get("island.enabled"))
            assertEquals("BetterLyrics", pulled?.settings?.get("lyrics.source"))
        } finally {
            sync.close()
            server.stop(0)
        }
    }
}