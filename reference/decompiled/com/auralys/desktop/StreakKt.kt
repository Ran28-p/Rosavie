package com.auralys.desktop

import androidx.compose.animation.core.AnimateAsStateKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.FlowLayoutKt
import androidx.compose.foundation.layout.FlowRowScope
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRightKt
import androidx.compose.material.icons.rounded.LocalFireDepartmentKt
import androidx.compose.material.icons.rounded.ShareKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.PrimitiveSnapshotStateKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.DesktopImageConverters_desktopKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageBitmapKt
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnitKt
import java.awt.GradientPaint
import java.awt.Graphics2D
import java.awt.RadialGradientPaint
import java.awt.RenderingHints
import java.awt.image.BufferedImage
import java.time.LocalDate
import java.util.ArrayList
import javax.imageio.ImageIO
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt

private final val GREY_OUTER: List<Color> =
   CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4283321941L)), Color.box-impl(ColorKt.Color(4284900976L))})
   private final val GREY_MID: List<Color> =
   CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4286348422L)), Color.box-impl(ColorKt.Color(4287795868L))})
   private final val GREY_CORE: List<Color> =
   CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4290164415L)), Color.box-impl(ColorKt.Color(4292269789L))})
   private final val TONGUES: Array<FloatArray>
private const val TWO_PI: Float = (float) (Math.PI * 2)
private const val ASPECT: Float = 0.86F
private float[][] TONGUES = new float[][]{{-0.5F, 0.8F, -0.7F, 0.62F}, {0.52F, 0.72F, 0.7F, 0.62F}, {-0.24F, 0.95F, -0.3F, 0.55F}, {0.26F, 0.89F, 0.3F, 0.55F}};

private fun frac(v: Float): Float {
   return v - (float)Math.floor((double)v);
}

public fun DrawScope.drawFlame(tier: StreakTier, lit: Boolean, phase: Float, glowScale: Float = 1.0F) {
   label84: {
      val outer: java.util.List = if (lit) tier.getOuter() else GREY_OUTER;
      val mid: java.util.List = if (lit) tier.getMid() else GREY_MID;
      val core: java.util.List = if (lit) tier.getCore() else GREY_CORE;
      val flameH: Float = Math.min(
         java.lang.Float.intBitsToFloat((int)(`$this$drawFlame`.getSize-NH-jbRc() and 4294967295L)) * 0.78F,
         java.lang.Float.intBitsToFloat((int)(`$this$drawFlame`.getSize-NH-jbRc() shr 32)) * 1.1F
      );
      val var37: Float = flameH * 0.86F;
      val var39: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawFlame`.getSize-NH-jbRc() shr 32)) / 2.0F;
      val var41: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawFlame`.getSize-NH-jbRc() and 4294967295L)) * 0.94F;
      val var43: Float = var41 - flameH;
      val var44: Float = if (lit)
         (float)Math.sin((double)(phase * (float) (Math.PI * 2))) * 0.6F + (float)Math.sin((double)(phase * (float)2 * (float) (Math.PI * 2) + 1.3F)) * 0.4F
         else
         (float)Math.sin((double)(phase * (float) (Math.PI * 2))) * 0.12F;
      val var46: Float = if (lit) (float)Math.sin((double)(phase * (float)3 * (float) (Math.PI * 2))) else 0.0F;
      if (lit) {
         val var48: Float = 0.8F + 0.2F * (float)Math.sin((double)(phase * (float) (Math.PI * 2)));
         val var54: Float = flameH * 1.05F * glowScale;
         val var61: Long = Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(var39) shl 32 or (long)java.lang.Float.floatToRawIntBits(var41 - flameH * 0.45F) and 4294967295L
         );
         DrawScope.drawCircle-V9BoPsw$default(
            `$this$drawFlame`,
            Companion.radialGradient-P_Vx-Ks$default(
               Brush.Companion,
               CollectionsKt.listOf(
                  new Color[]{
                     Color.box-impl(Color.copy-wmQWz5c$default(tier.getGlow-0d7_KjU(), 0.5882353F * var48, 0.0F, 0.0F, 0.0F, 14, null)),
                     Color.box-impl(Color.Companion.getTransparent-0d7_KjU())
                  }
               ),
               var61,
               var54,
               0,
               8,
               null
            ),
            var54,
            var61,
            0.0F,
            null,
            null,
            0,
            120,
            null
         );
         val var69: Long = Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(var39) shl 32 or (long)java.lang.Float.floatToRawIntBits(var41) and 4294967295L
         );
         val var73: DrawScope = `$this$drawFlame`;
         val var78: DrawContext = `$this$drawFlame`.getDrawContext();
         val var82: Long = var78.getSize-NH-jbRc();
         var78.getCanvas().save();

         try {
            var78.getTransform().scale-0AR0LA0(1.0F, 0.22F, var69);
            DrawScope.drawCircle-V9BoPsw$default(
               var73,
               Companion.radialGradient-P_Vx-Ks$default(
                  Brush.Companion,
                  CollectionsKt.listOf(
                     new Color[]{
                        Color.box-impl(Color.copy-wmQWz5c$default(tier.getMid().get(1).unbox-impl(), 0.47058824F * var48, 0.0F, 0.0F, 0.0F, 14, null)),
                        Color.box-impl(Color.Companion.getTransparent-0d7_KjU())
                     }
                  ),
                  var69,
                  var37 * 0.75F * glowScale,
                  0,
                  8,
                  null
               ),
               var37 * 0.75F * glowScale,
               var69,
               0.0F,
               null,
               null,
               0,
               120,
               null
            );
         } catch (var34: java.lang.Throwable) {
            var78.getCanvas().restore();
            var78.setSize-uvyYCjk(var82);
         }

         var78.getCanvas().restore();
         var78.setSize-uvyYCjk(var82);
      }

      if (lit && tier.getHalo()) {
         drawHalo(
            `$this$drawFlame`,
            tier,
            var39,
            var41 - flameH * 0.5F,
            Math.min(flameH * 0.62F, java.lang.Float.intBitsToFloat((int)(`$this$drawFlame`.getSize-NH-jbRc() shr 32)) * 0.47F),
            phase
         );
      }

      var var50: Int = 0;

      for (int var57 = lit ? tier.getTongues() : 0; i < var57; i++) {
         val var62: FloatArray = TONGUES[var50];
         DrawScope.drawPath-GBMwjPU$default(
            `$this$drawFlame`,
            flamePath(
               var39,
               var41,
               var37,
               flameH,
               TONGUES[var50][1],
               TONGUES[var50][0],
               TONGUES[var50][2],
               (float)Math.sin((double)((phase + (float)var50 * 0.23F) * (float) (Math.PI * 2))) * 0.8F,
               (float)Math.sin((double)((phase + (float)var50 * 0.31F) * (float)3 * (float) (Math.PI * 2))),
               var62[3]
            ),
            Companion.verticalGradient-8A-3gB4$default(Brush.Companion, outer, var43 + flameH * (1.0F - var62[1]), var41, 0, 8, null),
            0.84313726F,
            null,
            null,
            0,
            56,
            null
         );
      }

      DrawScope.drawPath-GBMwjPU$default(
         `$this$drawFlame`,
         flamePath$default(var39, var41, var37, flameH, 1.0F, 0.0F, 0.0F, var44, var46, 0.0F, 512, null),
         Companion.verticalGradient-8A-3gB4$default(Brush.Companion, outer, var43, var41, 0, 8, null),
         0.0F,
         null,
         null,
         0,
         60,
         null
      );
      DrawScope.drawPath-GBMwjPU$default(
         `$this$drawFlame`,
         flamePath$default(var39, var41, var37, flameH, 0.68F, 0.0F, 0.0F, var44 * 0.8F, var46, 0.0F, 512, null),
         Companion.verticalGradient-8A-3gB4$default(Brush.Companion, mid, var41 - flameH * 0.68F, var41, 0, 8, null),
         0.0F,
         null,
         null,
         0,
         60,
         null
      );
      DrawScope.drawPath-GBMwjPU$default(
         `$this$drawFlame`,
         flamePath$default(var39, var41, var37, flameH, 0.38F, 0.0F, 0.0F, var44 * 0.6F, var46, 0.0F, 512, null),
         Companion.verticalGradient-8A-3gB4$default(Brush.Companion, core, var41 - flameH * 0.38F, var41, 0, 8, null),
         0.0F,
         null,
         null,
         0,
         60,
         null
      );
      if (lit) {
         var50 = 0;

         for (int var58 = tier.getEmbers(); i < var58; i++) {
            val var67: Float = (phase * (1 + var50 % 2) + frac((float)var50 * 0.37F)) % 1.0F;
            val var72: Float = var39
               + ((frac((float)var50 * 0.618034F) - 0.5F) * 1.5F + (float)Math.sin((double)((var67 + (float)var50) * (float) (Math.PI * 2))) * 0.08F)
                  * var37
                  / 2.0F;
            val var75: Float = var41 - (0.18F + var67 * 1.15F) * flameH;
            val var77: Float = RangesKt.coerceIn((int)((float)Math.sin((double)(var67 * (float) Math.PI)) * 230.0F), 0, 255) / 255.0F;
            val var80: Float = flameH * (0.014F + 0.016F * (var50 * 7 % 3) / 2.0F) * (1.0F - var67 * 0.55F);
            if (var75 > 0.0F) {
               DrawScope.drawCircle-VaOC9Bg$default(
                  `$this$drawFlame`,
                  Color.copy-wmQWz5c$default(
                     if (var50 % 3 == 0) tier.getCore().get(0).unbox-impl() else tier.getMid().get(1).unbox-impl(), var77, 0.0F, 0.0F, 0.0F, 14, null
                  ),
                  var80,
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(var72) shl 32 or (long)java.lang.Float.floatToRawIntBits(var75) and 4294967295L
                  ),
                  0.0F,
                  null,
                  null,
                  0,
                  120,
                  null
               );
            }
         }
      }
   }
}

