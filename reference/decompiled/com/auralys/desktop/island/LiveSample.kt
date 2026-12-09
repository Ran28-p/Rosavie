package com.auralys.desktop.island

private class LiveSample(atMs: Long, visible: Boolean, w: Int, h: Int, centerAlpha: Int, colored: Int, light: Int, frames: Long, pushes: Long, skipped: Long) {
   public final val atMs: Long
   public final val visible: Boolean
   public final val w: Int
   public final val h: Int
   public final val centerAlpha: Int
   public final val colored: Int
   public final val light: Int
   public final val frames: Long
   public final val pushes: Long
   public final val skipped: Long

   init {
      this.atMs = atMs;
      this.visible = visible;
      this.w = w;
      this.h = h;
      this.centerAlpha = centerAlpha;
      this.colored = colored;
      this.light = light;
      this.frames = frames;
      this.pushes = pushes;
      this.skipped = skipped;
   }
}
