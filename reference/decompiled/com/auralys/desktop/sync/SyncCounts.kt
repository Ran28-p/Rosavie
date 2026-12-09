package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class SyncCounts(newPlaylists: Int = 0,
   playlistsExtended: Int = 0,
   songsAddedToPlaylists: Int = 0,
   newLiked: Int = 0,
   newSaved: Int = 0,
   newEvents: Int = 0,
   newSearches: Int = 0,
   newDays: Int = 0,
   skipped: Int = 0,
   trimmedEvents: Int = 0
) {
   public final val newPlaylists: Int
   public final val playlistsExtended: Int
   public final val songsAddedToPlaylists: Int
   public final val newLiked: Int
   public final val newSaved: Int
   public final val newEvents: Int
   public final val newSearches: Int
   public final val newDays: Int
   public final val skipped: Int
   public final val trimmedEvents: Int

   public final val nothingNew: Boolean
      public final get() {
         return this.newPlaylists == 0
            && this.playlistsExtended == 0
            && this.songsAddedToPlaylists == 0
            && this.newLiked == 0
            && this.newSaved == 0
            && this.newEvents == 0
            && this.newSearches == 0
            && this.newDays == 0;
      }


   init {
      this.newPlaylists = newPlaylists;
      this.playlistsExtended = playlistsExtended;
      this.songsAddedToPlaylists = songsAddedToPlaylists;
      this.newLiked = newLiked;
      this.newSaved = newSaved;
      this.newEvents = newEvents;
      this.newSearches = newSearches;
      this.newDays = newDays;
      this.skipped = skipped;
      this.trimmedEvents = trimmedEvents;
   }

   public operator fun component1(): Int {
      return this.newPlaylists;
   }

   public operator fun component2(): Int {
      return this.playlistsExtended;
   }

   public operator fun component3(): Int {
      return this.songsAddedToPlaylists;
   }

   public operator fun component4(): Int {
      return this.newLiked;
   }

   public operator fun component5(): Int {
      return this.newSaved;
   }

   public operator fun component6(): Int {
      return this.newEvents;
   }

   public operator fun component7(): Int {
      return this.newSearches;
   }

   public operator fun component8(): Int {
      return this.newDays;
   }

   public operator fun component9(): Int {
      return this.skipped;
   }

   public operator fun component10(): Int {
      return this.trimmedEvents;
   }

   public fun copy(
      newPlaylists: Int = this.newPlaylists,
      playlistsExtended: Int = this.playlistsExtended,
      songsAddedToPlaylists: Int = this.songsAddedToPlaylists,
      newLiked: Int = this.newLiked,
      newSaved: Int = this.newSaved,
      newEvents: Int = this.newEvents,
      newSearches: Int = this.newSearches,
      newDays: Int = this.newDays,
      skipped: Int = this.skipped,
      trimmedEvents: Int = this.trimmedEvents
   ): SyncCounts {
      return new SyncCounts(newPlaylists, playlistsExtended, songsAddedToPlaylists, newLiked, newSaved, newEvents, newSearches, newDays, skipped, trimmedEvents);
   }

   public override fun toString(): String {
      return "SyncCounts(newPlaylists=${this.newPlaylists}, playlistsExtended=${this.playlistsExtended}, songsAddedToPlaylists=${this.songsAddedToPlaylists}, newLiked=${this.newLiked}, newSaved=${this.newSaved}, newEvents=${this.newEvents}, newSearches=${this.newSearches}, newDays=${this.newDays}, skipped=${this.skipped}, trimmedEvents=${this.trimmedEvents})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (Integer.hashCode(this.newPlaylists) * 31 + Integer.hashCode(this.playlistsExtended)) * 31
                                                                        + Integer.hashCode(this.songsAddedToPlaylists)
                                                                  )
                                                                  * 31
                                                               + Integer.hashCode(this.newLiked)
                                                         )
                                                         * 31
                                                      + Integer.hashCode(this.newSaved)
                                                )
                                                * 31
                                             + Integer.hashCode(this.newEvents)
                                       )
                                       * 31
                                    + Integer.hashCode(this.newSearches)
                              )
                              * 31
                           + Integer.hashCode(this.newDays)
                     )
                     * 31
                  + Integer.hashCode(this.skipped)
            )
            * 31
         + Integer.hashCode(this.trimmedEvents);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is SyncCounts) {
         return false;
      } else {
         val var2: SyncCounts = other as SyncCounts;
         if (this.newPlaylists != (other as SyncCounts).newPlaylists) {
            return false;
         } else if (this.playlistsExtended != var2.playlistsExtended) {
            return false;
         } else if (this.songsAddedToPlaylists != var2.songsAddedToPlaylists) {
            return false;
         } else if (this.newLiked != var2.newLiked) {
            return false;
         } else if (this.newSaved != var2.newSaved) {
            return false;
         } else if (this.newEvents != var2.newEvents) {
            return false;
         } else if (this.newSearches != var2.newSearches) {
            return false;
         } else if (this.newDays != var2.newDays) {
            return false;
         } else if (this.skipped != var2.skipped) {
            return false;
         } else {
            return this.trimmedEvents == var2.trimmedEvents;
         }
      }
   }

   fun SyncCounts() {
      this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, null);
   }
}
