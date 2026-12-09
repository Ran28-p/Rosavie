
package com.auralys.desktop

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
import androidx.compose.ui.geometry.RectKt
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

private final val stripes: List<Pair<Float, Float>> =
   CollectionsKt.listOf(new Pair[]{TuplesKt.to(0.0F, 100.0F), TuplesKt.to(108.0F, 128.0F), TuplesKt.to(140.0F, 154.0F), TuplesKt.to(170.0F, 176.0F)})

public fun DrawScope.drawStripedSun(
   left: Float,
   top: Float,
   diameter: Float,
   sunTop: Color = ...,
   sunBottom: Color = ...,
   line: Color = ...,
   alpha: Float = ...
) {
   label24: {
      val s: Float = diameter / 380.0F;
      val brush: Path = SkiaBackedPath_skikoKt.Path();
      Path.addOval$default(
         brush,
         RectKt.Rect-tz77jQw(
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(left) shl 32 or (long)java.lang.Float.floatToRawIntBits(top) and 4294967295L),
            Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(diameter) shl 32 or (long)java.lang.Float.floatToRawIntBits(diameter) and 4294967295L)
         ),
         null,
         2,
         null
      );
      val var48: Brush = Companion.verticalGradient-8A-3gB4$default(
         Brush.Companion,
         CollectionsKt.listOf(
            new Color[]{
               Color.box-impl(Color.copy-wmQWz5c$default(sunTop, alpha, 0.0F, 0.0F, 0.0F, 14, null)),
               Color.box-impl(Color.copy-wmQWz5c$default(sunBottom, alpha, 0.0F, 0.0F, 0.0F, 14, null))
            }
         ),
         top,
         top + 176.0F * s,
         0,
         8,
         null
      );
      val var49: Path = brush;
      val `$i$f$CornerRadius`: Int = ClipOp.Companion.getIntersect-rtfAjoo();
      val var51: DrawScope = `$this$drawStripedSun_u2dPrpMGN8`;
      val `v1$iv$iv`: DrawContext = `$this$drawStripedSun_u2dPrpMGN8`.getDrawContext();
      val var55: Long = `v1$iv$iv`.getSize-NH-jbRc();
      `v1$iv$iv`.getCanvas().save();

      try {
         `v1$iv$iv`.getTransform().clipPath-mtrdD-E(var49, `$i$f$CornerRadius`);
         val `$this$drawStripedSun_PrpMGN8_u24lambda_u241`: DrawScope = var51;

         val `$this$forEach$iv`: java.lang.Iterable;
         for (Object element$iv : $this$forEach$iv) {
            val a: Float = ((`element$iv` as Pair).component1() as java.lang.Number).floatValue();
            DrawScope.drawRect-AsUm42w$default(
               `$this$drawStripedSun_PrpMGN8_u24lambda_u241`,
               var48,
               Offset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(left) shl 32 or (long)java.lang.Float.floatToRawIntBits(top + a * s) and 4294967295L
               ),
               Size.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(diameter) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                     (((`element$iv` as Pair).component2() as java.lang.Number).floatValue() - a) * s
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
      } catch (var46: java.lang.Throwable) {
         `v1$iv$iv`.getCanvas().restore();
         `v1$iv$iv`.setSize-uvyYCjk(var55);
      }

      `v1$iv$iv`.getCanvas().restore();
      `v1$iv$iv`.setSize-uvyYCjk(var55);
   }
}

@JvmSynthetic
fun `drawStripedSun-PrpMGN8$default`(
   var0: DrawScope, var1: Float, var2: Float, var3: Float, var4: Long, var6: Long, var8: Long, var10: Float, var11: Int, var12: Any
) {
   if ((var11 and 8) != 0) {
      var4 = Brand.INSTANCE.getSunTop-0d7_KjU();
   }

   if ((var11 and 16) != 0) {
      var6 = Brand.INSTANCE.getSunBottom-0d7_KjU();
   }

   if ((var11 and 32) != 0) {
      var8 = var6;
   }

   if ((var11 and 64) != 0) {
      var10 = 1.0F;
   }

   drawStripedSun-PrpMGN8(var0, var1, var2, var3, var4, var6, var8, var10);
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 652232521, startOffset = 2309, endOffset = 2561)
public fun StripedSun(modifier: Modifier = ..., sunTop: Color = ..., sunBottom: Color = ...) {
   `$composer` = `$composer`.startRestartGroup(652232521);
   ComposerKt.sourceInformation(
      `$composer`, "C(StripedSun)N(modifier,sunTop:c#ui.graphics.Color,sunBottom:c#ui.graphics.Color)50@2444L115,50@2427L132:Brand.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((var7 and 1) != 0) {
      `$dirty` = `$changed` or 6;
   } else if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(modifier)) 4 else 2);
   }

   if ((var7 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(sunTop)) 32 else 16;
   }

   if ((var7 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(sunBottom)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var7 and 1) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var7 and 2) != 0) {
         sunTop = Brand.INSTANCE.getSunTop-0d7_KjU();
      }

      if ((var7 and 4) != 0) {
         sunBottom = Brand.INSTANCE.getSunBottom-0d7_KjU();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(652232521, `$dirty`, -1, "com.auralys.desktop.StripedSun (Brand.kt:49)");
      }

      var var10000: Modifier = modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -269768100, "CC(remember):Brand.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 112) == 32 or (`$dirty` and 896) == 256;
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var20: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var20 = `it$iv`;
      } else {
         var20 = BrandKt::StripedSun_RIQooxk$lambda$0$0;
         var10000 = modifier;
         `$composer`.updateRememberedValue(var20);
         var20 = var20;
      }

      val var9: Function1 = var20 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var10000, var9, `$composer`, 14 and `$dirty`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var19: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var19 != null) {
      var19.updateScope(BrandKt::StripedSun_RIQooxk$lambda$1);
   }
}

fun `StripedSun_RIQooxk$lambda$0$0`(`$sunTop`: Long, `$sunBottom`: Long, `$this$Canvas`: DrawScope): Unit {
   val d: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32));
   drawStripedSun-PrpMGN8$default(
      `$this$Canvas`,
      0.0F,
      (java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - d * 0.55F) / 2.0F,
      d,
      `$sunTop`,
      `$sunBottom`,
      0L,
      0.0F,
      96,
      null
   );
   return Unit.INSTANCE;
}

fun `StripedSun_RIQooxk$lambda$1`(
   `$modifier`: Modifier, `$sunTop`: Long, `$sunBottom`: Long, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   StripedSun-RIQooxk(`$modifier`, `$sunTop`, `$sunBottom`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}
