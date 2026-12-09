package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class PlayEvent(id: String, title: String, artist: String, thumb: String, at: Long, ms: Long, artistId: String? = null) {
   public final val id: String
   public final val title: String
   public final val artist: String
   public final val thumb: String
   public final val at: Long
   public final val ms: Long
   public final val artistId: String?

   init {
      this.id = id;
      this.title = title;
      this.artist = artist;
      this.thumb = thumb;
      this.at = at;
      this.ms = ms;
      this.artistId = artistId;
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

   public operator fun component5(): Long {
      return this.at;
   }

   public operator fun component6(): Long {
      return this.ms;
   }

   public operator fun component7(): String? {
      return this.artistId;
   }

   public fun copy(
      id: String = this.id,
      title: String = this.title,
      artist: String = this.artist,
      thumb: String = this.thumb,
      at: Long = this.at,
      ms: Long = this.ms,
      artistId: String? = this.artistId
   ): PlayEvent {
      return new PlayEvent(id, title, artist, thumb, at, ms, artistId);
   }

   public override fun toString(): String {
      return "PlayEvent(id=${this.id}, title=${this.title}, artist=${this.artist}, thumb=${this.thumb}, at=${this.at}, ms=${this.ms}, artistId=${this.artistId})";
   }

   public override fun hashCode(): Int {
      return (
               (
                        (((this.id.hashCode() * 31 + this.title.hashCode()) * 31 + this.artist.hashCode()) * 31 + this.thumb.hashCode()) * 31
                           + java.lang.Long.hashCode(this.at)
                     )
                     * 31
                  + java.lang.Long.hashCode(this.ms)
            )
            * 31
         + (if (this.artistId == null) 0 else this.artistId.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is PlayEvent) {
         return false;
      } else {
         val var2: PlayEvent = other as PlayEvent;
         if (!(this.id == (other as PlayEvent).id)) {
            return false;
         } else if (!(this.title == var2.title)) {
            return false;
         } else if (!(this.artist == var2.artist)) {
            return false;
         } else if (!(this.thumb == var2.thumb)) {
            return false;
         } else if (this.at != var2.at) {
            return false;
         } else if (this.ms != var2.ms) {
            return false;
         } else {
            return this.artistId == var2.artistId;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<PlayEvent> {
         return PlayEvent.$serializer.INSTANCE as KSerializer<PlayEvent>;
      }
   }
}
