package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File

@StabilityInferred(parameters = 0)
public class Cached(file: File, loudnessDb: Double, loudness: TrackLoudness = TrackLoudness.Companion.getUNKNOWN()) {
   public final val file: File
   public final val loudnessDb: Double
   public final val loudness: TrackLoudness

   init {
      this.file = file;
      this.loudnessDb = loudnessDb;
      this.loudness = loudness;
   }
}
