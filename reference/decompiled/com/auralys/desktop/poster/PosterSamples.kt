package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.CanvasKt
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageBitmapKt
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SkiaBackedPaint_skikoKt
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import com.auralys.desktop.CoverTints
import java.io.File
import java.util.ArrayList
import java.util.Arrays
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.LongRef

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterSamples.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterSamples.kt\ncom/auralys/desktop/poster/PosterSamples\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 CanvasDrawScope.kt\nandroidx/compose/ui/graphics/drawscope/CanvasDrawScope\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,339:1\n1#2:340\n33#3:341\n33#3:354\n33#3:366\n33#3:387\n33#3:400\n33#3:422\n33#3:455\n33#3:461\n33#3:467\n53#4,3:342\n53#4,3:355\n53#4,3:359\n53#4,3:363\n53#4,3:368\n53#4,3:372\n53#4,3:376\n53#4,3:380\n53#4,3:384\n53#4,3:389\n53#4,3:393\n53#4,3:397\n53#4,3:403\n53#4,3:407\n53#4,3:411\n53#4,3:423\n53#4,3:436\n53#4,3:440\n53#4,3:444\n53#4,3:448\n53#4,3:452\n53#4,3:458\n53#4,3:464\n53#4,3:470\n53#4,3:474\n53#4,3:478\n80#4:490\n536#5,9:345\n545#5,8:414\n536#5,9:426\n545#5,8:481\n30#6:358\n30#6:362\n30#6:367\n30#6:371\n30#6:375\n30#6:379\n30#6:383\n30#6:388\n30#6:392\n30#6:396\n30#6:402\n30#6:406\n30#6:410\n30#6:435\n30#6:439\n30#6:443\n30#6:447\n30#6:451\n30#6:457\n30#6:463\n30#6:469\n30#6:473\n30#6:477\n33#7:401\n33#7:456\n33#7:462\n33#7:468\n30#8:489\n*S KotlinDebug\n*F\n+ 1 PosterSamples.kt\ncom/auralys/desktop/poster/PosterSamples\n*L\n43#1:341\n44#1:354\n49#1:366\n67#1:387\n72#1:400\n97#1:422\n106#1:455\n107#1:461\n108#1:467\n43#1:342,3\n44#1:355,3\n48#1:359,3\n49#1:363,3\n52#1:368,3\n53#1:372,3\n54#1:376,3\n65#1:380,3\n67#1:384,3\n70#1:389,3\n71#1:393,3\n72#1:397,3\n75#1:403,3\n76#1:407,3\n77#1:411,3\n97#1:423,3\n100#1:436,3\n101#1:440,3\n102#1:444,3\n103#1:448,3\n106#1:452,3\n107#1:458,3\n108#1:464,3\n118#1:470,3\n120#1:474,3\n121#1:478,3\n134#1:490\n43#1:345,9\n43#1:414,8\n97#1:426,9\n97#1:481,8\n48#1:358\n49#1:362\n52#1:367\n53#1:371\n54#1:375\n65#1:379\n67#1:383\n70#1:388\n71#1:392\n72#1:396\n75#1:402\n76#1:406\n77#1:410\n100#1:435\n101#1:439\n102#1:443\n103#1:447\n106#1:451\n107#1:457\n108#1:463\n118#1:469\n120#1:473\n121#1:477\n72#1:401\n106#1:456\n107#1:462\n108#1:468\n134#1:489\n*E\n"])
internal object PosterSamples {
   public const val SAMPLE_PHOTO: String =
      "C:\\Users\\dava2\\AppData\\Local\\Temp\\claude\\cee0d503831afdd5\\bce68c3c-5d02-4778-bfa5-5b9f5ec20a29\\images\\157.png"
      public final val specs: List<com.auralys.desktop.poster.PosterSamples.Spec> =
      CollectionsKt.listOf(
         new PosterSamples.Spec[]{
            new PosterSamples.Spec("Senja di Ujung Jalan", "Rara Wulandari", 213),
            new PosterSamples.Spec("Arah Pulang", "Dimas & Kala", 187),
            new PosterSamples.Spec("Lampu Kota Menyala Sampai Pagi Hari Tiba", "Langit Timur & Teman Lama", 241),
            new PosterSamples.Spec("Hujan Sore Hari", "Nadira", 199),
            new PosterSamples.Spec("Pelan Pelan Saja", "Kawan Lama", 226)
         }
      )

