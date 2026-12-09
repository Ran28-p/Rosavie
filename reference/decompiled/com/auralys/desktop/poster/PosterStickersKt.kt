
package com.auralys.desktop.poster

import androidx.compose.foundation.CanvasKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SkiaBackedCanvas_skikoKt
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.DrawTransform
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.jdk7.AutoCloseableKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension
import org.jetbrains.skia.BlendMode
import org.jetbrains.skia.Canvas
import org.jetbrains.skia.ColorFilter
import org.jetbrains.skia.FilterMipmap
import org.jetbrains.skia.FilterMode
import org.jetbrains.skia.FilterTileMode
import org.jetbrains.skia.Image
import org.jetbrains.skia.ImageFilter
import org.jetbrains.skia.MipmapMode
import org.jetbrains.skia.Paint
import org.jetbrains.skia.Rect
import org.jetbrains.skia.SamplingMode
import org.jetbrains.skia.ImageFilter.Companion

internal fun DrawScope.drawSticker(s: PosterSticker, shadowAngle: Float, images: Map<String, ImageBitmap>, cache: StickerImageCache) {
   val size: Float = 240.0F * s.getScale();
   val a: Double = Math.toRadians((double)shadowAngle);
   val r: Double = Math.toRadians(-((double)s.getRotation()));
   val gx: Float = (float)(Math.cos(a) * Math.cos(r) - Math.sin(a) * Math.sin(r)) * 0.085F;
   val gy: Float = (float)(Math.cos(a) * Math.sin(r) + Math.sin(a) * Math.cos(r)) * 0.085F;
   val sx: Float = if (s.getFlip()) -gx else gx;
   label90:
   if (s.getKind() === StickerKind.CUSTOM) {
      val var10000: java.lang.String = s.getImageKey();
      if (var10000 != null) {
         val var89: ImageBitmap = images.get(var10000) as ImageBitmap;
         if (var89 != null) {
            if (var89.getWidth() >= 1 && var89.getHeight() >= 1) {
               val var73: Image = cache.get(var89);
               val var74: Float = (float)var89.getWidth() / var89.getHeight();
               val var75: Float = if (var74 >= 1.0F) size else size * var74;
               val var77: Float = if (var74 >= 1.0F) size / var74 else size;
               val var78: DrawScope = `$this$drawSticker`;
               val var81: DrawContext = `$this$drawSticker`.getDrawContext();
               val var83: Long = var81.getSize-NH-jbRc();
               var81.getCanvas().save();

               try {
                  val `$this$drawSticker_u24lambda_u242`: DrawTransform = var81.getTransform();
                  `$this$drawSticker_u24lambda_u242`.translate(s.getX(), s.getY());
                  `$this$drawSticker_u24lambda_u242`.rotate-Uv8p0NA(s.getRotation(), Offset.Companion.getZero-F1C5BW0());
                  if (s.getFlip()) {
                     `$this$drawSticker_u24lambda_u242`.scale-0AR0LA0(-1.0F, 1.0F, Offset.Companion.getZero-F1C5BW0());
                  }

                  val sk: Canvas = SkiaBackedCanvas_skikoKt.getSkiaCanvas(var78.getDrawContext().getCanvas());
                  val src: Rect = Rect.Companion.makeWH((float)var73.getWidth(), (float)var73.getHeight());
                  val dst: Rect = Rect.Companion.makeLTRB(-var75 / 2.0F, -var77 / 2.0F, var75 / 2.0F, var77 / 2.0F);
                  val sampling: FilterMipmap = new FilterMipmap(FilterMode.LINEAR, MipmapMode.LINEAR);
                  val sigma: Float = Math.max(1.5F, size * 0.022F);
                  val ox: Float = sx * size / 2.0F;
                  val oy: Float = gy * size / 2.0F;
                  val var37: AutoCloseable = (new Paint()) as AutoCloseable;
                  var var38: java.lang.Throwable = null;

                  try {
                     try {
                        val sp: Paint = var37 as Paint;
                        (var37 as Paint)
                           .setImageFilter(Companion.makeBlur$default(ImageFilter.Companion, sigma, sigma, FilterTileMode.DECAL, null, null, 24, null));
                        val var85: Int = sk.saveLayer(
                           Rect.Companion
                              .makeLTRB(
                                 dst.getLeft() - sigma * 4.0F + ox,
                                 dst.getTop() - sigma * 4.0F + oy,
                                 dst.getRight() + sigma * 4.0F + ox,
                                 dst.getBottom() + sigma * 4.0F + oy
                              ),
                           sp
                        );
                     } catch (var44: java.lang.Throwable) {
                        var38 = var44;
                        throw var44;
                     }
                  } catch (var45: java.lang.Throwable) {
                     AutoCloseableKt.closeFinally(var37, var38);
                  }

                  AutoCloseableKt.closeFinally(var37, null);

                  try {
                     try {
                        val var86: Paint = var37 as Paint;
                        (var37 as Paint)
                           .setColorFilter(
                              ColorFilter.Companion
                                 .makeBlend(
                                    ColorKt.toArgb-8_81llA(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.42F, 0.0F, 0.0F, 0.0F, 14, null)),
                                    BlendMode.SRC_IN
                                 )
                           );
                        sk.save();
                        sk.translate(ox, oy);
                        sk.drawImageRect(var73, src, dst, sampling as SamplingMode, var86, false);
                        val var87: Canvas = sk.restore();
                     } catch (var42: java.lang.Throwable) {
                        var38 = var42;
                        throw var42;
                     }
                  } catch (var43: java.lang.Throwable) {
                     AutoCloseableKt.closeFinally(var37, var38);
                  }

                  AutoCloseableKt.closeFinally(var37, null);
               } catch (var46: java.lang.Throwable) {
                  var81.getCanvas().restore();
                  var81.setSize-uvyYCjk(var83);
               }

               var81.getCanvas().restore();
               var81.setSize-uvyYCjk(var83);
            }

            return;
         }
      }
   } else {
      label264: {
         val `$this$withTransform$iv`: DrawScope = `$this$drawSticker`;
         val `$this$withTransform_u24lambda_u240$iv`: DrawContext = `$this$drawSticker`.getDrawContext();
         val `previousSize$iv`: Long = `$this$withTransform_u24lambda_u240$iv`.getSize-NH-jbRc();
         `$this$withTransform_u24lambda_u240$iv`.getCanvas().save();

         try {
            val `$this$drawSticker_u24lambda_u244`: DrawTransform = `$this$withTransform_u24lambda_u240$iv`.getTransform();
            `$this$drawSticker_u24lambda_u244`.translate(s.getX(), s.getY());
            `$this$drawSticker_u24lambda_u244`.rotate-Uv8p0NA(s.getRotation(), Offset.Companion.getZero-F1C5BW0());
            if (s.getFlip()) {
               `$this$drawSticker_u24lambda_u244`.scale-0AR0LA0(-1.0F, 1.0F, Offset.Companion.getZero-F1C5BW0());
            }

            PosterStickerArt.INSTANCE.drawBody(`$this$withTransform$iv`, s.getKind(), size, true, sx, gy);
         } catch (var47: java.lang.Throwable) {
            `$this$withTransform_u24lambda_u240$iv`.getCanvas().restore();
            `$this$withTransform_u24lambda_u240$iv`.setSize-uvyYCjk(`previousSize$iv`);
         }

         `$this$withTransform_u24lambda_u240$iv`.getCanvas().restore();
         `$this$withTransform_u24lambda_u240$iv`.setSize-uvyYCjk(`previousSize$iv`);
      }
   }
}

