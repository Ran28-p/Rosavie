// Versions come from the jar file names in the installer. Items marked VERIFY are guesses about coordinates.
import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import java.net.URI
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.security.MessageDigest
import java.util.zip.ZipFile

plugins {
    kotlin("jvm") version "2.4.20"
    kotlin("plugin.serialization") version "2.4.20"
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.20"
    id("org.jetbrains.compose") version "1.12.2"
}

kotlin { jvmToolchain(21) }   // bundled runtime was JDK 21.0.11

tasks.test {
    useJUnit()
}

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.foundation)
    implementation(compose.materialIconsExtended)
    implementation("org.jetbrains.compose.material3:material3:1.9.0")                 // VERIFY (jar: material3-desktop-1.9.0)

    implementation("io.coil-kt.coil3:coil-compose:3.6.3")
    implementation("io.coil-kt.coil3:coil-network-ktor3:3.6.3")

    implementation("io.ktor:ktor-client-core:3.6.0")
    implementation("io.ktor:ktor-client-okhttp:3.6.0")
    implementation("io.ktor:ktor-client-content-negotiation:3.6.0")
    implementation("io.ktor:ktor-client-encoding:3.6.0")
    implementation("io.ktor:ktor-serialization-kotlinx-json:3.6.0")
    implementation("com.squareup.okhttp3:okhttp:5.5.0")

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0")
    implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.8.0")
    implementation("com.charleskorn.kaml:kaml:0.79.0")
    implementation("net.java.dev.jna:jna:5.14.0")
    implementation("net.java.dev.jna:jna-platform:5.14.0")                            // VERIFY (only jna jar seen)
    implementation("org.openjfx:javafx-media:21.0.8:win")                             // + base, graphics, swing (audio/video)
    implementation("org.openjfx:javafx-base:21.0.8:win")
    implementation("org.openjfx:javafx-graphics:21.0.8:win")
    implementation("org.slf4j:slf4j-api:2.0.19")
    testImplementation(kotlin("test"))

    // YouTube Music client (package com.metrolist.innertube / innertubex).
    // Bundled Innertube jars are the only recovered upstream dependencies.
    implementation(fileTree("libs") { include("innertube*.jar", "innertubex*.jar") })
}

val ffmpegArchive = layout.buildDirectory.file("ffmpeg-runtime/ffmpeg-lgpl-shared.zip")
val ffmpegResources = layout.buildDirectory.dir("generated/ffmpeg-resources")
val ffmpegSha256 = "c33b3935724cf1b1b8fe8259d8a0f3474f6a0fcc2ffbc6f21b6943da0375943b"
val ffmpegRoot = "ffmpeg-master-latest-win64-lgpl-shared/"
val ffmpegFiles = listOf(
    "LICENSE.txt",
    "bin/ffmpeg.exe",
    "bin/ffprobe.exe",
    "bin/avcodec-63.dll",
    "bin/avdevice-63.dll",
    "bin/avfilter-12.dll",
    "bin/avformat-63.dll",
    "bin/avutil-61.dll",
    "bin/swresample-7.dll",
    "bin/swscale-10.dll",
)

