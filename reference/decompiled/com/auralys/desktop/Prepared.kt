package com.auralys.desktop

import java.io.File

private class Prepared(file: File, loudness: TrackLoudness) {
   public final val file: File
   public final val loudness: TrackLoudness

   init {
      this.file = file;
      this.loudness = loudness;
   }
}
