package com.auralys.desktop.poster

import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.Updater
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.CanvasKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageBitmapKt
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.font.FontFamily.Resolver
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.LayoutDirection
import com.auralys.desktop.island.Checks
import com.auralys.desktop.island.IslandDevKt
import java.awt.image.BufferedImage
import java.io.ByteArrayInputStream
import java.io.File
import java.util.ArrayList
import java.util.Arrays
import javax.imageio.ImageIO
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Ref.LongRef
import kotlin.jvm.internal.Ref.ObjectRef
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.Data
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image
import org.jetbrains.skia.Bitmap.Companion

public fun posterTest() {
   System.out.println("=== POSTER TEST: layouts, picture and export (no window, no data folder) ===");
   IslandDevKt.devData();
   val c: Checks = new Checks();
   layoutChecks(c);
   geometryChecks(c);
   brushChecks(c);
   cutoutCacheChecks(c);
   exportChecks(c);
   pictureChecks(c);
   cacheChecks(c);
   brushFrameChecks(c);
   fxChecks(c);
   cardAndStickerChecks(c);
   c.done("POSTER TEST");
   throw new KotlinNothingValueException();
}

private fun layoutChecks(c: Checks) {
   var allCounts: Boolean = true;
   var allInside: Boolean = true;
   var allBig: Boolean = true;
   var worst: java.lang.String = "";

   for (PosterLayout layout : PosterLayout.getEntries()) {
      for (int n = 1; n < 6; n++) {
         val var8: java.util.List = PosterLayouts.INSTANCE.poses(n, it);
         if (var8.size() != it) {
            allCounts = false;
         }

         for (CardPose p : poses) {
            if (`destination$iv$iv`.getX() < 0.0F
               || `destination$iv$iv`.getX() > 1080.0F
               || `destination$iv$iv`.getY() < 0.0F
               || `destination$iv$iv`.getY() > 1920.0F) {
               allInside = false;
            }

            if (`destination$iv$iv`.getScale() < 0.45F || `destination$iv$iv`.getScale() > 1.2F) {
               allBig = false;
            }

            val `$i$f$mapTo`: FloatArray = PosterGeometry.INSTANCE.corners(`destination$iv$iv`);

            for (int i = 0; i < 4; i++) {
               val `item$iv$iv`: Float = `$i$f$mapTo`[`$i$f$map` * 2];
               val it: Float = `$i$f$mapTo`[`$i$f$map` * 2 + 1];
               if (`item$iv$iv` < -80.0F || `item$iv$iv` > 1160.0F || `$i$f$mapTo`[`$i$f$map` * 2 + 1] < -80.0F || `$i$f$mapTo`[`$i$f$map` * 2 + 1] > 2000.0F) {
                  allInside = false;
                  worst = "$n/$it corner ($`item$iv$iv`, $it)";
               }
            }
         }
      }
   }

   Checks.check$default(c, "layouts: every layout gives 1..5 poses for 1..5 songs", allCounts, null, 4, null);
   c.check("layouts: every pose and every card corner is on the poster (within 80 px)", allInside, worst);
   Checks.check$default(c, "layouts: card scales are readable (0.45 .. 1.2)", allBig, null, 4, null);
   Checks.check$default(
      c,
      "layouts: a count outside 1..5 is held to the range",
      PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, 0).size() == 1 && PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, 9).size() == 5,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "layouts: posesFor is the same list",
      PosterModelKt.posesFor(PosterLayout.DERET, 4) == PosterLayouts.INSTANCE.poses(PosterLayout.DERET, 4),
      null,
      4,
      null
   );
   var var23: java.lang.Iterable = (new IntRange(3, 4)) as java.lang.Iterable;
   var var65: Boolean;
   if (var23 is java.util.Collection && (var23 as java.util.Collection).isEmpty()) {
      var65 = 1;
   } else {
      val var30: java.util.Iterator = var23.iterator();

      while (true) {
         if (!var30.hasNext()) {
            var65 = 1;
            break;
         }

         val var46: java.lang.Iterable = PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, (var30 as IntIterator).nextInt());
         if (var46 is java.util.Collection && (var46 as java.util.Collection).isEmpty()) {
            var65 = (boolean)1;
         } else {
            label230: {
               for (Object element$iv : $this$all$iv) {
                  if (!(Math.abs((var55 as CardPose).getX() - 540.0F) > 150.0F)) {
                     var65 = (boolean)0;
                     break label230;
                  }
               }

               var65 = (boolean)1;
            }
         }

         if (!var65) {
            var65 = 0;
            break;
         }
      }
   }

   Checks.check$default(c, "layouts: ORBIT with 3 or 4 cards keeps the middle free", (boolean)var65, null, 4, null);
   var23 = PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, 5);
   if (var23 is java.util.Collection && (var23 as java.util.Collection).isEmpty()) {
      var65 = 0;
   } else {
      val var31: Int = 0;

      for (Object element$ivx : var23) {
         if (Math.abs((`element$ivx` as CardPose).getX() - 540.0F) < 40.0F) {
            if (++var31 < 0) {
               CollectionsKt.throwCountOverflow();
            }
         }
      }

      var65 = var31;
   }

   Checks.check$default(c, "layouts: ORBIT with 5 cards has one behind the head", var65 == 1, null, 4, null);
   var var25: Boolean = true;

   for (PosterLayout layout : CollectionsKt.listOf(new PosterLayout[]{PosterLayout.DERET, PosterLayout.TUMPUK})) {
      for (int n = 1; n < 6; n++) {
         val var48: java.lang.Iterable = PosterLayouts.INSTANCE.poses(var33, var38);
         val var56: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var48, 10));

         for (Object item$iv$iv : $this$map$iv) {
            var56.add((`item$iv$iv` as CardPose).getX());
         }

         if (Math.abs(CollectionsKt.averageOfFloat(var56 as java.util.List) - 540.0) > 25.0) {
            var25 = false;
         }
      }
   }

   for (int n = 1; n < 6; n++) {
      val var34: java.lang.Iterable = PosterLayouts.INSTANCE.poses(PosterLayout.KOLOM, var29);
      val var45: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var34, 10));

      for (Object item$iv$iv : $this$map$iv) {
         var45.add((var54 as CardPose).getY());
      }

      if (Math.abs(CollectionsKt.averageOfFloat(var45 as java.util.List) - 960.0) > 25.0) {
         var25 = false;
      }
   }

   Checks.check$default(c, "layouts: DERET and TUMPUK are centred sideways, KOLOM is centred up and down", var25, null, 4, null);
   val var35: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 4, PosterLayout.TUMPUK, null, false, 8, null);
   Checks.check$default(c, "layouts: a state with songs gets one pose each", var35.getPoses().size() == 4 && var35.getSongs().size() == 4, null, 4, null);
}

private fun near(a: Float, b: Float, eps: Float = 0.05F): Boolean {
   return Math.abs(a - b) <= eps;
}

@JvmSynthetic
fun `near$default`(var0: Float, var1: Float, var2: Float, var3: Int, var4: Any): Boolean {
   if ((var3 and 4) != 0) {
      var2 = 0.05F;
   }

   return near(var0, var1, var2);
}