@JvmSynthetic
fun `drawFlame$default`(var0: DrawScope, var1: StreakTier, var2: Boolean, var3: Float, var4: Float, var5: Int, var6: Any) {
   if ((var5 and 8) != 0) {
      var4 = 1.0F;
   }

   drawFlame(var0, var1, var2, var3, var4);
}

private fun DrawScope.drawHalo(tier: StreakTier, cx: Float, cy: Float, radius: Float, phase: Float) {
   label24: {
      val c: Long = Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L);
      var k: DrawScope = `$this$drawHalo`;
      val a: Float = phase * 360.0F;
      val var28: Long = c;
      val var31: DrawScope = `$this$drawHalo`;
      val `$i$f$packFloats`: DrawContext = `$this$drawHalo`.getDrawContext();
      val `previousSize$iv$iv`: Long = `$i$f$packFloats`.getSize-NH-jbRc();
      `$i$f$packFloats`.getCanvas().save();

      try {
         `$i$f$packFloats`.getTransform().rotate-Uv8p0NA(a, var28);
         DrawScope.drawCircle-V9BoPsw$default(
            var31,
            Brush.Companion
               .sweepGradient-Uv8p0NA(
                  new Pair[]{
                     TuplesKt.to(0.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())),
                     TuplesKt.to(0.45F, Color.box-impl(Color.copy-wmQWz5c$default(tier.getMid().get(0).unbox-impl(), 0.78431374F, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(0.75F, Color.box-impl(Color.copy-wmQWz5c$default(tier.getTip-0d7_KjU(), 0.92156863F, 0.0F, 0.0F, 0.0F, 14, null))),
                     TuplesKt.to(1.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))
                  },
                  c
               ),
            radius,
            c,
            0.0F,
            (new Stroke(radius * 0.035F, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
            null,
            0,
            104,
            null
         );
      } catch (var25: java.lang.Throwable) {
         `$i$f$packFloats`.getCanvas().restore();
         `$i$f$packFloats`.setSize-uvyYCjk(`previousSize$iv$iv`);
      }

      `$i$f$packFloats`.getCanvas().restore();
      `$i$f$packFloats`.setSize-uvyYCjk(`previousSize$iv$iv`);

      while (k < 3) {
         DrawScope.drawCircle-VaOC9Bg$default(
            `$this$drawHalo`,
            Color.copy-wmQWz5c$default(tier.getTip-0d7_KjU(), 0.92156863F, 0.0F, 0.0F, 0.0F, 14, null),
            radius * 0.05F,
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(
                  cx + (float)Math.cos((double)(phase * (float) (Math.PI * 2) + (float)k * (float) (Math.PI * 2) / 3.0F)) * radius
               ) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                  cy + (float)Math.sin((double)(phase * (float) (Math.PI * 2) + (float)k * (float) (Math.PI * 2) / 3.0F)) * radius
               ) and 4294967295L
            ),
            0.0F,
            null,
            null,
            0,
            120,
            null
         );
         k++;
      }
   }
}

private fun flamePath(
   cx: Float,
   bottom: Float,
   flameW: Float,
   flameH: Float,
   scale: Float,
   dx: Float,
   lean: Float,
   sway: Float,
   flicker: Float,
   narrow: Float = 1.0F
): Path {
   val path: FloatArray = new float[]{
      0.0F,
      0.0F,
      -0.62F,
      0.0F,
      -0.98F,
      0.22F,
      -0.92F,
      0.5F,
      -0.88F,
      0.7F,
      -0.5F + sway * 0.1F,
      0.74F,
      sway * 0.22F + lean - 0.1F,
      1.0F + flicker * 0.04F,
      sway * 0.22F + lean + 0.02F,
      0.74F,
      0.06F + sway * 0.2F,
      0.62F,
      0.38F,
      0.58F + flicker * 0.02F,
      0.66F,
      0.6F,
      0.96F,
      0.4F,
      0.82F,
      0.2F,
      0.7F,
      0.04F,
      0.4F,
      0.0F,
      0.0F,
      0.0F
   };
   val u: FloatArray = path;
   val var15: Path = SkiaBackedPath_skikoKt.Path();
   var15.moveTo(flamePath$px(cx, path, scale, narrow, dx, flameW, 0), flamePath$py(bottom, path, scale, flameH, 1));

   for (int i = 2; i < u.length; i += 6) {
      var15.cubicTo(
         flamePath$px(cx, u, scale, narrow, dx, flameW, i),
         flamePath$py(bottom, u, scale, flameH, i + 1),
         flamePath$px(cx, u, scale, narrow, dx, flameW, i + 2),
         flamePath$py(bottom, u, scale, flameH, i + 3),
         flamePath$px(cx, u, scale, narrow, dx, flameW, i + 4),
         flamePath$py(bottom, u, scale, flameH, i + 5)
      );
   }

   var15.close();
   return var15;
}

