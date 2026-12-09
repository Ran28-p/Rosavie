package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class SavedSong(id: String,
   title: String,
   artist: String,
   thumb: String,
   duration: Int? = null,
   artistId: String? = null,
   albumId: String? = null,
   album: String? = null
) {
   public final val id: String
   public final val title: String
   public final val artist: String
   public final val thumb: String
   public final val duration: Int?
   public final val artistId: String?
   public final val albumId: String?
   public final val album: String?

   init {
      this.id = id;
      this.title = title;
      this.artist = artist;
      this.thumb = thumb;
      this.duration = duration;
      this.artistId = artistId;
      this.albumId = albumId;
      this.album = album;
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

   public operator fun component4(): String {
      return this.thumb;
   }

   public operator fun component5(): Int? {
      return this.duration;
   }

   public operator fun component6(): String? {
      return this.artistId;
   }

   public operator fun component7(): String? {
      return this.albumId;
   }

   public operator fun component8(): String? {
      return this.album;
   }

   public fun copy(
      id: String = this.id,
      title: String = this.title,
      artist: String = this.artist,
      thumb: String = this.thumb,
      duration: Int? = this.duration,
      artistId: String? = this.artistId,
      albumId: String? = this.albumId,
      album: String? = this.album
   ): SavedSong {
      return new SavedSong(id, title, artist, thumb, duration, artistId, albumId, album);
   }

   public override fun toString(): String {
      return "SavedSong(id=${this.id}, title=${this.title}, artist=${this.artist}, thumb=${this.thumb}, duration=${this.duration}, artistId=${this.artistId}, albumId=${this.albumId}, album=${this.album})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (
                                 (((this.id.hashCode() * 31 + this.title.hashCode()) * 31 + this.artist.hashCode()) * 31 + this.thumb.hashCode()) * 31
                                    + (if (this.duration == null) 0 else this.duration.hashCode())
                              )
                              * 31
                           + (if (this.artistId == null) 0 else this.artistId.hashCode())
                     )
                     * 31
                  + (if (this.albumId == null) 0 else this.albumId.hashCode())
            )
            * 31
         + (if (this.album == null) 0 else this.album.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is SavedSong) {
         return false;
      } else {
         val var2: SavedSong = other as SavedSong;
         if (!(this.id == (other as SavedSong).id)) {
            return false;
         } else if (!(this.title == var2.title)) {
            return false;
         } else if (!(this.artist == var2.artist)) {
            return false;
         } else if (!(this.thumb == var2.thumb)) {
            return false;
         } else if (!(this.duration == var2.duration)) {
            return false;
         } else if (!(this.artistId == var2.artistId)) {
            return false;
         } else if (!(this.albumId == var2.albumId)) {
            return false;
         } else {
            return this.album == var2.album;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<SavedSong> {
         return SavedSong.$serializer.INSTANCE as KSerializer<SavedSong>;
      }
   }
}