public fun DrawScope.drawStickerPreview(kind: StickerKind, size: Float, center: Offset = ...) {
   if (kind != StickerKind.CUSTOM) {
      label29: {
         val `$this$translate$iv`: DrawScope = `$this$drawStickerPreview_u2dmoWRBKg`;
         val `left$iv`: Float = java.lang.Float.intBitsToFloat((int)(center shr 32));
         val `top$iv`: Float = java.lang.Float.intBitsToFloat((int)(center and 4294967295L));
         `$this$drawStickerPreview_u2dmoWRBKg`.getDrawContext().getTransform().translate(`left$iv`, `top$iv`);

         try {
            PosterStickerArt.drawBody$default(PosterStickerArt.INSTANCE, `$this$translate$iv`, kind, size * 0.8F, false, 0.0F, 0.0F, 24, null);
         } catch (var15: java.lang.Throwable) {
            `$this$drawStickerPreview_u2dmoWRBKg`.getDrawContext().getTransform().translate(-`left$iv`, -`top$iv`);
         }

         `$this$drawStickerPreview_u2dmoWRBKg`.getDrawContext().getTransform().translate(-`left$iv`, -`top$iv`);
      }
   }
}

@JvmSynthetic
fun `drawStickerPreview-moWRBKg$default`(var0: DrawScope, var1: StickerKind, var2: Float, var3: Long, var5: Int, var6: Any) {
   if ((var5 and 4) != 0) {
      var3 = Offset.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(var0.getSize-NH-jbRc() shr 32)) / 2.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            java.lang.Float.intBitsToFloat((int)(var0.getSize-NH-jbRc() and 4294967295L)) / 2.0F
         ) and 4294967295L
      );
   }

   drawStickerPreview-moWRBKg(var0, var1, var2, var3);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -941024777, startOffset = 14613, endOffset = 14767)
