package com.auralys.desktop

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalKt
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.draw.DrawModifierKt
import androidx.compose.ui.draw.ShadowKt
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.Dp
import com.kashif_e.backdrop.Backdrop
import com.kashif_e.backdrop.BackdropEffectScope
import com.kashif_e.backdrop.DrawBackdropModifierKt
import com.kashif_e.backdrop.backdrops.LayerBackdrop
import com.kashif_e.backdrop.effects.BlurKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2

public final val LocalBackdrop: ProvidableCompositionLocal<LayerBackdrop?> =
   CompositionLocalKt.compositionLocalOf$default(null, SurfacesKt::LocalBackdrop$lambda$0, 1, null)

private fun rim(dark: Boolean): Brush {
   return Companion.linearGradient-mHitzGk$default(
      Brush.Companion,
      if (dark)
         CollectionsKt.listOf(
            new Color[]{
               Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.22F, 0.0F, 0.0F, 0.0F, 14, null)),
               Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.05F, 0.0F, 0.0F, 0.0F, 14, null))
            }
         )
         else
         CollectionsKt.listOf(
            new Color[]{
               Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.95F, 0.0F, 0.0F, 0.0F, 14, null)),
               Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.3F, 0.0F, 0.0F, 0.0F, 14, null))
            }
         ),
      Offset.Companion.getZero-F1C5BW0(),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(120.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(120.0F) and 4294967295L),
      0,
      8,
      null
   );
}

