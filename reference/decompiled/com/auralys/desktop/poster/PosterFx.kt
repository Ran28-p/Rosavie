package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextPainterKt
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import com.auralys.desktop.BrandKt
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterEffects.kt\ncom/auralys/desktop/poster/PosterFx\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 7 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,230:1\n1745#2:231\n1820#2,3:232\n33#3:235\n33#3:259\n33#3:275\n33#3:283\n33#3:293\n53#4,3:236\n53#4,3:240\n53#4,3:244\n53#4,3:248\n53#4,3:252\n53#4,3:256\n53#4,3:260\n53#4,3:264\n53#4,3:268\n53#4,3:272\n53#4,3:276\n53#4,3:280\n53#4,3:284\n85#4:288\n53#4,3:290\n80#4:296\n90#4:299\n53#4,3:301\n53#4,3:305\n30#5:239\n30#5:243\n30#5:247\n30#5:251\n30#5:255\n30#5:263\n30#5:267\n30#5:271\n30#5:279\n30#5:289\n30#5:300\n30#5:304\n54#6:287\n59#6:298\n33#7:294\n32#8:295\n30#9:297\n*S KotlinDebug\n*F\n+ 1 PosterEffects.kt\ncom/auralys/desktop/poster/PosterFx\n*L\n70#1:231\n70#1:232,3\n77#1:235\n128#1:259\n167#1:275\n173#1:283\n196#1:293\n77#1:236,3\n106#1:240,3\n108#1:244,3\n115#1:248,3\n119#1:252,3\n127#1:256,3\n128#1:260,3\n137#1:264,3\n139#1:268,3\n166#1:272,3\n167#1:276,3\n172#1:280,3\n173#1:284,3\n192#1:288\n196#1:290,3\n197#1:296\n200#1:299\n201#1:301,3\n202#1:305,3\n106#1:239\n108#1:243\n115#1:247\n119#1:251\n127#1:255\n137#1:263\n139#1:267\n166#1:271\n172#1:279\n196#1:289\n201#1:300\n202#1:304\n192#1:287\n200#1:298\n196#1:294\n197#1:295\n197#1:297\n*E\n"])
internal object PosterFx {
   private final val NAVY_TOP: Color
   private final val NAVY_BOTTOM: Color
   private final val blobs: List<com.auralys.desktop.poster.PosterFx.Blob> =
      CollectionsKt.listOf(
         new PosterFx.Blob[]{
            new PosterFx.Blob(160.0F, 300.0F, 720.0F, 1.0F),
            new PosterFx.Blob(940.0F, 520.0F, 660.0F, 0.9F),
            new PosterFx.Blob(110.0F, 1460.0F, 720.0F, 0.95F),
            new PosterFx.Blob(980.0F, 1580.0F, 720.0F, 1.0F),
            new PosterFx.Blob(540.0F, 1000.0F, 860.0F, 0.5F)
         }
      )
      private const val MARK_ICON: Float = 58.0F
   private const val MARK_GAP: Float = 16.0F

   public fun glowColor(c: Color): Color {
      val mx: Float = Math.max(Color.getRed-impl(c), Math.max(Color.getGreen-impl(c), Color.getBlue-impl(c)));
      val mn: Float = Math.min(Color.getRed-impl(c), Math.min(Color.getGreen-impl(c), Color.getBlue-impl(c)));
      val l: Float = (mx + mn) / 2.0F;
      val s: Float = if (mx - mn <= 1.0E-4F) 0.0F else (mx - mn) / (1.0F - Math.abs(2.0F * ((mx + mn) / 2.0F) - 1.0F));
      var h: Float = if (mx - mn <= 1.0E-4F)
         0.0F
         else
         (
               if (mx == Color.getRed-impl(c))
                  (Color.getGreen-impl(c) - Color.getBlue-impl(c)) / (mx - mn) % 6.0F
                  else
                  (
                     if (mx == Color.getGreen-impl(c))
                        (Color.getBlue-impl(c) - Color.getRed-impl(c)) / (mx - mn) + 2.0F
                        else
                        (Color.getRed-impl(c) - Color.getGreen-impl(c)) / (mx - mn) + 4.0F
                  )
            )
            * 60.0F;
      if (h < 0.0F) {
         h += 360.0F;
      }

      return this.hsl-XeAY9LY(h, RangesKt.coerceIn(s * 1.3F, 0.4F, 0.92F), RangesKt.coerceIn(l, 0.52F, 0.64F));
   }