private fun geometryChecks(c: Checks) {
   val flat: CardPose = new CardPose(300.0F, 500.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null);
   val m: FloatArray = PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, flat, 0.0F, 0.0F, 6, null);
   val var3: Pair = PosterGeometry.INSTANCE.map(m, 0.0F, 0.0F);
   val cx: Float = (var3.component1() as java.lang.Number).floatValue();
   val cy: Float = (var3.component2() as java.lang.Number).floatValue();
   val var6: Pair = PosterGeometry.INSTANCE.map(m, 220.0F, 330.0F);
   val ex: Float = (var6.component1() as java.lang.Number).floatValue();
   val ey: Float = (var6.component2() as java.lang.Number).floatValue();
   c.check(
      "geometry: a flat card maps its centre to its place and its corner by plain addition",
      near$default(cx, 300.0F, 0.0F, 4, null)
         && near$default(cy, 500.0F, 0.0F, 4, null)
         && near$default(ex, 520.0F, 0.0F, 4, null)
         && near$default(ey, 830.0F, 0.0F, 4, null),
      "$cx,$cy $ex,$ey"
   );
   val turned: Pair = PosterGeometry.INSTANCE
      .map(
         PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, new CardPose(300.0F, 500.0F, 0.0F, 90.0F, 0.0F, 0.0F, 0.0F, 116, null), 0.0F, 0.0F, 6, null),
         220.0F,
         0.0F
      );
   c.check(
      "geometry: a rotation of 90 degrees turns clockwise on the screen",
      near$default((turned.getFirst() as java.lang.Number).floatValue(), 300.0F, 0.0F, 4, null)
         && near$default((turned.getSecond() as java.lang.Number).floatValue(), 720.0F, 0.0F, 4, null),
      "${turned.getFirst()},${turned.getSecond()}"
   );
   val scaled: Pair = PosterGeometry.INSTANCE
      .map(
         PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, new CardPose(540.0F, 960.0F, 0.5F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null), 0.0F, 0.0F, 6, null),
         220.0F,
         0.0F
      );
   Checks.check$default(
      c,
      "geometry: scale halves the distances",
      near$default((scaled.getFirst() as java.lang.Number).floatValue(), 650.0F, 0.0F, 4, null)
         && near$default((scaled.getSecond() as java.lang.Number).floatValue(), 960.0F, 0.0F, 4, null),
      null,
      4,
      null
   );
   val ty: FloatArray = PosterGeometry.INSTANCE.corners(new CardPose(540.0F, 960.0F, 0.0F, 0.0F, 0.0F, 25.0F, 0.0F, 92, null));
   c.check(
      "geometry: tiltY > 0 turns the right edge away (it looks shorter)", ty[5] - ty[3] < ty[7] - ty[1] - 5.0F, "left ${ty[7] - ty[1]} right ${ty[5] - ty[3]}"
   );
   val tx: FloatArray = PosterGeometry.INSTANCE.corners(new CardPose(540.0F, 960.0F, 0.0F, 0.0F, 25.0F, 0.0F, 0.0F, 108, null));
   c.check(
      "geometry: tiltX > 0 turns the top edge away (it looks narrower)", tx[2] - tx[0] < tx[4] - tx[6] - 5.0F, "top ${tx[2] - tx[0]} bottom ${tx[4] - tx[6]}"
   );
   val tilted: CardPose = new CardPose(400.0F, 700.0F, 0.8F, 7.0F, 10.0F, 22.0F, 0.0F, 64, null);
   val tm: FloatArray = PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, tilted, 0.0F, 0.0F, 6, null);
   val inv: FloatArray = PosterGeometry.INSTANCE.invert(tm);
   var roundTrip: Boolean = inv != null;
   if (inv != null) {
      for (Pair var42 : CollectionsKt.listOf(
         new Pair[]{TuplesKt.to(0.0F, 0.0F), TuplesKt.to(100.0F, -150.0F), TuplesKt.to(-200.0F, 300.0F), TuplesKt.to(210.0F, 320.0F)}
      )) {
         val hy: Float = (var42.component1() as java.lang.Number).floatValue();
         val corner: Float = (var42.component2() as java.lang.Number).floatValue();
         val two: Pair = PosterGeometry.INSTANCE.map(tm, hy, corner);
         val unknown: Pair = PosterGeometry.INSTANCE
            .map(inv, (two.component1() as java.lang.Number).floatValue(), (two.component2() as java.lang.Number).floatValue());
         if (!near(hy, (unknown.component1() as java.lang.Number).floatValue(), 0.1F)
            || !near(corner, (unknown.component2() as java.lang.Number).floatValue(), 0.1F)) {
            roundTrip = false;
         }
      }
   }

   Checks.check$default(c, "geometry: the inverse matrix brings a point back to the card's plane", roundTrip, null, 4, null);
   val var41: Pair = PosterGeometry.INSTANCE.map(tm, 0.0F, 0.0F);
   val var43: Float = (var41.component1() as java.lang.Number).floatValue();
   val var44: Float = (var41.component2() as java.lang.Number).floatValue();
   Checks.check$default(
      c,
      "geometry: the centre of a tilted card is on it, a far point is not",
      PosterGeometry.INSTANCE.hit(tilted, var43, var44) && !PosterGeometry.INSTANCE.hit(tilted, var43 + 900.0F, var44),
      null,
      4,
      null
   );
   val var45: Pair = PosterGeometry.INSTANCE.map(PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, flat, 0.0F, 0.0F, 6, null), 218.0F, 328.0F);
   Checks.check$default(
      c,
      "geometry: the rounded corner is off the card, the straight edge is on it",
      !PosterGeometry.INSTANCE.hit(flat, (var45.getFirst() as java.lang.Number).floatValue(), (var45.getSecond() as java.lang.Number).floatValue())
         && PosterGeometry.INSTANCE.hit(flat, 515.0F, 500.0F),
      null,
      4,
      null
   );
   val var46: java.util.List = CollectionsKt.listOf(
      new CardPose[]{
         new CardPose(300.0F, 500.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null), new CardPose(320.0F, 520.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null)
      }
   );
   Checks.check$default(
      c,
      "geometry: the last card (drawn on top) wins the hit",
      PosterGeometry.INSTANCE.hitCard(var46, 310.0F, 510.0F) == 1 && PosterGeometry.INSTANCE.hitCard(var46, 900.0F, 1800.0F) == -1,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "geometry: clock",
      PosterGeometry.INSTANCE.clock(0) == "0:00"
         && PosterGeometry.INSTANCE.clock(187) == "3:07"
         && PosterGeometry.INSTANCE.clock(3600) == "60:00"
         && PosterGeometry.INSTANCE.clock(-5) == "0:00",
      null,
      4,
      null
   );
   val var49: java.lang.Iterable = RangesKt.until(0, 60) as java.lang.Iterable;
   val var60: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var49, 10));
   val `$i$f$mapTo`: java.util.Iterator = var49.iterator();

   while ($i$f$mapTo.hasNext()) {
      var60.add("id${(`$i$f$mapTo` as IntIterator).nextInt()}");
   }

   val var48: java.util.List = var60 as java.util.List;
   var `$this$map$ivx`: java.lang.Iterable = var60 as java.util.List;
   var `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var60 as java.util.List, 10));

   for (Object item$iv$iv : $this$map$ivx) {
      `destination$iv$ivx`.add(PosterGeometry.INSTANCE.progressOf(`item$iv$iv` as java.lang.String));
   }

   val var50: java.util.List = `destination$iv$ivx` as java.util.List;
   `$this$map$ivx` = `destination$iv$ivx` as java.util.List;
   var var10000: Boolean;
   if (`destination$iv$ivx` as java.util.List is java.util.Collection && ((`destination$iv$ivx` as java.util.List) as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label206: {
         for (Object element$iv : $this$map$ivx) {
            val var66: Float = (var63 as java.lang.Number).floatValue();
            if (!(0.2F <= var66) || !(var66 <= 0.7F)) {
               var10000 = false;
               break label206;
            }
         }

         var10000 = true;
      }
   }

   var var10001: java.lang.String;
   var var10002: Boolean;
   label115: {
      var75 = c;
      var10001 = "geometry: a song's progress is fixed, 0.2 to 0.7, and differs between songs";
      if (var10000) {
         `$this$map$ivx` = var48;
         `destination$iv$ivx` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var48, 10));

         for (Object item$iv$iv : $this$map$ivx) {
            `destination$iv$ivx`.add(PosterGeometry.INSTANCE.progressOf(var71 as java.lang.String));
         }

         val var40: java.util.List = `destination$iv$ivx` as java.util.List;
         var75 = c;
         var10001 = "geometry: a song's progress is fixed, 0.2 to 0.7, and differs between songs";
         if (var50 == var40 && CollectionsKt.toSet(var50).size() > 10) {
            var10002 = true;
            break label115;
         }
      }

      var10002 = false;
   }

   Checks.check$default(var75, var10001, var10002, null, 4, null);
   val var55: PosterSong = new PosterSong("zz", "t", "a", null, 0);
   val var59: Int = PosterGeometry.INSTANCE.shownDuration(var55);
   Checks.check$default(
      c,
      "geometry: an unknown length is shown as a fixed 2:40 to 4:10",
      160 <= var59
         && var59 < 251
         && PosterGeometry.INSTANCE.shownDuration(var55) == PosterGeometry.INSTANCE.shownDuration(var55)
         && PosterGeometry.INSTANCE.shownDuration(new PosterSong("x", "t", "a", null, 200)) == 200,
      null,
      4,
      null
   );
}

private fun fullMask(w: Int, h: Int, value: Int): PosterPhoto {
   var var3: Int = 0;
   var var4: Int = w * h;

   val var5: IntArray;
   for (var5 = new int[w * h]; var3 < var4; var3++) {
      var5[var3] = -13408615;
   }

   val var10000: Photo = new Photo(w, h, var5);
   var3 = 0;
   var4 = w * h;
   val var17: ByteArray = new byte[w * h];

   for (; var3 < var4; var3++) {
      var17[var3] = (byte)value;
   }

   return new PosterPhoto(var10000, var17);
}

private fun at(p: PosterPhoto, x: Int, y: Int): Int {
   return p.getAlpha()[y * p.getW() + x] and 255;
}

private fun brushChecks(c: Checks) {
   val p: PosterPhoto = fullMask(300, 200, 255);
   var var10000: ByteArray = p.getAlpha();
   var10000 = Arrays.copyOf(var10000, var10000.length);
   val v0: Int = p.getVersion();
   p.beginStroke();
   p.dab(100.0F, 100.0F, 30.0F, 1.0F, false);
   Checks.check$default(c, "brush: an erase dab clears the middle", at(p, 100, 100) == 0 && at(p, 110, 105) == 0, null, 4, null);
   Checks.check$default(
      c, "brush: an erase dab leaves what is outside the radius", at(p, 140, 100) == 255 && at(p, 100, 140) == 255 && at(p, 5, 5) == 255, null, 4, null
   );
   Checks.check$default(c, "brush: a dab bumps the version", p.getVersion() == v0 + 1, null, 4, null);
   Checks.check$default(c, "brush: a stroke is not undoable before it ends", !p.getCanUndo(), null, 4, null);
   p.endStroke();
   Checks.check$default(c, "brush: a finished stroke is undoable", p.getCanUndo(), null, 4, null);
   Checks.check$default(
      c,
      "brush: undo brings the mask back exactly",
      p.undo() && Arrays.equals(p.getAlpha(), var10000) && !p.getCanUndo() && p.getVersion() == v0 + 2,
      null,
      4,
      null
   );
   Checks.check$default(c, "brush: undo with nothing to undo says so", !p.undo(), null, 4, null);
   val soft: PosterPhoto = fullMask(200, 200, 255);
   soft.beginStroke();
   soft.dab(100.0F, 100.0F, 50.0F, 0.3F, false);
   soft.endStroke();
   val mid: Int = at(soft, 135, 100);
   c.check("brush: a soft edge is neither cleared nor untouched", 1 <= mid && mid < 255 && at(soft, 100, 100) == 0 && at(soft, 155, 100) == 255, "mid $mid");
   var mono: Boolean = true;
   var last: Int = -1;

   for (int x = 100; x < 151; x++) {
      val half: Int = at(soft, empty, 100);
      if (half < last) {
         mono = false;
      }

      last = half;
   }

   Checks.check$default(c, "brush: the soft edge rises steadily from the middle outwards", mono, null, 4, null);
   val var30: PosterPhoto = fullMask(200, 200, 0);
   var30.beginStroke();
   var30.dab(60.0F, 60.0F, 25.0F, 1.0F, true);
   var30.endStroke();
   Checks.check$default(c, "brush: a restore dab brings the subject back", at(var30, 60, 60) == 255 && at(var30, 60, 120) == 0, null, 4, null);
   val var31: PosterPhoto = fullMask(100, 100, 100);
   var31.beginStroke();
   var31.dab(50.0F, 50.0F, 20.0F, 1.0F, true);
   var31.dab(50.0F, 50.0F, 8.0F, 1.0F, false);
   var31.endStroke();
   Checks.check$default(
      c,
      "brush: restore raises to full, erase lowers to nothing",
      at(var31, 50, 50) == 0 && at(var31, 62, 50) == 255 && at(var31, 95, 95) == 100,
      null,
      4,
      null
   );
   val rnd: PosterPhoto = fullMask(400, 300, 0);
   val snap: IntProgression = RangesKt.step(RangesKt.until(0, 400) as IntProgression, 3);
   var seed: Int = snap.getFirst();
   val hist: Int = snap.getLast();
   val undone: Int = snap.getStep();
   if (undone > 0 && seed <= hist || undone < 0 && hist <= seed) {
      while (true) {
         val r: IntProgression = RangesKt.step(RangesKt.until(0, 300) as IntProgression, 5);
         var original: Int = r.getFirst();
         val mask2: Int = r.getLast();
         val d: Int = r.getStep();
         if (d > 0 && original <= mask2 || d < 0 && mask2 <= original) {
            while (true) {
               rnd.getAlpha()[original * 400 + seed] = (byte)(seed * 7 + original * 13 and 255);
               if (original == mask2) {
                  break;
               }

               original += d;
            }
         }

         if (seed == hist) {
            break;
         }

         seed += undone;
      }
   }

   var10000 = rnd.getAlpha();
   var10000 = Arrays.copyOf(var10000, var10000.length);
   val var33: LongRef = new LongRef();
   var33.element = 99L;
   rnd.beginStroke();
   val var34: Byte = 60;

   for (int var36 = 0; var36 < var34; var36++) {
      rnd.dab(
         brushChecks$next(var33) * 420.0F - 10.0F,
         brushChecks$next(var33) * 320.0F - 10.0F,
         5.0F + brushChecks$next(var33) * 40.0F,
         brushChecks$next(var33),
         brushChecks$next(var33) > 0.5F
      );
   }

   rnd.endStroke();
   Checks.check$default(c, "brush: the 60 random dabs changed the mask", !Arrays.equals(rnd.getAlpha(), var10000), null, 4, null);
   rnd.undo();
   Checks.check$default(
      c, "brush: one undo restores 60 random dabs (edges of the photo included) exactly", Arrays.equals(rnd.getAlpha(), var10000), null, 4, null
   );
   val var35: PosterPhoto = fullMask(120, 120, 255);
   var var37: Int = 35;

   for (int var39 = 0; var39 < undone; var39++) {
      var35.beginStroke();
      var35.dab(10.0F + (float)var39 * 3.0F, 60.0F, 6.0F, 1.0F, false);
      var35.endStroke();
   }

   var37 = 0;

   while (hist.undo()) {
      var37++;
   }

   c.check("brush: the history keeps the last 30 strokes", var37 == 30, "undone $var37");
   val var40: PosterPhoto = fullMask(200, 150, 255);
   var10000 = var40.getAlpha();
   var10000 = Arrays.copyOf(var10000, var10000.length);
   var40.beginStroke();
   var40.dab(50.0F, 50.0F, 30.0F, 1.0F, false);
   var40.endStroke();
   var40.beginStroke();
   var40.dab(120.0F, 90.0F, 30.0F, 1.0F, false);
   var40.endStroke();
   var40.resetMask();
   Checks.check$default(
      c, "brush: resetMask returns to the cut-out and forgets the strokes", Arrays.equals(var40.getAlpha(), var10000) && !var40.getCanUndo(), null, 4, null
   );
   var var44: Int = 0;

   val v: ByteArray;
   for (v = new byte[30000]; var44 < 30000; var44++) {
      v[var44] = (byte)(var44 % 251);
   }

   var var10002: Boolean;
   var var10003: java.lang.String;
   label183: {
      var40.setMask(v);
      var40.beginStroke();
      var40.dab(50.0F, 50.0F, 30.0F, 1.0F, false);
      var40.endStroke();
      var40.resetMask();
      Checks.check$default(c, "brush: setMask makes the new mask what resetMask returns to", Arrays.equals(var40.getAlpha(), v), null, 4, null);
      var45 = fullMask(500, 400, 255);
      var46 = var45.getVersion();
      var45.dab(100.0F, 100.0F, 10.0F, 1.0F, false);
      var45.dab(160.0F, 120.0F, 10.0F, 1.0F, false);
      val rect: IntArray = var45.dirtySince(var46);
      var10002 = rect != null && rect.length == 4 && rect[0] <= 90 && rect[1] <= 90 && rect[2] >= 171 && rect[3] >= 131 && rect[2] < 200 && rect[3] < 160;
      if (rect != null) {
         var10003 = ArraysKt.joinToString$default(rect, ",", null, null, 0, null, null, 62, null);
         if (var10003 != null) {
            break label183;
         }
      }

      var10003 = "null";
   }

   c.check("dirty: after two dabs the log gives one rectangle round both", var10002, var10003);
   val var63: IntArray = var45.dirtySince(var45.getVersion());
   Checks.check$default(c, "dirty: nothing changed since now", var63.length == 0, null, 4, null);
   val var64: IntArray = var45.dirtySince(var46 + 1);
   Checks.check$default(c, "dirty: a reader that is behind a different version gets only what is newer", var64.length == 4 && var64[0] >= 140, null, 4, null);
   Checks.check$default(c, "dirty: a version the log never saw means 'rebuild everything'", var45.dirtySince(-50) == null, null, 4, null);
   var45.resetMask();
   val var65: IntArray = var45.dirtySince(var46);
   Checks.check$default(c, "dirty: resetMask dirties the whole photo", var65[0] == 0 && var65[1] == 0 && var65[2] == 500 && var65[3] == 400, null, 4, null);
   val big: PosterPhoto = fullMask(500, 400, 255);
   val var48: Short = 600;

   for (int var51 = 0; var51 < var48; var51++) {
      big.dab(10.0F + (float)(var51 % 400), 10.0F + (float)(var51 % 300), 3.0F, 1.0F, false);
   }

   Checks.check$default(
      c,
      "dirty: a reader more than 512 changes behind is told to rebuild everything",
      big.dirtySince(0) == null && big.dirtySince(big.getVersion() - 3) != null,
      null,
      4,
      null
   );
   val var49: PosterPhoto = fullMask(300, 300, 255);
   var49.beginStroke();
   var49.dab(150.0F, 150.0F, 20.0F, 1.0F, false);
   var49.endStroke();
   val var52: Int = var49.getVersion();
   var49.undo();
   val var66: IntArray = var49.dirtySince(var52);
   Checks.check$default(
      c, "dirty: an undo dirties the tiles it put back", var66.length == 4 && var66[0] <= 150 && var66[2] >= 150 && var66[2] - var66[0] < 300, null, 4, null
   );
}

private fun pngOf(img: Image): ByteArray {
   val var10000: Data = Image.encodeToData$default(img, EncodedImageFormat.PNG, 0, 0, 6, null);
   return var10000.getBytes();
}

private fun cutoutCacheChecks(c: Checks) {
   val p: PosterPhoto = PosterSamples.INSTANCE.syntheticPhoto(540, 960);
   val layer: CutoutLayer = new CutoutLayer(p);
   Checks.check$default(c, "cut-out: nothing is built before it is asked for", !layer.getHasBuilt() && layer.sync() == null, null, 4, null);
   layer.buildFull();
   c.check(
      "cut-out: a full build converts every pixel once",
      layer.sync() != null && layer.getConverted().get() == 518400L && layer.getFullBuilds().get() == 1L,
      "converted ${layer.getConverted().get()}"
   );
   layer.sync();
   Checks.check$default(c, "cut-out: with no change to the mask nothing is converted", layer.getConverted().get() == 518400L, null, 4, null);
   val c0: Long = layer.getConverted().get();
   p.beginStroke();
   p.dab(270.0F, 600.0F, 20.0F, 0.5F, false);
   p.endStroke();
   val afterDab: Image = layer.sync();
   val delta: Long = layer.getConverted().get() - c0;
   c.check(
      "cut-out: one brush dab converts only its own rectangle (a few thousand pixels, not 518400)", 1L <= delta && delta < 2402L, "converted $delta pixels"
   );
   Checks.check$default(c, "cut-out: and that is under 0.5 percent of the photo", delta * 200L < 518400L, null, 4, null);
   val fresh: CutoutLayer = new CutoutLayer(p);
   fresh.buildFull();
   val freshImage: Image = fresh.sync();
   Checks.check$default(
      c,
      "cut-out: the updated bitmap equals a fresh full build, byte for byte",
      afterDab != null && freshImage != null && Arrays.equals(pngOf(afterDab), pngOf(freshImage)),
      null,
      4,
      null
   );
   val var10000: Image = layer.sync();
   val baseImage: ByteArray = pngOf(var10000);
   p.beginStroke();

   for (int k = 0; k < 15; k++) {
      p.dab(200.0F + (float)c1 * 8.0F, 400.0F + (float)c1 * 9.0F, 25.0F, 0.7F, c1 % 5 == 4);
   }

   p.endStroke();
   layer.sync();
   val var27: Long = layer.getConverted().get();
   p.undo();
   val undone: Image = layer.sync();
   val undoDelta: Long = layer.getConverted().get() - var27;
   c.check("cut-out: an undo converts only the tiles it restored", 1L <= undoDelta && undoDelta < 518400L / (long)4, "converted $undoDelta");
   Checks.check$default(
      c, "cut-out: after the undo the bitmap is what it was before the stroke", undone != null && Arrays.equals(pngOf(undone), baseImage), null, 4, null
   );
   val c2: Long = layer.getConverted().get();
   p.resetMask();
   layer.sync();
   Checks.check$default(c, "cut-out: resetMask converts the whole photo again", layer.getConverted().get() - c2 == 518400L, null, 4, null);
   val var28: Companion = Bitmap.Companion;
   val var10001: Image = layer.sync();
   val bm: Bitmap = var28.makeFromImage(var10001);
   val inside: Int = bm.getColor(270, 700);
   val outside: Int = bm.getColor(5, 5);
   c.check(
      "cut-out: inside the person the pixel is solid, outside it is clear",
      inside ushr 24 == 255 && outside ushr 24 == 0,
      "inside ${Integer.toHexString(inside)} outside ${Integer.toHexString(outside)}"
   );
   val sh: SilhouetteShadow = new SilhouetteShadow();
   val s1: Image = sh.get(p, 1.0F, 0.0F, 0.0F, 6);
   sh.get(p, 1.0F, 0.0F, 0.0F, 6);
   Checks.check$default(c, "cut-out: the shadow of the person is built once for one state", s1 != null && sh.getBuilds() == 1, null, 4, null);
   p.beginStroke();
   p.dab(270.0F, 700.0F, 40.0F, 1.0F, false);
   p.endStroke();
   sh.get(p, 1.0F, 0.0F, 0.0F, 6);
   sh.get(p, 1.0F, 10.0F, 0.0F, 6);
   Checks.check$default(c, "cut-out: the shadow is rebuilt when the mask or the photo's place changes", sh.getBuilds() == 3, null, 4, null);
   Checks.check$default(
      c, "cut-out: a photo with no subject has no shadow", new SilhouetteShadow().get(fullMask(100, 100, 0), 1.0F, 0.0F, 0.0F, 6) == null, null, 4, null
   );
   sh.close();
   layer.close();
   fresh.close();
}

private fun decode(png: ByteArray): BufferedImage {
   return ImageIO.read(new ByteArrayInputStream(png));
}

private fun rgb(img: BufferedImage, x: Int, y: Int): Triple<Int, Int, Int> {
   val it: Int = img.getRGB(x, y);
   return new Triple(it shr 16 and 255, it shr 8 and 255, it and 255);
}

private fun exportChecks(c: Checks) {
   val photo: PosterPhoto = PosterSamples.INSTANCE.syntheticPhoto(540, 960);
   val st: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, photo, false, 8, null);
   val t0: Long = System.nanoTime();
   val a: ByteArray = PosterExport.INSTANCE.renderPng(st);
   val cold: Long = (System.nanoTime() - t0) / 1000000;
   val t1: Long = System.nanoTime();
   val b: ByteArray = PosterExport.INSTANCE.renderPng(st);
   val warm: Long = (System.nanoTime() - t1) / 1000000;
   val img: BufferedImage = decode(a);
   c.check("export: the PNG is 1080 x 1920", img.getWidth() == 1080 && img.getHeight() == 1920, "${img.getWidth()} x ${img.getHeight()}");
   c.check("export: the same state gives the same bytes", Arrays.equals(a, b), "${a.length} vs ${b.length} bytes");
   System.out.println("INFO  export of 5 songs with a photo ($cold ms the first time in this process, $warm ms the second), ${a.length / 1024} KB");
   c.check("export: 5 songs with a photo take under 15 s the first time and under 6 s after (this PC)", cold < 15000L && warm < 6000L, "cold $cold warm $warm");
   st.setSelected(2);
   Checks.check$default(c, "export: the outline of a selected card is never in the file", Arrays.equals(PosterExport.INSTANCE.renderPng(st), a), null, 4, null);
   st.setSelected(-1);
   val moved: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, photo, false, 8, null);
   moved.getPoses()
      .set(
         0,
         CardPose.copy$default(
            moved.getPoses().get(0) as CardPose, (moved.getPoses().get(0) as CardPose).getX() + 60.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 126, null
         )
      );
   Checks.check$default(c, "export: moving a card changes the picture", !Arrays.equals(PosterExport.INSTANCE.renderPng(moved), a), null, 4, null);
   val tinted: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, photo, false, 8, null);
   tinted.setGlowTint-Y2TPw74(Color.box-impl(ColorKt.Color(4294921581L)));
   Checks.check$default(c, "export: the glow colour changes the picture", !Arrays.equals(PosterExport.INSTANCE.renderPng(tinted), a), null, 4, null);
   val dark: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, photo, false, 8, null);
   dark.setDim(0.5F);
   Checks.check$default(c, "export: dimming changes the picture", !Arrays.equals(PosterExport.INSTANCE.renderPng(dark), a), null, 4, null);
   val unmarked: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, photo, false, 8, null);
   unmarked.setShowMark(false);
   Checks.check$default(
      c,
      "export: the mark is part of every poster (showMark = false changes nothing)",
      Arrays.equals(PosterExport.INSTANCE.renderPng(unmarked), a),
      null,
      4,
      null
   );
   exportChecks$survives(c, "no photo", PosterTestKt::exportChecks$lambda$2);
   exportChecks$survives(c, "no covers (cards without a cover)", PosterTestKt::exportChecks$lambda$3);
   exportChecks$survives(c, "no covers on a photo", PosterTestKt::exportChecks$lambda$4);

   for (int n = 1; n < 6; n++) {
      for (PosterLayout layout : PosterLayout.getEntries()) {
         exportChecks$survives(c, "$file songs in $layout", PosterTestKt::exportChecks$lambda$5);
      }
   }

   exportChecks$survives(c, "no songs at all", PosterTestKt::exportChecks$lambda$6);
   exportChecks$survives(c, "songs but no poses", PosterTestKt::exportChecks$lambda$7);
   exportChecks$survives(c, "a card pushed far outside the poster", PosterTestKt::exportChecks$lambda$8);
   exportChecks$survives(c, "a 1 x 1 photo", PosterTestKt::exportChecks$lambda$9);
   exportChecks$survives(c, "a very wide photo", PosterTestKt::exportChecks$lambda$10);
   exportChecks$survives(c, "every setting at its limit", PosterTestKt::exportChecks$lambda$11);
   exportChecks$survives(c, "every setting at its lowest", PosterTestKt::exportChecks$lambda$12);
   exportChecks$survives(c, "empty and very long texts", PosterTestKt::exportChecks$lambda$13);
   exportChecks$survives(c, "a cut-out that is still running (empty mask)", PosterTestKt::exportChecks$lambda$14);
   val var22: File = new File(System.getProperty("java.io.tmpdir"), "poster-test-${System.nanoTime()}.png");
   PosterExport.INSTANCE.save(PosterSamples.state$default(PosterSamples.INSTANCE, 2, PosterLayout.ORBIT, null, false, 8, null), var22);
   Checks.check$default(
      c,
      "export: save writes the PNG and leaves no .part file behind",
      var22.isFile() && var22.length() > 1000L && !new File("${var22.getPath()}.part").exists(),
      null,
      4,
      null
   );
   var22.delete();
   Checks.check$default(
      c,
      "export: the file name has the date and time",
      new Regex("Auralys-Poster-\\d{8}-\\d{6}\\.png").matches(PosterExport.INSTANCE.defaultFileName()),
      null,
      4,
      null
   );
}

private fun pictureChecks(c: Checks) {
   val photo: PosterPhoto = PosterSamples.INSTANCE.syntheticPhoto(540, 960);
   val st: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 1, PosterLayout.ORBIT, photo, false, 8, null));
   val var3: Pair = PosterPhotoGeometry.INSTANCE.toPoster(270.0F, 768.0F, 540, 960, 1.0F, 0.0F, 0.0F);
   val px: Float = (var3.component1() as java.lang.Number).floatValue();
   val py: Float = (var3.component2() as java.lang.Number).floatValue();
   st.getPoses().set(0, new CardPose(px, py, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null));
   st.setShowMark(false);
   st.setGlow(0.0F);
   val with: BufferedImage = decode(PosterExport.INSTANCE.renderPng(st));
   val emptyMask: PosterState = PosterSamplesKt.clean(
      PosterSamples.state$default(PosterSamples.INSTANCE, 1, PosterLayout.ORBIT, new PosterPhoto(photo.getPhoto(), new byte[518400]), false, 8, null)
   );
   emptyMask.getPoses().set(0, new CardPose(px, py, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null));
   emptyMask.setShowMark(false);
   emptyMask.setGlow(0.0F);
   val without: BufferedImage = decode(PosterExport.INSTANCE.renderPng(emptyMask));
   val x: Int = (int)px;
   val y: Int = (int)py;
   val var11: Triple = rgb(with, x, y);
   val r1: Int = (var11.component1() as java.lang.Number).intValue();
   val g1: Int = (var11.component2() as java.lang.Number).intValue();
   val b1: Int = (var11.component3() as java.lang.Number).intValue();
   val var15: Triple = rgb(without, x, y);
   val r2: Int = (var15.component1() as java.lang.Number).intValue();
   val g2: Int = (var15.component2() as java.lang.Number).intValue();
   val b2: Int = (var15.component3() as java.lang.Number).intValue();
   c.check(
      "picture: where the person overlaps a card the person is on top",
      Math.abs(r1 - 93) < 30 && Math.abs(g1 - 52) < 30 && Math.abs(b1 - 30) < 30,
      "with mask rgb($r1, $g1, $b1)"
   );
   c.check(
      "picture: without the mask the same pixel is the card", Math.abs(r1 - r2) + Math.abs(g1 - g2) + Math.abs(b1 - b2) > 40, "without mask rgb($r2, $g2, $b2)"
   );
   val boxState: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, null, false, 8, null);
   val box: BufferedImage = decode(PosterExport.INSTANCE.renderPng$AuralysDesktop_app(boxState, 700, 500, false, 0, false, 2));
   val bg: Triple = rgb(box, 3, 3);
   c.check(
      "picture: in a wider box the sides are the app's background colour (not black)",
      bg == new Triple(245, 246, 248) && rgb(box, 690, 490) == bg,
      "corner $bg"
   );
   Checks.check$default(
      c, "picture: and the poster sits in the middle", !(rgb(box, 350, 250) == bg) && rgb(box, 150, 250) == bg && rgb(box, 550, 250) == bg, null, 4, null
   );
   val tall: BufferedImage = decode(PosterExport.INSTANCE.renderPng$AuralysDesktop_app(boxState, 400, 900, false, 0, false, 2));
   Checks.check$default(
      c,
      "picture: in a taller box the top and bottom are the background colour",
      rgb(tall, 200, 2) == new Triple(245, 246, 248) && rgb(tall, 200, 897) == new Triple(245, 246, 248) && !(rgb(tall, 200, 450) == new Triple(245, 246, 248)),
      null,
      4,
      null
   );
   val sel: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, null, false, 8, null);
   sel.setSelected(1);
   Checks.check$default(
      c,
      "picture: the preview draws the outline of the selected card when asked to",
      !Arrays.equals(
         PosterExport.INSTANCE.renderPng$AuralysDesktop_app(sel, 1080, 1920, false, 0, true, 2),
         PosterExport.INSTANCE.renderPng$AuralysDesktop_app(sel, 1080, 1920, false, 0, false, 2)
      ),
      null,
      4,
      null
   );
   val e: ByteArray = PosterExport.INSTANCE.renderPng(sel);
   sel.setSelected(-1);
   Checks.check$default(
      c, "picture: the export of a state with a selection equals the export without one", Arrays.equals(e, PosterExport.INSTANCE.renderPng(sel)), null, 4, null
   );
   val l0: ByteArray = PosterExport.INSTANCE
      .renderPng$AuralysDesktop_app(
         PosterSamples.state$default(
            PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, PosterSamples.syntheticPhoto$default(PosterSamples.INSTANCE, 0, 0, 3, null), false, 8, null
         ),
         1080,
         1920,
         false,
         0,
         false,
         3
      );
   val l1: ByteArray = PosterExport.INSTANCE
      .renderPng$AuralysDesktop_app(
         PosterSamples.state$default(
            PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, PosterSamples.syntheticPhoto$default(PosterSamples.INSTANCE, 0, 0, 3, null), false, 8, null
         ),
         1080,
         1920,
         false,
         1,
         false,
         3
      );
   val l2: ByteArray = PosterExport.INSTANCE
      .renderPng$AuralysDesktop_app(
         PosterSamples.state$default(
            PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, PosterSamples.syntheticPhoto$default(PosterSamples.INSTANCE, 0, 0, 3, null), false, 8, null
         ),
         1080,
         1920,
         false,
         2,
         false,
         3
      );
   Checks.check$default(
      c,
      "picture: levels 0, 1 and 2 all draw (and differ: the cheaper ones skip effects)",
      l0.length > 1000 && l1.length > 1000 && l2.length > 1000 && !Arrays.equals(l0, l1) && !Arrays.equals(l1, l2),
      null,
      4,
      null
   );
   val ex: ByteArray = PosterExport.INSTANCE
      .renderPng(
         PosterSamples.state$default(
            PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, PosterSamples.syntheticPhoto$default(PosterSamples.INSTANCE, 0, 0, 3, null), false, 8, null
         )
      );
   val prev: BufferedImage = decode(l0);
   val exi: BufferedImage = decode(ex);
   var diff: Long = 0L;
   val mean: IntProgression = RangesKt.step(RangesKt.until(0, 1920) as IntProgression, 7);
   var yy: Int = mean.getFirst();
   val var37: Int = mean.getLast();
   val var38: Int = mean.getStep();
   if (var38 > 0 && yy <= var37 || var38 < 0 && var37 <= yy) {
      while (true) {
         val var39: IntProgression = RangesKt.step(RangesKt.until(0, 1080) as IntProgression, 7);
         var xx: Int = var39.getFirst();
         val var41: Int = var39.getLast();
         val var42: Int = var39.getStep();
         if (var42 > 0 && xx <= var41 || var42 < 0 && var41 <= xx) {
            while (true) {
               val p: Int = prev.getRGB(xx, yy);
               val q: Int = exi.getRGB(xx, yy);
               diff += Math.abs((p shr 16 and 255) - (q shr 16 and 255))
                  + Math.abs((p shr 8 and 255) - (q shr 8 and 255))
                  + Math.abs((p and 255) - (q and 255));
               if (xx == var41) {
                  break;
               }

               xx += var42;
            }
         }

         if (yy == var37) {
            break;
         }

         yy += var38;
      }
   }

   val var10002: Boolean = diff / 'ꓔ' / 3.0 < 2.0;
   val var47: Array<Any> = new Object[]{(double)(diff / (long)'ꓔ') / 3.0};
   val var10003: java.lang.String = java.lang.String.format("mean difference %.2f", Arrays.copyOf(var47, var47.length));
   c.check("picture: the level 0 preview and the export are the same picture (mean difference under 2 of 255)", var10002, var10003);
}

private fun cacheChecks(c: Checks) {
   // $VF: Couldn't be decompiled
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   // java.lang.IllegalStateException: No common supertype for ternary expression
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.getExprType(FunctionExprent.java:223)
   //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.checkExprTypeBounds(FunctionExprent.java:371)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:140)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:121)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:114)
   //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:107)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:114)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
   //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
   //
   // Bytecode:
   // 000: getstatic com/auralys/desktop/poster/PosterSamples.INSTANCE Lcom/auralys/desktop/poster/PosterSamples;
   // 003: bipush 3
   // 004: getstatic com/auralys/desktop/poster/PosterLayout.ORBIT Lcom/auralys/desktop/poster/PosterLayout;
   // 007: aconst_null
   // 008: bipush 0
   // 009: bipush 8
   // 00b: aconst_null
   // 00c: invokestatic com/auralys/desktop/poster/PosterSamples.state$default (Lcom/auralys/desktop/poster/PosterSamples;ILcom/auralys/desktop/poster/PosterLayout;Lcom/auralys/desktop/poster/PosterPhoto;ZILjava/lang/Object;)Lcom/auralys/desktop/poster/PosterState;
   // 00f: astore 1
   // 010: new kotlin/jvm/internal/Ref$ObjectRef
   // 013: dup
   // 014: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
   // 017: astore 2
   // 018: new androidx/compose/ui/ImageComposeScene
   // 01b: dup
   // 01c: sipush 540
   // 01f: sipush 960
   // 022: fconst_1
   // 023: fconst_0
   // 024: bipush 2
   // 025: aconst_null
   // 026: invokestatic androidx/compose/ui/unit/DensityKt.Density$default (FFILjava/lang/Object;)Landroidx/compose/ui/unit/Density;
   // 029: aconst_null
   // 02a: ldc_w 2102470010
   // 02d: bipush 1
   // 02e: aload 1
   // 02f: aload 2
   // 030: invokedynamic invoke (Lcom/auralys/desktop/poster/PosterState;Lkotlin/jvm/internal/Ref$ObjectRef;)Lkotlin/jvm/functions/Function2; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/poster/PosterTestKt.cacheChecks$lambda$0 (Lcom/auralys/desktop/poster/PosterState;Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;, (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit; ]
   // 035: invokestatic androidx/compose/runtime/internal/ComposableLambdaKt.composableLambdaInstance (IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;
   // 038: checkcast kotlin/jvm/functions/Function2
   // 03b: bipush 8
   // 03d: aconst_null
   // 03e: invokespecial androidx/compose/ui/ImageComposeScene.<init> (IILandroidx/compose/ui/unit/Density;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 041: astore 3
   // 042: nop
   // 043: aload 3
   // 044: lconst_0
   // 045: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 048: pop
   // 049: aload 2
   // 04a: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 04d: dup
   // 04e: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 051: checkcast com/auralys/desktop/poster/PosterPainter
   // 054: invokevirtual com/auralys/desktop/poster/PosterPainter.getBaseBuilds ()I
   // 057: istore 4
   // 059: aload 0
   // 05a: ldc_w "repaint: the ground (photo, glow) is painted once for the first frame"
   // 05d: iload 4
   // 05f: bipush 1
   // 060: if_icmpne 067
   // 063: bipush 1
   // 064: goto 068
   // 067: bipush 0
   // 068: iload 4
   // 06a: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "builds \u0001" ]
   // 06f: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 072: aload 1
   // 073: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 076: bipush 0
   // 077: aload 1
   // 078: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 07b: bipush 0
   // 07c: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.get (I)Ljava/lang/Object;
   // 07f: checkcast com/auralys/desktop/poster/CardPose
   // 082: aload 1
   // 083: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 086: bipush 0
   // 087: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.get (I)Ljava/lang/Object;
   // 08a: checkcast com/auralys/desktop/poster/CardPose
   // 08d: invokevirtual com/auralys/desktop/poster/CardPose.getX ()F
   // 090: ldc 40.0
   // 092: fadd
   // 093: fconst_0
   // 094: fconst_0
   // 095: fconst_0
   // 096: fconst_0
   // 097: fconst_0
   // 098: fconst_0
   // 099: bipush 126
   // 09b: aconst_null
   // 09c: invokestatic com/auralys/desktop/poster/CardPose.copy$default (Lcom/auralys/desktop/poster/CardPose;FFFFFFFILjava/lang/Object;)Lcom/auralys/desktop/poster/CardPose;
   // 09f: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.set (ILjava/lang/Object;)Ljava/lang/Object;
   // 0a2: pop
   // 0a3: aload 3
   // 0a4: ldc2_w 16000000
   // 0a7: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 0aa: pop
   // 0ab: aload 1
   // 0ac: bipush 1
   // 0ad: invokevirtual com/auralys/desktop/poster/PosterState.setSelected (I)V
   // 0b0: aload 3
   // 0b1: ldc2_w 32000000
   // 0b4: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 0b7: pop
   // 0b8: aload 1
   // 0b9: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 0bc: bipush 2
   // 0bd: aload 1
   // 0be: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 0c1: bipush 2
   // 0c2: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.get (I)Ljava/lang/Object;
   // 0c5: checkcast com/auralys/desktop/poster/CardPose
   // 0c8: fconst_0
   // 0c9: fconst_0
   // 0ca: fconst_0
   // 0cb: ldc_w 20.0
   // 0ce: fconst_0
   // 0cf: fconst_0
   // 0d0: fconst_0
   // 0d1: bipush 119
   // 0d3: aconst_null
   // 0d4: invokestatic com/auralys/desktop/poster/CardPose.copy$default (Lcom/auralys/desktop/poster/CardPose;FFFFFFFILjava/lang/Object;)Lcom/auralys/desktop/poster/CardPose;
   // 0d7: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.set (ILjava/lang/Object;)Ljava/lang/Object;
   // 0da: pop
   // 0db: aload 3
   // 0dc: ldc2_w 48000000
   // 0df: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 0e2: pop
   // 0e3: aload 0
   // 0e4: ldc_w "repaint: moving, turning or selecting a card does not repaint the ground"
   // 0e7: aload 2
   // 0e8: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 0eb: dup
   // 0ec: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 0ef: checkcast com/auralys/desktop/poster/PosterPainter
   // 0f2: invokevirtual com/auralys/desktop/poster/PosterPainter.getBaseBuilds ()I
   // 0f5: iload 4
   // 0f7: if_icmpne 0fe
   // 0fa: bipush 1
   // 0fb: goto 0ff
   // 0fe: bipush 0
   // 0ff: aload 2
   // 100: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 103: dup
   // 104: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 107: checkcast com/auralys/desktop/poster/PosterPainter
   // 10a: invokevirtual com/auralys/desktop/poster/PosterPainter.getBaseBuilds ()I
   // 10d: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "builds \u0001" ]
   // 112: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 115: aload 1
   // 116: ldc_w 0.3
   // 119: invokevirtual com/auralys/desktop/poster/PosterState.setDim (F)V
   // 11c: aload 3
   // 11d: ldc2_w 64000000
   // 120: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 123: pop
   // 124: aload 0
   // 125: ldc_w "repaint: the dimming does"
   // 128: aload 2
   // 129: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 12c: dup
   // 12d: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 130: checkcast com/auralys/desktop/poster/PosterPainter
   // 133: invokevirtual com/auralys/desktop/poster/PosterPainter.getBaseBuilds ()I
   // 136: iload 4
   // 138: bipush 1
   // 139: iadd
   // 13a: if_icmpne 141
   // 13d: bipush 1
   // 13e: goto 142
   // 141: bipush 0
   // 142: aconst_null
   // 143: bipush 4
   // 144: aconst_null
   // 145: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 148: aload 1
   // 149: ldc_w 0.9
   // 14c: invokevirtual com/auralys/desktop/poster/PosterState.setGlow (F)V
   // 14f: aload 3
   // 150: ldc2_w 80000000
   // 153: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 156: pop
   // 157: aload 0
   // 158: ldc_w "repaint: the glow does"
   // 15b: aload 2
   // 15c: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 15f: dup
   // 160: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 163: checkcast com/auralys/desktop/poster/PosterPainter
   // 166: invokevirtual com/auralys/desktop/poster/PosterPainter.getBaseBuilds ()I
   // 169: iload 4
   // 16b: bipush 2
   // 16c: iadd
   // 16d: if_icmpne 174
   // 170: bipush 1
   // 171: goto 175
   // 174: bipush 0
   // 175: aconst_null
   // 176: bipush 4
   // 177: aconst_null
   // 178: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 17b: aload 1
   // 17c: invokevirtual com/auralys/desktop/poster/PosterState.getTints ()Landroidx/compose/runtime/snapshots/SnapshotStateMap;
   // 17f: checkcast java/util/Map
   // 182: ldc_w "sample-0"
   // 185: ldc2_w 4280461926
   // 188: invokestatic androidx/compose/ui/graphics/ColorKt.Color (J)J
   // 18b: invokestatic androidx/compose/ui/graphics/Color.box-impl (J)Landroidx/compose/ui/graphics/Color;
   // 18e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
   // 193: pop
   // 194: aload 3
   // 195: ldc2_w 96000000
   // 198: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 19b: pop
   // 19c: aload 0
   // 19d: ldc_w "repaint: a new cover colour does"
   // 1a0: aload 2
   // 1a1: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 1a4: dup
   // 1a5: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 1a8: checkcast com/auralys/desktop/poster/PosterPainter
   // 1ab: invokevirtual com/auralys/desktop/poster/PosterPainter.getBaseBuilds ()I
   // 1ae: iload 4
   // 1b0: bipush 3
   // 1b1: iadd
   // 1b2: if_icmpne 1b9
   // 1b5: bipush 1
   // 1b6: goto 1ba
   // 1b9: bipush 0
   // 1ba: aconst_null
   // 1bb: bipush 4
   // 1bc: aconst_null
   // 1bd: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 1c0: aload 1
   // 1c1: ldc_w 0.2
   // 1c4: invokevirtual com/auralys/desktop/poster/PosterState.setFxBloom (F)V
   // 1c7: aload 1
   // 1c8: ldc_w 0.1
   // 1cb: invokevirtual com/auralys/desktop/poster/PosterState.setFxLeak (F)V
   // 1ce: aload 1
   // 1cf: getstatic com/auralys/desktop/poster/PosterGrade.DINGIN Lcom/auralys/desktop/poster/PosterGrade;
   // 1d2: invokevirtual com/auralys/desktop/poster/PosterState.setGrade (Lcom/auralys/desktop/poster/PosterGrade;)V
   // 1d5: aload 1
   // 1d6: getstatic com/auralys/desktop/poster/StickerKind.BURUNG Lcom/auralys/desktop/poster/StickerKind;
   // 1d9: aconst_null
   // 1da: bipush 2
   // 1db: aconst_null
   // 1dc: invokestatic com/auralys/desktop/poster/PosterState.addSticker$default (Lcom/auralys/desktop/poster/PosterState;Lcom/auralys/desktop/poster/StickerKind;Ljava/lang/String;ILjava/lang/Object;)I
   // 1df: pop
   // 1e0: aload 3
   // 1e1: ldc2_w 110000000
   // 1e4: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 1e7: pop
   // 1e8: aload 0
   // 1e9: ldc_w "repaint: the effects and the grade do not repaint the ground"
   // 1ec: aload 2
   // 1ed: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
   // 1f0: dup
   // 1f1: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
   // 1f4: checkcast com/auralys/desktop/poster/PosterPainter
   // 1f7: invokevirtual com/auralys/desktop/poster/PosterPainter.getBaseBuilds ()I
   // 1fa: iload 4
   // 1fc: bipush 3
   // 1fd: iadd
   // 1fe: if_icmpne 205
   // 201: bipush 1
   // 202: goto 206
   // 205: bipush 0
   // 206: aconst_null
   // 207: bipush 4
   // 208: aconst_null
   // 209: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 20c: new java/util/ArrayList
   // 20f: dup
   // 210: invokespecial java/util/ArrayList.<init> ()V
   // 213: astore 5
   // 215: bipush 0
   // 216: istore 6
   // 218: iload 6
   // 21a: bipush 20
   // 21c: if_icmpge 279
   // 21f: aload 1
   // 220: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 223: bipush 0
   // 224: aload 1
   // 225: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 228: bipush 0
   // 229: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.get (I)Ljava/lang/Object;
   // 22c: checkcast com/auralys/desktop/poster/CardPose
   // 22f: ldc_w 300.0
   // 232: iload 6
   // 234: i2f
   // 235: ldc_w 5.0
   // 238: fmul
   // 239: fadd
   // 23a: fconst_0
   // 23b: fconst_0
   // 23c: fconst_0
   // 23d: fconst_0
   // 23e: fconst_0
   // 23f: fconst_0
   // 240: bipush 126
   // 242: aconst_null
   // 243: invokestatic com/auralys/desktop/poster/CardPose.copy$default (Lcom/auralys/desktop/poster/CardPose;FFFFFFFILjava/lang/Object;)Lcom/auralys/desktop/poster/CardPose;
   // 246: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.set (ILjava/lang/Object;)Ljava/lang/Object;
   // 249: pop
   // 24a: invokestatic java/lang/System.nanoTime ()J
   // 24d: lstore 7
   // 24f: aload 3
   // 250: ldc2_w 200000000
   // 253: iload 6
   // 255: i2l
   // 256: ldc2_w 16000000
   // 259: lmul
   // 25a: ladd
   // 25b: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 25e: pop
   // 25f: aload 5
   // 261: invokestatic java/lang/System.nanoTime ()J
   // 264: lload 7
   // 266: lsub
   // 267: ldc_w 1000000
   // 26a: i2l
   // 26b: ldiv
   // 26c: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 26f: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 272: pop
   // 273: iinc 6 1
   // 276: goto 218
   // 279: aload 5
   // 27b: checkcast java/util/List
   // 27e: invokestatic kotlin/collections/CollectionsKt.sort (Ljava/util/List;)V
   // 281: aload 5
   // 283: aload 5
   // 285: invokevirtual java/util/ArrayList.size ()I
   // 288: bipush 2
   // 289: idiv
   // 28a: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
   // 28d: aload 5
   // 28f: checkcast java/util/List
   // 292: invokestatic kotlin/collections/CollectionsKt.last (Ljava/util/List;)Ljava/lang/Object;
   // 295: invokedynamic makeConcatWithConstants (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "INFO  preview frame while a card moves (540 x 960, no photo, CPU raster): median \u0001 ms, worst \u0001 ms" ]
   // 29a: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 29d: swap
   // 29e: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 2a1: aload 0
   // 2a2: ldc_w "repaint: a full-quality frame while a card is dragged stays sane (median under 600 ms on the CPU raster)"
   // 2a5: aload 5
   // 2a7: aload 5
   // 2a9: invokevirtual java/util/ArrayList.size ()I
   // 2ac: bipush 2
   // 2ad: idiv
   // 2ae: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
   // 2b1: checkcast java/lang/Number
   // 2b4: invokevirtual java/lang/Number.longValue ()J
   // 2b7: ldc2_w 600
   // 2ba: lcmp
   // 2bb: ifge 2c2
   // 2be: bipush 1
   // 2bf: goto 2c3
   // 2c2: bipush 0
   // 2c3: aload 5
   // 2c5: aload 5
   // 2c7: invokevirtual java/util/ArrayList.size ()I
   // 2ca: bipush 2
   // 2cb: idiv
   // 2cc: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
   // 2cf: invokedynamic makeConcatWithConstants (Ljava/lang/Object;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "median \u0001" ]
   // 2d4: invokevirtual com/auralys/desktop/island/Checks.check (Ljava/lang/String;ZLjava/lang/String;)V
   // 2d7: aload 3
   // 2d8: invokevirtual androidx/compose/ui/ImageComposeScene.close ()V
   // 2db: goto 2e7
   // 2de: astore 4
   // 2e0: aload 3
   // 2e1: invokevirtual androidx/compose/ui/ImageComposeScene.close ()V
   // 2e4: aload 4
   // 2e6: athrow
   // 2e7: new java/util/ArrayList
   // 2ea: dup
   // 2eb: invokespecial java/util/ArrayList.<init> ()V
   // 2ee: astore 4
   // 2f0: new java/util/ArrayList
   // 2f3: dup
   // 2f4: invokespecial java/util/ArrayList.<init> ()V
   // 2f7: astore 5
   // 2f9: bipush 4
   // 2fa: newarray 10
   // 2fc: astore 7
   // 2fe: aload 7
   // 300: bipush 0
   // 301: bipush 0
   // 302: iastore
   // 303: aload 7
   // 305: bipush 1
   // 306: bipush 2
   // 307: iastore
   // 308: aload 7
   // 30a: bipush 2
   // 30b: bipush 0
   // 30c: iastore
   // 30d: aload 7
   // 30f: bipush 3
   // 310: bipush 2
   // 311: iastore
   // 312: aload 7
   // 314: astore 6
   // 316: bipush 0
   // 317: istore 7
   // 319: aload 6
   // 31b: arraylength
   // 31c: istore 8
   // 31e: iload 7
   // 320: iload 8
   // 322: if_icmpge 416
   // 325: aload 6
   // 327: iload 7
   // 329: iaload
   // 32a: istore 9
   // 32c: new kotlin/jvm/internal/Ref$ObjectRef
   // 32f: dup
   // 330: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
   // 333: astore 10
   // 335: new androidx/compose/ui/ImageComposeScene
   // 338: dup
   // 339: sipush 540
   // 33c: sipush 960
   // 33f: fconst_1
   // 340: fconst_0
   // 341: bipush 2
   // 342: aconst_null
   // 343: invokestatic androidx/compose/ui/unit/DensityKt.Density$default (FFILjava/lang/Object;)Landroidx/compose/ui/unit/Density;
   // 346: aconst_null
   // 347: ldc_w -767041243
   // 34a: bipush 1
   // 34b: aload 1
   // 34c: iload 9
   // 34e: aload 10
   // 350: invokedynamic invoke (Lcom/auralys/desktop/poster/PosterState;ILkotlin/jvm/internal/Ref$ObjectRef;)Lkotlin/jvm/functions/Function2; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, com/auralys/desktop/poster/PosterTestKt.cacheChecks$lambda$1 (Lcom/auralys/desktop/poster/PosterState;ILkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/runtime/Composer;I)Lkotlin/Unit;, (Landroidx/compose/runtime/Composer;Ljava/lang/Integer;)Lkotlin/Unit; ]
   // 355: invokestatic androidx/compose/runtime/internal/ComposableLambdaKt.composableLambdaInstance (IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;
   // 358: checkcast kotlin/jvm/functions/Function2
   // 35b: bipush 8
   // 35d: aconst_null
   // 35e: invokespecial androidx/compose/ui/ImageComposeScene.<init> (IILandroidx/compose/ui/unit/Density;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
   // 361: astore 11
   // 363: nop
   // 364: aload 11
   // 366: lconst_0
   // 367: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 36a: pop
   // 36b: new java/util/ArrayList
   // 36e: dup
   // 36f: invokespecial java/util/ArrayList.<init> ()V
   // 372: astore 12
   // 374: bipush 0
   // 375: istore 13
   // 377: iload 13
   // 379: bipush 14
   // 37b: if_icmpge 3d9
   // 37e: aload 1
   // 37f: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 382: bipush 0
   // 383: aload 1
   // 384: invokevirtual com/auralys/desktop/poster/PosterState.getPoses ()Landroidx/compose/runtime/snapshots/SnapshotStateList;
   // 387: bipush 0
   // 388: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.get (I)Ljava/lang/Object;
   // 38b: checkcast com/auralys/desktop/poster/CardPose
   // 38e: ldc_w 300.0
   // 391: iload 13
   // 393: i2f
   // 394: ldc_w 5.0
   // 397: fmul
   // 398: fadd
   // 399: fconst_0
   // 39a: fconst_0
   // 39b: fconst_0
   // 39c: fconst_0
   // 39d: fconst_0
   // 39e: fconst_0
   // 39f: bipush 126
   // 3a1: aconst_null
   // 3a2: invokestatic com/auralys/desktop/poster/CardPose.copy$default (Lcom/auralys/desktop/poster/CardPose;FFFFFFFILjava/lang/Object;)Lcom/auralys/desktop/poster/CardPose;
   // 3a5: invokevirtual androidx/compose/runtime/snapshots/SnapshotStateList.set (ILjava/lang/Object;)Ljava/lang/Object;
   // 3a8: pop
   // 3a9: invokestatic java/lang/System.nanoTime ()J
   // 3ac: lstore 14
   // 3ae: aload 11
   // 3b0: ldc2_w 300000000
   // 3b3: iload 13
   // 3b5: i2l
   // 3b6: ldc2_w 16000000
   // 3b9: lmul
   // 3ba: ladd
   // 3bb: invokevirtual androidx/compose/ui/ImageComposeScene.render (J)Lorg/jetbrains/skia/Image;
   // 3be: pop
   // 3bf: aload 12
   // 3c1: invokestatic java/lang/System.nanoTime ()J
   // 3c4: lload 14
   // 3c6: lsub
   // 3c7: ldc_w 1000000
   // 3ca: i2l
   // 3cb: ldiv
   // 3cc: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
   // 3cf: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 3d2: pop
   // 3d3: iinc 13 1
   // 3d6: goto 377
   // 3d9: aload 12
   // 3db: checkcast java/util/List
   // 3de: invokestatic kotlin/collections/CollectionsKt.sort (Ljava/util/List;)V
   // 3e1: iload 9
   // 3e3: bipush 2
   // 3e4: if_icmpne 3ec
   // 3e7: aload 4
   // 3e9: goto 3ee
   // 3ec: aload 5
   // 3ee: aload 12
   // 3f0: aload 12
   // 3f2: invokevirtual java/util/ArrayList.size ()I
   // 3f5: bipush 2
   // 3f6: idiv
   // 3f7: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
   // 3fa: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
   // 3fd: pop
   // 3fe: aload 11
   // 400: invokevirtual androidx/compose/ui/ImageComposeScene.close ()V
   // 403: goto 410
   // 406: astore 13
   // 408: aload 11
   // 40a: invokevirtual androidx/compose/ui/ImageComposeScene.close ()V
   // 40d: aload 13
   // 40f: athrow
   // 410: iinc 7 1
   // 413: goto 31e
   // 416: aload 4
   // 418: checkcast java/lang/Iterable
   // 41b: invokestatic kotlin/collections/CollectionsKt.averageOfLong (Ljava/lang/Iterable;)D
   // 41e: dstore 6
   // 420: aload 5
   // 422: checkcast java/lang/Iterable
   // 425: invokestatic kotlin/collections/CollectionsKt.averageOfLong (Ljava/lang/Iterable;)D
   // 428: dstore 8
   // 42a: dload 8
   // 42c: d2l
   // 42d: dload 6
   // 42f: d2l
   // 430: invokedynamic makeConcatWithConstants (JJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "INFO  moving a card: full quality (level 0) median \u0001 ms, draft (level 2) median \u0001 ms" ]
   // 435: getstatic java/lang/System.out Ljava/io/PrintStream;
   // 438: swap
   // 439: invokevirtual java/io/PrintStream.println (Ljava/lang/Object;)V
   // 43c: aload 0
   // 43d: dload 6
   // 43f: d2l
   // 440: dload 8
   // 442: d2l
   // 443: invokedynamic makeConcatWithConstants (JJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "repaint: the level 2 draft is cheaper than level 0 (\u0001 ms against \u0001 ms)" ]
   // 448: dload 6
   // 44a: dload 8
   // 44c: ldc2_w 0.9
   // 44f: dmul
   // 450: dcmpg
   // 451: ifge 458
   // 454: bipush 1
   // 455: goto 459
   // 458: bipush 0
   // 459: aconst_null
   // 45a: bipush 4
   // 45b: aconst_null
   // 45c: invokestatic com/auralys/desktop/island/Checks.check$default (Lcom/auralys/desktop/island/Checks;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)V
   // 45f: return
}

private fun brushFrameChecks(c: Checks) {
   label52: {
      val photo: PosterPhoto = PosterSamples.INSTANCE.syntheticPhoto(1800, 2400);
      val scene: ImageComposeScene = new ImageComposeScene(
         540,
         960,
         DensityKt.Density$default(1.0F, 0.0F, 2, null),
         null,
         ComposableLambdaKt.composableLambdaInstance(2054006787, true, PosterTestKt::brushFrameChecks$lambda$0) as Function2,
         8,
         null
      );

      try {
         for (int k = 0; k < 8; k++) {
            scene.render((long)still * 250000000L);
            Thread.sleep(250L);
         }

         val var11: ArrayList = new ArrayList();

         for (int k = 0; k < 10; k++) {
            val kx: Long = System.nanoTime();
            scene.render(3000000000L + (long)painted * 16000000L);
            var11.add((System.nanoTime() - kx) / (long)1000000);
         }

         CollectionsKt.sort(var11);
         val var12: ArrayList = new ArrayList();
         photo.beginStroke();

         for (int k = 0; k < 30; k++) {
            photo.dab(900.0F + (float)var13 * 12.0F, 1200.0F + (float)var13 * 8.0F, 45.0F, 0.6F, false);
            val t: Long = System.nanoTime();
            scene.render(4000000000L + (long)var13 * 16000000L);
            var12.add((System.nanoTime() - t) / (long)1000000);
         }

         photo.endStroke();
         CollectionsKt.sort(var12);
         System.out
            .println(
               "INFO  preview frame with a 1800 x 2400 photo (540 x 960, CPU raster): nothing changing median ${var11.get(var11.size() / 2)} ms; one brush dab per frame median ${var12.get(
                  var12.size() / 2
               )} ms, worst ${CollectionsKt.last(var12)} ms"
            );
         c.check(
            "brush frame: a mask change on a 4.3 million pixel photo still draws a frame (median under 1500 ms, CPU raster)",
            (var12.get(var12.size() / 2) as java.lang.Number).longValue() < 1500L,
            "median ${var12.get(var12.size() / 2)}"
         );
         Checks.check$default(
            c,
            "brush frame: the subject is in the picture (the background job finished)",
            (var11.get(var11.size() / 2) as java.lang.Number).longValue() > 0L,
            null,
            4,
            null
         );
      } catch (var9: java.lang.Throwable) {
         scene.close();
      }

      scene.close();
   }
}

private fun maxNeighbourDiff(img: BufferedImage, x0: Int, y0: Int, w: Int, h: Int): Int {
   var worst: Int = 0;
   var y: Int = y0;

   for (int var7 = y0 + h; y < var7; y++) {
      var x: Int = x0;

      for (int var9 = x0 + w; x < var9; x++) {
         val p: Int = img.getRGB(x, y);
         val q: Int = img.getRGB(x + 1, y);

         val var14: IntArray;
         for (int o : var14) {
            worst = ComparisonsKt.maxOf(
               worst,
               new int[]{
                  Math.abs((p shr 16 and 255) - (o shr 16 and 255)), Math.abs((p shr 8 and 255) - (o shr 8 and 255)), Math.abs((p and 255) - (o and 255))
               }
            );
         }
      }
   }

   return worst;
}

private fun markPixels(img: BufferedImage, min: Int): Int {
   var n: Int = 0;

   for (int y = 1806; y < 1852; y++) {
      for (int x = 488; x < 700; x++) {
         val p: Int = img.getRGB(x, y);
         if ((p shr 16 and 255) > min && (p shr 8 and 255) > min && (p and 255) > min) {
            n++;
         }
      }
   }

   return n;
}

private fun fxChecks(c: Checks) {
   val d: PosterState = new PosterState();
   Checks.check$default(
      c,
      "fx: the defaults are the Sinema look",
      d.getPreset() === PosterFxPreset.SINEMA
         && d.getGrade() === PosterGrade.HANGAT
         && d.getFxBloom() == 0.55F
         && d.getFxLeak() == 0.7F
         && d.getFxStreak() == 0.6F
         && d.getFxSparkle() == 0.6F
         && d.getFxGrain() == 0.0F
         && d.getFxRim() == 0.8F,
      null,
      4,
      null
   );

   for (PosterFxPreset p : CollectionsKt.listOf(new PosterFxPreset[]{PosterFxPreset.SINEMA, PosterFxPreset.FILM, PosterFxPreset.BERSIH})) {
      var var104: Boolean;
      label355: {
         val plain: PosterState = new PosterState();
         plain.applyPreset(var45);
         if (plain.getPreset() === var45) {
            switch (PosterTestKt.WhenMappings.$EnumSwitchMapping$0[p.ordinal()]) {
               case 1:
                  if (plain.getGrade() === PosterGrade.HANGAT && plain.getFxStreak() == 0.6F) {
                     var104 = true;
                     break;
                  }

                  var104 = false;
                  break;
               case 2:
                  if (plain.getGrade() === PosterGrade.FILM && plain.getFxGrain() == 0.5F) {
                     var104 = true;
                     break;
                  }

                  var104 = false;
                  break;
               default:
                  var104 = plain.getGrade() === PosterGrade.ASLI && plain.getFxStreak() == 0.0F && plain.getFxGrain() == 0.0F;
            }

            if (var104) {
               var104 = true;
               break label355;
            }
         }

         var104 = false;
      }

      Checks.check$default(c, "fx: preset ${var45.getLabel()} sets the grade and the sliders", var104, null, 4, null);
   }

   val var44: PosterState = PosterSamplesKt.clean(new PosterState());
   Checks.check$default(
      c,
      "fx: clean() puts every effect off",
      var44.getGrade() === PosterGrade.ASLI
         && var44.getFxBloom() == 0.0F
         && var44.getFxLeak() == 0.0F
         && var44.getFxStreak() == 0.0F
         && var44.getFxSparkle() == 0.0F
         && var44.getFxGrain() == 0.0F
         && var44.getFxRim() == 0.0F
         && var44.getStickers().isEmpty()
         && var44.getPreset() == null,
      null,
      4,
      null
   );
   val var46: PosterPhoto = PosterSamples.INSTANCE.syntheticPhoto(540, 960);
   val var47: ByteArray = PosterExport.INSTANCE.renderPng(fxChecks$base(var46));
   fxChecks$differs(c, var47, var46, "the light leaks", PosterTestKt::fxChecks$lambda$0);
   fxChecks$differs(c, var47, var46, "the flare streak", PosterTestKt::fxChecks$lambda$1);
   fxChecks$differs(c, var47, var46, "the sparkles", PosterTestKt::fxChecks$lambda$2);
   fxChecks$differs(c, var47, var46, "the bloom", PosterTestKt::fxChecks$lambda$3);
   fxChecks$differs(c, var47, var46, "the grain", PosterTestKt::fxChecks$lambda$4);
   fxChecks$differs(c, var47, var46, "the card rim light", PosterTestKt::fxChecks$lambda$5);
   fxChecks$differs(c, var47, var46, "a sticker", PosterTestKt::fxChecks$lambda$6);
   fxChecks$differs(c, var47, var46, "a second sticker", PosterTestKt::fxChecks$lambda$7);
   var birds: java.lang.Iterable = PosterGrade.getEntries() as java.lang.Iterable;
   var grainy: java.util.Collection = new ArrayList();

   for (Object element$iv$iv : $this$filter$iv) {
      if (l2 as PosterGrade != PosterGrade.ASLI) {
         grainy.add(l2);
      }
   }

   birds = grainy as java.util.List;
   grainy = new ArrayList(CollectionsKt.collectionSizeOrDefault(grainy as java.util.List, 10));

   for (Object item$iv$iv : $this$filter$iv) {
      grainy.add(
         TuplesKt.to(
            var68 as PosterGrade, fxChecks$differs(c, var47, var46, "the ${(var68 as PosterGrade).getLabel()} grade", PosterTestKt::fxChecks$lambda$9$0)
         )
      );
   }

   birds = grainy as java.util.List;
   grainy = new ArrayList(CollectionsKt.collectionSizeOrDefault(grainy as java.util.List, 10));

   for (Object item$iv$iv : $this$filter$iv) {
      grainy.add(ArraysKt.toList((var69 as Pair).getSecond() as ByteArray));
   }

   Checks.check$default(c, "fx: the four grades are four different pictures", CollectionsKt.toSet(grainy as java.util.List).size() == 4, null, 4, null);

   for (PosterFxPreset p : CollectionsKt.listOf(new PosterFxPreset[]{PosterFxPreset.SINEMA, PosterFxPreset.FILM, PosterFxPreset.BERSIH})) {
      val smoothImg: Function0 = PosterTestKt::fxChecks$lambda$11;
      Checks.check$default(
         c,
         "fx: the export with the ${var56.getLabel()} look is the same bytes twice",
         Arrays.equals(PosterExport.INSTANCE.renderPng(smoothImg.invoke() as PosterState), PosterExport.INSTANCE.renderPng(smoothImg.invoke() as PosterState)),
         null,
         4,
         null
      );
   }

   var var10002: Boolean;
   label284: {
      val var52: Function0 = PosterTestKt::fxChecks$lambda$12;
      Checks.check$default(
         c,
         "fx: the export with stickers is the same bytes twice",
         Arrays.equals(PosterExport.INSTANCE.renderPng(var52.invoke() as PosterState), PosterExport.INSTANCE.renderPng(var52.invoke() as PosterState)),
         null,
         4,
         null
      );
      val var57: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 2, PosterLayout.ORBIT, null, false, 8, null));
      val var58: BufferedImage = decode(PosterExport.INSTANCE.renderPng(var57));
      var57.setFxGrain(1.0F);
      val var61: BufferedImage = decode(PosterExport.INSTANCE.renderPng(var57));
      val var64: Int = maxNeighbourDiff(var58, 950, 60, 20, 20);
      val var67: Int = maxNeighbourDiff(var61, 950, 60, 20, 20);
      c.check("fx: without grain a smooth patch has no noise, with grain it has", var64 <= 3 && var67 > var64 + 2, "flat $var64 grain $var67");
      val var70: BufferedImage = decode(PosterExport.INSTANCE.renderPng$AuralysDesktop_app(var57, 1080, 1920, false, 2, false, 2));
      val var73: BufferedImage = decode(PosterExport.INSTANCE.renderPng$AuralysDesktop_app(var57, 1080, 1920, false, 0, false, 2));
      if (maxNeighbourDiff(var70, 950, 60, 20, 20) <= 3) {
         if (maxNeighbourDiff(var73, 950, 60, 20, 20) > 5) {
            var10002 = true;
            break label284;
         }
      }

      var10002 = false;
   }

   Checks.check$default(c, "fx: the level 2 preview skips the grain, the level 0 preview has it", var10002, null, 4, null);
   val var76: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, var46, false, 8, null);
   var poses: java.lang.Iterable = (new IntRange(0, 2)) as java.lang.Iterable;
   val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(poses, 10));
   val px: java.util.Iterator = poses.iterator();

   while (px.hasNext()) {
      `destination$iv$ivx`.add(PosterExport.INSTANCE.renderPng$AuralysDesktop_app(var76, 1080, 1920, false, (px as IntIterator).nextInt(), false, 3).length);
   }

   poses = `destination$iv$ivx` as java.util.List;
   var var105: Boolean;
   if (`destination$iv$ivx` as java.util.List is java.util.Collection && ((`destination$iv$ivx` as java.util.List) as java.util.Collection).isEmpty()) {
      var105 = true;
   } else {
      label410: {
         for (Object element$iv : $this$map$iv) {
            if ((var82 as java.lang.Number).intValue() <= 1000) {
               var105 = false;
               break label410;
            }
         }

         var105 = true;
      }
   }

   Checks.check$default(c, "fx: the full look draws at levels 0, 1 and 2", var105, null, 4, null);
   val var78: java.util.List = PosterLayouts.INSTANCE.poses(PosterLayout.ORBIT, 5);
   var var80: Int = 0;
   val var81: java.util.List = PosterLook.INSTANCE.visibleSparks$AuralysDesktop_app(1.0F, var78, 0);

   for (Triple var86 : stars) {
      val var89: Float = (var86.component1() as java.lang.Number).floatValue();
      val var91: Float = (var86.component2() as java.lang.Number).floatValue();

      for (CardPose p : poses) {
         val var106: FloatArray = PosterGeometry.INSTANCE.invert(PosterGeometry.cardMatrix$default(PosterGeometry.INSTANCE, var94, 0.0F, 0.0F, 6, null));
         if (var106 != null) {
            val zg: Pair = PosterGeometry.INSTANCE.map(var106, var89, var91);
            val zb: Float = (zg.component1() as java.lang.Number).floatValue();
            val groundOnly: Float = (zg.component2() as java.lang.Number).floatValue();
            if (Math.abs(zb) <= 232.0F && groundOnly > 66.0F && groundOnly < 345.0F) {
               var80++;
            }
         }
      }
   }

   c.check("fx: no star lands on the text zone of a card", var80 == 0 && var81.size() > 8, "on text $var80 of ${var81.size()}");
   Checks.check$default(
      c,
      "fx: more strength gives more stars, none gives none",
      PosterLook.INSTANCE.visibleSparks$AuralysDesktop_app(0.0F, var78, 0).isEmpty()
         && PosterLook.INSTANCE.visibleSparks$AuralysDesktop_app(0.3F, var78, 0).size()
            < PosterLook.INSTANCE.visibleSparks$AuralysDesktop_app(1.0F, var78, 0).size(),
      null,
      4,
      null
   );
   val var84: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 1, PosterLayout.ORBIT, var46, false, 8, null));
   var84.setPhotoZoom(0.6F);
   val var87: Pair = PosterPhotoGeometry.INSTANCE.toPoster(270.0F, 768.0F, 540, 960, 0.6F, 0.0F, 0.0F);
   val var90: Float = (var87.component1() as java.lang.Number).floatValue();
   val var92: Float = (var87.component2() as java.lang.Number).floatValue();
   var84.getPoses().set(0, new CardPose(var90, var92, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null));
   val var93: BufferedImage = decode(PosterExport.INSTANCE.renderPng(var84));
   val var95: Triple = rgb(var93, (int)var90, (int)var92);
   val var96: Int = (var95.component1() as java.lang.Number).intValue();
   val var97: Int = (var95.component2() as java.lang.Number).intValue();
   val var98: Int = (var95.component3() as java.lang.Number).intValue();
   c.check(
      "fx: zoomed out, the person is still where PosterPhotoGeometry puts it",
      Math.abs(var96 - 93) < 30 && Math.abs(var97 - 52) < 30 && Math.abs(var98 - 30) < 30,
      "rgb($var96, $var97, $var98)"
   );
   val var99: BufferedImage = decode(
      PosterExport.INSTANCE.renderPng(PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 1, PosterLayout.ORBIT, null, false, 8, null)))
   );
   val corner: Triple = rgb(var93, 6, 6);
   val calm: Triple = rgb(var99, 6, 6);
   c.check(
      "fx: zoomed out, the corner shows the photo (blurred), not the calm ground",
      Math.abs((corner.getFirst() as java.lang.Number).intValue() - (calm.getFirst() as java.lang.Number).intValue())
            + Math.abs((corner.getSecond() as java.lang.Number).intValue() - (calm.getSecond() as java.lang.Number).intValue())
            + Math.abs((corner.getThird() as java.lang.Number).intValue() - (calm.getThird() as java.lang.Number).intValue())
         > 40,
      "corner $corner calm $calm"
   );
   var smoothFill: Boolean = true;

   for (int x = 4; x < 60; x++) {
      if (Math.abs((var93.getRGB(m1, 20) shr 16 and 255) - (var93.getRGB(m1 + 1, 20) shr 16 and 255)) > 6) {
         smoothFill = false;
      }
   }

   Checks.check$default(c, "fx: and that fill is soft (blurred), not a stretched edge", smoothFill, null, 4, null);
   var84.setPhotoZoom(0.5F);
   var84.setPhotoPanX(300.0F);
   var84.setPhotoPanY(-500.0F);
   Checks.check$default(c, "fx: zoomed out and moved, the export still draws", PosterExport.INSTANCE.renderPng(var84).length > 1000, null, 4, null);
   val var100: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, null, false, 8, null));
   var100.setShowMark(false);
   val withoutSwitch: BufferedImage = decode(PosterExport.INSTANCE.renderPng(var100));
   val letters: Int = markPixels(withoutSwitch, 215);
   c.check("mark: the Auralys word is in the export although showMark is false", letters > 300, "pale pixels $letters");
   val m2: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, null, false, 8, null));
   m2.setShowMark(false);
   var covered: Int = 0;

   for (int fullLook = ((java.util.Collection)m2.getPoses()).size(); i < fullLook; i++) {
      m2.getPoses().set(covered, new CardPose(540.0F, 1790.0F, 1.5F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null));
   }

   val var107: BufferedImage = decode(PosterExport.INSTANCE.renderPng(m2));
   covered = markPixels(var107, 215);
   c.check(
      "mark: cards moved over its area do not hide it",
      (double)covered > (double)letters * 0.8 && (double)covered < (double)letters * 1.4,
      "with cards on it $covered, without $letters"
   );
   val var38: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, var46, false, 8, null);
   var38.setShowMark(false);
   var38.applyPreset(PosterFxPreset.SINEMA);
   val var108: BufferedImage = decode(PosterExport.INSTANCE.renderPng(var38));
   Checks.check$default(c, "mark: and it survives the full look (grade, bloom, light) on a photo", markPixels(var108, 190) > 250, null, 4, null);
}

private fun lum(img: BufferedImage, x: Int, y: Int): Int {
   val it: Triple = rgb(img, x, y);
   return (
         (it.getFirst() as java.lang.Number).intValue() * 3
            + (it.getSecond() as java.lang.Number).intValue() * 6
            + (it.getThird() as java.lang.Number).intValue()
      )
      / 10;
}

private fun diffBox(a: BufferedImage, base: BufferedImage, thr: Int = 14): DoubleArray? {
   var x0: Int = Integer.MAX_VALUE;
   var y0: Int = Integer.MAX_VALUE;
   var x1: Int = -1;
   var y1: Int = -1;
   var sx: Double = 0.0;
   var sy: Double = 0.0;
   var n: Int = 0;
   val var12: IntProgression = RangesKt.step(RangesKt.until(0, a.getHeight()) as IntProgression, 2);
   var y: Int = var12.getFirst();
   val var14: Int = var12.getLast();
   val var15: Int = var12.getStep();
   if (var15 > 0 && y <= var14 || var15 < 0 && var14 <= y) {
      while (true) {
         val var16: IntProgression = RangesKt.step(RangesKt.until(0, a.getWidth()) as IntProgression, 2);
         var x: Int = var16.getFirst();
         val var18: Int = var16.getLast();
         val var19: Int = var16.getStep();
         if (var19 > 0 && x <= var18 || var19 < 0 && var18 <= x) {
            while (true) {
               val p: Int = a.getRGB(x, y);
               val q: Int = base.getRGB(x, y);
               if (Math.abs((p shr 16 and 255) - (q shr 16 and 255)) + Math.abs((p shr 8 and 255) - (q shr 8 and 255)) + Math.abs((p and 255) - (q and 255))
                  > thr) {
                  if (x < x0) {
                     x0 = x;
                  }

                  if (x > x1) {
                     x1 = x;
                  }

                  if (y < y0) {
                     y0 = y;
                  }

                  if (y > y1) {
                     y1 = y;
                  }

                  sx += x;
                  sy += y;
                  n++;
               }

               if (x == var18) {
                  break;
               }

               x += var19;
            }
         }

         if (y == var14) {
            break;
         }

         y += var15;
      }
   }

   return if (n == 0) null else new double[]{x0, y0, x1, y1, sx / n, sy / n, n};
}

@JvmSynthetic
fun `diffBox$default`(var0: BufferedImage, var1: BufferedImage, var2: Int, var3: Int, var4: Any): DoubleArray {
   if ((var3 and 4) != 0) {
      var2 = 14;
   }

   return diffBox(var0, var1, var2);
}

private fun cardAndStickerChecks(c: Checks) {
   val photo: PosterPhoto = PosterSamples.INSTANCE.syntheticPhoto(540, 960);
   val plain: ByteArray = PosterExport.INSTANCE.renderPng(cardAndStickerChecks$base(photo));
   cardAndStickerChecks$changes(c, plain, photo, "the perspective", PosterTestKt::cardAndStickerChecks$lambda$0);
   cardAndStickerChecks$changes(c, plain, photo, "the thickness of the glass", PosterTestKt::cardAndStickerChecks$lambda$1);
   cardAndStickerChecks$changes(c, plain, photo, "the frost", PosterTestKt::cardAndStickerChecks$lambda$2);
   cardAndStickerChecks$changes(c, plain, photo, "the opacity", PosterTestKt::cardAndStickerChecks$lambda$3);
   cardAndStickerChecks$changes(c, plain, photo, "the corner radius", PosterTestKt::cardAndStickerChecks$lambda$4);
   cardAndStickerChecks$changes(c, plain, photo, "the gloss", PosterTestKt::cardAndStickerChecks$lambda$5);
   cardAndStickerChecks$changes(c, plain, photo, "the depth of field", PosterTestKt::cardAndStickerChecks$lambda$6);
   cardAndStickerChecks$changes(c, plain, photo, "the shadow strength", PosterTestKt::cardAndStickerChecks$lambda$7);
   cardAndStickerChecks$changes(c, plain, photo, "the shadow blur", PosterTestKt::cardAndStickerChecks$lambda$8);
   cardAndStickerChecks$changes(c, plain, photo, "the shadow distance", PosterTestKt::cardAndStickerChecks$lambda$9);
   cardAndStickerChecks$changes(c, plain, photo, "the shadow angle", PosterTestKt::cardAndStickerChecks$lambda$10);
   cardAndStickerChecks$changes(c, plain, photo, "the warm shadow tone", PosterTestKt::cardAndStickerChecks$lambda$11);
   cardAndStickerChecks$changes(c, plain, photo, "the cover-coloured shadow tone", PosterTestKt::cardAndStickerChecks$lambda$12);
   cardAndStickerChecks$changes(c, plain, photo, "the lift of a card", PosterTestKt::cardAndStickerChecks$lambda$13);

   for (CardMaterial m : CollectionsKt.listOf(new CardMaterial[]{CardMaterial.BENING, CardMaterial.SUSU, CardMaterial.GELAP})) {
      cardAndStickerChecks$changes(c, plain, photo, "the ${var85.getLabel()} material", PosterTestKt::cardAndStickerChecks$lambda$14);
   }

   val var86: java.lang.Iterable = CardMaterial.getEntries() as java.lang.Iterable;
   val close: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var86, 10));

   for (Object item$iv$iv : $this$map$iv) {
      val leftSide: CardMaterial = rightSide as CardMaterial;
      val var10000: PosterExport = PosterExport.INSTANCE;
      val banner: PosterState = cardAndStickerChecks$base(photo);
      banner.applyMaterial(leftSide);
      close.add(ArraysKt.toList(var10000.renderPng(banner)));
   }

   var leaf: ImageBitmap;
   var var96: BufferedImage;
   var var97: ImageBitmap;
   var var100: Double;
   var var102: Double;
   var var200: Checks;
   var var208: Boolean;
   var var10001: java.lang.String;
   label503: {
      Checks.check$default(
         c, "cards: the four glass materials are four different pictures", CollectionsKt.toSet(close as java.util.List).size() == 4, null, 4, null
      );
      val var87: Int = cardAndStickerChecks$probe(photo, 0.5F, 0.0F);
      val var88: Int = cardAndStickerChecks$probe(photo, 1.0F, 1.0F);
      val low: Int = cardAndStickerChecks$probe(photo, 0.0F, 1.0F);
      c.check(
         "shadow: a card that floats high throws a shadow far below it, a card on the photo does not reach that far",
         var88 < low - 8 && var88 < var87 - 12,
         "none $var87 low $low high $var88"
      );
      val var194: PosterExport = PosterExport.INSTANCE;
      val var91: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 1, PosterLayout.ORBIT, photo, false, 8, null));
      var91.getPoses().set(0, new CardPose(300.0F, 500.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F));
      var91.setShadowAngle(90.0F);
      var91.setShadowStrength(1.0F);
      val var195: BufferedImage = decode(var194.renderPng(var91));
      val var89: Int = lum(var195, 300, 836);
      c.check("shadow: right under a card on the photo it is darkest (contact shadow)", var89 < var87 - 25, "contact $var89 none $var87");
      val var90: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 1, PosterLayout.ORBIT, photo, false, 8, null));
      var90.getPoses().set(0, new CardPose(300.0F, 500.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F));
      var90.setShadowAngle(0.0F);
      var90.setShadowStrength(1.0F);
      val var92: BufferedImage = decode(PosterExport.INSTANCE.renderPng(var90));
      val var93: Int = lum(var92, 570, 500);
      val var95: Int = lum(var92, 30, 500);
      c.check("shadow: the angle is the direction it falls (0 = to the right)", var93 < var95 - 10, "right $var93 left $var95");
      var96 = decode(PosterExport.INSTANCE.renderPng(cardAndStickerChecks$ground()));
      var97 = PosterSamples.INSTANCE.customSticker(1);
      leaf = PosterSamples.INSTANCE.customSticker(2);
      val var98: BufferedImage = cardAndStickerChecks$withCustom(var97, PosterTestKt::cardAndStickerChecks$lambda$18);
      val var99: BufferedImage = cardAndStickerChecks$withCustom(var97, PosterTestKt::cardAndStickerChecks$lambda$19);
      val boxA: DoubleArray = diffBox(var98, var96, 40);
      val boxB: DoubleArray = diffBox(var99, var96, 40);
      c.check(
         "custom sticker: it is drawn where x and y say",
         boxA != null
            && boxB != null
            && Math.abs(boxA[4] - (double)540) < 30.0
            && Math.abs(boxA[5] - (double)900) < 30.0
            && Math.abs(boxB[4] - boxA[4] - (double)200) < 10.0
            && Math.abs(boxB[5] - boxA[5] - (double)200) < 10.0,
         "A ${if (boxA != null) ArraysKt.toList(boxA) else null} B ${if (boxB != null) ArraysKt.toList(boxB) else null}"
      );
      val boxBig: DoubleArray = diffBox(cardAndStickerChecks$withCustom(var97, PosterTestKt::cardAndStickerChecks$lambda$20), var96, 40);
      val widthA: Double = if (boxA != null) boxA[2] - boxA[0] else 1.0;
      c.check(
         "custom sticker: scale 2.8 instead of 1.4 draws it twice as wide",
         1.8 <= (if (boxBig != null) boxBig[2] - boxBig[0] else 1.0) / (if (boxA != null) boxA[2] - boxA[0] else 1.0)
            && (if (boxBig != null) boxBig[2] - boxBig[0] else 1.0) / (if (boxA != null) boxA[2] - boxA[0] else 1.0) <= 2.2,
         "ratio ${(if (boxBig != null) boxBig[2] - boxBig[0] else 1.0) / (if (boxA != null) boxA[2] - boxA[0] else 1.0)}"
      );
      var100 = if (boxA != null) (boxA[2] - boxA[0]) / (boxA[3] - boxA[1]) else 0.0;
      c.check(
         "custom sticker: its long side is the box and its aspect ratio is the picture's (2.56 wide)",
         2.3 <= (if (boxA != null) (boxA[2] - boxA[0]) / (boxA[3] - boxA[1]) else 0.0)
            && (if (boxA != null) (boxA[2] - boxA[0]) / (boxA[3] - boxA[1]) else 0.0) <= 2.9
            && Math.abs(widthA - 325.92) < 24.0,
         "aspect ${if (boxA != null) (boxA[2] - boxA[0]) / (boxA[3] - boxA[1]) else 0.0} width $widthA"
      );
      val bl: DoubleArray = diffBox(cardAndStickerChecks$withCustom(leaf, PosterTestKt::cardAndStickerChecks$lambda$24), var96, 40);
      var102 = if (bl != null) (bl[2] - bl[0]) / (bl[3] - bl[1]) else 0.0;
      var200 = c;
      var10001 = "custom sticker: a tall picture is drawn tall (aspect ratio 0.45)";
      if (0.3 <= var102 && var102 <= 0.6) {
         val var10002: Double;
         if (bl != null) {
            val var82: Double = bl[3] - bl[1];
            var200 = c;
            var10001 = "custom sticker: a tall picture is drawn tall (aspect ratio 0.45)";
            var10002 = var82;
         } else {
            var10002 = 0.0;
         }

         if (340.0 <= var10002 && var10002 <= 400.0) {
            var208 = true;
            break label503;
         }
      }

      var208 = false;
   }

   var200.check(var10001, var208, "aspect $var102");
   val br: DoubleArray = diffBox(cardAndStickerChecks$withCustom(var97, PosterTestKt::cardAndStickerChecks$lambda$27), var96, 40);
   val turnedAspect: Double = if (br != null) (br[2] - br[0]) / (br[3] - br[1]) else 0.0;
   c.check(
      "custom sticker: a turn of 90 degrees swaps its width and height",
      0.3 <= (if (br != null) (br[2] - br[0]) / (br[3] - br[1]) else 0.0)
         && (if (br != null) (br[2] - br[0]) / (br[3] - br[1]) else 0.0) <= 0.5
         && Math.abs(var100 * (if (br != null) (br[2] - br[0]) / (br[3] - br[1]) else 0.0) - 1.0) < 0.3,
      "aspect $var100 then ${if (br != null) (br[2] - br[0]) / (br[3] - br[1]) else 0.0}"
   );
   val var105: ImageBitmap = ImageBitmapKt.ImageBitmap-x__-hDU$default(400, 200, 0, false, null, 28, null);
   val plainHalf: CanvasDrawScope = new CanvasDrawScope();
   val var107: Density = DensityKt.Density$default(1.0F, 0.0F, 2, null);
   val bp: LayoutDirection = LayoutDirection.Ltr;
   val var110: Canvas = CanvasKt.Canvas(var105);
   val var112: Long = Size.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(400.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(200.0F) and 4294967295L
   );
   val `val1$iv$iv`: DrawParams = plainHalf.getDrawParams();
   val edgeX: Density = `val1$iv$iv`.component1();
   val var117: LayoutDirection = `val1$iv$iv`.component2();
   val var119: Canvas = `val1$iv$iv`.component3();
   val small: Long = `val1$iv$iv`.component4-NH-jbRc();
   var hi: DrawParams = plainHalf.getDrawParams();
   hi.setDensity(var107);
   hi.setLayoutDirection(bp);
   hi.setCanvas(var110);
   hi.setSize-uvyYCjk(var112);
   var110.save();
   DrawScope.drawRect-n-J9OG0$default(
      plainHalf as DrawScope,
      ColorKt.Color(4294918208L),
      Offset.Companion.getZero-F1C5BW0(),
      Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(200.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(200.0F) and 4294967295L),
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
   var110.restore();
   hi = plainHalf.getDrawParams();
   hi.setDensity(edgeX);
   hi.setLayoutDirection(var117);
   hi.setCanvas(var119);
   hi.setSize-uvyYCjk(small);
   val var106: BufferedImage = cardAndStickerChecks$withCustom(var105, PosterTestKt::cardAndStickerChecks$lambda$30);
   val var108: BufferedImage = cardAndStickerChecks$withCustom(var105, PosterTestKt::cardAndStickerChecks$lambda$31);
   val var109: DoubleArray = diffBox(var106, var96, 40);
   val var111: DoubleArray = diffBox(var108, var96, 40);
   val var113: Double = (if (var109 != null) var109[4] else 0.0) - 540;
   val var115: Double = (if (var111 != null) var111[4] else 0.0) - 540;
   c.check(
      "custom sticker: flip mirrors it left to right (a left-half picture moves to the right half)",
      var109 != null
         && var111 != null
         && var113 < -60.0
         && (if (var111 != null) var111[4] else 0.0) - (double)540 > 60.0
         && Math.abs(var113 + ((if (var111 != null) var111[4] else 0.0) - (double)540)) < 20.0,
      "offsets $var113 and ${(if (var111 != null) var111[4] else 0.0) - (double)540}"
   );
   val var120: Triple = rgb(var106, 304, 900);
   c.check(
      "custom sticker: the picture is drawn as it is, no white border (the half picture is pure red at its edge)",
      (var120.getFirst() as java.lang.Number).intValue() > 200
         && (var120.getSecond() as java.lang.Number).intValue() < 90
         && (var120.getThird() as java.lang.Number).intValue() < 90
         && lum(var106, 292, 900) <= lum(var96, 292, 900) + 6,
      "edge ${rgb(var106, 304, 900)}"
   );
   val var118: BufferedImage = new BufferedImage(1024, 1024, 2);

   for (int yy = 0; yy < 1024; yy++) {
      for (int xx = 0; xx < 1024; xx++) {
         var118.setRGB(var124, var121, if ((var124 + var121) % 2 == 0) -1 else -16777216);
      }
   }

   val var125: BufferedImage = cardAndStickerChecks$withCustom(
      DesktopImageConverters_desktopKt.toComposeImageBitmap(var118), PosterTestKt::cardAndStickerChecks$lambda$33
   );
   var var127: Int = 255;
   var var129: Int = 0;

   for (int yy = 870; yy < 930; yy++) {
      for (int xx = 510; xx < 570; xx++) {
         val var136: Int = lum(var125, var133, var131);
         var127 = Math.min(var127, var136);
         var129 = Math.max(var129, var136);
      }
   }

   c.check(
      "custom sticker: a 1024 px picture shrunk to 120 px stays smooth (mip-maps: the checker is an even grey)", var129 - var127 < 70, "range $var127..$var129"
   );
   val var132: PosterState = cardAndStickerChecks$ground();
   var132.getStickers().add(new PosterSticker(77, StickerKind.CUSTOM, 540.0F, 900.0F, 2.0F, 20.0F, true, "nowhere"));
   var132.getStickers().add(new PosterSticker(78, StickerKind.CUSTOM, 300.0F, 500.0F, 1.0F, 0.0F, false, null));
   var132.setSelectedSticker(0);
   Checks.check$default(
      c,
      "custom sticker: a missing picture draws nothing (the export equals the plain ground)",
      Arrays.equals(PosterExport.INSTANCE.renderPng(var132), PosterExport.INSTANCE.renderPng(cardAndStickerChecks$ground())),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "custom sticker: a missing picture is harmless in the preview with handles and in the hit test",
      PosterExport.INSTANCE.renderPng$AuralysDesktop_app(var132, 1080, 1920, false, 0, true, 2).length > 1000
         && PosterGeometry.INSTANCE.hitSticker(var132, 540.0F, 900.0F) >= 0,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "custom sticker: addSticker refuses a custom sticker with no picture",
      new PosterState().addSticker(StickerKind.CUSTOM, "nothing") == -1
         && PosterState.addSticker$default(new PosterState(), StickerKind.CUSTOM, null, 2, null) == -1,
      null,
      4,
      null
   );
   val var135: PosterState = new PosterState();
   (var135.getStickerImages() as java.util.Map).put("w", var97);
   (var135.getStickerImages() as java.util.Map).put("t", leaf);
   var135.addSticker(StickerKind.CUSTOM, "w");
   var135.addSticker(StickerKind.CUSTOM, "t");
   var135.getStickers()
      .set(0, PosterSticker.copy$default(var135.getStickers().get(0) as PosterSticker, 0, null, 540.0F, 500.0F, 1.0F, 0.0F, false, null, 227, null));
   var135.getStickers()
      .set(1, PosterSticker.copy$default(var135.getStickers().get(1) as PosterSticker, 0, null, 540.0F, 1300.0F, 1.0F, 0.0F, false, null, 227, null));
   val var137: Float = PosterGeometry.INSTANCE
      .stickerAspect(var135.getStickers().get(0) as PosterSticker, var135.getStickerImages() as MutableMap<java.lang.String, ImageBitmap>);
   Checks.check$default(
      c,
      "custom sticker: the aspect ratio is the picture's (2.56 and 0.45), and 1 for a drawn sticker",
      Math.abs(var137 - 2.56F) < 0.01F
         && Math.abs(
               PosterGeometry.INSTANCE
                     .stickerAspect(var135.getStickers().get(1) as PosterSticker, var135.getStickerImages() as MutableMap<java.lang.String, ImageBitmap>)
                  - 0.45F
            )
            < 0.01F
         && PosterGeometry.INSTANCE
               .stickerAspect(
                  new PosterSticker(1, StickerKind.BURUNG, 0.0F, 0.0F, 0.0F, 0.0F, false, null, 240, null),
                  var135.getStickerImages() as MutableMap<java.lang.String, ImageBitmap>
               )
            == 1.0F,
      null,
      4,
      null
   );
   val var140: FloatArray = PosterGeometry.INSTANCE.stickerBounds(var135.getStickers().get(0) as PosterSticker, var137);
   Checks.check$default(
      c,
      "custom sticker: the bounds are 240 wide and 94 tall for the banner",
      Math.abs(var140[2] - var140[0] - 240.0F) < 1.0F && Math.abs(var140[5] - var140[3] - 93.75F) < 1.0F,
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "custom sticker: the hit test is the picture's box (the far end of a wide banner is hit, the space above it is not)",
      PosterGeometry.INSTANCE.hitSticker(var135, 655.0F, 500.0F) == 0
         && PosterGeometry.INSTANCE.hitSticker(var135, 540.0F, 430.0F) == -1
         && PosterGeometry.INSTANCE.hitSticker(var135, 540.0F, 1190.0F) == 1
         && PosterGeometry.INSTANCE.hitSticker(var135, 610.0F, 1300.0F) == -1,
      null,
      4,
      null
   );
   val bh: Pair = PosterGeometry.INSTANCE.stickerHandle(var135.getStickers().get(0) as PosterSticker, var137);
   Checks.check$default(
      c,
      "custom sticker: the handle is the bottom right corner of the picture's box",
      Math.abs((bh.getFirst() as java.lang.Number).floatValue() - 660.0F) < 0.5F
         && Math.abs((bh.getSecond() as java.lang.Number).floatValue() - 546.875F) < 0.5F,
      null,
      4,
      null
   );
   val var142: PosterSticker = PosterSticker.copy$default(
      var135.getStickers().get(0) as PosterSticker, 0, null, 0.0F, 0.0F, 0.0F, 90.0F, false, null, 223, null
   );
   Checks.check$default(
      c,
      "custom sticker: the hit test follows the turn",
      PosterGeometry.INSTANCE.hitSticker(var142, 540.0F, 610.0F, var137) && !PosterGeometry.INSTANCE.hitSticker(var142, 600.0F, 500.0F, var137),
      null,
      4,
      null
   );
   Checks.check$default(
      c,
      "stickers: the drawn kinds are Burung and Kilau, and the user's own picture",
      CollectionsKt.toList(StickerKind.getEntries() as java.lang.Iterable)
         == CollectionsKt.listOf(new StickerKind[]{StickerKind.BURUNG, StickerKind.KILAU, StickerKind.CUSTOM}),
      null,
      4,
      null
   );
   var var141: java.lang.String = "";

   for (StickerKind k : CollectionsKt.listOf(new StickerKind[]{StickerKind.BURUNG, StickerKind.KILAU})) {
      val corners: PosterState = cardAndStickerChecks$ground();
      val var150: Int = PosterState.addSticker$default(corners, var147, null, 2, null);
      corners.getStickers()
         .set(
            var150, PosterSticker.copy$default(corners.getStickers().get(var150) as PosterSticker, 0, null, 270.0F, 480.0F, 0.9F, 0.0F, false, null, 227, null)
         );
      corners.setSelectedSticker(-1);
      val hu: BufferedImage = decode(PosterExport.renderPng$AuralysDesktop_app$default(PosterExport.INSTANCE, corners, 540, 960, true, 0, false, 0, 64, null));
      val hf: BufferedImage = decode(
         PosterExport.renderPng$AuralysDesktop_app$default(PosterExport.INSTANCE, cardAndStickerChecks$ground(), 540, 960, true, 0, false, 0, 64, null)
      );
      val emptyIcons: DoubleArray = diffBox$default(hu, hf, 0, 4, null);
      if (emptyIcons == null || emptyIcons[6] < 600.0) {
         var141 = "$var141${var147.name()} ";
      }
   }

   c.check("stickers: Burung and Kilau draw a real shape", var141.length() == 0, "empty: $var141");
   val var144: PosterState = new PosterState();
   PosterState.addSticker$default(var144, StickerKind.KILAU, null, 2, null);
   PosterState.addSticker$default(var144, StickerKind.BURUNG, null, 2, null);
   var144.getStickers()
      .set(0, PosterSticker.copy$default(var144.getStickers().get(0) as PosterSticker, 0, null, 400.0F, 500.0F, 1.0F, 0.0F, false, null, 227, null));
   var144.getStickers()
      .set(1, PosterSticker.copy$default(var144.getStickers().get(1) as PosterSticker, 0, null, 440.0F, 520.0F, 1.0F, 0.0F, false, null, 227, null));
   Checks.check$default(
      c,
      "stickers: hit test takes the front-most sticker",
      PosterGeometry.INSTANCE.hitSticker(var144, 420.0F, 510.0F) == 1
         && PosterGeometry.INSTANCE.hitSticker(var144, 300.0F, 420.0F) == 0
         && PosterGeometry.INSTANCE.hitSticker(var144, 900.0F, 1700.0F) == -1,
      null,
      4,
      null
   );
   var144.getStickers()
      .set(0, PosterSticker.copy$default(var144.getStickers().get(0) as PosterSticker, 0, null, 700.0F, 900.0F, 1.0F, 45.0F, false, null, 195, null));
   Checks.check$default(
      c,
      "stickers: the hit test follows the rotated bounds",
      PosterGeometry.hitSticker$default(PosterGeometry.INSTANCE, var144.getStickers().get(0) as PosterSticker, 850.0F, 900.0F, 0.0F, 8, null)
         && !PosterGeometry.hitSticker$default(PosterGeometry.INSTANCE, var144.getStickers().get(0) as PosterSticker, 810.0F, 1010.0F, 0.0F, 8, null),
      null,
      4,
      null
   );
   val var148: Pair = PosterGeometry.stickerHandle$default(PosterGeometry.INSTANCE, var144.getStickers().get(0) as PosterSticker, 0.0F, 2, null);
   val var149: FloatArray = PosterGeometry.stickerBounds$default(PosterGeometry.INSTANCE, var144.getStickers().get(0) as PosterSticker, 0.0F, 2, null);
   val var151: java.lang.Iterable = RangesKt.until(0, 4) as java.lang.Iterable;
   var var202: Boolean;
   if (var151 is java.util.Collection && (var151 as java.util.Collection).isEmpty()) {
      var202 = false;
   } else {
      val var155: java.util.Iterator = var151.iterator();

      while (true) {
         if (!var155.hasNext()) {
            var202 = false;
            break;
         }

         val var157: Int = (var155 as IntIterator).nextInt();
         if (Math.abs(var149[var157 * 2] - (var148.getFirst() as java.lang.Number).floatValue()) < 0.5F
            && Math.abs(var149[var157 * 2 + 1] - (var148.getSecond() as java.lang.Number).floatValue()) < 0.5F) {
            var202 = true;
            break;
         }
      }
   }

   Checks.check$default(c, "stickers: the handle is a corner of the bounds", var202, null, 4, null);
   val var152: PosterSticker = new PosterSticker(1, StickerKind.BURUNG, 500.0F, 500.0F, 1.0F, 0.0F, false, null, 128, null);
   val var154: Pair = PosterGeometry.stickerHandle$default(PosterGeometry.INSTANCE, var152, 0.0F, 2, null);
   val var156: Pair = PosterGeometry.stickerHandle$default(
      PosterGeometry.INSTANCE, PosterSticker.copy$default(var152, 0, null, 0.0F, 0.0F, 0.0F, 0.0F, true, null, 191, null), 0.0F, 2, null
   );
   Checks.check$default(
      c,
      "stickers: the handle stays at the bottom right of the bounds, mirrored or not",
      Math.abs((var154.getFirst() as java.lang.Number).floatValue() - 620.0F) < 0.5F
         && Math.abs((var154.getSecond() as java.lang.Number).floatValue() - 620.0F) < 0.5F
         && Math.abs((var156.getFirst() as java.lang.Number).floatValue() - 620.0F) < 0.5F
         && Math.abs((var156.getSecond() as java.lang.Number).floatValue() - 620.0F) < 0.5F,
      null,
      4,
      null
   );
   var var158: java.lang.String = "";

   for (StickerKind kx : CollectionsKt.listOf(new StickerKind[]{StickerKind.BURUNG, StickerKind.KILAU})) {
      val covered: ImageComposeScene = new ImageComposeScene(
         96,
         96,
         DensityKt.Density$default(1.0F, 0.0F, 2, null),
         null,
         ComposableLambdaKt.composableLambdaInstance(1252683882, true, PosterTestKt::cardAndStickerChecks$lambda$37) as Function2,
         8,
         null
      );
      val var203: Data = Image.encodeToData$default(covered.render(0L), EncodedImageFormat.PNG, 0, 0, 6, null);
      val after: BufferedImage = decode(var203.getBytes());
      covered.close();
      var det: Int = 0;

      for (int yy = 0; yy < 96; yy++) {
         for (int xx = 0; xx < 96; xx++) {
            if (after.getRGB(camera, lv) ushr 24 > 200) {
               det++;
            }
         }
      }

      if (det < 400) {
         var158 = "$var158${kx.name()} ";
      }
   }

   c.check("stickers: the picker icons of Burung and Kilau draw a real shape in their box", var158.length() == 0, "empty: $var158");
   val var159: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, null, false, 8, null));
   val var204: BufferedImage = decode(PosterExport.INSTANCE.renderPng(var159));
   val var162: Int = markPixels(var204, 215);
   var var163: Int = 0;

   for (int var165 = ((java.util.Collection)m.getPoses()).size(); i < var165; i++) {
      var159.getPoses().set(var163, new CardPose(540.0F, 1830.0F, 1.6F, 0.0F, 0.0F, 0.0F, 0.0F, 120, null));
   }

   (var159.getStickerImages() as java.util.Map).put("w", var97);
   var163 = var159.addSticker(StickerKind.CUSTOM, "w");
   var159.getStickers()
      .set(var163, PosterSticker.copy$default(var159.getStickers().get(var163) as PosterSticker, 0, null, 540.0F, 1830.0F, 4.0F, 0.0F, false, null, 227, null));
   val var167: Int = PosterState.addSticker$default(var159, StickerKind.BURUNG, null, 2, null);
   var159.getStickers()
      .set(var167, PosterSticker.copy$default(var159.getStickers().get(var167) as PosterSticker, 0, null, 600.0F, 1820.0F, 3.0F, 0.0F, false, null, 227, null));
   val var205: BufferedImage = decode(PosterExport.INSTANCE.renderPng(var159));
   val var166: Int = markPixels(var205, 215);
   c.check(
      "mark: the mark stays on top of stickers and cards laid over it",
      (double)var166 > (double)var162 * 0.8 && (double)var166 < (double)var162 * 1.4,
      "before $var162 after $var166"
   );
   val var211: BufferedImage = decode(PosterExport.INSTANCE.renderPng$AuralysDesktop_app(var159, 1080, 1920, false, 0, true, 2));
   Checks.check$default(
      c, "mark: the preview with a selected sticker still shows the mark", (double)markPixels(var211, 215) > (double)var162 * 0.7, null, 4, null
   );
   val var168: Function0 = PosterTestKt::cardAndStickerChecks$lambda$39;
   Checks.check$default(
      c,
      "cards: the export with thick tilted cards, lifted cards and stickers is the same bytes twice",
      Arrays.equals(PosterExport.INSTANCE.renderPng(var168.invoke() as PosterState), PosterExport.INSTANCE.renderPng(var168.invoke() as PosterState)),
      null,
      4,
      null
   );
   var `$this$map$ivx`: java.lang.Iterable = (new IntRange(0, 2)) as java.lang.Iterable;
   val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$ivx`, 10));
   val flatBack: java.util.Iterator = `$this$map$ivx`.iterator();

   while (flatBack.hasNext()) {
      `destination$iv$ivx`.add(
         PosterExport.INSTANCE.renderPng$AuralysDesktop_app(var168.invoke() as PosterState, 1080, 1920, false, (flatBack as IntIterator).nextInt(), false, 3).length
      );
   }

   `$this$map$ivx` = `destination$iv$ivx` as java.util.List;
   var var206: Boolean;
   if (`destination$iv$ivx` as java.util.List is java.util.Collection && ((`destination$iv$ivx` as java.util.List) as java.util.Collection).isEmpty()) {
      var206 = true;
   } else {
      label585: {
         for (Object element$iv : $this$map$ivx) {
            if ((var177 as java.lang.Number).intValue() <= 1000) {
               var206 = false;
               break label585;
            }
         }

         var206 = true;
      }
   }

   Checks.check$default(c, "cards: the new card look draws at levels 0, 1 and 2", var206, null, 4, null);
   val var173: Float = PosterGeometry.INSTANCE.cameraFor(0.5F);
   Checks.check$default(
      c,
      "cards: the perspective slider maps to a camera (far when flat, near when strong)",
      PosterGeometry.INSTANCE.cameraFor(0.0F) > var173 && var173 > PosterGeometry.INSTANCE.cameraFor(1.0F) && Math.abs(var173 - 1200.0F) < 250.0F,
      null,
      4,
      null
   );
   val var175: CardPose = new CardPose(540.0F, 960.0F, 1.0F, 0.0F, 0.0F, 30.0F, 0.0F, 64, null);
   val var176: FloatArray = PosterGeometry.outline$default(PosterGeometry.INSTANCE, var175, 1100.0F, 0.0F, 48.0F, 0, 16, null);
   val var178: FloatArray = PosterGeometry.outline$default(PosterGeometry.INSTANCE, var175, 1100.0F, 30.0F, 48.0F, 0, 16, null);
   var var180: Float = 0.0F;
   var ix: Int = 0;

   for (int var184 = frontO.length; ix < var184; ix++) {
      var180 = Math.max(var180, Math.abs(var176[ix] - var178[ix]));
   }

   val var183: FloatArray = PosterGeometry.outline$default(
      PosterGeometry.INSTANCE, new CardPose(540.0F, 960.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null), 1100.0F, 30.0F, 48.0F, 0, 16, null
   );
   val var185: FloatArray = PosterGeometry.outline$default(
      PosterGeometry.INSTANCE, new CardPose(540.0F, 960.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 124, null), 1100.0F, 0.0F, 48.0F, 0, 16, null
   );
   c.check(
      "cards: a tilted card shows its side (the back outline moves), a card facing the camera hides it (the back is smaller, behind the front)",
      var180 > 8.0F && cardAndStickerChecks$width(var183) < cardAndStickerChecks$width(var185),
      "tilted $var180 flat ${cardAndStickerChecks$width(var183)} vs ${cardAndStickerChecks$width(var185)}"
   );
}

