
package com.auralys.desktop

import java.io.File
import java.util.ArrayList
import java.util.Arrays
import kotlin.jvm.internal.SourceDebugExtension
import net.sourceforge.jaad.aac.Decoder
import net.sourceforge.jaad.aac.SampleBuffer

private final val frameFlags: Int
   private final get() {
      return `$this$frameFlags`.getFrameFlags();
   }


public fun decodeCompare(songPath: String, refPath: String) {
   val demux: Mp4Demux = Mp4Demux.Companion.open(new File(songPath));
   val decoder: Decoder = new Decoder(demux.getConfig());
   val blocks: SampleBuffer = new SampleBuffer();
   blocks.setBigEndian(false);
   val buffer: SampleBuffer = blocks;
   val var44: ArrayList = new ArrayList();
   val flags: ArrayList = new ArrayList();

   while (true) {
      var var10000: ByteArray = demux.readFrame();
      if (var10000 == null) {
         val var47: java.lang.Iterable = var44;
         var at: Int = 0;

         for (Object var53 : var47) {
            at += (var53 as FloatArray).length;
         }

         val var46: Int = at / 2;
         val var48: FloatArray = new float[at / 2 * 2];
         at = 0;
         val var104: java.util.Iterator = var44.iterator();
         val var51: java.util.Iterator = var104;

         while (var51.hasNext()) {
            var10000 = (byte[])var51.next();
            val var54: FloatArray = var10000 as FloatArray;
            System.arraycopy(var10000 as FloatArray, 0, var48, at, (var10000 as FloatArray).length);
            at += var54.length;
         }

         val var52: ByteArray = FilesKt.readBytes(new File(refPath));
         var var55: Int = 0;
         var var57: Int = var52.length;
         if (var52.length > 44 && new java.lang.String(var52, 0, 4, Charsets.ISO_8859_1) == "RIFF") {
            var var58: Int = 12;

            while (p + 8 <= fileBytes.length) {
               val ref: java.lang.String = new java.lang.String(var52, var58, 4, Charsets.ISO_8859_1);
               val probeStart: Int = var52[var58 + 4] and 255 or (var52[var58 + 5] and 255) shl 8 or (var52[var58 + 6] and 255) shl 16 or (
                  var52[var58 + 7] and 255
               ) shl 24;
               if (ref == "data") {
                  var55 = var58 + 8;
                  var57 = if (probeStart > 0 && var58 + 8 + probeStart <= var52.length) probeStart else var52.length - (var58 + 8);
                  break;
               }

               var58 += 8 + probeStart + (probeStart and 1);
            }
         }

         val var59: Int = var57 / 4;
         var var61: Int = 0;
         var bestOffset: Int = var59 * 2;

         val bestError: FloatArray;
         for (bestError = new float[refFrames * 2]; probeStart < bestOffset; probeStart++) {
            bestError[var61] = (short)(var52[var55 + 2 * var61] and 255 or var52[var55 + 2 * var61 + 1] shl 8) / 32768.0F;
         }

         val var60: FloatArray = bestError;
         System.out.println("decoded $var46 frames of ours, $var59 of the reference");
         var61 = RangesKt.coerceAtLeast(var46 / 3, 8192);
         bestOffset = 0;
         var var64: Double = java.lang.Double.MAX_VALUE;

         for (int offset = -4096; offset < 4097; offset++) {
            var sig: Double = 0.0;
            var own: Boolean = true;

            for (int i = 0; i < 4096; i++) {
               val offCount: Int = var61 + count;
               val worst: Int = var61 + count + names;
               if (var61 + count + names < 0 || var61 + count + names >= var59) {
                  own = false;
                  break;
               }

               sig += (var48[2 * offCount] - var60[2 * worst]) * (var48[2 * offCount] - var60[2 * worst]);
            }

            if (own && sig < var64) {
               var64 = sig;
               bestOffset = names;
            }
         }

         System.out.println("best alignment: reference index = ours $bestOffset (error energy $var64 over a 4096-frame probe)");
         val var65: Array<java.lang.String> = new java.lang.String[]{
            "plain", "TNS", "noise (PNS)", "TNS + PNS", "short windows", "short + TNS", "short + PNS", "short + TNS + PNS"
         };
         val var67: DoubleArray = new double[8];
         val err: DoubleArray = new double[8];
         val var68: DoubleArray = new double[8];
         val var69: IntArray = new int[8];
         val var70: IntArray = new int[8];
         val var71: ArrayList = new ArrayList();
         val var72: Int = Math.min(var44.size(), (var59 - bestOffset) / 1024 - 1);

         for (int blk = 8; blk < usable; blk++) {
            if ((var44.get(totalSig) as FloatArray).length == 2048) {
               var s: Double = 0.0;
               var e: Double = 0.0;
               var `$i$f$forEach`: Double = 0.0;

               for (int i = 0; i < 1024; i++) {
                  val it: Int = totalSig * 1024 + `element$iv`;
                  val var36: Int = totalSig * 1024 + `element$iv` + bestOffset;
                  if (totalSig * 1024 + `element$iv` + bestOffset >= 0 && totalSig * 1024 + `element$iv` + bestOffset < var59) {
                     for (int c = 0; c < 2; c++) {
                        val d: Double = (double)var48[2 * it + `element$iv$iv`] - var60[2 * var36 + `element$iv$iv`];
                        s += (double)var60[2 * var36 + `element$iv$iv`] * var60[2 * var36 + `element$iv$iv`];
                        e += d * d;
                        `$i$f$forEach` += (double)var48[2 * it + `element$iv$iv`] * var48[2 * it + `element$iv$iv`];
                     }
                  }
               }

               val var106: Int = (flags.get(totalSig) as java.lang.Number).intValue();
               val var10001: Any = flags.get(totalSig - 1);
               val var89: Int = var106 or (var10001 as java.lang.Number).intValue();
               var67[var89] += s;
               err[var89] += e;
               var68[var89] += `$i$f$forEach`;
               val var92: Int = var69[var89]++;
               if ((if (s > 1.0E-6) 10 * Math.log10(s / RangesKt.coerceAtLeast(e, 1.0E-30)) else 99.0) < 30.0) {
                  val var101: Int = var70[var89]++;
               }

               var71.add(new Worst(totalSig, var89, e, s));
            }
         }

         var var73: Double = 0.0;
         var totalErr: Double = 0.0;
         var var81: Array<Any> = new Object[]{"frames of kind", "blocks", "SNR (dB)", "below 30 dB", "level ours/ref"};
         val var107: java.lang.String = java.lang.String.format("%-18s %7s %9s %10s %12s", Arrays.copyOf(var81, var81.length));
         System.out.println((Object)var107);

         for (int k = 0; k < 8; k++) {
            if (var69[var75] != 0) {
               var73 += var67[var75];
               totalErr += err[var75];
               val `$this$filterTo$iv$iv`: Array<Any> = new Object[]{
                  var65[var75],
                  var69[var75],
                  (double)10 * Math.log10(var67[var75] / RangesKt.coerceAtLeast(err[var75], 1.0E-30)),
                  var70[var75],
                  (double)10 * Math.log10(var68[var75] / RangesKt.coerceAtLeast(var67[var75], 1.0E-30))
               };
               val var108: java.lang.String = java.lang.String.format(
                  "%-18s %7d %9.1f %10d %10.2f dB", Arrays.copyOf(`$this$filterTo$iv$iv`, `$this$filterTo$iv$iv`.length)
               );
               System.out.println((Object)var108);
            }
         }

         var81 = new Object[]{(double)10 * Math.log10(var73 / RangesKt.coerceAtLeast(totalErr, 1.0E-30))};
         val var109: java.lang.String = java.lang.String.format("overall signal-to-error ratio: %.1f dB", Arrays.copyOf(var81, var81.length));
         System.out.println((Object)var109);
         val var78: java.lang.Iterable = var71;
         val var90: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            if ((var98 as Worst).getSig() > 1.0E-6) {
               var90.add(var98);
            }
         }

         for (Object element$iv : $this$filter$iv) {
            val var103: Array<Any> = new Object[]{
               (var91 as Worst).getBlock(),
               (double)(var91 as Worst).getBlock() * 1024.0 / (double)'걄',
               var65[(var91 as Worst).getKind()],
               (double)10 * Math.log10((var91 as Worst).getSig() / RangesKt.coerceAtLeast((var91 as Worst).getErr(), 1.0E-30))
            };
            val var110: java.lang.String = java.lang.String.format("   block %5d (%6.2fs, %s): %.1f dB", Arrays.copyOf(var103, var103.length));
            System.out.println((Object)var110);
         }

         System.exit(if (ArraysKt.sum(var70) == 0) 0 else 2);
         throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
      }

      decoder.decodeFrame(var10000, buffer);
      val mine: ByteArray = buffer.getData();
      var fileBytes: Int = 0;
      val dataStart: Int = mine.length / 2;

      val dataLength: FloatArray;
      for (dataLength = new float[bytes.length / 2]; fileBytes < dataStart; fileBytes++) {
         dataLength[fileBytes] = (short)(mine[2 * fileBytes] and 255 or mine[2 * fileBytes + 1] shl 8) / 32768.0F;
      }

      var44.add(dataLength);
      flags.add(decoder.getFrameFlags());
   }
}
