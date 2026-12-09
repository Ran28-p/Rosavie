
package com.auralys.desktop.island

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import com.auralys.desktop.LyricsState
import com.sun.jna.Memory
import com.sun.jna.Pointer
import java.util.ArrayList
import java.util.Arrays
import java.util.Random
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.math.MathKt

private final val cfg0: IslandConfig =
   new IslandConfig(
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
   )

private fun settledSim(
   style: IslandStyle = IslandStyle.RINGKAS,
   open: Boolean = false,
   lyricsPage: Boolean = false,
   dpi: Int = 96,
   perf: Int = 0,
   playing: Boolean = true
): IslandSim {
   val sim: IslandSim = new IslandSim(
      dpi,
      perf,
      IslandConfig.copy$default(
         cfg0,
         false,
         style,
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
      (int)(1400 * (dpi / 96.0F)),
      (int)(500 * (dpi / 96.0F))
   );
   val var8: Pair = IslandDevKt.demoCover();
   val cover: ImageBitmap = var8.component1() as ImageBitmap;
   val tint: Color = var8.component2() as Color;
   sim.setCover(cover);
   sim.setTint-Y2TPw74(tint);
   sim.getSource().setUrl("demo://cover");
   sim.getSource().setLyr(new LyricsState.Synced(IslandDevKt.getDemoLyricLines(), null, 2, null));
   sim.getSource().seek(500L);
   if (!playing) {
      sim.getSource().playNow(false);
   }

   sim.getCore().sourceChanged();
   sim.runFor(5200L);
   if (open) {
      sim.hover(17.0F);
      sim.runFor(1500L);
      if (lyricsPage) {
         sim.getAct().getToggleLyrics().invoke();
         sim.runFor(1300L);
      }
   }

   return sim;
}

@JvmSynthetic
fun `settledSim$default`(var0: IslandStyle, var1: Boolean, var2: Boolean, var3: Int, var4: Int, var5: Boolean, var6: Int, var7: Any): IslandSim {
   if ((var6 and 1) != 0) {
      var0 = IslandStyle.RINGKAS;
   }

   if ((var6 and 2) != 0) {
      var1 = false;
   }

   if ((var6 and 4) != 0) {
      var2 = false;
   }

   if ((var6 and 8) != 0) {
      var3 = 96;
   }

   if ((var6 and 16) != 0) {
      var4 = 0;
   }

   if ((var6 and 32) != 0) {
      var5 = true;
   }

   return settledSim(var0, var1, var2, var3, var4, var5);
}

internal fun jitterChecks(c: Checks) {
   boxStability(c);
   morphGeometry(c);
   hoverFlaps(c);
   spuriousLeave(c);
   morphFollowsClock(c);
   contentStatic(c);
   gateChecks(c);
   shimmerChecks(c);
   paddingChecks(c);
}

private fun boxStability(c: Checks) {
   for (Pair var3 : CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to("Ringkas", new Triple(IslandStyle.RINGKAS, false, false)),
         TuplesKt.to("Satu baris lirik", new Triple(IslandStyle.SATU_BARIS, false, false)),
         TuplesKt.to("open music view", new Triple(IslandStyle.RINGKAS, true, false)),
         TuplesKt.to("open lyrics view", new Triple(IslandStyle.RINGKAS, true, true))
      }
   )) {
      val label: java.lang.String = var3.component1() as java.lang.String;
      val v: Triple = var3.component2() as Triple;
      val sim: IslandSim = settledSim$default(
         v.getFirst() as IslandStyle, v.getSecond() as java.lang.Boolean, v.getThird() as java.lang.Boolean, 0, 0, false, 56, null
      );
      val first: BoxPx = sim.getCore().getBox();
      val b0: Int = sim.getSink().getBoxChanges();
      val p0: Int = sim.getSink().getPrepares();
      val s0: Int = sim.getCore().getSurfaceBinds();
      val g0: Long = sim.getCore().getGeometryChanges();
      val f0: Long = sim.getCore().getFrames();
      var different: Int = 0;
      val var16: Short = 240;

      for (int var17 = 0; var17 < var16; var17++) {
         sim.runFor(250L);
         if (var17 == 100) {
            sim.getSource().setTtl("Judul yang jauh lebih panjang daripada sebelumnya supaya semua teks berubah ukuran");
            sim.getSource().setArt("Artis Lain");
            sim.getSource().setLikedNow(true);
            sim.getCore().sourceChanged();
         }

         if (!(sim.getCore().getBox() == first)) {
            different++;
         }
      }

      c.check(
         "stable box: $label, a simulated minute at 4 Hz with changing text: window box identical in all 240 steps, 0 geometry changes, 0 DIB or surface re-creations (frames drawn ${sim.getCore()
               .getFrames()
            - f0}, box $first)",
         different == 0
            && sim.getSink().getBoxChanges() == b0
            && sim.getCore().getGeometryChanges() == g0
            && sim.getSink().getPrepares() == p0
            && sim.getCore().getSurfaceBinds() == s0
            && sim.getCore().getNonMonotonic() == 0L,
         "different=$different boxChanges=${sim.getSink().getBoxChanges() - b0} prepares=${sim.getSink().getPrepares() - p0} binds=${sim.getCore()
               .getSurfaceBinds()
            - s0}"
      );
   }
}

