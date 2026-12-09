package com.blueskyran.rosavie

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.toComposeImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material3.Icon
import coil3.ImageLoader
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.network.ktor3.KtorNetworkFetcherFactory
import org.jetbrains.skia.Image as SkiaImage
import java.nio.file.Files
import java.nio.file.Path

private val LocalRosavieImageLoader = staticCompositionLocalOf<ImageLoader> {
    error("Rosavie image loader is not provided.")
}

@Composable
internal fun WithRosavieImageLoader(content: @Composable () -> Unit) {
    val context = LocalPlatformContext.current
    val imageLoader = remember(context) {
        ImageLoader.Builder(context)
            .components { add(KtorNetworkFetcherFactory()) }
            .build()
    }
    DisposableEffect(imageLoader) {
        onDispose { imageLoader.shutdown() }
    }
    CompositionLocalProvider(LocalRosavieImageLoader provides imageLoader, content = content)
}

@Composable
internal fun TrackArtwork(
    url: String?,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(10.dp),
    fallbackIconSize: Dp = 22.dp,
) {
    val imageLoader = LocalRosavieImageLoader.current
    Box(
        modifier = modifier.clip(shape).background(RosavieColors.raised),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            Icons.Default.MusicNote,
            contentDescription = null,
            tint = RosavieColors.accent,
            modifier = Modifier.then(Modifier.size(fallbackIconSize)),
        )
        if (!url.isNullOrBlank()) {
            AsyncImage(
                model = url,
                imageLoader = imageLoader,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}

@Composable
internal fun PlaylistCoverArtwork(
    playlist: LocalMusicPlaylist,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(10.dp),
    fallbackIconSize: Dp = 20.dp,
) {
    PlaylistCoverArtwork(
        tracks = playlist.tracks,
        customCoverPath = playlist.customCoverPath,
        modifier = modifier,
        shape = shape,
        fallbackIconSize = fallbackIconSize,
    )
}

@Composable
internal fun PlaylistCoverArtwork(
    tracks: List<MusicTrack>,
    customCoverPath: String?,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(10.dp),
    fallbackIconSize: Dp = 20.dp,
) {
    val customBitmap: ImageBitmap? = remember(customCoverPath) {
        if (customCoverPath.isNullOrBlank()) {
            null
        } else {
            try {
                val path = Path.of(customCoverPath)
                if (Files.isRegularFile(path)) {
                    SkiaImage.makeFromEncoded(Files.readAllBytes(path)).toComposeImageBitmap()
                } else {
                    null
                }
            } catch (_: Exception) {
                null
            }
        }
    }
    if (customBitmap != null) {
        Image(
            bitmap = customBitmap,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier.clip(shape).background(RosavieColors.raised),
        )
        return
    }
    val collageUrls = remember(tracks) {
        tracks.mapNotNull { it.thumbnailUrl?.takeIf(String::isNotBlank) }.distinct().take(4)
    }
    when {
        collageUrls.isEmpty() -> TrackArtwork(
            url = null,
            modifier = modifier,
            shape = shape,
            fallbackIconSize = fallbackIconSize,
        )
        collageUrls.size == 1 -> TrackArtwork(
            url = collageUrls.first(),
            modifier = modifier,
            shape = shape,
            fallbackIconSize = fallbackIconSize,
        )
        else -> {
            Column(modifier = modifier.clip(shape).background(RosavieColors.raised)) {
                Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    TrackArtwork(
                        url = collageUrls.getOrNull(0),
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        shape = RoundedCornerShape(0.dp),
                        fallbackIconSize = fallbackIconSize * 0.55f,
                    )
                    TrackArtwork(
                        url = collageUrls.getOrNull(1),
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        shape = RoundedCornerShape(0.dp),
                        fallbackIconSize = fallbackIconSize * 0.55f,
                    )
                }
                Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    TrackArtwork(
                        url = collageUrls.getOrNull(2),
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        shape = RoundedCornerShape(0.dp),
                        fallbackIconSize = fallbackIconSize * 0.55f,
                    )
                    TrackArtwork(
                        url = collageUrls.getOrNull(3),
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        shape = RoundedCornerShape(0.dp),
                        fallbackIconSize = fallbackIconSize * 0.55f,
                    )
                }
            }
        }
    }
}
