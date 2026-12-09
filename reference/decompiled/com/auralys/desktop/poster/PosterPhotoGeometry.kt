package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object PosterPhotoGeometry {
   public fun scale(photoW: Int, photoH: Int, zoom: Float): Float {
      return Math.max(1080.0F / (float)RangesKt.coerceAtLeast(photoW, 1), 1920.0F / (float)RangesKt.coerceAtLeast(photoH, 1)) * zoom;
   }

   public fun toPhoto(x: Float, y: Float, photoW: Int, photoH: Int, zoom: Float, panX: Float, panY: Float): Pair<Float, Float> {
      val f: Float = this.scale(photoW, photoH, zoom);
      return TuplesKt.to((float)photoW / 2.0F + (x - 540.0F - panX) / f, (float)photoH / 2.0F + (y - 960.0F - panY) / f);
   }

   public fun toPoster(px: Float, py: Float, photoW: Int, photoH: Int, zoom: Float, panX: Float, panY: Float): Pair<Float, Float> {
      val f: Float = this.scale(photoW, photoH, zoom);
      return TuplesKt.to(540.0F + panX + (px - (float)photoW / 2.0F) * f, 960.0F + panY + (py - (float)photoH / 2.0F) * f);
   }

   public fun maxPan(photoW: Int, photoH: Int, zoom: Float): Pair<Float, Float> {
      val f: Float = this.scale(photoW, photoH, zoom);
      return TuplesKt.to(Math.max(0.0F, ((float)photoW * f - (float)1080) / 2.0F), Math.max(0.0F, ((float)photoH * f - (float)1920) / 2.0F));
   }
}
