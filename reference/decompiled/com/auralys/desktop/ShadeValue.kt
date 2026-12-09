package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color

@StabilityInferred(parameters = 1)
public data class ShadeValue(tint: Color, strength: Float, reach: Float) : ShadeValue(tint, strength, reach) {
   public final val tint: Color
   public final val strength: Float
   public final val reach: Float

   fun ShadeValue(tint: Long, strength: Float, reach: Float) {
      this.tint = tint;
      this.strength = strength;
      this.reach = reach;
   }

   public operator fun component1(): Color {
      return this.tint;
   }

   public operator fun component2(): Float {
      return this.strength;
   }

   public operator fun component3(): Float {
      return this.reach;
   }

   public fun copy(tint: Color = ..., strength: Float = ..., reach: Float = ...): ShadeValue {
      return new ShadeValue(tint, strength, reach, null);
   }

   public override fun toString(): String {
      return "ShadeValue(tint=${Color.toString-impl(this.tint)}, strength=${this.strength}, reach=${this.reach})";
   }

   public override fun hashCode(): Int {
      return (Color.hashCode-impl(this.tint) * 31 + java.lang.Float.hashCode(this.strength)) * 31 + java.lang.Float.hashCode(this.reach);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is ShadeValue) {
         return false;
      } else {
         val var2: ShadeValue = other as ShadeValue;
         if (!Color.equals-impl0(this.tint, (other as ShadeValue).tint)) {
            return false;
         } else if (java.lang.Float.compare(this.strength, var2.strength) != 0) {
            return false;
         } else {
            return java.lang.Float.compare(this.reach, var2.reach) == 0;
         }
      }
   }
}
