
package com.auralys.desktop.island

import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.DensityKt
import com.auralys.desktop.LyricLine
import com.auralys.desktop.LyricsState
import java.awt.BasicStroke
import java.awt.Color
import java.awt.Graphics2D
import java.awt.LinearGradientPaint
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.io.File
import java.util.ArrayList
import java.util.Locale
import javax.imageio.ImageIO
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.Data
import org.jetbrains.skia.EncodedImageFormat
import org.jetbrains.skia.Image

private final val batchScenes: List<String> =
   CollectionsKt.listOf(
      new java.lang.String[]{
         "icons",
         "music",
         "light-music",
         "light-compact",
         "light-line",
         "light-lyrics",
         "light-toast",
         "light-volume",
         "light-menu",
         "record-compact",
         "record-music",
         "record-light-music",
         "record-light-lyrics",
         "sampul-music",
         "sampul-lyrics",
         "sampul-bright-music",
         "sampul-bright-lyrics",
         "circle-music",
         "pink-wave-dot-music",
         "blue-thick-music",
         "bare-music",
         "bare-compact",
         "bare-line",
         "soft-music-float",
         "white-light-compact",
         "lyrics",
         "compact",
         "line",
         "toast",
         "volume",
         "menu"
      }
   )

private fun busyBackdrop(w: Int, h: Int, s: Int): BufferedImage {
   val img: BufferedImage = new BufferedImage(w, h, 1);
   val g: Graphics2D = img.createGraphics();
   g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
   g.setPaint(
      new LinearGradientPaint(
         0.0F,
         0.0F,
         (float)w,
         (float)h,
         new float[]{0.0F, 0.35F, 0.7F, 1.0F},
         new Color[]{new Color(2051705), new Color(5219271), new Color(15320170), new Color(15167313)}
      )
   );
   g.fillRect(0, 0, w, h);
   g.setColor(new Color(255, 255, 255, 40));
   g.fillOval(w / 6, h / 3, w / 3, h);
   busyBackdrop$win(g, s, 30 * s, 110 * s, 300 * s, 180 * s, new Color(16053751), new Color(14541286));
   busyBackdrop$win(g, s, w - 330 * s, 120 * s, 300 * s, 170 * s, new Color(1447965), new Color(2764085));
   val var17: Int = 8 * s;
   val var7: IntProgression = RangesKt.step(RangesKt.until(0, 52 * s) as IntProgression, 8 * s);
   var y: Int = var7.getFirst();
   val var9: Int = var7.getLast();
   val var10: Int = var7.getStep();
   if (var10 > 0 && y <= var9 || var10 < 0 && var9 <= y) {
      while (true) {
         val var11: IntProgression = RangesKt.step(RangesKt.until(0, w) as IntProgression, var17);
         var x: Int = var11.getFirst();
         val var13: Int = var11.getLast();
         val var14: Int = var11.getStep();
         if (var14 > 0 && x <= var13 || var14 < 0 && var13 <= x) {
            while (true) {
               if (Math.abs(x + var17 / 2 - w / 2) < 360 * s) {
                  g.setColor(if ((x / var17 + y / var17) % 2 == 0) new Color(13158600) else new Color(9079434));
                  g.fillRect(x, y, var17, var17);
               }

               if (x == var13) {
                  break;
               }

               x += var14;
            }
         }

         if (y == var9) {
            break;
         }

         y += var10;
      }
   }

   g.dispose();
   return img;
}

private fun plainBackdrop(w: Int, h: Int, rgb: Int): BufferedImage {
   val img: BufferedImage = new BufferedImage(w, h, 1);
   val g: Graphics2D = img.createGraphics();
   g.setColor(new Color(rgb));
   g.fillRect(0, 0, w, h);
   g.dispose();
   return img;
}