@Composable
@FunctionKeyMeta(key = -723855358, startOffset = 2167, endOffset = 5310)
public fun Modifier.surface(surf: Surf, shape: Shape = ..., selected: Boolean = ..., lifted: Boolean = ...): Modifier {
   ComposerKt.sourceInformationMarkerStart(`$composer`, -723855358, "C(surface)N(surf,shape,selected,lifted)51@2350L7:Surfaces.kt#31dvcs");
   if ((var7 and 2) != 0) {
      shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape;
   }

   if ((var7 and 4) != 0) {
      selected = false;
   }

   if ((var7 and 8) != 0) {
      lifted = false;
   }

   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-723855358, `$changed`, -1, "com.auralys.desktop.surface (Surfaces.kt:50)");
   }

   val var36: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
   var tint: LayerBackdrop = (LayerBackdrop)`$composer`.consume(var36);
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var35: Skin = tint as Skin;
   var var90: Modifier;
   switch (SurfacesKt.WhenMappings.$EnumSwitchMapping$0[surf.ordinal()]) {
      case 1:
         `$composer`.startReplaceGroup(159710687);
         `$composer`.endReplaceGroup();
         var90 = BackgroundKt.background-bw27NRU(`$this$surface`, var35.getSheet-0d7_KjU(), shape);
         break;
      case 2:
         `$composer`.startReplaceGroup(159716181);
         `$composer`.endReplaceGroup();
         var90 = BackgroundKt.background-bw27NRU(`$this$surface`, if (selected) var35.getSheet3-0d7_KjU() else var35.getSheetAlt-0d7_KjU(), shape)
            .then(
               if (lifted && !selected)
                  BackgroundKt.background-bw27NRU(Modifier.Companion as Modifier, var35.getHover-0d7_KjU(), shape)
                  else
                  Modifier.Companion as Modifier
            );
         break;
      case 3:
         `$composer`.startReplaceGroup(159733511);
         `$composer`.endReplaceGroup();
         var90 = BorderKt.border-ziNgDLE(
            BackgroundKt.background-bw27NRU(
               ClipKt.clip(
                  softShadow-egsonGA(
                     `$this$surface`,
                     Dp.constructor-impl((float)4),
                     shape,
                     Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (var35.getDark()) 0.3F else 0.05F, 0.0F, 0.0F, 0.0F, 14, null),
                     Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (var35.getDark()) 0.4F else 0.1F, 0.0F, 0.0F, 0.0F, 14, null)
                  ),
                  shape
               ),
               if (var35.getDark())
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), if (!selected && !lifted) 0.12F else 0.18F, 0.0F, 0.0F, 0.0F, 14, null)
                  else
                  Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), if (!selected && !lifted) 0.62F else 0.85F, 0.0F, 0.0F, 0.0F, 14, null),
               shape
            ),
            Dp.constructor-impl((float)0.8),
            rim(var35.getDark()),
            shape
         );
         break;
      case 4:
         `$composer`.startReplaceGroup(656868887);
         ComposerKt.sourceInformation(`$composer`, "68@3226L7,70@3350L84");
         val var48: CompositionLocal = LocalBackdrop as CompositionLocal;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         var var64: Any = `$composer`.consume(var48);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         tint = var64 as LayerBackdrop;
         val var49: Long = if (var35.getDark()) ColorKt.Color(4279243286L) else Color.Companion.getWhite-0d7_KjU();
         var90 = Modifier.Companion as Modifier;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 159740854, "CC(remember):Surfaces.kt#9igjgp");
         val var68: Boolean = `$composer`.changed(var35);
         val `$i$f$cache`: Any = `$composer`.rememberedValue();
         var var99: Any;
         if (!var68 && `$i$f$cache` != Composer.Companion.getEmpty()) {
            var99 = `$i$f$cache`;
         } else {
            var99 = SurfacesKt::surface$lambda$0$0;
            `$composer`.updateRememberedValue(var99);
            var99 = var99;
         }

         val var61: Function1 = var99 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var56: Modifier = DrawModifierKt.drawBehind(var90, var61);
         if (tint != null && Quality.INSTANCE.getBackdropBlur()) {
            `$composer`.startReplaceGroup(657160597);
            ComposerKt.sourceInformation(`$composer`, "78@3987L9,79@4032L22,80@4096L64");
            var90 = `$this$surface`;
            var99 = tint as Backdrop;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 159761163, "CC(remember):Surfaces.kt#9igjgp");
            var `invalid$ivx`: Boolean = (`$changed` and 896 xor 384) > 256 && `$composer`.changed(shape) || (`$changed` and 384) == 256;
            var `it$ivx`: Any = `$composer`.rememberedValue();
            var var101: Any;
            if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
               var101 = `it$ivx`;
            } else {
               val var28: Function0 = SurfacesKt::surface$lambda$1$0;
               var90 = `$this$surface`;
               `$composer`.updateRememberedValue(var28);
               var101 = var28;
            }

            var64 = var101 as Function0;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            var101 = var64;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 159762616, "CC(remember):Surfaces.kt#9igjgp");
            `it$ivx` = `$composer`.rememberedValue();
            var var10003: Any;
            if (`it$ivx` === Composer.Companion.getEmpty()) {
               val var29: Function1 = SurfacesKt::surface$lambda$2$0;
               var101 = var64;
               `$composer`.updateRememberedValue(var29);
               var10003 = var29;
            } else {
               var10003 = `it$ivx`;
            }

            var64 = var10003 as Function1;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            var10003 = var64;
            var var10004: Any = null;
            var var10005: Any = null;
            var var10006: Any = null;
            var var10007: Any = null;
            ComposerKt.sourceInformationMarkerStart(`$composer`, 159764706, "CC(remember):Surfaces.kt#9igjgp");
            `invalid$ivx` = `$composer`.changed(var49) or `$composer`.changed(var35);
            `it$ivx` = `$composer`.rememberedValue();
            val var10008: Any;
            if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
               var10008 = `it$ivx`;
            } else {
               val var34: Function1 = SurfacesKt::surface$lambda$3$0;
               var10003 = var64;
               var10004 = null;
               var10005 = null;
               var10006 = null;
               var10007 = null;
               `$composer`.updateRememberedValue(var34);
               var10008 = var34;
            }

            var64 = var10008 as Function1;
            ComposerKt.sourceInformationMarkerEnd(`$composer`);
            val var62: Modifier = DrawBackdropModifierKt.drawPlainBackdrop$default(
                  var90,
                  (Backdrop)var99,
                  (Function0)var101,
                  (Function1)var10003,
                  (Function1)var10004,
                  (LayerBackdrop)var10005,
                  (Function1)var10006,
                  (Function2)var10007,
                  (Function1)var64,
                  null,
                  376,
                  null
               )
               .then(var56);
            `$composer`.endReplaceGroup();
            var90 = var62;
         } else {
            `$composer`.startReplaceGroup(657859368);
            `$composer`.endReplaceGroup();
            var90 = BackgroundKt.background-bw27NRU(`$this$surface`, var49, shape).then(var56);
         }

         `$composer`.endReplaceGroup();
         var90 = var90;
         break;
      case 5:
         `$composer`.startReplaceGroup(159781276);
         ComposerKt.sourceInformation(`$composer`, "91@4623L111");
         var90 = `$this$surface`;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 159781617, "CC(remember):Surfaces.kt#9igjgp");
         val `$composer$iv`: Boolean = `$composer`.changed(var35);
         val var59: Any = `$composer`.rememberedValue();
         var var97: Any;
         if (!`$composer$iv` && var59 != Composer.Companion.getEmpty()) {
            var97 = var59;
         } else {
            var97 = SurfacesKt::surface$lambda$4$0;
            var90 = `$this$surface`;
            `$composer`.updateRememberedValue(var97);
            var97 = var97;
         }

         tint = var97 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var39: Modifier = DrawModifierKt.drawBehind(var90, tint);
         `$composer`.endReplaceGroup();
         var90 = var39;
         break;
      case 6:
         `$composer`.startReplaceGroup(658409215);
         ComposerKt.sourceInformation(`$composer`, "94@4797L7");
         val base: CompositionLocal = CoverTintKt.getLocalCoverTint() as CompositionLocal;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         val var18: Any = `$composer`.consume(base);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var38: Modifier = BorderKt.border-ziNgDLE(
            BackgroundKt.background-bw27NRU(
               softShadow-egsonGA(
                  `$this$surface`,
                  Dp.constructor-impl((float)18),
                  shape,
                  Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (var35.getDark()) 0.45F else 0.1F, 0.0F, 0.0F, 0.0F, 14, null),
                  Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (var35.getDark()) 0.55F else 0.16F, 0.0F, 0.0F, 0.0F, 14, null)
               ),
               if (var18 as Color != null) ColorKt.lerp-jxsXWHM(var35.getSheet-0d7_KjU(), (var18 as Color).unbox-impl(), 0.06F) else var35.getSheet-0d7_KjU(),
               shape
            ),
            Dp.constructor-impl((float)1),
            Companion.verticalGradient-8A-3gB4$default(
               Brush.Companion,
               CollectionsKt.listOf(
                  new Color[]{
                     Color.box-impl(
                        Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), if (var35.getDark()) 0.1F else 0.7F, 0.0F, 0.0F, 0.0F, 14, null)
                     ),
                     Color.box-impl(Color.Companion.getTransparent-0d7_KjU())
                  }
               ),
               0.0F,
               60.0F,
               0,
               10,
               null
            ),
            shape
         );
         `$composer`.endReplaceGroup();
         var90 = var38;
         break;
      default:
         `$composer`.startReplaceGroup(159712317);
         `$composer`.endReplaceGroup();
         throw new NoWhenBranchMatchedException();
   }

   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var90;
}