fun `brushChecks$next`(seed: LongRef): Float {
   seed.element = seed.element * 6364136223846793005L + 1442695040888963407L;
   return (float)(seed.element ushr 40 and 16777215L) / 1.6777216E7F;
}

fun `exportChecks$survives`(`$c`: Checks, name: java.lang.String, build: () -> PosterState) {
   var ok: Any;
   try {
      ok = Result.constructor-impl(PosterExport.INSTANCE.renderPng(build.invoke() as PosterState));
   } catch (var10: java.lang.Throwable) {
      ok = Result.constructor-impl(ResultKt.createFailure(var10));
   }

   var var13: Boolean;
   label40: {
      if (Result.isSuccess-impl(ok)) {
         val var10000: Any = if (Result.isFailure-impl(ok)) null else ok;
         val im: BufferedImage = decode(var10000 as ByteArray);
         if (im.getWidth() == 1080 && im.getHeight() == 1920) {
            var13 = true;
            break label40;
         }
      }

      var13 = false;
   }

   var var14: java.lang.String;
   var var10001: java.lang.String;
   label29: {
      var10001 = "export: $name does not throw and is 1080 x 1920";
      val var10003: java.lang.Throwable = Result.exceptionOrNull-impl(ok);
      if (var10003 != null) {
         var14 = var10003.toString();
         if (var14 != null) {
            break label29;
         }
      }

      var14 = "";
   }

   `$c`.check(var10001, var13, var14);
}