private fun morphGeometry(c: Checks) {
   val sim: IslandSim = settledSim$default(null, false, false, 0, 0, false, 63, null);
   var b: Int = sim.getSink().getBoxChanges();
   var p: Int = sim.getSink().getPrepares();
   sim.hover(17.0F);
   val openedAt: Long = sim.getNow();
   val ch: Long = morphGeometry$steps$default(sim, 1600L, 0L, 4, null);
   Checks.check$default(
      c,
      "one geometry call: opening (small -> big window) while the shape grows over 25 frames = exactly 1 (at ${ch - openedAt} ms, the instant the surface changes)",
      sim.getSink().getBoxChanges() - b == 1 && sim.getSink().getPrepares() - p == 1 && ch - openedAt < 400L,
      null,
      4,
      null
   );
   b = sim.getSink().getBoxChanges();
   p = sim.getSink().getPrepares();
   sim.getAct().getToggleLyrics().invoke();
   morphGeometry$steps$default(sim, 1300L, 0L, 4, null);
   Checks.check$default(
      c, "one geometry call: music <-> lyrics (same window class) = 0", sim.getSink().getBoxChanges() == b && sim.getSink().getPrepares() == p, null, 4, null
   );
   sim.getAct().getToggleLyrics().invoke();
   morphGeometry$steps$default(sim, 1300L, 0L, 4, null);
   sim.getCore().rightDown();
   morphGeometry$steps$default(sim, 900L, 0L, 4, null);
   Checks.check$default(
      c,
      "one geometry call: the right-click menu replaces the open view (same class) = 0",
      sim.getSink().getBoxChanges() == b && sim.getCore().getModel().getSurface() === IslandSurface.MENU,
      null,
      4,
      null
   );
   sim.getAct().getMenuSettings().invoke();
   sim.hover(17.0F);
   morphGeometry$steps$default(sim, 900L, 0L, 4, null);
   val leftAt: Long = sim.getNow();
   sim.getCore().pointerLeave();
   val shrinkAt: Long = morphGeometry$steps$default(sim, 3000L, 0L, 4, null);
   val closeBox: BoxPx = sim.getCore().getBox();
   c.check(
      "one geometry call: closing (big -> small) = exactly 1, and only AFTER the shape has shrunk (${shrinkAt - leftAt} ms after the pointer left: 600 ms delay + the morph)",
      sim.getSink().getBoxChanges() - b == 1 && shrinkAt - leftAt >= 1120L && closeBox != null && closeBox.getW() == 512,
      "changes=${sim.getSink().getBoxChanges() - b} at ${shrinkAt - leftAt}"
   );
   b = sim.getSink().getBoxChanges();
   sim.getCore().showToast(IslandToastKind.DOWNLOAD, "Diunduh: Langit Kertas");
   morphGeometry$steps$default(sim, 1200L, 0L, 4, null);
   sim.getCore().wheel(1);
   morphGeometry$steps$default(sim, 1500L, 0L, 4, null);
   sim.getCore()
      .setConfig(
         IslandConfig.copy$default(
            cfg0,
            false,
            IslandStyle.SATU_BARIS,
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
         )
      );
   morphGeometry$steps$default(sim, 1200L, 0L, 4, null);
   sim.getCore()
      .setConfig(
         IslandConfig.copy$default(
            cfg0,
            false,
            IslandStyle.RINGKAS,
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
         )
      );
   morphGeometry$steps$default(sim, 1200L, 0L, 4, null);
   Checks.check$default(
      c, "one geometry call: toast, volume bar, one-line capsule and back (all the small class) = 0", sim.getSink().getBoxChanges() == b, null, 4, null
   );
}

