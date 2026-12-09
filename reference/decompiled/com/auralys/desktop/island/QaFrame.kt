package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
internal class QaFrame(w: Int, h: Int, px: IntArray, surface: IslandSurface) {
   public final val w: Int
   public final val h: Int
   public final val px: IntArray
   public final val surface: IslandSurface

   init {
      this.w = w;
      this.h = h;
      this.px = px;
      this.surface = surface;
   }

   public fun alpha(x: Int, y: Int): Int {
      return this.px[y * this.w + x] ushr 24;
   }

   public fun at(x: Int, y: Int): Int {
      return this.px[y * this.w + x];
   }
}
