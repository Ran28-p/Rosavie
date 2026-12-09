package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class TrayState(hasSong: Boolean, playing: Boolean, title: String?, artist: String?, islandAvailable: Boolean, islandOn: Boolean) {
   public final val hasSong: Boolean
   public final val playing: Boolean
   public final val title: String?
   public final val artist: String?
   public final val islandAvailable: Boolean
   public final val islandOn: Boolean

   init {
      this.hasSong = hasSong;
      this.playing = playing;
      this.title = title;
      this.artist = artist;
      this.islandAvailable = islandAvailable;
      this.islandOn = islandOn;
   }

   public operator fun component1(): Boolean {
      return this.hasSong;
   }

   public operator fun component2(): Boolean {
      return this.playing;
   }

   public operator fun component3(): String? {
      return this.title;
   }

   public operator fun component4(): String? {
      return this.artist;
   }

   public operator fun component5(): Boolean {
      return this.islandAvailable;
   }

   public operator fun component6(): Boolean {
      return this.islandOn;
   }

   public fun copy(
      hasSong: Boolean = this.hasSong,
      playing: Boolean = this.playing,
      title: String? = this.title,
      artist: String? = this.artist,
      islandAvailable: Boolean = this.islandAvailable,
      islandOn: Boolean = this.islandOn
   ): TrayState {
      return new TrayState(hasSong, playing, title, artist, islandAvailable, islandOn);
   }

   public override fun toString(): String {
      return "TrayState(hasSong=${this.hasSong}, playing=${this.playing}, title=${this.title}, artist=${this.artist}, islandAvailable=${this.islandAvailable}, islandOn=${this.islandOn})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (java.lang.Boolean.hashCode(this.hasSong) * 31 + java.lang.Boolean.hashCode(this.playing)) * 31
                                    + (if (this.title == null) 0 else this.title.hashCode())
                              )
                              * 31
                           + (if (this.artist == null) 0 else this.artist.hashCode())
                     )
                     * 31
                  + java.lang.Boolean.hashCode(this.islandAvailable)
            )
            * 31
         + java.lang.Boolean.hashCode(this.islandOn);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is TrayState) {
         return false;
      } else {
         val var2: TrayState = other as TrayState;
         if (this.hasSong != (other as TrayState).hasSong) {
            return false;
         } else if (this.playing != var2.playing) {
            return false;
         } else if (!(this.title == var2.title)) {
            return false;
         } else if (!(this.artist == var2.artist)) {
            return false;
         } else if (this.islandAvailable != var2.islandAvailable) {
            return false;
         } else {
            return this.islandOn == var2.islandOn;
         }
      }
   }
}
