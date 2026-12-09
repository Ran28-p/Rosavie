package com.auralys.desktop.poster

import kotlin.enums.EnumEntries

public enum class PosterGrade(label: String) {
   ASLI("Asli"),
   HANGAT("Hangat"),
   DINGIN("Dingin"),
   NEON("Neon"),
   FILM("Film")
   public final val label: String

   init {
      this.label = label;
   }

   @JvmStatic
   fun getEntries(): EnumEntries<PosterGrade> {
      return $ENTRIES;
   }
}
