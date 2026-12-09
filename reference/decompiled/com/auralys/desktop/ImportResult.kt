package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.SongItem

@StabilityInferred(parameters = 0)
internal data class ImportResult(name: String, songs: List<SongItem>, warning: String? = null) {
   public final val name: String
   public final val songs: List<SongItem>
   public final val warning: String?

   init {
      this.name = name;
      this.songs = songs;
      this.warning = warning;
   }

   public operator fun component1(): String {
      return this.name;
   }

   public operator fun component2(): List<SongItem> {
      return this.songs;
   }

   public operator fun component3(): String? {
      return this.warning;
   }

   public fun copy(name: String = this.name, songs: List<SongItem> = this.songs, warning: String? = this.warning): ImportResult {
      return new ImportResult(name, songs, warning);
   }

   public override fun toString(): String {
      return "ImportResult(name=${this.name}, songs=${this.songs}, warning=${this.warning})";
   }

   public override fun hashCode(): Int {
      return (this.name.hashCode() * 31 + this.songs.hashCode()) * 31 + (if (this.warning == null) 0 else this.warning.hashCode());
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === other) {
         return true;
      } else if (other !is ImportResult) {
         return false;
      } else {
         val var2: ImportResult = other as ImportResult;
         if (!(this.name == (other as ImportResult).name)) {
            return false;
         } else if (!(this.songs == var2.songs)) {
            return false;
         } else {
            return this.warning == var2.warning;
         }
      }
   }
}
