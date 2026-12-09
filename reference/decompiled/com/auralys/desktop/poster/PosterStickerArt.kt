package com.auralys.desktop.poster

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SkiaBackedCanvas_skikoKt
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import java.util.HashMap
import kotlin.jdk7.AutoCloseableKt
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.Canvas
import org.jetbrains.skia.FilterTileMode
import org.jetbrains.skia.ImageFilter
import org.jetbrains.skia.Paint

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPosterStickers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PosterStickers.kt\ncom/auralys/desktop/poster/PosterStickerArt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,299:1\n1#2:300\n460#3,7:301\n249#4,9:308\n233#4:317\n120#4,7:318\n259#4,4:325\n*S KotlinDebug\n*F\n+ 1 PosterStickers.kt\ncom/auralys/desktop/poster/PosterStickerArt\n*L\n60#1:301,7\n150#1:308,9\n152#1:317\n158#1:318,7\n150#1:325,4\n*E\n"])
internal object PosterStickerArt {
   private const val BORDER: Float = 0.085F
   private final val NAVY_T: Color
   private final val NAVY_B: Color
   private final val BEAK_T: Color
   private final val BEAK_B: Color
   private final val cache: HashMap<StickerKind, List<StickerPart>> = new HashMap()

   public fun parts(kind: StickerKind): List<StickerPart> {
      synchronized (cache) {
         val `$this$getOrPut$iv`: java.util.Map = cache;
         val `value$iv`: Any = cache.get(kind);
         val var10000: Any;
         if (`value$iv` == null) {
            val var10: Any = INSTANCE.build(kind);
            `$this$getOrPut$iv`.put(kind, var10);
            var10000 = var10;
         } else {
            var10000 = `value$iv`;
         }

         return var10000 as MutableList<StickerPart>;
      }
   }

   private fun oval(cx: Float, cy: Float, rx: Float, ry: Float, deg: Float = 0.0F): Path {
      val var7: Path = SkiaBackedPath_skikoKt.Path();
      Path.addOval$default(var7, new Rect(-rx, -ry, rx, ry), null, 2, null);
      val var11: FloatArray = Matrix.constructor-impl$default(null, 1, null);
      Matrix.translate-impl$default(var11, cx, cy, 0.0F, 4, null);
      Matrix.rotateZ-impl(var11, deg);
      var7.transform-58bKbWc(var11);
      return var7;
   }

   private fun circle(cx: Float, cy: Float, r: Float): Path {
      val var4: Path = SkiaBackedPath_skikoKt.Path();
      Path.addOval$default(var4, new Rect(cx - r, cy - r, cx + r, cy + r), null, 2, null);
      return var4;
   }

   private fun poly(xy: FloatArray): Path {
      val var2: Path = SkiaBackedPath_skikoKt.Path();
      val `$this$poly_u24lambda_u240`: Path = var2;
      var2.moveTo(xy[0], xy[1]);

      for (int i = 2; i < xy.length; i += 2) {
         `$this$poly_u24lambda_u240`.lineTo(xy[i], xy[i + 1]);
      }

      `$this$poly_u24lambda_u240`.close();
      return var2;
   }

   private fun curve(x0: Float, y0: Float, cx: Float, cy: Float, x1: Float, y1: Float): Path {
      val var7: Path = SkiaBackedPath_skikoKt.Path();
      var7.moveTo(x0, y0);
      var7.quadraticTo(cx, cy, x1, y1);
      return var7;
   }

   private fun sparkle(cx: Float, cy: Float, r: Float, k: Float = 0.14F): Path {
      val var5: Path = SkiaBackedPath_skikoKt.Path();
      var5.moveTo(cx, cy - r);
      var5.quadraticTo(cx + k * r, cy - k * r, cx + r, cy);
      var5.quadraticTo(cx + k * r, cy + k * r, cx, cy + r);
      var5.quadraticTo(cx - k * r, cy + k * r, cx - r, cy);
      var5.quadraticTo(cx - k * r, cy - k * r, cx, cy - r);
      var5.close();
      return var5;
   }

