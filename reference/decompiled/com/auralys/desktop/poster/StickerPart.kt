package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path

@StabilityInferred(parameters = 0)
internal class StickerPart(path: Path, top: Color, bottom: Color = ..., stroke: Float = ..., detail: Boolean = ...) : StickerPart(
      path, top, bottom, stroke, detail
   ) {
   public final val path: Path
   public final val top: Color
   public final val bottom: Color
   public final val stroke: Float
   public final val detail: Boolean

   fun StickerPart(path: Path, top: Long, bottom: Long, stroke: Float, detail: Boolean) {
      this.path = path;
      this.top = top;
      this.bottom = bottom;
      this.stroke = stroke;
      this.detail = detail;
   }
}
