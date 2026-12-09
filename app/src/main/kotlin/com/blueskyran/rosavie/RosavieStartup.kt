package com.blueskyran.rosavie

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.WindowScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout

internal enum class StartupState {
    INITIALIZING,
    LOGO_ANIMATION,
    BRAND_REVEAL,
    TRANSITIONING,
    READY,
    ERROR,
}

internal data class StartupStatus(
    val state: StartupState = StartupState.INITIALIZING,
    val sessionLibrary: SessionLibrary? = null,
    val reducedMotion: Boolean = false,
    val error: String? = null,
)

internal object StartupMotionPreferences {
    fun reducedMotion(): Boolean = try {
        val process = ProcessBuilder(
            "reg", "query",
            "HKCU\\Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize",
            "/v", "EnableTransparency",
        ).redirectErrorStream(true).start()
        val output = process.inputStream.bufferedReader(Charsets.UTF_8).readText()
        process.waitFor()
        output.contains("0x0")
    } catch (_: Exception) {
        false
    }
}

internal object NetworkInitializationManager {
    suspend fun initialize(): Boolean = withContext(Dispatchers.IO) {
        runCatching {
            YouTubeMusicRepository()
            true
        }.getOrDefault(false)
    }
}

internal class AppInitializationManager {
    private val mutableStatus = MutableStateFlow(StartupStatus())
    val status: StateFlow<StartupStatus> = mutableStatus.asStateFlow()

    fun initialize(scope: CoroutineScope) = scope.launch {
        mutableStatus.value = StartupStatus(state = StartupState.INITIALIZING)
        try {
            val reducedMotion = withContext(Dispatchers.IO) {
                StartupMotionPreferences.reducedMotion()
            }
            val sessionLibrary = withTimeout(3_000) {
                withContext(Dispatchers.IO) {
                    SessionLibrary()
                }
            }
            FirebaseSync.loadConfig()
            NetworkInitializationManager.initialize()
            mutableStatus.value = StartupStatus(
                state = StartupState.LOGO_ANIMATION,
                sessionLibrary = sessionLibrary,
                reducedMotion = reducedMotion,
            )
        } catch (failure: Throwable) {
            mutableStatus.value = StartupStatus(
                state = StartupState.ERROR,
                error = "Inisialisasi aplikasi gagal: ${failure.message ?: "kesalahan tidak diketahui"}",
            )
        }
    }

    fun initializeOffline(scope: CoroutineScope) = scope.launch {
        val sessionLibrary = withContext(Dispatchers.IO) {
            runCatching { SessionLibrary() }.getOrNull()
        }
        mutableStatus.value = StartupStatus(
            state = StartupState.LOGO_ANIMATION,
            sessionLibrary = sessionLibrary,
        )
    }

    fun setState(state: StartupState) {
        mutableStatus.value = mutableStatus.value.copy(state = state)
    }
}