fun `fxChecks$base`(photo: PosterPhoto): PosterState {
   return PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, photo, false, 8, null));
}

fun `fxChecks$differs`(`$c`: Checks, plain: ByteArray, photo: PosterPhoto, name: java.lang.String, tweak: (PosterState?) -> Unit): ByteArray {
   val s: PosterState = fxChecks$base(photo);
   tweak.invoke(s);
   val png: ByteArray = PosterExport.INSTANCE.renderPng(s);
   Checks.check$default(`$c`, "fx: $name changes the picture", !Arrays.equals(png, plain), null, 4, null);
   return png;
}

fun `cardAndStickerChecks$base`(photo: PosterPhoto): PosterState {
   return PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, photo, false, 8, null));
}

fun `cardAndStickerChecks$changes`(`$c`: Checks, plain: ByteArray, photo: PosterPhoto, name: java.lang.String, tweak: (PosterState?) -> Unit) {
   val s: PosterState = cardAndStickerChecks$base(photo);
   tweak.invoke(s);
   Checks.check$default(`$c`, "cards: $name changes the picture", !Arrays.equals(PosterExport.INSTANCE.renderPng(s), plain), null, 4, null);
}

fun `cardAndStickerChecks$probe`(photo: PosterPhoto, lift: Float, strength: Float): Int {
   val s: PosterState = PosterSamplesKt.clean(PosterSamples.state$default(PosterSamples.INSTANCE, 1, PosterLayout.ORBIT, photo, false, 8, null));
   s.getPoses().set(0, new CardPose(300.0F, 500.0F, 1.0F, 0.0F, 0.0F, 0.0F, lift));
   s.setShadowAngle(90.0F);
   s.setShadowStrength(strength);
   s.setShadowDistance(0.5F);
   s.setShadowBlur(0.5F);
   val var10000: BufferedImage = decode(PosterExport.INSTANCE.renderPng(s));
   return lum(var10000, 300, 892);
}

