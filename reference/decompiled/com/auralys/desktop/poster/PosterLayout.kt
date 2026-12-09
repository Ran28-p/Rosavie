package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class PosterLayout(label: String) {
   ORBIT("Orbit"),
   TUMPUK("Tumpuk"),
   DERET("Deret"),
   KOLOM("Kolom")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<PosterLayout> {
      return $ENTRIES;
   }
}
