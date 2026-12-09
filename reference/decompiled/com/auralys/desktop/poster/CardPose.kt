package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class CardPose(x: Float, y: Float, scale: Float = 1.0F, rotation: Float = 0.0F, tiltX: Float = 0.0F, tiltY: Float = 0.0F, lift: Float = 0.5F) {
   public final val x: Float
   public final val y: Float
   public final val scale: Float
   public final val rotation: Float
   public final val tiltX: Float
   public final val tiltY: Float
   public final val lift: Float

   init {
      this.x = x;
      this.y = y;
      this.scale = scale;
      this.rotation = rotation;
      this.tiltX = tiltX;
      this.tiltY = tiltY;
      this.lift = lift;
   }

   public operator fun component1(): Float {
      return this.x;
   }

   public operator fun component2(): Float {
      return this.y;
   }

   public operator fun component3(): Float {
      return this.scale;
   }

   public operator fun component4(): Float {
      return this.rotation;
   }

   public operator fun component5(): Float {
      return this.tiltX;
   }

   public operator fun component6(): Float {
      return this.tiltY;
   }

   public operator fun component7(): Float {
      return this.lift;
   }

   public fun copy(
      x: Float = this.x,
      y: Float = this.y,
      scale: Float = this.scale,
      rotation: Float = this.rotation,
      tiltX: Float = this.tiltX,
      tiltY: Float = this.tiltY,
      lift: Float = this.lift
   ): CardPose {
      return new CardPose(x, y, scale, rotation, tiltX, tiltY, lift);
   }

   public override fun toString(): String {
      return "CardPose(x=${this.x}, y=${this.y}, scale=${this.scale}, rotation=${this.rotation}, tiltX=${this.tiltX}, tiltY=${this.tiltY}, lift=${this.lift})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 ((java.lang.Float.hashCode(this.x) * 31 + java.lang.Float.hashCode(this.y)) * 31 + java.lang.Float.hashCode(this.scale)) * 31
                                    + java.lang.Float.hashCode(this.rotation)
                              )
                              * 31
                           + java.lang.Float.hashCode(this.tiltX)
                     )
                     * 31
                  + java.lang.Float.hashCode(this.tiltY)
            )
            * 31
         + java.lang.Float.hashCode(this.lift);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is CardPose) {
         return false;
      } else {
         val var2: CardPose = other as CardPose;
         if (java.lang.Float.compare(this.x, (other as CardPose).x) != 0) {
            return false;
         } else if (java.lang.Float.compare(this.y, var2.y) != 0) {
            return false;
         } else if (java.lang.Float.compare(this.scale, var2.scale) != 0) {
            return false;
         } else if (java.lang.Float.compare(this.rotation, var2.rotation) != 0) {
            return false;
         } else if (java.lang.Float.compare(this.tiltX, var2.tiltX) != 0) {
            return false;
         } else if (java.lang.Float.compare(this.tiltY, var2.tiltY) != 0) {
            return false;
         } else {
            return java.lang.Float.compare(this.lift, var2.lift) == 0;
         }
      }
   }
}