fun `cardAndStickerChecks$ground`(): PosterState {
   val var0: PosterState = PosterSamplesKt.clean(new PosterState());
   var0.setGlow(0.0F);
   var0.setDim(0.0F);
   return var0;
}

fun `cardAndStickerChecks$withCustom`(img: ImageBitmap, build: (PosterSticker?) -> PosterSticker): BufferedImage {
   val s: PosterState = cardAndStickerChecks$ground();
   (s.getStickerImages() as java.util.Map).put("k", img);
   val i: Int = s.addSticker(StickerKind.CUSTOM, "k");
   s.getStickers().set(i, build.invoke(s.getStickers().get(i)));
   s.setSelectedSticker(-1);
   val var10000: BufferedImage = decode(PosterExport.INSTANCE.renderPng(s));
   return var10000;
}

fun `cardAndStickerChecks$width`(o: FloatArray): Float {
   var lo: Float = java.lang.Float.MAX_VALUE;
   var hi: Float = -java.lang.Float.MAX_VALUE;
   var i: Int = 0;

   for (int var4 = o.length / 2; i < var4; i++) {
      lo = Math.min(lo, o[i * 2]);
      hi = Math.max(hi, o[i * 2]);
   }

   return hi - lo;
}

fun `exportChecks$lambda$2`(): PosterState {
   return PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, null, false, 8, null);
}

