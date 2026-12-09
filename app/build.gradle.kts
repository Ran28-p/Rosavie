// Versions come from the jar file names in the installer. Items marked VERIFY are guesses about coordinates.
import org.jetbrains.compose.desktop.application.dsl.TargetFormat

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
            packageVersion = "1.9.7"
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
