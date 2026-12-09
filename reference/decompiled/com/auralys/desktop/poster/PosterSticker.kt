package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class PosterSticker(id: Int,
   kind: StickerKind,
   x: Float,
   y: Float,
   scale: Float = 1.0F,
   rotation: Float = 0.0F,
   flip: Boolean = false,
   imageKey: String? = null
) {
   public final val id: Int
   public final val kind: StickerKind
   public final val x: Float
   public final val y: Float
   public final val scale: Float
   public final val rotation: Float
   public final val flip: Boolean
   public final val imageKey: String?

   init {
      this.id = id;
      this.kind = kind;
      this.x = x;
      this.y = y;
      this.scale = scale;
      this.rotation = rotation;
      this.flip = flip;
      this.imageKey = imageKey;
   }

   public operator fun component1(): Int {
      return this.id;
   }

   public operator fun component2(): StickerKind {
      return this.kind;
   }

   public operator fun component3(): Float {
      return this.x;
   }

   public operator fun component4(): Float {
      return this.y;
   }

   public operator fun component5(): Float {
      return this.scale;
   }

   public operator fun component6(): Float {
      return this.rotation;
   }

   public operator fun component7(): Boolean {
      return this.flip;
   }

   public operator fun component8(): String? {
      return this.imageKey;
   }

   public fun copy(
      id: Int = this.id,
      kind: StickerKind = this.kind,
      x: Float = this.x,
      y: Float = this.y,
      scale: Float = this.scale,
      rotation: Float = this.rotation,
      flip: Boolean = this.flip,
      imageKey: String? = this.imageKey
   ): PosterSticker {
      return new PosterSticker(id, kind, x, y, scale, rotation, flip, imageKey);
   }

   public override fun toString(): String {
      return "PosterSticker(id=${this.id}, kind=${this.kind}, x=${this.x}, y=${this.y}, scale=${this.scale}, rotation=${this.rotation}, flip=${this.flip}, imageKey=${this.imageKey})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          ((Integer.hashCode(this.id) * 31 + this.kind.hashCode()) * 31 + java.lang.Float.hashCode(this.x)) * 31
                                             + java.lang.Float.hashCode(this.y)
                                       )
                                       * 31
                                    + java.lang.Float.hashCode(this.scale)
                              )
                              * 31
                           + java.lang.Float.hashCode(this.rotation)
                     )
                     * 31
                  + java.lang.Boolean.hashCode(this.flip)
            )
            * 31
         + (if (this.imageKey == null) 0 else this.imageKey.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is PosterSticker) {
         return false;
      } else {
         val var2: PosterSticker = other as PosterSticker;
         if (this.id != (other as PosterSticker).id) {
            return false;
         } else if (this.kind != var2.kind) {
            return false;
         } else if (java.lang.Float.compare(this.x, var2.x) != 0) {
            return false;
         } else if (java.lang.Float.compare(this.y, var2.y) != 0) {
            return false;
         } else if (java.lang.Float.compare(this.scale, var2.scale) != 0) {
            return false;
         } else if (java.lang.Float.compare(this.rotation, var2.rotation) != 0) {
            return false;
         } else if (this.flip != var2.flip) {
            return false;
         } else {
            return this.imageKey == var2.imageKey;
         }
      }
   }
}