fun `exportChecks$lambda$3`(): PosterState {
   return PosterSamples.INSTANCE.state(5, PosterLayout.ORBIT, null, false);
}

fun `exportChecks$lambda$4`(): PosterState {
   return PosterSamples.INSTANCE.state(5, PosterLayout.TUMPUK, PosterSamples.syntheticPhoto$default(PosterSamples.INSTANCE, 0, 0, 3, null), false);
}

fun `exportChecks$lambda$5`(`$n`: Int, `$layout`: PosterLayout): PosterState {
   return PosterSamples.state$default(
      PosterSamples.INSTANCE, `$n`, `$layout`, if (`$n` % 2 == 0) PosterSamples.INSTANCE.syntheticPhoto(270, 480) else null, false, 8, null
   );
}

fun `exportChecks$lambda$6`(): PosterState {
   return new PosterState();
}

fun `exportChecks$lambda$7`(): PosterState {
   val var0: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, null, false, 8, null);
   var0.getPoses().clear();
   return var0;
}

fun `exportChecks$lambda$8`(): PosterState {
   val var0: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, null, false, 8, null);
   var0.getPoses().set(1, new CardPose(-900.0F, 4000.0F, 1.8F, 170.0F, 80.0F, 85.0F, 0.0F, 64, null));
   return var0;
}