   public fun song(i: Int): PosterSong {
      val it: PosterSamples.Spec = specs.get(i % specs.size());
      return new PosterSong("sample-$i", it.getTitle(), it.getArtist(), null, it.getSeconds());
   }

   public fun cover(i: Int): ImageBitmap {
      val n: Int = 544;
      val bmp: ImageBitmap = ImageBitmapKt.ImageBitmap-x__-hDU$default(544, 544, 0, false, null, 28, null);
      val canvas: Canvas = CanvasKt.Canvas(bmp);
      val `this_$iv`: CanvasDrawScope = new CanvasDrawScope();
      val `density$iv`: Density = DensityKt.Density$default(1.0F, 0.0F, 2, null);
      val `layoutDirection$iv`: LayoutDirection = LayoutDirection.Ltr;
      val var51: Long = Size.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits((float)544) shl 32 or (long)java.lang.Float.floatToRawIntBits((float)544) and 4294967295L
      );
      val `val1$iv$iv`: DrawParams = `this_$iv`.getDrawParams();
      val `prevDensity$iv`: Density = `val1$iv$iv`.component1();
      val var53: LayoutDirection = `val1$iv$iv`.component2();
      val var54: Canvas = `val1$iv$iv`.component3();
      val `prevSize$iv`: Long = `val1$iv$iv`.component4-NH-jbRc();
      var `$this$draw_yzxVdVo_u24lambda_u241$iv`: DrawParams = `this_$iv`.getDrawParams();
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setDensity(`density$iv`);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setLayoutDirection(`layoutDirection$iv`);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setCanvas(canvas);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setSize-uvyYCjk(var51);
      canvas.save();
      val `$this$cover_u24lambda_u240`: DrawScope = `this_$iv` as DrawScope;
      val full: Long = Size.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits((float)544) shl 32 or (long)java.lang.Float.floatToRawIntBits((float)544) and 4294967295L
      );
      switch (i % 5) {
         case 0:
            DrawScope.drawRect-AsUm42w$default(
               `$this$cover_u24lambda_u240`,
               Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  CollectionsKt.listOf(
                     new Color[]{
                        Color.box-impl(ColorKt.Color(4294947655L)), Color.box-impl(ColorKt.Color(4292430442L)), Color.box-impl(ColorKt.Color(4285148272L))
                     }
                  ),
                  0.0F,
                  0.0F,
                  0,
                  14,
                  null
               ),
               0L,
               full,
               0.0F,
               null,
               null,
               0,
               122,
               null
            );
            DrawScope.drawCircle-VaOC9Bg$default(
               `$this$cover_u24lambda_u240`,
               ColorKt.Color(4294961607L),
               170.0F,
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(272.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(330.0F) and 4294967295L
               ),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );

            for (int k = 0; k < 4; k++) {
               DrawScope.drawRect-n-J9OG0$default(
                  `$this$cover_u24lambda_u240`,
                  ColorKt.Color(4285148272L),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(90.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(330.0F + (float)var75 * 26.0F) and 4294967295L
                  ),
                  Size.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(364.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(8.0F + (float)var75 * 4.0F) and 4294967295L
                  ),
                  0.0F,
                  null,
                  null,
                  0,
                  120,
                  null
               );
            }
            break;
         case 1:
            DrawScope.drawRect-AsUm42w$default(
               `$this$cover_u24lambda_u240`,
               Companion.radialGradient-P_Vx-Ks$default(
                  Brush.Companion,
                  CollectionsKt.listOf(
                     new Color[]{
                        Color.box-impl(ColorKt.Color(4280469432L)), Color.box-impl(ColorKt.Color(4279196812L)), Color.box-impl(ColorKt.Color(4278656581L))
                     }
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(272.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(272.0F) and 4294967295L
                  ),
                  420.0F,
                  0,
                  8,
                  null
               ),
               0L,
               full,
               0.0F,
               null,
               null,
               0,
               122,
               null
            );

            for (int k = 1; k < 5; k++) {
               DrawScope.drawCircle-VaOC9Bg$default(
                  `$this$cover_u24lambda_u240`,
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22F, 0.0F, 0.0F, 0.0F, 14, null),
                  50.0F + (float)var71 * 52.0F,
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(272.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(272.0F) and 4294967295L
                  ),
                  0.0F,
                  (new Stroke(5.0F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
                  null,
                  0,
                  104,
                  null
               );
            }

            DrawScope.drawCircle-VaOC9Bg$default(
               `$this$cover_u24lambda_u240`,
               Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
               26.0F,
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(272.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(272.0F) and 4294967295L
               ),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
            break;
         case 2:
            DrawScope.drawRect-AsUm42w$default(
               `$this$cover_u24lambda_u240`,
               Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  CollectionsKt.listOf(
                     new Color[]{
                        Color.box-impl(ColorKt.Color(4278915632L)), Color.box-impl(ColorKt.Color(4281344079L)), Color.box-impl(ColorKt.Color(4292899135L))
                     }
                  ),
                  0.0F,
                  0.0F,
                  0,
                  14,
                  null
               ),
               0L,
               full,
               0.0F,
               null,
               null,
               0,
               122,
               null
            );
            val var68: LongRef = new LongRef();
            var68.element = 12345L;
            val var84: Byte = 60;

            for (int var101 = 0; var101 < var84; var101++) {
               DrawScope.drawCircle-VaOC9Bg$default(
                  `$this$cover_u24lambda_u240`,
                  Color.copy-wmQWz5c$default(ColorKt.Color(4294955642L), 0.25F + cover$lambda$0$next(var68) * 0.6F, 0.0F, 0.0F, 0.0F, 14, null),
                  2.0F + cover$lambda$0$next(var68) * 7.0F,
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(cover$lambda$0$next(var68) * (float)n) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                        250.0F + cover$lambda$0$next(var68) * 270.0F
                     ) and 4294967295L
                  ),
                  0.0F,
                  null,
                  null,
                  0,
                  120,
                  null
               );
            }

            DrawScope.drawRect-n-J9OG0$default(
               `$this$cover_u24lambda_u240`,
               ColorKt.Color(4278915632L),
               Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(430.0F) and 4294967295L),
               Size.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits((float)n) shl 32 or (long)java.lang.Float.floatToRawIntBits(114.0F) and 4294967295L
               ),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
            break;
         case 3:
            DrawScope.drawRect-AsUm42w$default(
               `$this$cover_u24lambda_u240`,
               Companion.linearGradient-mHitzGk$default(
                  Brush.Companion,
                  CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4287604415L)), Color.box-impl(ColorKt.Color(4282076262L))}),
                  Offset.Companion.getZero-F1C5BW0(),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits((float)544) shl 32 or (long)java.lang.Float.floatToRawIntBits((float)544) and 4294967295L
                  ),
                  0,
                  8,
                  null
               ),
               0L,
               full,
               0.0F,
               null,
               null,
               0,
               122,
               null
            );

            for (int k = 0; k < 14; k++) {
               DrawScope.drawLine-NGM6Ib0$default(
                  `$this$cover_u24lambda_u240`,
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.35F, 0.0F, 0.0F, 0.0F, 14, null),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits((float)var63 * 46.0F - 40.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(0.0F) and 4294967295L
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits((float)var63 * 46.0F - 190.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits((float)n) and 4294967295L
                  ),
                  4.0F,
                  0,
                  null,
                  0.0F,
                  null,
                  0,
                  496,
                  null
               );
            }

            DrawScope.drawRoundRect-u-Aw5IA$default(
               `$this$cover_u24lambda_u240`,
               ColorKt.Color(4279968819L),
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(160.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(190.0F) and 4294967295L
               ),
               Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(224.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(170.0F) and 4294967295L),
               CornerRadius.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(30.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(30.0F) and 4294967295L
               ),
               null,
               0.0F,
               null,
               0,
               240,
               null
            );
            break;
         default:
            DrawScope.drawRect-AsUm42w$default(
               `$this$cover_u24lambda_u240`,
               Companion.linearGradient-mHitzGk$default(
                  Brush.Companion,
                  CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294941638L)), Color.box-impl(ColorKt.Color(4285418456L))}),
                  Offset.Companion.getZero-F1C5BW0(),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits((float)544) shl 32 or (long)java.lang.Float.floatToRawIntBits((float)544) and 4294967295L
                  ),
                  0,
                  8,
                  null
               ),
               0L,
               full,
               0.0F,
               null,
               null,
               0,
               122,
               null
            );
            DrawScope.drawCircle-VaOC9Bg$default(
               `$this$cover_u24lambda_u240`,
               ColorKt.Color(4294960113L),
               200.0F,
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(380.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(190.0F) and 4294967295L
               ),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
            DrawScope.drawCircle-VaOC9Bg$default(
               `$this$cover_u24lambda_u240`,
               Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null),
               36.0F,
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(150.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(400.0F) and 4294967295L
               ),
               0.0F,
               (new Stroke(10.0F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
               null,
               0,
               104,
               null
            );
      }

      canvas.restore();
      `$this$draw_yzxVdVo_u24lambda_u241$iv` = `this_$iv`.getDrawParams();
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setDensity(`prevDensity$iv`);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setLayoutDirection(var53);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setCanvas(var54);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setSize-uvyYCjk(`prevSize$iv`);
      return bmp;
   }

   public fun customSticker(i: Int): ImageBitmap {
      var var10000: Pair;
      switch (i % 3) {
         case 0:
            var10000 = TuplesKt.to(1024, 1024);
            break;
         case 1:
            var10000 = TuplesKt.to(1024, 400);
            break;
         default:
            var10000 = TuplesKt.to(360, 800);
      }

      val w: Int = (var10000.component1() as java.lang.Number).intValue();
      val h: Int = (var10000.component2() as java.lang.Number).intValue();
      val bmp: ImageBitmap = ImageBitmapKt.ImageBitmap-x__-hDU$default(w, h, 0, false, null, 28, null);
      val canvas: Canvas = CanvasKt.Canvas(bmp);
      val `this_$iv`: CanvasDrawScope = new CanvasDrawScope();
      val `density$iv`: Density = DensityKt.Density$default(1.0F, 0.0F, 2, null);
      val `layoutDirection$iv`: LayoutDirection = LayoutDirection.Ltr;
      val var42: Long = Size.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits((float)w) shl 32 or (long)java.lang.Float.floatToRawIntBits((float)h) and 4294967295L
      );
      val `val1$iv$iv`: DrawParams = `this_$iv`.getDrawParams();
      val `prevDensity$iv`: Density = `val1$iv$iv`.component1();
      val var44: LayoutDirection = `val1$iv$iv`.component2();
      val var45: Canvas = `val1$iv$iv`.component3();
      val `prevSize$iv`: Long = `val1$iv$iv`.component4-NH-jbRc();
      var `$this$draw_yzxVdVo_u24lambda_u241$iv`: DrawParams = `this_$iv`.getDrawParams();
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setDensity(`density$iv`);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setLayoutDirection(`layoutDirection$iv`);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setCanvas(canvas);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setSize-uvyYCjk(var42);
      canvas.save();
      val `$this$customSticker_u24lambda_u240`: DrawScope = `this_$iv` as DrawScope;
      switch (i % 3) {
         case 0:
            DrawScope.drawCircle-V9BoPsw$default(
               `$this$customSticker_u24lambda_u240`,
               Companion.radialGradient-P_Vx-Ks$default(
                  Brush.Companion,
                  CollectionsKt.listOf(
                     new Color[]{
                        Color.box-impl(ColorKt.Color(4294955642L)), Color.box-impl(ColorKt.Color(4294937148L)), Color.box-impl(ColorKt.Color(4292428843L))
                     }
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(420.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(400.0F) and 4294967295L
                  ),
                  620.0F,
                  0,
                  8,
                  null
               ),
               480.0F,
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(512.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(512.0F) and 4294967295L
               ),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
            DrawScope.drawCircle-VaOC9Bg$default(
               `$this$customSticker_u24lambda_u240`,
               Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null),
               380.0F,
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(512.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(512.0F) and 4294967295L
               ),
               0.0F,
               (new Stroke(18.0F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
               null,
               0,
               104,
               null
            );

            for (int k = 0; k < 7; k++) {
               DrawScope.drawLine-NGM6Ib0$default(
                  `$this$customSticker_u24lambda_u240`,
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.75F, 0.0F, 0.0F, 0.0F, 14, null),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(512.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(512.0F) and 4294967295L
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(512.0F + 330.0F * (float)Math.cos((double)((float)var59 * 0.9F))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                        512.0F + 330.0F * (float)Math.sin((double)((float)var59 * 0.9F))
                     ) and 4294967295L
                  ),
                  14.0F,
                  0,
                  null,
                  0.0F,
                  null,
                  0,
                  496,
                  null
               );
            }

            DrawScope.drawCircle-VaOC9Bg$default(
               `$this$customSticker_u24lambda_u240`,
               ColorKt.Color(4294964445L),
               90.0F,
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(512.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(512.0F) and 4294967295L
               ),
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
            break;
         case 1:
            DrawScope.drawRoundRect-ZuiqVtQ$default(
               `$this$customSticker_u24lambda_u240`,
               Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4294933114L)), Color.box-impl(ColorKt.Color(4291374920L))}),
                  0.0F,
                  0.0F,
                  0,
                  14,
                  null
               ),
               Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(16.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(16.0F) and 4294967295L),
               Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(992.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(368.0F) and 4294967295L),
               CornerRadius.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(120.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(120.0F) and 4294967295L
               ),
               0.0F,
               null,
               null,
               0,
               240,
               null
            );
            DrawScope.drawRoundRect-u-Aw5IA$default(
               `$this$customSticker_u24lambda_u240`,
               Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
               Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(16.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(16.0F) and 4294967295L),
               Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(992.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(368.0F) and 4294967295L),
               CornerRadius.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(120.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(120.0F) and 4294967295L
               ),
               (new Stroke(14.0F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
               0.0F,
               null,
               0,
               224,
               null
            );

            for (int k = 0; k < 9; k++) {
               DrawScope.drawRoundRect-u-Aw5IA$default(
                  `$this$customSticker_u24lambda_u240`,
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(170.0F + (float)var54 * 80.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                        200.0F - (30.0F + 60.0F * Math.abs((float)Math.sin((double)((float)var54 * 1.3F)))) / 2.0F
                     ) and 4294967295L
                  ),
                  Size.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(34.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                        30.0F + 60.0F * Math.abs((float)Math.sin((double)((float)var54 * 1.3F)))
                     ) and 4294967295L
                  ),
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
            }
            break;
         default:
            val k: Path = SkiaBackedPath_skikoKt.Path();
            k.moveTo(180.0F, 20.0F);
            k.cubicTo(420.0F, 220.0F, 380.0F, 600.0F, 180.0F, 780.0F);
            k.cubicTo(-20.0F, 600.0F, -60.0F, 220.0F, 180.0F, 20.0F);
            k.close();
            DrawScope.drawPath-GBMwjPU$default(
               `$this$customSticker_u24lambda_u240`,
               k,
               Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4287357066L)), Color.box-impl(ColorKt.Color(4280192853L))}),
                  0.0F,
                  0.0F,
                  0,
                  14,
                  null
               ),
               0.0F,
               null,
               null,
               0,
               60,
               null
            );
            DrawScope.drawLine-NGM6Ib0$default(
               `$this$customSticker_u24lambda_u240`,
               Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.8F, 0.0F, 0.0F, 0.0F, 14, null),
               Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(180.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(60.0F) and 4294967295L),
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(180.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(760.0F) and 4294967295L
               ),
               12.0F,
               0,
               null,
               0.0F,
               null,
               0,
               496,
               null
            );

            for (int kx = 1; kx < 6; kx++) {
               DrawScope.drawLine-NGM6Ib0$default(
                  `$this$customSticker_u24lambda_u240`,
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(180.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(120.0F + (float)kx * 110.0F) and 4294967295L
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(70.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(70.0F + (float)kx * 110.0F) and 4294967295L
                  ),
                  8.0F,
                  0,
                  null,
                  0.0F,
                  null,
                  0,
                  496,
                  null
               );
               DrawScope.drawLine-NGM6Ib0$default(
                  `$this$customSticker_u24lambda_u240`,
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(180.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(120.0F + (float)kx * 110.0F) and 4294967295L
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(290.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(70.0F + (float)kx * 110.0F) and 4294967295L
                  ),
                  8.0F,
                  0,
                  null,
                  0.0F,
                  null,
                  0,
                  496,
                  null
               );
            }
      }

      canvas.restore();
      `$this$draw_yzxVdVo_u24lambda_u241$iv` = `this_$iv`.getDrawParams();
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setDensity(`prevDensity$iv`);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setLayoutDirection(var44);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setCanvas(var45);
      `$this$draw_yzxVdVo_u24lambda_u241$iv`.setSize-uvyYCjk(`prevSize$iv`);
      return bmp;
   }

   public fun tint(cover: ImageBitmap): Color? {
      val px: IntArray = new int[4096];
      val small: ImageBitmap = ImageBitmapKt.ImageBitmap-x__-hDU$default(64, 64, 0, false, null, 28, null);
      CanvasKt.Canvas(small)
         .drawImageRect-HPBpro0(
            cover,
            IntOffset.Companion.getZero-nOcc-ac(),
            IntSize.constructor-impl((long)cover.getWidth() shl 32 or (long)cover.getHeight() and 4294967295L),
            IntOffset.Companion.getZero-nOcc-ac(),
            IntSize.constructor-impl((long)64 shl 32 or (long)64 and 4294967295L),
            SkiaBackedPaint_skikoKt.Paint()
         );
      ImageBitmap.readPixels$default(small, px, 0, 0, 64, 64, 0, 0, 96, null);
      return CoverTints.INSTANCE.dominant-ijrfgN4(px);
   }

   public fun state(count: Int, layout: PosterLayout, photo: PosterPhoto?, withCovers: Boolean = true): PosterState {
      val st: PosterState = new PosterState();
      st.setLayout(layout);
      val k: ArrayList = new ArrayList(count);

      for (int c = 0; c < count; c++) {
         k.add(INSTANCE.song(c));
      }

      st.setSongs(k);
      if (withCovers) {
         for (int kx = 0; kx < count; kx++) {
            val var16: ImageBitmap = this.cover(kx);
            (st.getCovers() as java.util.Map).put("sample-$kx", var16);
            val var10000: Color = this.tint-ijrfgN4(var16);
            if (var10000 != null) {
               (st.getTints() as java.util.Map).put("sample-$kx", Color.box-impl(var10000.unbox-impl()));
            }
         }
      }

      if (photo != null) {
         st.setPhoto(photo);
         st.setCutout(CutoutPhase.DONE);
      }

      return st;
   }

   public fun syntheticPhoto(w: Int = 540, h: Int = 960): PosterPhoto {
      val px: IntArray = new int[w * h];
      val a: ByteArray = new byte[w * h];

      for (int y = 0; y < h; y++) {
         for (int x = 0; x < w; x++) {
            val t: Float = (float)y / h;
            val r: Int = (int)(230 - 90 * ((float)y / h));
            val g: Int = (int)(200 - 110 * ((float)y / h));
            val b: Int = (int)(160 - 120 * t);
            val alpha: Float = RangesKt.coerceIn(
               Math.max(
                     1.0F
                        - (float)Math.sqrt(
                           (double)(
                              ((float)x - (float)w * 0.5F) / ((float)w * 0.26F) * (((float)x - (float)w * 0.5F) / ((float)w * 0.26F))
                                 + ((float)y - (float)h * 0.72F) / ((float)h * 0.3F) * (((float)y - (float)h * 0.72F) / ((float)h * 0.3F))
                           )
                        ),
                     1.0F
                        - (float)Math.sqrt(
                           (double)(
                              ((float)x - (float)w * 0.5F) / ((float)w * 0.11F) * (((float)x - (float)w * 0.5F) / ((float)w * 0.11F))
                                 + ((float)y - (float)h * 0.4F) / ((float)h * 0.075F) * (((float)y - (float)h * 0.4F) / ((float)h * 0.075F))
                           )
                        )
                  )
                  * 12.0F,
               0.0F,
               1.0F
            );
            px[y * w + x] = -16777216 or (int)((6961954 shr 16 and 255) * alpha + r * (1 - alpha)) shl 16 or (int)(
               (6961954 shr 8 and 255) * alpha + g * (1 - alpha)
            ) shl 8 or (int)((6961954 and 255) * alpha + b * (1 - alpha));
            a[y * w + x] = (byte)(alpha * 255.0F + 0.5F);
         }
      }

      return new PosterPhoto(new Photo(w, h, px), a);
   }

   public fun samplePhoto(): PosterPhoto? {
      val file: File = new File("C:\\Users\\dava2\\AppData\\Local\\Temp\\claude\\cee0d503831afdd5\\bce68c3c-5d02-4778-bfa5-5b9f5ec20a29\\images\\157.png");
      if (!file.isFile()) {
         return null;
      } else {
         val src: Photo = PhotoLoader.load$default(PhotoLoader.INSTANCE, file, 0, 2, null);
         val matte: Matte = Cutout.run$default(Cutout.INSTANCE, src, 0, 2, null);
         var var10000: ByteArray = matte.getAlpha();
         var10000 = Arrays.copyOf(var10000, var10000.length);
         val maskAlpha: ByteArray = var10000;
         PosterSamplesKt.keepLargest(var10000, matte.getW(), matte.getH());
         System.out
            .println(
               "sample: ${src.getW()} x ${src.getH()}, model ${matte.getModel()}, cut-out ${matte.getMillis()} ms, subject ${(int)(
                  matte.getCoverage() * (float)100
               )} percent"
            );
         val cx0: Int = 83;
         val cy0: Int = 6;
         val w: Int = (645 - 83) * 2;
         val h: Int = (935 - 6) * 2;
         val px: IntArray = new int[w * (935 - 6) * 2];
         val a: ByteArray = new byte[w * (935 - 6) * 2];

         for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
               val ia: Int = this.bilinear(
                  maskAlpha, matte.getW(), matte.getH(), (float)cx0 + ((float)x + 0.5F) / 2.0F - 0.5F, (float)cy0 + ((float)y + 0.5F) / 2.0F - 0.5F
               );
               val ip: Int = this.bilinearArgb(
                  src.getArgb(), src.getW(), src.getH(), (float)cx0 + ((float)x + 0.5F) / 2.0F - 0.5F, (float)cy0 + ((float)y + 0.5F) / 2.0F - 0.5F
               );
               val bg: Int = this.room(x, y, w, h);
               px[y * w + x] = -16777216 or (int)((ip shr 16 and 255) * (ia / 255.0F) + (bg shr 16 and 255) * (1 - ia / 255.0F)) shl 16 or (int)(
                  (ip shr 8 and 255) * (ia / 255.0F) + (bg shr 8 and 255) * (1 - ia / 255.0F)
               ) shl 8 or (int)((ip and 255) * (ia / 255.0F) + (bg and 255) * (1 - ia / 255.0F));
               a[y * w + x] = (byte)ia;
            }
         }

         return new PosterPhoto(new Photo(w, h, px), a);
      }
   }

   private fun bilinear(m: ByteArray, w: Int, h: Int, x: Float, y: Float): Int {
      val xi: Float = RangesKt.coerceIn(x, 0.0F, (float)w - 1.001F);
      val yi: Float = RangesKt.coerceIn(y, 0.0F, (float)h - 1.001F);
      return RangesKt.coerceIn(
         (int)(
            (bilinear$v(m, w, (int)xi, (int)yi) * ((float)1 - (xi - (float)((int)xi))) + bilinear$v(m, w, (int)xi + 1, (int)yi) * (xi - (float)((int)xi)))
                  * ((float)1 - (yi - (float)((int)yi)))
               + (
                     bilinear$v(m, w, (int)xi, (int)yi + 1) * ((float)1 - (xi - (float)((int)xi)))
                        + bilinear$v(m, w, (int)xi + 1, (int)yi + 1) * (xi - (float)((int)xi))
                  )
                  * (yi - (float)((int)yi))
               + 0.5F
         ),
         0,
         255
      );
   }

   private fun bilinearArgb(p: IntArray, w: Int, h: Int, x: Float, y: Float): Int {
      val xi: Float = RangesKt.coerceIn(x, 0.0F, (float)w - 1.001F);
      val yi: Float = RangesKt.coerceIn(y, 0.0F, (float)h - 1.001F);
      val x0: Int = (int)xi;
      val y0: Int = (int)yi;
      val fx: Float = xi - x0;
      val fy: Float = yi - y0;
      var out: Int = 0;

      val var14: IntArray;
      for (int sh : var14) {
         out |= RangesKt.coerceIn(
            (int)(
               (bilinearArgb$v(p, w, sh, x0, y0) * ((float)1 - fx) + bilinearArgb$v(p, w, sh, x0 + 1, y0) * fx) * ((float)1 - fy)
                  + (bilinearArgb$v(p, w, sh, x0, y0 + 1) * ((float)1 - fx) + bilinearArgb$v(p, w, sh, x0 + 1, y0 + 1) * fx) * fy
                  + 0.5F
            ),
            0,
            255
         ) shl sh;
      }

      return out;
   }

   private fun room(x: Int, y: Int, w: Int, h: Int): Int {
      val var15: Int = room$mix(
         room$mix(
            room$mix(16246731, 13203247, room$soft(0.1F, 1.0F, (float)y / (float)h)),
            4867648,
            0.55F * room$soft(0.4F, 0.43F, (float)y / (float)h) * (1.0F - room$soft(0.66F, 0.7F, (float)y / (float)h))
         ),
         16774882,
         0.7F
            * (
               room$soft(0.09F, 0.11F, (float)y / (float)h)
                  * (1.0F - room$soft(0.3F, 0.32F, (float)y / (float)h))
                  * (
                     room$soft(0.12F, 0.14F, (float)x / (float)w) * (1.0F - room$soft(0.4F, 0.42F, (float)x / (float)w))
                        + room$soft(0.58F, 0.6F, (float)x / (float)w) * (1.0F - room$soft(0.9F, 0.92F, (float)x / (float)w))
                  )
            )
      );
      return RangesKt.coerceIn(
         (int)(
            (float)(var15 shr 16 and 255)
               + ((float)((x * 73856093 xor y * 19349663 xor (x * 73856093 xor y * 19349663) ushr 13) * 1274126177 ushr 24 and 255) / 255.0F - 0.5F) * 6.0F
         ),
         0,
         255
      ) shl 16 or RangesKt.coerceIn(
         (int)(
            (float)(var15 shr 8 and 255)
               + ((float)((x * 73856093 xor y * 19349663 xor (x * 73856093 xor y * 19349663) ushr 13) * 1274126177 ushr 24 and 255) / 255.0F - 0.5F) * 6.0F
         ),
         0,
         255
      ) shl 8 or RangesKt.coerceIn(
         (int)(
            (float)(var15 and 255)
               + ((float)((x * 73856093 xor y * 19349663 xor (x * 73856093 xor y * 19349663) ushr 13) * 1274126177 ushr 24 and 255) / 255.0F - 0.5F) * 6.0F
         ),
         0,
         255
      );
   }

   @JvmStatic
   fun `cover$lambda$0$next`(seed: LongRef): Float {
      seed.element = seed.element * 6364136223846793005L + 1442695040888963407L;
      return (float)(seed.element ushr 40 and 16777215L) / 1.6777216E7F;
   }

   @JvmStatic
   fun `bilinear$v`(`$m`: ByteArray, `$w`: Int, xx: Int, yy: Int): Float {
      return `$m`[yy * `$w` + xx] and 255;
   }

   @JvmStatic
   fun `bilinearArgb$v`(`$p`: IntArray, `$w`: Int, sh: Int, xx: Int, yy: Int): Float {
      return `$p`[yy * `$w` + xx] shr sh and 255;
   }

   @JvmStatic
   fun `room$mix`(c1: Int, c2: Int, t: Float): Int {
      val tt: Float = RangesKt.coerceIn(t, 0.0F, 1.0F);
      return (int)((c1 shr 16 and 255) * (1 - tt) + (c2 shr 16 and 255) * tt) shl 16 or (int)((c1 shr 8 and 255) * (1 - tt) + (c2 shr 8 and 255) * tt) shl 8 or (int)(
         (c1 and 255) * (1 - tt) + (c2 and 255) * tt
      );
   }

   @JvmStatic
   fun `room$soft`(e0: Float, e1: Float, t: Float): Float {
      val k: Float = RangesKt.coerceIn((t - e0) / (e1 - e0), 0.0F, 1.0F);
      return k * k * (3 - 2 * k);
   }

   @StabilityInferred(parameters = 1)
   public class Spec(title: String, artist: String, seconds: Int) {
      public final val title: String
      public final val artist: String
      public final val seconds: Int

      init {
         this.title = title;
         this.artist = artist;
         this.seconds = seconds;
      }
   }
}
