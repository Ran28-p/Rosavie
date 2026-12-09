package com.auralys.desktop

import kotlin.enums.EnumEntries

public enum class PaletteGroup(label: String) {
   PAGE("Halaman"),
   ACTION("Aksi"),
   PLAYLIST("Playlist"),
   QUEUE("Antrean"),
   LIKED("Disukai"),
   SEARCH("Cari")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<PaletteGroup> {
      return $ENTRIES;
   }
}
