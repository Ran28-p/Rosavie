package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
internal class SynthSource(sampleRate: Int, frames: Long, left: (Long) -> Float, right: (Long) -> Float = left) : PcmSource {
   public open val sampleRate: Int
   public final val frames: Long
   private final val left: (Long) -> Float
   private final val right: (Long) -> Float
   private final var pos: Long

   public final var closed: Boolean
      internal set

   public open val durationMs: Long
      public open get() {
         return this.frames * 1000 / this.getSampleRate();
      }


   init {
      this.sampleRate = sampleRate;
      this.frames = frames;
      this.left = left;
      this.right = right;
   }

   public override fun next(): PcmBlock? {
      if (this.pos >= this.frames) {
         return null;
      } else {
         val n: Int = (int)Math.min(1024L, this.frames - this.pos);
         var r: Int = 0;

         val var4: FloatArray;
         for (var4 = new float[n]; r < n; r++) {
            var4[r] = (this.left.invoke(this.pos + (long)r) as java.lang.Number).floatValue();
         }

         var var7: Int = 0;

         val var5: FloatArray;
         for (var5 = new float[n]; var7 < n; var7++) {
            var5[var7] = (this.right.invoke(this.pos + (long)var7) as java.lang.Number).floatValue();
         }

         this.pos += n;
         return new PcmBlock(n, var4, var5);
      }
   }

   public override fun seek(ms: Long): Long {
      this.pos = ms * this.getSampleRate() / 1000 / 1024 * 1024;
      return this.pos * 1000 / this.getSampleRate();
   }

   public override fun close() {
      this.closed = true;
   }
}