@JvmSynthetic
fun `flamePath$default`(
   var0: Float, var1: Float, var2: Float, var3: Float, var4: Float, var5: Float, var6: Float, var7: Float, var8: Float, var9: Float, var10: Int, var11: Any
): Path {
   if ((var10 and 512) != 0) {
      var9 = 1.0F;
   }

   return flamePath(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
}

@Composable
@FunctionKeyMeta(key = -1136168367, startOffset = 17197, endOffset = 17608)
public fun rememberFlamePhase(fps: Int = ...): State<Float> {
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1136168367, "C(rememberFlamePhase)N(fps)347@17267L39,349@17354L235,349@17335L254:Streak.kt#31dvcs");
   if ((var3 and 1) != 0) {
      fps = 20;
   }

   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-1136168367, `$changed`, -1, "com.auralys.desktop.rememberFlamePhase (Streak.kt:346)");
   }

   ComposerKt.sourceInformationMarkerStart(`$composer`, -936105224, "CC(remember):Streak.kt#9igjgp");
   val `$i$f$cache`: Any = `$composer`.rememberedValue();
   var var10000: Any;
   if (`$i$f$cache` === Composer.Companion.getEmpty()) {
      val var19: Any = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.25F);
      `$composer`.updateRememberedValue(var19);
      var10000 = var19;
   } else {
      var10000 = `$i$f$cache`;
   }

   val on: MutableFloatState = var10000 as MutableFloatState;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var15: Boolean = MotionKt.animated();
   var10000 = var15;
   ComposerKt.sourceInformationMarkerStart(`$composer`, -936102244, "CC(remember):Streak.kt#9igjgp");
   val var16: Boolean = `$composer`.changed(var15) or ((`$changed` and 14 xor 6) > 4 && `$composer`.changed(fps) || (`$changed` and 6) == 4);
   val `it$ivx`: Any = `$composer`.rememberedValue();
   var var22: Any;
   if (!var16 && `it$ivx` != Composer.Companion.getEmpty()) {
      var22 = `it$ivx`;
   } else {
      var22 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var15, fps, on, null) {
         long J$0;
         int label;

         {
            super(2, `$completionx`);
            this.$on = `$on`;
            this.$fps = `$fps`;
            this.$phase = `$phase`;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object $result) {
            val var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var start: Long;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  if (!this.$on) {
                     return Unit.INSTANCE;
                  }

                  start = System.nanoTime();
                  break;
               case 1:
                  start = this.J$0;
                  ResultKt.throwOnFailure(`$result`);
                  this.$phase.setFloatValue((float)((double)(System.nanoTime() - start) / 2.4E9 % 1.0));
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (true) {
               val var10000: Long = 1000L / this.$fps;
               val var10001: Continuation = this as Continuation;
               this.J$0 = start;
               this.label = 1;
               if (DelayKt.delay(var10000, var10001) === var4) {
                  return var4;
               }

               this.$phase.setFloatValue((float)((double)(System.nanoTime() - start) / 2.4E9 % 1.0));
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$on, this.$fps, this.$phase, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2;
      `$composer`.updateRememberedValue(var22);
      var22 = var22;
   }

   val `$this$cache$iv`: Function2 = var22 as Function2;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   EffectsKt.LaunchedEffect(var10000, `$this$cache$iv`, `$composer`, 0);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return on as State<java.lang.Float>;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2063203012, startOffset = 17622, endOffset = 17789)
public fun FlameView(tier: StreakTier, lit: Boolean, modifier: Modifier, phase: State<Float>? = ...) {
   `$composer` = `$composer`.startRestartGroup(2063203012);
   ComposerKt.sourceInformation(`$composer`, "C(FlameView)N(tier,lit,modifier,phase)362@17740L47,362@17723L64:Streak.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(tier) else `$composer`.changedInstance(tier))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(lit)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if ((var6 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(phase)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 8) != 0) {
         phase = null;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2063203012, `$dirty`, -1, "com.auralys.desktop.FlameView (Streak.kt:361)");
      }

      var var10000: Modifier = modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1536792397, "CC(remember):Streak.kt#9igjgp");
      val `invalid$iv`: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(tier)) or (`$dirty` and 112) == 32 or (
            `$dirty` and 7168
         )
         == 2048;
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var19: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var19 = `it$iv`;
      } else {
         var19 = StreakKt::FlameView$lambda$0$0;
         var10000 = modifier;
         `$composer`.updateRememberedValue(var19);
         var19 = var19;
      }

      val var8: Function1 = var19 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var10000, var8, `$composer`, 14 and `$dirty` shr 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var18: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var18 != null) {
      var18.updateScope(StreakKt::FlameView$lambda$1);
   }
}

