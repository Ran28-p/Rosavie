
package com.auralys.desktop

import java.io.File
import java.util.Arrays
import kotlin.jvm.internal.SourceDebugExtension

public fun decodeCheck(folder: String?, showHoles: Boolean = false) {
   val dir: File = if (folder != null) new File(folder) else StreamCache.INSTANCE.getDir();
   var var53: java.util.List;
   if (dir.isFile()) {
      var53 = CollectionsKt.listOf(dir);
   } else {
      val var54: Array<File> = dir.listFiles(DevDecodeCheckKt::decodeCheck$lambda$1);
      var53 = if (var54 != null) ArraysKt.sortedWith(var54, new DevDecodeCheckKt$decodeCheck$$inlined$sortedBy$1()) else null;
      if (var53 == null) {
         var53 = CollectionsKt.emptyList();
      }
   }

   if (var53.isEmpty()) {
      System.out.println("no .m4a files in $dir");
      System.exit(1);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else {
      val var31: Array<Any> = new Object[]{"song", "KB", "secs", "rate", "blocks", "audioS", "skipped", "holes", "peak", ">0.8%", "x-realtime  config"};
      val var55: java.lang.String = java.lang.String.format("%-13s %6s %6s %6s %7s %7s %7s %6s %7s %6s %s", Arrays.copyOf(var31, var31.length));
      System.out.println((Object)var55);
      var var30: Int = 0;

      val files: java.util.List;
      for (File f : files) {
         var frames: Any;
         try {
            frames = Result.constructor-impl(new Mp4Source(var34));
         } catch (var28: java.lang.Throwable) {
            frames = Result.constructor-impl(ResultKt.createFailure(var28));
         }

         val var56: java.lang.Throwable = Result.exceptionOrNull-impl(frames);
         if (var56 == null) {
            var53 = (java.util.List)frames;
         } else {
            val var15: Array<Any> = new Object[]{FilesKt.getNameWithoutExtension(var34), var56};
            val var58: java.lang.String = java.lang.String.format("%-13s could not be opened: %s", Arrays.copyOf(var15, var15.length));
            System.out.println((Object)var58);
            var30++;
            var53 = null;
         }

         val var59: Mp4Source = var53 as Mp4Source;
         if (var53 as Mp4Source != null) {
            val source: Mp4Source = var59;
            var blocks: Int = 0;
            var var36: Long = 0L;
            var var37: Float = 0.0F;
            var var39: Long = 0L;
            val holes: Int = 0;
            val recent: ArrayDeque = new ArrayDeque();

            while (true) {
               val var60: PcmBlock = source.next();
               if (var60 == null) {
                  val var40: Double = (System.nanoTime() - System.nanoTime()) / 1.0E9;
                  val audioSeconds: Double = (double)var36 / source.getSampleRate();
                  val var43: Double = source.getDurationMs() / 1000.0;
                  val var48: Boolean = source.getSkippedFrames() > 0 || holes > 0 || Math.abs(audioSeconds - var43) > 1.0;
                  if (var48) {
                     var30++;
                  }

                  val var26: Array<Any> = new Object[]{
                     StringsKt.take(FilesKt.getNameWithoutExtension(var34), 13),
                     var34.length() / (long)1024,
                     var43,
                     source.getSampleRate(),
                     blocks,
                     audioSeconds,
                     source.getSkippedFrames(),
                     holes,
                     var37,
                     (double)var39 * 100.0 / (double)RangesKt.coerceAtLeast(var36, 1L),
                     audioSeconds / var40,
                     source.getConfigHex(),
                     if (var48) "   <-- CHECK" else ""
                  };
                  val var62: java.lang.String = java.lang.String.format(
                     "%-13s %6d %6.1f %6d %7d %7.1f %7d %6d %7.3f %6.2f %-8.1f %s%s", Arrays.copyOf(var26, var26.length)
                  );
                  System.out.println((Object)var62);
                  source.close();
                  break;
               }

               val seconds: PcmBlock = var60;
               blocks++;
               var36 += var60.getFrames();
               var sum: Double = 0.0;
               var rms: Int = 0;

               for (int expectedSeconds = var60.getFrames(); i < expectedSeconds; i++) {
                  val m: Float = Math.max(Math.abs(seconds.getLeft()[rms]), Math.abs(seconds.getRight()[rms]));
                  if (m > var37) {
                     var37 = m;
                  }

                  if (m > 0.8F) {
                     var39++;
                  }

                  sum += seconds.getLeft()[rms] * seconds.getLeft()[rms] + seconds.getRight()[rms] * seconds.getRight()[rms];
               }

               val var41: Float = (float)Math.sqrt(sum / (2.0 * (double)seconds.getFrames()));
               if (recent.size() >= 8) {
                  val var42: Float = (float)CollectionsKt.averageOfFloat(recent as java.lang.Iterable);
                  if (var42 > 0.03F && var41 < 2.0E-4F) {
                     if (showHoles && ++holes <= 25) {
                        var var44: Int = 0;
                        var ix: Int = 0;

                        for (int var49 = b.getFrames(); ix < var49; ix++) {
                           if (seconds.getLeft()[ix] == 0.0F && seconds.getRight()[ix] == 0.0F) {
                              var44++;
                           }
                        }

                        val var50: Array<Any> = new Object[]{(double)var36 / (double)source.getSampleRate(), blocks, var41, var42, var44, seconds.getFrames()};
                        val var61: java.lang.String = java.lang.String.format(
                           "   hole at %.2fs block %d: rms %.4f (previous eight %.3f), %d of %d samples exactly zero", Arrays.copyOf(var50, var50.length)
                        );
                        System.out.println((Object)var61);
                     }
                  }

                  recent.removeFirst();
               }

               recent.addLast(var41);
            }
         }
      }

      System.out.println(if (var30 == 0) "DECODE OK: ${var53.size()} songs, nothing skipped, no holes" else "$var30 of ${var53.size()} songs need a look");
      System.exit(if (var30 == 0) 0 else 2);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}

@JvmSynthetic
fun `decodeCheck$default`(var0: java.lang.String, var1: Boolean, var2: Int, var3: Any) {
   if ((var2 and 2) != 0) {
      var1 = false;
   }

   decodeCheck(var0, var1);
}

fun `decodeCheck$lambda$1`(f: File): Boolean {
   val var10000: java.lang.String = f.getName();
   return StringsKt.endsWith$default(var10000, ".m4a", false, 2, null) && f.length() > 300000L;
}