private fun composite(back: BufferedImage, sink: FakeSink, box: BoxPx): BufferedImage {
   val out: BufferedImage = new BufferedImage(back.getWidth(), back.getHeight(), 1);
   out.getGraphics().drawImage(back, 0, 0, null);
   var y: Int = 0;

   for (int var5 = box.getH(); y < var5; y++) {
      var x: Int = 0;

      for (int var7 = box.getW(); x < var7; x++) {
         val p: Int = sink.pixel(x, y);
         val a: Int = p ushr 24;
         if (p ushr 24 != 0) {
            val dx: Int = box.getX() + x;
            val dy: Int = box.getY() + y;
            if (dx >= 0 && dy >= 0 && dx < out.getWidth() && dy < out.getHeight()) {
               val d: Int = out.getRGB(dx, dy);
               out.setRGB(dx, dy, composite$ch(p, d, a, 16) shl 16 or composite$ch(p, d, a, 8) shl 8 or composite$ch(p, d, a, 0));
            }
         }
      }
   }

   return out;
}

private fun redOutline(img: BufferedImage, box: BoxPx, surface: IslandSurface, scale: Float, off: Float) {
   val g: Graphics2D = img.createGraphics();
   g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
   g.setColor(new Color(224, 32, 32));
   g.setStroke(new BasicStroke(1.6F * scale));
   val tw: Double = IslandMetrics.INSTANCE.restWidthPx(surface, 0.0F, scale);
   val th: Double = IslandMetrics.INSTANCE.restHeightPx(surface, scale);
   val f: Double = IslandMetrics.INSTANCE.restFlarePx(surface, false, scale);
   val rb: Double = IslandMetrics.INSTANCE.bottomRadiusDp(surface, (float)th / scale) * scale;
   val d: Double = (double)off * scale;
   val xl: Double = box.getX() + (box.getW() - tw) / 2.0;
   val xr: Double = xl + tw;
   val y0: Double = box.getY();
   val p: java.awt.geom.Path2D.Double = new java.awt.geom.Path2D.Double();
   p.moveTo(xl - f - (double)((float)6 * scale), y0);
   p.lineTo(xl - f, y0);
   p.append(new java.awt.geom.Arc2D.Double(xl - f - (f - d), y0 + f - (f - d), (double)2 * (f - d), (double)2 * (f - d), 90.0, -90.0, 0), true);
   p.lineTo(xl - d, y0 + th - rb);
   p.append(new java.awt.geom.Arc2D.Double(xl + rb - (rb + d), y0 + th - rb - (rb + d), (double)2 * (rb + d), (double)2 * (rb + d), 180.0, 90.0, 0), true);
   p.lineTo(xr - rb, y0 + th + d);
   p.append(new java.awt.geom.Arc2D.Double(xr - rb - (rb + d), y0 + th - rb - (rb + d), (double)2 * (rb + d), (double)2 * (rb + d), 270.0, 90.0, 0), true);
   p.lineTo(xr + d, y0 + f);
   p.append(new java.awt.geom.Arc2D.Double(xr + f - (f - d), y0 + f - (f - d), (double)2 * (f - d), (double)2 * (f - d), 180.0, -90.0, 0), true);
   p.lineTo(xr + f + (double)((float)6 * scale), y0);
   g.draw(p);
   g.dispose();
}

private fun demoSim(dpi: Int, cfg: IslandConfig, cover: ImageBitmap, tint: androidx.compose.ui.graphics.Color?): IslandSim {
   val sim: IslandSim = new IslandSim(dpi, 0, cfg, 1000 * (dpi / 96), 320 * (dpi / 96));
   sim.setCover(cover);
   sim.setTint-Y2TPw74(tint);
   sim.getSource().setUrl("demo://cover");
   sim.getSource().setLyr(new LyricsState.Synced(IslandDevKt.getDemoLyricLines(), null, 2, null));
   sim.getSource().seek(2000L);
   return sim;
}

