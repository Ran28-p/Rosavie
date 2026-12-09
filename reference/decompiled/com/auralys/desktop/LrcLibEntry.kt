package com.auralys.desktop

import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
private data class LrcLibEntry(trackName: String? = null,
   artistName: String? = null,
   duration: Double? = null,
   instrumental: Boolean? = null,
   syncedLyrics: String? = null,
   plainLyrics: String? = null
) {
   public final val trackName: String?
   public final val artistName: String?
   public final val duration: Double?
   public final val instrumental: Boolean?
   public final val syncedLyrics: String?
   public final val plainLyrics: String?

   init {
      this.trackName = trackName;
      this.artistName = artistName;
      this.duration = duration;
      this.instrumental = instrumental;
      this.syncedLyrics = syncedLyrics;
      this.plainLyrics = plainLyrics;
   }

   public operator fun component1(): String? {
      return this.trackName;
   }

   public operator fun component2(): String? {
      return this.artistName;
   }

   public operator fun component3(): Double? {
      return this.duration;
   }

   public operator fun component4(): Boolean? {
      return this.instrumental;
   }

   public operator fun component5(): String? {
      return this.syncedLyrics;
   }

   public operator fun component6(): String? {
      return this.plainLyrics;
   }

   public fun copy(
      trackName: String? = this.trackName,
      artistName: String? = this.artistName,
      duration: Double? = this.duration,
      instrumental: Boolean? = this.instrumental,
      syncedLyrics: String? = this.syncedLyrics,
      plainLyrics: String? = this.plainLyrics
   ): LrcLibEntry {
      return new LrcLibEntry(trackName, artistName, duration, instrumental, syncedLyrics, plainLyrics);
   }

   public override fun toString(): String {
      return "LrcLibEntry(trackName=${this.trackName}, artistName=${this.artistName}, duration=${this.duration}, instrumental=${this.instrumental}, syncedLyrics=${this.syncedLyrics}, plainLyrics=${this.plainLyrics})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          (if (this.trackName == null) 0 else this.trackName.hashCode()) * 31
                                             + (if (this.artistName == null) 0 else this.artistName.hashCode())
                                       )
                                       * 31
                                    + (if (this.duration == null) 0 else this.duration.hashCode())
                              )
                              * 31
                           + (if (this.instrumental == null) 0 else this.instrumental.hashCode())
                     )
                     * 31
                  + (if (this.syncedLyrics == null) 0 else this.syncedLyrics.hashCode())
            )
            * 31
         + (if (this.plainLyrics == null) 0 else this.plainLyrics.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is LrcLibEntry) {
         return false;
      } else {
         val var2: LrcLibEntry = other as LrcLibEntry;
         if (!(this.trackName == (other as LrcLibEntry).trackName)) {
            return false;
         } else if (!(this.artistName == var2.artistName)) {
            return false;
         } else if (!(this.duration == var2.duration)) {
            return false;
         } else if (!(this.instrumental == var2.instrumental)) {
            return false;
         } else if (!(this.syncedLyrics == var2.syncedLyrics)) {
            return false;
         } else {
            return this.plainLyrics == var2.plainLyrics;
         }
      }
   }

   fun LrcLibEntry() {
      this(null, null, null, null, null, null, 63, null);
   }

   public companion object {
      public fun serializer(): KSerializer<LrcLibEntry> {
         return LrcLibEntry.$serializer.INSTANCE as KSerializer<LrcLibEntry>;
      }
   }
}