public fun Modifier.softShadow(elevation: Dp, shape: Shape, ambientColor: Color = ..., spotColor: Color = ...): Modifier {
   var var10000: Modifier;
   switch (Quality.INSTANCE.getLevel()) {
      case 0:
         var10000 = ShadowKt.shadow-s4CzXII$default(`$this$softShadow_u2degsonGA`, elevation, shape, false, ambientColor, spotColor, 4, null);
         break;
      case 1:
         var10000 = ShadowKt.shadow-s4CzXII$default(
            `$this$softShadow_u2degsonGA`,
            (ComparisonsKt.minOf(Dp.box-impl(elevation), Dp.box-impl(Dp.constructor-impl((float)6))) as Dp).unbox-impl(),
            shape,
            false,
            ambientColor,
            spotColor,
            4,
            null
         );
         break;
      default:
         var10000 = ClipKt.clip(`$this$softShadow_u2degsonGA`, shape);
   }

   return var10000;
}

@JvmSynthetic
fun `softShadow-egsonGA$default`(var0: Modifier, var1: Float, var2: Shape, var3: Long, var5: Long, var7: Int, var8: Any): Modifier {
   if ((var7 and 4) != 0) {
      var3 = Color.Companion.getBlack-0d7_KjU();
   }

   if ((var7 and 8) != 0) {
      var5 = Color.Companion.getBlack-0d7_KjU();
   }

   return softShadow-egsonGA(var0, var1, var2, var3, var5);
}

