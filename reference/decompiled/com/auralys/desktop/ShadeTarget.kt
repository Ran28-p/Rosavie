package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color

@StabilityInferred(parameters = 1)
public data class ShadeTarget(tint: Color?, strength: Float, reach: Float?) : ShadeTarget(tint, strength, reach) {
   public final val tint: Color?
   public final val strength: Float
   public final val reach: Float?

   fun ShadeTarget(tint: Color, strength: Float, reach: java.lang.Float) {
      this.tint = tint;
      this.strength = strength;
      this.reach = reach;
   }

   public operator fun component1(): Color? {
      return this.tint;
   }

   public operator fun component2(): Float {
      return this.strength;
   }

   public operator fun component3(): Float? {
      return this.reach;
   }

   public fun copy(tint: Color? = ..., strength: Float = ..., reach: Float? = ...): ShadeTarget {
      return new ShadeTarget(tint, strength, reach, null);
   }

   public override fun toString(): String {
      return "ShadeTarget(tint=${this.tint}, strength=${this.strength}, reach=${this.reach})";
   }

   public override fun hashCode(): Int {
      return ((if (this.tint == null) 0 else Color.hashCode-impl(this.tint.unbox-impl())) * 31 + java.lang.Float.hashCode(this.strength)) * 31
         + (if (this.reach == null) 0 else this.reach.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is ShadeTarget) {
         return false;
      } else {
         val var2: ShadeTarget = other as ShadeTarget;
         if (!(this.tint == (other as ShadeTarget).tint)) {
            return false;
         } else if (java.lang.Float.compare(this.strength, var2.strength) != 0) {
            return false;
         } else {
            return this.reach == var2.reach;
         }
      }
   }
}
