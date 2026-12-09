package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.ImageBitmap

@StabilityInferred(parameters = 0)
public class StickerLibItem(key: String, thumb: ImageBitmap) {
   public final val key: String
   public final val thumb: ImageBitmap

   init {
      this.key = key;
      this.thumb = thumb;
   }
}
