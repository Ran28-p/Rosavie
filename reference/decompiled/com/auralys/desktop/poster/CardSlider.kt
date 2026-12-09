package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class CardSlider(label: String) {
   PERSPEKTIF("Perspektif"),
   KETEBALAN("Ketebalan"),
   KACA_BURAM("Kaca buram"),
   KEKERUHAN("Kekeruhan"),
   SUDUT("Sudut"),
   PANTULAN("Pantulan"),
   KEDALAMAN("Kedalaman bidang")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<CardSlider> {
      return $ENTRIES;
   }
}