@Composable
internal fun WindowScope.RosavieStartupHost(
    isMaximized: Boolean,
    isMinimized: Boolean,
    onMinimize: () -> Unit,
    onToggleMaximize: () -> Unit,
    onCloseWindow: () -> Unit,
) {
    val manager = remember { AppInitializationManager() }
    val startup by manager.status.collectAsState()
    val initializationScope = rememberCoroutineScope()
    var animationProgress by remember { mutableFloatStateOf(0f) }
    var showApp by remember { mutableStateOf(false) }
    var splashVisible by remember { mutableStateOf(true) }
    var visualReady by remember { mutableStateOf(false) }
    val reducedMotion = startup.reducedMotion
    val speed = if (reducedMotion) 0.35f else 1f

    LaunchedEffect(Unit) {
        manager.initialize(initializationScope)
    }

    LaunchedEffect(startup.state) {
        when (startup.state) {
            StartupState.LOGO_ANIMATION,
            StartupState.BRAND_REVEAL,
            StartupState.TRANSITIONING -> {
                manager.setState(StartupState.READY)
                visualReady = true
            }
            StartupState.READY -> {
                visualReady = true
            }
            StartupState.INITIALIZING, StartupState.ERROR -> Unit
        }
    }

    LaunchedEffect(startup.sessionLibrary, visualReady) {
        if (startup.sessionLibrary != null && visualReady) {
            showApp = true
            splashVisible = false
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(RosavieColors.midnightPlum)) {
        if (showApp) {
            val appAlpha by animateFloatAsState(
                targetValue = 1f,
                animationSpec = tween(350, easing = FastOutSlowInEasing),
                label = "mainAppReveal",
            )
            Box(
                modifier = Modifier.fillMaxSize().graphicsLayer {
                    alpha = appAlpha
                },
            ) {
                RosavieApp(
                    isMaximized = isMaximized,
                    isMinimized = isMinimized,
                    onMinimize = onMinimize,
                    onToggleMaximize = onToggleMaximize,
                    onCloseWindow = onCloseWindow,
                    sessionLibraryOverride = startup.sessionLibrary,
                )
            }
        }

        if (startup.state == StartupState.ERROR) {
            StartupError(
                message = startup.error ?: "Inisialisasi aplikasi gagal.",
                onRetry = { manager.initialize(initializationScope) },
                onContinueOffline = {
                    manager.initializeOffline(initializationScope)
                },
            )
        }
    }
}

@Composable
private fun StartupError(
    message: String,
    onRetry: () -> Unit,
    onContinueOffline: () -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxSize().background(RosavieColors.midnightPlum),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "${RosavieBranding.DISPLAY_NAME} tidak siap",
                color = RosavieColors.cloudCream,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = message,
                color = RosavieColors.mutedRose,
                fontSize = 13.sp,
                textAlign = TextAlign.Center,
            )
            androidx.compose.foundation.layout.Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = onRetry,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RosavieColors.blushRose,
                        contentColor = RosavieColors.midnightPlum,
                    ),
                ) {
                    Text("Coba lagi")
                }
                Button(
                    onClick = onContinueOffline,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RosavieColors.duskyViolet,
                        contentColor = RosavieColors.cloudCream,
                    ),
                ) {
                    Text("Buka mode lokal")
                }
            }
        }
    }
}

