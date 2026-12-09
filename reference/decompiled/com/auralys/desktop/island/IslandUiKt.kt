package com.auralys.desktop.island

import androidx.compose.animation.CrossfadeKt
import androidx.compose.animation.core.AnimateAsStateKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.DurationBasedAnimationSpec
import androidx.compose.animation.core.EasingKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.HoverableKt
import androidx.compose.foundation.ImageKt
import androidx.compose.foundation.gestures.ForEachGestureKt
import androidx.compose.foundation.gestures.PressGestureScope
import androidx.compose.foundation.gestures.TapGestureDetectorKt
import androidx.compose.foundation.interaction.HoverInteractionKt
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.InteractionSourceKt
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableInferredTarget
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.DisposableEffectResult
import androidx.compose.runtime.DisposableEffectScope
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.Updater
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.AlphaKt
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.draw.DrawModifierKt
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRectKt
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.TransformOriginKt
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.ContentDrawScope
import androidx.compose.ui.graphics.drawscope.DrawContext
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.AwaitPointerEventScope
import androidx.compose.ui.input.pointer.PointerEvent
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.PointerInputEventHandler
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.LayoutModifierKt
import androidx.compose.ui.layout.Measurable
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.MeasureResult
import androidx.compose.ui.layout.MeasureScope
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.layout.Placeable.PlacementScope
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnitKt
import java.util.Arrays
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.math.MathKt

public final val IslandCapsuleStyle: TextStyle
   public final get() {
      return IslandType.INSTANCE.getCapsule();
   }


public final val IslandTitleStyle: TextStyle
   public final get() {
      return IslandType.INSTANCE.getTitle();
   }


public const val ISLAND_TITLE_ROOM_MUSIC_DP: Float = 294.0F
public const val ISLAND_TITLE_ROOM_LYRICS_DP: Float = 190.0F
public const val ISLAND_TITLE_GAIN_MUSIC_DP: Float = 78.0F
public const val ISLAND_TITLE_GAIN_LYRICS_DP: Float = 68.0F

public fun islandTitleLine(title: String, artist: String, showArtist: Boolean = true): String {
   return if (!StringsKt.isBlank(artist) && showArtist) "$title - $artist" else title;
}

@JvmSynthetic
fun `islandTitleLine$default`(var0: java.lang.String, var1: java.lang.String, var2: Boolean, var3: Int, var4: Any): java.lang.String {
   if ((var3 and 4) != 0) {
      var2 = true;
   }

   return islandTitleLine(var0, var1, var2);
}

private fun buildShape(path: Path, cx: Float, w: Float, gap: Float, h: Float, flare: Float, rb: Float, floating: Boolean) {
   path.rewind();
   val xl: Float = cx - w / 2.0F;
   val xr: Float = cx + w / 2.0F;
   val bottom: Float = gap + h;
   if (floating) {
      val var23: Float = Math.min(rb, Math.min(w, h) / 2.0F);
      Path.addRoundRect$default(
         path,
         RoundRectKt.RoundRect-gG7oq9Y(
            xl,
            gap,
            xr,
            bottom,
            CornerRadius.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(var23) shl 32 or (long)java.lang.Float.floatToRawIntBits(var23) and 4294967295L
            )
         ),
         null,
         2,
         null
      );
   } else {
      val f: Float = Math.min(flare, h / 2.0F);
      val r: Float = Math.min(rb, Math.min(h - f, w / 2.0F));
      path.moveTo(xl - f, -4.0F);
      path.lineTo(xl - f, 0.0F);
      path.arcTo(new Rect(xl - 2.0F * f, 0.0F, xl, 2.0F * f), -90.0F, 90.0F, false);
      path.lineTo(xl, bottom - r);
      path.arcTo(new Rect(xl, bottom - 2.0F * r, xl + 2.0F * r, bottom), 180.0F, -90.0F, false);
      path.lineTo(xr - r, bottom);
      path.arcTo(new Rect(xr - 2.0F * r, bottom - 2.0F * r, xr, bottom), 90.0F, -90.0F, false);
      path.lineTo(xr, f);
      path.arcTo(new Rect(xr, 0.0F, xr + 2.0F * f, 2.0F * f), 180.0F, 90.0F, false);
      path.lineTo(xr + f, -4.0F);
      path.close();
   }
}

private fun DrawScope.drawShadow(path: Path, level: Int, density: Float, a: Float, light: Boolean) {
   if (level < 2 && !(a < 0.02F)) {
      val widths: FloatArray;
      val var10000: FloatArray = widths = if (level == 0) new float[]{7.0F, 13.0F, 20.0F, 28.0F} else new float[]{10.0F, 22.0F};
      val var13: FloatArray = if (level == 0) new float[]{0.05F, 0.034F, 0.022F, 0.012F} else new float[]{0.05F, 0.025F};
      val var15: Long = if (light) ColorKt.Color(4279967271L) else Color.Companion.getBlack-0d7_KjU();
      var i: Int = 0;

      for (int var11 = var10000.length; i < var11; i++) {
         DrawScope.drawPath-LG529CI$default(
            `$this$drawShadow`,
            path,
            Color.copy-wmQWz5c$default(var15, var13[i] * a, 0.0F, 0.0F, 0.0F, 14, null),
            0.0F,
            (new Stroke(widths[i] * density, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
            null,
            0,
            52,
            null
         );
      }
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1274597961, startOffset = 12288, endOffset = 19847)
public fun IslandRoot(ui: IslandUiState, act: IslandActions) {
   `$composer` = `$composer`.startRestartGroup(1274597961);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(IslandRoot)N(ui,act)249@12375L7,264@13558L43,265@13614L43,266@13670L43,267@13726L43,269@13832L91,271@14080L174,272@14270L138,273@14424L19,281@14693L38,282@14761L3188,278@14617L5228:IslandUi.kt#n2ylkx"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(act)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1274597961, `$dirty`, -1, "com.auralys.desktop.island.IslandRoot (IslandUi.kt:248)");
      }

      val surface: CompositionLocal = CompositionLocalsKt.getLocalDensity() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val tw: Any = `$composer`.consume(surface);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val density: Float = (tw as Density).getDensity();
      val var60: IslandSurface = ui.getSurface();
      val floating: Boolean = ui.getFloating();
      val var61: IslandConfig = ui.getCfg();
      val var62: IslandPalette = IslandTheme.INSTANCE.getP();
      val var63: Float = IslandMetrics.INSTANCE.restWidthPx(var60, ui.getLineWidthDp(), density);
      val th: Float = IslandMetrics.INSTANCE.restHeightPx(var60, density);
      val fl: Float = IslandMetrics.INSTANCE.restFlarePx(var60, floating, density);
      val rb: Float = MathKt.roundToInt(IslandMetrics.INSTANCE.bottomRadiusDp(var60, th / density) * density);
      val still: Boolean = var61.getAnim() == 0;
      val stiffness: Float = 95.0F * var61.getAnimStiffnessFactor();
      val morph: AnimationSpec = if (still)
         AnimationSpecKt.snap$default(0, 1, null) as AnimationSpec
         else
         AnimationSpecKt.spring(0.8F, stiffness, 0.5F) as AnimationSpec;
      val growSpec: AnimationSpec = if (still)
         AnimationSpecKt.snap$default(0, 1, null) as AnimationSpec
         else
         AnimationSpecKt.spring(0.8F, stiffness, 0.004F) as AnimationSpec;
      val w: State = AnimateAsStateKt.animateFloatAsState(var63, morph, 0.0F, "w", null, `$composer`, 3072, 20);
      val h: State = AnimateAsStateKt.animateFloatAsState(th, morph, 0.0F, "h", null, `$composer`, 3072, 20);
      val f: State = AnimateAsStateKt.animateFloatAsState(fl, morph, 0.0F, "f", null, `$composer`, 3072, 20);
      val r: State = AnimateAsStateKt.animateFloatAsState(rb, morph, 0.0F, "r", null, `$composer`, 3072, 20);
      val body: State = AnimateAsStateKt.animateFloatAsState(
         if (var60 === IslandSurface.HOTZONE) 0.0F else 1.0F,
         (
            if (still)
               AnimationSpecKt.snap$default(0, 1, null) as DurationBasedAnimationSpec
               else
               AnimationSpecKt.tween$default(200, 0, null, 6, null) as DurationBasedAnimationSpec
         ) as AnimationSpec,
         0.0F,
         "body",
         null,
         `$composer`,
         3072,
         20
      );
      val grow: State = AnimateAsStateKt.animateFloatAsState(
         if (ui.getVisible()) 1.0F else 0.0F,
         if (ui.getPerf() >= 2 || still)
            AnimationSpecKt.snap$default(0, 1, null) as AnimationSpec
            else
            (if (ui.getVisible()) growSpec else AnimationSpecKt.tween$default(240, 0, EasingKt.getFastOutSlowInEasing(), 2, null) as AnimationSpec),
         0.0F,
         "grow",
         null,
         `$composer`,
         3072,
         20
      );
      val wash: State = AnimateAsStateKt.animateFloatAsState(
         if (var60 === IslandSurface.LYRICS && ui.getWash() != null) 1.0F else 0.0F,
         (
            if (still)
               AnimationSpecKt.snap$default(0, 1, null) as DurationBasedAnimationSpec
               else
               AnimationSpecKt.tween$default(320, 0, null, 6, null) as DurationBasedAnimationSpec
         ) as AnimationSpec,
         0.0F,
         "wash",
         null,
         `$composer`,
         3072,
         20
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, 823029532, "CC(remember):IslandUi.kt#9igjgp");
      val `contentAlignment$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`contentAlignment$iv` === Composer.Companion.getEmpty()) {
         val var75: Any = SkiaBackedPath_skikoKt.Path();
         `$composer`.updateRememberedValue(var75);
         var10000 = var75;
      } else {
         var10000 = `contentAlignment$iv`;
      }

      val gapPx: Path = var10000 as Path;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var64: Float = IslandMetrics.INSTANCE.restGapPx(floating, density);
      val gapDp: Float = Dp.constructor-impl(var64 / density);
      val var66: Float = RangesKt.coerceIn(var61.getOpacityPct(), 80, 100) / 100.0F;
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 823038159, "CC(remember):IslandUi.kt#9igjgp");
      var var72: Boolean = `$composer`.changed(grow);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      var var89: Any;
      if (!var72 && `it$ivx` != Composer.Companion.getEmpty()) {
         var89 = `it$ivx`;
      } else {
         var89 = IslandUiKt::IslandRoot$lambda$1$0;
         `$composer`.updateRememberedValue(var89);
         var89 = var89;
      }

      var var68: Function1 = var89 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, var68);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 823043485, "CC(remember):IslandUi.kt#9igjgp");
      var72 = `$composer`.changed(grow) or (`$dirty` and 14) == 4 or `$composer`.changed(w) or `$composer`.changed(h) or `$composer`.changed(body) or `$composer`.changedInstance(
         gapPx
      ) or `$composer`.changed(var64) or `$composer`.changed(f) or `$composer`.changed(r) or `$composer`.changed(floating) or `$composer`.changed(density) or `$composer`.changedInstance(
         var62
      ) or `$composer`.changed(var66) or `$composer`.changed(wash);
      `it$ivx` = `$composer`.rememberedValue();
      if (!var72 && `it$ivx` != Composer.Companion.getEmpty()) {
         var89 = `it$ivx`;
      } else {
         var89 = IslandUiKt::IslandRoot$lambda$2$0;
         `$composer`.updateRememberedValue(var89);
         var89 = var89;
      }

      var68 = var89 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var70: Modifier = DrawModifierKt.drawWithContent((Modifier)var10000, var68);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var83: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var70);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var83, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$IslandRoot_u24lambda_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2113335364, "C332@18056L1783,332@17967L1872:IslandUi.kt#n2ylkx");
      CrossfadeKt.Crossfade(
         var60,
         null,
         (
            if (still)
               AnimationSpecKt.snap$default(0, 1, null) as DurationBasedAnimationSpec
               else
               AnimationSpecKt.tween$default(180, 0, null, 6, null) as DurationBasedAnimationSpec
         ) as FiniteAnimationSpec,
         "content",
         ComposableLambdaKt.rememberComposableLambda(-161582210, true, IslandUiKt::IslandRoot$lambda$3$0, `$composer`, 54) as Function3,
         `$composer`,
         27648,
         2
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

   val var88: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var88 != null) {
      var88.updateScope(IslandUiKt::IslandRoot$lambda$4);
   }
}

private fun coverShapeOf(cfg: IslandConfig, radius: Int): Shape {
   return if (cfg.getCover() === IslandCoverShape.BULAT)
      RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)radius)) as Shape
      else
      RoundedCornerShapeKt.getCircleShape() as Shape;
}

private fun DrawScope.coverShadow(round: Boolean, radiusDp: Int, light: Boolean) {
   val r: Float = if (round) Size.getMinDimension-impl(`$this$coverShadow`.getSize-NH-jbRc()) / 2.0F else radiusDp * `$this$coverShadow`.getDensity();
   val k: Float = if (light) 0.5F else 1.0F;
   var var10001: Long = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.1F * (if (light) 0.5F else 1.0F), 0.0F, 0.0F, 0.0F, 14, null);
   var var10002: Long = Offset.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(-3.0F * `$this$coverShadow`.getDensity()) shl 32 or (long)java.lang.Float.floatToRawIntBits(
         0.5F * `$this$coverShadow`.getDensity()
      ) and 4294967295L
   );
   var var10003: Long = Size.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(
         java.lang.Float.intBitsToFloat((int)(`$this$coverShadow`.getSize-NH-jbRc() shr 32)) + 6.0F * `$this$coverShadow`.getDensity()
      ) shl 32 or (long)java.lang.Float.floatToRawIntBits(
         java.lang.Float.intBitsToFloat((int)(`$this$coverShadow`.getSize-NH-jbRc() and 4294967295L)) + 7.0F * `$this$coverShadow`.getDensity()
      ) and 4294967295L
   );
   var var18: Float = r + 3.0F * `$this$coverShadow`.getDensity();
   DrawScope.drawRoundRect-u-Aw5IA$default(
      `$this$coverShadow`,
      var10001,
      var10002,
      var10003,
      CornerRadius.constructor-impl((long)java.lang.Float.floatToRawIntBits(var18) shl 32 or (long)java.lang.Float.floatToRawIntBits(var18) and 4294967295L),
      null,
      0.0F,
      null,
      0,
      240,
      null
   );
   var10001 = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.16F * k, 0.0F, 0.0F, 0.0F, 14, null);
   var10002 = Offset.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(-1.5F * `$this$coverShadow`.getDensity()) shl 32 or (long)java.lang.Float.floatToRawIntBits(
         1.0F * `$this$coverShadow`.getDensity()
      ) and 4294967295L
   );
   var10003 = Size.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(
         java.lang.Float.intBitsToFloat((int)(`$this$coverShadow`.getSize-NH-jbRc() shr 32)) + 3.0F * `$this$coverShadow`.getDensity()
      ) shl 32 or (long)java.lang.Float.floatToRawIntBits(
         java.lang.Float.intBitsToFloat((int)(`$this$coverShadow`.getSize-NH-jbRc() and 4294967295L)) + 4.0F * `$this$coverShadow`.getDensity()
      ) and 4294967295L
   );
   var18 = r + 1.5F * `$this$coverShadow`.getDensity();
   DrawScope.drawRoundRect-u-Aw5IA$default(
      `$this$coverShadow`,
      var10001,
      var10002,
      var10003,
      CornerRadius.constructor-impl((long)java.lang.Float.floatToRawIntBits(var18) shl 32 or (long)java.lang.Float.floatToRawIntBits(var18) and 4294967295L),
      null,
      0.0F,
      null,
      0,
      240,
      null
   );
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1476634969, startOffset = 20850, endOffset = 22110)
private fun CoverArt(ui: IslandUiState, size: Int, radius: Int, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-1476634969);
   ComposerKt.sourceInformation(`$composer`, "C(CoverArt)N(ui,size,radius,modifier)393@21656L63,393@21618L490:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(radius)) 256 else 128;
   }

   if ((var6 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 8) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1476634969, `$dirty`, -1, "com.auralys.desktop.island.CoverArt (IslandUi.kt:381)");
      }

      val cfg: IslandConfig = ui.getCfg();
      if (cfg.getCover() === IslandCoverShape.PIRINGAN) {
         `$composer`.startReplaceGroup(-1377157249);
         ComposerKt.sourceInformation(`$composer`, "384@21018L29");
         RecordArt(ui, size, modifier, `$composer`, 14 and `$dirty` or 112 and `$dirty` or 896 and `$dirty` shr 3, 0);
         `$composer`.endReplaceGroup();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var58: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var58 != null) {
            var58.updateScope(IslandUiKt::CoverArt$lambda$0);
         }

         return;
      }

      `$composer`.startReplaceGroup(-1377099589);
      `$composer`.endReplaceGroup();
      val r: Int = if (cfg.getCover() === IslandCoverShape.BULAT) Math.min(radius, RangesKt.coerceAtLeast((int)((float)size * 0.28F), 3)) else radius;
      val shape: Shape = coverShapeOf(cfg, r);
      val round: Boolean = cfg.getCover() != IslandCoverShape.BULAT;
      val var10000: Modifier = SizeKt.size-3ABfNKs(modifier, Dp.constructor-impl((float)size));
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1706971674, "CC(remember):IslandUi.kt#9igjgp");
      val `propagateMinConstraints$iv`: Boolean = (`$dirty` and 14) == 4 or `$composer`.changed(round) or `$composer`.changed(r);
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var60: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var60 = `$changed$iv`;
      } else {
         var60 = IslandUiKt::CoverArt$lambda$1$0;
         `$composer`.updateRememberedValue(var60);
         var60 = var60;
      }

      val `modifier$iv`: Function1 = var60 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var49: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(DrawModifierKt.drawBehind(var10000, `modifier$iv`), shape), IslandTheme.INSTANCE.getP().getCoverBg-0d7_KjU(), null, 2, null
      );
      val var50: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var54: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var50, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var49);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var54, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$CoverArt_u24lambda_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -882210014, "C:IslandUi.kt#n2ylkx");
      val bmp: ImageBitmap = ui.getCover();
      if (bmp == null) {
         `$composer`.startReplaceGroup(-882172474);
         ComposerKt.sourceInformation(`$composer`, "396@21872L67");
         IslandIconsKt.IslandIconView-raHPLZ4(
            IslandIcon.NOTE, IslandType.INSTANCE.getFaint-0d7_KjU(), Dp.constructor-impl((float)size / 2.2F), null, false, false, `$composer`, 6, 56
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-882061370);
         ComposerKt.sourceInformation(`$composer`, "398@21969L123");
         ImageKt.Image-5h-nEew(
            bmp,
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)size)),
            null,
            ContentScale.Companion.getCrop(),
            0.0F,
            null,
            FilterQuality.Companion.getMedium-f-v9h1I(),
            `$composer`,
            24624,
            104
         );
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

   val var59: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var59 != null) {
      var59.updateScope(IslandUiKt::CoverArt$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1245474354, startOffset = 22419, endOffset = 23445)
private fun RecordArt(ui: IslandUiState, size: Int, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-1245474354);
   ComposerKt.sourceInformation(`$composer`, "C(RecordArt)N(ui,size,modifier)410@22569L69,410@22531L912:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 32 else 16;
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
         ComposerKt.traceEventStart(-1245474354, `$dirty`, -1, "com.auralys.desktop.island.RecordArt (IslandUi.kt:408)");
      }

      val labelDp: Float = size * 0.6F;
      var var10000: Modifier = SizeKt.size-3ABfNKs(modifier, Dp.constructor-impl((float)size));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1395026259, "CC(remember):IslandUi.kt#9igjgp");
      val `propagateMinConstraints$iv`: Boolean = (`$dirty` and 14) == 4 or (`$dirty` and 112) == 32;
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var137: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var137 = `$changed$iv`;
      } else {
         var137 = IslandUiKt::RecordArt$lambda$0$0;
         `$composer`.updateRememberedValue(var137);
         var137 = var137;
      }

      val `modifier$iv`: Function1 = var137 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var103: Modifier = DrawModifierKt.drawBehind(var10000, `modifier$iv`);
      val var104: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var108: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var104, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var108, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$RecordArt_u24lambda_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -608770751, "C411@22728L23,411@22687L672,422@23399L38,422@23368L69:IslandUi.kt#n2ylkx");
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 257457483, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 14) == 4;
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var137 = `it$ivx`;
      } else {
         var137 = IslandUiKt::RecordArt$lambda$1$0$0;
         `$composer`.updateRememberedValue(var137);
         var137 = var137;
      }

      var `modifier$ivx`: Function1 = var137 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var120: Modifier = GraphicsLayerModifierKt.graphicsLayer(var10000, `modifier$ivx`);
      val `$this$cache$iv`: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(`$this$cache$iv`, false);
      val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var120);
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

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$RecordArt_u24lambda_u241_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -778996056, "C412@22835L15,412@22804L46,413@22863L486:IslandUi.kt#n2ylkx");
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 113418889, "CC(remember):IslandUi.kt#9igjgp");
      val `$changed$ivxxx`: Any = `$composer`.rememberedValue();
      if (`$changed$ivxxx` === Composer.Companion.getEmpty()) {
         var137 = IslandUiKt::RecordArt$lambda$1$1$0$0;
         `$composer`.updateRememberedValue(var137);
         var137 = var137;
      } else {
         var137 = `$changed$ivxxx`;
      }

      val `modifier$ivxx`: Function1 = var137 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var10000, `modifier$ivxx`, `$composer`, 54);
      val var128: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(labelDp)), RoundedCornerShapeKt.getCircleShape() as Shape),
         IslandTheme.INSTANCE.getP().getCoverBg-0d7_KjU(),
         null,
         2,
         null
      );
      val var122: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var122, false);
      val `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var128);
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

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$RecordArt_u24lambda_u241_u241_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1873695189, "C:IslandUi.kt#n2ylkx");
      val bmp: ImageBitmap = ui.getCover();
      if (bmp == null) {
         `$composer`.startReplaceGroup(1873739828);
         ComposerKt.sourceInformation(`$composer`, "416@23075L70");
         IslandIconsKt.IslandIconView-raHPLZ4(
            IslandIcon.NOTE, IslandType.INSTANCE.getFaint-0d7_KjU(), Dp.constructor-impl(labelDp / 2.2F), null, false, false, `$composer`, 6, 56
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1873877220);
         ComposerKt.sourceInformation(`$composer`, "418@23191L126");
         ImageKt.Image-5h-nEew(
            bmp,
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl(labelDp)),
            null,
            ContentScale.Companion.getCrop(),
            0.0F,
            null,
            FilterQuality.Companion.getMedium-f-v9h1I(),
            `$composer`,
            24624,
            104
         );
         `$composer`.endReplaceGroup();
      }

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
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 257478970, "CC(remember):IslandUi.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         var137 = IslandUiKt::RecordArt$lambda$1$2$0;
         `$composer`.updateRememberedValue(var137);
         var137 = var137;
      } else {
         var137 = `it$ivx`;
      }

      `modifier$ivx` = var137 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var10000, `modifier$ivx`, `$composer`, 54);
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

   val var136: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var136 != null) {
      var136.updateScope(IslandUiKt::RecordArt$lambda$2);
   }
}

