package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class BoxPx(x: Int, y: Int, w: Int, h: Int) {
   public final val x: Int
   public final val y: Int
   public final val w: Int
   public final val h: Int

   init {
      this.x = x;
      this.y = y;
      this.w = w;
      this.h = h;
   }

   public override operator fun equals(other: Any?): Boolean {
      return other is BoxPx && (other as BoxPx).x == this.x && (other as BoxPx).y == this.y && (other as BoxPx).w == this.w && (other as BoxPx).h == this.h;
   }

   public override fun hashCode(): Int {
      return ((this.x * 31 + this.y) * 31 + this.w) * 31 + this.h;
   }

   public override fun toString(): String {
      return "Box(${this.x},${this.y} ${this.w}x${this.h})";
   }
}
