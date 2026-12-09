package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class FxSlider(label: String) {
   LEAK("Cahaya bocor"),
   STREAK("Kilau lensa"),
   SPARKLE("Bintang"),
   BLOOM("Pendar"),
   GRAIN("Butiran film"),
   RIM("Tepi kartu")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<FxSlider> {
      return $ENTRIES;
   }
}