   private fun hsl(h: Float, s: Float, l: Float): Color {
      val c: Float = (1.0F - Math.abs(2.0F * l - 1.0F)) * s;
      val x: Float = c * (1.0F - Math.abs(h / 60.0F % 2.0F - 1.0F));
      val m: Float = l - c / 2.0F;
      var var10000: Triple;
      switch ((int)(h / 60.0F) % 6) {
         case 0:
            var10000 = new Triple(c, x, 0.0F);
            break;
         case 1:
            var10000 = new Triple(x, c, 0.0F);
            break;
         case 2:
            var10000 = new Triple(0.0F, c, x);
            break;
         case 3:
            var10000 = new Triple(0.0F, x, c);
            break;
         case 4:
            var10000 = new Triple(x, 0.0F, c);
            break;
         default:
            var10000 = new Triple(c, 0.0F, x);
      }

      return ColorKt.Color$default(
         (var10000.component1() as java.lang.Number).floatValue() + m,
         (var10000.component2() as java.lang.Number).floatValue() + m,
         (var10000.component3() as java.lang.Number).floatValue() + m,
         1.0F,
         null,
         16,
         null
      );
   }

   public fun lightColors(glowTint: Color?, tints: List<Color>, photoMean: Color?): List<Color> {
      if (glowTint != null) {
         return CollectionsKt.listOf(Color.box-impl(this.glowColor-l2rxGTc(glowTint.unbox-impl())));
      } else if (tints.isEmpty()) {
         return if (photoMean != null)
            CollectionsKt.listOf(Color.box-impl(this.glowColor-l2rxGTc(photoMean.unbox-impl())))
            else
            CollectionsKt.listOf(Color.box-impl(ColorKt.Color(4283409384L)));
      } else {
         val `$this$map$iv`: java.lang.Iterable = tints;
         val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(tints, 10));

         for (Object item$iv$iv : $this$map$iv) {
            `destination$iv$iv`.add(Color.box-impl(INSTANCE.glowColor-l2rxGTc((`item$iv$iv` as Color).unbox-impl())));
         }

         return `destination$iv$iv` as MutableList<Color>;
      }
   }

   public fun DrawScope.calmGround(withSun: Boolean) {
      DrawScope.drawRect-AsUm42w$default(
         `$this$calmGround`,
         Companion.verticalGradient-8A-3gB4$default(
            Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(NAVY_TOP), Color.box-impl(NAVY_BOTTOM)}), 0.0F, 1920.0F, 0, 8, null
         ),
         0L,
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(1080.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(1920.0F) and 4294967295L),
         0.0F,
         null,
         null,
         0,
         122,
         null
      );
      if (withSun) {
         BrandKt.drawStripedSun-PrpMGN8(
            `$this$calmGround`,
            -90.0F,
            1180.0F,
            1260.0F,
            Color.Companion.getWhite-0d7_KjU(),
            Color.Companion.getWhite-0d7_KjU(),
            Color.Companion.getWhite-0d7_KjU(),
            0.055F
         );
      }
   }

   public fun DrawScope.glow(colors: List<Color>, strength: Float, level: Int) {
      if (!(strength <= 0.01F) && !colors.isEmpty()) {
         val count: Int = if (level >= 2) 3 else blobs.size();

         for (int i = 0; i < count; i++) {
            val b: PosterFx.Blob = blobs.get(low);
            val `width$iv`: Long = (colors.get(low % colors.size()) as Color).unbox-impl();
            val `$i$f$Size`: Float = RangesKt.coerceAtMost(0.72F * strength * b.getWeight(), 1.0F);
            DrawScope.drawCircle-V9BoPsw$default(
               `$this$glow`,
               Companion.radialGradient-P_Vx-Ks$default(
                  Brush.Companion,
                  new Pair[]{
                     TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(`width$iv`, 0.4F * `$i$f$Size`, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(0.5F, Color.box-impl(Color.copy-wmQWz5c$default(`width$iv`, 0.16F * `$i$f$Size`, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(`width$iv`, 0.0F, 0.0F, 0.0F, 0.0F, 14, null)))
                  },
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(b.getX()) shl 32 or (long)java.lang.Float.floatToRawIntBits(b.getY()) and 4294967295L
                  ),
                  b.getR(),
                  0,
                  8,
                  null
               ),
               b.getR(),
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(b.getX()) shl 32 or (long)java.lang.Float.floatToRawIntBits(b.getY()) and 4294967295L
               ),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
            DrawScope.drawCircle-V9BoPsw$default(
               `$this$glow`,
               Companion.radialGradient-P_Vx-Ks$default(
                  Brush.Companion,
                  new Pair[]{
                     TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(`width$iv`, 0.7F * `$i$f$Size`, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(0.45F, Color.box-impl(Color.copy-wmQWz5c$default(`width$iv`, `$i$f$Size` * 0.3F, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(`width$iv`, 0.0F, 0.0F, 0.0F, 0.0F, 14, null)))
                  },
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(b.getX()) shl 32 or (long)java.lang.Float.floatToRawIntBits(b.getY()) and 4294967295L
                  ),
                  b.getR(),
                  0,
                  8,
                  null
               ),
               b.getR(),
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(b.getX()) shl 32 or (long)java.lang.Float.floatToRawIntBits(b.getY()) and 4294967295L
               ),
               0.0F,
               null,
               null,
               BlendMode.Companion.getScreen-0nO6VwU(),
               56,
               null
            );
         }

         val var21: Long = (colors.get((colors.size() - 1) / 2) as Color).unbox-impl();
         DrawScope.drawRect-AsUm42w$default(
            `$this$glow`,
            Companion.verticalGradient-8A-3gB4$default(
               Brush.Companion,
               new Pair[]{
                  TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(var21, 0.0F, 0.0F, 0.0F, 0.0F, 14, null))),
                  TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(var21, 0.55F * strength, 0.0F, 0.0F, 0.0F, 14, null)))
               },
               1150.0F,
               1920.0F,
               0,
               8,
               null
            ),
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(1150.0F) and 4294967295L),
            Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(1080.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(770.0F) and 4294967295L),
            0.0F,
            null,
            null,
            BlendMode.Companion.getScreen-0nO6VwU(),
            56,
            null
         );
      }
   }

   public fun DrawScope.sparkle(cx: Float, cy: Float, size: Float) {
      DrawScope.drawCircle-V9BoPsw$default(
         `$this$sparkle`,
         Companion.radialGradient-P_Vx-Ks$default(
            Brush.Companion,
            new Pair[]{
               TuplesKt.to(0.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.6F, 0.0F, 0.0F, 0.0F, 14, null))),
               TuplesKt.to(0.35F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null))),
               TuplesKt.to(1.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))
            },
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L),
            size * 1.9F,
            0,
            8,
            null
         ),
         size * 1.9F,
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L),
         0.0F,
         null,
         null,
         BlendMode.Companion.getScreen-0nO6VwU(),
         56,
         null
      );
      val small: Path = SkiaBackedPath_skikoKt.Path();
      small.moveTo(cx, cy - size);
      small.quadraticTo(cx, cy, cx + size, cy);
      small.quadraticTo(cx, cy, cx, cy + size);
      small.quadraticTo(cx, cy, cx - size, cy);
      small.quadraticTo(cx, cy, cx, cy - size);
      small.close();
      DrawScope.drawPath-LG529CI$default(`$this$sparkle`, small, Color.Companion.getWhite-0d7_KjU(), 0.0F, null, null, 0, 60, null);
      val var16: Path = SkiaBackedPath_skikoKt.Path();
      val var18: Float = size * 0.42F;
      var16.moveTo(cx + size * 0.42F, cy - size * 0.42F);
      var16.quadraticTo(cx, cy, cx + var18, cy + var18);
      var16.quadraticTo(cx, cy, cx - var18, cy + var18);
      var16.quadraticTo(cx, cy, cx - var18, cy - var18);
      var16.quadraticTo(cx, cy, cx + var18, cy - var18);
      var16.close();
      DrawScope.drawPath-LG529CI$default(
         `$this$sparkle`,
         var16,
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null),
         0.0F,
         null,
         null,
         0,
         60,
         null
      );
   }

   public fun DrawScope.vignette() {
      DrawScope.drawRect-AsUm42w$default(
         `$this$vignette`,
         Companion.radialGradient-P_Vx-Ks$default(
            Brush.Companion,
            new Pair[]{
               TuplesKt.to(0.58F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())),
               TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.4F, 0.0F, 0.0F, 0.0F, 14, null)))
            },
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(540.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(960.0F) and 4294967295L),
            1180.0F,
            0,
            8,
            null
         ),
         0L,
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(1080.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(1920.0F) and 4294967295L),
         0.0F,
         null,
         null,
         0,
         122,
         null
      );
      DrawScope.drawRect-AsUm42w$default(
         `$this$vignette`,
         Companion.verticalGradient-8A-3gB4$default(
            Brush.Companion,
            new Pair[]{
               TuplesKt.to(0.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())),
               TuplesKt.to(1.0F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null)))
            },
            1640.0F,
            1920.0F,
            0,
            8,
            null
         ),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(1640.0F) and 4294967295L),
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(1080.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(280.0F) and 4294967295L),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
   }

   public fun markBox(textWidth: Int, hasLogo: Boolean): FloatArray {
      return new float[]{(1080 - ((if (hasLogo) 74.0F else 0.0F) + textWidth)) / 2.0F, 1799.0F, (if (hasLogo) 74.0F else 0.0F) + textWidth, 58.0F};
   }

   public fun DrawScope.mark(logo: ImageBitmap?, word: TextLayoutResult) {
      var var18: Float = this.markBox((int)(word.getSize-YbymL2g() shr 32), logo != null)[0];
      if (logo != null) {
         DrawScope.drawRoundRect-u-Aw5IA$default(
            `$this$mark`,
            Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.3F, 0.0F, 0.0F, 0.0F, 14, null),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(var18 - 3.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(1828.0F - 29.0F + 2.0F) and 4294967295L
            ),
            Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(64.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(64.0F) and 4294967295L),
            CornerRadius.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(17.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(17.0F) and 4294967295L
            ),
            null,
            0.0F,
            null,
            0,
            240,
            null
         );
         DrawScope.drawImage-AZ2fEMs$default(
            `$this$mark`,
            logo,
            0L,
            0L,
            IntOffset.constructor-impl((long)((int)var18) shl 32 or (long)((int)(1828.0F - 29.0F)) and 4294967295L),
            IntSize.constructor-impl((long)58 shl 32 or (long)58 and 4294967295L),
            0.0F,
            null,
            null,
            0,
            FilterQuality.Companion.getHigh-f-v9h1I(),
            486,
            null
         );
         var18 += 74.0F;
      }

      val var24: Float = 1828.0F - (int)(word.getSize-YbymL2g() and 4294967295L) / 2.0F;
      TextPainterKt.drawText-d8-rzKo$default(
         `$this$mark`,
         word,
         Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.34F, 0.0F, 0.0F, 0.0F, 14, null),
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(var18 + 1.5F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var24 + 3.0F) and 4294967295L
         ),
         0.0F,
         null,
         null,
         null,
         0,
         248,
         null
      );
      TextPainterKt.drawText-d8-rzKo$default(
         `$this$mark`,
         word,
         Color.copy-wmQWz5c$default(ColorKt.Color(4294112503L), 0.97F, 0.0F, 0.0F, 0.0F, 14, null),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(var18) shl 32 or (long)java.lang.Float.floatToRawIntBits(var24) and 4294967295L),
         0.0F,
         null,
         null,
         null,
         0,
         248,
         null
      );
   }

   public fun meanColor(p: Photo): Color {
      var r: Long = 0L;
      var g: Long = 0L;
      var b: Long = 0L;
      var n: Int = 0;
      val stepX: Int = Math.max(1, p.getW() / 48);
      val stepY: Int = Math.max(1, p.getH() / 48);

      for (int y = 0; y < p.getH(); y += stepY) {
         for (int x = 0; x < p.getW(); x += stepX) {
            val c: Int = p.getArgb()[y * p.getW() + x];
            r += c shr 16 and 255;
            g += c shr 8 and 255;
            b += c and 255;
            n++;
         }
      }

      return if (n == 0)
         ColorKt.Color(4283409384L)
         else
         ColorKt.Color$default((float)r / ((float)n * 255.0F), (float)g / ((float)n * 255.0F), (float)b / ((float)n * 255.0F), 1.0F, null, 16, null);
   }

   private class Blob(x: Float, y: Float, r: Float, weight: Float) {
      public final val x: Float
      public final val y: Float
      public final val r: Float
      public final val weight: Float

      init {
         this.x = x;
         this.y = y;
         this.r = r;
         this.weight = weight;
      }
   }
}
