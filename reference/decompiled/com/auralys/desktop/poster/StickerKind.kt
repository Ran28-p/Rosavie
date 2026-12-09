package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class StickerKind(label: String) {
   BURUNG("Burung"),
   KILAU("Kilau"),
   CUSTOM("Stiker saya")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<StickerKind> {
      return $ENTRIES;
   }
}
