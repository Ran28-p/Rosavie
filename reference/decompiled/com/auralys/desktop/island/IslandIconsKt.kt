
package com.auralys.desktop.island

import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1551786853, startOffset = 5677, endOffset = 6807)
public fun IslandIconView(icon: IslandIcon, tint: Color, size: Dp = ..., modifier: Modifier = ..., filled: Boolean = ..., flip: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(1551786853);
   ComposerKt.sourceInformation(
      `$composer`, "C(IslandIconView)N(icon,tint:c#ui.graphics.Color,size:c#ui.unit.Dp,modifier,filled,flip)94@5905L900,94@5877L928:IslandIcons.kt#n2ylkx"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(icon.ordinal())) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(tint)) 32 else 16;
   }

   if ((var9 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 256 else 128;
   }

   if ((var9 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if ((var9 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(filled)) 16384 else 8192;
   }

   if ((var9 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(flip)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var9 and 4) != 0) {
         size = Dp.constructor-impl((float)24);
      }

      if ((var9 and 8) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var9 and 16) != 0) {
         filled = false;
      }

      if ((var9 and 32) != 0) {
         flip = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1551786853, `$dirty`, -1, "com.auralys.desktop.island.IslandIconView (IslandIcons.kt:92)");
      }

      val var22: java.util.List = MapsKt.getValue(IslandIcons.INSTANCE.getAll(), icon) as java.util.List;
      val var10000: Modifier = SizeKt.size-3ABfNKs(modifier, size);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 913522217, "CC(remember):IslandIcons.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 458752) == 131072 or `$composer`.changedInstance(var22) or (`$dirty` and 14) == 4 or (`$dirty` and '\ue000')
         == 16384 or (`$dirty` and 112) == 32;
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var25: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var25 = `it$iv`;
      } else {
         var25 = IslandIconsKt::IslandIconView_raHPLZ4$lambda$0$0;
         `$composer`.updateRememberedValue(var25);
         var25 = var25;
      }

      val var23: Function1 = var25 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var10000, var23, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var24: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var24 != null) {
      var24.updateScope(IslandIconsKt::IslandIconView_raHPLZ4$lambda$1);
   }
}

fun `IslandIconView_raHPLZ4$lambda$0$0`(
   `$flip`: Boolean, `$parts`: java.util.List, `$icon`: IslandIcon, `$filled`: Boolean, `$tint`: Long, `$this$Canvas`: DrawScope
): Unit {
   label61: {
      val k: Float = Size.getMinDimension-impl(`$this$Canvas`.getSize-NH-jbRc()) / 24.0F;
      val `scaleX$iv`: Float = k;
      val `scaleY$iv`: Float = k;
      val `pivot$iv`: Long = Offset.Companion.getZero-F1C5BW0();
      val `$this$withTransform$iv$iv`: DrawScope = `$this$Canvas`;
      val `$this$withTransform_u24lambda_u240$iv$iv`: DrawContext = `$this$Canvas`.getDrawContext();
      val `previousSize$iv$iv`: Long = `$this$withTransform_u24lambda_u240$iv$iv`.getSize-NH-jbRc();
      `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().save();

      try {
         `$this$withTransform_u24lambda_u240$iv$iv`.getTransform().scale-0AR0LA0(`scaleX$iv`, `scaleY$iv`, `pivot$iv`);
         val `scaleX$ivx`: Float = if (`$flip`) -1.0F else 1.0F;
         val `scaleY$ivx`: Float = 1.0F;
         val `pivot$ivx`: Long = Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(12.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(0.0F) and 4294967295L
         );
         val `$this$withTransform$iv$ivx`: DrawScope = `$this$withTransform$iv$iv`;
         val `$this$withTransform_u24lambda_u240$iv$ivx`: DrawContext = `$this$withTransform$iv$iv`.getDrawContext();
         val `previousSize$iv$ivx`: Long = `$this$withTransform_u24lambda_u240$iv$ivx`.getSize-NH-jbRc();
         `$this$withTransform_u24lambda_u240$iv$ivx`.getCanvas().save();

         try {
            `$this$withTransform_u24lambda_u240$iv$ivx`.getTransform().scale-0AR0LA0(`scaleX$ivx`, `scaleY$ivx`, `pivot$ivx`);
            val `$this$IslandIconView_raHPLZ4_u24lambda_u240_u240_u240_u240`: DrawScope = `$this$withTransform$iv$ivx`;

            for (IslandIcons.Part p : $parts) {
               if (p.getFill() || `$icon` === IslandIcon.HEART && `$filled`) {
                  DrawScope.drawPath-LG529CI$default(
                     `$this$IslandIconView_raHPLZ4_u24lambda_u240_u240_u240_u240`, p.getPath(), `$tint`, 0.0F, Fill.INSTANCE as DrawStyle, null, 0, 52, null
                  );
                  if (`$icon` === IslandIcon.PLAY || `$icon` === IslandIcon.NEXT) {
                     DrawScope.drawPath-LG529CI$default(
                        `$this$IslandIconView_raHPLZ4_u24lambda_u240_u240_u240_u240`,
                        p.getPath(),
                        `$tint`,
                        0.0F,
                        (new Stroke(0.8F, 0.0F, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)) as DrawStyle,
                        null,
                        0,
                        52,
                        null
                     );
                  }
               } else {
                  DrawScope.drawPath-LG529CI$default(
                     `$this$IslandIconView_raHPLZ4_u24lambda_u240_u240_u240_u240`,
                     p.getPath(),
                     `$tint`,
                     0.0F,
                     (new Stroke(2.2F, 0.0F, StrokeCap.Companion.getRound-KaPHkGw(), StrokeJoin.Companion.getRound-LxFBmk8(), null, 18, null)) as DrawStyle,
                     null,
                     0,
                     52,
                     null
                  );
               }
            }
         } catch (var51: java.lang.Throwable) {
            `$this$withTransform_u24lambda_u240$iv$ivx`.getCanvas().restore();
            `$this$withTransform_u24lambda_u240$iv$ivx`.setSize-uvyYCjk(`previousSize$iv$ivx`);
         }

         `$this$withTransform_u24lambda_u240$iv$ivx`.getCanvas().restore();
         `$this$withTransform_u24lambda_u240$iv$ivx`.setSize-uvyYCjk(`previousSize$iv$ivx`);
      } catch (var52: java.lang.Throwable) {
         `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().restore();
         `$this$withTransform_u24lambda_u240$iv$iv`.setSize-uvyYCjk(`previousSize$iv$iv`);
      }

      `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().restore();
      `$this$withTransform_u24lambda_u240$iv$iv`.setSize-uvyYCjk(`previousSize$iv$iv`);
   }
}

fun `IslandIconView_raHPLZ4$lambda$1`(
   `$icon`: IslandIcon,
   `$tint`: Long,
   `$size`: Float,
   `$modifier`: Modifier,
   `$filled`: Boolean,
   `$flip`: Boolean,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   IslandIconView-raHPLZ4(
      `$icon`, `$tint`, `$size`, `$modifier`, `$filled`, `$flip`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`
   );
   return Unit.INSTANCE;
}