private fun perimeter(r: RectPx, step: Int): List<IntArray> {
   val pts: ArrayList = new ArrayList();
   var x: Int = r.getL();

   while (x <= r.getR()) {
      for (int d = -1; d < 2; d++) {
         pts.add(new int[]{x, r.getT() + y});
         pts.add(new int[]{x, r.getB() + y});
      }

      x += step;
   }

   for (int y = r.getT(); y <= r.getB(); y += step) {
      for (int d = -1; d < 2; d++) {
         pts.add(new int[]{r.getL() + var9, var7});
         pts.add(new int[]{r.getR() + var9, var7});
      }
   }

   return pts;
}

private fun hoverFlaps(c: Checks) {
   for (Triple var24 : CollectionsKt.listOf(
      new Triple[]{new Triple("compact", IslandSurface.COMPACT, 4), new Triple("music", IslandSurface.MUSIC, 9), new Triple("lyrics", IslandSurface.LYRICS, 9)}
   )) {
      val label: java.lang.String = var24.component1() as java.lang.String;
      val surface: IslandSurface = var24.component2() as IslandSurface;
      val step: Int = (var24.component3() as java.lang.Number).intValue();
      val sim: IslandSim = settledSim$default(null, false, false, 0, 0, false, 61, null);
      sim.getCore().setMinFrameMs(1000L);
      val classBox: Pair = IslandPlacement.INSTANCE.boxSize(surface, 1.0F, false);
      val origin: BoxPx = IslandPlacement.INSTANCE
         .place(sim.getMonitor(), (classBox.getFirst() as java.lang.Number).intValue(), (classBox.getSecond() as java.lang.Number).intValue());
      val rect: RectPx = IslandHit.INSTANCE.rect(surface, 0.0F, 1.0F, false, (classBox.getFirst() as java.lang.Number).intValue());
      val points: java.util.List = perimeter(rect, step);
      var worstOpens: Int = 0;
      var worstCloses: Int = 0;
      var flaps: Int = 0;
      var inside: Int = 0;
      var outside: Int = 0;

      for (int[] pt : points) {
         sim.getCore().pointerLeave();
         sim.runFor(2600L);
         if (surface != IslandSurface.COMPACT) {
            sim.hover(17.0F);
            sim.runFor(1000L);
            if (surface === IslandSurface.LYRICS && sim.getCore().getModel().getSurface() != IslandSurface.LYRICS) {
               sim.getAct().getToggleLyrics().invoke();
               sim.runFor(800L);
            }
         }

         val o0: Int = sim.getCore().getOpens();
         val c0: Int = sim.getCore().getCloses();
         var last: Boolean = sim.getCore().getModel().getExpanded();
         var toggles: Int = 0;

         for (int k = 0; k < 60; k++) {
            val var10000: BoxPx = sim.getCore().getBox();
            sim.getCore().pointerMove((float)(origin.getX() + pt[0] - var10000.getX() + opens % 2), (float)(origin.getY() + pt[1] - var10000.getY()));
            sim.runFor(40L);
            if (sim.getCore().getModel().getExpanded() != last) {
               toggles++;
               last = sim.getCore().getModel().getExpanded();
            }
         }

         sim.runFor(900L);
         if (sim.getCore().getModel().getExpanded() != last) {
            toggles++;
         }

         val var26: Int = sim.getCore().getOpens() - o0;
         val var27: Int = sim.getCore().getCloses() - c0;
         worstOpens = Math.max(worstOpens, var26);
         worstCloses = Math.max(worstCloses, var27);
         if (toggles > 1) {
            flaps++;
         }

         if (rect.contains((float)pt[0], (float)pt[1])) {
            inside++;
         } else {
            outside++;
         }
      }

      val var25: Boolean = if (surface === IslandSurface.COMPACT)
         worstOpens <= 1 && worstCloses == 0 && flaps == 0
         else
         worstOpens == 0 && worstCloses <= 1 && flaps == 0;
      Checks.check$default(
         c,
         "no flapping: a trembling pointer parked on ${points.size()} boundary pixels of the $label shape ($inside inside, $outside outside the 6 px tolerance): at most $worstOpens open, $worstCloses close, $flaps flaps",
         var25,
         null,
         4,
         null
      );
   }
}

