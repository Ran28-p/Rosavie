package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class RectPx(l: Int, t: Int, r: Int, b: Int) {
   public final val l: Int
   public final val t: Int
   public final val r: Int
   public final val b: Int

   init {
      this.l = l;
      this.t = t;
      this.r = r;
      this.b = b;
   }

   public fun contains(x: Float, y: Float): Boolean {
      return x >= this.l && x < this.r && y >= this.t && y < this.b;
   }

   public override fun toString(): String {
      return "(${this.l},${this.t})-(${this.r},${this.b})";
   }
}
