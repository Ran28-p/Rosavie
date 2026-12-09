
package com.auralys.desktop

import java.io.File
import java.util.Arrays
import kotlin.jvm.internal.SourceDebugExtension

public fun audioTest(path: String) {
   val t0: Long = System.nanoTime();
   val src: Mp4Source = new Mp4Source(new File(path));
   System.out.println("rate=${src.getSampleRate()} durationMs=${src.getDurationMs()}");
   var frames: Long = 0L;
   var sumSq: Double = 0.0;
   var crossings: Long = 0L;
   var peak: Float = 0.0F;
   var prev: Float = 0.0F;

   while (true) {
      val var10000: PcmBlock = src.next();
      if (var10000 == null) {
         val var29: Long = (System.nanoTime() - t0) / 1000000;
         val var30: Double = (double)frames / src.getSampleRate();
         val s2: java.lang.String = "decoded $frames frames = %.1f s in $var29 ms (%.0fx realtime)";
         var at: Array<Any> = new Object[]{var30, var30 * (double)1000 / (double)var29};
         val var40: java.lang.String = java.lang.String.format(s2, Arrays.copyOf(at, at.length));
         System.out.println((Object)var40);
         at = new Object[]{Math.sqrt(sumSq / (double)frames), peak, (double)crossings / (double)frames};
         val var41: java.lang.String = java.lang.String.format(
            "rms=%.4f peak=%.3f zeroCrossRate=%.3f (music is well under 0.2, noise near 0.5)", Arrays.copyOf(at, at.length)
         );
         System.out.println((Object)var41);
         src.close();
         val var34: Mp4Source = new Mp4Source(new File(path));
         val var36: Long = var34.seek(60000L);
         val blk: PcmBlock = var34.next();
         System.out.println("seek(60000) -> $var36 ms, next block frames=${if (blk != null) blk.getFrames() else null}");
         val rv: Reverb = new Reverb(src.getSampleRate());
         var r: Int = 0;

         val t1: FloatArray;
         for (t1 = new float[4096]; r < 4096; r++) {
            t1[r] = if (r == 0) 0.9F else 0.0F;
         }

         val l: FloatArray = t1;
         var var38: Int = 0;

         val var24: FloatArray;
         for (var24 = new float[4096]; var38 < 4096; var38++) {
            var24[var38] = if (var38 == 0) 0.9F else 0.0F;
         }

         val var37: FloatArray = var24;
         val var39: Long = System.nanoTime();
         val var25: Short = 200;

         for (int var26 = 0; var26 < var25; var26++) {
            rv.process(l, var37, 4096, 1.0F);
         }

         System.out.println("reverb: 200 blocks x4096 in ${(System.nanoTime() - var39) / (long)1000000} ms; tail sample=${l[4000]}");
         var34.close();
         return;
      }

      val ms: PcmBlock = var10000;
      var i: Int = 0;

      for (int seconds = var10000.getFrames(); i < seconds; i++) {
         val v: Float = ms.getLeft()[i];
         sumSq += v * v;
         if (v > peak) {
            peak = v;
         }

         if (v >= 0.0F != prev >= 0.0F) {
            crossings++;
         }

         prev = v;
      }

      frames += ms.getFrames();
   }
}
