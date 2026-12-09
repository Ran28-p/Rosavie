package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color

@StabilityInferred(parameters = 1)
public class IslandPalette(light: Boolean,
   bodyTop: Color,
   bodyBottom: Color,
   ink: Color,
   dim: Color,
   faint: Color,
   unsung: Color,
   trackAlpha: Float,
   playDisc: Color,
   playInk: Color,
   coverBg: Color,
   gloss: Color,
   rim: Color,
   outline: Color,
   divider: Color
) : IslandPalette(light, bodyTop, bodyBottom, ink, dim, faint, unsung, trackAlpha, playDisc, playInk, coverBg, gloss, rim, outline, divider) {
   public final val light: Boolean
   public final val bodyTop: Color
   public final val bodyBottom: Color
   public final val ink: Color
   public final val dim: Color
   public final val faint: Color
   public final val unsung: Color
   public final val trackAlpha: Float
   public final val playDisc: Color
   public final val playInk: Color
   public final val coverBg: Color
   public final val gloss: Color
   public final val rim: Color
   public final val outline: Color
   public final val divider: Color

   fun IslandPalette(
      light: Boolean,
      bodyTop: Long,
      bodyBottom: Long,
      ink: Long,
      dim: Long,
      faint: Long,
      unsung: Long,
      trackAlpha: Float,
      playDisc: Long,
      playInk: Long,
      coverBg: Long,
      gloss: Long,
      rim: Long,
      outline: Long,
      divider: Long
   ) {
      this.light = light;
      this.bodyTop = bodyTop;
      this.bodyBottom = bodyBottom;
      this.ink = ink;
      this.dim = dim;
      this.faint = faint;
      this.unsung = unsung;
      this.trackAlpha = trackAlpha;
      this.playDisc = playDisc;
      this.playInk = playInk;
      this.coverBg = coverBg;
      this.gloss = gloss;
      this.rim = rim;
      this.outline = outline;
      this.divider = divider;
   }
}