@Composable
@FunctionKeyMeta(key = -1829316284, startOffset = 17803, endOffset = 18341)
public fun rememberStreak(): ListeningStreak {
   ComposerKt.sourceInformationMarkerStart(
      `$composer`, -1829316284, "C(rememberStreak)367@17860L57,368@17943L115,368@17922L136,374@18076L91,375@18227L94,375@18172L149:Streak.kt#31dvcs"
   );
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-1829316284, `$changed`, -1, "com.auralys.desktop.rememberStreak (Streak.kt:366)");
   }

   ComposerKt.sourceInformationMarkerStart(`$composer`, -1331322979, "CC(remember):Streak.kt#9igjgp");
   var `$i$f$cache`: Any = `$composer`.rememberedValue();
   var var10000: Any;
   if (`$i$f$cache` === Composer.Companion.getEmpty()) {
      val var32: Any = SnapshotStateKt.mutableStateOf$default(LocalDate.now().toEpochDay(), null, 2, null);
      `$composer`.updateRememberedValue(var32);
      var10000 = var32;
   } else {
      var10000 = `$i$f$cache`;
   }

   val streak: MutableState = var10000 as MutableState;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   var10000 = Unit.INSTANCE;
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1331320265, "CC(remember):Streak.kt#9igjgp");
   `$i$f$cache` = `$composer`.rememberedValue();
   var var41: Any;
   if (`$i$f$cache` === Composer.Companion.getEmpty()) {
      var41 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(streak, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$today$delegate = `$today$delegate`;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  StreakKt.access$rememberStreak$lambda$2(this.$today$delegate, LocalDate.now().toEpochDay());
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            while (true) {
               val var10001: Continuation = this as Continuation;
               this.label = 1;
               if (DelayKt.delay(60000L, var10001) === var2) {
                  return var2;
               }

               StreakKt.access$rememberStreak$lambda$2(this.$today$delegate, LocalDate.now().toEpochDay());
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$today$delegate, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2;
      `$composer`.updateRememberedValue(var41);
      var41 = var41;
   } else {
      var41 = `$i$f$cache`;
   }

   val var19: Function2 = var41 as Function2;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   EffectsKt.LaunchedEffect(var10000, var19, `$composer`, 6);
   val `$this$cache$iv`: Int = Store.INSTANCE.getEventRev();
   val var23: java.lang.String = Store.INSTANCE.getSettings().getStreakRecoveries();
   val var25: Long = rememberStreak$lambda$1(streak);
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1331316033, "CC(remember):Streak.kt#9igjgp");
   val var35: Boolean = `$composer`.changed(`$this$cache$iv`) or `$composer`.changed(var23) or `$composer`.changed(var25);
   val `it$ivx`: Any = `$composer`.rememberedValue();
   if (!var35 && `it$ivx` != Composer.Companion.getEmpty()) {
      var10000 = `it$ivx`;
   } else {
      val `value$iv`: Any = Streaks.INSTANCE.compute(rememberStreak$lambda$1(streak));
      `$composer`.updateRememberedValue(`value$iv`);
      var10000 = `value$iv`;
   }

   val var30: ListeningStreak = var10000 as ListeningStreak;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   var10000 = var30.getCanRecoverNow();
   var41 = var30.getMissedDay();
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1331311198, "CC(remember):Streak.kt#9igjgp");
   val `invalid$ivx`: Boolean = `$composer`.changed(var30);
   val `it$ivxx`: Any = `$composer`.rememberedValue();
   val var10002: Any;
   if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
      var10002 = `it$ivxx`;
   } else {
      val var18: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var30, streak, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$streak = `$streak`;
            this.$today$delegate = `$today$delegate`;
         }

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  if (this.$streak.getCanRecoverNow()) {
                     val var10000: java.lang.Long = this.$streak.getMissedDay();
                     if (var10000 != null) {
                        val var3: MutableState = this.$today$delegate;
                        Streaks.INSTANCE.recover(var10000.longValue(), StreakKt.access$rememberStreak$lambda$1(var3));
                     }
                  }

                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(this.$streak, this.$today$delegate, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2;
      `$composer`.updateRememberedValue(var18);
      var10002 = var18;
   }

   val var21: Function2 = var10002 as Function2;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   EffectsKt.LaunchedEffect(var10000, var41, var21, `$composer`, 0);
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var30;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2052024109, startOffset = 18442, endOffset = 18802)
private fun StreakBar(progress: Float, lit: Boolean) {
   `$composer` = `$composer`.startRestartGroup(2052024109);
   ComposerKt.sourceInformation(`$composer`, "C(StreakBar)N(progress,lit)385@18514L7,386@18526L274:Streak.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(progress)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(lit)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2052024109, `$dirty`, -1, "com.auralys.desktop.StreakBar (Streak.kt:384)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var39: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(
            SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)8)),
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)4)) as Shape
         ),
         Color.copy-wmQWz5c$default((`$changed$iv` as Skin).getText-0d7_KjU(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null),
         null,
         2,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var39);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$StreakBar_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 416005505, "C387@18651L143:Streak.kt#31dvcs");
      BoxKt.Box(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth(Modifier.Companion as Modifier, RangesKt.coerceIn(progress, 0.0F, 1.0F)), Dp.constructor-impl((float)8)
               ),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)4)) as Shape
            ),
            if (lit) skin.getInk-0d7_KjU() else skin.getFaint-0d7_KjU(),
            null,
            2,
            null
         ),
         `$composer`,
         0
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

   val var49: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var49 != null) {
      var49.updateScope(StreakKt::StreakBar$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 460477125, startOffset = 18824, endOffset = 20294)
private fun StreakStatus(s: ListeningStreak) {
   `$composer` = `$composer`.startRestartGroup(460477125);
   ComposerKt.sourceInformation(`$composer`, "C(StreakStatus)N(s)393@18888L7,415@20220L72:Streak.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(s)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(460477125, `$dirty`, -1, "com.auralys.desktop.StreakStatus (Streak.kt:392)");
      }

      val text: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(text);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      if (s.getState() === StreakState.RECOVERABLE) {
         `$composer`.startReplaceGroup(-51378906);
         ComposerKt.sourceInformation(`$composer`, "395@18950L568");
         val var41: Modifier = PaddingKt.padding-3ABfNKs(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
                  RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)14)) as Shape
               ),
               skin.getSheetAlt-0d7_KjU(),
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)14)
         );
         val var45: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Vertical;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            var45, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
         );
         val `$changed$iv$iv`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var41);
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

         val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 48 shr 6;
         val `$this$StreakStatus_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -2003578291, "C399@19154L125,400@19292L56,401@19361L147:Streak.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            "Kemarin terlewat. Dengarkan 10 menit hari ini untuk memulihkan apimu",
            null,
            0L,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            T.INSTANCE.getBody(),
            `$composer`,
            0,
            0,
            131070
         );
         StreakBar(RangesKt.coerceAtLeast(s.getRecoveryProgress(), 0.03F), true, `$composer`, 48);
         TextKt.Text-Nvy7gAk(
            "${Math.min(s.getTodayMinutes(), 10)} / 10 menit",
            null,
            skin.getMuted-0d7_KjU(),
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            T.INSTANCE.getSmall(),
            `$composer`,
            0,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var52: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var52 != null) {
            var52.updateScope(StreakKt::StreakStatus$lambda$1);
         }

         return;
      }

      `$composer`.startReplaceGroup(-50803267);
      `$composer`.endReplaceGroup();
      if (s.getState() === StreakState.ACTIVE && !s.getRecoveredToday()) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var10000 != null) {
            var10000.updateScope(StreakKt::StreakStatus$lambda$2);
         }

         return;
      }

      TextKt.Text-Nvy7gAk(
         if (s.getState() === StreakState.NONE && s.getRecoveryBlocked())
            "Jatah pemulihan bulan ini habis, jadi streak lama berakhir"
            else
            (
               if (s.getState() === StreakState.NONE)
                  "Putar satu lagu hari ini untuk mulai streak"
                  else
                  (
                     if (s.getState() === StreakState.WAITING)
                        "Apimu sedang istirahat. Putar satu lagu hari ini agar menyala lagi"
                        else
                        (if (s.getRecoveredToday()) "Api dipulihkan hari ini" else "Menyala. Kembali lagi besok agar tidak putus")
                  )
            ),
         null,
         if (s.getLit()) skin.getText-0d7_KjU() else skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getBody(),
         `$composer`,
         0,
         0,
         131066
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var53: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var53 != null) {
      var53.updateScope(StreakKt::StreakStatus$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 333314517, startOffset = 20316, endOffset = 20631)
private fun StreakStat(value: String, label: String, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(333314517);
   ComposerKt.sourceInformation(`$composer`, "C(StreakStat)N(value,label,modifier)420@20419L7,421@20431L198:Streak.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(value)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(label)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 4) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(333314517, `$dirty`, -1, "com.auralys.desktop.StreakStat (Streak.kt:419)");
      }

      val `modifier$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.consume(`modifier$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$changed$iv` as Skin;
      val var40: Horizontal = Alignment.Companion.getCenterHorizontally();
      val var41: Int = 384 or 14 and `$dirty` shr 6;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), var40, `$composer`, 14 and var41 shr 3 or 112 and var41 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and var41 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, modifier);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and var41 shr 6;
      val `$this$StreakStat_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 992498503, "C422@20510L42,423@20561L62:Streak.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         value,
         null,
         0L,
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         1,
         0,
         null,
         T.INSTANCE.getTitle(),
         `$composer`,
         14 and `$dirty`,
         24576,
         114686
      );
      TextKt.Text-Nvy7gAk(
         label,
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         1,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         14 and `$dirty` shr 3,
         24576,
         114682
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

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(StreakKt::StreakStat$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -396541539, startOffset = 20773, endOffset = 23726)
public fun StreakPanel(modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-396541539);
   ComposerKt.sourceInformation(
      `$composer`, "C(StreakPanel)N(modifier)430@20847L7,431@20867L16,433@20925L73,434@21016L63,435@21096L20,438@21203L25,437@21163L2561:Streak.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((var3 and 1) != 0) {
      `$dirty` = `$changed` or 6;
   } else if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(modifier)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if ((var3 and 1) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-396541539, `$dirty`, -1, "com.auralys.desktop.StreakPanel (Streak.kt:429)");
      }

      val s: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var phase: State = (State)`$composer`.consume(s);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = phase as Skin;
      val var133: ListeningStreak = rememberStreak(`$composer`, 0);
      val tier: StreakTier = var133.getTier();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1175675302, "CC(remember):Streak.kt#9igjgp");
      var `verticalArrangement$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`verticalArrangement$iv` === Composer.Companion.getEmpty()) {
         val var148: Any = SnapshotStateKt.mutableStateOf$default(System.getenv("AURALYS_SHOT_GALLERY") == "1", null, 2, null);
         `$composer`.updateRememberedValue(var148);
         var10000 = var148;
      } else {
         var10000 = `verticalArrangement$iv`;
      }

      val var135: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var136: State = AnimateAsStateKt.animateIntAsState(
         var133.getCurrent(),
         AnimationSpecKt.tween$default(if (MotionKt.animated()) 900 else 0, 0, null, 6, null) as AnimationSpec,
         null,
         null,
         `$composer`,
         0,
         12
      );
      phase = rememberFlamePhase(0, `$composer`, 0, 1);
      val var141: Modifier = PaddingKt.padding-3ABfNKs(
         SurfacesKt.surface(
            SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
            false,
            false,
            `$composer`,
            48,
            12
         ),
         Dp.constructor-impl((float)22)
      );
      `verticalArrangement$iv` = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         (Vertical)`verticalArrangement$iv`, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var141);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$StreakPanel_u24lambda_u244`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 958259550, "C441@21320L1700,468@23029L637:Streak.kt#31dvcs");
      val `verticalAlignment$iv`: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `modifier$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `$changed$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
      val `compositeKeyHash$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `materialized$iv$ivx`: Int = 6 or 896 and `modifier$iv$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`compositeKeyHash$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `$changed$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$i$f$ReusableComposeNode`: Int = 14 and `materialized$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      var `$changed$ivx`: Int = 6 or 112 and 384 shr 6;
      val var66: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1419805320, "C442@21386L77,443@21476L29,444@21518L335,449@21866L29,450@21908L1102:Streak.kt#31dvcs");
      FlameView(
         tier,
         var133.getLit(),
         SizeKt.size-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)150), Dp.constructor-impl((float)172)),
         phase,
         `$composer`,
         384,
         0
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
      var var168: Modifier = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)190));
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      var `value$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var168);
      var `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivx`: Int = 6 or 896 and `value$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      var `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      var `$changedxx`: Int = 6 or 112 and 6 shr 6;
      var `$this$StreakPanel_u24lambda_u244_u240_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1602151482, "C445@21567L52,446@21636L122,447@21775L64:Streak.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         tier.getName(),
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         0,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         java.lang.String.valueOf(StreakPanel$lambda$3(var136)),
         null,
         if (var133.getLit()) skin.getText-0d7_KjU() else skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         TextStyle.copy-p1EtxEg$default(
            T.INSTANCE.getDisplay(),
            0L,
            TextUnitKt.getSp(72),
            null,
            null,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            null,
            0,
            0,
            TextUnitKt.getSp(78),
            null,
            null,
            null,
            0,
            0,
            null,
            16646141,
            null
         ),
         `$composer`,
         0,
         0,
         131066
      );
      TextKt.Text-Nvy7gAk(
         "hari berturut-turut",
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)28)), `$composer`, 6);
      var168 = RowScope.weight$default(var66, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      val var177: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)14)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      `measurePolicy$ivxx` = ColumnKt.columnMeasurePolicy(var177, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      `value$iv` = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, var168);
      `factory$iv$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivx` = 6 or 896 and `value$iv` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivxx` = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      `$changedxx` = 6 or 112 and 48 shr 6;
      `$this$StreakPanel_u24lambda_u244_u240_u241` = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1712125966, "C451@22005L15,453@22080L390,461@22576L420:Streak.kt#31dvcs");
      StreakStatus(var133, `$composer`, 0);
      val var225: Int = var133.getNextMilestone();
      val var228: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)7)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
      var `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var228, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      var `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
      var `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      var `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      var `$changedxxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$StreakPanel_u24lambda_u244_u240_u241_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1057582078, "C454@22159L215,458@22395L57:Streak.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         if (var225 != null) "${StreakTiers.INSTANCE.forDays(var225).getName()} · ${var225 - var133.getCurrent()} hari lagi" else "Semua api sudah terbuka",
         null,
         0L,
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getTitle(),
         `$composer`,
         0,
         0,
         131070
      );
      StreakBar(RangesKt.coerceIn(var133.getMilestoneProgress(), 0.03F, 1.0F), var133.getLit(), `$composer`, 0);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$ivx` = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)14)) as Shape
            ),
            skin.getSheetAlt-0d7_KjU(),
            null,
            2,
            null
         ),
         0.0F,
         Dp.constructor-impl((float)12),
         1,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      `measurePolicy$ivx` = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      `$changed$iv$ivxx` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxxx` = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
      `factory$iv$iv$ivxx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivxx` = 6 or 896 and `$changed$iv$ivxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      `$this$Layout_u24lambda_u240$iv$ivxx` = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivxxx` = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      `$changedxxx` = 6 or 112 and 0 shr 6;
      val var254: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1401578170, "C462@22711L61,463@22793L63,464@22877L101:Streak.kt#31dvcs");
      StreakStat(
         java.lang.String.valueOf(var133.getLongest()),
         "Terpanjang",
         RowScope.weight$default(var254, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         `$composer`,
         48,
         0
      );
      StreakStat(
         java.lang.String.valueOf(var133.getTotalDays()),
         "Total hari",
         RowScope.weight$default(var254, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         `$composer`,
         48,
         0
      );
      StreakStat(
         "${var133.getRecoveriesLeft()}/5",
         "Pemulihan",
         RowScope.weight$default(var254, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         `$composer`,
         48,
         0
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val var153: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      val var151: androidx.compose.foundation.layout.Arrangement.Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as androidx.compose.foundation.layout.Arrangement.Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(var151, var153, `$composer`, 14 and 438 shr 3 or 112 and 438 shr 3);
      val var154: Int = 112 and 438 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$iv`);
      val var158: Function0 = ComposeUiNode.Companion.getConstructor();
      val var159: Int = 6 or 896 and var154 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var158);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxxx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivx` = 14 and var159 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val var164: Int = 6 or 112 and 438 shr 6;
      val var178: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -1720495532,
         "C469@23196L18,469@23173L95,470@23332L22,470@23281L116,471@23410L27,472@23450L62,473@23525L28,474@23607L49,474@23566L90:Streak.kt#31dvcs"
      );
      var10000 = "Bagikan streak";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1163878242, "CC(remember):Streak.kt#9igjgp");
      val var182: Boolean = `$composer`.changed(var133);
      `measurePolicy$ivxx` = (MeasurePolicy)`$composer`.rememberedValue();
      var var267: Any;
      if (!var182 && `measurePolicy$ivxx` != Composer.Companion.getEmpty()) {
         var267 = `measurePolicy$ivxx`;
      } else {
         var267 = StreakKt::StreakPanel$lambda$4$1$0$0;
         var10000 = "Bagikan streak";
         `$composer`.updateRememberedValue(var267);
         var267 = var267;
      }

      var var204: Function0 = var267 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill((java.lang.String)var10000, var204, null, ShareKt.getShare(Rounded.INSTANCE), false, var133.getCurrent() > 0, false, `$composer`, 6, 84);
      var10000 = if (StreakPanel$lambda$1(var135)) "Tutup galeri" else "Semua api";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1163873886, "CC(remember):Streak.kt#9igjgp");
      `measurePolicy$ivxx` = (MeasurePolicy)`$composer`.rememberedValue();
      if (`measurePolicy$ivxx` === Composer.Companion.getEmpty()) {
         var267 = StreakKt::StreakPanel$lambda$4$1$1$0;
         `$composer`.updateRememberedValue(var267);
         var267 = var267;
      } else {
         var267 = `measurePolicy$ivxx`;
      }

      var204 = var267 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(
         (java.lang.String)var10000, var204, null, LocalFireDepartmentKt.getLocalFireDepartment(Rounded.INSTANCE), false, false, false, `$composer`, 48, 116
      );
      SpacerKt.Spacer(RowScope.weight$default(var178, Modifier.Companion as Modifier, 1.0F, false, 2, null), `$composer`, 0);
      TextKt.Text-Nvy7gAk(
         "Streak di Beranda",
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)4)), `$composer`, 6);
      val var265: Boolean = Store.INSTANCE.getSettings().getShowStreak();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1163865059, "CC(remember):Streak.kt#9igjgp");
      `measurePolicy$ivxx` = (MeasurePolicy)`$composer`.rememberedValue();
      if (`measurePolicy$ivxx` === Composer.Companion.getEmpty()) {
         val var212: Function1 = StreakKt::StreakPanel$lambda$4$1$2$0;
         `$composer`.updateRememberedValue(var212);
         var267 = var212;
      } else {
         var267 = `measurePolicy$ivxx`;
      }

      val var208: Function1 = var267 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSwitch(var265, var208, `$composer`, 48);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (StreakPanel$lambda$1(var135)) {
         `$composer`.startReplaceGroup(-1354488315);
         ComposerKt.sourceInformation(`$composer`, "476@23688L30");
         FlameGallery(var133.getCurrent(), phase, `$composer`, 0);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(960564027);
         `$composer`.endReplaceGroup();
      }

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

   val var132: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var132 != null) {
      var132.updateScope(StreakKt::StreakPanel$lambda$5);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -643533457, startOffset = 23994, endOffset = 25873)
private fun FlameGallery(currentDays: Int, phase: State<Float>) {
   `$composer` = `$composer`.startRestartGroup(-643533457);
   ComposerKt.sourceInformation(`$composer`, "C(FlameGallery)N(currentDays,phase)486@24077L7,488@24144L1727:Streak.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(currentDays)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(phase)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-643533457, `$dirty`, -1, "com.auralys.desktop.FlameGallery (Streak.kt:485)");
      }

      val currentTier: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(currentTier);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var40: StreakTier = StreakTiers.INSTANCE.forDays(currentDays);
      val var42: Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var42, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$FlameGallery_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -320207723, "C489@24212L35,490@24256L126,491@24528L1337,491@24391L1474:Streak.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Gaya api", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getSection(), `$composer`, 6, 0, 131070
      );
      TextKt.Text-Nvy7gAk(
         "Makin lama streak-mu, makin panas apinya. Ini semua tampilannya sampai 1000 hari.",
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         6,
         0,
         131066
      );
      FlowLayoutKt.FlowRow(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12)) as androidx.compose.foundation.layout.Arrangement.Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)12)) as Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(1385394804, true, StreakKt::FlameGallery$lambda$0$0, `$composer`, 54) as Function3,
         `$composer`,
         1573302,
         56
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

   val var48: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var48 != null) {
      var48.updateScope(StreakKt::FlameGallery$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -945447706, startOffset = 26019, endOffset = 27602)
public fun StreakBanner() {
   `$composer` = `$composer`.startRestartGroup(-945447706);
   ComposerKt.sourceInformation(`$composer`, "C(StreakBanner)522@26065L7,523@26096L7,524@26116L16,526@26209L25,526@26195L80,527@26280L1320:Streak.kt#31dvcs");
   if (`$composer`.shouldExecute(`$changed` != 0, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-945447706, `$changed`, -1, "com.auralys.desktop.StreakBanner (Streak.kt:521)");
      }

      val nav: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `contentAlignment$iv`: Any = `$composer`.consume(nav);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `contentAlignment$iv` as Skin;
      val s: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `propagateMinConstraints$iv`: Any = `$composer`.consume(s);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var97: Nav = `propagateMinConstraints$iv` as Nav;
      val var98: ListeningStreak = rememberStreak(`$composer`, 0);
      if (Store.INSTANCE.getListeningDays().isEmpty()) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var137: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var137 != null) {
            var137.updateScope(StreakKt::StreakBanner$lambda$0);
         }

         return;
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 1957827391, "CC(remember):Streak.kt#9igjgp");
      val var107: Boolean = `$composer`.changedInstance(var97);
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!var107 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10000 = `$changed$iv`;
      } else {
         val `modifier$iv$iv`: Any = StreakKt::StreakBanner$lambda$1$0;
         `$composer`.updateRememberedValue(`modifier$iv$iv`);
         var10000 = `modifier$iv$iv`;
      }

      val var101: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var99: Touch = MotionKt.rememberTouch(var101, false, 1.01F, 0.99F, null, `$composer`, 3456, 18);
      val var103: Modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, ComponentsKt.getGutter(), Dp.constructor-impl((float)6));
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var111: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var103);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var111, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$StreakBanner_u24lambda_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1004566789, "C531@26431L45,528@26350L1244:Streak.kt#31dvcs");
      val var114: Modifier = PaddingKt.padding-VpY3zN4(
         SurfacesKt.surface(
            Modifier.Companion.then(var99.getModifier()),
            Surf.Card,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
            false,
            false,
            `$composer`,
            48,
            12
         ),
         Dp.constructor-impl((float)16),
         Dp.constructor-impl((float)8)
      );
      val `verticalAlignment$iv`: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var114);
      val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$StreakBanner_u24lambda_u242_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -82357709, "C535@26624L70,536@26707L29,537@26749L671,549@27433L29,550@27475L109:Streak.kt#31dvcs");
      FlameView(
         var98.getTier(),
         var98.getLit(),
         SizeKt.size-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)40), Dp.constructor-impl((float)46)),
         null,
         `$composer`,
         384,
         8
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var120: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var120);
      val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$StreakBanner_u24lambda_u242_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1882495803, "C538@26774L57,539@26848L558:Streak.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "${var98.getCurrent()} hari berturut-turut",
         null,
         0L,
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getTitle(),
         `$composer`,
         0,
         0,
         131070
      );
      switch (StreakKt.WhenMappings.$EnumSwitchMapping$0[s.getState().ordinal()]) {
         case 1:
            var10000 = "Menyala. Kembali lagi besok agar tidak putus";
            break;
         case 2:
            var10000 = "Dengarkan 10 menit hari ini untuk memulihkan apimu";
            break;
         case 3:
            var10000 = "Putar satu lagu hari ini agar apimu menyala lagi";
            break;
         case 4:
            var10000 = "Putar satu lagu hari ini untuk mulai streak";
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      TextKt.Text-Nvy7gAk(
         (java.lang.String)var10000,
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         0,
         0,
         131066
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      IconKt.Icon-ww6aTOc(
         KeyboardArrowRightKt.getKeyboardArrowRight(androidx.compose.material.icons.Icons.AutoMirrored.Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)),
         skin.getFaint-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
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

   val var138: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var138 != null) {
      var138.updateScope(StreakKt::StreakBanner$lambda$3);
   }
}

private fun flameImage(tier: StreakTier, lit: Boolean, w: Int, h: Int): BufferedImage {
   val bmp: ImageBitmap = ImageBitmapKt.ImageBitmap-x__-hDU$default(w, h, 0, false, null, 28, null);
   val canvas: Canvas = androidx.compose.ui.graphics.CanvasKt.Canvas(bmp);
   val `this_$iv`: CanvasDrawScope = new CanvasDrawScope();
   val `density$iv`: Density = DensityKt.Density$default(1.0F, 0.0F, 2, null);
   val `layoutDirection$iv`: LayoutDirection = LayoutDirection.Ltr;
   val var23: Long = Size.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits((float)w) shl 32 or (long)java.lang.Float.floatToRawIntBits((float)h) and 4294967295L
   );
   val `val1$iv$iv`: DrawParams = `this_$iv`.getDrawParams();
   val `prevDensity$iv`: Density = `val1$iv$iv`.component1();
   val var25: LayoutDirection = `val1$iv$iv`.component2();
   val var26: Canvas = `val1$iv$iv`.component3();
   val `prevSize$iv`: Long = `val1$iv$iv`.component4-NH-jbRc();
   var `$this$draw_yzxVdVo_u24lambda_u241$iv`: DrawParams = `this_$iv`.getDrawParams();
   `$this$draw_yzxVdVo_u24lambda_u241$iv`.setDensity(`density$iv`);
   `$this$draw_yzxVdVo_u24lambda_u241$iv`.setLayoutDirection(`layoutDirection$iv`);
   `$this$draw_yzxVdVo_u24lambda_u241$iv`.setCanvas(canvas);
   `$this$draw_yzxVdVo_u24lambda_u241$iv`.setSize-uvyYCjk(var23);
   canvas.save();
   drawFlame(`this_$iv` as DrawScope, tier, lit, 0.25F, 0.5F);
   canvas.restore();
   `$this$draw_yzxVdVo_u24lambda_u241$iv` = `this_$iv`.getDrawParams();
   `$this$draw_yzxVdVo_u24lambda_u241$iv`.setDensity(`prevDensity$iv`);
   `$this$draw_yzxVdVo_u24lambda_u241$iv`.setLayoutDirection(var25);
   `$this$draw_yzxVdVo_u24lambda_u241$iv`.setCanvas(var26);
   `$this$draw_yzxVdVo_u24lambda_u241$iv`.setSize-uvyYCjk(`prevSize$iv`);
   return DesktopImageConverters_desktopKt.toAwtImage(bmp);
}

private fun java.awt.Color.alpha(a: Int): java.awt.Color {
   return new java.awt.Color(`$this$alpha`.getRed(), `$this$alpha`.getGreen(), `$this$alpha`.getBlue(), a);
}

private fun Color.awt(): java.awt.Color {
   return new java.awt.Color(
      (int)(Color.getRed-impl(`$this$awt_u2d8_81llA`) * 255),
      (int)(Color.getGreen-impl(`$this$awt_u2d8_81llA`) * 255),
      (int)(Color.getBlue-impl(`$this$awt_u2d8_81llA`) * 255)
   );
}

public fun renderStreakPoster(s: ListeningStreak): BufferedImage {
   val tier: StreakTier = s.getTier();
   val img: BufferedImage = new BufferedImage(1080, 1920, 1);
   val g: Graphics2D = img.createGraphics();
   g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
   g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
   g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
   val glow: java.awt.Color = awt-8_81llA(tier.getGlow-0d7_KjU());
   g.setPaint(new GradientPaint(0.0F, 0.0F, new java.awt.Color(11, 34, 54), 0.0F, (float)1920, new java.awt.Color(7, 19, 31)));
   g.fillRect(0, 0, 1080, 1920);
   g.setPaint(
      new RadialGradientPaint(
         new java.awt.geom.Point2D.Float((float)1080 / 2.0F, 760.0F), 760.0F, new float[]{0.0F, 1.0F}, new java.awt.Color[]{alpha(glow, 110), alpha(glow, 0)}
      )
   );
   g.fillRect(0, 0, 1080, 1920);
   val var15: java.awt.Color = new java.awt.Color(234, 248, 253);
   g.setColor(alpha(var15, 190));
   g.setFont(RecapKt.font("/fonts/PlusJakartaSans-SemiBold.ttf", 34.0F));
   RecapKt.centered(img, g, "Streak mendengarkan", 150);
   g.drawImage(flameImage(tier, s.getLit() || s.getCurrent() > 0, 760, 860), (1080 - 760) / 2, 230, null);
   g.setColor(var15);
   g.setFont(RecapKt.font("/fonts/PlusJakartaSans-ExtraBold.ttf", 280.0F));
   RecapKt.centered(img, g, java.lang.String.valueOf(s.getCurrent()), 1290);
   g.setFont(RecapKt.font("/fonts/PlusJakartaSans-Bold.ttf", 56.0F));
   RecapKt.centered(img, g, "hari berturut-turut", 1380);
   g.setColor(awt-8_81llA(tier.getAccent-0d7_KjU()));
   g.setFont(RecapKt.font("/fonts/PlusJakartaSans-Bold.ttf", 44.0F));
   RecapKt.centered(img, g, tier.getName(), 1450);
   g.setColor(alpha(var15, 210));
   g.setFont(RecapKt.font("/fonts/PlusJakartaSans-Medium.ttf", 34.0F));
   RecapKt.centered(img, g, "Terpanjang ${s.getLongest()} hari  •  ${s.getTotalDays()} hari mendengarkan", 1540);
   val var10000: Int = s.getNextMilestone();
   if (var10000 != null) {
      val logo: Int = var10000.intValue();
      RecapKt.centered(img, g, "Api berikutnya: ${StreakTiers.INSTANCE.forDays(logo).getName()} di $logo hari", 1600);
   }

   var var10: Any;
   try {
      var10 = Result.constructor-impl(ImageIO.read(Engine.class.getResourceAsStream("/logo.png")));
   } catch (var13: java.lang.Throwable) {
      var10 = Result.constructor-impl(ResultKt.createFailure(var13));
   }

   val var19: BufferedImage = (if (Result.isFailure-impl(var10)) null else var10) as BufferedImage;
   if (var19 != null) {
      g.drawImage(var19, 1080 / 2 - 150, 1920 - 160, 64, 64, null);
      g.setFont(RecapKt.font("/fonts/PlusJakartaSans-ExtraBold.ttf", 42.0F));
      g.setColor(var15);
      g.drawString("Auralys", 1080 / 2 - 70, 1920 - 113);
   }

   g.dispose();
   return img;
}

public fun shareStreak(s: ListeningStreak) {
   RecapKt.shareImage("Streak-Auralys.png", "Streak tersimpan dan disalin", StreakKt::shareStreak$lambda$0);
}

fun `flamePath$px`(`$cx`: Float, u: FloatArray, `$scale`: Float, `$narrow`: Float, `$dx`: Float, `$flameW`: Float, i: Int): Float {
   return `$cx` + (u[i] * `$scale` * `$narrow` + `$dx`) * `$flameW` / 2.0F;
}

fun `flamePath$py`(`$bottom`: Float, u: FloatArray, `$scale`: Float, `$flameH`: Float, i: Int): Float {
   return `$bottom` - u[i] * `$scale` * `$flameH`;
}

fun `rememberStreak$lambda$1`(`$today$delegate`: MutableState<java.lang.Long>): Long {
   return ((`$today$delegate` as State).getValue() as java.lang.Number).longValue();
}

fun `rememberStreak$lambda$2`(`$today$delegate`: MutableState<java.lang.Long>, var1: Long) {
   `$today$delegate`.setValue(var1);
}

fun `StreakPanel$lambda$1`(`$gallery$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$gallery$delegate` as State).getValue() as java.lang.Boolean;
}

fun `StreakPanel$lambda$2`(`$gallery$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$gallery$delegate`.setValue(var1);
}

fun `StreakPanel$lambda$3`(`$shown$delegate`: State<Integer>): Int {
   return (`$shown$delegate`.getValue() as java.lang.Number).intValue();
}

fun `FlameView$lambda$0$0`(`$tier`: StreakTier, `$lit`: Boolean, `$phase`: State, `$this$Canvas`: DrawScope): Unit {
   drawFlame$default(`$this$Canvas`, `$tier`, `$lit`, if (`$phase` != null) (`$phase`.getValue() as java.lang.Number).floatValue() else 0.25F, 0.0F, 8, null);
   return Unit.INSTANCE;
}

fun `FlameView$lambda$1`(
   `$tier`: StreakTier, `$lit`: Boolean, `$modifier`: Modifier, `$phase`: State, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   FlameView(`$tier`, `$lit`, `$modifier`, `$phase`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `StreakBar$lambda$1`(`$progress`: Float, `$lit`: Boolean, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StreakBar(`$progress`, `$lit`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StreakStatus$lambda$1`(`$s`: ListeningStreak, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StreakStatus(`$s`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StreakStatus$lambda$2`(`$s`: ListeningStreak, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StreakStatus(`$s`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StreakStatus$lambda$3`(`$s`: ListeningStreak, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StreakStatus(`$s`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StreakStat$lambda$1`(
   `$value`: java.lang.String, `$label`: java.lang.String, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   StreakStat(`$value`, `$label`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `StreakPanel$lambda$4$1$0$0`(`$s`: ListeningStreak): Unit {
   shareStreak(`$s`);
   return Unit.INSTANCE;
}

fun `StreakPanel$lambda$4$1$1$0`(`$gallery$delegate`: MutableState): Unit {
   StreakPanel$lambda$2(`$gallery$delegate`, !StreakPanel$lambda$1(`$gallery$delegate`));
   return Unit.INSTANCE;
}

fun `StreakPanel$lambda$4$1$2$0$0`(`$v`: Boolean, it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.0F,
      null,
      false,
      false,
      false,
      false,
      0.0F,
      null,
      0.0F,
      false,
      false,
      null,
      null,
      0,
      false,
      false,
      null,
      null,
      false,
      null,
      null,
      0,
      `$v`,
      null,
      false,
      false,
      false,
      0,
      false,
      0,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      false,
      null,
      false,
      0,
      null,
      null,
      false,
      0,
      false,
      false,
      0,
      0,
      false,
      false,
      0,
      0,
      0,
      false,
      false,
      0,
      false,
      false,
      0,
      false,
      false,
      false,
      0,
      false,
      false,
      0,
      null,
      0,
      false,
      0,
      0,
      false,
      false,
      null,
      null,
      0,
      0,
      0,
      0,
      0,
      0,
      0,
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
      -16777217,
      -1,
      -1,
      1023,
      null
   );
}

fun `StreakPanel$lambda$4$1$2$0`(v: Boolean): Unit {
   Store.INSTANCE.update(StreakKt::StreakPanel$lambda$4$1$2$0$0);
   return Unit.INSTANCE;
}

fun `StreakPanel$lambda$5`(`$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StreakPanel(`$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1385394804, startOffset = 24528, endOffset = 25865)
fun `FlameGallery$lambda$0$0`(
   `$currentDays`: Int, `$currentTier`: StreakTier, `$skin`: Skin, `$phase`: State, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*495@24733L1108:Streak.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1385394804, `$changed`, -1, "com.auralys.desktop.FlameGallery.<anonymous>.<anonymous> (Streak.kt:492)");
      }

      val `$this$forEach$iv`: java.lang.Iterable = StreakTiers.INSTANCE.getAll();
      val `element$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if ((reached as StreakTier).getIndex() > 0) {
            `element$iv`.add(reached);
         }
      }

      for (Object element$ivx : $this$filter$iv) {
         val var51: StreakTier = `element$ivx` as StreakTier;
         val var53: Boolean = `$currentDays` >= (`element$ivx` as StreakTier).getMinDays();
         val var54: Boolean = (`element$ivx` as StreakTier).getIndex() == `$currentTier`.getIndex();
         val var67: Modifier = PaddingKt.padding-VpY3zN4(
            BackgroundKt.background-bw27NRU$default(
                  ClipKt.clip(
                     SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)156)),
                     RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape
                  ),
                  `$skin`.getSheetAlt-0d7_KjU(),
                  null,
                  2,
                  null
               )
               .then(
                  if (var54)
                     BorderKt.border-xT4_qwU(
                        Modifier.Companion as Modifier,
                        Dp.constructor-impl((float)2),
                        `$skin`.getInk-0d7_KjU(),
                        RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape
                     )
                     else
                     Modifier.Companion as Modifier
               ),
            Dp.constructor-impl((float)8),
            Dp.constructor-impl((float)12)
         );
         val var66: Horizontal = Alignment.Companion.getCenterHorizontally();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), var66, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val `$changed$iv$iv`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var67);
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

         val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 384 shr 6;
         val `$this$FlameGallery_u24lambda_u240_u240_u241_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1325593819, "C502@25164L96,503@25281L80,504@25382L65,505@25468L355:Streak.kt#31dvcs");
         FlameView(
            var51,
            true,
            SizeKt.size-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)108), Dp.constructor-impl((float)122)),
            if (var54) `$phase` else null,
            `$composer`,
            432,
            0
         );
         TextKt.Text-Nvy7gAk(
            var51.getName(),
            null,
            0L,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            TextOverflow.Companion.getEllipsis-gIe3tQ8(),
            false,
            1,
            0,
            null,
            T.INSTANCE.getTitle(),
            `$composer`,
            0,
            24960,
            110590
         );
         TextKt.Text-Nvy7gAk(
            "${var51.getMinDays()} hari",
            null,
            `$skin`.getMuted-0d7_KjU(),
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            T.INSTANCE.getSmall(),
            `$composer`,
            0,
            0,
            131066
         );
         TextKt.Text-Nvy7gAk(
            if (var54) "Kamu di sini" else (if (var53) "Terbuka" else "Tinggal ${var51.getMinDays() - `$currentDays`} lagi"),
            null,
            if (var53) `$skin`.getText-0d7_KjU() else `$skin`.getFaint-0d7_KjU(),
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            0,
            false,
            0,
            0,
            null,
            T.INSTANCE.getSmall(),
            `$composer`,
            0,
            0,
            131066
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `FlameGallery$lambda$1`(`$currentDays`: Int, `$phase`: State, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   FlameGallery(`$currentDays`, `$phase`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StreakBanner$lambda$0`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StreakBanner(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StreakBanner$lambda$1$0`(`$nav`: Nav): Unit {
   `$nav`.push(Route.Stats.INSTANCE);
   return Unit.INSTANCE;
}

fun `StreakBanner$lambda$3`(`$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StreakBanner(`$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `shareStreak$lambda$0`(`$s`: ListeningStreak): BufferedImage {
   return renderStreakPoster(`$s`);
}

@JvmSynthetic
fun `access$rememberStreak$lambda$2`(`$today$delegate`: MutableState, var1: Long) {
   rememberStreak$lambda$2(`$today$delegate`, var1);
}

@JvmSynthetic
fun `access$rememberStreak$lambda$1`(`$today$delegate`: MutableState): Long {
   return rememberStreak$lambda$1(`$today$delegate`);
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      val var0: IntArray = new int[StreakState.values().length];

      try {
         var0[StreakState.ACTIVE.ordinal()] = 1;
      } catch (var5: NoSuchFieldError) {
      }

      try {
         var0[StreakState.RECOVERABLE.ordinal()] = 2;
      } catch (var4: NoSuchFieldError) {
      }

      try {
         var0[StreakState.WAITING.ordinal()] = 3;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[StreakState.NONE.ordinal()] = 4;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
   }
}
