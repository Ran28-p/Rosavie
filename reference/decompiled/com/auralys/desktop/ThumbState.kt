package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class ThumbState(enabled: Boolean, hasSong: Boolean, playing: Boolean, liked: Boolean) {
   public final val enabled: Boolean
   public final val hasSong: Boolean
   public final val playing: Boolean
   public final val liked: Boolean

   init {
      this.enabled = enabled;
      this.hasSong = hasSong;
      this.playing = playing;
      this.liked = liked;
   }

   public operator fun component1(): Boolean {
      return this.enabled;
   }

   public operator fun component2(): Boolean {
      return this.hasSong;
   }

   public operator fun component3(): Boolean {
      return this.playing;
   }

   public operator fun component4(): Boolean {
      return this.liked;
   }

   public fun copy(enabled: Boolean = this.enabled, hasSong: Boolean = this.hasSong, playing: Boolean = this.playing, liked: Boolean = this.liked): ThumbState {
      return new ThumbState(enabled, hasSong, playing, liked);
   }

   public override fun toString(): String {
      return "ThumbState(enabled=${this.enabled}, hasSong=${this.hasSong}, playing=${this.playing}, liked=${this.liked})";
   }

   public override fun hashCode(): Int {
      return ((java.lang.Boolean.hashCode(this.enabled) * 31 + java.lang.Boolean.hashCode(this.hasSong)) * 31 + java.lang.Boolean.hashCode(this.playing)) * 31
         + java.lang.Boolean.hashCode(this.liked);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is ThumbState) {
         return false;
      } else {
         val var2: ThumbState = other as ThumbState;
         if (this.enabled != (other as ThumbState).enabled) {
            return false;
         } else if (this.hasSong != var2.hasSong) {
            return false;
         } else if (this.playing != var2.playing) {
            return false;
         } else {
            return this.liked == var2.liked;
         }
      }
   }
}
