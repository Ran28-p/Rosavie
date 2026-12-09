package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable

@Serializable
@StabilityInferred(parameters = 1)
public data class DownloadEntry(song: SavedSong, file: String, bytes: Long, at: Long = System.currentTimeMillis()) {
   public final val song: SavedSong
   public final val file: String
   public final val bytes: Long
   public final val at: Long

   init {
      this.song = song;
      this.file = file;
      this.bytes = bytes;
      this.at = at;
   }

   public operator fun component1(): SavedSong {
      return this.song;
   }

   public operator fun component2(): String {
      return this.file;
   }

   public operator fun component3(): Long {
      return this.bytes;
   }

   public operator fun component4(): Long {
      return this.at;
   }

   public fun copy(song: SavedSong = this.song, file: String = this.file, bytes: Long = this.bytes, at: Long = this.at): DownloadEntry {
      return new DownloadEntry(song, file, bytes, at);
   }

   public override fun toString(): String {
      return "DownloadEntry(song=${this.song}, file=${this.file}, bytes=${this.bytes}, at=${this.at})";
   }

   public override fun hashCode(): Int {
      return ((this.song.hashCode() * 31 + this.file.hashCode()) * 31 + java.lang.Long.hashCode(this.bytes)) * 31 + java.lang.Long.hashCode(this.at);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is DownloadEntry) {
         return false;
      } else {
         val var2: DownloadEntry = other as DownloadEntry;
         if (!(this.song == (other as DownloadEntry).song)) {
            return false;
         } else if (!(this.file == var2.file)) {
            return false;
         } else if (this.bytes != var2.bytes) {
            return false;
         } else {
            return this.at == var2.at;
         }
      }
   }

   public companion object {
      public fun serializer(): KSerializer<DownloadEntry> {
         return DownloadEntry.$serializer.INSTANCE as KSerializer<DownloadEntry>;
      }
   }
}
