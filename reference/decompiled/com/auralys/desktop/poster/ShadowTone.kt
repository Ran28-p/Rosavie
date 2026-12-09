package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class ShadowTone(label: String) {
   NETRAL("Netral"),
   HANGAT("Hangat"),
   SAMPUL("Warna sampul")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<ShadowTone> {
      return $ENTRIES;
   }
}