private fun DrawScope.drawVinyl() {
   val rad: Float = Size.getMinDimension-impl(`$this$drawVinyl`.getSize-NH-jbRc()) / 2.0F;
   val c: Long = Offset.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$drawVinyl`.getSize-NH-jbRc() shr 32)) / 2.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
         java.lang.Float.intBitsToFloat((int)(`$this$drawVinyl`.getSize-NH-jbRc() and 4294967295L)) / 2.0F
      ) and 4294967295L
   );
   DrawScope.drawCircle-VaOC9Bg$default(`$this$drawVinyl`, ColorKt.Color(4278979599L), rad, c, 0.0F, null, null, 0, 120, null);
   val var15: Float = rad * 0.63F;
   val var17: Float = rad * 0.96F;
   val var19: Float = Math.max(1.5F * `$this$drawVinyl`.getDensity(), (rad * 0.96F - var15) / 7.0F);
   var var20: Float = var15 + var19 * 0.6F;

   for (int i = 0; x < outer; i++) {
      DrawScope.drawCircle-VaOC9Bg$default(
         `$this$drawVinyl`,
         Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), if (i % 2 == 0) 0.095F else 0.045F, 0.0F, 0.0F, 0.0F, 14, null),
         var20,
         c,
         0.0F,
         (new Stroke(0.6F * `$this$drawVinyl`.getDensity(), 0.0F, 0, 0, null, 30, null)) as DrawStyle,
         null,
         0,
         104,
         null
      );
      var20 += var19;
   }

   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$drawVinyl`,
      Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null),
      rad * 0.6F,
      c,
      0.0F,
      (new Stroke(1.2F * `$this$drawVinyl`.getDensity(), 0.0F, 0, 0, null, 30, null)) as DrawStyle,
      null,
      0,
      104,
      null
   );
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$drawVinyl`,
      Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.16F, 0.0F, 0.0F, 0.0F, 14, null),
      rad - 0.5F * `$this$drawVinyl`.getDensity(),
      c,
      0.0F,
      (new Stroke(1.0F * `$this$drawVinyl`.getDensity(), 0.0F, 0, 0, null, 30, null)) as DrawStyle,
      null,
      0,
      104,
      null
   );
}

private fun DrawScope.drawSheenAndSpindle(p: IslandPalette) {
   val rad: Float = Size.getMinDimension-impl(`$this$drawSheenAndSpindle`.getSize-NH-jbRc()) / 2.0F;
   val c: Long = Offset.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$drawSheenAndSpindle`.getSize-NH-jbRc() shr 32)) / 2.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
         java.lang.Float.intBitsToFloat((int)(`$this$drawSheenAndSpindle`.getSize-NH-jbRc() and 4294967295L)) / 2.0F
      ) and 4294967295L
   );
   val var16: Long = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.0F, 0.0F, 0.0F, 0.0F, 14, null);
   DrawScope.drawCircle-V9BoPsw$default(
      `$this$drawSheenAndSpindle`,
      Brush.Companion
         .sweepGradient-Uv8p0NA(
            new Pair[]{
               TuplesKt.to(0.0F, Color.box-impl(var16)),
               TuplesKt.to(0.06F, Color.box-impl(var16)),
               TuplesKt.to(0.12F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.24F, 0.0F, 0.0F, 0.0F, 14, null))),
               TuplesKt.to(0.19F, Color.box-impl(var16)),
               TuplesKt.to(0.5F, Color.box-impl(var16)),
               TuplesKt.to(0.56F, Color.box-impl(var16)),
               TuplesKt.to(0.62F, Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.15F, 0.0F, 0.0F, 0.0F, 14, null))),
               TuplesKt.to(0.69F, Color.box-impl(var16)),
               TuplesKt.to(1.0F, Color.box-impl(var16))
            },
            c
         ),
      rad * 0.97F,
      c,
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
   DrawScope.drawCircle-VaOC9Bg$default(`$this$drawSheenAndSpindle`, p.getBodyBottom-0d7_KjU(), rad * 0.075F, c, 0.0F, null, null, 0, 120, null);
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$drawSheenAndSpindle`,
      Color.copy-wmQWz5c$default(p.getInk-0d7_KjU(), 0.3F, 0.0F, 0.0F, 0.0F, 14, null),
      rad * 0.075F,
      c,
      0.0F,
      (new Stroke(0.8F * `$this$drawSheenAndSpindle`.getDensity(), 0.0F, 0, 0, null, 30, null)) as DrawStyle,
      null,
      0,
      104,
      null
   );
}

@Composable
@FunctionKeyMeta(key = -30697523, startOffset = 25267, endOffset = 25473)
private fun HoverCount(act: IslandActions, hovered: Boolean) {
   `$composer` = `$composer`.startRestartGroup(-30697523);
   ComposerKt.sourceInformation(`$composer`, "C(HoverCount)N(act,hovered)465@25352L119,465@25326L145:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(act)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(hovered)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-30697523, `$dirty`, -1, "com.auralys.desktop.island.HoverCount (IslandUi.kt:464)");
      }

      val var10000: java.lang.Boolean = hovered;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 564454308, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 112) == 32 or `$composer`.changedInstance(act);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var16: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var16 = `it$iv`;
      } else {
         var16 = IslandUiKt::HoverCount$lambda$0$0;
         `$composer`.updateRememberedValue(var16);
         var16 = var16;
      }

      val var5: Function1 = var16 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, var5, `$composer`, 14 and `$dirty` shr 3);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var15: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var15 != null) {
      var15.updateScope(IslandUiKt::HoverCount$lambda$1);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = -1393679380, startOffset = 25588, endOffset = 26660)
private fun HitButton(act: IslandActions, onClick: () -> Unit, modifier: Modifier = ..., size: Int = ..., active: Boolean = ..., content: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-1393679380);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(HitButton)N(act,onClick,modifier,size,active,content)474@25767L39,475@25833L25,476@25878L34,477@25917L24,478@25958L112,479@26086L122,483@26289L46,484@26360L55,486@26482L110,480@26213L445:IslandUi.kt#n2ylkx"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(act)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if ((var8 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if ((var8 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 2048 else 1024;
   }

   if ((var8 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(active)) 16384 else 8192;
   }

   if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var8 and 4) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var8 and 8) != 0) {
         size = 40;
      }

      if ((var8 and 16) != 0) {
         active = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1393679380, `$dirty`, -1, "com.auralys.desktop.island.HitButton (IslandUi.kt:473)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 703917939, "CC(remember):IslandUi.kt#9igjgp");
      var `modifier$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`modifier$iv` === Composer.Companion.getEmpty()) {
         val var59: Any = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var59);
         var10000 = var59;
      } else {
         var10000 = `modifier$iv`;
      }

      val `hovered$delegate`: MutableInteractionSource = var10000 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var47: State = HoverInteractionKt.collectIsHoveredAsState(`hovered$delegate` as InteractionSource, `$composer`, 6);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 703921486, "CC(remember):IslandUi.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var68: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var68);
         var10000 = var68;
      } else {
         var10000 = `it$ivx`;
      }

      val var48: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      HoverCount(act, HitButton$lambda$1(var47), `$composer`, 14 and `$dirty`);
      val var49: State = AnimateAsStateKt.animateFloatAsState(
         if (HitButton$lambda$3(var48)) 0.94F else 1.0F,
         AnimationSpecKt.spring$default(0.55F, 900.0F, null, 4, null) as AnimationSpec,
         0.0F,
         "press",
         null,
         `$composer`,
         3120,
         20
      );
      val var50: State = AnimateAsStateKt.animateFloatAsState(
         if (HitButton$lambda$3(var48)) 0.2F else (if (HitButton$lambda$1(var47)) 0.12F else (if (active) 0.1F else 0.0F)),
         AnimationSpecKt.tween$default(110, 0, null, 6, null) as AnimationSpec,
         0.0F,
         "disc",
         null,
         `$composer`,
         3120,
         20
      );
      var10000 = SizeKt.size-3ABfNKs(modifier, Dp.constructor-impl((float)size));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 703934650, "CC(remember):IslandUi.kt#9igjgp");
      val var61: Boolean = `$composer`.changed(var49);
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      var var87: Any;
      if (!var61 && `it$ivxx` != Composer.Companion.getEmpty()) {
         var87 = `it$ivxx`;
      } else {
         var87 = IslandUiKt::HitButton$lambda$5$0;
         `$composer`.updateRememberedValue(var87);
         var87 = var87;
      }

      `modifier$iv` = var87 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, (Function1)`modifier$iv`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 703936931, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(var50);
      `it$ivxx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var87 = `it$ivxx`;
      } else {
         var87 = IslandUiKt::HitButton$lambda$6$0;
         `$composer`.updateRememberedValue(var87);
         var87 = var87;
      }

      `modifier$iv` = var87 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = HoverableKt.hoverable$default(DrawModifierKt.drawBehind((Modifier)var10000, (Function1)`modifier$iv`), `hovered$delegate`, false, 2, null);
      var87 = onClick;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 703940890, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$ivxx`: Boolean = (`$dirty` and 112) == 32;
      `it$ivxx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$ivxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxx`;
      } else {
         val var45: PointerInputEventHandler = new PointerInputEventHandler(var48, onClick) {
            {
               this.$pressed$delegate = `$pressed$delegate`;
               this.$onClick = `$onClick`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                  `$this$invoke`, null, null, (new Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object>(this.$pressed$delegate, null) {
                     int label;

                     {
                        super(3, `$completionx`);
                        this.$pressed$delegate = `$pressed$delegate`;
                     }

                     public final Object invokeSuspend(Object $result) {
                        val `$this$detectTapGestures`: PressGestureScope = this.L$0 as PressGestureScope;
                        val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              IslandUiKt.access$HitButton$lambda$4(this.$pressed$delegate, true);
                              val var10001: Continuation = this as Continuation;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$detectTapGestures`);
                              this.label = 1;
                              if (`$this$detectTapGestures`.tryAwaitRelease(var10001) === var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        IslandUiKt.access$HitButton$lambda$4(this.$pressed$delegate, false);
                        return Unit.INSTANCE;
                     }

                     public final Object invoke_d_4ec7I/* $VF was: invoke-d-4ec7I*/(PressGestureScope p1, long p2, Continuation<? super Unit> p3) {
                        val var5: Function3 = new <anonymous constructor>(this.$pressed$delegate, p3);
                        var5.L$0 = p1;
                        return var5.invokeSuspend(Unit.INSTANCE);
                     }
                  }) as Function3, <unrepresentable>::invoke$lambda$0, `$completion`, 3, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(Function0 $onClick, Offset it) {
               `$onClick`.invoke();
               return Unit.INSTANCE;
            }
         };
         var87 = onClick;
         `$composer`.updateRememberedValue(var45);
         var10002 = var45;
      }

      `modifier$iv` = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var87, (PointerInputEventHandler)`modifier$iv`);
      val var58: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var78: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var58, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)`modifier$iv`);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var78, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$HitButton_u24lambda_u248`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1006387752, "C488@26647L9:IslandUi.kt#n2ylkx");
      content.invoke(`$composer`, 14 and `$dirty` shr 15);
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

   val var86: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var86 != null) {
      var86.updateScope(IslandUiKt::HitButton$lambda$9);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1032152262, startOffset = 26765, endOffset = 27791)
private fun PlayButton(ui: IslandUiState, act: IslandActions) {
   `$composer` = `$composer`.startRestartGroup(-1032152262);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(PlayButton)N(ui,act)494@26838L39,495@26904L25,496@26949L34,497@26988L24,498@27029L140,503@27276L46,507@27518L113,500@27202L587:IslandUi.kt#n2ylkx"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(act)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1032152262, `$dirty`, -1, "com.auralys.desktop.island.PlayButton (IslandUi.kt:493)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 239123969, "CC(remember):IslandUi.kt#9igjgp");
      var `modifier$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`modifier$iv` === Composer.Companion.getEmpty()) {
         val var56: Any = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var56);
         var10000 = var56;
      } else {
         var10000 = `modifier$iv`;
      }

      val `hovered$delegate`: MutableInteractionSource = var10000 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var44: State = HoverInteractionKt.collectIsHoveredAsState(`hovered$delegate` as InteractionSource, `$composer`, 6);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 239127516, "CC(remember):IslandUi.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var63: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var63);
         var10000 = var63;
      } else {
         var10000 = `it$ivx`;
      }

      val var45: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      HoverCount(act, PlayButton$lambda$1(var44), `$composer`, 14 and `$dirty` shr 3);
      val var46: State = AnimateAsStateKt.animateFloatAsState(
         if (PlayButton$lambda$3(var45)) 0.94F else (if (PlayButton$lambda$1(var44)) 1.04F else 1.0F),
         AnimationSpecKt.spring$default(0.55F, 900.0F, null, 4, null) as AnimationSpec,
         0.0F,
         "playPress",
         null,
         `$composer`,
         3120,
         20
      );
      val var47: IslandPalette = IslandTheme.INSTANCE.getP();
      var10000 = SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)46));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 239137992, "CC(remember):IslandUi.kt#9igjgp");
      val var58: Boolean = `$composer`.changed(var46);
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      var var78: Any;
      if (!var58 && `it$ivxx` != Composer.Companion.getEmpty()) {
         var78 = `it$ivxx`;
      } else {
         var78 = IslandUiKt::PlayButton$lambda$5$0;
         `$composer`.updateRememberedValue(var78);
         var78 = var78;
      }

      `modifier$iv` = var78 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = HoverableKt.hoverable$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, (Function1)`modifier$iv`), RoundedCornerShapeKt.getCircleShape() as Shape),
            Color.copy-wmQWz5c$default(
               var47.getPlayDisc-0d7_KjU(),
               Color.getAlpha-impl(var47.getPlayDisc-0d7_KjU()) * (if (PlayButton$lambda$3(var45)) 0.9F else 1.0F),
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            ),
            null,
            2,
            null
         ),
         `hovered$delegate`,
         false,
         2,
         null
      );
      var78 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 239145803, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(act);
      `it$ivxx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxx`;
      } else {
         val var42: PointerInputEventHandler = new PointerInputEventHandler(var45, act) {
            {
               this.$pressed$delegate = `$pressed$delegate`;
               this.$act = `$act`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                  `$this$invoke`, null, null, (new Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object>(this.$pressed$delegate, null) {
                     int label;

                     {
                        super(3, `$completionx`);
                        this.$pressed$delegate = `$pressed$delegate`;
                     }

                     public final Object invokeSuspend(Object $result) {
                        val `$this$detectTapGestures`: PressGestureScope = this.L$0 as PressGestureScope;
                        val var3: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              IslandUiKt.access$PlayButton$lambda$4(this.$pressed$delegate, true);
                              val var10001: Continuation = this as Continuation;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$detectTapGestures`);
                              this.label = 1;
                              if (`$this$detectTapGestures`.tryAwaitRelease(var10001) === var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        IslandUiKt.access$PlayButton$lambda$4(this.$pressed$delegate, false);
                        return Unit.INSTANCE;
                     }

                     public final Object invoke_d_4ec7I/* $VF was: invoke-d-4ec7I*/(PressGestureScope p1, long p2, Continuation<? super Unit> p3) {
                        val var5: Function3 = new <anonymous constructor>(this.$pressed$delegate, p3);
                        var5.L$0 = p1;
                        return var5.invokeSuspend(Unit.INSTANCE);
                     }
                  }) as Function3, <unrepresentable>::invoke$lambda$0, `$completion`, 3, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(IslandActions $act, Offset it) {
               `$act`.getToggle().invoke();
               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var42);
         var10002 = var42;
      }

      `modifier$iv` = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var78, (PointerInputEventHandler)`modifier$iv`);
      val var55: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var70: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var55, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)`modifier$iv`);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var70, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$PlayButton_u24lambda_u247`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1194122698, "C510@27694L89:IslandUi.kt#n2ylkx");
      IslandIconsKt.IslandIconView-raHPLZ4(
         if (ui.getPlaying()) IslandIcon.PAUSE else IslandIcon.PLAY,
         var47.getPlayInk-0d7_KjU(),
         Dp.constructor-impl((float)30),
         null,
         false,
         false,
         `$composer`,
         384,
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

   val var77: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var77 != null) {
      var77.updateScope(IslandUiKt::PlayButton$lambda$8);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1637731525, startOffset = 27951, endOffset = 28923)
private fun Bars(ui: IslandUiState, widthDp: Int, heightDp: Int, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-1637731525);
   ComposerKt.sourceInformation(`$composer`, "C(Bars)N(ui,widthDp,heightDp,modifier)519@28092L829,519@28045L876:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(widthDp)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(heightDp)) 256 else 128;
   }

   if ((var6 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 8) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1637731525, `$dirty`, -1, "com.auralys.desktop.island.Bars (IslandUi.kt:518)");
      }

      val var10000: Modifier = SizeKt.size-VpY3zN4(modifier, Dp.constructor-impl((float)widthDp), Dp.constructor-impl((float)heightDp));
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1901959848, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 14) == 4;
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var21: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var21 = `it$iv`;
      } else {
         var21 = IslandUiKt::Bars$lambda$0$0;
         `$composer`.updateRememberedValue(var21);
         var21 = var21;
      }

      val `$this$dp$iv`: Function1 = var21 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var10000, `$this$dp$iv`, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var19: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var19 != null) {
      var19.updateScope(IslandUiKt::Bars$lambda$1);
   }
}

private fun DrawScope.drawWave(color: Color, phase: Float, live: Boolean, playing: Boolean) {
   val w: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawWave_u2diJQMabo`.getSize-NH-jbRc() shr 32));
   val var16: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawWave_u2diJQMabo`.getSize-NH-jbRc() and 4294967295L));
   val var17: Float = var16 * (if (live) 0.3F + 0.12F * (float)Math.sin((double)(phase * 0.9F)) else (if (playing) 0.22F else 0.05F));
   val var18: Path = SkiaBackedPath_skikoKt.Path();
   val var19: Int = 22;
   var i: Int = 0;

   while (true) {
      val var20: Float = (float)i / var19;
      val var24: Float = var16 / 2.0F
         + var17
            * (float)Math.sin((double)((float) Math.PI * ((float)i / (float)var19)))
            * (float)Math.sin((double)((float)i / (float)var19 * 6.2832F * 1.6F - phase * 1.4F));
      if (i == 0) {
         var18.moveTo(w * var20, var24);
      } else {
         var18.lineTo(w * var20, var24);
      }

      if (i == var19) {
         DrawScope.drawPath-LG529CI$default(
            `$this$drawWave_u2diJQMabo`,
            var18,
            color,
            0.0F,
            (
               new Stroke(
                  2.2F * `$this$drawWave_u2diJQMabo`.getDensity(),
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
         return;
      }

      i++;
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1774293294, startOffset = 29780, endOffset = 30927)
private fun SweepLine(text: String, style: TextStyle, rtl: Boolean, progress: () -> Float, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(1774293294);
   ComposerKt.sourceInformation(`$composer`, "C(SweepLine)N(text,style,rtl,progress,modifier)560@29914L52,561@29971L954:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(style)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(rtl)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(progress)) 2048 else 1024;
   }

   if ((var7 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if ((var7 and 16) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1774293294, `$dirty`, -1, "com.auralys.desktop.island.SweepLine (IslandUi.kt:559)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -6156638, "CC(remember):IslandUi.kt#9igjgp");
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var75: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(var75);
         var10000 = var75;
      } else {
         var10000 = `$changed$iv`;
      }

      val `modifier$iv`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var73: Int = 14 and `$dirty` shr 12;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var76: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and var73 shl 3;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var76, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and var73 shr 6;
      val `$this$SweepLine_u24lambda_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1145595457, "C562@30129L15,562@29995L150,565@30335L573,563@30154L765:IslandUi.kt#n2ylkx");
      var var38: Long = IslandType.INSTANCE.getUnsung-0d7_KjU();
      var var40: Int = TextOverflow.Companion.getEllipsis-gIe3tQ8();
      var10000 = text;
      var var10001: Any = null;
      var var10002: Long = var38;
      var var10003: Any = null;
      var var10004: Long = 0L;
      var var10005: Any = null;
      var var10006: Any = null;
      var var10007: Any = null;
      var var10008: Long = 0L;
      var var10009: Any = null;
      var var10010: Any = null;
      var var10011: Long = 0L;
      var var10012: Int = var40;
      var var10013: Boolean = false;
      var var10014: Byte = 1;
      var var10015: Byte = 0;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 240143351, "CC(remember):IslandUi.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10016: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var67: Function1 = IslandUiKt::SweepLine$lambda$3$0$0;
         var10000 = text;
         var10001 = null;
         var10002 = var38;
         var10003 = null;
         var10004 = 0L;
         var10005 = null;
         var10006 = null;
         var10007 = null;
         var10008 = 0L;
         var10009 = null;
         var10010 = null;
         var10011 = 0L;
         var10012 = var40;
         var10013 = false;
         var10014 = 1;
         var10015 = 0;
         `$composer`.updateRememberedValue(var67);
         var10016 = var67;
      } else {
         var10016 = `it$ivx`;
      }

      val var69: Function1 = var10016 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         (java.lang.String)var10000,
         (Modifier)var10001,
         var10002,
         (TextAutoSize)var10003,
         var10004,
         (FontStyle)var10005,
         (FontWeight)var10006,
         (FontFamily)var10007,
         var10008,
         (TextDecoration)var10009,
         (TextAlign)var10010,
         var10011,
         var10012,
         var10013,
         var10014,
         var10015,
         var69,
         style,
         `$composer`,
         14 and `$dirty`,
         1600896 or 29360128 and `$dirty` shl 18,
         36858
      );
      var38 = IslandTheme.INSTANCE.getAccent-0d7_KjU();
      var40 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
      var10000 = Modifier.Companion as Modifier;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 240150501, "CC(remember):IslandUi.kt#9igjgp");
      val var79: Boolean = (`$dirty` and 7168) == 2048 or (`$dirty` and 896) == 256;
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!var79 && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10001 = `it$ivxx`;
      } else {
         var10001 = IslandUiKt::SweepLine$lambda$3$1$0;
         `$composer`.updateRememberedValue(var10001);
         var10001 = var10001;
      }

      val `$this$cache$iv`: Function1 = var10001 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         text,
         DrawModifierKt.drawWithContent((Modifier)var10000, `$this$cache$iv`),
         var38,
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         null,
         0L,
         var40,
         false,
         1,
         0,
         null,
         style,
         `$composer`,
         14 and `$dirty`,
         28032 or 29360128 and `$dirty` shl 18,
         102392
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

   val var86: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var86 != null) {
      var86.updateScope(IslandUiKt::SweepLine$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1016035494, startOffset = 31097, endOffset = 32735)
private fun MarqueeText(text: String, style: TextStyle, color: Color, overflowPx: Float, ui: IslandUiState, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-1016035494);
   ComposerKt.sourceInformation(`$composer`, "C(MarqueeText)N(text,style,color:c#ui.graphics.Color,overflowPx,ui,modifier):IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(style)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(color)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(overflowPx)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(ui)) 16384 else 8192;
   }

   if ((var9 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 131072 else 65536;
   }

   if (`$composer`.shouldExecute((`$dirty` and 74899) != 74898, `$dirty` and 1)) {
      if ((var9 and 32) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1016035494, `$dirty`, -1, "com.auralys.desktop.island.MarqueeText (IslandUi.kt:580)");
      }

      if (!(overflowPx <= 1.0F) && ui.getPerf() < 2) {
         `$composer`.startReplaceGroup(-2078504760);
         ComposerKt.sourceInformation(`$composer`, "587@31520L55,588@31609L799,584@31431L1296");
         var var10000: Modifier = ClipKt.clipToBounds(modifier);
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1452519951, "CC(remember):IslandUi.kt#9igjgp");
         var `$changed$iv`: Any = `$composer`.rememberedValue();
         var var69: Any;
         if (`$changed$iv` === Composer.Companion.getEmpty()) {
            var69 = IslandUiKt::MarqueeText_FU0evQE$lambda$0$0;
            `$composer`.updateRememberedValue(var69);
            var69 = var69;
         } else {
            var69 = `$changed$iv`;
         }

         var var52: Function1 = var69 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var10000 = GraphicsLayerModifierKt.graphicsLayer(var10000, var52);
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1452516359, "CC(remember):IslandUi.kt#9igjgp");
         val var55: Boolean = (`$dirty` and '\ue000') == 16384;
         `$changed$iv` = `$composer`.rememberedValue();
         if (!var55 && `$changed$iv` != Composer.Companion.getEmpty()) {
            var69 = `$changed$iv`;
         } else {
            var69 = IslandUiKt::MarqueeText_FU0evQE$lambda$1$0;
            `$composer`.updateRememberedValue(var69);
            var69 = var69;
         }

         var52 = var69 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var54: Modifier = DrawModifierKt.drawWithContent(var10000, var52);
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val var64: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$iv`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var54);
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
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var64, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 0 shr 6;
         val `$this$MarqueeText_FU0evQE_u24lambda_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 10820120, "C605@32659L43,603@32434L283:IslandUi.kt#n2ylkx");
         val var39: Int = TextOverflow.Companion.getVisible-gIe3tQ8();
         var10000 = SizeKt.wrapContentWidth(Modifier.Companion as Modifier, Alignment.Companion.getStart(), true);
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1108022661, "CC(remember):IslandUi.kt#9igjgp");
         val `invalid$ivx`: Boolean = (`$dirty` and '\ue000') == 16384 or (`$dirty` and 7168) == 2048;
         val `it$ivx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var69 = `it$ivx`;
         } else {
            var69 = IslandUiKt::MarqueeText_FU0evQE$lambda$2$0$0;
            `$composer`.updateRememberedValue(var69);
            var69 = var69;
         }

         val var48: Function1 = var69 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         TextKt.Text-Nvy7gAk(
            text,
            GraphicsLayerModifierKt.graphicsLayer(var10000, var48),
            color,
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            null,
            0L,
            var39,
            false,
            1,
            0,
            null,
            style,
            `$composer`,
            14 and `$dirty` or 896 and `$dirty`,
            28032 or 29360128 and `$dirty` shl 18,
            102392
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-2078679383);
         ComposerKt.sourceInformation(`$composer`, "582@31282L127");
         TextKt.Text-Nvy7gAk(
            text,
            modifier,
            color,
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
            style,
            `$composer`,
            14 and `$dirty` or 112 and `$dirty` shr 12 or 896 and `$dirty`,
            28032 or 29360128 and `$dirty` shl 18,
            102392
         );
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var68: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var68 != null) {
      var68.updateScope(IslandUiKt::MarqueeText_FU0evQE$lambda$3);
   }
}

private fun timeOf(ms: Long): String {
   val s: Long = RangesKt.coerceAtLeast(ms / (long)1000, 0L);
   val var5: Array<Any> = new Object[]{s / (long)60, s % (long)60};
   val var10000: java.lang.String = java.lang.String.format("%d:%02d", Arrays.copyOf(var5, var5.length));
   return var10000;
}

private fun remainingOf(pos: Long, dur: Long): String {
   return if (dur <= 0L) "-:--" else "-${timeOf(RangesKt.coerceAtLeast(dur - pos, 0L))}";
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1073901346, startOffset = 33010, endOffset = 36484)
private fun ProgressRow(ui: IslandUiState, act: IslandActions, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(1073901346);
   ComposerKt.sourceInformation(
      `$composer`, "C(ProgressRow)N(ui,act,modifier)620@33115L39,621@33181L25,622@33211L24,623@33252L97,625@33478L3004:IslandUi.kt#n2ylkx"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(act)) 32 else 16;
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
         ComposerKt.traceEventStart(1073901346, `$dirty`, -1, "com.auralys.desktop.island.ProgressRow (IslandUi.kt:619)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 1227045865, "CC(remember):IslandUi.kt#9igjgp");
      var `modifier$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`modifier$iv` === Composer.Companion.getEmpty()) {
         val var89: Any = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var89);
         var10000 = var89;
      } else {
         var10000 = `modifier$iv`;
      }

      val `hovered$delegate`: MutableInteractionSource = var10000 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var83: State = HoverInteractionKt.collectIsHoveredAsState(`hovered$delegate` as InteractionSource, `$composer`, 6);
      HoverCount(act, ProgressRow$lambda$1(var83), `$composer`, 14 and `$dirty` shr 3);
      val thumb: State = AnimateAsStateKt.animateFloatAsState(
         if (!ProgressRow$lambda$1(var83) && !(ui.getSeekPreview() >= 0.0F)) 0.0F else 1.0F,
         AnimationSpecKt.tween$default(120, 0, null, 6, null) as AnimationSpec,
         0.0F,
         "thumb",
         null,
         `$composer`,
         3120,
         20
      );
      val var84: Long = if (ui.getSeekPreview() >= 0.0F && ui.getDurationMs() > 0L)
         (long)(ui.getSeekPreview() * (float)ui.getDurationMs())
         else
         ui.getPositionMs();
      `modifier$iv` = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), Dp.constructor-impl((float)20));
      val var90: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var90, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)`modifier$iv`);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$ProgressRow_u24lambda_u242`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -476782516, "C626@33579L117,632@33863L936,627@33705L2598,673@36312L164:IslandUi.kt#n2ylkx");
      TextKt.Text-Nvy7gAk(
         timeOf(var84),
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)38)),
         IslandType.INSTANCE.getDim-0d7_KjU(),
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
         IslandType.INSTANCE.getSmall(),
         `$composer`,
         48,
         12607488,
         114680
      );
      var10000 = HoverableKt.hoverable$default(
         SizeKt.fillMaxHeight$default(
            RowScope.weight$default(`$this$ProgressRow_u24lambda_u242`, Modifier.Companion as Modifier, 1.0F, false, 2, null), 0.0F, 1, null
         ),
         `hovered$delegate`,
         false,
         2,
         null
      );
      var var10001: Unit = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 261721710, "CC(remember):IslandUi.kt#9igjgp");
      val `propagateMinConstraints$iv`: Boolean = (`$dirty` and 14) == 4 or `$composer`.changedInstance(act);
      val `$changed$ivx`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`propagateMinConstraints$iv` && `$changed$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `$changed$ivx`;
      } else {
         val var51: PointerInputEventHandler = new PointerInputEventHandler(ui, act) {
            {
               this.$ui = `$ui`;
               this.$act = `$act`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = ForEachGestureKt.awaitEachGesture(
                  `$this$invoke`,
                  (
                     new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(this.$ui, this.$act, null) {
                        Object L$1;
                        float F$0;
                        int label;

                        {
                           super(2, `$completionx`);
                           this.$ui = `$ui`;
                           this.$act = `$act`;
                        }

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        public final Object invokeSuspend(Object $result) {
                           var f: Float;
                           label41: {
                              var `$this$awaitEachGesture`: AwaitPointerEventScope;
                              var down: PointerInputChange;
                              var var15: Any;
                              var var10000x: Any;
                              label38: {
                                 `$this$awaitEachGesture` = this.L$0 as AwaitPointerEventScope;
                                 var15 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure(`$result`);
                                       val var10003: Continuation = this as Continuation;
                                       this.L$0 = `$this$awaitEachGesture`;
                                       this.label = 1;
                                       var10000x = TapGestureDetectorKt.awaitFirstDown$default(`$this$awaitEachGesture`, false, null, var10003, 2, null);
                                       if (var10000x === var15) {
                                          return var15;
                                       }
                                       break;
                                    case 1:
                                       ResultKt.throwOnFailure(`$result`);
                                       var10000x = `$result`;
                                       break;
                                    case 2:
                                       f = this.F$0;
                                       down = this.L$1 as PointerInputChange;
                                       ResultKt.throwOnFailure(`$result`);
                                       var10000x = (PointerInputChange)`$result`;
                                       break label38;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 down = var10000x as PointerInputChange;
                                 f = RangesKt.coerceIn(
                                    java.lang.Float.intBitsToFloat((int)((var10000x as PointerInputChange).getPosition-F1C5BW0() shr 32))
                                       / (float)((int)(`$this$awaitEachGesture`.getSize-YbymL2g() shr 32)),
                                    0.0F,
                                    1.0F
                                 );
                                 this.$ui.setSeekPreview(f);
                                 down.consume();
                                 val var10002: Continuation = this as Continuation;
                                 this.L$0 = `$this$awaitEachGesture`;
                                 this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                                 this.F$0 = f;
                                 this.label = 2;
                                 var10000x = (PointerInputChange)AwaitPointerEventScope.awaitPointerEvent$default(
                                    `$this$awaitEachGesture`, null, var10002, 1, null
                                 );
                                 if (var10000x === var15) {
                                    return var15;
                                 }
                              }

                              do {
                                 var10000x = CollectionsKt.firstOrNull((var10000x as PointerEvent).getChanges()) as PointerInputChange;
                                 if (var10000x == null) {
                                    break label41;
                                 }

                                 f = RangesKt.coerceIn(
                                    java.lang.Float.intBitsToFloat((int)(var10000x.getPosition-F1C5BW0() shr 32))
                                       / (float)((int)(`$this$awaitEachGesture`.getSize-YbymL2g() shr 32)),
                                    0.0F,
                                    1.0F
                                 );
                                 this.$ui.setSeekPreview(f);
                                 var10000x.consume();
                                 if (!var10000x.getPressed()) {
                                    break label41;
                                 }

                                 val var29: Continuation = this as Continuation;
                                 this.L$0 = `$this$awaitEachGesture`;
                                 this.L$1 = SpillingKt.nullOutSpilledVariable(down);
                                 this.F$0 = f;
                                 this.label = 2;
                                 var10000x = (PointerInputChange)AwaitPointerEventScope.awaitPointerEvent$default(
                                    `$this$awaitEachGesture`, null, var29, 1, null
                                 );
                              } while (var10000x != var15);

                              return var15;
                           }

                           this.$act.getSeekFraction().invoke(Boxing.boxFloat(f));
                           this.$ui.setSeekPreview(-1.0F);
                           return Unit.INSTANCE;
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                           val var3: Function2 = new <anonymous constructor>(this.$ui, this.$act, `$completionx`);
                           var3.L$0 = value;
                           return var3 as Continuation<Unit>;
                        }

                        public final Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                           return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                        }
                     }
                  ) as Function2,
                  `$completion`
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var51);
         var10002 = var51;
      }

      val var91: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var92: Modifier = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var10001, var91);
      val var94: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var94, false);
      val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var92);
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

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$ProgressRow_u24lambda_u242_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -7696244, "C653@34920L1373,653@34874L1419:IslandUi.kt#n2ylkx");
      var10000 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)14));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1108131817, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 14) == 4 or `$composer`.changed(thumb);
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10001 = (Unit)`it$ivxx`;
      } else {
         val var115: Function1 = IslandUiKt::ProgressRow$lambda$2$1$0$0;
         `$composer`.updateRememberedValue(var115);
         var10001 = var115;
      }

      val var107: Function1 = var10001 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var10000, var107, `$composer`, 6);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         remainingOf(var84, ui.getDurationMs()),
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)42)),
         IslandType.INSTANCE.getDim-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()),
         0L,
         0,
         false,
         1,
         0,
         null,
         IslandType.INSTANCE.getSmall(),
         `$composer`,
         48,
         12607488,
         113656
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

   val var114: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var114 != null) {
      var114.updateScope(IslandUiKt::ProgressRow$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 983305017, startOffset = 36506, endOffset = 37725)
private fun ControlsRow(ui: IslandUiState, act: IslandActions, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(983305017);
   ComposerKt.sourceInformation(`$composer`, "C(ControlsRow)N(ui,act,modifier)680@36619L1104:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(act)) 32 else 16;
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
         ComposerKt.traceEventStart(983305017, `$dirty`, -1, "com.auralys.desktop.island.ControlsRow (IslandUi.kt:678)");
      }

      val cfg: IslandConfig = ui.getCfg();
      val var46: Modifier = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, null), Dp.constructor-impl((float)46));
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var46);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$ControlsRow_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         2102453356,
         "C689@37118L27,690@37169L18,690@37154L106,691@37269L28,692@37306L19,693@37334L28,694@37386L14,694@37371L89,695@37469L27,696@37520L22,696@37583L134,696@37505L212:IslandUi.kt#n2ylkx"
      );
      if (!cfg.getShowHeart()) {
         `$composer`.startReplaceGroup(2102655537);
         ComposerKt.sourceInformation(`$composer`, "687@37071L28");
         SpacerKt.Spacer(SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)40)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(2102450968);
         ComposerKt.sourceInformation(`$composer`, "683@36875L20,683@36897L144,683@36860L181");
         var var74: IslandActions = act;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -902009583, "CC(remember):IslandUi.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(act);
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var82: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var82 = `it$iv`;
         } else {
            var82 = IslandUiKt::ControlsRow$lambda$0$0$0;
            var74 = act;
            `$composer`.updateRememberedValue(var82);
            var82 = var82;
         }

         val `$this$dp$iv`: Function0 = var82 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         HitButton(
            var74,
            `$this$dp$iv`,
            null,
            0,
            false,
            ComposableLambdaKt.rememberComposableLambda(-1448180275, true, IslandUiKt::ControlsRow$lambda$0$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
            `$composer`,
            196608 or 14 and `$dirty` shr 3,
            28
         );
         `$composer`.endReplaceGroup();
      }

      SpacerKt.Spacer(RowScope.weight$default(`$this$ControlsRow_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), `$composer`, 0);
      var var76: IslandActions = act;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -902000177, "CC(remember):IslandUi.kt#9igjgp");
      var var50: Boolean = `$composer`.changedInstance(act);
      var var56: Any = `$composer`.rememberedValue();
      var var84: Any;
      if (!var50 && var56 != Composer.Companion.getEmpty()) {
         var84 = var56;
      } else {
         var84 = IslandUiKt::ControlsRow$lambda$0$2$0;
         var76 = act;
         `$composer`.updateRememberedValue(var84);
         var84 = var84;
      }

      var var69: Function0 = var84 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      HitButton(
         var76,
         var69,
         null,
         0,
         false,
         ComposableSingletons$IslandUiKt.INSTANCE.getLambda$1815118450$AuralysDesktop_app(),
         `$composer`,
         196608 or 14 and `$dirty` shr 3,
         28
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)4)), `$composer`, 6);
      PlayButton(ui, act, `$composer`, 14 and `$dirty` or 112 and `$dirty`);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)4)), `$composer`, 6);
      var76 = act;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -901993237, "CC(remember):IslandUi.kt#9igjgp");
      var50 = `$composer`.changedInstance(act);
      var56 = `$composer`.rememberedValue();
      if (!var50 && var56 != Composer.Companion.getEmpty()) {
         var84 = var56;
      } else {
         var84 = IslandUiKt::ControlsRow$lambda$0$3$0;
         var76 = act;
         `$composer`.updateRememberedValue(var84);
         var84 = var84;
      }

      var69 = var84 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      HitButton(
         var76,
         var69,
         null,
         0,
         false,
         ComposableSingletons$IslandUiKt.INSTANCE.getLambda$-2145502295$AuralysDesktop_app(),
         `$composer`,
         196608 or 14 and `$dirty` shr 3,
         28
      );
      SpacerKt.Spacer(RowScope.weight$default(`$this$ControlsRow_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), `$composer`, 0);
      var76 = act;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -901988941, "CC(remember):IslandUi.kt#9igjgp");
      var50 = `$composer`.changedInstance(act);
      var56 = `$composer`.rememberedValue();
      if (!var50 && var56 != Composer.Companion.getEmpty()) {
         var84 = var56;
      } else {
         var84 = IslandUiKt::ControlsRow$lambda$0$4$0;
         var76 = act;
         `$composer`.updateRememberedValue(var84);
         var84 = var84;
      }

      var69 = var84 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      HitButton(
         var76,
         var69,
         null,
         0,
         ui.getPage() === IslandPage.LYRICS,
         ComposableLambdaKt.rememberComposableLambda(1446869162, true, IslandUiKt::ControlsRow$lambda$0$5, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         196608 or 14 and `$dirty` shr 3,
         12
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

   val var81: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var81 != null) {
      var81.updateScope(IslandUiKt::ControlsRow$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 524549851, startOffset = 37747, endOffset = 38243)
private fun Dots(page: IslandPage, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(524549851);
   ComposerKt.sourceInformation(`$composer`, "C(Dots)N(page,modifier)706@37896L345:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(page.ordinal())) 4 else 2);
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
         ComposerKt.traceEventStart(524549851, `$dirty`, -1, "com.auralys.desktop.island.Dots (IslandUi.kt:703)");
      }

      val accent: Long = IslandTheme.INSTANCE.getAccent-0d7_KjU();
      val off: Long = Color.copy-wmQWz5c$default(IslandType.INSTANCE.getInk-0d7_KjU(), 0.3F, 0.0F, 0.0F, 0.0F, 14, null);
      val var44: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)4)) as Horizontal;
      val var45: Vertical = Alignment.Companion.getCenterVertically();
      val `$changed$iv`: Int = 432 or 14 and `$dirty` shr 3;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var44, var45, `$composer`, 14 and `$changed$iv` shr 3 or 112 and `$changed$iv` shr 3);
      val `$changed$iv$iv`: Int = 112 and `$changed$iv` shl 3;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and `$changed$iv` shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$Dots_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2143967533, "C:IslandUi.kt#n2ylkx");
      `$composer`.startReplaceGroup(-900671082);
      ComposerKt.sourceInformation(`$composer`, "*709@38095L130");

      for (IslandPage p : IslandPage.getEntries()) {
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  SizeKt.width-3ABfNKs(
                     SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)4)),
                     if (p === page) Dp.constructor-impl((float)14) else Dp.constructor-impl((float)4)
                  ),
                  RoundedCornerShapeKt.getCircleShape() as Shape
               ),
               if (p === page) Color.copy-wmQWz5c$default(accent, 0.9F, 0.0F, 0.0F, 0.0F, 14, null) else off,
               null,
               2,
               null
            ),
            `$composerx`,
            0
         );
      }

      `$composerx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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

   val var51: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var51 != null) {
      var51.updateScope(IslandUiKt::Dots$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -682556474, startOffset = 38402, endOffset = 39076)
private fun CompactContent(ui: IslandUiState) {
   `$composer` = `$composer`.startRestartGroup(-682556474);
   ComposerKt.sourceInformation(`$composer`, "C(CompactContent)N(ui)720@38467L607:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-682556474, `$dirty`, -1, "com.auralys.desktop.island.CompactContent (IslandUi.kt:718)");
      }

      val cfg: IslandConfig = ui.getCfg();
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
      val `$this$CompactContent_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1774277540, "C:IslandUi.kt#n2ylkx");
      if (cfg.getShowCover()) {
         `$composer`.startReplaceGroup(-219859779);
         ComposerKt.sourceInformation(`$composer`, "721@38524L81");
         CoverArt(
            ui,
            22,
            11,
            PaddingKt.padding-qDBjuR0$default(
               `$this$CompactContent_u24lambda_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getCenterStart()),
               Dp.constructor-impl((float)6),
               0.0F,
               0.0F,
               0.0F,
               14,
               null
            ),
            `$composer`,
            432 or 14 and `$dirty`,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1774359286);
         `$composer`.endReplaceGroup();
      }

      if (cfg.getShowBars()) {
         `$composer`.startReplaceGroup(1774391278);
         ComposerKt.sourceInformation(`$composer`, "723@38646L144");
         Bars(
            ui,
            18,
            12,
            PaddingKt.padding-qDBjuR0$default(
               `$this$CompactContent_u24lambda_u240`.align(
                  Modifier.Companion as Modifier, if (cfg.getShowCover()) Alignment.Companion.getCenterEnd() else Alignment.Companion.getCenter()
               ),
               0.0F,
               0.0F,
               if (cfg.getShowCover()) Dp.constructor-impl((float)16) else Dp.constructor-impl((float)0),
               0.0F,
               11,
               null
            ),
            `$composer`,
            432 or 14 and `$dirty`,
            0
         );
         `$composer`.endReplaceGroup();
      } else if (!cfg.getShowCover()) {
         `$composer`.startReplaceGroup(1774586020);
         ComposerKt.sourceInformation(`$composer`, "726@38923L135");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  SizeKt.size-3ABfNKs(
                     `$this$CompactContent_u24lambda_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getCenter()),
                     Dp.constructor-impl((float)7)
                  ),
                  RoundedCornerShapeKt.getCircleShape() as Shape
               ),
               if (ui.getPlaying()) IslandTheme.INSTANCE.getAccent-0d7_KjU() else IslandType.INSTANCE.getFaint-0d7_KjU(),
               null,
               2,
               null
            ),
            `$composer`,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1774818582);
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

   val var42: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var42 != null) {
      var42.updateScope(IslandUiKt::CompactContent$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -304070386, startOffset = 39243, endOffset = 40752)
private fun LineContent(ui: IslandUiState, shapeW: State<Float>) {
   `$composer` = `$composer`.startRestartGroup(-304070386);
   ComposerKt.sourceInformation(`$composer`, "C(LineContent)N(ui,shapeW)738@39396L267,735@39327L1423:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(shapeW)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-304070386, `$dirty`, -1, "com.auralys.desktop.island.LineContent (IslandUi.kt:733)");
      }

      val cfg: IslandConfig = ui.getCfg();
      val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -153859655, "CC(remember):IslandUi.kt#9igjgp");
      val `propagateMinConstraints$iv`: Boolean = (`$dirty` and 112) == 32;
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var125: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var125 = `$changed$iv`;
      } else {
         var125 = IslandUiKt::LineContent$lambda$0$0;
         `$composer`.updateRememberedValue(var125);
         var125 = var125;
      }

      val `modifier$iv`: Function3 = var125 as Function3;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var106: Modifier = LayoutModifierKt.layout(var10000, `modifier$iv`);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var110: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var106);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var110, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$LineContent_u24lambda_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1737989385, "C745@39812L932:IslandUi.kt#n2ylkx");
      val var114: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         if (cfg.getShowCover()) Dp.constructor-impl((float)6) else Dp.constructor-impl((float)29),
         0.0F,
         if (cfg.getShowCover()) Dp.constructor-impl((float)18) else Dp.constructor-impl((float)29),
         0.0F,
         10,
         null
      );
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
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

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$LineContent_u24lambda_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1515229086, "C750@40127L607:IslandUi.kt#n2ylkx");
      if (cfg.getShowCover()) {
         `$composer`.startReplaceGroup(1515228124);
         ComposerKt.sourceInformation(`$composer`, "747@40034L20,748@40071L29");
         CoverArt(ui, 24, 12, null, `$composer`, 432 or 14 and `$dirty`, 8);
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1515322302);
         `$composer`.endReplaceGroup();
      }

      val var119: Modifier = SizeKt.fillMaxHeight$default(
         RowScope.weight$default(`$this$LineContent_u24lambda_u241_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), 0.0F, 1, null
      );
      val var120: Alignment = Alignment.Companion.getCenterStart();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var120, false);
      val `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var119);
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

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$LineContent_u24lambda_u241_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2093760519, "C754@40648L46,754@40590L130:IslandUi.kt#n2ylkx");
      val synced: Boolean = cfg.getShowLyric() && ui.getLineKey() >= 0 && !ui.getForceTitle() && ui.getCurLine().length() > 0;
      val shown: java.lang.String = if (synced) ui.getCurLine() else islandTitleLine(ui.getTitle(), ui.getArtist(), cfg.getShowArtist());
      var var123: java.lang.String = shown;
      var125 = IslandType.INSTANCE.getCapsule();
      val var10002: Boolean = ui.getCurRtl() && synced;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -67527668, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(synced) or (`$dirty` and 14) == 4;
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var128: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var128 = `it$ivx`;
      } else {
         val var101: Function0 = IslandUiKt::LineContent$lambda$1$0$0$0$0;
         var123 = shown;
         `$composer`.updateRememberedValue(var101);
         var128 = var101;
      }

      val var103: Function0 = var128 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SweepLine(var123, (TextStyle)var125, var10002, var103, SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$composer`, 24624, 0);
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
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var124: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var124 != null) {
      var124.updateScope(IslandUiKt::LineContent$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1634682516, startOffset = 40774, endOffset = 42774)
private fun MusicContent(ui: IslandUiState, act: IslandActions) {
   `$composer` = `$composer`.startRestartGroup(-1634682516);
   ComposerKt.sourceInformation(`$composer`, "C(MusicContent)N(ui,act)763@40857L1915:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(act)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1634682516, `$dirty`, -1, "com.auralys.desktop.island.MusicContent (IslandUi.kt:761)");
      }

      val cfg: IslandConfig = ui.getCfg();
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
      val `$this$MusicContent_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -24667764, "C765@41001L1533,792@42750L16:IslandUi.kt#n2ylkx");
      val var133: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)16),
         if (cfg.getShowProgress()) Dp.constructor-impl((float)16) else Dp.constructor-impl((float)22),
         Dp.constructor-impl((float)16),
         0.0F,
         8,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var133);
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

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$MusicContent_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1226759961, "C766@41128L1037,787@42379L20:IslandUi.kt#n2ylkx");
      val var148: Modifier = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)64));
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var148);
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

      val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 390 shr 6;
      val `$this$MusicContent_u24lambda_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 982016037, "C771@41388L763:IslandUi.kt#n2ylkx");
      if (cfg.getShowCover()) {
         `$composer`.startReplaceGroup(982010115);
         ComposerKt.sourceInformation(`$composer`, "768@41278L25,769@41324L29");
         HitCover(ui, act, 64, 14, `$composer`, 3456 or 14 and `$dirty` or 112 and `$dirty`);
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(982120630);
         `$composer`.endReplaceGroup();
      }

      val var157: Modifier = PaddingKt.padding-qDBjuR0$default(
         RowScope.weight$default(`$this$MusicContent_u24lambda_u240_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         0.0F,
         0.0F,
         Dp.constructor-impl((float)28),
         0.0F,
         11,
         null
      );
      val var159: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.getCenter() as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var159, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      val `$changed$iv$ivxxx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var157);
      val `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxxx`: Int = 6 or 896 and `$changed$iv$ivxxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$MusicContent_u24lambda_u240_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2041571913, "C772@41501L131:IslandUi.kt#n2ylkx");
      val `$this$dp$iv`: java.lang.CharSequence = ui.getTitle();
      MarqueeText-FU0evQE(
         (if (`$this$dp$iv`.length() == 0) "Auralys" else `$this$dp$iv`) as java.lang.String,
         IslandType.INSTANCE.getTitle(),
         IslandType.INSTANCE.getInk-0d7_KjU(),
         ui.getTitleOverflowMusicPx(),
         ui,
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         `$composer`,
         196656 or '\ue000' and `$dirty` shl 12,
         0
      );
      if (cfg.getShowArtist()) {
         `$composer`.startReplaceGroup(2041753386);
         ComposerKt.sourceInformation(`$composer`, "774@41699L150");
         TextKt.Text-Nvy7gAk(
            ui.getArtist(),
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            IslandType.INSTANCE.getDim-0d7_KjU(),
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
            IslandType.INSTANCE.getArtist(),
            `$composer`,
            48,
            12607872,
            110584
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(2041919360);
         `$composer`.endReplaceGroup();
      }

      if (cfg.getShowLyric() && ui.getHasLines() && !StringsKt.isBlank(ui.getCurLine())) {
         `$composer`.startReplaceGroup(2042006284);
         ComposerKt.sourceInformation(`$composer`, "777@42029L36,777@41979L132");
         val var170: java.lang.String = ui.getCurLine();
         val var10001: TextStyle = IslandType.INSTANCE.getMini();
         val var10002: Boolean = ui.getCurRtl();
         ComposerKt.sourceInformationMarkerStart(`$composer`, -349768538, "CC(remember):IslandUi.kt#9igjgp");
         val `invalid$iv`: Boolean = (`$dirty` and 14) == 4;
         val var165: Any = `$composer`.rememberedValue();
         val var10003: Any;
         if (!`invalid$iv` && var165 != Composer.Companion.getEmpty()) {
            var10003 = var165;
         } else {
            val var130: Function0 = IslandUiKt::MusicContent$lambda$0$0$0$0$1$0;
            `$composer`.updateRememberedValue(var130);
            var10003 = var130;
         }

         val var161: Function0 = var10003 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SweepLine(
            var170,
            var10001,
            var10002,
            var161,
            PaddingKt.padding-qDBjuR0$default(
               SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, Dp.constructor-impl((float)3), 0.0F, 0.0F, 13, null
            ),
            `$composer`,
            24624,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(2042179264);
         `$composer`.endReplaceGroup();
      }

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
      if (cfg.getShowProgress()) {
         `$composer`.startReplaceGroup(-1225736776);
         ComposerKt.sourceInformation(`$composer`, "782@42218L29,783@42264L20");
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
         ProgressRow(ui, act, null, `$composer`, 14 and `$dirty` or 112 and `$dirty`, 4);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1225634724);
         ComposerKt.sourceInformation(`$composer`, "785@42322L30");
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      }

      ControlsRow(ui, act, null, `$composer`, 14 and `$dirty` or 112 and `$dirty`, 4);
      if (cfg.getShowDots() && ui.getHasLines()) {
         `$composer`.startReplaceGroup(-2117742057);
         ComposerKt.sourceInformation(`$composer`, "788@42445L79");
         Dots(
            ui.getPage(),
            PaddingKt.padding-qDBjuR0$default(
               `$this$MusicContent_u24lambda_u240_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getCenterHorizontally()),
               0.0F,
               Dp.constructor-impl((float)7),
               0.0F,
               0.0F,
               13,
               null
            ),
            `$composer`,
            0,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1225418406);
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ui.getPlaying() && cfg.getShowBars()) {
         `$composer`.startReplaceGroup(1523276230);
         ComposerKt.sourceInformation(`$composer`, "791@42657L84");
         Bars(
            ui,
            16,
            12,
            PaddingKt.padding-qDBjuR0$default(
               `$this$MusicContent_u24lambda_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getTopEnd()),
               0.0F,
               Dp.constructor-impl((float)19),
               Dp.constructor-impl((float)20),
               0.0F,
               9,
               null
            ),
            `$composer`,
            432 or 14 and `$dirty`,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-22996400);
         `$composer`.endReplaceGroup();
      }

      InlineVolume(ui, `$composer`, 14 and `$dirty`);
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

   val var174: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var174 != null) {
      var174.updateScope(IslandUiKt::MusicContent$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1992168938, startOffset = 42796, endOffset = 43288)
private fun HitCover(ui: IslandUiState, act: IslandActions, size: Int, radius: Int) {
   `$composer` = `$composer`.startRestartGroup(-1992168938);
   ComposerKt.sourceInformation(
      `$composer`, "C(HitCover)N(ui,act,size,radius)798@42891L39,799@42957L25,800@42987L24,801@43066L48,801@43016L270:IslandUi.kt#n2ylkx"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(act)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(radius)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1992168938, `$dirty`, -1, "com.auralys.desktop.island.HitCover (IslandUi.kt:797)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 1081067677, "CC(remember):IslandUi.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val var51: Any = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var51);
         var10000 = var51;
      } else {
         var10000 = `$composer$iv`;
      }

      val `hovered$delegate`: MutableInteractionSource = var10000 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var43: State = HoverInteractionKt.collectIsHoveredAsState(`hovered$delegate` as InteractionSource, `$composer`, 6);
      HoverCount(act, HitCover$lambda$1(var43), `$composer`, 14 and `$dirty` shr 3);
      var10000 = HoverableKt.hoverable$default(Modifier.Companion as Modifier, `hovered$delegate`, false, 2, null);
      val var10001: Unit = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1081073286, "CC(remember):IslandUi.kt#9igjgp");
      val var46: Boolean = `$composer`.changedInstance(act);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var46 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var41: PointerInputEventHandler = new PointerInputEventHandler(act) {
            {
               this.$act = `$act`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                  `$this$invoke`, null, null, null, <unrepresentable>::invoke$lambda$0, `$completion`, 7, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(IslandActions $act, Offset it) {
               `$act`.getOpenApp().invoke();
               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var41);
         var10002 = var41;
      }

      val `modifier$iv`: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var44: Modifier = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var10001, `modifier$iv`);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var54: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var44);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var54, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$HitCover_u24lambda_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1238686259, "C802@43126L26:IslandUi.kt#n2ylkx");
      CoverArt(ui, size, radius, null, `$composer`, 14 and `$dirty` or 112 and `$dirty` shr 3 or 896 and `$dirty` shr 3, 8);
      if (HitCover$lambda$1(var43)) {
         `$composer`.startReplaceGroup(-732692794);
         ComposerKt.sourceInformation(`$composer`, "803@43174L106");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)size)), coverShapeOf(ui.getCfg(), radius)),
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null),
               null,
               2,
               null
            ),
            `$composer`,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1238538266);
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

   val var57: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var57 != null) {
      var57.updateScope(IslandUiKt::HitCover$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1858690985, startOffset = 43310, endOffset = 45141)
private fun LyricsContent(ui: IslandUiState, act: IslandActions) {
   `$composer` = `$composer`.startRestartGroup(-1858690985);
   ComposerKt.sourceInformation(`$composer`, "C(LyricsContent)N(ui,act)810@43394L1745:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(act)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1858690985, `$dirty`, -1, "com.auralys.desktop.island.LyricsContent (IslandUi.kt:808)");
      }

      val cfg: IslandConfig = ui.getCfg();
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
      val `$this$LyricsContent_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1787495693, "C811@43432L1676,838@45117L16:IslandUi.kt#n2ylkx");
      val `modifier$ivx`: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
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

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 6 shr 6;
      val `$this$LyricsContent_u24lambda_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1523519134, "C812@43474L1222,833@44709L101,834@44823L275:IslandUi.kt#n2ylkx");
      var var165: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)288)), 0.0F, 1, null),
         Dp.constructor-impl((float)16),
         if (cfg.getShowProgress()) Dp.constructor-impl((float)24) else Dp.constructor-impl((float)34),
         Dp.constructor-impl((float)14),
         0.0F,
         8,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      var `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var165);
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

      var `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      var `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$LyricsContent_u24lambda_u240_u240_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1082358425, "C813@43621L799,831@44662L20:IslandUi.kt#n2ylkx");
      val var196: Modifier = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)56));
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivxxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$ivxxx`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var196);
      val `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxxx`: Int = 6 or 896 and `$changed$iv$ivxxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxxxx`: Int = 6 or 112 and 390 shr 6;
      val `$this$LyricsContent_u24lambda_u240_u240_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1373278284, "C818@43901L501:IslandUi.kt#n2ylkx");
      if (cfg.getShowCover()) {
         `$composer`.startReplaceGroup(-1373276208);
         ComposerKt.sourceInformation(`$composer`, "815@43779L25,816@43829L29");
         HitCover(ui, act, 56, 13, `$composer`, 3456 or 14 and `$dirty` or 112 and `$dirty`);
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1373154161);
         `$composer`.endReplaceGroup();
      }

      val var204: Modifier = RowScope.weight$default(`$this$LyricsContent_u24lambda_u240_u240_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      val var205: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.getCenter() as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivxxxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         var205, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3
      );
      val `$changed$iv$ivxxxx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxxxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var204);
      val `factory$iv$iv$ivxxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxxxx`: Int = 6 or 896 and `$changed$iv$ivxxxx` shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(`factory$iv$iv$ivxxxx`);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivxxxx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `measurePolicy$ivxxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `localMap$iv$ivxxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `compositeKeyHash$iv$ivxxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxxx`, `materialized$iv$ivxxxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxxx`: Int = 14 and `$changed$iv$iv$ivxxxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxxxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$LyricsContent_u24lambda_u240_u240_u240_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1285946023, "C819@43997L132:IslandUi.kt#n2ylkx");
      val var146: java.lang.CharSequence = ui.getTitle();
      MarqueeText-FU0evQE(
         (if (var146.length() == 0) "Auralys" else var146) as java.lang.String,
         IslandType.INSTANCE.getTitle(),
         IslandType.INSTANCE.getInk-0d7_KjU(),
         ui.getTitleOverflowLyricsPx(),
         ui,
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         `$composer`,
         196656 or '\ue000' and `$dirty` shl 12,
         0
      );
      if (cfg.getShowArtist()) {
         `$composer`.startReplaceGroup(1286144143);
         ComposerKt.sourceInformation(`$composer`, "821@44204L150");
         TextKt.Text-Nvy7gAk(
            ui.getArtist(),
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            IslandType.INSTANCE.getDim-0d7_KjU(),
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
            IslandType.INSTANCE.getArtist(),
            `$composer`,
            48,
            12607872,
            110584
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1286314085);
         `$composer`.endReplaceGroup();
      }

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
      if (cfg.getShowProgress()) {
         `$composer`.startReplaceGroup(-1081556611);
         ComposerKt.sourceInformation(`$composer`, "826@44481L29,827@44531L20");
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
         ProgressRow(ui, act, null, `$composer`, 14 and `$dirty` or 112 and `$dirty`, 4);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1081442779);
         ComposerKt.sourceInformation(`$composer`, "829@44597L30");
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)22)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      }

      ControlsRow(ui, act, null, `$composer`, 14 and `$dirty` or 112 and `$dirty`, 4);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      BoxKt.Box(
         BackgroundKt.background-bw27NRU$default(
            PaddingKt.padding-VpY3zN4$default(
               SizeKt.width-3ABfNKs(SizeKt.fillMaxHeight$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)1)),
               0.0F,
               Dp.constructor-impl((float)30),
               1,
               null
            ),
            IslandTheme.INSTANCE.getP().getDivider-0d7_KjU(),
            null,
            2,
            null
         ),
         `$composer`,
         0
      );
      var165 = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxHeight$default(
            RowScope.weight$default(`$this$LyricsContent_u24lambda_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), 0.0F, 1, null
         ),
         Dp.constructor-impl((float)22),
         0.0F,
         Dp.constructor-impl((float)18),
         0.0F,
         10,
         null
      );
      val var160: Alignment = Alignment.Companion.getCenterStart();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      `measurePolicy$ivxx` = BoxKt.maybeCachedBoxMeasurePolicy(var160, false);
      `$changed$iv$ivxx` = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivxx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivxx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivxx` = ComposedModifierKt.materializeModifier(`$composer`, var165);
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

      `$this$Layout_u24lambda_u240$iv$ivxx` = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivxx` = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      `$changedxxx` = 6 or 112 and 48 shr 6;
      val var194: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1661215671, "C:IslandUi.kt#n2ylkx");
      if (ui.getLines().isEmpty()) {
         `$composer`.startReplaceGroup(1661238145);
         ComposerKt.sourceInformation(`$composer`, "835@44984L81");
         TextKt.Text-Nvy7gAk(
            ui.getLyricNote(),
            null,
            IslandType.INSTANCE.getDim-0d7_KjU(),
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
            2,
            0,
            null,
            IslandType.INSTANCE.getNote(),
            `$composer`,
            0,
            12607488,
            114682
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1993253693);
         ComposerKt.sourceInformation(`$composer`, "835@45071L13");
         LyricRows(ui, `$composer`, 14 and `$dirty`);
         `$composer`.endReplaceGroup();
      }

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
      InlineVolume(ui, `$composer`, 14 and `$dirty`);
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

   val var217: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var217 != null) {
      var217.updateScope(IslandUiKt::LyricsContent$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1627063328, startOffset = 45304, endOffset = 45810)
private fun LyricRows(ui: IslandUiState) {
   `$composer` = `$composer`.startRestartGroup(1627063328);
   ComposerKt.sourceInformation(`$composer`, "C(LyricRows)N(ui)845@45356L158,846@45519L289:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1627063328, `$dirty`, -1, "com.auralys.desktop.island.LyricRows (IslandUi.kt:844)");
      }

      val scroll: State = AnimateAsStateKt.animateFloatAsState(
         (float)RangesKt.coerceAtLeast(ui.getLineKey(), 0),
         (
            if (ui.getCfg().getAnim() == 0)
               AnimationSpecKt.snap$default(0, 1, null) as FiniteAnimationSpec
               else
               AnimationSpecKt.spring$default(0.85F, 150.0F, null, 4, null) as FiniteAnimationSpec
         ) as AnimationSpec,
         0.0F,
         "scroll",
         null,
         `$composer`,
         3072,
         20
      );
      val `modifier$iv`: Modifier = ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null));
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
      val `$composerx`: Composer = `$composer`;
      val `$this$LyricRows_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1630503939, "C:IslandUi.kt#n2ylkx");
      val base: Int = RangesKt.coerceAtLeast(ui.getLineKey(), 0);
      `$composer`.startReplaceGroup(-1194327631);
      ComposerKt.sourceInformation(`$composer`, "");

      for (int d = -2; d < 3; d++) {
         `$composerx`.startReplaceGroup(1630565442);
         ComposerKt.sourceInformation(`$composerx`, "");
         val i: Int = base + d;
         if (base + d >= 0 && base + d < ui.getLines().size()) {
            `$composerx`.startMovableGroup(-1194323332, i);
            ComposerKt.sourceInformation(`$composerx`, "851@45767L23");
            LyricRow(`$this$LyricRows_u24lambda_u240`, i, ui, scroll, `$composerx`, 14 and `$changedx` or 896 and `$dirty` shl 6);
            `$composerx`.endMovableGroup();
            `$composerx`.endReplaceGroup();
         } else {
            `$composerx`.endReplaceGroup();
         }
      }

      `$composerx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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
      var10000.updateScope(IslandUiKt::LyricRows$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2068414736, startOffset = 45832, endOffset = 46876)
private fun BoxScope.LyricRow(i: Int, ui: IslandUiState, scroll: State<Float>) {
   `$composer` = `$composer`.startRestartGroup(-2068414736);
   ComposerKt.sourceInformation(`$composer`, "C(LyricRow)N(i,ui,scroll)864@46141L405,860@46022L852:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$LyricRow`)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(i)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(ui)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(scroll)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2068414736, `$dirty`, -1, "com.auralys.desktop.island.LyricRow (IslandUi.kt:857)");
      }

      var var10000: java.lang.String = CollectionsKt.getOrNull(ui.getLines(), i) as java.lang.String;
      if (var10000 == null) {
         var10000 = "";
      }

      if (StringsKt.isBlank(var10000)) {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }

         val var61: ScopeUpdateScope = `$composer`.endRestartGroup();
         if (var61 != null) {
            var61.updateScope(IslandUiKt::LyricRow$lambda$0);
         }

         return;
      }

      val var59: Modifier = SizeKt.fillMaxWidth$default(
         `$this$LyricRow`.align(Modifier.Companion as Modifier, Alignment.Companion.getCenterStart()), 0.0F, 1, null
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, 823307045, "CC(remember):IslandUi.kt#9igjgp");
      val `propagateMinConstraints$iv`: Boolean = (`$dirty` and 112) == 32 or (`$dirty` and 7168) == 2048;
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var63: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var63 = `$changed$iv`;
      } else {
         var63 = IslandUiKt::LyricRow$lambda$1$0;
         `$composer`.updateRememberedValue(var63);
         var63 = var63;
      }

      val `modifier$iv`: Function1 = var63 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var52: Modifier = GraphicsLayerModifierKt.graphicsLayer(var59, `modifier$iv`);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var56: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var52);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var56, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$LyricRow_u24lambda_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1210365271, "C:IslandUi.kt#n2ylkx");
      if (i == ui.getLineKey()) {
         `$composer`.startReplaceGroup(-1008874891);
         ComposerKt.sourceInformation(`$composer`, "874@46630L36,874@46585L107");
         var10000 = var10000;
         var63 = IslandType.INSTANCE.getLyric();
         val var10002: Boolean = ui.getCurRtl();
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1008873522, "CC(remember):IslandUi.kt#9igjgp");
         val `invalid$ivx`: Boolean = (`$dirty` and 896) == 256;
         val `it$ivx`: Any = `$composer`.rememberedValue();
         val var10003: Any;
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var10003 = `it$ivx`;
         } else {
            val var45: Function0 = IslandUiKt::LyricRow$lambda$2$0$0;
            var10000 = var10000;
            `$composer`.updateRememberedValue(var45);
            var10003 = var45;
         }

         val var58: Function0 = var10003 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SweepLine(
            var10000, (TextStyle)var63, var10002, var58, SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$composer`, 24624, 0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1210228810);
         ComposerKt.sourceInformation(`$composer`, "875@46706L162");
         TextKt.Text-Nvy7gAk(
            var10000,
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            IslandType.INSTANCE.getInk-0d7_KjU(),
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
            IslandType.INSTANCE.getLyric(),
            `$composer`,
            48,
            12610944,
            102392
         );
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

   val var62: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var62 != null) {
      var62.updateScope(IslandUiKt::LyricRow$lambda$3);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1585636938, startOffset = 46898, endOffset = 48474)
private fun ToastContent(ui: IslandUiState) {
   `$composer` = `$composer`.startRestartGroup(1585636938);
   ComposerKt.sourceInformation(`$composer`, "C(ToastContent)N(ui)883@47133L1339:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1585636938, `$dirty`, -1, "com.auralys.desktop.island.ToastContent (IslandUi.kt:880)");
      }

      val noCover: Boolean = ui.getToastKind() === IslandToastKind.SONG && !ui.getCfg().getShowCover();
      val var72: Modifier = PaddingKt.padding-VpY3zN4$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)8), 0.0F, 2, null
      );
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var72);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 390 shr 6;
      val `$this$ToastContent_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1095969297, "C892@47768L53,893@47830L636:IslandUi.kt#n2ylkx");
      if (ui.getToastKind() === IslandToastKind.SONG) {
         `$composer`.startReplaceGroup(1095974938);
         ComposerKt.sourceInformation(`$composer`, "");
         if (!noCover) {
            `$composer`.startReplaceGroup(1975017538);
            ComposerKt.sourceInformation(`$composer`, "885@47316L20");
            CoverArt(ui, 44, 12, null, `$composer`, 432 or 14 and `$dirty`, 8);
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(1096020756);
            `$composer`.endReplaceGroup();
         }

         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1096049245);
         ComposerKt.sourceInformation(`$composer`, "887@47366L383");
         val var75: Modifier = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)44)),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
            ),
            Color.copy-wmQWz5c$default(IslandType.INSTANCE.getInk-0d7_KjU(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         );
         val var81: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var81, false);
         val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var75);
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

         val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 48 shr 6;
         val `$this$ToastContent_u24lambda_u240_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1926790842, "C889@47692L43:IslandUi.kt#n2ylkx");
         var var117: IslandIcon;
         switch (IslandUiKt.WhenMappings.$EnumSwitchMapping$2[ui.getToastKind().ordinal()]) {
            case 1:
               var117 = IslandIcon.MOON;
               break;
            case 2:
               var117 = IslandIcon.DOWNLOAD;
               break;
            default:
               var117 = IslandIcon.SYNC;
         }

         IslandIconsKt.IslandIconView-raHPLZ4(
            var117, IslandType.INSTANCE.getInk-0d7_KjU(), Dp.constructor-impl((float)24), null, false, false, `$composer`, 384, 56
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      }

      SpacerKt.Spacer(
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, if (noCover) Dp.constructor-impl((float)10) else Dp.constructor-impl((float)12)), `$composer`, 0
      );
      val var79: Modifier = PaddingKt.padding-qDBjuR0$default(
         RowScope.weight$default(`$this$ToastContent_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         0.0F,
         0.0F,
         Dp.constructor-impl((float)12),
         0.0F,
         11,
         null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val var90: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var79);
      val var95: Function0 = ComposeUiNode.Companion.getConstructor();
      val var96: Int = 6 or 896 and var90 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var95);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val var100: Int = 14 and var96 shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val var102: Int = 6 or 112 and 0 shr 6;
      val var103: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 631395020, "C:IslandUi.kt#n2ylkx");
      if (ui.getToastKind() === IslandToastKind.SONG) {
         `$composer`.startReplaceGroup(631428623);
         ComposerKt.sourceInformation(`$composer`, "895@47953L117");
         TextKt.Text-Nvy7gAk(
            ui.getTitle(),
            null,
            IslandType.INSTANCE.getInk-0d7_KjU(),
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
            IslandType.INSTANCE.getToastTitle(),
            `$composer`,
            0,
            12607872,
            110586
         );
         if (ui.getCfg().getShowArtist()) {
            `$composer`.startReplaceGroup(631596364);
            ComposerKt.sourceInformation(`$composer`, "896@48110L114");
            TextKt.Text-Nvy7gAk(
               ui.getArtist(),
               null,
               IslandType.INSTANCE.getDim-0d7_KjU(),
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
               IslandType.INSTANCE.getArtist(),
               `$composer`,
               0,
               12607872,
               110586
            );
            `$composer`.endReplaceGroup();
         } else {
            `$composer`.startReplaceGroup(631705918);
            `$composer`.endReplaceGroup();
         }

         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(631749194);
         ComposerKt.sourceInformation(`$composer`, "898@48262L180");
         TextKt.Text-Nvy7gAk(
            ui.getToastText(),
            null,
            IslandType.INSTANCE.getInk-0d7_KjU(),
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
            2,
            0,
            null,
            TextStyle.copy-p1EtxEg$default(
               IslandType.INSTANCE.getToastTitle(),
               0L,
               TextUnitKt.getSp(13.5),
               FontWeight.Companion.getSemiBold(),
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
               0L,
               null,
               null,
               null,
               0,
               0,
               null,
               16777209,
               null
            ),
            `$composer`,
            0,
            24960,
            110586
         );
         `$composer`.endReplaceGroup();
      }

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

   val var120: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var120 != null) {
      var120.updateScope(IslandUiKt::ToastContent$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 394595993, startOffset = 48496, endOffset = 48695)
private fun VolumeContent(ui: IslandUiState) {
   `$composer` = `$composer`.startRestartGroup(394595993);
   ComposerKt.sourceInformation(`$composer`, "C(VolumeContent)N(ui)906@48539L154:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(394595993, `$dirty`, -1, "com.auralys.desktop.island.VolumeContent (IslandUi.kt:905)");
      }

      val var33: Modifier = PaddingKt.padding-VpY3zN4$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)18), 0.0F, 2, null
      );
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 390 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var33);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 390 shr 6;
      val `$this$VolumeContent_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -213468404, "C907@48653L34:IslandUi.kt#n2ylkx");
      VolumeBar(
         ui, RowScope.weight$default(`$this$VolumeContent_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), `$composer`, 14 and `$dirty`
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

   val var35: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var35 != null) {
      var35.updateScope(IslandUiKt::VolumeContent$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 716704434, startOffset = 48717, endOffset = 49845)
private fun VolumeBar(ui: IslandUiState, modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(716704434);
   ComposerKt.sourceInformation(`$composer`, "C(VolumeBar)N(ui,modifier)913@48776L1067:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(716704434, `$dirty`, -1, "com.auralys.desktop.island.VolumeBar (IslandUi.kt:912)");
      }

      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      val `$changed$iv`: Int = 384 or 14 and `$dirty` shr 3;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and `$changed$iv` shr 3 or 112 and `$changed$iv` shr 3
      );
      val `$changed$iv$iv`: Int = 112 and `$changed$iv` shl 3;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and `$changed$iv` shr 6;
      val `$this$VolumeBar_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1297853360, "C914@48848L68,915@48925L29,916@49005L613,916@48963L655,926@49627L29,927@49665L172:IslandUi.kt#n2ylkx"
      );
      IslandIconsKt.IslandIconView-raHPLZ4(
         IslandIcons.INSTANCE.volume(ui.getVolume()),
         IslandType.INSTANCE.getInk-0d7_KjU(),
         Dp.constructor-impl((float)22),
         null,
         false,
         false,
         `$composer`,
         384,
         56
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
      val var60: Modifier = SizeKt.height-3ABfNKs(
         RowScope.weight$default(`$this$VolumeBar_u24lambda_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), Dp.constructor-impl((float)14)
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1842986203, "CC(remember):IslandUi.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 14) == 4;
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var65: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var65 = `it$iv`;
      } else {
         var65 = IslandUiKt::VolumeBar$lambda$0$0$0;
         `$composer`.updateRememberedValue(var65);
         var65 = var65;
      }

      val var47: Function1 = var65 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var60, var47, `$composer`, 0);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         java.lang.String.valueOf(MathKt.roundToInt(ui.getVolume() * (float)100)),
         SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24)),
         IslandType.INSTANCE.getDim-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getEnd-e0LSkKk()),
         0L,
         0,
         false,
         1,
         0,
         null,
         IslandType.INSTANCE.getSmall(),
         `$composer`,
         48,
         12607488,
         113656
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

   val var63: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var63 != null) {
      var63.updateScope(IslandUiKt::VolumeBar$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 581556201, startOffset = 49968, endOffset = 50606)
private fun InlineVolume(ui: IslandUiState) {
   `$composer` = `$composer`.startRestartGroup(581556201);
   ComposerKt.sourceInformation(`$composer`, "C(InlineVolume)N(ui)934@50018L79:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(ui)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(581556201, `$dirty`, -1, "com.auralys.desktop.island.InlineVolume (IslandUi.kt:933)");
      }

      val a: State = AnimateAsStateKt.animateFloatAsState(
         if (ui.getVolumeInline()) 1.0F else 0.0F,
         AnimationSpecKt.tween$default(160, 0, null, 6, null) as AnimationSpec,
         0.0F,
         "vol",
         null,
         `$composer`,
         3120,
         20
      );
      if ((a.getValue() as java.lang.Number).floatValue() > 0.01F) {
         `$composer`.startReplaceGroup(-757119400);
         ComposerKt.sourceInformation(`$composer`, "937@50163L435");
         val p: IslandPalette = IslandTheme.INSTANCE.getP();
         val `modifier$iv`: Modifier = AlphaKt.alpha(
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), (a.getValue() as java.lang.Number).floatValue()
         );
         val `contentAlignment$iv`: Alignment = Alignment.Companion.getBottomCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(`contentAlignment$iv`, false);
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

         val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 48 shr 6;
         val `$this$InlineVolume_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1728823380, "C938@50263L325:IslandUi.kt#n2ylkx");
         val var67: Modifier = PaddingKt.padding-VpY3zN4$default(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  SizeKt.height-3ABfNKs(
                     SizeKt.width-3ABfNKs(
                        PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)18), 7, null),
                        Dp.constructor-impl((float)220)
                     ),
                     Dp.constructor-impl((float)36)
                  ),
                  RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)18)) as Shape
               ),
               Color.copy-wmQWz5c$default(p.getBodyBottom-0d7_KjU(), 0.95F, 0.0F, 0.0F, 0.0F, 14, null),
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)14),
            0.0F,
            2,
            null
         );
         val var72: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var72, false);
         val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var67);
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

         val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxx`: Int = 6 or 112 and 48 shr 6;
         val `$this$InlineVolume_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1558595533, "C942@50536L38:IslandUi.kt#n2ylkx");
         VolumeBar(ui, SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$composer`, 48 or 14 and `$dirty`);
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
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-756657159);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var77: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var77 != null) {
      var77.updateScope(IslandUiKt::InlineVolume$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 521433982, startOffset = 50628, endOffset = 50966)
private fun MenuContent(act: IslandActions) {
   `$composer` = `$composer`.startRestartGroup(521433982);
   ComposerKt.sourceInformation(`$composer`, "C(MenuContent)N(act)950@50670L294:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(act)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(521433982, `$dirty`, -1, "com.auralys.desktop.island.MenuContent (IslandUi.kt:949)");
      }

      val var45: Modifier = PaddingKt.padding-qDBjuR0(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)8),
         Dp.constructor-impl((float)12),
         Dp.constructor-impl((float)8),
         Dp.constructor-impl((float)8)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var56: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var45);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var56, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$MenuContent_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1490347362, "C951@50836L22,951@50773L85,952@50935L23,952@50867L91:IslandUi.kt#n2ylkx");
      var var10000: IslandActions = act;
      var var10001: IslandIcon = IslandIcon.SETTINGS;
      var var10002: java.lang.String = "Pengaturan Dynamic Island";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -229017090, "CC(remember):IslandUi.kt#9igjgp");
      var `invalid$iv`: Boolean = `$composer`.changedInstance(act);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var10003: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10003 = `it$iv`;
      } else {
         val var41: Function0 = IslandUiKt::MenuContent$lambda$0$0$0;
         var10000 = act;
         var10002 = "Pengaturan Dynamic Island";
         `$composer`.updateRememberedValue(var41);
         var10003 = var41;
      }

      var var43: Function0 = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      MenuRow(var10000, var10001, var10002, var43, `$composer`, 432 or 14 and `$dirty`);
      var10000 = act;
      var10001 = IslandIcon.HIDE;
      var10002 = "Sembunyikan sampai lagu berikutnya";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -229013921, "CC(remember):IslandUi.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(act);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10003 = `it$iv`;
      } else {
         val var64: Function0 = IslandUiKt::MenuContent$lambda$0$1$0;
         var10000 = act;
         var10002 = "Sembunyikan sampai lagu berikutnya";
         `$composer`.updateRememberedValue(var64);
         var10003 = var64;
      }

      var43 = var10003 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      MenuRow(var10000, var10001, var10002, var43, `$composer`, 432 or 14 and `$dirty`);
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

   val var67: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var67 != null) {
      var67.updateScope(IslandUiKt::MenuContent$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -171433874, startOffset = 50988, endOffset = 51772)
private fun MenuRow(act: IslandActions, icon: IslandIcon, text: String, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-171433874);
   ComposerKt.sourceInformation(
      `$composer`, "C(MenuRow)N(act,icon,text,onClick)958@51092L39,959@51158L25,960@51188L24,963@51421L44,961@51217L553:IslandUi.kt#n2ylkx"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(act)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(icon.ordinal())) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(text)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-171433874, `$dirty`, -1, "com.auralys.desktop.island.MenuRow (IslandUi.kt:957)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, -1539192299, "CC(remember):IslandUi.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val var60: Any = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var60);
         var10000 = var60;
      } else {
         var10000 = `$composer$iv`;
      }

      val `hovered$delegate`: MutableInteractionSource = var10000 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var46: State = HoverInteractionKt.collectIsHoveredAsState(`hovered$delegate` as InteractionSource, `$composer`, 6);
      HoverCount(act, MenuRow$lambda$1(var46), `$composer`, 14 and `$dirty`);
      var10000 = HoverableKt.hoverable$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)44)),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)14)) as Shape
            ),
            Color.copy-wmQWz5c$default(IslandType.INSTANCE.getInk-0d7_KjU(), if (MenuRow$lambda$1(var46)) 0.12F else 0.0F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         ),
         `hovered$delegate`,
         false,
         2,
         null
      );
      var var10001: Function0 = onClick;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1539181766, "CC(remember):IslandUi.kt#9igjgp");
      val var55: Boolean = (`$dirty` and 7168) == 2048;
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var55 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var44: PointerInputEventHandler = new PointerInputEventHandler(onClick) {
            {
               this.$onClick = `$onClick`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                  `$this$invoke`, null, null, null, <unrepresentable>::invoke$lambda$0, `$completion`, 7, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(Function0 $onClick, Offset it) {
               `$onClick`.invoke();
               return Unit.INSTANCE;
            }
         };
         var10001 = onClick;
         `$composer`.updateRememberedValue(var44);
         var10002 = var44;
      }

      val var48: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var50: Modifier = PaddingKt.padding-VpY3zN4$default(
         SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var10001, var48), Dp.constructor-impl((float)10), 0.0F, 2, null
      );
      val var56: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var63: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var56, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var50);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var63, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$MenuRow_u24lambda_u243`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -440660524, "C966@51567L43,967@51619L29,968@51657L107:IslandUi.kt#n2ylkx");
      IslandIconsKt.IslandIconView-raHPLZ4(
         icon, IslandType.INSTANCE.getInk-0d7_KjU(), Dp.constructor-impl((float)21), null, false, false, `$composer`, 384 or 14 and `$dirty` shr 3, 56
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
      TextKt.Text-Nvy7gAk(
         text,
         null,
         IslandType.INSTANCE.getInk-0d7_KjU(),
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
         IslandType.INSTANCE.getMenu(),
         `$composer`,
         14 and `$dirty` shr 6,
         12607872,
         110586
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

   val var72: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var72 != null) {
      var72.updateScope(IslandUiKt::MenuRow$lambda$4);
   }
}

fun `HitButton$lambda$1`(`$hovered$delegate`: State<java.lang.Boolean>): Boolean {
   return `$hovered$delegate`.getValue() as java.lang.Boolean;
}

fun `HitButton$lambda$3`(`$pressed$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$pressed$delegate` as State).getValue() as java.lang.Boolean;
}

fun `HitButton$lambda$4`(`$pressed$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$pressed$delegate`.setValue(var1);
}

fun `PlayButton$lambda$1`(`$hovered$delegate`: State<java.lang.Boolean>): Boolean {
   return `$hovered$delegate`.getValue() as java.lang.Boolean;
}

fun `PlayButton$lambda$3`(`$pressed$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$pressed$delegate` as State).getValue() as java.lang.Boolean;
}

fun `PlayButton$lambda$4`(`$pressed$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$pressed$delegate`.setValue(var1);
}

fun `SweepLine$lambda$1`(`$layout$delegate`: MutableState<TextLayoutResult>): TextLayoutResult {
   return (`$layout$delegate` as State).getValue() as TextLayoutResult;
}

fun `SweepLine$lambda$2`(`$layout$delegate`: MutableState<TextLayoutResult>, var1: TextLayoutResult) {
   `$layout$delegate`.setValue(var1);
}

fun `ProgressRow$lambda$1`(`$hovered$delegate`: State<java.lang.Boolean>): Boolean {
   return `$hovered$delegate`.getValue() as java.lang.Boolean;
}

fun `HitCover$lambda$1`(`$hovered$delegate`: State<java.lang.Boolean>): Boolean {
   return `$hovered$delegate`.getValue() as java.lang.Boolean;
}

fun `MenuRow$lambda$1`(`$hovered$delegate`: State<java.lang.Boolean>): Boolean {
   return `$hovered$delegate`.getValue() as java.lang.Boolean;
}

fun `IslandRoot$lambda$1$0`(`$grow`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(Math.min(1.0F, (`$grow`.getValue() as java.lang.Number).floatValue() * 2.4F));
   return Unit.INSTANCE;
}

fun `IslandRoot$lambda$2$0`(
   `$grow`: State,
   `$ui`: IslandUiState,
   `$w`: State,
   `$h`: State,
   `$body`: State,
   `$path`: Path,
   `$gapPx`: Float,
   `$f`: State,
   `$r`: State,
   `$floating`: Boolean,
   `$density`: Float,
   `$pal`: IslandPalette,
   `$bodyOpacity`: Float,
   `$wash`: State,
   `$this$drawWithContent`: ContentDrawScope
): Unit {
   val g: Float = (`$grow`.getValue() as java.lang.Number).floatValue();
   if (g >= 0.99F) {
      `$ui`.setEntered(true);
   }

   if (g <= 0.003F) {
      return Unit.INSTANCE;
   } else {
      label100: {
         val cx: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawWithContent`.getSize-NH-jbRc() shr 32)) / 2.0F;
         val var53: Float = (`$w`.getValue() as java.lang.Number).floatValue() * (0.55F + 0.45F * g);
         val sh: Float = (`$h`.getValue() as java.lang.Number).floatValue() * (0.25F + 0.75F * g);
         val var54: Float = (`$body`.getValue() as java.lang.Number).floatValue();
         val a: Float = if (var54 < 0.003921569F) 0.003921569F else var54;
         buildShape(
            `$path`,
            cx,
            var53,
            `$gapPx`,
            sh,
            (`$f`.getValue() as java.lang.Number).floatValue(),
            (`$r`.getValue() as java.lang.Number).floatValue(),
            `$floating`
         );
         if (var54 > 0.02F) {
            drawShadow(`$this$drawWithContent` as DrawScope, `$path`, `$ui`.getPerf(), `$density`, var54, `$pal`.getLight());
         }

         val `$this$clipPath_u2dKD09W0M_u24default$iv`: DrawScope = `$this$drawWithContent` as DrawScope;
         val var55: Path = `$path`;
         val var56: Int = ClipOp.Companion.getIntersect-rtfAjoo();
         val `$this$withTransform$iv$iv`: DrawScope = `$this$clipPath_u2dKD09W0M_u24default$iv`;
         val `$this$withTransform_u24lambda_u240$iv$iv`: DrawContext = `$this$clipPath_u2dKD09W0M_u24default$iv`.getDrawContext();
         val `previousSize$iv$iv`: Long = `$this$withTransform_u24lambda_u240$iv$iv`.getSize-NH-jbRc();
         `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().save();

         try {
            `$this$withTransform_u24lambda_u240$iv$iv`.getTransform().clipPath-mtrdD-E(var55, var56);
            DrawScope.drawPath-GBMwjPU$default(
               `$this$withTransform$iv$iv`,
               `$path`,
               Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  new Pair[]{TuplesKt.to(0.0F, Color.box-impl(`$pal`.getBodyTop-0d7_KjU())), TuplesKt.to(1.0F, Color.box-impl(`$pal`.getBodyBottom-0d7_KjU()))},
                  `$gapPx`,
                  `$gapPx` + sh,
                  0,
                  8,
                  null
               ),
               if (a * `$bodyOpacity` < 0.003921569F) 0.003921569F else a * `$bodyOpacity`,
               null,
               null,
               0,
               56,
               null
            );
            if ((`$wash`.getValue() as java.lang.Number).floatValue() > 0.01F && var54 > 0.5F) {
               val var10000: IslandInk.Wash = `$ui`.getWash();
               if (var10000 != null) {
                  DrawScope.drawRect-AsUm42w$default(
                     `$this$withTransform$iv$iv`,
                     Companion.horizontalGradient-8A-3gB4$default(
                        Brush.Companion,
                        new Pair[]{
                           TuplesKt.to(
                              0.0F,
                              Color.box-impl(
                                 Color.copy-wmQWz5c$default(
                                    var10000.getLeft-0d7_KjU(), (`$wash`.getValue() as java.lang.Number).floatValue(), 0.0F, 0.0F, 0.0F, 14, null
                                 )
                              )
                           ),
                           TuplesKt.to(
                              0.5F,
                              Color.box-impl(
                                 ColorKt.Color$default(
                                    (Color.getRed-impl(var10000.getLeft-0d7_KjU()) + Color.getRed-impl(var10000.getRight-0d7_KjU())) / 2.0F,
                                    (Color.getGreen-impl(var10000.getLeft-0d7_KjU()) + Color.getGreen-impl(var10000.getRight-0d7_KjU())) / 2.0F,
                                    (Color.getBlue-impl(var10000.getLeft-0d7_KjU()) + Color.getBlue-impl(var10000.getRight-0d7_KjU())) / 2.0F,
                                    (`$wash`.getValue() as java.lang.Number).floatValue(),
                                    null,
                                    16,
                                    null
                                 )
                              )
                           ),
                           TuplesKt.to(
                              1.0F,
                              Color.box-impl(
                                 Color.copy-wmQWz5c$default(
                                    var10000.getRight-0d7_KjU(), (`$wash`.getValue() as java.lang.Number).floatValue(), 0.0F, 0.0F, 0.0F, 14, null
                                 )
                              )
                           )
                        },
                        cx - var53 / 2.0F,
                        cx + var53 / 2.0F,
                        0,
                        8,
                        null
                     ),
                     0L,
                     0L,
                     0.0F,
                     null,
                     null,
                     0,
                     126,
                     null
                  );
                  if (!var10000.getLight()) {
                     DrawScope.drawRect-AsUm42w$default(
                        `$this$withTransform$iv$iv`,
                        Companion.verticalGradient-8A-3gB4$default(
                           Brush.Companion,
                           new Pair[]{
                              TuplesKt.to(
                                 0.0F,
                                 Color.box-impl(
                                    Color.copy-wmQWz5c$default(
                                       Color.Companion.getBlack-0d7_KjU(),
                                       0.1F * (`$wash`.getValue() as java.lang.Number).floatValue(),
                                       0.0F,
                                       0.0F,
                                       0.0F,
                                       14,
                                       null
                                    )
                                 )
                              ),
                              TuplesKt.to(
                                 1.0F,
                                 Color.box-impl(
                                    Color.copy-wmQWz5c$default(
                                       Color.Companion.getBlack-0d7_KjU(),
                                       0.3F * (`$wash`.getValue() as java.lang.Number).floatValue(),
                                       0.0F,
                                       0.0F,
                                       0.0F,
                                       14,
                                       null
                                    )
                                 )
                              )
                           },
                           `$gapPx`,
                           `$gapPx` + sh,
                           0,
                           8,
                           null
                        ),
                        0L,
                        0L,
                        0.0F,
                        null,
                        null,
                        0,
                        126,
                        null
                     );
                  }
               }
            }

            if (var54 > 0.5F) {
               DrawScope.drawRect-AsUm42w$default(
                  `$this$withTransform$iv$iv`,
                  Companion.verticalGradient-8A-3gB4$default(
                     Brush.Companion,
                     new Pair[]{
                        TuplesKt.to(0.0F, Color.box-impl(`$pal`.getGloss-0d7_KjU())),
                        TuplesKt.to(1.0F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU()))
                     },
                     `$gapPx`,
                     `$gapPx` + sh * 0.3F,
                     0,
                     8,
                     null
                  ),
                  Offset.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(`$gapPx`) and 4294967295L
                  ),
                  Size.constructor-impl(
                     (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$withTransform$iv$iv`.getSize-NH-jbRc() shr 32))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                        sh * 0.3F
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

            `$this$drawWithContent`.drawContent();
            if (var54 > 0.5F) {
               DrawScope.drawPath-GBMwjPU$default(
                  `$this$withTransform$iv$iv`,
                  `$path`,
                  Companion.verticalGradient-8A-3gB4$default(
                     Brush.Companion,
                     new Pair[]{
                        TuplesKt.to(0.5F, Color.box-impl(Color.Companion.getTransparent-0d7_KjU())), TuplesKt.to(1.0F, Color.box-impl(`$pal`.getRim-0d7_KjU()))
                     },
                     `$gapPx`,
                     `$gapPx` + sh,
                     0,
                     8,
                     null
                  ),
                  0.0F,
                  (new Stroke(2.0F * `$density`, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
                  null,
                  0,
                  52,
                  null
               );
               if (Color.getAlpha-impl(`$pal`.getOutline-0d7_KjU()) > 0.0F) {
                  DrawScope.drawPath-LG529CI$default(
                     `$this$withTransform$iv$iv`,
                     `$path`,
                     `$pal`.getOutline-0d7_KjU(),
                     0.0F,
                     (new Stroke(2.0F * `$density`, 0.0F, 0, 0, null, 30, null)) as DrawStyle,
                     null,
                     0,
                     52,
                     null
                  );
               }
            }
         } catch (var51: java.lang.Throwable) {
            `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().restore();
            `$this$withTransform_u24lambda_u240$iv$iv`.setSize-uvyYCjk(`previousSize$iv$iv`);
         }

         `$this$withTransform_u24lambda_u240$iv$iv`.getCanvas().restore();
         `$this$withTransform_u24lambda_u240$iv$iv`.setSize-uvyYCjk(`previousSize$iv$iv`);
      }
   }
}

fun `IslandRoot$lambda$3$0$0$0$0`(`$grow`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   val k: Float = 0.965F + 0.035F * RangesKt.coerceIn((`$grow`.getValue() as java.lang.Number).floatValue(), 0.0F, 1.0F);
   `$this$graphicsLayer`.setScaleX(k);
   `$this$graphicsLayer`.setScaleY(k);
   `$this$graphicsLayer`.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.5F, 0.0F));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -161582210, startOffset = 18056, endOffset = 19839)
fun `IslandRoot$lambda$3$0`(
   `$density`: Float,
   `$ui`: IslandUiState,
   `$gapDp`: Float,
   `$grow`: State,
   `$act`: IslandActions,
   `$w`: State,
   s: IslandSurface,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(s)333@18075L1754:IslandUi.kt#n2ylkx");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(s.ordinal())) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-161582210, `$dirty`, -1, "com.auralys.desktop.island.IslandRoot.<anonymous>.<anonymous> (IslandUi.kt:333)");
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
      val `$this$IslandRoot_u24lambda_u243_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -872288596, "C343@18870L259,349@19174L48,337@18506L1309:IslandUi.kt#n2ylkx");
      var var87: Modifier = SizeKt.requiredSize-VpY3zN4(
         PaddingKt.padding-qDBjuR0$default(
            `$this$IslandRoot_u24lambda_u243_u240_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getTopCenter()),
            0.0F,
            `$gapDp`,
            0.0F,
            0.0F,
            13,
            null
         ),
         Dp.constructor-impl(
            (float)(
                  if (s === IslandSurface.LINE)
                     IslandMetrics.INSTANCE.restWidthPx(s, 440.0F, `$density`)
                     else
                     IslandMetrics.INSTANCE.restWidthPx(s, `$ui`.getLineWidthDp(), `$density`)
               )
               / `$density`
         ),
         Dp.constructor-impl((float)IslandMetrics.INSTANCE.restHeightPx(s, `$density`) / `$density`)
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, 941711207, "CC(remember):IslandUi.kt#9igjgp");
      var `propagateMinConstraints$iv`: Boolean = `$composer`.changed(`$grow`);
      var `$changed$ivx`: Any = `$composer`.rememberedValue();
      var var90: Any;
      if (!`propagateMinConstraints$iv` && `$changed$ivx` != Composer.Companion.getEmpty()) {
         var90 = `$changed$ivx`;
      } else {
         var90 = IslandUiKt::IslandRoot$lambda$3$0$0$0$0;
         `$composer`.updateRememberedValue(var90);
         var90 = var90;
      }

      val var72: Function1 = var90 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var87 = GraphicsLayerModifierKt.graphicsLayer(var87, var72);
      var90 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 941720724, "CC(remember):IslandUi.kt#9igjgp");
      `propagateMinConstraints$iv` = `$composer`.changedInstance(`$act`);
      `$changed$ivx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`propagateMinConstraints$iv` && `$changed$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `$changed$ivx`;
      } else {
         val var50: PointerInputEventHandler = new PointerInputEventHandler(`$act`) {
            {
               this.$act = `$act`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                  `$this$invoke`, null, null, null, <unrepresentable>::invoke$lambda$0, `$completion`, 7, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(IslandActions $act, Offset it) {
               `$act`.getBodyTap().invoke();
               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var50);
         var10002 = var50;
      }

      val var73: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var74: Modifier = SuspendingPointerInputFilterKt.pointerInput(var87, var90, var73);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var74);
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

      val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$IslandRoot_u24lambda_u243_u240_u240_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1200328572, "C:IslandUi.kt#n2ylkx");
      switch (IslandUiKt.WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
         case 1:
            `$composer`.startReplaceGroup(-454360868);
            ComposerKt.sourceInformation(`$composer`, "352@19324L18");
            CompactContent(`$ui`, `$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 2:
            `$composer`.startReplaceGroup(-454358788);
            ComposerKt.sourceInformation(`$composer`, "353@19389L18");
            LineContent(`$ui`, `$w`, `$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 3:
            `$composer`.startReplaceGroup(-454356673);
            ComposerKt.sourceInformation(`$composer`, "354@19455L21");
            MusicContent(`$ui`, `$act`, `$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 4:
            `$composer`.startReplaceGroup(-454354432);
            ComposerKt.sourceInformation(`$composer`, "355@19525L22");
            LyricsContent(`$ui`, `$act`, `$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 5:
            `$composer`.startReplaceGroup(-454352198);
            ComposerKt.sourceInformation(`$composer`, "356@19595L16");
            ToastContent(`$ui`, `$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 6:
            `$composer`.startReplaceGroup(-454350117);
            ComposerKt.sourceInformation(`$composer`, "357@19660L17");
            VolumeContent(`$ui`, `$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         case 7:
            `$composer`.startReplaceGroup(-454348070);
            ComposerKt.sourceInformation(`$composer`, "358@19724L16");
            MenuContent(`$act`, `$composer`, 0);
            `$composer`.endReplaceGroup();
            break;
         default:
            `$composer`.startReplaceGroup(-1199840106);
            `$composer`.endReplaceGroup();
      }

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

   return Unit.INSTANCE;
}

fun `IslandRoot$lambda$4`(`$ui`: IslandUiState, `$act`: IslandActions, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   IslandRoot(`$ui`, `$act`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `CoverArt$lambda$0`(
   `$ui`: IslandUiState, `$size`: Int, `$radius`: Int, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   CoverArt(`$ui`, `$size`, `$radius`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `CoverArt$lambda$1$0`(`$ui`: IslandUiState, `$round`: Boolean, `$r`: Int, `$this$drawBehind`: DrawScope): Unit {
   if (`$ui`.getPerf() < 2) {
      coverShadow(`$this$drawBehind`, `$round`, `$r`, IslandTheme.INSTANCE.getP().getLight());
   }

   return Unit.INSTANCE;
}

fun `CoverArt$lambda$3`(
   `$ui`: IslandUiState, `$size`: Int, `$radius`: Int, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   CoverArt(`$ui`, `$size`, `$radius`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `RecordArt$lambda$0$0`(`$ui`: IslandUiState, `$size`: Int, `$this$drawBehind`: DrawScope): Unit {
   if (`$ui`.getPerf() < 2) {
      coverShadow(`$this$drawBehind`, true, `$size` / 2, IslandTheme.INSTANCE.getP().getLight());
   }

   return Unit.INSTANCE;
}

fun `RecordArt$lambda$1$0$0`(`$ui`: IslandUiState, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setRotationZ(`$ui`.getSpin());
   return Unit.INSTANCE;
}

fun DrawScope.`RecordArt$lambda$1$1$0$0`(): Unit {
   drawVinyl(`$this$Canvas`);
   return Unit.INSTANCE;
}

fun DrawScope.`RecordArt$lambda$1$2$0`(): Unit {
   drawSheenAndSpindle(`$this$Canvas`, IslandTheme.INSTANCE.getP());
   return Unit.INSTANCE;
}

fun `RecordArt$lambda$2`(`$ui`: IslandUiState, `$size`: Int, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   RecordArt(`$ui`, `$size`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `HoverCount$lambda$0$0`(`$hovered`: Boolean, `$act`: IslandActions, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   if (`$hovered`) {
      `$act`.setOverButton(`$act`.getOverButton() + 1);
   }

   return new IslandUiKt$HoverCount$lambda$0$0$$inlined$onDispose$1(`$hovered`, `$act`);
}

fun `HoverCount$lambda$1`(`$act`: IslandActions, `$hovered`: Boolean, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   HoverCount(`$act`, `$hovered`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `HitButton$lambda$5$0`(`$scale`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setScaleX((`$scale`.getValue() as java.lang.Number).floatValue());
   `$this$graphicsLayer`.setScaleY((`$scale`.getValue() as java.lang.Number).floatValue());
   return Unit.INSTANCE;
}

fun `HitButton$lambda$6$0`(`$disc`: State, `$this$drawBehind`: DrawScope): Unit {
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$drawBehind`,
      Color.copy-wmQWz5c$default(IslandType.INSTANCE.getInk-0d7_KjU(), (`$disc`.getValue() as java.lang.Number).floatValue(), 0.0F, 0.0F, 0.0F, 14, null),
      0.0F,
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

fun `HitButton$lambda$9`(
   `$act`: IslandActions,
   `$onClick`: Function0,
   `$modifier`: Modifier,
   `$size`: Int,
   `$active`: Boolean,
   `$content`: Function2,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   HitButton(
      `$act`, `$onClick`, `$modifier`, `$size`, `$active`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`
   );
   return Unit.INSTANCE;
}

fun `PlayButton$lambda$5$0`(`$scale`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setScaleX((`$scale`.getValue() as java.lang.Number).floatValue());
   `$this$graphicsLayer`.setScaleY((`$scale`.getValue() as java.lang.Number).floatValue());
   return Unit.INSTANCE;
}

fun `PlayButton$lambda$8`(`$ui`: IslandUiState, `$act`: IslandActions, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PlayButton(`$ui`, `$act`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Bars$lambda$0$0`(`$ui`: IslandUiState, `$this$Canvas`: DrawScope): Unit {
   val style: IslandBarsStyle = `$ui`.getCfg().getBars();
   val color: Long = IslandTheme.INSTANCE.getAccent-0d7_KjU();
   val live: Boolean = `$ui`.getPlaying() && `$ui`.getPerf() < 2 && style != IslandBarsStyle.MATI;
   val phase: Float = `$ui`.getBarsPhase();
   if (style === IslandBarsStyle.GELOMBANG) {
      drawWave-iJQMabo(`$this$Canvas`, color, phase, live, `$ui`.getPlaying());
      return Unit.INSTANCE;
   } else {
      val n: Int = 4;
      val gapPx: Float = 2.2F * `$this$Canvas`.getDensity();
      val bw: Float = (java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) - gapPx * (4 - 1)) / 4;

      for (int i = 0; i < n; i++) {
         val var25: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L))
            * (
               if (!live)
                  (if (`$ui`.getPlaying()) new float[]{0.5F, 0.85F, 0.65F, 0.4F}[var23] else 0.28F)
                  else
                  0.22F + 0.78F * Math.abs((float)Math.sin((double)(phase * (1.1F + (float)var23 * 0.37F) + (float)var23 * 1.7F)))
            );
         DrawScope.drawRoundRect-u-Aw5IA$default(
            `$this$Canvas`,
            color,
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits((float)var23 * (bw + gapPx)) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                  java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - var25
               ) and 4294967295L
            ),
            Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(bw) shl 32 or (long)java.lang.Float.floatToRawIntBits(var25) and 4294967295L),
            CornerRadius.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(bw / (float)2) shl 32 or (long)java.lang.Float.floatToRawIntBits(bw / (float)2) and 4294967295L
            ),
            null,
            0.0F,
            null,
            0,
            240,
            null
         );
      }

      return Unit.INSTANCE;
   }
}

fun `Bars$lambda$1`(
   `$ui`: IslandUiState, `$widthDp`: Int, `$heightDp`: Int, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   Bars(`$ui`, `$widthDp`, `$heightDp`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `SweepLine$lambda$3$0$0`(`$layout$delegate`: MutableState, it: TextLayoutResult): Unit {
   SweepLine$lambda$2(`$layout$delegate`, it);
   return Unit.INSTANCE;
}

fun `SweepLine$lambda$3$1$0`(`$progress`: Function0, `$rtl`: Boolean, `$layout$delegate`: MutableState, `$this$drawWithContent`: ContentDrawScope): Unit {
   val var10000: TextLayoutResult = SweepLine$lambda$1(`$layout$delegate`);
   if (var10000 == null) {
      return Unit.INSTANCE;
   } else {
      label68: {
         val left: Float = var10000.getLineLeft(0);
         val right: Float = var10000.getLineRight(0);
         val sung: Float = (right - left) * RangesKt.coerceIn((`$progress`.invoke() as java.lang.Number).floatValue(), 0.0F, 1.0F);
         val pad: Float = 4.0F * `$this$drawWithContent`.getDensity();
         if (`$rtl`) {
            val `$this$clipRect_u2drOu3jXo_u24default$iv`: DrawScope = `$this$drawWithContent` as DrawScope;
            val `left$iv`: Float = right - sung - pad;
            val `top$iv`: Float = 0.0F;
            val `right$iv`: Float = right + pad;
            val var37: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawWithContent`.getSize-NH-jbRc() and 4294967295L));
            val `clipOp$iv`: Int = ClipOp.Companion.getIntersect-rtfAjoo();
            val var45: DrawContext = `$this$clipRect_u2drOu3jXo_u24default$iv`.getDrawContext();
            val var51: Long = var45.getSize-NH-jbRc();
            var45.getCanvas().save();

            try {
               var45.getTransform().clipRect-N_I0leg(`left$iv`, `top$iv`, `right$iv`, var37, `clipOp$iv`);
               `$this$drawWithContent`.drawContent();
            } catch (var28: java.lang.Throwable) {
               var45.getCanvas().restore();
               var45.setSize-uvyYCjk(var51);
            }

            var45.getCanvas().restore();
            var45.setSize-uvyYCjk(var51);
         } else {
            val var33: DrawScope = `$this$drawWithContent` as DrawScope;
            val var34: Float = left - pad;
            val var35: Float = 0.0F;
            val var36: Float = left + sung + pad;
            val var39: Float = java.lang.Float.intBitsToFloat((int)(`$this$drawWithContent`.getSize-NH-jbRc() and 4294967295L));
            val var40: Int = ClipOp.Companion.getIntersect-rtfAjoo();
            val var47: DrawContext = var33.getDrawContext();
            val var53: Long = var47.getSize-NH-jbRc();
            var47.getCanvas().save();

            try {
               var47.getTransform().clipRect-N_I0leg(var34, var35, var36, var39, var40);
               `$this$drawWithContent`.drawContent();
            } catch (var27: java.lang.Throwable) {
               var47.getCanvas().restore();
               var47.setSize-uvyYCjk(var53);
            }

            var47.getCanvas().restore();
            var47.setSize-uvyYCjk(var53);
         }

         return Unit.INSTANCE;
      }
   }
}

fun `SweepLine$lambda$4`(
   `$text`: java.lang.String,
   `$style`: TextStyle,
   `$rtl`: Boolean,
   `$progress`: Function0,
   `$modifier`: Modifier,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SweepLine(`$text`, `$style`, `$rtl`, `$progress`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun GraphicsLayerScope.`MarqueeText_FU0evQE$lambda$0$0`(): Unit {
   `$this$graphicsLayer`.setCompositingStrategy-aDBOjCE(CompositingStrategy.Companion.getOffscreen--NrFUSI());
   return Unit.INSTANCE;
}

fun `MarqueeText_FU0evQE$lambda$1$0`(`$ui`: IslandUiState, `$this$drawWithContent`: ContentDrawScope): Unit {
   `$this$drawWithContent`.drawContent();
   val fw: Float = RangesKt.coerceAtMost(
      16.0F * `$this$drawWithContent`.getDensity(), java.lang.Float.intBitsToFloat((int)(`$this$drawWithContent`.getSize-NH-jbRc() shr 32)) / 3.0F
   );
   DrawScope.drawRect-AsUm42w$default(
      `$this$drawWithContent` as DrawScope,
      Companion.horizontalGradient-8A-3gB4$default(
         Brush.Companion,
         new Pair[]{
            TuplesKt.to(
               0.0F,
               Color.box-impl(
                  Color.copy-wmQWz5c$default(
                     Color.Companion.getBlack-0d7_KjU(), 1.0F - RangesKt.coerceIn(`$ui`.getMarquee() * 12.0F, 0.0F, 1.0F), 0.0F, 0.0F, 0.0F, 14, null
                  )
               )
            ),
            TuplesKt.to(
               fw / java.lang.Float.intBitsToFloat((int)(`$this$drawWithContent`.getSize-NH-jbRc() shr 32)), Color.box-impl(Color.Companion.getBlack-0d7_KjU())
            ),
            TuplesKt.to(
               1.0F - fw / java.lang.Float.intBitsToFloat((int)(`$this$drawWithContent`.getSize-NH-jbRc() shr 32)),
               Color.box-impl(Color.Companion.getBlack-0d7_KjU())
            ),
            TuplesKt.to(
               1.0F,
               Color.box-impl(
                  Color.copy-wmQWz5c$default(
                     Color.Companion.getBlack-0d7_KjU(), 1.0F - RangesKt.coerceIn((1.0F - `$ui`.getMarquee()) * 12.0F, 0.0F, 1.0F), 0.0F, 0.0F, 0.0F, 14, null
                  )
               )
            )
         },
         0.0F,
         0.0F,
         0,
         14,
         null
      ),
      0L,
      0L,
      0.0F,
      null,
      null,
      BlendMode.Companion.getDstIn-0nO6VwU(),
      62,
      null
   );
   return Unit.INSTANCE;
}

fun `MarqueeText_FU0evQE$lambda$2$0$0`(`$ui`: IslandUiState, `$overflowPx`: Float, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setTranslationX(-`$ui`.getMarquee() * `$overflowPx`);
   return Unit.INSTANCE;
}

fun `MarqueeText_FU0evQE$lambda$3`(
   `$text`: java.lang.String,
   `$style`: TextStyle,
   `$color`: Long,
   `$overflowPx`: Float,
   `$ui`: IslandUiState,
   `$modifier`: Modifier,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   MarqueeText-FU0evQE(
      `$text`, `$style`, `$color`, `$overflowPx`, `$ui`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`
   );
   return Unit.INSTANCE;
}

fun `ProgressRow$lambda$2$1$0$0`(`$ui`: IslandUiState, `$thumb`: State, `$this$Canvas`: DrawScope): Unit {
   val style: IslandProgressStyle = `$ui`.getCfg().getProgress();
   var var10000: Float;
   switch (IslandUiKt.WhenMappings.$EnumSwitchMapping$1[style.ordinal()]) {
      case 1:
         var10000 = 8.0F;
         break;
      case 2:
         var10000 = 3.0F;
         break;
      default:
         var10000 = 4.0F;
   }

   val th: Float = MathKt.roundToInt(var10000 * `$this$Canvas`.getDensity());
   val top: Float = MathKt.roundToInt((java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - th) / 2.0F);
   val var24: Long = CornerRadius.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(th / 2.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(th / 2.0F) and 4294967295L
   );
   val var26: IslandPalette = IslandTheme.INSTANCE.getP();
   val accent: Long = IslandTheme.INSTANCE.getAccent-0d7_KjU();
   DrawScope.drawRoundRect-u-Aw5IA$default(
      `$this$Canvas`,
      Color.copy-wmQWz5c$default(var26.getInk-0d7_KjU(), var26.getTrackAlpha(), 0.0F, 0.0F, 0.0F, 14, null),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(top) and 4294967295L),
      Size.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            th
         ) and 4294967295L
      ),
      var24,
      null,
      0.0F,
      null,
      0,
      240,
      null
   );
   val var31: Float = MathKt.roundToInt(
      java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32))
         * (
            if (`$ui`.getSeekPreview() >= 0.0F)
               `$ui`.getSeekPreview()
               else
               (if (`$ui`.getDurationMs() > 0L) RangesKt.coerceIn((float)`$ui`.getPositionMs() / (float)`$ui`.getDurationMs(), 0.0F, 1.0F) else 0.0F)
         )
   );
   if (var31 > 0.0F) {
      DrawScope.drawRoundRect-u-Aw5IA$default(
         `$this$Canvas`,
         accent,
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(top) and 4294967295L),
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(var31) shl 32 or (long)java.lang.Float.floatToRawIntBits(th) and 4294967295L),
         var24,
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
   }

   if (style === IslandProgressStyle.TITIK) {
      DrawScope.drawCircle-VaOC9Bg$default(
         `$this$Canvas`,
         accent,
         (5.0F + 1.5F * (`$thumb`.getValue() as java.lang.Number).floatValue()) * `$this$Canvas`.getDensity(),
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(
               RangesKt.coerceIn(var31, 0.0F, java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)))
            ) shl 32 or (long)java.lang.Float.floatToRawIntBits(top + th / 2.0F) and 4294967295L
         ),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
   } else if ((`$thumb`.getValue() as java.lang.Number).floatValue() > 0.01F) {
      DrawScope.drawCircle-VaOC9Bg$default(
         `$this$Canvas`,
         accent,
         6.0F * `$this$Canvas`.getDensity() * (`$thumb`.getValue() as java.lang.Number).floatValue(),
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(
               RangesKt.coerceIn(var31, 0.0F, java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)))
            ) shl 32 or (long)java.lang.Float.floatToRawIntBits(top + th / 2.0F) and 4294967295L
         ),
         0.0F,
         null,
         null,
         0,
         120,
         null
      );
   }

   return Unit.INSTANCE;
}