val prepareFfmpegRuntime by tasks.registering {
    outputs.dir(ffmpegResources)
    doLast {
        val archive = ffmpegArchive.get().asFile
        archive.parentFile.mkdirs()

        fun sha256(file: java.io.File): String {
            val digest = MessageDigest.getInstance("SHA-256")
            file.inputStream().use { input ->
                val buffer = ByteArray(64 * 1024)
                while (true) {
                    val count = input.read(buffer)
                    if (count < 0) break
                    digest.update(buffer, 0, count)
                }
            }
            return digest.digest().joinToString("") { byte -> "%02x".format(byte.toInt() and 0xff) }
        }

        if (!archive.isFile || sha256(archive) != ffmpegSha256) {
            val temporaryArchive = archive.resolveSibling("${archive.name}.download")
            try {
                val connection = URI(
                    "https://github.com/FFmpeg-Builds/FFmpeg-Builds/releases/download/latest/ffmpeg-master-latest-win64-lgpl-shared.zip",
                ).toURL().openConnection()
                connection.connectTimeout = 30_000
                connection.readTimeout = 180_000
                connection.setRequestProperty("User-Agent", "Rosavie build")
                connection.setRequestProperty("Accept", "application/octet-stream")
                connection.getInputStream().use { input ->
                    Files.copy(input, temporaryArchive.toPath(), StandardCopyOption.REPLACE_EXISTING)
                }
                if (sha256(temporaryArchive) != ffmpegSha256) {
                    throw GradleException("FFmpeg archive checksum did not match the pinned LGPL build.")
                }
                Files.move(temporaryArchive.toPath(), archive.toPath(), StandardCopyOption.REPLACE_EXISTING)
            } finally {
                Files.deleteIfExists(temporaryArchive.toPath())
            }
        }

        ZipFile(archive).use { zip ->
            ffmpegFiles.forEach { path ->
                if (zip.getEntry(ffmpegRoot + path) == null) {
                    throw GradleException("Pinned FFmpeg archive is missing $path.")
                }
            }
            val license = zip.getEntry("${ffmpegRoot}LICENSE.txt")
                ?: throw GradleException("Pinned FFmpeg archive is missing LICENSE.txt.")
            val bundledLicense = ffmpegResources.get().file("audio/ffmpeg/LICENSE.txt").asFile
            bundledLicense.parentFile.mkdirs()
            zip.getInputStream(license).use { input ->
                Files.copy(input, bundledLicense.toPath(), StandardCopyOption.REPLACE_EXISTING)
            }
        }

        val bundledArchive = ffmpegResources.get().file("audio/ffmpeg/windows-x64/ffmpeg-lgpl-shared.zip").asFile
        bundledArchive.parentFile.mkdirs()
        Files.copy(archive.toPath(), bundledArchive.toPath(), StandardCopyOption.REPLACE_EXISTING)
    }
}

sourceSets.named("main") {
    resources.srcDir(ffmpegResources)
}

tasks.named("processResources") {
    dependsOn(prepareFfmpegRuntime)
}

compose.desktop {
    application {
        mainClass = "com.blueskyran.rosavie.MainKt"
        jvmArgs += listOf(
            "-Xms32m", "-Xmx768m", "-XX:MaxGCPauseMillis=30", "-XX:G1HeapRegionSize=1m",
            "-XX:MaxDirectMemorySize=192m", "-XX:ReservedCodeCacheSize=96m", "-XX:+UseStringDeduplication",
            "-Dfile.encoding=UTF-8", "-Djava.net.useSystemProxies=true",
            "-XX:ErrorFile=hs_err_rosavie_%p.log",
            "-Dcompose.application.configure.swing.globals=true",
        )
        nativeDistributions {
            targetFormats(TargetFormat.Msi)
            packageName = "Rosavie"
            packageVersion = "2.0.1"
            vendor = "Bluesky-Ran"
            description = "R.O.S.A.V.I.E - Your music, your moment"
            // Original runtime modules (from runtime/release):
            modules(
                "java.datatransfer", "java.xml", "java.prefs", "java.desktop", "java.logging", "java.management",
                "java.security.sasl", "java.naming", "java.net.http", "java.transaction.xa", "java.sql",
                "jdk.accessibility", "jdk.crypto.ec", "jdk.crypto.mscapi", "jdk.httpserver", "jdk.management", "jdk.unsupported",
            )
            windows {
                upgradeUuid = "179C766F-F233-4FDE-94A0-0E439F96D813"   // MUST stay identical so installs upgrade in place
                menu = true
                shortcut = true
                iconFile.set(project.file("src/main/resources/icon.ico")) // convert icon.png -> icon.ico
            }
        }
    }
}
