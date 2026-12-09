
package com.auralys.desktop.island

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import com.auralys.desktop.LyricsState
import com.sun.jna.Native
import com.sun.jna.Pointer
import java.util.ArrayList
import java.util.Arrays
import java.util.HashSet
import kotlin.jvm.internal.SourceDebugExtension

private fun pct(sorted: List<Double>, p: Int): Double {
   return (sorted.get(RangesKt.coerceAtMost(sorted.size() * p / 100, sorted.size() - 1)) as java.lang.Number).doubleValue();
}

public fun islandProbe() {
   System.out.println("=== ISLAND PROBE: evidence for the jitter hypotheses (offscreen, no window) ===");
   IslandDevKt.devData();
   val k: ProbeK32 = Native.load("kernel32", ProbeK32.class) as ProbeK32;
   val wm: ProbeWinmm = Native.load("winmm", ProbeWinmm.class) as ProbeWinmm;
   val var10000: Pointer = k.CreateEventW(null, false, false, null);
   System.out.println("(d) timer granularity");
   islandProbe$waits(k, var10000, "default timer:");
   wm.timeBeginPeriod(1);
   islandProbe$waits(k, var10000, "with timeBeginPeriod(1):");
   wm.timeEndPeriod(1);
   islandProbe$waits(k, var10000, "default timer again:");
   val cfg: IslandConfig = new IslandConfig(
      false,
      null,
      false,
      false,
      0,
      false,
      false,
      false,
      null,
      false,
      false,
      null,
      0,
      0,
      0,
      0,
      0,
      0L,
      0L,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      null,
      null,
      0,
      false,
      false,
      false,
      false,
      false,
      0,
      0,
      0,
      false,
      -193,
      255,
      null
   );
   val var4: Pair = IslandDevKt.demoCover();
   val cover: ImageBitmap = var4.component1() as ImageBitmap;
   val tint: Color = var4.component2() as Color;
   System.out.println("(a)(b) window box in a simulated minute (settled, ticking at 4 Hz)");

   for (Case c : CollectionsKt.listOf(
      new Case[]{
         new Case("Ringkas, playing", IslandStyle.RINGKAS, false, true),
         new Case("Satu baris lirik, lines of different width", IslandStyle.SATU_BARIS, false, true),
         new Case("open MUSIC view, playing", IslandStyle.RINGKAS, true, true),
         new Case("open LYRICS view, playing", IslandStyle.RINGKAS, true, true)
      }
   )) {
      val s: IslandSim = new IslandSim(
         96,
         0,
         IslandConfig.copy$default(
            cfg,
            false,
            dpi.getStyle(),
            false,
            false,
            0,
            false,
            false,
            false,
            null,
            false,
            false,
            null,
            0,
            0,
            0,
            0,
            0,
            0L,
            0L,
            0,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            null,
            null,
            null,
            0,
            false,
            false,
            false,
            false,
            false,
            0,
            0,
            0,
            false,
            -3,
            255,
            null
         ),
         1400,
         500
      );
      s.setCover(cover);
      s.setTint-Y2TPw74(tint);
      s.getSource().setUrl("demo://cover");
      s.getSource().setLyr(new LyricsState.Synced(IslandDevKt.getDemoLyricLines(), null, 2, null));
      s.getSource().seek(500L);
      s.getCore().sourceChanged();
      s.runFor(4500L);
      if (dpi.getOpen()) {
         IslandSim.hover$default(s, 0.0F, 1, null);
         s.runFor(700L);
         if (StringsKt.contains$default(dpi.getLabel(), "LYRICS", false, 2, null)) {
            s.getAct().getToggleLyrics().invoke();
            s.runFor(700L);
         }

         s.hover(12.0F);
      }

      s.runFor(1500L);
      val sim: HashSet = new HashSet();
      val centers: Int = s.getSink().getPrepares();
      val centroids: Long = s.getCore().getFrames();
      val coverX: Int = s.getSink().getBoxChanges();
      val b0: Short = 240;

      for (int guard = 0; guard < b0; guard++) {
         s.runFor(250L);
         sim.add(s.getCore().getBox());
      }

      val var51: Array<Any> = new Object[]{
         dpi.getLabel(), sim.size(), s.getSink().getBoxChanges() - coverX, s.getSink().getPrepares() - centers, s.getCore().getFrames() - centroids
      };
      val var99: java.lang.String = java.lang.String.format(
         "  %-46s distinct window boxes %d, geometry changes %d, DIB re-creations %d, frames %d", Arrays.copyOf(var51, var51.length)
      );
      System.out.println((Object)var99);
   }

   System.out.println("(b)(e) opening the island, frame by frame (absolute screen x)");
   val var40: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 144}).iterator();

   label205:
   while (var40.hasNext()) {
      val var42: Int = (var40.next() as java.lang.Number).intValue();
      val var43: Float = var42 / 96.0F;
      val var44: IslandSim = new IslandSim(var42, 0, cfg, (int)(1400 * (var42 / 96.0F)), (int)(500 * (var42 / 96.0F)));
      var44.setCover(cover);
      var44.setTint-Y2TPw74(tint);
      var44.getSource().setUrl("demo://cover");
      var44.getCore().sourceChanged();
      var44.runFor(5200L);
      IslandSim.hover$default(var44, 0.0F, 1, null);
      val var45: ArrayList = new ArrayList();
      val var46: ArrayList = new ArrayList();
      val widths: ArrayList = new ArrayList();
      val var47: ArrayList = new ArrayList();
      val var50: Int = var44.getSink().getBoxChanges();
      val var52: Int = 0;
      val end: Long = var44.getNow() + 900;
      var lastPresented: Int = var44.getSink().getPresented();

      label164:
      while (sim.getNow() < end && guard++ < 400) {
         var44.setNow(var44.getNow() + (long)16);
         var44.getCore().advance();
         if (var44.getSink().getPresented() != lastPresented) {
            lastPresented = var44.getSink().getPresented();
            val var101: BoxPx = var44.getCore().getBox();
            if (var101 != null) {
               val tail: Int = (int)(22 * var43);
               if ((int)(22 * var43) < var44.getSink().getH()) {
                  var dCenter: Int = -1;
                  var dCentroid: Int = -1;
                  var `$this$zipWithNext$iv`: Int = 0;

                  for (int $i$f$zipWithNext = sim.getSink().getW(); x < $i$f$zipWithNext; x++) {
                     if (var44.getSink().pixel(`$this$zipWithNext$iv`, tail) ushr 24 > 127) {
                        if (dCenter < 0) {
                           dCenter = `$this$zipWithNext$iv`;
                        }

                        dCentroid = `$this$zipWithNext$iv`;
                     }
                  }

                  if (dCenter >= 0) {
                     var45.add((double)var101.getX() + (double)(dCenter + dCentroid + 1) / 2.0);
                     var var60: Double = 0.0;
                     var var73: Double = 0.0;
                     var xx: Int = 0;

                     for (int next$iv = sim.getSink().getW(); xx < next$iv; xx++) {
                        val `element$iv`: Double = var44.getSink().pixel(xx, tail) ushr 24;
                        var60 += `element$iv`;
                        var73 += (xx + 0.5) * `element$iv`;
                     }

                     var46.add((double)var101.getX() + var73 / var60);
                     widths.add((double)(dCentroid + 1 - dCenter));
                     var xxx: Int = 0;
                     val var91: Int = var44.getSink().getW();

                     while (true) {
                        if (xxx >= var91) {
                           break label205;
                        }

                        var it: Int = (int)(26 * var43);
                        val a: Int = (int)(54 * var43);
                        if (it <= (int)(54 * var43)) {
                           while (true) {
                              if (it < var44.getSink().getH()) {
                                 val var34: Int = var44.getSink().pixel(xxx, it);
                                 if (var34 ushr 24 > 240 && (var34 shr 16 and 255) - (var34 and 255) > 55 && (var34 shr 16 and 255) > 150) {
                                    var47.add(var101.getX() + xxx);
                                    continue label164;
                                 }
                              }

                              if (it == a) {
                                 break;
                              }

                              it++;
                           }
                        }

                        xxx++;
                     }
                  }
               }
            }
         }
      }

      val var54: java.lang.Iterable = var47;
      val var61: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if ((`$i$f$count` as java.lang.Number).intValue() >= 0) {
            var61.add(`$i$f$count`);
         }
      }

      val var55: java.util.List = CollectionsKt.takeLast(var61 as java.util.List, RangesKt.coerceAtLeast((var61 as java.util.List).size() / 2, 1));
      val var69: java.util.Iterator = var45.iterator();
      val var102: java.util.List;
      if (!var69.hasNext()) {
         var102 = CollectionsKt.emptyList();
      } else {
         val var75: java.util.List = new ArrayList();
         var var78: Any = var69.next();

         while (iterator$iv.hasNext()) {
            val var83: Any = var69.next();
            var75.add(Math.abs((var83 as java.lang.Number).doubleValue() - (var78 as java.lang.Number).doubleValue()));
            var78 = var83;
         }

         var102 = var75;
      }

      val `iterator$ivx`: java.util.Iterator = var46.iterator();
      val var103: java.util.List;
      if (!`iterator$ivx`.hasNext()) {
         var103 = CollectionsKt.emptyList();
      } else {
         val var79: java.util.List = new ArrayList();
         var var84: Any = `iterator$ivx`.next();

         while (iterator$ivx.hasNext()) {
            val var89: Any = `iterator$ivx`.next();
            var79.add(Math.abs((var89 as java.lang.Number).doubleValue() - (var84 as java.lang.Number).doubleValue()));
            var84 = var89;
         }

         var103 = var79;
      }

      val var71: Array<Any> = new Object[]{var42 * 100 / 96, null};
      var var10002: java.lang.Double = CollectionsKt.maxOrNull(var103);
      var71[1] = var10002 ?: 0.0;
      val var104: java.lang.String = java.lang.String.format(
         "  scale %d%%: the same by the coverage-weighted centre of the row: moves up to %.3f px between frames", Arrays.copyOf(var71, var71.length)
      );
      System.out.println((Object)var104);
      val var72: Array<Any> = new Object[10];
      var72[0] = var42 * 100 / 96;
      var72[1] = var45.size();
      var72[2] = var44.getSink().getBoxChanges() - var50;
      var10002 = CollectionsKt.firstOrNull(widths) as java.lang.Double;
      var72[3] = var10002 ?: 0.0;
      var10002 = CollectionsKt.lastOrNull(widths) as java.lang.Double;
      var72[4] = var10002 ?: 0.0;
      var10002 = CollectionsKt.maxOrNull(var102);
      var72[5] = var10002 ?: 0.0;
      val var77: java.lang.Iterable = var102;
      val var105: Int;
      if (var102 is java.util.Collection && (var102 as java.util.Collection).isEmpty()) {
         var105 = 0;
      } else {
         val var85: Int = 0;

         for (Object element$iv : var77) {
            if ((var93 as java.lang.Number).doubleValue() > 0.01) {
               if (++var85 < 0) {
                  CollectionsKt.throwCountOverflow();
               }
            }
         }

         var105 = var85;
      }

      var72[6] = var105;
      var72[7] = var102.size();
      var72[8] = CollectionsKt.distinct(var55).size();
      var72[9] = CollectionsKt.take(CollectionsKt.distinct(var55), 8);
      val var106: java.lang.String = java.lang.String.format(
         "  scale %d%%: %d frames, geometry changes during the opening: %d; shape width %.0f -> %.0f px; shape centre moves up to %.1f px between frames (%d of %d frames); cover's left edge in the last half of the opening takes %d positions %s",
         Arrays.copyOf(var72, var72.length)
      );
      System.out.println((Object)var106);
   }

   System.out.println("=== ISLAND PROBE done ===");
   System.exit(0);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

fun `islandProbe$waits`(k: ProbeK32, ev: Pointer, label: java.lang.String) {
   val d: ArrayList = new ArrayList();
   val var4: Byte = 80;

   for (int var5 = 0; var5 < var4; var5++) {
      val t0: Long = System.nanoTime();
      k.WaitForSingleObject(ev, 15);
      d.add((double)(System.nanoTime() - t0) / 1000000.0);
   }

   CollectionsKt.sort(d);
   val var12: Array<Any> = new Object[]{label, CollectionsKt.first(d), pct(d, 50), pct(d, 95), CollectionsKt.last(d)};
   val var10000: java.lang.String = java.lang.String.format(
      "  wait(15 ms) %-26s min %.1f  median %.1f  p95 %.1f  max %.1f ms", Arrays.copyOf(var12, var12.length)
   );
   System.out.println((Object)var10000);
}
