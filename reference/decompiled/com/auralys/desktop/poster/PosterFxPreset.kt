package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class PosterFxPreset(label: String) {
   SINEMA("Sinema"),
   FILM("Film lawas"),
   BERSIH("Bersih")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<PosterFxPreset> {
      return $ENTRIES;
   }
}
