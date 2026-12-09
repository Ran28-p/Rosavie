package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
public class Photo(w: Int, h: Int, argb: IntArray) {
   public final val w: Int
   public final val h: Int
   public final val argb: IntArray

   init {
      this.w = w;
      this.h = h;
      this.argb = argb;
   }
}
