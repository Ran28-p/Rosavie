package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class ShadowSlider(label: String) {
   KEKUATAN("Kekuatan"),
   KABUR("Kabur"),
   JARAK("Jarak")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<ShadowSlider> {
      return $ENTRIES;
   }
}