   private fun build(kind: StickerKind): List<StickerPart> {
      var var10000: java.util.List;
      switch (PosterStickerArt.WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
         case 1:
            val var8: Path = build$p(PosterStickerArt::build$lambda$0);
            val right: Path = build$p(PosterStickerArt::build$lambda$1);
            val feather: Long = ColorKt.Color(1308622847);
            var10000 = CollectionsKt.listOf(
               new StickerPart[]{
                  new StickerPart(var8, NAVY_T, NAVY_B, 0.0F, false, 24, null),
                  new StickerPart(right, NAVY_T, NAVY_B, 0.0F, false, 24, null),
                  new StickerPart(this.oval(-0.02F, 0.12F, 0.34F, 0.15F, -6.0F), NAVY_T, NAVY_B, 0.0F, false, 24, null),
                  new StickerPart(this.circle(0.32F, 0.02F, 0.12F), NAVY_T, NAVY_B, 0.0F, false, 24, null),
                  new StickerPart(this.poly(0.4F, -0.02F, 0.58F, 0.04F, 0.4F, 0.08F), BEAK_T, BEAK_B, 0.0F, false, 24, null),
                  new StickerPart(this.poly(-0.28F, 0.1F, -0.7F, 0.3F, -0.55F, 0.1F, -0.7F, -0.02F, -0.3F, 0.02F), NAVY_T, NAVY_B, 0.0F, false, 24, null),
                  new StickerPart(this.curve(-0.16F, 0.0F, -0.5F, -0.34F, -0.84F, -0.52F), feather, 0L, 0.024F, true, 4, null),
                  new StickerPart(this.curve(-0.16F, 0.07F, -0.42F, -0.1F, -0.62F, -0.2F), feather, 0L, 0.024F, true, 4, null),
                  new StickerPart(this.curve(0.16F, 0.03F, 0.5F, -0.24F, 0.84F, -0.3F), feather, 0L, 0.024F, true, 4, null),
                  new StickerPart(this.curve(0.16F, 0.09F, 0.4F, -0.02F, 0.62F, -0.1F), feather, 0L, 0.024F, true, 4, null),
                  new StickerPart(this.oval(-0.02F, 0.2F, 0.24F, 0.06F, -6.0F), ColorKt.Color(587202559), 0L, 0.0F, true, 12, null),
                  new StickerPart(this.circle(0.36F, 0.0F, 0.024F), ColorKt.Color(4294967295L), 0L, 0.0F, true, 12, null)
               }
            );
            break;
         case 2:
            var10000 = CollectionsKt.listOf(
               new StickerPart[]{
                  new StickerPart(this.sparkle(-0.06F, 0.06F, 0.9F, 0.12F), ColorKt.Color(4294967295L), ColorKt.Color(4288598783L), 0.0F, false, 24, null),
                  new StickerPart(this.sparkle(0.64F, -0.62F, 0.3F, 0.14F), ColorKt.Color(4294967295L), ColorKt.Color(4288598783L), 0.0F, false, 24, null),
                  new StickerPart(this.sparkle(-0.06F, 0.06F, 0.42F, 0.14F), ColorKt.Color(3724541951L), 0L, 0.0F, true, 12, null)
               }
            );
            break;
         case 3:
            var10000 = CollectionsKt.emptyList();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   private fun partBrush(part: StickerPart): Brush {
      return Companion.verticalGradient-8A-3gB4$default(
         Brush.Companion,
         CollectionsKt.listOf(new Color[]{Color.box-impl(part.getTop-0d7_KjU()), Color.box-impl(part.getBottom-0d7_KjU())}),
         -0.9F,
         0.9F,
         0,
         8,
         null
      );
   }

   public fun DrawScope.drawBody(kind: StickerKind, size: Float, withShadow: Boolean = true, shadowDx: Float = 0.035F, shadowDy: Float = 0.075F) {
      label101: {
         val parts: java.util.List = this.parts(kind);
         val `$this$withTransform$iv`: DrawScope = `$this$drawBody`;
         val `$this$withTransform_u24lambda_u240$iv`: DrawContext = `$this$drawBody`.getDrawContext();
         val `previousSize$iv`: Long = `$this$withTransform_u24lambda_u240$iv`.getSize-NH-jbRc();
         `$this$withTransform_u24lambda_u240$iv`.getCanvas().save();

         try {
            `$this$withTransform_u24lambda_u240$iv`.getTransform().scale-0AR0LA0(size / 2.0F, size / 2.0F, Offset.Companion.getZero-F1C5BW0());
            val var47: DrawScope = `$this$withTransform$iv`;
            if (withShadow) {
               val sk: Canvas = SkiaBackedCanvas_skikoKt.getSkiaCanvas(`$this$withTransform$iv`.getDrawContext().getCanvas());
               val `$this$translate$iv`: AutoCloseable = (new Paint()) as AutoCloseable;
               var `left$iv`: java.lang.Throwable = null;

               var var53: Int;
               try {
                  try {
                     val `top$iv`: Paint = `$this$translate$iv` as Paint;
                     (`$this$translate$iv` as Paint)
                        .setImageFilter(
                           org.jetbrains.skia.ImageFilter.Companion.makeBlur$default(
                              ImageFilter.Companion, 0.05F, 0.05F, FilterTileMode.DECAL, null, null, 24, null
                           )
                        );
                     var53 = sk.saveLayer(org.jetbrains.skia.Rect.Companion.makeLTRB(-1.5F, -1.5F, 1.5F, 1.6F), `top$iv`);
                  } catch (var31: java.lang.Throwable) {
                     `left$iv` = var31;
                     throw var31;
                  }
               } catch (var32: java.lang.Throwable) {
                  AutoCloseableKt.closeFinally(`$this$translate$iv`, `left$iv`);
               }

               AutoCloseableKt.closeFinally(`$this$translate$iv`, null);

               try {
                  val `$this$drawBody_u24lambda_u241_u240_u241`: DrawScope = `$this$translate$iv`;

                  for (StickerPart part : parts) {
                     if (!part.getDetail()) {
                        if (part.getStroke() > 0.0F) {
                           DrawScope.drawPath-LG529CI$default(
                              `$this$drawBody_u24lambda_u241_u240_u241`,
                              part.getPath(),
                              Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.42F, 0.0F, 0.0F, 0.0F, 14, null),
                              0.0F,
                              (
                                 new Stroke(
                                    part.getStroke() + 0.17F,
                                    0.0F,
                                    StrokeCap.Companion.getRound-KaPHkGw(),
                                    StrokeJoin.Companion.getRound-LxFBmk8(),
                                    null,
                                    18,
                                    null
                                 )
                              ) as DrawStyle,
                              null,
                              0,
                              52,
                              null
                           );
                        } else {
                           DrawScope.drawPath-LG529CI$default(
                              `$this$drawBody_u24lambda_u241_u240_u241`,
                              part.getPath(),
                              Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.42F, 0.0F, 0.0F, 0.0F, 14, null),
                              0.0F,
                              null,
                              null,
                              0,
                              60,
                              null
                           );
                           DrawScope.drawPath-LG529CI$default(
                              `$this$drawBody_u24lambda_u241_u240_u241`,
                              part.getPath(),
                              Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.42F, 0.0F, 0.0F, 0.0F, 14, null),
                              0.0F,
                              (new Stroke(0.17F, 0.0F, 0, StrokeJoin.Companion.getRound-LxFBmk8(), null, 22, null)) as DrawStyle,
                              null,
                              0,
                              52,
                              null
                           );
                        }
                     }
                  }
               } catch (var33: java.lang.Throwable) {
                  `$this$translate$iv`.getDrawContext().getTransform().translate((float)(-null), (float)(-var53));
               }

               `$this$translate$iv`.getDrawContext().getTransform().translate((float)(-null), (float)(-var53));
            }

            for (StickerPart partx : parts) {
               if (!partx.getDetail()) {
                  DrawScope.drawPath-LG529CI$default(
                     var47,
                     partx.getPath(),
                     ColorKt.Color(4294835190L),
                     0.0F,
                     (
                        new Stroke(
                           if (partx.getStroke() > 0.0F) partx.getStroke() + 0.17F else 0.17F,
                           0.0F,
                           StrokeCap.Companion.getRound-KaPHkGw(),
                           StrokeJoin.Companion.getRound-LxFBmk8(),
                           null,
                           18,
                           null
                        )
                     ) as DrawStyle,
                     null,
                     0,
                     52,
                     null
                  );
                  if (partx.getStroke() == 0.0F) {
                     DrawScope.drawPath-LG529CI$default(var47, partx.getPath(), ColorKt.Color(4294835190L), 0.0F, null, null, 0, 60, null);
                  }
               }
            }

            for (StickerPart partxx : parts) {
               if (partxx.getStroke() > 0.0F && partxx.getDetail()) {
                  DrawScope.drawPath-LG529CI$default(
                     var47,
                     partxx.getPath(),
                     partxx.getTop-0d7_KjU(),
                     0.0F,
                     (new Stroke(partxx.getStroke(), 0.0F, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)) as DrawStyle,
                     null,
                     0,
                     52,
                     null
                  );
               } else if (partxx.getStroke() > 0.0F) {
                  DrawScope.drawPath-GBMwjPU$default(
                     var47,
                     partxx.getPath(),
                     INSTANCE.partBrush(partxx),
                     0.0F,
                     (new Stroke(partxx.getStroke(), 0.0F, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)) as DrawStyle,
                     null,
                     0,
                     52,
                     null
                  );
               } else if (partxx.getDetail()) {
                  DrawScope.drawPath-LG529CI$default(var47, partxx.getPath(), partxx.getTop-0d7_KjU(), 0.0F, null, null, 0, 60, null);
               } else {
                  DrawScope.drawPath-GBMwjPU$default(var47, partxx.getPath(), INSTANCE.partBrush(partxx), 0.0F, null, null, 0, 60, null);
               }
            }
         } catch (var34: java.lang.Throwable) {
            `$this$withTransform_u24lambda_u240$iv`.getCanvas().restore();
            `$this$withTransform_u24lambda_u240$iv`.setSize-uvyYCjk(`previousSize$iv`);
         }

         `$this$withTransform_u24lambda_u240$iv`.getCanvas().restore();
         `$this$withTransform_u24lambda_u240$iv`.setSize-uvyYCjk(`previousSize$iv`);
      }
   }

   @JvmStatic
   fun `build$p`(build: (Path?) -> Unit): Path {
      val var1: Path = SkiaBackedPath_skikoKt.Path();
      build.invoke(var1);
      return var1;
   }

   @JvmStatic
   fun Path.`build$lambda$0`(): Unit {
      `$this$p`.moveTo(-0.05F, 0.04F);
      `$this$p`.cubicTo(-0.26F, -0.74F, -0.76F, -0.98F, -1.0F, -0.64F);
      `$this$p`.quadraticTo(-0.8F, -0.36F, -0.68F, -0.3F);
      `$this$p`.quadraticTo(-0.62F, -0.1F, -0.44F, -0.08F);
      `$this$p`.quadraticTo(-0.36F, 0.08F, -0.18F, 0.12F);
      `$this$p`.lineTo(-0.05F, 0.14F);
      `$this$p`.close();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun Path.`build$lambda$1`(): Unit {
      `$this$p`.moveTo(0.05F, 0.04F);
      `$this$p`.cubicTo(0.28F, -0.5F, 0.72F, -0.62F, 1.0F, -0.32F);
      `$this$p`.quadraticTo(0.78F, -0.2F, 0.68F, -0.12F);
      `$this$p`.quadraticTo(0.62F, 0.04F, 0.44F, 0.06F);
      `$this$p`.quadraticTo(0.34F, 0.16F, 0.16F, 0.16F);
      `$this$p`.lineTo(0.05F, 0.14F);
      `$this$p`.close();
      return Unit.INSTANCE;
   }
}
