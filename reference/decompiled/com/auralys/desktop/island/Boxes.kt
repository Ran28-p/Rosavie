package com.auralys.desktop.island

private class Boxes(compact: BoxPx?, music: BoxPx?, lyrics: BoxPx?, changes: Long) {
   public final val compact: BoxPx?
   public final val music: BoxPx?
   public final val lyrics: BoxPx?
   public final val changes: Long

   init {
      this.compact = compact;
      this.music = music;
      this.lyrics = lyrics;
      this.changes = changes;
   }
}
