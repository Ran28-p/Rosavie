package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public data class ShelfProfile(total: Int, songs: Int, videos: Int, albums: Int, playlists: Int, artists: Int, others: Int) {
   public final val total: Int
   public final val songs: Int
   public final val videos: Int
   public final val albums: Int
   public final val playlists: Int
   public final val artists: Int
   public final val others: Int

   init {
      this.total = total;
      this.songs = songs;
      this.videos = videos;
      this.albums = albums;
      this.playlists = playlists;
      this.artists = artists;
      this.others = others;
   }

   public operator fun component1(): Int {
      return this.total;
   }

   public operator fun component2(): Int {
      return this.songs;
   }

   public operator fun component3(): Int {
      return this.videos;
   }

   public operator fun component4(): Int {
      return this.albums;
   }

   public operator fun component5(): Int {
      return this.playlists;
   }

   public operator fun component6(): Int {
      return this.artists;
   }

   public operator fun component7(): Int {
      return this.others;
   }

   public fun copy(
      total: Int = this.total,
      songs: Int = this.songs,
      videos: Int = this.videos,
      albums: Int = this.albums,
      playlists: Int = this.playlists,
      artists: Int = this.artists,
      others: Int = this.others
   ): ShelfProfile {
      return new ShelfProfile(total, songs, videos, albums, playlists, artists, others);
   }

   public override fun toString(): String {
      return "ShelfProfile(total=${this.total}, songs=${this.songs}, videos=${this.videos}, albums=${this.albums}, playlists=${this.playlists}, artists=${this.artists}, others=${this.others})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 ((Integer.hashCode(this.total) * 31 + Integer.hashCode(this.songs)) * 31 + Integer.hashCode(this.videos)) * 31
                                    + Integer.hashCode(this.albums)
                              )
                              * 31
                           + Integer.hashCode(this.playlists)
                     )
                     * 31
                  + Integer.hashCode(this.artists)
            )
            * 31
         + Integer.hashCode(this.others);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is ShelfProfile) {
         return false;
      } else {
         val var2: ShelfProfile = other as ShelfProfile;
         if (this.total != (other as ShelfProfile).total) {
            return false;
         } else if (this.songs != var2.songs) {
            return false;
         } else if (this.videos != var2.videos) {
            return false;
         } else if (this.albums != var2.albums) {
            return false;
         } else if (this.playlists != var2.playlists) {
            return false;
         } else if (this.artists != var2.artists) {
            return false;
         } else {
            return this.others == var2.others;
         }
      }
   }
}
