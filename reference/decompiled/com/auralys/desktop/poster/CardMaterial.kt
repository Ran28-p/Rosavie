package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class CardMaterial(label: String) {
   ASAP("Kaca asap"),
   BENING("Kaca bening"),
   SUSU("Kaca susu"),
   GELAP("Gelap")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<CardMaterial> {
      return $ENTRIES;
   }
}