private fun spuriousLeave(c: Checks) {
   val sim: IslandSim = settledSim$default(null, true, false, 0, 0, false, 61, null);
   val var10000: BoxPx = sim.getCore().getBox();
   sim.setCursorPos(new int[]{var10000.getX() + var10000.getW() / 2, var10000.getY() + 40});
   sim.getCore().pointerLeave();
   sim.runFor(3000L);
   Checks.check$default(
      c,
      "spurious leave: Windows says 'left' while the pointer rests on the island: it stays open for 3 s (${sim.getCore().getModel().getSurface()})",
      sim.getCore().getModel().getSurface() === IslandSurface.MUSIC,
      null,
      4,
      null
   );
   sim.setCursorPos(new int[]{var10000.getX() + var10000.getW() / 2, var10000.getY() + 600});
   sim.runFor(1700L);
   Checks.check$default(
      c,
      "spurious leave: the pointer goes away without any message: the cursor check closes it (${sim.getCore().getModel().getSurface()})",
      sim.getCore().getModel().getSurface() === IslandSurface.COMPACT || sim.getCore().getModel().getSurface() === IslandSurface.TOAST,
      null,
      4,
      null
   );
}

private fun morphFollowsClock(c: Checks) {
   val var1: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 192}).iterator();

   while (var1.hasNext()) {
      val var31: Int = (var1.next() as java.lang.Number).intValue();
      val s: Float = var31 / 96.0F;
      val sim: IslandSim = settledSim$default(null, false, false, var31, 0, false, 55, null);
      sim.getCore().setMinFrameMs(0L);
      val rnd: Random = new Random(11L);
      val w0: Double = IslandMetrics.INSTANCE.restWidthPx(IslandSurface.COMPACT, 0.0F, s);
      val w1: Double = IslandMetrics.INSTANCE.restWidthPx(IslandSurface.MUSIC, 0.0F, s);
      val row: Int = (int)(26 * s);
      sim.hover(17.0F);
      val times: ArrayList = new ArrayList();
      val widths: ArrayList = new ArrayList();
      val guard: Int = 0;
      var firstNanos: Long = -1L;
      var secondNanos: Long = -1L;
      var n: Int = 0;
      val t0: Long = sim.getNow();
      val boxChanges0: Int = sim.getSink().getBoxChanges();

      while (sim.getNow() - t0 < 1400L && guard++ < 600) {
         sim.setNow(sim.getNow() + (long)(8 + rnd.nextInt(17)));
         val err: Long = sim.getCore().getFrames();
         sim.getCore().advance();
         if (sim.getCore().getFrames() != err) {
            n++;
            if (firstNanos < 0L && sim.getSink().getBoxChanges() > boxChanges0) {
               firstNanos = sim.getCore().getLastFrameNanos();
            } else if (firstNanos >= 0L && secondNanos < 0L) {
               secondNanos = sim.getCore().getLastFrameNanos();
            }

            if (sim.getCore().getBox() != null) {
               var cover: Double = 0.0;
               var bottomY: Int = 0;

               for (int y = sim.getSink().getW(); x < y; x++) {
                  if (sim.getSink().pixel(bottomY, RangesKt.coerceAtMost(row, sim.getSink().getH() - 1)) ushr 24 >= 128) {
                     cover++;
                  }
               }

               bottomY = -1;
               var var37: Int = 0;

               for (int var30 = sim.getSink().getH(); y < var30; y++) {
                  if (sim.getSink().pixel(sim.getSink().getW() / 2, var37) ushr 24 >= 128) {
                     bottomY = var37;
                  }
               }

               if (!(cover < 1.0) && bottomY - row >= (int)(40 * s)) {
                  times.add((double)sim.getCore().getLastFrameNanos() / 1000000.0);
                  widths.add(cover);
               }
            }
         }
      }

      val var32: Double = Math.min(
         morphFollowsClock$worst(times, widths, w0, w1, (double)firstNanos / 1000000.0),
         morphFollowsClock$worst(times, widths, w0, w1, (double)secondNanos / 1000000.0)
      );
      val range: Double = w1 - w0;
      val var10001: Int = var31 * 100 / 96;
      val var10002: Int = times.size();
      var var35: Array<Any> = new Object[]{var32};
      val var10003: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var35, var35.length));
      var35 = new Object[]{var32 / range * (double)100};
      val var10004: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var35, var35.length));
      Checks.check$default(
         c,
         "morph clock @$var10001%: $var10002 frames at jittered times (8 to 24 ms apart): the shape's width is within $var10003 px ($var10004 percent of the ${MathKt.roundToInt(
            range
         )} px travel) of the exact spring at every frame",
         times.size() > 12 && var32 / range <= 0.05,
         null,
         4,
         null
      );
      Checks.check$default(
         c,
         "morph clock @${var31 * 100 / 96}%: the animation clock never went backwards and strictly increased (${sim.getCore().getNonMonotonic()} corrections)",
         sim.getCore().getNonMonotonic() == 0L,
         null,
         4,
         null
      );
   }
}