fun `ProgressRow$lambda$3`(
   `$ui`: IslandUiState, `$act`: IslandActions, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   ProgressRow(`$ui`, `$act`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `ControlsRow$lambda$0$0$0`(`$act`: IslandActions): Unit {
   `$act`.getToggleLike().invoke();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1448180275, startOffset = 36897, endOffset = 37041)
fun `ControlsRow$lambda$0$1`(`$ui`: IslandUiState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C684@36915L112:IslandUi.kt#n2ylkx");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1448180275, `$changed`, -1, "com.auralys.desktop.island.ControlsRow.<anonymous>.<anonymous> (IslandUi.kt:684)");
      }

      IslandIconsKt.IslandIconView-raHPLZ4(
         IslandIcon.HEART,
         if (`$ui`.getLiked()) IslandTheme.INSTANCE.getAccent-0d7_KjU() else IslandType.INSTANCE.getDim-0d7_KjU(),
         Dp.constructor-impl((float)22),
         null,
         `$ui`.getLiked(),
         false,
         `$composer`,
         390,
         40
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ControlsRow$lambda$0$2$0`(`$act`: IslandActions): Unit {
   `$act`.getPrevious().invoke();
   return Unit.INSTANCE;
}

fun `ControlsRow$lambda$0$3$0`(`$act`: IslandActions): Unit {
   `$act`.getNext().invoke();
   return Unit.INSTANCE;
}

fun `ControlsRow$lambda$0$4$0`(`$act`: IslandActions): Unit {
   `$act`.getToggleLyrics().invoke();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1446869162, startOffset = 37583, endOffset = 37717)
fun `ControlsRow$lambda$0$5`(`$ui`: IslandUiState, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C697@37597L110:IslandUi.kt#n2ylkx");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1446869162, `$changed`, -1, "com.auralys.desktop.island.ControlsRow.<anonymous>.<anonymous> (IslandUi.kt:697)");
      }

      IslandIconsKt.IslandIconView-raHPLZ4(
         IslandIcon.LYRICS,
         if (`$ui`.getPage() === IslandPage.LYRICS) IslandType.INSTANCE.getInk-0d7_KjU() else IslandType.INSTANCE.getDim-0d7_KjU(),
         Dp.constructor-impl((float)22),
         null,
         false,
         false,
         `$composer`,
         390,
         56
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ControlsRow$lambda$1`(
   `$ui`: IslandUiState, `$act`: IslandActions, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   ControlsRow(`$ui`, `$act`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `Dots$lambda$1`(`$page`: IslandPage, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Dots(`$page`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `CompactContent$lambda$1`(`$ui`: IslandUiState, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   CompactContent(`$ui`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LineContent$lambda$0$0$0`(`$p`: Placeable, `$c`: Constraints, `$pw`: Int, `$this$layout`: PlacementScope): Unit {
   PlacementScope.place$default(`$this$layout`, `$p`, (Constraints.getMaxWidth-impl(`$c`.unbox-impl()) - `$pw`) / 2, 0, 0.0F, 4, null);
   return Unit.INSTANCE;
}

fun `LineContent$lambda$0$0`(`$shapeW`: State, `$this$layout`: MeasureScope, m: Measurable, c: Constraints): MeasureResult {
   val pw: Int = RangesKt.coerceIn(
      2 * MathKt.roundToInt((`$shapeW`.getValue() as java.lang.Number).floatValue() / 2.0F), 2, Constraints.getMaxWidth-impl(c.unbox-impl())
   );
   return MeasureScope.layout$default(
      `$this$layout`,
      Constraints.getMaxWidth-impl(c.unbox-impl()),
      Constraints.getMaxHeight-impl(c.unbox-impl()),
      null,
      IslandUiKt::LineContent$lambda$0$0$0,
      4,
      null
   );
}

fun `LineContent$lambda$1$0$0$0$0`(`$synced`: Boolean, `$ui`: IslandUiState): Float {
   return if (`$synced` && `$ui`.getSweepOn()) `$ui`.getSweep() else 1.0F;
}

fun `LineContent$lambda$2`(`$ui`: IslandUiState, `$shapeW`: State, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LineContent(`$ui`, `$shapeW`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `MusicContent$lambda$0$0$0$0$1$0`(`$ui`: IslandUiState): Float {
   return if (`$ui`.getSweepOn()) `$ui`.getSweep() else 1.0F;
}

fun `MusicContent$lambda$1`(`$ui`: IslandUiState, `$act`: IslandActions, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MusicContent(`$ui`, `$act`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `HitCover$lambda$4`(`$ui`: IslandUiState, `$act`: IslandActions, `$size`: Int, `$radius`: Int, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   HitCover(`$ui`, `$act`, `$size`, `$radius`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LyricsContent$lambda$1`(`$ui`: IslandUiState, `$act`: IslandActions, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LyricsContent(`$ui`, `$act`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LyricRows$lambda$1`(`$ui`: IslandUiState, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LyricRows(`$ui`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LyricRow$lambda$0`(`$this_LyricRow`: BoxScope, `$i`: Int, `$ui`: IslandUiState, `$scroll`: State, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LyricRow(`$this_LyricRow`, `$i`, `$ui`, `$scroll`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LyricRow$lambda$1$0`(`$i`: Int, `$scroll`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   val dist: Float = Math.abs((float)`$i` - (`$scroll`.getValue() as java.lang.Number).floatValue());
   `$this$graphicsLayer`.setTranslationY(
      ((float)`$i` - (`$scroll`.getValue() as java.lang.Number).floatValue()) * `$this$graphicsLayer`.toPx-0680j_4(Dp.constructor-impl((float)30))
   );
   `$this$graphicsLayer`.setAlpha(if (dist <= 1.0F) 1.0F - 0.55F * dist else RangesKt.coerceAtLeast(0.45F - 0.45F * (dist - 1.0F), 0.0F));
   val var6: Float = 1.0F - 0.2F * Math.min(dist, 1.0F);
   `$this$graphicsLayer`.setScaleX(var6);
   `$this$graphicsLayer`.setScaleY(var6);
   `$this$graphicsLayer`.setTransformOrigin-__ExYCQ(TransformOriginKt.TransformOrigin(0.0F, 0.5F));
   return Unit.INSTANCE;
}

fun `LyricRow$lambda$2$0$0`(`$ui`: IslandUiState): Float {
   return if (`$ui`.getSweepOn()) `$ui`.getSweep() else 1.0F;
}

fun `LyricRow$lambda$3`(`$this_LyricRow`: BoxScope, `$i`: Int, `$ui`: IslandUiState, `$scroll`: State, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   LyricRow(`$this_LyricRow`, `$i`, `$ui`, `$scroll`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `ToastContent$lambda$1`(`$ui`: IslandUiState, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ToastContent(`$ui`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `VolumeContent$lambda$1`(`$ui`: IslandUiState, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   VolumeContent(`$ui`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `VolumeBar$lambda$0$0$0`(`$ui`: IslandUiState, `$this$Canvas`: DrawScope): Unit {
   val th: Float = MathKt.roundToInt(4.0F * `$this$Canvas`.getDensity());
   val top: Float = MathKt.roundToInt((java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - th) / 2.0F);
   val var18: Long = CornerRadius.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(th / 2.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(th / 2.0F) and 4294967295L
   );
   val var20: IslandPalette = IslandTheme.INSTANCE.getP();
   DrawScope.drawRoundRect-u-Aw5IA$default(
      `$this$Canvas`,
      Color.copy-wmQWz5c$default(var20.getInk-0d7_KjU(), var20.getTrackAlpha() + 0.02F, 0.0F, 0.0F, 0.0F, 14, null),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(top) and 4294967295L),
      Size.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            th
         ) and 4294967295L
      ),
      var18,
      null,
      0.0F,
      null,
      0,
      240,
      null
   );
   val var23: Float = MathKt.roundToInt(
      java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) * RangesKt.coerceIn(`$ui`.getVolume(), 0.0F, 1.0F)
   );
   if (var23 > 0.0F) {
      DrawScope.drawRoundRect-u-Aw5IA$default(
         `$this$Canvas`,
         var20.getInk-0d7_KjU(),
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(top) and 4294967295L),
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(var23) shl 32 or (long)java.lang.Float.floatToRawIntBits(th) and 4294967295L),
         var18,
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
   }

   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$Canvas`,
      var20.getInk-0d7_KjU(),
      5.0F * `$this$Canvas`.getDensity(),
      Offset.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(RangesKt.coerceIn(var23, 0.0F, java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            top + th / 2.0F
         ) and 4294967295L
      ),
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
   return Unit.INSTANCE;
}

fun `VolumeBar$lambda$1`(`$ui`: IslandUiState, `$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   VolumeBar(`$ui`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `InlineVolume$lambda$1`(`$ui`: IslandUiState, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   InlineVolume(`$ui`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `MenuContent$lambda$0$0$0`(`$act`: IslandActions): Unit {
   `$act`.getMenuSettings().invoke();
   return Unit.INSTANCE;
}

fun `MenuContent$lambda$0$1$0`(`$act`: IslandActions): Unit {
   `$act`.getHideUntilNext().invoke();
   return Unit.INSTANCE;
}

fun `MenuContent$lambda$1`(`$act`: IslandActions, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   MenuContent(`$act`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `MenuRow$lambda$4`(
   `$act`: IslandActions, `$icon`: IslandIcon, `$text`: java.lang.String, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   MenuRow(`$act`, `$icon`, `$text`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$HitButton$lambda$4`(`$pressed$delegate`: MutableState, var1: Boolean) {
   HitButton$lambda$4(`$pressed$delegate`, var1);
}

@JvmSynthetic
fun `access$PlayButton$lambda$4`(`$pressed$delegate`: MutableState, var1: Boolean) {
   PlayButton$lambda$4(`$pressed$delegate`, var1);
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      var var0: IntArray = new int[IslandSurface.values().length];

      try {
         var0[IslandSurface.COMPACT.ordinal()] = 1;
      } catch (var12: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.LINE.ordinal()] = 2;
      } catch (var11: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.MUSIC.ordinal()] = 3;
      } catch (var10: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.LYRICS.ordinal()] = 4;
      } catch (var9: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.TOAST.ordinal()] = 5;
      } catch (var8: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.VOLUME.ordinal()] = 6;
      } catch (var7: NoSuchFieldError) {
      }

      try {
         var0[IslandSurface.MENU.ordinal()] = 7;
      } catch (var6: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
      var0 = new int[IslandProgressStyle.values().length];

      try {
         var0[IslandProgressStyle.TEBAL.ordinal()] = 1;
      } catch (var5: NoSuchFieldError) {
      }

      try {
         var0[IslandProgressStyle.TITIK.ordinal()] = 2;
      } catch (var4: NoSuchFieldError) {
      }

      $EnumSwitchMapping$1 = var0;
      var0 = new int[IslandToastKind.values().length];

      try {
         var0[IslandToastKind.SLEEP.ordinal()] = 1;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[IslandToastKind.DOWNLOAD.ordinal()] = 2;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$2 = var0;
   }
}