public fun StickerPreview(kind: StickerKind, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-941024777);
   ComposerKt.sourceInformation(`$composer`, "C(StickerPreview)N(kind,modifier)282@14705L60,282@14688L77:PosterStickers.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(kind.ordinal())) 4 else 2);
   }

   if ((var4 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if ((var4 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-941024777, `$dirty`, -1, "com.auralys.desktop.poster.StickerPreview (PosterStickers.kt:281)");
      }

      var var10000: Modifier = modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1913291763, "CC(remember):PosterStickers.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 14) == 4;
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var17: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var17 = `it$iv`;
      } else {
         var17 = PosterStickersKt::StickerPreview$lambda$0$0;
         var10000 = modifier;
         `$composer`.updateRememberedValue(var17);
         var17 = var17;
      }

      val var6: Function1 = var17 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var10000, var6, `$composer`, 14 and `$dirty` shr 3);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var16: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var16 != null) {
      var16.updateScope(PosterStickersKt::StickerPreview$lambda$1);
   }
}

internal fun DrawScope.drawStickerHandles(s: PosterSticker, aspect: Float = 1.0F) {
   val k: FloatArray = PosterGeometry.INSTANCE.stickerBounds(s, aspect);
   val var5: Path = SkiaBackedPath_skikoKt.Path();
   var5.moveTo(k[0], k[1]);
   var5.lineTo(k[2], k[3]);
   var5.lineTo(k[4], k[5]);
   var5.lineTo(k[6], k[7]);
   var5.close();
   DrawScope.drawPath-LG529CI$default(
      `$this$drawStickerHandles`,
      var5,
      Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45F, 0.0F, 0.0F, 0.0F, 14, null),
      0.0F,
      (new Stroke(5.0F, 0.0F, 0, StrokeJoin.Companion.getRound-LxFBmk8(), null, 22, null)) as DrawStyle,
      null,
      0,
      52,
      null
   );
   DrawScope.drawPath-LG529CI$default(
      `$this$drawStickerHandles`,
      var5,
      Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.95F, 0.0F, 0.0F, 0.0F, 14, null),
      0.0F,
      (new Stroke(2.6F, 0.0F, 0, StrokeJoin.Companion.getRound-LxFBmk8(), null, 22, null)) as DrawStyle,
      null,
      0,
      52,
      null
   );
   val var18: Pair = PosterGeometry.INSTANCE.stickerHandle(s, aspect);
   val hx: Float = (var18.component1() as java.lang.Number).floatValue();
   val var19: Float = (var18.component2() as java.lang.Number).floatValue();
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$drawStickerHandles`,
      Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.45F, 0.0F, 0.0F, 0.0F, 14, null),
      17.0F,
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(hx) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19) and 4294967295L),
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$drawStickerHandles`,
      Color.Companion.getWhite-0d7_KjU(),
      13.0F,
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(hx) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19) and 4294967295L),
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$drawStickerHandles`,
      ColorKt.Color(4278914063L),
      4.5F,
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(hx) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19) and 4294967295L),
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
}

@JvmSynthetic
fun `drawStickerHandles$default`(var0: DrawScope, var1: PosterSticker, var2: Float, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = 1.0F;
   }

   drawStickerHandles(var0, var1, var2);
}

fun `StickerPreview$lambda$0$0`(`$kind`: StickerKind, `$this$Canvas`: DrawScope): Unit {
   drawStickerPreview-moWRBKg$default(
      `$this$Canvas`,
      `$kind`,
      Math.min(
         java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)),
         java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L))
      ),
      0L,
      4,
      null
   );
   return Unit.INSTANCE;
}

fun `StickerPreview$lambda$1`(`$kind`: StickerKind, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StickerPreview(`$kind`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}