private fun applyLook(name: String, c: IslandConfig): IslandConfig? {
   switch (name.hashCode()) {
      case -1360216880:
         if (name.equals("circle")) {
            return IslandConfig.copy$default(
               c,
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
               IslandCoverShape.LINGKARAN,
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
               -2049,
               255,
               null
            );
         }
         break;
      case -934908847:
         if (name.equals("record")) {
            return IslandConfig.copy$default(
               c,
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
               IslandCoverShape.PIRINGAN,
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
               -2049,
               255,
               null
            );
         }
         break;
      case -909674808:
         if (name.equals("sampul")) {
            return IslandConfig.copy$default(
               c,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.SAMPUL,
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
               -257,
               255,
               null
            );
         }
         break;
      case 99657:
         if (name.equals("dot")) {
            return IslandConfig.copy$default(
               c,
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
               IslandProgressStyle.TITIK,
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
               -268435457,
               255,
               null
            );
         }
         break;
      case 109385:
         if (name.equals("p70")) {
            return IslandConfig.copy$default(
               c,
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
               70,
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
               -8193,
               255,
               null
            );
         }
         break;
      case 3016370:
         if (name.equals("bare")) {
            return IslandConfig.copy$default(
               c,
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
               -133169153,
               255,
               null
            );
         }
         break;
      case 3027034:
         if (name.equals("blue")) {
            return IslandConfig.copy$default(
               c,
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
               IslandAccent.BIRU,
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
               -536870913,
               255,
               null
            );
         }
         break;
      case 3385253:
         if (name.equals("p115")) {
            return IslandConfig.copy$default(
               c,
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
               115,
               0,
               0,
               80,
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
               -73729,
               255,
               null
            );
         }
         break;
      case 3385341:
         if (name.equals("p140")) {
            return IslandConfig.copy$default(
               c,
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
               140,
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
               -8193,
               255,
               null
            );
         }
         break;
      case 3441014:
         if (name.equals("pink")) {
            return IslandConfig.copy$default(
               c,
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
               IslandAccent.MERAH_MUDA,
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
               -536870913,
               255,
               null
            );
         }
         break;
      case 3535914:
         if (name.equals("soft")) {
            return IslandConfig.copy$default(
               c,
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
               85,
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
               -98305,
               255,
               null
            );
         }
         break;
      case 3642105:
         if (name.equals("wave")) {
            return IslandConfig.copy$default(
               c,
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
               IslandBarsStyle.GELOMBANG,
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
               -134217729,
               255,
               null
            );
         }
         break;
      case 102970646:
         if (name.equals("light")) {
            return IslandConfig.copy$default(
               c,
               false,
               null,
               false,
               false,
               0,
               false,
               false,
               false,
               IslandThemeMode.TERANG,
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
               -257,
               255,
               null
            );
         }
         break;
      case 110330781:
         if (name.equals("thick")) {
            return IslandConfig.copy$default(
               c,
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
               IslandProgressStyle.TEBAL,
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
               -268435457,
               255,
               null
            );
         }
      default:
   }

   return null;
}