private fun contentStatic(c: Checks) {
   val var1: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 144}).iterator();

   while (var1.hasNext()) {
      val var23: Int = (var1.next() as java.lang.Number).intValue();
      val s: Float = var23 / 96.0F;
      val sim: IslandSim = settledSim$default(null, false, false, var23, 0, false, 55, null);
      val coverXs: ArrayList = new ArrayList();
      sim.hover(17.0F);
      val tw: Int = IslandMetrics.INSTANCE.restWidthPx(IslandSurface.MUSIC, 0.0F, s);
      val guard: Int = 0;
      val t0: Long = sim.getNow();
      var wantX: Int = -1;

      label91:
      while (sim.getNow() - t0 < 1500L && guard++ < 400) {
         sim.setNow(sim.getNow() + (long)16);
         val before: Long = sim.getCore().getFrames();
         sim.getCore().advance();
         if (sim.getCore().getFrames() != before) {
            val var26: BoxPx = sim.getCore().getBox();
            if (var26 != null && sim.getSink().getW() == var26.getW()) {
               wantX = (var26.getW() - tw) / 2 + MathKt.roundToInt((float)16 * s);
               var left: Int = -1;
               val rowY: Int = RangesKt.coerceAtMost((int)((float)40 * s), sim.getSink().getH() - 1);
               var cx: Int = 0;

               for (int x = sim.getSink().getW(); x < x; x++) {
                  if (sim.getSink().pixel(cx, rowY) ushr 24 > 200) {
                     left = cx;
                     break;
                  }
               }

               if (left >= 0 && left <= wantX - 4) {
                  var xx: Int = 0;

                  for (int var19 = sim.getSink().getW(); xx < var19; xx++) {
                     var yy: Int = (int)(26 * s);
                     val var21: Int = (int)(54 * s);
                     if (yy <= (int)(54 * s)) {
                        while (true) {
                           if (yy < sim.getSink().getH()) {
                              val p: Int = sim.getSink().pixel(xx, yy);
                              if (p ushr 24 > 240 && (p shr 16 and 255) - (p and 255) > 55 && (p shr 16 and 255) > 150) {
                                 if (xx >= 0) {
                                    coverXs.add(xx);
                                 }
                                 continue label91;
                              }
                           }

                           if (yy == var21) {
                              break;
                           }

                           yy++;
                        }
                     }
                  }

                  return;
               }
            }
         }
      }

      Checks.check$default(
         c,
         "content is static @${var23 * 100 / 96}%: in the ${coverXs.size()} frames of the opening in which the whole cover is in view its left edge is on ${CollectionsKt.distinct(
               coverXs
            )
            .size()} pixel position(s) ${CollectionsKt.take(CollectionsKt.distinct(coverXs), 5)} (expected $wantX)",
         coverXs.size() >= 5
            && CollectionsKt.distinct(coverXs).size() == 1
            && Math.abs((CollectionsKt.first(coverXs) as java.lang.Number).intValue() - wantX) <= 1,
         null,
         4,
         null
      );
   }
}