fun `exportChecks$lambda$9`(): PosterState {
   return PosterSamples.state$default(PosterSamples.INSTANCE, 2, PosterLayout.ORBIT, fullMask(1, 1, 255), false, 8, null);
}

fun `exportChecks$lambda$10`(): PosterState {
   return PosterSamples.state$default(PosterSamples.INSTANCE, 2, PosterLayout.ORBIT, fullMask(2400, 300, 255), false, 8, null);
}

fun `exportChecks$lambda$11`(): PosterState {
   val var0: PosterState = PosterSamples.state$default(
      PosterSamples.INSTANCE, 5, PosterLayout.KOLOM, PosterSamples.syntheticPhoto$default(PosterSamples.INSTANCE, 0, 0, 3, null), false, 8, null
   );
   var0.setGlow(1.0F);
   var0.setGlowTint-Y2TPw74(Color.box-impl(Color.Companion.getRed-0d7_KjU()));
   var0.setDim(0.7F);
   var0.setBlur(1.0F);
   var0.setPhotoZoom(4.0F);
   var0.setPhotoPanX(900.0F);
   var0.setPhotoPanY(-900.0F);
   var0.setShowMark(false);
   var0.setSelected(4);
   return var0;
}

fun `exportChecks$lambda$12`(): PosterState {
   val var0: PosterState = PosterSamples.state$default(
      PosterSamples.INSTANCE, 5, PosterLayout.DERET, PosterSamples.syntheticPhoto$default(PosterSamples.INSTANCE, 0, 0, 3, null), false, 8, null
   );
   var0.setGlow(0.0F);
   var0.setDim(0.0F);
   var0.setBlur(0.0F);
   var0.setPhotoZoom(0.3F);
   return var0;
}