@Composable
private fun RosavieSplashScreen(
    progress: Float,
    reducedMotion: Boolean,
    modifier: Modifier = Modifier,
) {
    val motionScale = if (reducedMotion) 0.35f else 1f
    val logoProgress = animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween((900 * motionScale).toInt(), easing = FastOutSlowInEasing),
        label = "splashLogoProgress",
    ).value
    val brandAlpha = animateFloatAsState(
        targetValue = if (progress >= 0.58f) 1f else 0f,
        animationSpec = tween((520 * motionScale).toInt(), easing = FastOutSlowInEasing),
        label = "brandReveal",
    ).value
    val brandOffset = animateFloatAsState(
        targetValue = if (progress >= 0.58f) 0f else 16f,
        animationSpec = tween((520 * motionScale).toInt(), easing = FastOutSlowInEasing),
        label = "brandRise",
    ).value
    val transitionScale = animateFloatAsState(
        targetValue = if (progress >= 0.92f) 0.78f else 1f,
        animationSpec = tween((720 * motionScale).toInt(), easing = FastOutSlowInEasing),
        label = "logoTransition",
    ).value

    Box(
        modifier = modifier.fillMaxSize()
            .background(RosavieColors.midnightPlum)
            .padding(32.dp),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            val reveal = logoProgress

            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        RosavieColors.duskyViolet.copy(alpha = 0.34f),
                        RosavieColors.midnightPlum.copy(alpha = 0f),
                    ),
                    center = Offset(width * 0.72f, height * 0.24f),
                    radius = width * 0.72f,
                ),
            )

            val particles = listOf(
                Offset(width * 0.18f, height * 0.28f),
                Offset(width * 0.76f, height * 0.18f),
                Offset(width * 0.82f, height * 0.68f),
                Offset(width * 0.12f, height * 0.72f),
                Offset(width * 0.68f, height * 0.82f),
                Offset(width * 0.32f, height * 0.16f),
            )
            particles.forEachIndexed { index, center ->
                val particleAlpha = ((reveal - index * 0.035f).coerceIn(0f, 0.28f) / 0.28f)
                drawCircle(
                    color = if (index % 2 == 0) {
                        RosavieColors.blushRose.copy(alpha = particleAlpha)
                    } else {
                        RosavieColors.lavenderMist.copy(alpha = particleAlpha)
                    },
                    radius = 2.5f + (index % 3),
                    center = center,
                )
            }

            val logoSize = minOf(width, height) * 0.34f
            val left = (width - logoSize) / 2f
            val top = (height - logoSize) / 2f - 40.dp.toPx()
            val logoScale = transitionScale
            val scaledSize = logoSize * logoScale
            val logoLeft = (width - scaledSize) / 2f
            val logoTop = top + (logoSize - scaledSize) / 2f
            val strokeWidth = 14.dp.toPx() * logoScale
            val stroke = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            val strokeBrush = Brush.linearGradient(
                colors = listOf(RosavieColors.peachGlow, RosavieColors.blushRose, RosavieColors.sunsetCoral),
                start = Offset(logoLeft, logoTop),
                end = Offset(logoLeft + scaledSize, logoTop + scaledSize),
            )

            val glowAlpha = ((reveal - 0.18f).coerceIn(0f, 0.82f) / 0.82f)
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        RosavieColors.blushRose.copy(alpha = glowAlpha * 0.32f),
                        Color.Transparent,
                    ),
                    center = Offset(logoLeft + scaledSize * 0.5f, logoTop + scaledSize * 0.48f),
                    radius = scaledSize * 0.82f,
                ),
                radius = scaledSize * 0.82f,
                center = Offset(logoLeft + scaledSize * 0.5f, logoTop + scaledSize * 0.48f),
            )

            val verticalProgress = ((reveal - 0.12f) / 0.22f).coerceIn(0f, 1f)
            if (verticalProgress > 0f) {
                drawLine(
                    brush = strokeBrush,
                    start = Offset(logoLeft + scaledSize * 0.34f, logoTop + scaledSize * 0.78f),
                    end = Offset(
                        logoLeft + scaledSize * 0.34f,
                        logoTop + scaledSize * (0.78f - 0.58f * verticalProgress),
                    ),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round,
                )
            }

            val curveProgress = ((reveal - 0.30f) / 0.28f).coerceIn(0f, 1f)
            if (curveProgress > 0f) {
                drawArc(
                    brush = strokeBrush,
                    topLeft = Offset(logoLeft + scaledSize * 0.25f, logoTop + scaledSize * 0.18f),
                    size = androidx.compose.ui.geometry.Size(
                        scaledSize * 0.62f,
                        scaledSize * 0.58f,
                    ),
                    startAngle = 270f,
                    sweepAngle = 180f * curveProgress,
                    useCenter = false,
                    style = stroke,
                )
            }

            val diagonalProgress = ((reveal - 0.58f) / 0.20f).coerceIn(0f, 1f)
            if (diagonalProgress > 0f) {
                val start = Offset(logoLeft + scaledSize * 0.48f, logoTop + scaledSize * 0.48f)
                val end = Offset(logoLeft + scaledSize * 0.78f, logoTop + scaledSize * 0.78f)
                drawLine(
                    brush = strokeBrush,
                    start = start,
                    end = Offset(
                        start.x + (end.x - start.x) * diagonalProgress,
                        start.y + (end.y - start.y) * diagonalProgress,
                    ),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round,
                )
            }

            val sparkleAlpha = ((reveal - 0.68f) / 0.12f).coerceIn(0f, 1f)
            val sparkleCenter = Offset(logoLeft + scaledSize * 0.82f, logoTop + scaledSize * 0.18f)
            if (sparkleAlpha > 0f) {
                drawLine(
                    color = RosavieColors.cloudCream.copy(alpha = sparkleAlpha),
                    start = Offset(sparkleCenter.x - 10.dp.toPx(), sparkleCenter.y),
                    end = Offset(sparkleCenter.x + 10.dp.toPx(), sparkleCenter.y),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round,
                )
                drawLine(
                    color = RosavieColors.cloudCream.copy(alpha = sparkleAlpha),
                    start = Offset(sparkleCenter.x, sparkleCenter.y - 10.dp.toPx()),
                    end = Offset(sparkleCenter.x, sparkleCenter.y + 10.dp.toPx()),
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round,
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxSize().graphicsLayer {
                alpha = brandAlpha
                translationY = brandOffset
            },
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = RosavieBranding.DISPLAY_NAME,
                color = RosavieColors.cloudCream,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.offset(y = 150.dp),
            )
            Text(
                text = RosavieBranding.TAGLINE,
                color = RosavieColors.mutedRose,
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.offset(y = 156.dp),
            )
        }
    }
}