private fun gateChecks(c: Checks) {
   val sim: Memory = new Memory(4096L);
   sim.clear();
   val p0: FrameGate = new FrameGate();
   p0.reset(Pointer.nativeValue(sim as Pointer), 4096);
   val perSec: Boolean = p0.changed();
   val again: Boolean = p0.changed();
   sim.setByte(1234L, (byte)7);
   var after: Boolean = p0.changed();
   val same: Boolean = p0.changed();
   p0.forceNext();
   Checks.check$default(
      c,
      "frame gate: first frame counts, the same pixels do not, one changed byte does, a forced one does",
      perSec && !again && after && !same && p0.changed(),
      null,
      4,
      null
   );
   val var13: IslandSim = settledSim$default(null, false, false, 0, 0, false, 31, null);
   val var16: Int = var13.getSink().getPresented();
   val var19: Long = var13.getCore().getSkipped();
   after = (boolean)60;

   for (int var25 = 0; var25 < after; var25++) {
      var13.getCore().forceFrame();
      var13.setNow(var13.getNow() + (long)20);
      var13.getCore().advance();
   }

   Checks.check$default(
      c,
      "identical frames: 60 forced redraws of an unchanged island push nothing to the window (pushed ${var13.getSink().getPresented() - var16}, skipped ${var13.getCore()
            .getSkipped()
         - var19})",
      var13.getSink().getPresented() == var16 && var13.getCore().getSkipped() - var19 >= 55L,
      null,
      4,
      null
   );

   for (int level = 0; level < 3; level++) {
      val simx: IslandSim = settledSim$default(null, false, false, 0, var11, false, 47, null);
      val p0x: Int = simx.getSink().getPresented();
      simx.runFor(10000L);
      val var20: Double = (simx.getSink().getPresented() - p0x) / 10.0;
      val var26: Array<Any> = new Object[]{var20};
      val var10002: java.lang.String = java.lang.String.format("%.1f", Arrays.copyOf(var26, var26.length));
      Checks.check$default(
         c,
         "push rate: music playing at performance level $var11, the pill's bars: $var10002 window updates per second (15 at most; 0 at level 2)",
         if (var11 == 2) var20 == 0.0 else var20 <= 15.2,
         null,
         4,
         null
      );
   }

   val simx: IslandSim = settledSim$default(null, true, false, 0, 0, true, 29, null);
   simx.getCore().getUi().setSweep(0.0F);
   val p0x: Int = simx.getSink().getPresented();
   simx.runFor(10000L);
   val var22: Array<Any> = new Object[]{(double)(simx.getSink().getPresented() - p0x) / 10.0};
   val var10001: java.lang.String = java.lang.String.format("%.1f", Arrays.copyOf(var22, var22.length));
   Checks.check$default(
      c,
      "push rate: the open music view playing: $var10001 window updates per second (bars 15 + lyric sweep 30, 46 at most)",
      (double)(simx.getSink().getPresented() - p0x) / 10.0 <= 46.0,
      null,
      4,
      null
   );
}

