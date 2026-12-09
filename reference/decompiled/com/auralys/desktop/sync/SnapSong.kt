package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class SnapSong(id: String,
   title: String = "",
   artist: String = "",
   artistId: String? = null,
   album: String? = null,
   albumId: String? = null,
   duration: Int? = null,
   thumb: String? = null
) {
   public final val id: String
   public final val title: String
   public final val artist: String
   public final val artistId: String?
   public final val album: String?
   public final val albumId: String?
   public final val duration: Int?
   public final val thumb: String?

   init {
      this.id = id;
      this.title = title;
      this.artist = artist;
      this.artistId = artistId;
      this.album = album;
      this.albumId = albumId;
      this.duration = duration;
      this.thumb = thumb;
   }

   public operator fun component1(): String {
      return this.id;
   }

   public operator fun component2(): String {
      return this.title;
   }

   public operator fun component3(): String {
      return this.artist;
   }

   public operator fun component4(): String? {
      return this.artistId;
   }

   public operator fun component5(): String? {
      return this.album;
   }

   public operator fun component6(): String? {
      return this.albumId;
   }

   public operator fun component7(): Int? {
      return this.duration;
   }

   public operator fun component8(): String? {
      return this.thumb;
   }

   public fun copy(
      id: String = this.id,
      title: String = this.title,
      artist: String = this.artist,
      artistId: String? = this.artistId,
      album: String? = this.album,
      albumId: String? = this.albumId,
      duration: Int? = this.duration,
      thumb: String? = this.thumb
   ): SnapSong {
      return new SnapSong(id, title, artist, artistId, album, albumId, duration, thumb);
   }

   public override fun toString(): String {
      return "SnapSong(id=${this.id}, title=${this.title}, artist=${this.artist}, artistId=${this.artistId}, album=${this.album}, albumId=${this.albumId}, duration=${this.duration}, thumb=${this.thumb})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (
                                          ((this.id.hashCode() * 31 + this.title.hashCode()) * 31 + this.artist.hashCode()) * 31
                                             + (if (this.artistId == null) 0 else this.artistId.hashCode())
                                       )
                                       * 31
                                    + (if (this.album == null) 0 else this.album.hashCode())
                              )
                              * 31
                           + (if (this.albumId == null) 0 else this.albumId.hashCode())
                     )
                     * 31
                  + (if (this.duration == null) 0 else this.duration.hashCode())
            )
            * 31
         + (if (this.thumb == null) 0 else this.thumb.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is SnapSong) {
         return false;
      } else {
         val var2: SnapSong = other as SnapSong;
         if (!(this.id == (other as SnapSong).id)) {
            return false;
         } else if (!(this.title == var2.title)) {
            return false;
         } else if (!(this.artist == var2.artist)) {
            return false;
         } else if (!(this.artistId == var2.artistId)) {
            return false;
         } else if (!(this.album == var2.album)) {
            return false;
         } else if (!(this.albumId == var2.albumId)) {
            return false;
         } else if (!(this.duration == var2.duration)) {
            return false;
         } else {
            return this.thumb == var2.thumb;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<SnapSong> {
         return SnapSong.$serializer.INSTANCE as KSerializer<SnapSong>;
      }
   }
}