fun `LocalBackdrop$lambda$0`(): LayerBackdrop {
   return null;
}

fun `surface$lambda$0$0`(`$skin`: Skin, `$this$drawBehind`: DrawScope): Unit {
   DrawScope.drawLine-NGM6Ib0$default(
      `$this$drawBehind`,
      `$skin`.getHairline-0d7_KjU(),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(0.5F) and 4294967295L),
      Offset.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() shr 32))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            0.5F
         ) and 4294967295L
      ),
      `$this$drawBehind`.toPx-0680j_4(Dp.constructor-impl((float)1)),
      0,
      null,
      0.0F,
      null,
      0,
      496,
      null
   );
   return Unit.INSTANCE;
}

fun `surface$lambda$1$0`(`$shape`: Shape): Shape {
   return `$shape`;
}

fun BackdropEffectScope.`surface$lambda$2$0`(): Unit {
   BlurKt.blur-3YTHUZs$default(`$this$drawPlainBackdrop`, `$this$drawPlainBackdrop`.toPx-0680j_4(Dp.constructor-impl((float)20)), 0, 2, null);
   return Unit.INSTANCE;
}

fun `surface$lambda$3$0`(`$veil`: Long, `$skin`: Skin, `$this$drawPlainBackdrop`: DrawScope): Unit {
   DrawScope.drawRect-n-J9OG0$default(
      `$this$drawPlainBackdrop`,
      Color.copy-wmQWz5c$default(`$veil`, if (`$skin`.getDark()) 0.62F else 0.58F, 0.0F, 0.0F, 0.0F, 14, null),
      0L,
      0L,
      0.0F,
      null,
      null,
      0,
      126,
      null
   );
   return Unit.INSTANCE;
}

fun `surface$lambda$4$0`(`$skin`: Skin, `$this$drawBehind`: DrawScope): Unit {
   DrawScope.drawLine-NGM6Ib0$default(
      `$this$drawBehind`,
      `$skin`.getHairline-0d7_KjU(),
      Offset.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() shr 32)) - 0.5F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            0.0F
         ) and 4294967295L
      ),
      Offset.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() shr 32)) - 0.5F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() and 4294967295L))
         ) and 4294967295L
      ),
      `$this$drawBehind`.toPx-0680j_4(Dp.constructor-impl((float)1)),
      0,
      null,
      0.0F,
      null,
      0,
      496,
      null
   );
   return Unit.INSTANCE;
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      val var0: IntArray = new int[Surf.values().length];

      try {
         var0[Surf.Card.ordinal()] = 1;
      } catch (var7: NoSuchFieldError) {
      }

      try {
         var0[Surf.Control.ordinal()] = 2;
      } catch (var6: NoSuchFieldError) {
      }

      try {
         var0[Surf.Glass.ordinal()] = 3;
      } catch (var5: NoSuchFieldError) {
      }

      try {
         var0[Surf.Float.ordinal()] = 4;
      } catch (var4: NoSuchFieldError) {
      }

      try {
         var0[Surf.Sidebar.ordinal()] = 5;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[Surf.Menu.ordinal()] = 6;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
   }
}
