package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush.Companion
import java.util.Arrays

@StabilityInferred(parameters = 0)
public class ShadeBrushCache {
   private final var tint: Color
   private final var strength: Float = -1.0F
   private final var reachPx: Float = -1.0F
   private final var brush: Brush?

   public final var builds: Int
      private set

   public fun get(tint: Color, strength: Float, reachPx: Float): Brush {
      var b: Brush = this.brush;
      if (this.brush == null || !Color.equals-impl0(tint, this.tint) || strength != this.strength || reachPx != this.reachPx) {
         val var10000: Companion = Brush.Companion;
         val var6: Array<Pair> = ShadeMath.INSTANCE.stops-DxMtmZc(tint, strength);
         b = Companion.verticalGradient-8A-3gB4$default(var10000, Arrays.copyOf(var6, var6.length), 0.0F, reachPx, 0, 8, null);
         this.brush = b;
         this.tint = tint;
         this.strength = strength;
         this.reachPx = reachPx;
         val var7: Int = this.builds++;
      }

      return b;
   }
}
