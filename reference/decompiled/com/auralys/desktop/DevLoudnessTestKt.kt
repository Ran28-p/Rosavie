
package com.auralys.desktop

import java.io.File
import java.util.ArrayList
import java.util.Arrays
import java.util.NoSuchElementException
import java.util.Random
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope

private const val RATE: Int = 48000

public fun loudnessTest(net: Boolean) {
   System.setProperty("auralys.data", new File(System.getProperty("java.io.tmpdir"), "auralys-loudtest-${System.nanoTime()}").getPath());
   System.out.println("=== Auralys loudness test (rule: gain = clamp(target - measured, -15..+6 dB), limiter: 5 ms look-ahead, ceiling -0.5 dBFS) ===");
   val c: SoundChecks = new SoundChecks();
   ruleChecks(c);
   engineChecks(c);
   songChainChecks(c);
   simulationChecks(c);
   passThroughChecks(c);
   if (net) {
      netProbe();
   }

   System.out
      .println(if (c.getFails() == 0) "LOUDNESS TEST PASS (${c.getTotal()} checks)" else "LOUDNESS TEST FAIL (${c.getFails()} of ${c.getTotal()} checks)");
   System.exit(if (c.getFails() == 0) 0 else 1);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

private fun ruleChecks(c: SoundChecks) {
   var def: Double;
   var var10000: SoundChecks;
   var var10001: java.lang.String;
   var var10002: Boolean;
   label329: {
      def = LoudnessLevel.Companion.getDEFAULT().getTargetLufs();
      var10000 = c;
      var10001 = "default level is the loudest (-7)";
      if (LoudnessLevel.Companion.getDEFAULT() === LoudnessLevel.AGGRESSIVE && def == -7.0) {
         val bad: java.lang.Iterable = LoudnessLevel.getEntries() as java.lang.Iterable;
         var var98: Boolean;
         if (bad is java.util.Collection && (bad as java.util.Collection).isEmpty()) {
            var98 = true;
         } else {
            label360: {
               for (Object element$iv : bad) {
                  if (!((`$this$all$iv` as LoudnessLevel).getTargetLufs() <= def)) {
                     var98 = false;
                     break label360;
                  }
               }

               var98 = true;
            }
         }

         var10000 = c;
         var10001 = "default level is the loudest (-7)";
         if (var98) {
            var10002 = true;
            break label329;
         }
      }

      var10002 = false;
   }

   SoundChecks.check$default(var10000, var10001, var10002, null, 4, null);
   SoundChecks.check$default(
      c,
      "level names",
      LoudnessLevel.Companion.parse("LOUD") === LoudnessLevel.LOUD
         && LoudnessLevel.Companion.parse("") === LoudnessLevel.Companion.getDEFAULT()
         && LoudnessLevel.Companion.parse("zzz") === LoudnessLevel.Companion.getDEFAULT()
         && LoudnessLevel.Companion.parse(null) === LoudnessLevel.Companion.getDEFAULT(),
      null,
      4,
      null
   );
   SoundChecks.check$default(c, "limits", true, null, 4, null);
   c.near("perceptual wins (1)", -11.71, LoudnessRule.INSTANCE.measuredLufs(2.29, -11.71), 1.0E-9);
   c.near("perceptual wins (2)", -8.94, LoudnessRule.INSTANCE.measuredLufs(-20.0, -8.94), 1.0E-9);
   c.near("bare loudnessDb is read against -7 (1)", -8.94, LoudnessRule.INSTANCE.measuredLufs(-1.94, null), 1.0E-9);
   c.near("bare loudnessDb is read against -7 (2)", -7.0, LoudnessRule.INSTANCE.measuredLufs(0.0, null), 1.0E-9);
   SoundChecks.check$default(
      c,
      "nothing usable gives null",
      LoudnessRule.INSTANCE.measuredLufs(null, null) == null
         && LoudnessRule.INSTANCE.measuredLufs(java.lang.Double.NaN, java.lang.Double.NaN) == null
         && LoudnessRule.INSTANCE.measuredLufs(java.lang.Double.POSITIVE_INFINITY, null) == null
         && LoudnessRule.INSTANCE.gainMb(null, null, def) == null,
      null,
      4,
      null
   );
   c.near("broken perceptual NaN falls back", -8.94, LoudnessRule.INSTANCE.measuredLufs(-1.94, java.lang.Double.NaN), 1.0E-9);
   c.near("broken perceptual -300 falls back", -8.94, LoudnessRule.INSTANCE.measuredLufs(-1.94, -300.0), 1.0E-9);
   c.near("broken perceptual 55 falls back", -8.94, LoudnessRule.INSTANCE.measuredLufs(-1.94, 55.0), 1.0E-9);
   SoundChecks.check$default(
      c,
      "absurd loudnessDb gives null",
      LoudnessRule.INSTANCE.measuredLufs(500.0, null) == null && LoudnessRule.INSTANCE.measuredLufs(-500.0, null) == null,
      null,
      4,
      null
   );
   c.near("gain = target - measured (+2)", 2.0, LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, -9.0, -7.0, 0.0, 0.0, 12, null), 1.0E-12);
   c.near("gain = target - measured (-5)", -5.0, LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, -9.0, -14.0, 0.0, 0.0, 12, null), 1.0E-12);
   c.near("gain = target - measured (0)", 0.0, LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, -7.0, -7.0, 0.0, 0.0, 12, null), 1.0E-12);
   c.near("boost stops at 6", 6.0, LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, -30.0, -7.0, 0.0, 0.0, 12, null), 0.0);
   c.near("cut stops at 15", -15.0, LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, 0.0, -19.0, 0.0, 0.0, 12, null), 0.0);
   c.near("exactly at the boost cap", 6.0, LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, -13.0, -7.0, 0.0, 0.0, 12, null), 1.0E-12);
   c.near("just under the boost cap", 5.9, LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, -12.9, -7.0, 0.0, 0.0, 12, null), 1.0E-12);
   SoundChecks.check$default(
      c,
      "non finite input gives no gain",
      LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, java.lang.Double.NaN, -7.0, 0.0, 0.0, 12, null) == 0.0
         && LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, -9.0, java.lang.Double.NaN, 0.0, 0.0, 12, null) == 0.0
         && LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, java.lang.Double.NEGATIVE_INFINITY, -7.0, 0.0, 0.0, 12, null) == 0.0,
      null,
      4,
      null
   );
   var var28: Int = 0;

   for (double var95 = -80.0; var95 <= 20.0; var95 += 0.37) {
      for (LoudnessLevel l : LoudnessLevel.getEntries()) {
         val var38: Double = LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, var95, var34.getTargetLufs(), 0.0, 0.0, 12, null);
         if (!(-15.0 <= var38) || !(var38 <= 6.0)) {
            var28++;
         }
      }
   }

   SoundChecks.check$default(c, "gain never leaves its limits for any input", var28 == 0, null, 4, null);
   var28 = 0;

   for (double var96 = -40.0; var96 <= 0.0; var96 += 0.5) {
      var var36: java.lang.Iterable = CollectionsKt.sortedWith(
         LoudnessLevel.getEntries() as java.lang.Iterable, new DevLoudnessTestKt$ruleChecks$$inlined$sortedBy$1()
      );
      val after: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var36, 10));

      for (Object item$iv$iv : $this$all$iv) {
         after.add(LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, var96, (`$this$mapTo$iv$iv` as LoudnessLevel).getTargetLufs(), 0.0, 0.0, 12, null));
      }

      var36 = CollectionsKt.zipWithNext(after as java.util.List);
      var var99: Boolean;
      if (var36 is java.util.Collection && (var36 as java.util.Collection).isEmpty()) {
         var99 = true;
      } else {
         label362: {
            for (Object element$ivx : $this$all$iv) {
               if (!(
                  ((`element$ivx` as Pair).component2() as java.lang.Number).doubleValue()
                     >= ((`element$ivx` as Pair).component1() as java.lang.Number).doubleValue() - 1.0E-12
               )) {
                  var99 = false;
                  break label362;
               }
            }

            var99 = true;
         }
      }

      if (!var99) {
         var28++;
      }
   }

   SoundChecks.check$default(c, "a louder level never gives less gain", var28 == 0, null, 4, null);
   var var33: Double = java.lang.Double.POSITIVE_INFINITY;
   var28 = 0;

   for (double var97 = -60.0; var97 <= 5.0; var97 += 0.1) {
      val var42: Double = LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, var97, def, 0.0, 0.0, 12, null);
      if (var42 > var33 + 1.0E-12 || Math.abs(var42) > 15.0) {
         var28++;
      }

      var33 = var42;
   }

   label237: {
      SoundChecks.check$default(c, "the gain is monotonic in the measured loudness", var28 == 0, null, 4, null);
      val var105: Int = LoudnessRule.INSTANCE.gainMb(-1.94, -8.94, def);
      if (var105 != null) {
         if (var105 == 194) {
            val var106: Int = LoudnessRule.INSTANCE.gainMb(-1.94, -8.94, -14.0);
            if (var106 != null) {
               if (var106 == -506) {
                  val var107: Int = LoudnessRule.INSTANCE.gainMb(null, -40.0, def);
                  if (var107 != null) {
                     if (var107 == 600) {
                        val var108: Int = LoudnessRule.INSTANCE.gainMb(null, 5.0, -19.0);
                        if (var108 != null) {
                           if (var108 == -1500) {
                              val var109: Int = LoudnessRule.INSTANCE.gainMb(null, -7.0, def);
                              if (var109 != null) {
                                 if (var109 == 0) {
                                    var10002 = true;
                                    break label237;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      var10002 = false;
   }

   SoundChecks.check$default(c, "millibels", var10002, null, 4, null);
   SoundChecks.check$default(
      c,
      "linear gain",
      LoudnessRule.INSTANCE.linearGain(0.0) == 1.0F
         && Math.abs(LoudnessRule.INSTANCE.linearGain(6.0206) - 2.0F) < 1.0E-4F
         && Math.abs(LoudnessRule.INSTANCE.linearGain(-6.0206) - 0.5F) < 1.0E-4F,
      null,
      4,
      null
   );
   SoundChecks.check$default(c, "unknown loudness plays untouched", LoudnessRule.INSTANCE.linearFor(null, def) == 1.0, null, 4, null);
   System.out.println("  loudnessDb -> gain in dB:   before (old Windows rule)   after: Agresif -7 / Keras -11 / Seimbang -14 / Pelan -19");
   val var47: java.util.List = CollectionsKt.listOf(new java.lang.Double[]{-10.0, -6.0, -3.0, 0.0, 3.0});
   val var52: java.lang.Iterable = var47;
   val var67: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var47, 10));

   for (Object item$iv$iv : $this$map$iv) {
      val `item$iv$ivx`: Double = (var15 as java.lang.Number).doubleValue();
      var67.add(if (`item$iv$ivx` > 0.0) (double)20 * Math.log10(RangesKt.coerceIn(Engine.INSTANCE.dbToGain(-`item$iv$ivx`), 0.2, 1.0)) else 0.0);
   }

   val var50: java.util.List = var67 as java.util.List;
   var `$this$map$ivx`: java.lang.Iterable = var47;
   var `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var47, 10));

   for (Object item$iv$iv : $this$map$ivx) {
      val it: Double = (var84 as java.lang.Number).doubleValue();
      val var100: LoudnessRule = LoudnessRule.INSTANCE;
      val var104: java.lang.Double = LoudnessRule.INSTANCE.measuredLufs(it, it - 7.0);
      `destination$iv$ivx`.add(LoudnessRule.gainDb$default(var100, var104, def, 0.0, 0.0, 12, null));
   }

   val var53: java.util.List = `destination$iv$ivx` as java.util.List;
   `$this$map$ivx` = var47;
   var var68: Int = 0;

   for (Object item$iv : $this$map$ivx) {
      val var81: Int = var68++;
      if (var81 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      val var85: Double = (var78 as java.lang.Number).doubleValue();
      val var22: Array<Any> = new Object[]{
         var85,
         var50.get(var81),
         CollectionsKt.joinToString$default(
            LoudnessLevel.getEntries() as java.lang.Iterable, " / ", null, null, 0, null, DevLoudnessTestKt::ruleChecks$lambda$6$0, 30, null
         )
      };
      val var102: java.lang.String = java.lang.String.format("  %+5.1f  ->  before %+5.1f dB    after %s", Arrays.copyOf(var22, var22.length));
      System.out.println((Object)var102);
   }

   `$this$map$ivx` = var53;
   `destination$iv$ivx` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var53, 10));

   for (Object item$iv$iv : $this$map$ivx) {
      `destination$iv$ivx`.add((double)Math.round((var86 as java.lang.Number).doubleValue() * (double)100) / 100.0);
   }

   c.check(
      "table after (default level)",
      `destination$iv$ivx` as java.util.List == CollectionsKt.listOf(new java.lang.Double[]{6.0, 6.0, 3.0, 0.0, -3.0}),
      var53.toString()
   );
   `$this$map$ivx` = CollectionsKt.getIndices(var47) as java.lang.Iterable;
   var var103: Boolean;
   if (`$this$map$ivx` is java.util.Collection && (`$this$map$ivx` as java.util.Collection).isEmpty()) {
      var103 = true;
   } else {
      label361: {
         val var69: java.util.Iterator = `$this$map$ivx`.iterator();

         while (var69.hasNext()) {
            val `element$ivxx`: Int = (var69 as IntIterator).nextInt();
            if (!((var53.get(`element$ivxx`) as java.lang.Number).doubleValue() >= (var50.get(`element$ivxx`) as java.lang.Number).doubleValue() - 1.0E-9)) {
               var103 = false;
               break label361;
            }
         }

         var103 = true;
      }
   }

   SoundChecks.check$default(c, "table: after is never quieter than before", var103, null, 4, null);
}

private fun sine(frames: Int, hz: Double, amp: Float, from: Int = 0): FloatArray {
   var var5: Int = 0;

   val var6: FloatArray;
   for (var6 = new float[frames]; var5 < frames; var5++) {
      var6[var5] = (float)(amp * Math.sin((Math.PI * 2) * hz * (double)(from + var5) / (double)'뮀'));
   }

   return var6;
}

@JvmSynthetic
fun `sine$default`(var0: Int, var1: Double, var3: Float, var4: Int, var5: Int, var6: Any): FloatArray {
   if ((var5 and 8) != 0) {
      var4 = 0;
   }

   return sine(var0, var1, var3, var4);
}

private fun runEngine(engine: LoudnessEngine, inL: FloatArray, inR: FloatArray, target: Float, limit: Boolean, block: Int = 480): Pair<FloatArray, FloatArray> {
   val frames: Int = inL.length;
   val outL: FloatArray = new float[inL.length];
   val outR: FloatArray = new float[inL.length];
   var done: Int = 0;
   val bl: FloatArray = new float[block];
   val br: FloatArray = new float[block];

   while (done < frames) {
      val n: Int = Math.min(block, frames - done);
      System.arraycopy(inL, done, bl, 0, n);
      System.arraycopy(inR, done, br, 0, n);
      engine.process(bl, br, n, target, limit);
      System.arraycopy(bl, 0, outL, done, n);
      System.arraycopy(br, 0, outR, done, n);
      done += n;
   }

   return TuplesKt.to(outL, outR);
}

@JvmSynthetic
fun `runEngine$default`(var0: LoudnessEngine, var1: FloatArray, var2: FloatArray, var3: Float, var4: Boolean, var5: Int, var6: Int, var7: Any): Pair {
   if ((var6 and 32) != 0) {
      var5 = 480;
   }

   return runEngine(var0, var1, var2, var3, var4, var5);
}

private fun peak(a: FloatArray, from: Int = 0): Float {
   var p: Float = 0.0F;
   var i: Int = from;

   for (int var4 = a.length; i < var4; i++) {
      p = Math.max(p, Math.abs(a[i]));
   }

   return p;
}

@JvmSynthetic
fun `peak$default`(var0: FloatArray, var1: Int, var2: Int, var3: Any): Float {
   if ((var2 and 2) != 0) {
      var1 = 0;
   }

   return peak(var0, var1);
}

private fun peak2(p: Pair<FloatArray, FloatArray>): Float {
   return Math.max(peak$default(p.getFirst() as FloatArray, 0, 2, null), peak$default(p.getSecond() as FloatArray, 0, 2, null));
}

private fun gl(db: Double): Float {
   return LoudnessRule.INSTANCE.linearGain(db);
}

private fun engineChecks(c: SoundChecks) {
   var ok: Random = new Random(77L);
   var p: Int = 288000;
   var previous: FloatArray = new float[288000];
   var y: FloatArray = new float[288000];

   for (int f = 0; f < frames; f++) {
      previous[reduction] = (ok.nextFloat() * 2.0F - 1.0F) * (if (reduction / 20000 % 7 == 3) 1.2F else 0.4F);
      y[reduction] = (ok.nextFloat() * 2.0F - 1.0F) * (if (reduction / 20000 % 7 == 3) 1.2F else 0.4F);
   }

   previous[100000] = java.lang.Float.NaN;
   y[200000] = java.lang.Float.POSITIVE_INFINITY;
   var var122: Boolean = (boolean)1;
   val var140: java.util.Iterator = CollectionsKt.listOf(new Integer[]{64, 480, 1024, 4096}).iterator();

   while (var140.hasNext()) {
      val var158: Int = (var140.next() as java.lang.Number).intValue();
      val n: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
      n.setFastPath(false);
      val var170: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
      val all: Pair = runEngine(n, previous, y, 1.0F, true, var158);
      val var192: Pair = runEngine(var170, previous, y, 1.0F, true, var158);

      for (int i = 0; i < frames; i++) {
         if (java.lang.Float.floatToRawIntBits((all.getFirst() as FloatArray)[ok]) != java.lang.Float.floatToRawIntBits((var192.getFirst() as FloatArray)[ok])
            || java.lang.Float.floatToRawIntBits((all.getSecond() as FloatArray)[ok])
               != java.lang.Float.floatToRawIntBits((var192.getSecond() as FloatArray)[ok])) {
            var122 = (boolean)0;
         }
      }
   }

   SoundChecks.check$default(
      c, "the shortcut for quiet blocks gives exactly the same bits as the careful path (4 block sizes, bursts and NaN)", var122, null, 4, null
   );
   val var159: Array<Any> = new Object[]{engineChecks$lambda$0$cost(false), engineChecks$lambda$0$cost(true)};
   val var10000: java.lang.String = java.lang.String.format(
      "  limiter cost on quiet music: careful path %.1f ns/frame, shortcut %.1f ns/frame (44.1 kHz = 44100 frames/s)", Arrays.copyOf(var159, var159.length)
   );
   System.out.println((Object)var10000);
   SoundChecks.check$default(
      c,
      "look-ahead is 5 ms at every common rate",
      new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null).getLookaheadFrames() == 240
         && new LoudnessEngine(44100, 0.0, 0.0, 0.0, 14, null).getLookaheadFrames() == 221
         && new LoudnessEngine(96000, 0.0, 0.0, 0.0, 14, null).getLookaheadFrames() == 480,
      null,
      4,
      null
   );
   val var40: FloatArray = sine$default(96000, 440.0, 0.99F, 0, 8, null);
   val var58: Pair = runEngine$default(new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null), var40, var40, gl(6.0), true, 0, 32, null);
   c.check("a boosted full-scale sine never passes the ceiling", peak2(var58) <= 0.94407004F && peak2(var58) > 0.9F, "peak ${peak2(var58)}");
   val lx: FloatArray = new float[96000];
   p = 48000;

   for (int var78 = lx.length; frames < var78; frames++) {
      lx[p] = if (p % 2 == 0) 1.0F else -1.0F;
   }

   val var223: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   var var10002: FloatArray = Arrays.copyOf(lx, lx.length);
   val outx: Pair = runEngine$default(var223, lx, var10002, gl(6.0), true, 0, 32, null);
   c.check("a burst after silence is caught from its first sample", peak2(outx) <= 0.94407004F, "peak ${peak2(outx)}");
   ok = new Random(20261107L);
   var var61: Float = 0.0F;
   var var79: Boolean = false;
   val var123: java.util.Iterator = CollectionsKt.listOf(new java.lang.Double[]{0.0, 3.0, 6.0, 12.0, 20.0}).iterator();

   label642:
   while (var123.hasNext()) {
      val var143: Double = (var123.next() as java.lang.Number).doubleValue();
      val framesx: Int = 144000;
      val lxx: FloatArray = new float[144000];
      val rx: FloatArray = new float[144000];
      var var197: Float = 0.3F;

      for (int f = 0; f < framesx; f++) {
         if (var204 % 2000 == 0) {
            var197 = if (ok.nextInt(6) == 0) 1.0F else 0.05F + ok.nextFloat() * 0.5F;
         }

         lxx[var204] = (ok.nextFloat() * 2.0F - 1.0F) * var197;
         rx[var204] = (ok.nextFloat() * 2.0F - 1.0F) * var197;
      }

      val outxx: Pair = runEngine(new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null), lxx, rx, gl(var143), true, 1024);
      var61 = Math.max(var61, peak2(outxx));
      var ix: FloatArray = outxx.getFirst() as FloatArray;
      var it: Int = 0;
      var var18: Int = ix.length;

      while (true) {
         if (it >= var18) {
            var224 = false;
            break;
         }

         if (java.lang.Float.isNaN(ix[it])) {
            var224 = true;
            break;
         }

         it++;
      }

      label630:
      if (!var224) {
         ix = outxx.getSecond() as FloatArray;
         it = 0;
         var18 = ix.length;

         while (true) {
            val var225: Boolean;
            if (it < var18) {
               if (!java.lang.Float.isNaN(ix[it])) {
                  it++;
                  continue;
               }

               var225 = true;
            } else {
               var225 = false;
            }

            if (var225) {
               break label630;
            }
            continue label642;
         }
      }

      var79 = true;
   }

   c.check("random loud material never passes the ceiling, at any gain", var61 <= 0.94407004F && !var79, "peak $var61");
   val framesx: Int = 48000;
   p = 0;

   for (l = new float[48000]; frames < framesx; frames++) {
      previous[p] = (float)(Math.sin(1884.9555921538758 * (double)p / (double)'뮀') * 0.95);
   }

   var var81: Int = 0;

   for (r = new float[framesx]; var81 < framesx; var81++) {
      y[var81] = (float)(Math.sin(1884.9555921538758 * (double)var81 / (double)'뮀') * 0.19);
   }

   val outxx: Pair = runEngine$default(new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null), previous, y, gl(6.0), true, 0, 32, null);
   var var104: Boolean = true;
   val var144: IntProgression = RangesKt.step(RangesKt.until(24000, framesx) as IntProgression, 97);
   var var160: Int = var144.getFirst();
   var ix: Int = var144.getLast();
   val var184: Int = var144.getStep();
   if (var184 > 0 && var160 <= ix || var184 < 0 && ix <= var160) {
      while (true) {
         if (Math.abs((outxx.getFirst() as FloatArray)[var160]) > 0.1F
            && Math.abs((outxx.getFirst() as FloatArray)[var160] / (outxx.getSecond() as FloatArray)[var160] - 5.0F) > 0.01F) {
            var104 = false;
         }

         if (var160 == ix) {
            break;
         }

         var160 += var184;
      }
   }

   SoundChecks.check$default(c, "one loud channel limits both by the same amount (stereo image stays)", var104 && peak2(outxx) <= 0.94407004F, null, 4, null);
   val var44: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   val sx: FloatArray = sine$default(48000, 1000.0, 0.2F, 0, 8, null);
   var10002 = Arrays.copyOf(sx, sx.length);
   val outxxx: Pair = runEngine$default(var44, sx, var10002, 2.0F, true, 0, 32, null);
   val var105: Int = var44.getLookaheadFrames();
   var122 = (boolean)1;
   var ixx: Int = 0;

   for (int var161 = sx.length - d; ixx < var161; ixx++) {
      if (Math.abs(sx[ixx] * 2.0F - (outxxx.getFirst() as FloatArray)[ixx + var105]) > 1.0E-6F) {
         var122 = (boolean)0;
      }
   }

   SoundChecks.check$default(c, "under the knee the limiter does nothing and the gain is exact", var122, null, 4, null);
   val enginex: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   val randomx: Random = new Random(7L);
   var var84: Int = 0;

   for (r = new float[96000]; var84 < 96000; var84++) {
      y[var84] = randomx.nextFloat() * 2.0F - 1.0F;
   }

   val lxx: FloatArray = y;
   var var107: Int = 0;

   for (var126 = new float[96000]; var107 < 96000; var107++) {
      var126[var107] = randomx.nextFloat() * 2.0F - 1.0F;
   }

   previous = var126;
   val outxxxx: Pair = runEngine$default(enginex, y, var126, 1.0F, false, 0, 32, null);
   var122 = (boolean)enginex.getLookaheadFrames();
   var var162: Boolean = true;
   ix = var122;

   for (int var185 = r.length; ix < var185; ix++) {
      if ((outxxxx.getFirst() as FloatArray)[ix] != lxx[ix - var122] || (outxxxx.getSecond() as FloatArray)[ix] != previous[ix - var122]) {
         var162 = false;
      }
   }

   for (int ix = 0; ix < same; ix++) {
      if ((outxxxx.getFirst() as FloatArray)[ix] != 0.0F || (outxxxx.getSecond() as FloatArray)[ix] != 0.0F) {
         var162 = false;
      }
   }

   SoundChecks.check$default(c, "switched off the samples are the input, bit for bit, only 5 ms late", var162, null, 4, null);
   val var46: FloatArray = new float[96000];
   val var226: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   var10002 = Arrays.copyOf(var46, var46.length);
   previous = runEngine$default(var226, var46, var10002, gl(6.0), true, 0, 32, null).getFirst() as FloatArray;
   var var163: Int = 0;
   ix = previous.length;

   while (true) {
      if (var163 >= ix) {
         var227 = true;
         break;
      }

      if (previous[var163] != 0.0F) {
         var227 = false;
         break;
      }

      var163++;
   }

   var var10001: java.lang.String;
   label522: {
      var228 = c;
      var10001 = "silence stays silent, exactly";
      if (var227) {
         label518: {
            for (float element$iv : l) {
               if (var187 != 0.0F) {
                  var229 = false;
                  break label518;
               }
            }

            var229 = true;
         }

         var228 = c;
         var10001 = "silence stays silent, exactly";
         if (var229) {
            var235 = true;
            break label522;
         }
      }

      var235 = false;
   }

   SoundChecks.check$default(var228, var10001, var235, null, 4, null);
   val enginexx: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   previous = ArraysKt.plus(sine$default(48000, 220.0, 0.99F, 0, 8, null), new float[96000]);
   var10002 = Arrays.copyOf(previous, previous.length);
   val outxxxxx: Pair = runEngine$default(enginexx, previous, var10002, gl(6.0), true, 0, 32, null);
   var okx: Boolean = (boolean)1;
   var ixxxx: Int = 48000 + enginexx.getLookaheadFrames();

   for (int var165 = l.length; ixxxx < var165; ixxxx++) {
      if ((outxxxxx.getFirst() as FloatArray)[ixxxx] != 0.0F || (outxxxxx.getSecond() as FloatArray)[ixxxx] != 0.0F) {
         okx = (boolean)0;
      }
   }

   SoundChecks.check$default(c, "silence after loud music becomes exactly silent again", okx, null, 4, null);
   val sxx: FloatArray = sine$default(48000, 440.0, 0.5F, 0, 8, null);
   sxx[1000] = java.lang.Float.NaN;
   sxx[1001] = java.lang.Float.POSITIVE_INFINITY;
   sxx[1002] = java.lang.Float.NEGATIVE_INFINITY;
   val var230: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   var10002 = Arrays.copyOf(sxx, sxx.length);
   val outxxxxxx: Pair = runEngine$default(var230, sxx, var10002, gl(6.0), true, 0, 32, null);
   var var89: Double = 0.0;

   for (int ixx = 24000; ixx < 48000; ixx++) {
      var89 += (double)(outxxxxxx.getFirst() as FloatArray)[ixx] * (outxxxxxx.getFirst() as FloatArray)[ixx];
   }

   val var150: Double = Math.sqrt(var89 / (double)24000);
   val var177: FloatArray = outxxxxxx.getFirst() as FloatArray;
   var var208: Int = 0;
   var ixxxxx: Int = var177.length;

   while (true) {
      if (var208 >= ixxxxx) {
         var231 = true;
         break;
      }

      if (java.lang.Float.isNaN(var177[var208]) || java.lang.Float.isInfinite(var177[var208])) {
         var231 = false;
         break;
      }

      var208++;
   }

   c.check("NaN and infinity become silence and do not poison the limiter", var231 && peak2(outxxxxxx) <= 0.94407004F && var150 > 0.5, "rms $var150");
   val enginexxx: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   previous = sine$default(96000, 220.0, 0.25F, 0, 8, null);
   val outxxxxxxx: FloatArray = ArraysKt.plus(
      runEngine$default(enginexxx, ArraysKt.copyOfRange(previous, 0, 96000 / 2), ArraysKt.copyOfRange(previous, 0, 96000 / 2), gl(-8.0), true, 0, 32, null)
         .getFirst() as FloatArray,
      runEngine$default(
            enginexxx, ArraysKt.copyOfRange(previous, 96000 / 2, 96000), ArraysKt.copyOfRange(previous, 96000 / 2, 96000), gl(6.0), true, 0, 32, null
         )
         .getFirst() as FloatArray
   );
   var worstx: Float = 0.0F;
   var fx: Int = 1;

   for (int var201 = outxxxxxxx.length; fx < var201; fx++) {
      worstx = Math.max(worstx, Math.abs(outxxxxxxx[fx] - outxxxxxxx[fx - 1]));
   }

   c.check("a gain step between two songs is a ramp, no click", worstx <= 0.016558811F, "worst step $worstx > ${0.016558811F}");
   val enginexxxx: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   runEngine$default(enginexxxx, sine$default(100, 100.0, 0.1F, 0, 8, null), sine$default(100, 100.0, 0.1F, 0, 8, null), 1.0F, true, 0, 32, null);
   runEngine$default(enginexxxx, sine$default(480, 100.0, 0.1F, 0, 8, null), sine$default(480, 100.0, 0.1F, 0, 8, null), 2.0F, true, 0, 32, null);
   val var69: Float = enginexxxx.getCurrentGain();
   runEngine$default(enginexxxx, sine$default(24000, 100.0, 0.1F, 0, 8, null), sine$default(24000, 100.0, 0.1F, 0, 8, null), 2.0F, true, 0, 32, null);
   c.check(
      "the gain settles on its target within a few glide times",
      1.1F <= var69 && var69 <= 1.6F && Math.abs(enginexxxx.getCurrentGain() - 2.0F) < 0.001F,
      "after 10 ms $var69, later ${enginexxxx.getCurrentGain()}"
   );
   val enginexxxxx: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   runEngine$default(enginexxxxx, sine$default(2000, 100.0, 0.1F, 0, 8, null), sine$default(2000, 100.0, 0.1F, 0, 8, null), 0.1F, true, 0, 32, null);
   enginexxxxx.reset();
   val sxxx: FloatArray = sine$default(2000, 100.0, 0.1F, 0, 8, null);
   var10002 = Arrays.copyOf(sxxx, sxxx.length);
   val outxxxxxxxx: Pair = runEngine$default(enginexxxxx, sxxx, var10002, 2.0F, true, 0, 32, null);
   var okxx: Boolean = true;

   for (int k = 0; k < 200; k++) {
      if (Math.abs(sxxx[var131] * 2.0F - (outxxxxxxxx.getFirst() as FloatArray)[enginexxxxx.getLookaheadFrames() + var131]) > 1.0E-5F) {
         okxx = false;
      }
   }

   SoundChecks.check$default(c, "after a reset the next block starts at its target gain", okxx, null, 4, null);
   val enginexxxxxx: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   val var71: FloatArray = sine$default(96000, 200.0, 0.3F, 0, 8, null);

   for (int ixx = 0; ixx < 300; ixx++) {
      var71[24000 + ixx] = if (ixx % 2 == 0) 1.0F else -1.0F;
   }

   var10002 = Arrays.copyOf(var71, var71.length);
   previous = runEngine$default(enginexxxxxx, var71, var10002, gl(6.0), true, 0, 32, null).getFirst() as FloatArray;
   val var113: Int = 200;
   okx = (boolean)0;

   for (var152 = new double[200]; okx < windows; okx++) {
      ix = 26000 + okx * 240;
      var var190: Float = 0.0F;
      fx = ix;

      for (int var202 = ix + 240; fx < var202; fx++) {
         var190 = Math.max(var190, Math.abs(previous[fx]));
      }

      var152[okx] = var190;
   }

   val var215: DoubleArray = var152;
   var okxxx: Boolean = (boolean)1;

   for (int w = 1; w < windows; w++) {
      if (var215[var153] < var215[var153 - 1] - 0.005) {
         okxxx = (boolean)0;
      }
   }

   SoundChecks.check$default(c, "release is slow: a drum hit does not make the gain pump", okxxx && var215[var113 - 1] > var215[0], null, 4, null);
   val sxxxx: FloatArray = sine$default(96000, 500.0, 0.99F, 0, 8, null);
   val var232: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   var10002 = Arrays.copyOf(sxxxx, sxxxx.length);
   val outxxxxxxxxx: FloatArray = runEngine$default(var232, sxxxx, var10002, gl(6.0), true, 0, 32, null).getFirst() as FloatArray;
   var okxxxx: Boolean = true;

   for (int wx = 0; wx < 400; wx++) {
      okxxx = (boolean)(52800 + wx * 96);
      var var154: Float = 0.0F;
      var fxx: Int = okxxx;

      for (int var180 = okxxx + 96; fxx < var180; fxx++) {
         var154 = Math.max(var154, Math.abs(outxxxxxxxxx[fxx]));
      }

      if (Math.abs(var154 - 0.94406F) > 0.0094406F) {
         okxxxx = false;
      }
   }

   SoundChecks.check$default(c, "a sine held in the limiter has a steady level (ripple under 1 percent)", okxxxx, null, 4, null);
   val enginexxxxxxx: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   val randomxx: Random = new Random(99L);
   var var95: Int = 0;

   for (r = new float[10000]; var95 < 10000; var95++) {
      y[var95] = randomxx.nextFloat() - 0.5F;
   }

   val lxxx: FloatArray = y;
   var var116: Int = 0;

   for (var135 = new float[10000]; var116 < 10000; var116++) {
      var135[var116] = randomxx.nextFloat() - 0.5F;
   }

   previous = var135;
   val var117: Pair = runEngine$default(enginexxxxxxx, y, var135, 1.0F, false, 0, 32, null);
   val var136: FloatArray = new float[enginexxxxxxx.getLookaheadFrames()];
   val var168: FloatArray = new float[enginexxxxxxx.getLookaheadFrames()];
   ix = enginexxxxxxx.drain(var136, var168, 1.0F, false);
   val var191: FloatArray = ArraysKt.plus(var117.getFirst() as FloatArray, var136);
   val var196: FloatArray = ArraysKt.plus(var117.getSecond() as FloatArray, var168);
   val dx: Int = enginexxxxxxx.getLookaheadFrames();
   var okxxxxx: Boolean = ix == dx;
   ixxxxx = 0;

   for (int var216 = r.length; ixxxxx < var216; ixxxxx++) {
      if (var191[ixxxxx + dx] != lxxx[ixxxxx] || var196[ixxxxx + dx] != previous[ixxxxx]) {
         okxxxxx = false;
      }
   }

   SoundChecks.check$default(c, "drain returns the tail, nothing is lost at the end of the last song", okxxxxx, null, 4, null);
   ok = new Random(5L);
   p = 0;

   for (l = new float[96000]; frames < 96000; frames++) {
      previous[p] = (ok.nextFloat() * 2.0F - 1.0F) * 0.8F;
   }

   var var98: Int = 0;

   for (r = new float[96000]; var98 < 96000; var98++) {
      y[var98] = (ok.nextFloat() * 2.0F - 1.0F) * 0.8F;
   }

   val var99: Pair = runEngine(new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null), previous, y, gl(5.0), true, 64);
   val var119: Pair = runEngine(new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null), previous, y, gl(5.0), true, 4096);
   var okxxxxxx: Boolean = true;
   var ixxxxxx: Int = 0;

   for (int var182 = l.length; ixxxxxx < var182; ixxxxxx++) {
      if ((var99.getFirst() as FloatArray)[ixxxxxx] != (var119.getFirst() as FloatArray)[ixxxxxx]
         || (var99.getSecond() as FloatArray)[ixxxxxx] != (var119.getSecond() as FloatArray)[ixxxxxx]) {
         okxxxxxx = false;
      }
   }

   SoundChecks.check$default(c, "block size does not change the result", okxxxxxx, null, 4, null);
   val enginexxxxxxxx: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   val sxxxxx: FloatArray = sine$default(48000, 440.0, 0.99F, 0, 8, null);
   var10002 = Arrays.copyOf(sxxxxx, sxxxxx.length);
   val var100: Pair = runEngine$default(enginexxxxxxxx, sxxxxx, var10002, gl(6.0), true, 0, 32, null);
   y = sine(48000, 440.0, 0.99F, 48000);
   var10002 = Arrays.copyOf(y, y.length);
   val var138: Pair = runEngine$default(enginexxxxxxxx, y, var10002, 1.0F, false, 0, 32, null);
   c.check(
      "switching the limiter off while still boosted cannot let a peak through", peak2(var100) <= 0.94407004F && peak2(var138) <= 1.0F, "peak ${peak2(var138)}"
   );
   var okxxxxxxx: Boolean = true;

   for (float px = 0.0F; px <= 0.89125F; px += 0.01F) {
      if (LoudnessEngine.Companion.softCeiling(px) != px) {
         okxxxxxxx = false;
      }
   }

   var var101: Float = 0.0F;

   for (float var77 = 0.0F; var77 <= 50.0F; var77 += 0.003F) {
      val var121: Float = LoudnessEngine.Companion.softCeiling(var77);
      if (var121 > 0.94406104F || var121 < var101 - 1.0E-6F) {
         okxxxxxxx = false;
      }

      var101 = var121;
   }

   SoundChecks.check$default(
      c,
      "soft ceiling: identity under the knee, monotonic, never above the ceiling",
      okxxxxxxx && Math.abs(LoudnessEngine.Companion.softCeiling(1000.0F) - 0.94406F) < 1.0E-5F,
      null,
      4,
      null
   );
   val var139: Double = 20.0 * Math.log10(1.0 / (double)LoudnessEngine.Companion.softCeiling(1.0F));
   c.check("a peak of exactly full scale is bent by well under a decibel", 0.0 <= var139 && var139 <= 0.6, "reduction $var139 dB");
}

private fun songChainChecks(c: SoundChecks) {
   val songs: java.util.List = CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to(songChainChecks$song(2, 0.8, 330.0), -4.0),
         TuplesKt.to(songChainChecks$song(2, 0.15, 220.0), 6.0),
         TuplesKt.to(songChainChecks$song(2, 0.5, 440.0), 1.0)
      }
   );
   val var39: TrackGain = new TrackGain(48000, 0.0, 2, null);
   val engine: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   val out: ArrayList = new ArrayList();
   val input: ArrayList = new ArrayList();
   var first: Boolean = true;

   for (Pair previous : songs) {
      val s: FloatArray = previous.component1() as FloatArray;
      val seen: Double = Math.pow(10.0, (previous.component2() as java.lang.Number).doubleValue() / 20.0);
      if (first) {
         var39.snap(seen);
         first = false;
      }

      var done: Int = 0;
      val largest: FloatArray = new float[960];
      val br: FloatArray = new float[960];

      while (done < s.length) {
         val peakOut: Int = Math.min(960, s.length - done);

         for (int i = 0; i < n; i++) {
            largest[var18] = s[done + var18];
            br[var18] = s[done + var18];
            input.add(s[done + var18]);
         }

         var39.apply(largest, br, 0, peakOut, seen);
         engine.process(largest, br, peakOut, 1.0F, true);

         for (int i = 0; i < n; i++) {
            out.add(largest[var46]);
         }

         done += peakOut;
      }
   }

   val var40: Int = engine.getLookaheadFrames();
   var var41: Double = java.lang.Double.NaN;
   var var42: Double = 0.0;
   var var43: Int = 0;
   var smallest: Double = java.lang.Double.MAX_VALUE;
   var var44: Double = 0.0;
   var var45: Int = 0;

   for (int var47 = input.size() - d; f < var47; f++) {
      val var10000: Any = input.get(var45);
      val g: Float = (var10000 as java.lang.Number).floatValue();
      if (Math.abs(g) < 0.1F) {
         var41 = java.lang.Double.NaN;
      } else {
         val r: Double = (out.get(var45 + var40) as java.lang.Number).doubleValue() / g;
         if (!java.lang.Double.isNaN(var41)) {
            var42 = Math.max(var42, Math.abs(r - var41));
         }

         var41 = r;
         smallest = Math.min(smallest, r);
         var44 = Math.max(var44, r);
         var43++;
      }
   }

   val var50: java.util.Iterator = out.iterator();
   if (!var50.hasNext()) {
      throw new NoSuchElementException();
   } else {
      var var54: Float = Math.abs((var50.next() as java.lang.Number).floatValue());

      while (var50.hasNext()) {
         var54 = Math.max(var54, Math.abs((var50.next() as java.lang.Number).floatValue()));
      }

      var var90: SoundChecks;
      var var10001: java.lang.String;
      var var10002: Boolean;
      label207: {
         c.check(
            "a queue of three songs ramps the gain at each change: no step bigger than a 40 ms glide allows",
            var43 > 48000 && var42 <= 0.0012,
            "frames $var43 worst step $var42"
         );
         c.check(
            "... and the gain really moved between -4, +6 and +1 dB",
            Math.abs(smallest - Math.pow(10.0, -0.2)) < 0.02 && Math.abs(var44 - Math.pow(10.0, 0.3)) < 0.02,
            "min $smallest max $var44"
         );
         var90 = c;
         var10001 = "... and nothing passes the ceiling";
         if (var54 <= 0.94407004F) {
            val var48: java.lang.Iterable = out;
            var var91: Boolean;
            if (out is java.util.Collection && (out as java.util.Collection).isEmpty()) {
               var91 = true;
            } else {
               val var55: java.util.Iterator = var48.iterator();

               while (true) {
                  if (!var55.hasNext()) {
                     var91 = true;
                     break;
                  }

                  if (java.lang.Float.isNaN((var55.next() as java.lang.Number).floatValue())) {
                     var91 = false;
                     break;
                  }
               }
            }

            var90 = c;
            var10001 = "... and nothing passes the ceiling";
            if (var91) {
               var10002 = true;
               break label207;
            }
         }

         var10002 = false;
      }

      SoundChecks.check$default(var90, var10001, var10002, null, 4, null);
      val var52: TrackGain = new TrackGain(48000, 0.0, 2, null);
      var var56: Int = 0;

      var var61: FloatArray;
      for (z = new float[1000]; var56 < 1000; var56++) {
         var61[var56] = 0.5F;
      }

      var var62: Int = 0;

      var var67: FloatArray;
      for (zr = new float[1000]; var62 < 1000; var62++) {
         var67[var62] = -0.25F;
      }

      var52.apply(var61, var67, 0, 1000, 1.0);
      val var63: FloatArray = var61;
      var `$this$all$iv`: Int = 0;
      val `$i$f$all`: Int = var61.length;

      while (true) {
         if (`$this$all$iv` >= `$i$f$all`) {
            var92 = true;
            break;
         }

         if (var63[`$this$all$iv`] != 0.5F) {
            var92 = false;
            break;
         }

         `$this$all$iv`++;
      }

      label171: {
         var90 = c;
         var10001 = "a song at exactly 1.0 is not touched (bit for bit)";
         if (var92) {
            label167: {
               for (float element$iv : zr) {
                  if (var79 != -0.25F) {
                     var94 = false;
                     break label167;
                  }
               }

               var94 = true;
            }

            var90 = c;
            var10001 = "a song at exactly 1.0 is not touched (bit for bit)";
            if (var94) {
               var10002 = true;
               break label171;
            }
         }

         var10002 = false;
      }

      label155: {
         SoundChecks.check$default(var90, var10001, var10002, null, 4, null);
         var52.apply(var61, var67, 0, 1000, 2.0);
         if (var61[0] < 0.51F && var61[999] > var61[0]) {
            val var32: Double = var52.getGain();
            if (1.0 <= var32 && var32 <= 2.0) {
               var10002 = true;
               break label155;
            }
         }

         var10002 = false;
      }

      SoundChecks.check$default(c, "a new target is reached by a ramp, not a step", var10002, null, 4, null);
      var61 = new float[500];
      var67 = new float[500];
      var52.apply(var61, var67, 0, 500, 2.0);
      val var73: FloatArray = var61;
      var var80: Int = 0;
      val it: Int = var61.length;

      while (true) {
         if (var80 >= it) {
            var95 = true;
            break;
         }

         if (var73[var80] != 0.0F) {
            var95 = false;
            break;
         }

         var80++;
      }

      label139: {
         var90 = c;
         var10001 = "silence stays silent through the gain";
         if (var95) {
            label135: {
               for (float element$ivx : zr) {
                  if (`element$ivx` != 0.0F) {
                     var97 = false;
                     break label135;
                  }
               }

               var97 = true;
            }

            var90 = c;
            var10001 = "silence stays silent through the gain";
            if (var97) {
               var10002 = true;
               break label139;
            }
         }

         var10002 = false;
      }

      SoundChecks.check$default(var90, var10001, var10002, null, 4, null);
   }
}

private fun lufs(l: FloatArray, r: FloatArray, fromFrame: Int = 0): Double {
   var sum: Double = 0.0;

   for (float[] ch : CollectionsKt.listOf((Object[])(new float[][]{l, r}))) {
      var s1x1: Double = 0.0;
      var s1x2: Double = 0.0;
      var s1y1: Double = 0.0;
      var s1y2: Double = 0.0;
      var s2x1: Double = 0.0;
      var s2x2: Double = 0.0;
      var s2y1: Double = 0.0;
      var s2y2: Double = 0.0;
      var acc: Double = 0.0;
      var n: Int = 0;
      var f: Int = 0;

      for (int var27 = ch.length; f < var27; f++) {
         val x: Double = var34[f];
         val y1: Double = 1.53512485958697 * var34[f] - 2.69169618940638 * s1x1 + 1.19839281085285 * s1x2 + 1.69065929318241 * s1y1 - 0.73248077421585 * s1y2;
         s1x2 = s1x1;
         s1x1 = x;
         s1y2 = s1y1;
         s1y1 = y1;
         val y2: Double = y1 - 2.0 * s2x1 + s2x2 + 1.99004745483398 * s2y1 - 0.99007225036621 * s2y2;
         s2x2 = s2x1;
         s2x1 = y1;
         s2y2 = s2y1;
         s2y1 = y2;
         if (f >= fromFrame) {
            acc += y2 * y2;
            n++;
         }
      }

      sum += acc / n;
   }

   return -0.691 + 10.0 * Math.log10(sum);
}

@JvmSynthetic
fun `lufs$default`(var0: FloatArray, var1: FloatArray, var2: Int, var3: Int, var4: Any): Double {
   if ((var3 and 4) != 0) {
      var2 = 0;
   }

   return lufs(var0, var1, var2);
}

private fun rawTrack(seconds: Int, kick: Double, seed: Long): Pair<FloatArray, FloatArray> {
   val random: Random = new Random(seed);
   val frames: Int = 48000 * seconds;
   val l: FloatArray = new float[48000 * seconds];
   val r: FloatArray = new float[48000 * seconds];

   for (int f = 0; f < frames; f++) {
      val body: Double = (1.0 + 0.3 * Math.sin((Math.PI * 4) * ((double)f / (double)'뮀')))
         * (
            0.5 * Math.sin(691.1503837897545 * ((double)f / (double)'뮀'))
               + 0.3 * Math.sin(1382.300767579509 * ((double)f / (double)'뮀'))
               + 0.2 * Math.sin(2073.4511513692632 * ((double)f / (double)'뮀'))
               + 0.15 * Math.sin(5529.203070318036 * ((double)f / (double)'뮀'))
         );
      val drum: Double = kick
         * RangesKt.coerceAtMost((double)f / (double)'뮀' % 0.5 / 0.002, 1.0)
         * Math.exp(-((double)f / (double)'뮀' % 0.5) / 0.06)
         * Math.sin(376.99111843077515 * ((double)f / (double)'뮀' % 0.5));
      val hiss: Double = (random.nextDouble() * 2.0 - 1.0) * 0.01;
      l[f] = (float)(body + drum + hiss);
      r[f] = (float)(0.9 * body + drum - hiss);
   }

   return TuplesKt.to(l, r);
}

private fun masteredTrack(seconds: Int, kick: Double, target: Double, seed: Long): Triple<FloatArray, FloatArray, Double> {
   val var7: Pair = rawTrack(seconds, kick, seed);
   val rl: FloatArray = var7.component1() as FloatArray;
   val rr: FloatArray = var7.component2() as FloatArray;
   var var32: Double = Math.pow(10.0, (target - lufs$default(rl, rr, 0, 4, null)) / 20.0);
   var var12: Int = 4;

   for (int var13 = 0; var13 < var12; var13++) {
      var var16: Int = 0;
      var var17: Int = rl.length;

      var var18: FloatArray;
      for (var18 = new float[rl.length]; var16 < var17; var16++) {
         var18[var16] = RangesKt.coerceIn((float)((double)rl[var16] * var32), -1.0F, 1.0F);
      }

      var16 = 0;
      var17 = rr.length;

      for (var18 = new float[rr.length]; var16 < var17; var16++) {
         var18[var16] = RangesKt.coerceIn((float)((double)rr[var16] * var32), -1.0F, 1.0F);
      }

      var32 *= Math.pow(10.0, (target - lufs$default(var18, var18, 0, 4, null)) / 20.0);
   }

   var12 = 0;
   var var26: Int = rl.length;

   var it: FloatArray;
   for (it = new float[rl.length]; var12 < var26; var12++) {
      it[var12] = RangesKt.coerceIn((float)((double)rl[var12] * var32), -1.0F, 1.0F);
   }

   var12 = 0;
   var26 = rr.length;

   for (it = new float[rr.length]; var12 < var26; var12++) {
      it[var12] = RangesKt.coerceIn((float)((double)rr[var12] * var32), -1.0F, 1.0F);
   }

   return new Triple(it, it, lufs$default(it, it, 0, 4, null));
}

private fun playTrack(l: FloatArray, r: FloatArray, gainDb: Double): Triple<FloatArray, FloatArray, LoudnessEngine> {
   val engine: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   val gain: TrackGain = new TrackGain(48000, 0.0, 2, null);
   val target: Double = Math.pow(10.0, gainDb / 20.0);
   gain.snap(target);
   val ol: FloatArray = new float[l.length];
   val or: FloatArray = new float[r.length];
   val bl: FloatArray = new float[960];
   val br: FloatArray = new float[960];
   var done: Int = 0;

   while (done < l.length) {
      val n: Int = Math.min(960, l.length - done);
      System.arraycopy(l, done, bl, 0, n);
      System.arraycopy(r, done, br, 0, n);
      gain.apply(bl, br, 0, n, target);
      engine.process(bl, br, n, 1.0F, true);
      System.arraycopy(bl, 0, ol, done, n);
      System.arraycopy(br, 0, or, done, n);
      done += n;
   }

   return new Triple(ol, or, engine);
}

private fun simulationChecks(c: SoundChecks) {
   val def: Double = LoudnessLevel.Companion.getDEFAULT().getTargetLufs();
   var var44: java.lang.Iterable = CollectionsKt.listOf(new java.lang.Double[]{-6.0, -9.0, -12.0, -15.0, -20.0});
   val rawSpread: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var44, 10));
   var var9: Int = 0;

   for (Object item$iv$iv : $this$mapIndexed$iv) {
      val engine: Int = var9++;
      if (engine < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      rawSpread.add(simulationChecks$runTrack(def, 1.1, (ol as java.lang.Number).doubleValue(), 100L + (long)engine));
   }

   val results: java.util.List = rawSpread as java.util.List;
   System.out.println("  ---- simulation at the default level (-7 LUFS), caps +6 / -15 dB ----");

   for (Object element$iv : $this$mapIndexed$iv) {
      val var81: Array<Any> = new Object[]{
         (var52 as R).getMeasured(),
         (var52 as R).getGainDb(),
         (var52 as R).getOutLufs(),
         (var52 as R).getOutPeak(),
         20.0 * Math.log10((double)(var52 as R).getOutPeak())
      };
      val var10000: java.lang.String = java.lang.String.format(
         "  measured %6.2f LUFS  gain %+5.2f dB  out %6.2f LUFS  out peak %.3f (%.2f dBFS)", Arrays.copyOf(var81, var81.length)
      );
      System.out.println((Object)var10000);
   }

   var44 = results;
   var var133: Boolean;
   if (results is java.util.Collection && (results as java.util.Collection).isEmpty()) {
      var133 = true;
   } else {
      val var51: java.util.Iterator = var44.iterator();

      while (true) {
         if (!var51.hasNext()) {
            var133 = true;
            break;
         }

         val var57: R = var51.next() as R;
         if (!(var57.getOutPeak() <= 0.94407004F) || !(Math.abs(var57.getOutLufs()) <= java.lang.Double.MAX_VALUE)) {
            var133 = false;
            break;
         }
      }
   }

   SoundChecks.check$default(c, "simulation: nothing passes -0.5 dBFS and everything is finite", var133, null, 4, null);
   val var47: java.util.List = CollectionsKt.take(results, 4);
   var var58: java.util.Iterator = var47.iterator();
   if (!var58.hasNext()) {
      throw new NoSuchElementException();
   } else {
      var var82: Double = (var58.next() as R).getOutLufs();

      while (var58.hasNext()) {
         var82 = Math.max(var82, (var58.next() as R).getOutLufs());
      }

      var58 = var47.iterator();
      if (!var58.hasNext()) {
         throw new NoSuchElementException();
      } else {
         var82 = (var58.next() as R).getOutLufs();

         while (var58.hasNext()) {
            var82 = Math.min(var82, (var58.next() as R).getOutLufs());
         }

         val var50: Double = var82 - var82;
         var var73: java.util.Iterator = var47.iterator();
         if (!var73.hasNext()) {
            throw new NoSuchElementException();
         } else {
            var var99: Double = (var73.next() as R).getMeasured();

            while (var73.hasNext()) {
               var99 = Math.max(var99, (var73.next() as R).getMeasured());
            }

            var73 = var47.iterator();
            if (!var73.hasNext()) {
               throw new NoSuchElementException();
            } else {
               var99 = (var73.next() as R).getMeasured();

               while (var73.hasNext()) {
                  var99 = Math.min(var99, (var73.next() as R).getMeasured());
               }

               val var55: Double = var99 - var99;
               c.check(
                  "simulation: songs from loud to quiet end up close together",
                  var50 <= 4.0 && var50 < var99 - var99 - 4.0,
                  "spread $var50 raw ${var99 - var99}"
               );
               val var65: java.lang.Iterable = results;
               if (results is java.util.Collection && (results as java.util.Collection).isEmpty()) {
                  var133 = true;
               } else {
                  label267: {
                     for (Object element$iv : var65) {
                        if (!((var92 as R).getOutLufs() >= (var92 as R).getMeasured() + (var92 as R).getGainDb() - 3.5)) {
                           var133 = false;
                           break label267;
                        }
                     }

                     var133 = true;
                  }
               }

               SoundChecks.check$default(c, "simulation: nobody is made quieter than asked, minus what the limiter takes", var133, null, 4, null);
               val var66: java.util.Iterator = CollectionsKt.listOf(new java.lang.Double[]{-9.0, -12.0, -15.0}).iterator();

               while (var66.hasNext()) {
                  val var77: Double = (var66.next() as java.lang.Number).doubleValue();
                  val var93: R = simulationChecks$runTrack(def, 1.1, var77, 7L);
                  c.check(
                     "simulation: a song at $var77 LUFS is not turned down",
                     var93.getGainDb() >= 0.0 && var93.getOutLufs() >= var93.getMeasured() - 0.3,
                     "gain ${var93.getGainDb()} out ${var93.getOutLufs()} measured ${var93.getMeasured()}"
                  );
               }

               val var78: Triple = masteredTrack(10, 1.1, -14.0, 5L);
               val var87: FloatArray = var78.component1() as FloatArray;
               val var94: FloatArray = var78.component2() as FloatArray;
               val var112: Double = LoudnessRule.gainDb$default(
                  LoudnessRule.INSTANCE, (var78.component3() as java.lang.Number).doubleValue(), def, 0.0, 0.0, 12, null
               );
               val var119: Triple = playTrack(var87, var94, var112);
               val ol: FloatArray = var119.component1() as FloatArray;
               val d: Int = (var119.component3() as LoudnessEngine).getLookaheadFrames();
               val g: Float = LoudnessRule.INSTANCE.linearGain(var112);
               val gr: ArrayList = new ArrayList();
               val envelope: DoubleArray = new double[(var87.length - d) / 480];
               var f: Int = 48000;

               for (int var25 = l.length - d; f < var25; f++) {
                  val `$this$none$iv`: Float = var87[f] * g;
                  if (Math.abs(var87[f] * g) > 0.3F) {
                     val grDb: Double = -20.0 * Math.log10(RangesKt.coerceIn((double)(ol[f + d] / `$this$none$iv`), 0.001, 1.0));
                     gr.add(grDb);
                     val `element$ivx`: Int = f / 480;
                     if (f / 480 < envelope.length) {
                        envelope[`element$ivx`] = Math.max(envelope[`element$ivx`], grDb);
                     }
                  }
               }

               var swing: Double = 0.0;
               var var122: Int = 101;

               for (int var126 = envelope.length; w < var126; w++) {
                  if (envelope[var122] > 0.0 && envelope[var122 - 1] > 0.0) {
                     swing = Math.max(swing, Math.abs(envelope[var122] - envelope[var122 - 1]));
                  }
               }

               var var138: java.lang.String;
               var var10002: Boolean;
               label149: {
                  val var127: Array<Any> = new Object[]{CollectionsKt.averageOfDouble(gr), CollectionsKt.maxOrThrow(gr), swing};
                  val var135: java.lang.String = java.lang.String.format(
                     "  hot song +6 dB: mean GR %.2f dB, max GR %.2f dB, biggest 10 ms swing %.2f dB", Arrays.copyOf(var127, var127.length)
                  );
                  System.out.println((Object)var135);
                  var136 = c;
                  var138 = "simulation: heavy limiting on a hot boosted song stays moderate, no pumping";
                  if (Math.abs(var112 - 6.0) < 1.0E-9 && CollectionsKt.maxOrThrow(gr) <= 8.0 && CollectionsKt.averageOfDouble(gr) <= 4.0 && swing <= 5.0) {
                     val var125: FloatArray = ol;
                     var var35: Int = 0;
                     val var36: Int = ol.length;

                     while (true) {
                        if (var35 >= var36) {
                           var133 = true;
                           break;
                        }

                        if (java.lang.Float.isNaN(var125[var35])) {
                           var133 = false;
                           break;
                        }

                        var35++;
                     }

                     var136 = c;
                     var138 = "simulation: heavy limiting on a hot boosted song stays moderate, no pumping";
                     if (var133) {
                        var10002 = true;
                        break label149;
                     }
                  }

                  var10002 = false;
               }

               SoundChecks.check$default(var136, var138, var10002, null, 4, null);
               val var79: FloatArray = new float[192000];
               val var88: FloatArray = var79;
               val var103: Random = new Random(42L);
               var var107: Int = 0;

               for (int var113 = var79.length; i < var113; i++) {
                  var88[var107] = RangesKt.coerceIn((float)(var103.nextGaussian() * 0.05), -0.12F, 0.12F);
               }

               val var117: FloatArray = var79;
               val var139: FloatArray = Arrays.copyOf(var79, var79.length);
               val var80: Triple = playTrack(var79, var139, 6.0);
               val olx: FloatArray = var80.component1() as FloatArray;
               val var96: LoudnessEngine = var80.component3() as LoudnessEngine;
               val var104: Float = LoudnessRule.INSTANCE.linearGain(6.0);
               var107 = var96.getLookaheadFrames();
               var var114: Boolean = true;
               var ix: Int = 0;

               for (int var121 = var79.length; ix < var121; ix++) {
                  if (ix + var107 < olx.length && Math.abs(var117[ix] * var104 - olx[ix + var107]) > 1.0E-6F) {
                     var114 = false;
                  }
               }

               SoundChecks.check$default(c, "simulation: white noise under the knee is gained exactly, no distortion added", var114, null, 4, null);
            }
         }
      }
   }
}

private fun passThroughChecks(c: SoundChecks) {
   val random: Random = new Random(11L);
   val frames: Int = 96000;
   var r16: Int = 0;

   val l: ShortArray;
   for (l = new short[96000]; r16 < frames; r16++) {
      l[r16] = (short)(random.nextInt(65536) - 32768);
   }

   val l16: ShortArray = l;
   var var18: Int = 0;

   val r: ShortArray;
   for (r = new short[frames]; var18 < frames; var18++) {
      r[var18] = (short)(random.nextInt(65536) - 32768);
   }

   val var17: ShortArray = r;
   var var20: Int = 0;

   val engine: FloatArray;
   for (engine = new float[frames]; var20 < frames; var20++) {
      engine[var20] = l16[var20] / 32768.0F;
   }

   var var22: Int = 0;

   val gain: FloatArray;
   for (gain = new float[frames]; var22 < frames; var22++) {
      gain[var22] = var17[var22] / 32768.0F;
   }

   val var23: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   val var24: TrackGain = new TrackGain(48000, 0.0, 2, null);
   var var10000: FloatArray = Arrays.copyOf(engine, engine.length);
   val ol: FloatArray = var10000;
   var10000 = Arrays.copyOf(gain, gain.length);
   val or: FloatArray = var10000;
   var done: Int = 0;

   while (done < frames) {
      val d: Int = Math.min(1024, frames - done);
      val exact: FloatArray = ArraysKt.copyOfRange(ol, done, done + d);
      val i: FloatArray = ArraysKt.copyOfRange(or, done, done + d);
      var24.apply(exact, i, 0, d, 1.0);
      var23.process(exact, i, d, 1.0F, false);
      System.arraycopy(exact, 0, ol, done, d);
      System.arraycopy(i, 0, or, done, d);
      done += d;
   }

   val var25: Int = var23.getLookaheadFrames();
   var var26: Boolean = true;

   for (int i = d; i < frames; i++) {
      if (Math.round(ol[var27] * 32768.0F) != l16[var27 - var25] || Math.round(or[var27] * 32768.0F) != var17[var27 - var25]) {
         var26 = false;
      }
   }

   for (int ix = 0; ix < d; ix++) {
      if (ol[ix] != 0.0F || or[ix] != 0.0F) {
         var26 = false;
      }
   }

   SoundChecks.check$default(c, "16-bit pass-through is bit exact when normalisation is off (only 5 ms late)", var26, null, 4, null);
}

private fun netProbe() {
   var var13: java.util.List;
   label25: {
      System.out.println("  ---- network probe: what YouTube sends for cached songs (not part of the PASS) ----");
      val var10000: Array<File> = StreamCache.INSTANCE.getDir().listFiles(DevLoudnessTestKt::netProbe$lambda$0);
      if (var10000 != null) {
         val `destination$iv$iv`: java.util.Collection = new ArrayList(var10000.length);

         val `$this$map$iv`: Any;
         for (Object item$iv$iv : $this$map$iv) {
            `destination$iv$iv`.add(FilesKt.getNameWithoutExtension((File)`item$iv$iv`));
         }

         var13 = CollectionsKt.sorted(`destination$iv$iv` as java.util.List);
         if (var13 != null) {
            var13 = CollectionsKt.take(var13, 8);
            break label25;
         }
      }

      var13 = null;
   }

   if (var13 == null) {
      var13 = CollectionsKt.emptyList();
   }

   val ids: java.util.List = var13;
   BuildersKt.runBlockingK$default(
      null,
      (
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(ids, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.stats.Statement.getVarDefinitions()" because "stat" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1468)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:1679)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1496)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1545)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.remapClashingNames(VarDefinitionHelper.java:1458)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.rerunClashing(VarProcessor.java:99)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.invokeProcessors(ClassWriter.java:118)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeClass(ClassWriter.java:352)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.NewExprent.toJava(NewExprent.java:407)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:761)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:727)
      
      ) as Function2,
      1,
      null
   );
}

fun `engineChecks$lambda$0$cost`(fastPath: Boolean): Double {
   val bl: LoudnessEngine = new LoudnessEngine(48000, 0.0, 0.0, 0.0, 14, null);
   bl.setFastPath(fastPath);
   val e: LoudnessEngine = bl;
   var br: Int = 0;

   val var12: FloatArray;
   for (var12 = new float[1024]; br < 1024; br++) {
      var12[br] = (float)(Math.sin((double)br * 0.05) * 0.4);
   }

   val var10: FloatArray = var12;
   val var10000: FloatArray = Arrays.copyOf(var12, var12.length);
   val var11: FloatArray = var10000;
   val var13: Short = 300;

   for (int var5 = 0; var5 < var13; var5++) {
      e.process(var10, var11, 1024, 1.0F, true);
   }

   val var14: Long = System.nanoTime();
   val it: Short = 3000;

   for (int var15 = 0; var15 < it; var15++) {
      e.process(var10, var11, 1024, 1.0F, true);
   }

   return (System.nanoTime() - var14) / 3072000.0;
}

fun `songChainChecks$song`(seconds: Int, amp: Double, hz: Double): FloatArray {
   val frames: Int = 48000 * seconds;
   val fade: Int = 1440;
   var var7: Int = 0;

   val var8: FloatArray;
   for (var8 = new float[frames]; var7 < frames; var7++) {
      val edge: Int = Math.min(var7, frames - 1 - var7);
      var8[var7] = (float)(amp * (if (edge < fade) (double)edge / fade else 1.0) * Math.sin((Math.PI * 2) * hz * (double)var7 / (double)'뮀'));
   }

   return var8;
}

fun `simulationChecks$runTrack`(def: Double, kick: Double, target: Double, seed: Long): R {
   val var8: Triple = masteredTrack(8, kick, target, seed);
   val l: FloatArray = var8.component1() as FloatArray;
   val r: FloatArray = var8.component2() as FloatArray;
   val measured: Double = (var8.component3() as java.lang.Number).doubleValue();
   val gain: Double = LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, measured, def, 0.0, 0.0, 12, null);
   val var15: Triple = playTrack(l, r, gain);
   val ol: FloatArray = var15.component1() as FloatArray;
   val or: FloatArray = var15.component2() as FloatArray;
   return new R(measured, gain, lufs(ol, or, 48000), Math.max(peak$default(ol, 0, 2, null), peak$default(or, 0, 2, null)));
}

fun `ruleChecks$lambda$6$0`(`$l`: Double, it: LoudnessLevel): java.lang.CharSequence {
   val var4: Array<Any> = new Object[]{LoudnessRule.gainDb$default(LoudnessRule.INSTANCE, `$l` - 7.0, it.getTargetLufs(), 0.0, 0.0, 12, null)};
   val var10000: java.lang.String = java.lang.String.format("%+.1f", Arrays.copyOf(var4, var4.length));
   return var10000;
}

fun `netProbe$lambda$0`(f: File): Boolean {
   val var10000: java.lang.String = f.getName();
   return StringsKt.endsWith$default(var10000, ".m4a", false, 2, null);
}
