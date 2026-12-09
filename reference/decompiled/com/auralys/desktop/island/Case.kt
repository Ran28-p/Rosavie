package com.auralys.desktop.island

private class Case(label: String, style: IslandStyle, open: Boolean, lyrics: Boolean) {
   public final val label: String
   public final val style: IslandStyle
   public final val open: Boolean
   public final val lyrics: Boolean

   init {
      this.label = label;
      this.style = style;
      this.open = open;
      this.lyrics = lyrics;
   }
}
