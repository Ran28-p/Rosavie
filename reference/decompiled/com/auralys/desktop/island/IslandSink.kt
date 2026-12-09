package com.auralys.desktop.island

public interface IslandSink {
   public abstract fun prepare(w: Int, h: Int): IslandPixels {
   }

   public abstract fun present(box: BoxPx): Boolean {
   }

   public abstract fun hide() {
   }
}