private fun shimmerChecks(c: Checks) {
   val sim: IslandSim = settledSim$default(null, true, false, 0, 0, true, 29, null);
   val var10000: BoxPx = sim.getCore().getBox();
   val xl: Int = (var10000.getW() - 432) / 2;
   val allowed: java.util.List = CollectionsKt.listOf(
      new RectPx[]{new RectPx(xl + 16, 88, xl + 416, 112), new RectPx(xl + 432 - 44, 10, xl + 432 - 4, 40), new RectPx(xl + 94, 56, xl + 416, 82)}
   );
   var var24: Int = 0;
   var frames: Int = 0;
   var var25: IntArray = shimmerChecks$snapshot(sim);
   val var9: Byte = 40;

   for (int var10 = 0; var10 < var9; var10++) {
      sim.runFor(250L);
      val cur: IntArray = shimmerChecks$snapshot(sim);
      frames++;
      var y: Int = 0;

      for (int var15 = sim.getSink().getH(); y < var15; y++) {
         var x: Int = 0;

         for (int var17 = sim.getSink().getW(); x < var17; x++) {
            if (cur[y * sim.getSink().getW() + x] != var25[y * sim.getSink().getW() + x]) {
               val `$this$none$iv`: java.lang.Iterable = allowed;
               var var26: Boolean;
               if (allowed is java.util.Collection && (allowed as java.util.Collection).isEmpty()) {
                  var26 = true;
               } else {
                  val var20: java.util.Iterator = `$this$none$iv`.iterator();

                  while (true) {
                     if (!var20.hasNext()) {
                        var26 = true;
                        break;
                     }

                     if ((var20.next() as RectPx).contains((float)x, (float)y)) {
                        var26 = false;
                        break;
                     }
                  }
               }

               if (var26) {
                  var24++;
               }
            }
         }
      }

      var25 = cur;
   }

   Checks.check$default(
      c,
      "no shimmer: across $frames ticks of the open music view (progress, bars, sweep) 0 pixels changed outside the progress row, the equaliser and the lyric line ($var24 changed; cover, title, artist and buttons stay bit-identical)",
      var24 == 0,
      null,
      4,
      null
   );
}

