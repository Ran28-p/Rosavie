package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public class PaletteEntry(title: String, group: PaletteGroup, keywords: String = "", subtitle: String? = null, run: () -> Unit) {
   public final val title: String
   public final val group: PaletteGroup
   public final val keywords: String
   public final val subtitle: String?
   public final val run: () -> Unit

   init {
      this.title = title;
      this.group = group;
      this.keywords = keywords;
      this.subtitle = subtitle;
      this.run = run;
   }
}