public fun islandShot(scene: String, out: String) {
   if (scene == "island-batch") {
      for (java.lang.String n : batchScenes) {
         shootOne("island-$n", StringsKt.replace$default(out, ".png", "-$n.png", false, 4, null));
      }
   } else {
      shootOne(scene, out);
   }

   System.exit(0);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

private fun shootOne(scene: String, out: String) {
   System.out.println("=== ISLAND SHOT: '$scene' drawn offscreen over a made-up desktop (no window, no screen) ===");
   IslandDevKt.devData();
   val var2: Pair = IslandDevKt.demoCover();
   val cover: ImageBitmap = var2.component1() as ImageBitmap;
   val tint: androidx.compose.ui.graphics.Color = var2.component2() as androidx.compose.ui.graphics.Color;
   if (scene == "island-corners") {
      corners-t9lfQc4(out, cover, tint);
   } else if (scene == "island-icons") {
      iconSheet(out);
   } else if (StringsKt.startsWith$default(scene, "island-colors", false, 2, null)) {
      IslandQaTestsKt.colorSheets(out, StringsKt.removePrefix(StringsKt.removePrefix(scene, "island-colors"), "-"));
   } else {
      var look: IslandConfig = new IslandConfig(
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
      var base: java.lang.String = scene;
      var onWhite: Boolean = false;
      var shotTint: androidx.compose.ui.graphics.Color = tint;

      while (true) {
         val rest: java.lang.String = StringsKt.removePrefix(base, "island-");
         val s: java.lang.String = StringsKt.substringBefore$default(rest, '-', null, 2, null);
         if (s == "white") {
            onWhite = true;
            base = "island-${StringsKt.removePrefix(rest, "white-")}";
         } else if (s == "bright") {
            shotTint = androidx.compose.ui.graphics.Color.box-impl(ColorKt.Color(4294166603L));
            base = "island-${StringsKt.removePrefix(rest, "bright-")}";
         } else {
            var var10000: IslandConfig = applyLook(s, look);
            if (var10000 == null) {
               val var29: java.util.Iterator = CollectionsKt.listOf(new Integer[]{1, 2}).iterator();

               while (var29.hasNext()) {
                  var dpi: Int;
                  label132: {
                     label131: {
                        var31 = (var29.next() as java.lang.Number).intValue();
                        dpi = 96 * var31;
                        switch (base.hashCode()) {
                           case -1728391735:
                              if (base.equals("island-line-rtl")) {
                                 break label131;
                              }
                              break;
                           case -1389115140:
                              if (base.equals("island-music-float")) {
                                 var10000 = IslandConfig.copy$default(
                                    look,
                                    false,
                                    null,
                                    false,
                                    true,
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
                                    -9,
                                    255,
                                    null
                                 );
                                 break label132;
                              }
                              break;
                           case 540728492:
                              if (base.equals("island-line")) {
                                 break label131;
                              }
                              break;
                           case 1156571643:
                              if (base.equals("island-line-float")) {
                                 var10000 = IslandConfig.copy$default(
                                    look,
                                    false,
                                    IslandStyle.SATU_BARIS,
                                    false,
                                    true,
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
                                    -11,
                                    255,
                                    null
                                 );
                                 break label132;
                              }
                              break;
                           case 1169416695:
                              if (base.equals("island-line-title")) {
                                 break label131;
                              }
                              break;
                           case 1818554517:
                              if (base.equals("island-hot")) {
                                 var10000 = IslandConfig.copy$default(
                                    look,
                                    false,
                                    IslandStyle.TERSEMBUNYI,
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
                                 );
                                 break label132;
                              }
                           default:
                        }

                        var10000 = look;
                        break label132;
                     }

                     var10000 = IslandConfig.copy$default(
                        look,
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
                     );
                  }

                  val sim: IslandSim = demoSim-gP2Z1ig(dpi, var10000, cover, shotTint);
                  val var32: java.lang.Iterable = CollectionsKt.listOf(
                     new java.lang.String[]{"هذا سطر تجريبي قصير", "نكتب كلمات من نسج الخيال", "ونعد النجوم واحدة واحدة", "والريح تحمل الأخبار من بعيد"}
                  );
                  val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var32, 10));
                  var `index$iv$iv`: Int = 0;

                  for (Object item$iv$iv : $this$mapIndexed$iv) {
                     val var24: Int = `index$iv$iv`++;
                     if (var24 < 0) {
                        CollectionsKt.throwIndexOverflow();
                     }

                     `destination$iv$iv`.add(new LyricLine(4000L + (long)var24 * 4300L, `item$iv$iv` as java.lang.String, 0L, 4, null));
                  }

                  sim.getSource()
                     .setLyr(
                        if (base == "island-line-title")
                           LyricsState.None.INSTANCE
                           else
                           (
                              if (base == "island-line-rtl")
                                 new LyricsState.Synced(`destination$iv$iv` as java.util.List, null, 2, null)
                                 else
                                 new LyricsState.Synced(IslandDevKt.getDemoLyricLines(), null, 2, null)
                           )
                     );
                  if (base == "island-music-liked") {
                     sim.getSource().setLikedNow(true);
                  }

                  if (base == "island-music-long-title") {
                     sim.getSource().setTtl("Perahu Kertas di Ujung Dermaga yang Sepi Tempat Kita Menghitung Bintang");
                  }

                  label172: {
                     sim.getCore().sourceChanged();
                     sim.runFor(3600L);
                     sim.getSource().seek(13900L);
                     sim.getCore().sourceChanged();
                     sim.runFor(200L);
                     switch (base.hashCode()) {
                        case -1728391735:
                           if (!base.equals("island-line-rtl")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break label172;
                        case -1389115140:
                           if (!base.equals("island-music-float")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break;
                        case -1383667123:
                           if (!base.equals("island-music-liked")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break;
                        case -806145173:
                           if (!base.equals("island-compact")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break label172;
                        case -415999891:
                           if (!base.equals("island-music")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break;
                        case -409730961:
                           if (!base.equals("island-toast")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }

                           sim.getCore().showToast(IslandToastKind.DOWNLOAD, "Diunduh: Langit Kertas");
                           sim.runFor(900L);
                           break label172;
                        case -36059476:
                           if (!base.equals("island-lyrics")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }

                           IslandSim.hover$default(sim, 0.0F, 1, null);
                           sim.runFor(500L);
                           sim.getAct().getToggleLyrics().invoke();
                           sim.runFor(1500L);
                           sim.getSource().seek(13900L);
                           sim.getCore().sourceChanged();
                           sim.runFor(60L);
                           break label172;
                        case 240829906:
                           if (!base.equals("island-volume")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }

                           sim.getCore().wheel(1);
                           sim.runFor(900L);
                           break label172;
                        case 540728492:
                           if (!base.equals("island-line")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break label172;
                        case 540754455:
                           if (!base.equals("island-menu")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }

                           IslandSim.hover$default(sim, 0.0F, 1, null);
                           sim.getCore().rightDown();
                           sim.runFor(900L);
                           break label172;
                        case 1156571643:
                           if (!base.equals("island-line-float")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break label172;
                        case 1169416695:
                           if (!base.equals("island-line-title")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break label172;
                        case 1801760039:
                           if (!base.equals("island-music-long-title")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }

                           IslandSim.hover$default(sim, 0.0F, 1, null);
                           sim.runFor(1300L);
                           sim.runFor(
                              (long)1500
                                 + IslandMarquee.INSTANCE.travelMs(sim.getCore().getUi().getTitleOverflowMusicPx() / (float)var31) / (long)2
                                 - (long)1100
                           );
                           break label172;
                        case 1818554517:
                           if (!base.equals("island-hot")) {
                              throw new IllegalStateException(("unknown island scene $scene").toString());
                           }
                           break label172;
                        case 1963328435:
                           if (base.equals("island-toast-song")) {
                              sim.getSource().setKey("lagu-2");
                              sim.getSource().setTtl("Pulang Sebelum Fajar");
                              sim.getSource().setArt("Mawar Senja");
                              sim.getCore().sourceChanged();
                              sim.runFor(900L);
                              break label172;
                           }

                           throw new IllegalStateException(("unknown island scene $scene").toString());
                        default:
                           throw new IllegalStateException(("unknown island scene $scene").toString());
                     }

                     IslandSim.hover$default(sim, 0.0F, 1, null);
                     sim.runFor(1500L);
                  }

                  sim.getCore().forceFrame();
                  sim.runFor(40L);
                  val var37: BoxPx = sim.getCore().getBox();
                  if (var37 == null) {
                     throw new IllegalStateException(("the island drew nothing in scene $scene").toString());
                  }

                  val var35: BufferedImage = composite(
                     if (onWhite) plainBackdrop(1000 * var31, 320 * var31, 16777215) else busyBackdrop(1000 * var31, 320 * var31, var31), sim.getSink(), var37
                  );
                  val file: File = new File(StringsKt.replace$default(out, ".png", "-${var31 * 100}.png", false, 4, null));
                  val var38: File = file.getParentFile();
                  if (var38 != null) {
                     var38.mkdirs();
                  }

                  ImageIO.write(var35, "png", file);
                  System.out
                     .println("saved ${file.getPath()} (surface ${sim.getCore().getModel().getSurface()}, box $var37, ${sim.getCore().getFrames()} frames)");
               }

               return;
            }

            look = var10000;
            base = "island-${StringsKt.removePrefix(rest, "$s-")}";
         }
      }
   }
}

private fun corners(out: String, cover: ImageBitmap, tint: androidx.compose.ui.graphics.Color?) {
   val var3: java.util.Iterator = CollectionsKt.listOf(new Integer[]{1, 2}).iterator();

   while (var3.hasNext()) {
      val var18: Int = (var3.next() as java.lang.Number).intValue();
      val dpi: Int = 96 * var18;

      for (IslandSurface surface : CollectionsKt.listOf(new IslandSurface[]{IslandSurface.MUSIC, IslandSurface.COMPACT})) {
         val sim: IslandSim = demoSim-gP2Z1ig(
            dpi,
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
            ),
            cover,
            tint
         );
         sim.getCore().sourceChanged();
         sim.runFor(5200L);
         if (var19 === IslandSurface.MUSIC) {
            IslandSim.hover$default(sim, 0.0F, 1, null);
            sim.runFor(1800L);
         }

         sim.getCore().forceFrame();
         sim.runFor(40L);
         val var10000: BoxPx = sim.getCore().getBox();
         if (var10000 == null) {
            throw new IllegalStateException("nothing drawn".toString());
         }

         val box: BoxPx = var10000;
         val w: Int = 1000 * var18;
         val h: Int = (if (var19 === IslandSurface.MUSIC) 280 else 120) * var18;

         for (Pair var20 : CollectionsKt.listOf(
            new Pair[]{
               TuplesKt.to("white", plainBackdrop(w, (surface == IslandSurface.MUSIC ? 280 : 120) * s, 16777215)),
               TuplesKt.to("black", plainBackdrop(w, h, 0)),
               TuplesKt.to("busy", busyBackdrop(w, h, s))
            }
         )) {
            val kind: java.lang.String = var20.component1() as java.lang.String;
            val shot: BufferedImage = composite(var20.component2() as BufferedImage, sim.getSink(), box);
            redOutline(shot, box, var19, (float)dpi / 96.0F, 4.0F);
            val var10004: java.lang.String = var19.name().toLowerCase(Locale.ROOT);
            val file: File = new File(StringsKt.replace$default(out, ".png", "-$var10004-$kind-${var18 * 100}.png", false, 4, null));
            val var21: File = file.getParentFile();
            if (var21 != null) {
               var21.mkdirs();
            }

            ImageIO.write(shot, "png", file);
            System.out.println("saved ${file.getPath()}");
         }
      }
   }
}

private fun iconSheet(out: String) {
   val scene: ImageComposeScene = new ImageComposeScene(
      1800,
      840,
      DensityKt.Density$default(2.0F, 0.0F, 2, null),
      null,
      ComposableSingletons$IslandShotsKt.INSTANCE.getLambda$-1137638042$AuralysDesktop_app(),
      8,
      null
   );
   scene.render(0L);
   val image: Image = scene.render(32000000L);
   val file: File = new File(out);
   val var10000: File = file.getParentFile();
   if (var10000 != null) {
      var10000.mkdirs();
   }

   val var10001: Data = Image.encodeToData$default(image, EncodedImageFormat.PNG, 0, 0, 6, null);
   FilesKt.writeBytes(file, var10001.getBytes());
   scene.close();
   System.out.println("saved ${file.getPath()}");
}

fun `busyBackdrop$win`(g: Graphics2D, `$s`: Int, x: Int, y: Int, ww: Int, hh: Int, body: Color, bar: Color) {
   g.setColor(body);
   g.fillRoundRect(x, y, ww, hh, 10 * `$s`, 10 * `$s`);
   g.setColor(bar);
   g.fillRoundRect(x, y, ww, 26 * `$s`, 10 * `$s`, 10 * `$s`);
   g.fillRect(x, y + 14 * `$s`, ww, 12 * `$s`);
}

fun `composite$ch`(p: Int, d: Int, a: Int, shift: Int): Int {
   return RangesKt.coerceAtMost((p shr shift and 255) + ((d shr shift and 255) * (255 - a) + 127) / 255, 255);
}
