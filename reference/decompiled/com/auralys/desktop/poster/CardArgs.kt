package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap

@StabilityInferred(parameters = 0)
internal class CardArgs(song: PosterSong, cover: ImageBitmap?, tint: Color?, pose: CardPose, backdrop: ImageBitmap?, style: CardStyle) : CardArgs(
      song, cover, tint, pose, backdrop, style
   ) {
   public final val song: PosterSong
   public final val cover: ImageBitmap?
   public final val tint: Color?
   public final val pose: CardPose
   public final val backdrop: ImageBitmap?
   public final val style: CardStyle

   fun CardArgs(song: PosterSong, cover: ImageBitmap, tint: Color, pose: CardPose, backdrop: ImageBitmap, style: CardStyle) {
      this.song = song;
      this.cover = cover;
      this.tint = tint;
      this.pose = pose;
      this.backdrop = backdrop;
      this.style = style;
   }
}