fun `exportChecks$lambda$13`(): PosterState {
   val var0: PosterState = new PosterState();
   var0.setSongs(
      CollectionsKt.listOf(
         new PosterSong[]{
            new PosterSong("e1", "", "", null, 0),
            new PosterSong("e2", StringsKt.repeat("A", 400), StringsKt.repeat("B", 400), null, -5),
            new PosterSong("e3", "日本語のタイトル \ud83c\udfb5", "아티스트", null, 99999)
         }
      )
   );
   return var0;
}

fun `exportChecks$lambda$14`(): PosterState {
   val var0: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 3, PosterLayout.ORBIT, fullMask(300, 500, 0), false, 8, null);
   var0.setCutout(CutoutPhase.RUNNING);
   return var0;
}

fun `cacheChecks$lambda$0$2$0`(`$p`: PosterPainter, `$st`: PosterState, `$this$Canvas`: DrawScope): Unit {
   `$p`.draw-_GLGcWc(`$this$Canvas`, `$st`, null, false, 0, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2102470010, startOffset = 28336, endOffset = 28680)
fun `cacheChecks$lambda$0`(`$st`: PosterState, `$painter`: ObjectRef, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C467@28389L7,468@28424L74,469@28519L65,470@28628L42,470@28597L73:PosterTest.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2102470010, `$changed`, -1, "com.auralys.desktop.poster.cacheChecks.<anonymous> (PosterTest.kt:467)");
      }

      val measurer: CompositionLocal = CompositionLocalsKt.getLocalFontFamilyResolver() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `invalid$iv`: Any = `$composer`.consume(measurer);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val resolver: Resolver = `invalid$iv` as Resolver;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1839053380, "CC(remember):PosterTest.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var13: Any = new TextMeasurer(resolver, DensityKt.Density$default(1.0F, 0.0F, 2, null), LayoutDirection.Ltr, 128);
         `$composer`.updateRememberedValue(var13);
         var10000 = var13;
      } else {
         var10000 = `$i$f$cache`;
      }

      val p: TextMeasurer = var10000 as TextMeasurer;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1839056411, "CC(remember):PosterTest.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val `value$iv`: PosterPainter = new PosterPainter(p, false);
         `$painter`.element = `value$iv`;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      } else {
         var10000 = `it$ivx`;
      }

      val var19: PosterPainter = var10000 as PosterPainter;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1839059876, "CC(remember):PosterTest.kt#9igjgp");
      val var24: Boolean = `$composer`.changedInstance(var19) or `$composer`.changedInstance(`$st`);
      `it$ivx` = `$composer`.rememberedValue();
      var var36: Any;
      if (!var24 && `it$ivx` != Composer.Companion.getEmpty()) {
         var36 = `it$ivx`;
      } else {
         var36 = PosterTestKt::cacheChecks$lambda$0$2$0;
         `$composer`.updateRememberedValue(var36);
         var36 = var36;
      }

      val var20: Function1 = var36 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      androidx.compose.foundation.CanvasKt.Canvas((Modifier)var10000, var20, `$composer`, 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `cacheChecks$lambda$1$2$0`(`$painterNow`: PosterPainter, `$st`: PosterState, `$level`: Int, `$this$Canvas`: DrawScope): Unit {
   `$painterNow`.draw-_GLGcWc(`$this$Canvas`, `$st`, null, false, `$level`, null);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -767041243, startOffset = 31299, endOffset = 31679)
fun `cacheChecks$lambda$1`(`$st`: PosterState, `$level`: Int, `$p`: ObjectRef, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C521@31356L7,522@31395L74,523@31503L59,524@31610L55,524@31579L86:PosterTest.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-767041243, `$changed`, -1, "com.auralys.desktop.poster.cacheChecks.<anonymous> (PosterTest.kt:521)");
      }

      val measurer: CompositionLocal = CompositionLocalsKt.getLocalFontFamilyResolver() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `invalid$iv`: Any = `$composer`.consume(measurer);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val resolver: Resolver = `invalid$iv` as Resolver;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1607743535, "CC(remember):PosterTest.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var14: Any = new TextMeasurer(resolver, DensityKt.Density$default(1.0F, 0.0F, 2, null), LayoutDirection.Ltr, 128);
         `$composer`.updateRememberedValue(var14);
         var10000 = var14;
      } else {
         var10000 = `$i$f$cache`;
      }

      val painterNow: TextMeasurer = var10000 as TextMeasurer;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1607746976, "CC(remember):PosterTest.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val `value$iv`: PosterPainter = new PosterPainter(painterNow, false);
         `$p`.element = `value$iv`;
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      } else {
         var10000 = `it$ivx`;
      }

      val var20: PosterPainter = var10000 as PosterPainter;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1607750396, "CC(remember):PosterTest.kt#9igjgp");
      val var25: Boolean = `$composer`.changedInstance(var20) or `$composer`.changedInstance(`$st`) or `$composer`.changed(`$level`);
      `it$ivx` = `$composer`.rememberedValue();
      var var37: Any;
      if (!var25 && `it$ivx` != Composer.Companion.getEmpty()) {
         var37 = `it$ivx`;
      } else {
         var37 = PosterTestKt::cacheChecks$lambda$1$2$0;
         `$composer`.updateRememberedValue(var37);
         var37 = var37;
      }

      val var21: Function1 = var37 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      androidx.compose.foundation.CanvasKt.Canvas((Modifier)var10000, var21, `$composer`, 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2054006787, startOffset = 32926, endOffset = 33109)
fun `brushFrameChecks$lambda$0`(`$st`: PosterState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C554@32975L124:PosterTest.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2054006787, `$changed`, -1, "com.auralys.desktop.poster.brushFrameChecks.<anonymous> (PosterTest.kt:554)");
      }

      val `modifier$iv`: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$iv`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$brushFrameChecks_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -499422582, "C554@33005L92:PosterTest.kt#jtpkeh");
      PosterCanvasKt.PosterCanvasImpl(
         `$st`, SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), false, false, 0, `$composer`, 28080 or PosterState.$stable, 0
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `fxChecks$lambda$0`(it: PosterState): Unit {
   it.setFxLeak(1.0F);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$1`(it: PosterState): Unit {
   it.setFxStreak(1.0F);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$2`(it: PosterState): Unit {
   it.setFxSparkle(1.0F);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$3`(it: PosterState): Unit {
   it.setFxBloom(1.0F);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$4`(it: PosterState): Unit {
   it.setFxGrain(1.0F);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$5`(it: PosterState): Unit {
   it.setFxRim(1.0F);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$6`(it: PosterState): Unit {
   PosterState.addSticker$default(it, StickerKind.BURUNG, null, 2, null);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$7`(it: PosterState): Unit {
   PosterState.addSticker$default(it, StickerKind.KILAU, null, 2, null);
   PosterState.addSticker$default(it, StickerKind.BURUNG, null, 2, null);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$9$0`(`$g`: PosterGrade, it: PosterState): Unit {
   it.setGrade(`$g`);
   return Unit.INSTANCE;
}

fun `fxChecks$lambda$11`(`$photo`: PosterPhoto, `$p`: PosterFxPreset): PosterState {
   val var2: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, `$photo`, false, 8, null);
   var2.applyPreset(`$p`);
   return var2;
}

fun `fxChecks$lambda$12`(`$photo`: PosterPhoto): PosterState {
   val var1: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 4, PosterLayout.TUMPUK, `$photo`, false, 8, null);
   PosterState.addSticker$default(var1, StickerKind.BURUNG, null, 2, null);
   PosterState.addSticker$default(var1, StickerKind.KILAU, null, 2, null);
   return var1;
}

fun `cardAndStickerChecks$lambda$0`(it: PosterState): Unit {
   it.setCardPerspective(0.95F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$1`(it: PosterState): Unit {
   it.setCardThickness(1.0F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$2`(it: PosterState): Unit {
   it.setCardFrost(1.0F);
   it.setCardOpacity(0.4F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$3`(it: PosterState): Unit {
   it.setCardOpacity(0.4F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$4`(it: PosterState): Unit {
   it.setCardCorner(1.0F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$5`(it: PosterState): Unit {
   it.setCardGloss(1.0F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$6`(it: PosterState): Unit {
   it.setCardDof(1.0F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$7`(it: PosterState): Unit {
   it.setShadowStrength(1.0F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$8`(it: PosterState): Unit {
   it.setShadowBlur(1.0F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$9`(it: PosterState): Unit {
   it.setShadowDistance(1.0F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$10`(it: PosterState): Unit {
   it.setShadowAngle(20.0F);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$11`(it: PosterState): Unit {
   it.setShadowTone(ShadowTone.HANGAT);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$12`(it: PosterState): Unit {
   it.setShadowTone(ShadowTone.SAMPUL);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$13`(it: PosterState): Unit {
   var i: Int = 0;

   for (int var2 = ((java.util.Collection)it.getPoses()).size(); i < var2; i++) {
      it.getPoses().set(i, CardPose.copy$default(it.getPoses().get(i) as CardPose, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 63, null));
   }

   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$14`(`$m`: CardMaterial, it: PosterState): Unit {
   it.applyMaterial(`$m`);
   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$18`(it: PosterSticker): PosterSticker {
   return PosterSticker.copy$default(it, 0, null, 540.0F, 900.0F, 1.4F, 0.0F, false, null, 227, null);
}

fun `cardAndStickerChecks$lambda$19`(it: PosterSticker): PosterSticker {
   return PosterSticker.copy$default(it, 0, null, 740.0F, 1100.0F, 1.4F, 0.0F, false, null, 227, null);
}

fun `cardAndStickerChecks$lambda$20`(it: PosterSticker): PosterSticker {
   return PosterSticker.copy$default(it, 0, null, 540.0F, 900.0F, 2.8F, 0.0F, false, null, 227, null);
}

fun `cardAndStickerChecks$lambda$24`(it: PosterSticker): PosterSticker {
   return PosterSticker.copy$default(it, 0, null, 540.0F, 900.0F, 1.6F, 0.0F, false, null, 227, null);
}

fun `cardAndStickerChecks$lambda$27`(it: PosterSticker): PosterSticker {
   return PosterSticker.copy$default(it, 0, null, 540.0F, 900.0F, 1.4F, 90.0F, false, null, 195, null);
}

fun `cardAndStickerChecks$lambda$30`(it: PosterSticker): PosterSticker {
   return PosterSticker.copy$default(it, 0, null, 540.0F, 900.0F, 2.0F, 0.0F, false, null, 227, null);
}

fun `cardAndStickerChecks$lambda$31`(it: PosterSticker): PosterSticker {
   return PosterSticker.copy$default(it, 0, null, 540.0F, 900.0F, 2.0F, 0.0F, true, null, 163, null);
}

fun `cardAndStickerChecks$lambda$33`(it: PosterSticker): PosterSticker {
   return PosterSticker.copy$default(it, 0, null, 540.0F, 900.0F, 0.5F, 0.0F, false, null, 227, null);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1252683882, startOffset = 58804, endOffset = 58849)
fun `cardAndStickerChecks$lambda$37`(`$k`: StickerKind, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C923@58806L41:PosterTest.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1252683882, `$changed`, -1, "com.auralys.desktop.poster.cardAndStickerChecks.<anonymous> (PosterTest.kt:923)");
      }

      PosterStickersKt.StickerPreview(`$k`, SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$composer`, 48, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `cardAndStickerChecks$lambda$39`(`$photo`: PosterPhoto): PosterState {
   val var1: PosterState = PosterSamples.state$default(PosterSamples.INSTANCE, 5, PosterLayout.ORBIT, `$photo`, false, 8, null);
   val it: PosterState = var1;
   var1.setCardThickness(1.0F);
   var1.setCardPerspective(0.8F);
   (var1.getStickerImages() as java.util.Map).put("d", PosterSamples.INSTANCE.customSticker(0));
   var1.addSticker(StickerKind.CUSTOM, "d");
   PosterState.addSticker$default(var1, StickerKind.BURUNG, null, 2, null);
   PosterState.addSticker$default(var1, StickerKind.KILAU, null, 2, null);
   var i: Int = 0;

   for (int var5 = ((java.util.Collection)var1.getPoses()).size(); i < var5; i++) {
      it.getPoses().set(i, CardPose.copy$default(it.getPoses().get(i) as CardPose, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.9F, 63, null));
   }

   return var1;
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      val var0: IntArray = new int[PosterFxPreset.values().length];

      try {
         var0[PosterFxPreset.SINEMA.ordinal()] = 1;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[PosterFxPreset.FILM.ordinal()] = 2;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
   }
}