private fun paddingChecks(c: Checks) {
   val var1: java.util.Iterator = CollectionsKt.listOf(new Integer[]{96, 144}).iterator();

   while (var1.hasNext()) {
      val var15: Int = (var1.next() as java.lang.Number).intValue();
      val s: Float = var15 / 96.0F;
      val sim: IslandSim = settledSim$default(null, true, false, var15, 0, false, 53, null);
      val var10000: BoxPx = sim.getCore().getBox();
      val box: BoxPx = var10000;
      val tw: Int = IslandMetrics.INSTANCE.restWidthPx(IslandSurface.MUSIC, 0.0F, s);
      val xl: Int = (var10000.getW() - tw) / 2;
      val xr: Int = xl + tw;
      val f: Int = IslandMetrics.INSTANCE.restFlarePx(IslandSurface.MUSIC, false, s);
      var right: Int = -1;
      var gap: Int = (int)(92 * s);
      var want: Int = (int)(106 * s);
      if (gap <= (int)(106 * s)) {
         while (true) {
            var x: Int = box.getW() - 1;
            if (xl <= x) {
               while (true) {
                  val p: Int = sim.getSink().pixel(x, gap);
                  if (p ushr 24 > 200 && (p shr 16 and 255) > 150) {
                     if (x > right) {
                        right = x;
                     }
                     break;
                  }

                  if (x == xl) {
                     break;
                  }

                  x--;
               }
            }

            if (gap == want) {
               break;
            }

            gap++;
         }
      }

      gap = xr - (right + 1);
      want = MathKt.roundToInt((float)16 * s);
      Checks.check$default(
         c,
         "padding @${var15 * 100 / 96}%: the right-hand time label ends $gap px inside the BODY's right edge (16 dp = $want px; the flare of $f px is outside the body and does not push anything)",
         Math.abs(gap - want) <= 3,
         null,
         4,
         null
      );
   }
}

fun `morphGeometry$steps`(sim: IslandSim, ms: Long, stepMs: Long): Long {
   var changedAt: Long = -1L;
   var t: Long = 0L;

   while (t < ms) {
      val before: Int = sim.getSink().getBoxChanges();
      sim.setNow(sim.getNow() + stepMs);
      sim.getCore().advance();
      if (sim.getSink().getBoxChanges() != before && changedAt < 0L) {
         changedAt = sim.getNow();
      }

      t += stepMs;
   }

   return changedAt;
}

@JvmSynthetic
fun `morphGeometry$steps$default`(var0: IslandSim, var1: Long, var3: Long, var5: Int, var6: Any): Long {
   if ((var5 and 4) != 0) {
      var3 = 16L;
   }

   return morphGeometry$steps(var0, var1, var3);
}

fun `morphFollowsClock$worst`(times: ArrayList<java.lang.Double>, widths: ArrayList<java.lang.Double>, w0: Double, w1: Double, startMs: Double): Double {
   val var8: java.util.Iterator = (CollectionsKt.getIndices(times) as java.lang.Iterable).iterator();
   val var10000: java.lang.Double;
   if (!var8.hasNext()) {
      var10000 = null;
   } else {
      val i: Int = (var8 as IntIterator).nextInt();
      var var11: Double = Math.abs(
         (widths.get(i) as java.lang.Number).doubleValue()
            - (
               w0
                  + (w1 - w0)
                     * IslandSpring.step$default(IslandSpring.INSTANCE, (times.get(i) as java.lang.Number).doubleValue() - startMs, 0.0F, 0.0F, 6, null)
            )
      );

      while (var8.hasNext()) {
         val ix: Int = (var8 as IntIterator).nextInt();
         var11 = Math.max(
            var11,
            Math.abs(
               (widths.get(ix) as java.lang.Number).doubleValue()
                  - (
                     w0
                        + (w1 - w0)
                           * IslandSpring.step$default(IslandSpring.INSTANCE, (times.get(ix) as java.lang.Number).doubleValue() - startMs, 0.0F, 0.0F, 6, null)
                  )
            )
         );
      }

      var10000 = var11;
   }

   return var10000 ?: 999.0;
}

fun `shimmerChecks$snapshot`(sim: IslandSim): IntArray {
   val a: IntArray = new int[sim.getSink().getW() * sim.getSink().getH()];
   var y: Int = 0;

   for (int var3 = sim.getSink().getH(); y < var3; y++) {
      var x: Int = 0;

      for (int var5 = sim.getSink().getW(); x < var5; x++) {
         a[y * sim.getSink().getW() + x] = sim.getSink().pixel(x, y);
      }
   }

   return a;
}
