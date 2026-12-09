package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class IslandFacts(hasSong: Boolean = false,
   playing: Boolean = false,
   appActive: Boolean = false,
   fullscreen: Boolean = false,
   failed: Boolean = false
) {
   public final val hasSong: Boolean
   public final val playing: Boolean
   public final val appActive: Boolean
   public final val fullscreen: Boolean
   public final val failed: Boolean

   init {
      this.hasSong = hasSong;
      this.playing = playing;
      this.appActive = appActive;
      this.fullscreen = fullscreen;
      this.failed = failed;
   }

   public operator fun component1(): Boolean {
      return this.hasSong;
   }

   public operator fun component2(): Boolean {
      return this.playing;
   }

   public operator fun component3(): Boolean {
      return this.appActive;
   }

   public operator fun component4(): Boolean {
      return this.fullscreen;
   }

   public operator fun component5(): Boolean {
      return this.failed;
   }

   public fun copy(
      hasSong: Boolean = this.hasSong,
      playing: Boolean = this.playing,
      appActive: Boolean = this.appActive,
      fullscreen: Boolean = this.fullscreen,
      failed: Boolean = this.failed
   ): IslandFacts {
      return new IslandFacts(hasSong, playing, appActive, fullscreen, failed);
   }

   public override fun toString(): String {
      return "IslandFacts(hasSong=${this.hasSong}, playing=${this.playing}, appActive=${this.appActive}, fullscreen=${this.fullscreen}, failed=${this.failed})";
   }

   public override fun hashCode(): Int {
      return (
               ((java.lang.Boolean.hashCode(this.hasSong) * 31 + java.lang.Boolean.hashCode(this.playing)) * 31 + java.lang.Boolean.hashCode(this.appActive))
                     * 31
                  + java.lang.Boolean.hashCode(this.fullscreen)
            )
            * 31
         + java.lang.Boolean.hashCode(this.failed);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is IslandFacts) {
         return false;
      } else {
         val var2: IslandFacts = other as IslandFacts;
         if (this.hasSong != (other as IslandFacts).hasSong) {
            return false;
         } else if (this.playing != var2.playing) {
            return false;
         } else if (this.appActive != var2.appActive) {
            return false;
         } else if (this.fullscreen != var2.fullscreen) {
            return false;
         } else {
            return this.failed == var2.failed;
         }
      }
   }

   fun IslandFacts() {
      this(false, false, false, false, false, 31, null);
   }
}
