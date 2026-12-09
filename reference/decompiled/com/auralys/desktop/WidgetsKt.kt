package com.auralys.desktop

import androidx.compose.animation.AnimatedVisibilityKt
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.CrossfadeKt
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SingleValueAnimationKt
import androidx.compose.animation.core.AnimateAsStateKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.DurationBasedAnimationSpec
import androidx.compose.animation.core.EasingKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.InfiniteTransition
import androidx.compose.animation.core.InfiniteTransitionKt
import androidx.compose.animation.core.RepeatMode
import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.ClickableKt
import androidx.compose.foundation.HoverableKt
import androidx.compose.foundation.ScrollKt
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.TooltipArea_desktopKt
import androidx.compose.foundation.TooltipPlacement
import androidx.compose.foundation.TooltipPlacement.CursorPoint
import androidx.compose.foundation.gestures.DragGestureDetectorKt
import androidx.compose.foundation.gestures.TapGestureDetectorKt
import androidx.compose.foundation.interaction.HoverInteractionKt
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.InteractionSourceKt
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteractionKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.OffsetKt
import androidx.compose.foundation.layout.PaddingKt
import androidx.compose.foundation.layout.RowKt
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.RowScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.foundation.layout.SpacerKt
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.foundation.text.BasicTextFieldKt
import androidx.compose.foundation.text.KeyboardActionScope
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.IconKt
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
import androidx.compose.runtime.IntState
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment.Vertical
import androidx.compose.ui.draw.AlphaKt
import androidx.compose.ui.draw.BlurKt
import androidx.compose.ui.draw.BlurredEdgeTreatment
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.focus.FocusChangedModifierKt
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.FocusRequesterModifierKt
import androidx.compose.ui.focus.FocusState
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SkiaBackedPath_skikoKt
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.Brush.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.PointerInputEventHandler
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.LayoutCoordinatesKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt
import androidx.compose.ui.layout.OnRemeasuredModifierKt
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import coil3.compose.SingletonAsyncImageKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.math.MathKt
import kotlin.reflect.KFunction
import kotlinx.coroutines.CoroutineScope

@Composable
@ComposableInferredTarget(scheme = "[0[0]]")
@FunctionKeyMeta(key = 506762198, startOffset = 5107, endOffset = 5345)
public fun Reveal(visible: Boolean, modifier: Modifier = ..., enter: EnterTransition, exit: ExitTransition, content: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(506762198);
   ComposerKt.sourceInformation(`$composer`, "C(Reveal)N(visible,modifier,enter,exit,content)124@5330L13,124@5279L64:Widgets.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(visible)) 4 else 2);
   }

   if ((var7 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(enter)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(exit)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 16384 else 8192;
   }

   if (`$composer`.shouldExecute((`$dirty` and 9363) != 9362, `$dirty` and 1)) {
      if ((var7 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(506762198, `$dirty`, -1, "com.auralys.desktop.Reveal (Widgets.kt:123)");
      }

      AnimatedVisibilityKt.AnimatedVisibility(
         visible,
         modifier,
         enter,
         exit,
         null,
         ComposableLambdaKt.rememberComposableLambda(-985384274, true, WidgetsKt::Reveal$lambda$0, `$composer`, 54) as Function3,
         `$composer`,
         196608 or 14 and `$dirty` or 112 and `$dirty` or 896 and `$dirty` or 7168 and `$dirty`,
         16
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(WidgetsKt::Reveal$lambda$1);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = 930546464, startOffset = 5437, endOffset = 5902)
public fun Tip(text: String, content: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(930546464);
   ComposerKt.sourceInformation(`$composer`, "C(Tip)N(text,content)132@5529L221,131@5498L402:Widgets.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(text)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(content)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(930546464, `$dirty`, -1, "com.auralys.desktop.Tip (Widgets.kt:130)");
      }

      TooltipArea_desktopKt.TooltipArea(
         ComposableLambdaKt.rememberComposableLambda(-1594468571, true, WidgetsKt::Tip$lambda$0, `$composer`, 54) as Function2,
         null,
         550,
         (
            new CursorPoint(
               DpOffset.constructor-impl(
                  (long)java.lang.Float.floatToRawIntBits(Dp.constructor-impl((float)0)) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                     Dp.constructor-impl((float)18)
                  ) and 4294967295L
               ),
               null,
               0.0F,
               6,
               null
            )
         ) as TooltipPlacement,
         content,
         `$composer`,
         390 or CursorPoint.$stable shl 9 or '\ue000' and `$dirty` shl 9,
         2
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var20: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var20 != null) {
      var20.updateScope(WidgetsKt::Tip$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1438725257, startOffset = 6117, endOffset = 7027)
public fun IconBtn(
   icon: ImageVector,
   description: String,
   onClick: () -> Unit,
   modifier: Modifier = ...,
   tint: Color? = ...,
   size: Dp = ...,
   iconSize: Dp = ...,
   enabled: Boolean = ...,
   active: Boolean = ...
) {
   `$composer` = `$composer`.startRestartGroup(-1438725257);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(IconBtn)N(icon,description,onClick,modifier,tint:c#ui.graphics.Color,size:c#ui.unit.Dp,iconSize:c#ui.unit.Dp,enabled,active)158@6398L7,159@6422L70,160@6514L511,160@6497L528:Widgets.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(icon)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(description)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 256 else 128;
   }

   if ((var11 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if ((var11 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(tint)) 16384 else 8192;
   }

   if ((var11 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(size)) 131072 else 65536;
   }

   if ((var11 and 64) != 0) {
      `$dirty` |= 1572864;
   } else if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changed(iconSize)) 1048576 else 524288;
   }

   if ((var11 and 128) != 0) {
      `$dirty` |= 12582912;
   } else if ((`$changed` and 12582912) == 0) {
      `$dirty` |= if (`$composer`.changed(enabled)) 8388608 else 4194304;
   }

   if ((var11 and 256) != 0) {
      `$dirty` |= 100663296;
   } else if ((`$changed` and 100663296) == 0) {
      `$dirty` |= if (`$composer`.changed(active)) 67108864 else 33554432;
   }

   if (`$composer`.shouldExecute((`$dirty` and 38347923) != 38347922, `$dirty` and 1)) {
      if ((var11 and 8) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var11 and 16) != 0) {
         tint = null;
      }

      if ((var11 and 32) != 0) {
         size = Dp.constructor-impl((float)38);
      }

      if ((var11 and 64) != 0) {
         iconSize = Dp.constructor-impl((float)21);
      }

      if ((var11 and 128) != 0) {
         enabled = true;
      }

      if ((var11 and 256) != 0) {
         active = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1438725257, `$dirty`, -1, "com.auralys.desktop.IconBtn (Widgets.kt:157)");
      }

      val var23: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var18: Any = `$composer`.consume(var23);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      Tip(
         description,
         ComposableLambdaKt.rememberComposableLambda(-1249329784, true, WidgetsKt::IconBtn_XW89MRY$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48 or 14 and `$dirty` shr 3
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(WidgetsKt::IconBtn_XW89MRY$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -122783712, startOffset = 7146, endOffset = 8618)
public fun Pill(
   label: String,
   onClick: () -> Unit,
   modifier: Modifier = ...,
   icon: ImageVector? = ...,
   filled: Boolean = ...,
   enabled: Boolean = ...,
   danger: Boolean = ...
) {
   `$composer` = `$composer`.startRestartGroup(-122783712);
   ComposerKt.sourceInformation(`$composer`, "C(Pill)N(label,onClick,modifier,icon,filled,enabled,danger)185@7382L7,186@7406L71,195@7699L917:Widgets.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(label)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if ((var9 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if ((var9 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(icon)) 2048 else 1024;
   }

   if ((var9 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(filled)) 16384 else 8192;
   }

   if ((var9 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(enabled)) 131072 else 65536;
   }

   if ((var9 and 64) != 0) {
      `$dirty` |= 1572864;
   } else if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changed(danger)) 1048576 else 524288;
   }

   if (`$composer`.shouldExecute((`$dirty` and 599187) != 599186, `$dirty` and 1)) {
      if ((var9 and 4) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var9 and 8) != 0) {
         icon = null;
      }

      if ((var9 and 16) != 0) {
         filled = false;
      }

      if ((var9 and 32) != 0) {
         enabled = true;
      }

      if ((var9 and 64) != 0) {
         danger = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-122783712, `$dirty`, -1, "com.auralys.desktop.Pill (Widgets.kt:184)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var var16: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = var16 as Skin;
      val var52: Touch = MotionKt.rememberTouch(onClick, enabled, 1.02F, 0.96F, null, `$composer`, 3456 or 14 and `$dirty` shr 3 or 112 and `$dirty` shr 12, 16);
      val shape: RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape(50);
      val var53: Long = if (!enabled)
         skin.getFaint-0d7_KjU()
         else
         (if (filled) skin.getOnInk-0d7_KjU() else (if (danger) skin.getDanger-0d7_KjU() else skin.getText-0d7_KjU()));
      val var10000: Modifier = SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)40)).then(var52.getModifier());
      val var10001: Modifier;
      if (filled && enabled) {
         `$composer`.startReplaceGroup(1463264418);
         `$composer`.endReplaceGroup();
         var10001 = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(Modifier.Companion as Modifier, shape as Shape),
            Color.copy-wmQWz5c$default(skin.getInk-0d7_KjU(), if (var52.getHovered()) 0.88F else 1.0F, 0.0F, 0.0F, 0.0F, 14, null),
            null,
            2,
            null
         );
      } else if (filled) {
         `$composer`.startReplaceGroup(1463407886);
         `$composer`.endReplaceGroup();
         var10001 = BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(Modifier.Companion as Modifier, shape as Shape), skin.getSheet3-0d7_KjU(), null, 2, null
         );
      } else {
         `$composer`.startReplaceGroup(1463498406);
         ComposerKt.sourceInformation(`$composer`, "205@8119L63");
         val var55: Modifier = SurfacesKt.surface(
            ClipKt.clip(Modifier.Companion as Modifier, shape as Shape), Surf.Control, shape as Shape, false, var52.getHovered() && enabled, `$composer`, 48, 4
         );
         `$composer`.endReplaceGroup();
         var10001 = var55;
      }

      var16 = PaddingKt.padding-VpY3zN4$default(var10000.then(var10001), Dp.constructor-impl((float)20), 0.0F, 2, null);
      val var57: Vertical = Alignment.Companion.getCenterVertically();
      val `horizontalArrangement$iv`: Horizontal = Arrangement.INSTANCE.getCenter() as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(`horizontalArrangement$iv`, var57, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, (Modifier)var16);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$Pill_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 920869358, "C215@8529L81:Widgets.kt#31dvcs");
      if (icon != null) {
         `$composer`.startReplaceGroup(920883865);
         ComposerKt.sourceInformation(`$composer`, "212@8401L68,213@8482L28");
         IconKt.Icon-ww6aTOc(
            icon,
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)19)),
            var53,
            `$composer`,
            432 or 14 and `$dirty` shr 9,
            0
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(921011678);
         `$composer`.endReplaceGroup();
      }

      TextKt.Text-Nvy7gAk(
         label,
         null,
         var53,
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
         T.INSTANCE.getButton(),
         `$composer`,
         14 and `$dirty`,
         27648,
         106490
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

   val var65: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var65 != null) {
      var65.updateScope(WidgetsKt::Pill$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 969817828, startOffset = 8711, endOffset = 9515)
public fun Chip(label: String, selected: Boolean, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(969817828);
   ComposerKt.sourceInformation(`$composer`, "C(Chip)N(label,selected,onClick)222@8802L7,223@8826L62,225@8944L119,226@9068L445:Widgets.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(label)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(selected)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(969817828, `$dirty`, -1, "com.auralys.desktop.Chip (Widgets.kt:221)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `contentAlignment$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `contentAlignment$iv` as Skin;
      val var42: Touch = MotionKt.rememberTouch(onClick, false, 1.03F, 0.95F, null, `$composer`, 3456 or 14 and `$dirty` shr 6, 18);
      val var46: Modifier = PaddingKt.padding-VpY3zN4$default(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)32)).then(var42.getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape(50) as Shape
            ),
            Chip$lambda$0(
               SingleValueAnimationKt.animateColorAsState-euL9pac(
                  if (selected) skin.getInk-0d7_KjU() else (if (var42.getHovered()) skin.getSheet3-0d7_KjU() else skin.getSheetAlt-0d7_KjU()),
                  AnimationSpecKt.tween$default(140, 0, null, 6, null) as AnimationSpec,
                  null,
                  null,
                  `$composer`,
                  48,
                  12
               )
            ),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)16),
         0.0F,
         2,
         null
      );
      `contentAlignment$iv` = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy((Alignment)`contentAlignment$iv`, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$Chip_u24lambda_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1214323257, "C236@9399L108:Widgets.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         label,
         null,
         if (selected) skin.getOnInk-0d7_KjU() else skin.getText-0d7_KjU(),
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
         T.INSTANCE.getChip(),
         `$composer`,
         14 and `$dirty`,
         27648,
         106490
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

   val var51: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var51 != null) {
      var51.updateScope(WidgetsKt::Chip$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -223642190, startOffset = 9642, endOffset = 11752)
public fun Tabs(labels: List<String>, selected: Int, onSelect: (Int) -> Unit, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-223642190);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(Tabs)N(labels,selected,onSelect,modifier)243@9771L7,244@9795L57,246@9899L83,247@9996L84,249@10225L21,250@10274L85,250@10251L108,251@10364L1386:Widgets.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(labels) else `$composer`.changedInstance(labels))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(selected)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onSelect)) 256 else 128;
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
         ComposerKt.traceEventStart(-223642190, `$dirty`, -1, "com.auralys.desktop.Tabs (Widgets.kt:242)");
      }

      val spots: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var scroll: ScrollState = (ScrollState)`$composer`.consume(spots);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = scroll as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -171774837, "CC(remember):Widgets.kt#9igjgp");
      var `modifier$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`modifier$iv` === Composer.Companion.getEmpty()) {
         val var152: Any = SnapshotStateKt.mutableStateMapOf();
         `$composer`.updateRememberedValue(var152);
         var10000 = var152;
      } else {
         var10000 = `modifier$iv`;
      }

      val target: SnapshotStateMap = var10000 as SnapshotStateMap;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var143: SnapshotStateMap = target;
      val var144: Pair = target.get(selected) as Pair;
      val var145: State = AnimateAsStateKt.animateFloatAsState(
         if (var144 != null) (var144.getFirst() as java.lang.Number).floatValue() else 0.0F,
         (
            if (MotionKt.animated())
               Motion.INSTANCE.getSoft() as FiniteAnimationSpec
               else
               AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec
         ) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      val var147: State = AnimateAsStateKt.animateFloatAsState(
         if (var144 != null) (var144.getSecond() as java.lang.Number).floatValue() else 0.0F,
         (
            if (MotionKt.animated())
               Motion.INSTANCE.getSoft() as FiniteAnimationSpec
               else
               AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec
         ) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      scroll = ScrollKt.rememberScrollState(0, `$composer`, 0, 1);
      var10000 = var144;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -171759481, "CC(remember):Widgets.kt#9igjgp");
      val var153: Boolean = `$composer`.changed(var144) or `$composer`.changed(scroll);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      var var201: Any;
      if (!var153 && `it$ivx` != Composer.Companion.getEmpty()) {
         var201 = `it$ivx`;
      } else {
         var201 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var144, scroll, null) {
            Object L$0;
            int label;

            {
               super(2, `$completionx`);
               this.$target = `$target`;
               this.$scroll = `$scroll`;
            }

            public final Object invokeSuspend(Object $result) {
               val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (this.$target != null) {
                        val var2: Pair = this.$target;
                        val var3: ScrollState = this.$scroll;
                        val var10001: Int = RangesKt.coerceAtLeast((int)((this.$target.getFirst() as java.lang.Number).floatValue() - 48.0F), 0);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(var2);
                        this.label = 1;
                        if (ScrollState.animateScrollTo$default(var3, var10001, null, this, 2, null) === var6) {
                           return var6;
                        }
                     }
                     break;
                  case 1:
                     val it: Pair = this.L$0 as Pair;
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$target, this.$scroll, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         var10000 = var144;
         `$composer`.updateRememberedValue(var201);
         var201 = var201;
      }

      `modifier$iv` = var201 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`modifier$iv`, `$composer`, 0);
      val var155: Int = 14 and `$dirty` shr 9;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var157: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and var155 shl 3;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var157, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and var155 shr 6;
      val `$this$Tabs_u24lambda_u244`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -508162241, "C252@10388L96,253@10493L1251:Widgets.kt#31dvcs");
      BoxKt.Box(
         BackgroundKt.background-bw27NRU$default(
            SizeKt.height-3ABfNKs(
               SizeKt.fillMaxWidth$default(
                  `$this$Tabs_u24lambda_u244`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomStart()), 0.0F, 1, null
               ),
               Dp.constructor-impl((float)1)
            ),
            skin.getHairline-0d7_KjU(),
            null,
            2,
            null
         ),
         `$composer`,
         0
      );
      val var158: Modifier = ScrollKt.horizontalScroll$default(Modifier.Companion as Modifier, scroll, false, null, false, 14, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var158);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$Tabs_u24lambda_u244_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1555280182, "C254@10546L796:Widgets.kt#31dvcs");
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `$this$dp$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `$this$dp$iv`);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$Tabs_u24lambda_u244_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1847638674, "C:Widgets.kt#31dvcs");
      `$composer`.startReplaceGroup(1722169450);
      ComposerKt.sourceInformation(`$composer`, "*256@10650L15,256@10636L50,261@10888L65,257@10707L603");
      val `$this$forEachIndexed$iv`: java.lang.Iterable = labels;
      var `index$iv`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var103: Int = `index$iv`++;
         if (var103 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val label: java.lang.String = `item$iv` as java.lang.String;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -542531890, "CC(remember):Widgets.kt#9igjgp");
         var `invalid$ivx`: Boolean = (`$dirty` and 896) == 256 or `$composer`.changed(var103);
         var `$changed$ivxxxx`: Any = `$composerx`.rememberedValue();
         if (!`invalid$ivx` && `$changed$ivxxxx` != Composer.Companion.getEmpty()) {
            var10000 = `$changed$ivxxxx`;
         } else {
            val `modifier$iv$iv`: Any = WidgetsKt::Tabs$lambda$4$0$0$0$0$0;
            `$composerx`.updateRememberedValue(`modifier$iv$iv`);
            var10000 = `modifier$iv$iv`;
         }

         val `modifier$ivx`: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         val touch: Touch = MotionKt.rememberTouch(`modifier$ivx`, false, 0.0F, 0.97F, null, `$composerx`, 3072, 22);
         var10000 = SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)42)).then(touch.getModifier());
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -542524224, "CC(remember):Widgets.kt#9igjgp");
         `invalid$ivx` = `$composerx`.changed(var103);
         `$changed$ivxxxx` = `$composerx`.rememberedValue();
         if (!`invalid$ivx` && `$changed$ivxxxx` != Composer.Companion.getEmpty()) {
            var201 = `$changed$ivxxxx`;
         } else {
            var201 = WidgetsKt::Tabs$lambda$4$0$0$0$1$0;
            `$composerx`.updateRememberedValue(var201);
            var201 = var201;
         }

         val var186: Function1 = var201 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         val var188: Modifier = PaddingKt.padding-VpY3zN4$default(
            OnGloballyPositionedModifierKt.onGloballyPositioned((Modifier)var10000, var186), Dp.constructor-impl((float)16), 0.0F, 2, null
         );
         val var174: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var174, false);
         val `$changed$iv$ivxxx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivxxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivxxx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, var188);
         val `factory$iv$iv$ivxxx`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `$changed$iv$iv$ivxxx`: Int = 6 or 896 and `$changed$iv$ivxxx` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composerx`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composerx`.startReusableNode();
         if (`$composerx`.getInserting()) {
            `$composerx`.createNode(`factory$iv$iv$ivxxx`);
         } else {
            `$composerx`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivxxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composerx`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `measurePolicy$ivxxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxxx`, `localMap$iv$ivxxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxxx`, `compositeKeyHash$iv$ivxxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxxx`, `materialized$iv$ivxxx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivxxxxx`: Int = 14 and `$changed$iv$iv$ivxxx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxxxx`: Int = 6 or 112 and 48 shr 6;
         val `$this$Tabs_u24lambda_u244_u240_u240_u240_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 839548247, "C265@11121L167:Widgets.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            label,
            null,
            if (var103 == selected)
               skin.getText-0d7_KjU()
               else
               (if (touch.getHovered()) Color.copy-wmQWz5c$default(skin.getText-0d7_KjU(), 0.8F, 0.0F, 0.0F, 0.0F, 14, null) else skin.getMuted-0d7_KjU()),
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
            `$composerx`,
            0,
            27648,
            106490
         );
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         `$composerx`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
      }

      `$composerx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (var144 == null) {
         `$composer`.startReplaceGroup(-1554138515);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1554483514);
         ComposerKt.sourceInformation(`$composer`, "273@11513L32,274@11595L7,270@11393L327");
         var10000 = `$this$Tabs_u24lambda_u244_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getBottomStart());
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1612427445, "CC(remember):Widgets.kt#9igjgp");
         val `invalid$ivxx`: Boolean = `$composer`.changed(var145);
         var `it$ivxxx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivxx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
            var201 = `it$ivxxx`;
         } else {
            var201 = WidgetsKt::Tabs$lambda$4$0$1$0;
            `$composer`.updateRememberedValue(var201);
            var201 = var201;
         }

         val var164: Function1 = var201 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var10000 = OffsetKt.offset((Modifier)var10000, var164);
         val var165: CompositionLocal = CompositionLocalsKt.getLocalDensity() as CompositionLocal;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         `it$ivxxx` = `$composer`.consume(var165);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.height-3ABfNKs(
                  SizeKt.width-3ABfNKs((Modifier)var10000, Dp.box-impl((`it$ivxxx` as Density).toDp-u2uoSUM(Tabs$lambda$2(var147))).unbox-impl()),
                  Dp.constructor-impl((float)2)
               ),
               skin.getInk-0d7_KjU(),
               null,
               2,
               null
            ),
            `$composer`,
            0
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

   val var200: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var200 != null) {
      var200.updateScope(WidgetsKt::Tabs$lambda$5);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1133215814, startOffset = 11873, endOffset = 13810)
public fun Segmented(labels: List<String>, selected: Int, onSelect: (Int) -> Unit, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-1133215814);
   ComposerKt.sourceInformation(
      `$composer`, "C(Segmented)N(labels,selected,onSelect,modifier)286@12007L7,287@12031L57,289@12135L83,290@12232L84,293@12404L1404:Widgets.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(labels) else `$composer`.changedInstance(labels))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(selected)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onSelect)) 256 else 128;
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
         ComposerKt.traceEventStart(-1133215814, `$dirty`, -1, "com.auralys.desktop.Segmented (Widgets.kt:285)");
      }

      val spots: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var track: RoundedCornerShape = (RoundedCornerShape)`$composer`.consume(spots);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = track as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1901301043, "CC(remember):Widgets.kt#9igjgp");
      var thumb: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (thumb === Composer.Companion.getEmpty()) {
         val var131: Any = SnapshotStateKt.mutableStateMapOf();
         `$composer`.updateRememberedValue(var131);
         var10000 = var131;
      } else {
         var10000 = thumb;
      }

      val target: SnapshotStateMap = var10000 as SnapshotStateMap;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var117: SnapshotStateMap = target;
      val var118: Pair = target.get(selected) as Pair;
      val var119: State = AnimateAsStateKt.animateFloatAsState(
         if (var118 != null) (var118.getFirst() as java.lang.Number).floatValue() else 0.0F,
         (
            if (MotionKt.animated())
               Motion.INSTANCE.getSnap() as FiniteAnimationSpec
               else
               AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec
         ) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      val var121: State = AnimateAsStateKt.animateFloatAsState(
         if (var118 != null) (var118.getSecond() as java.lang.Number).floatValue() else 0.0F,
         (
            if (MotionKt.animated())
               Motion.INSTANCE.getSnap() as FiniteAnimationSpec
               else
               AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec
         ) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      track = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)11));
      thumb = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)9));
      val var130: Modifier = PaddingKt.padding-3ABfNKs(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)36)), track as Shape), skin.getSheetAlt-0d7_KjU(), null, 2, null
         ),
         Dp.constructor-impl((float)3)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var130);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$Segmented_u24lambda_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1954877389, "C305@13116L686:Widgets.kt#31dvcs");
      if (var118 == null) {
         `$composer`.startReplaceGroup(-1954309842);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1954879715);
         ComposerKt.sourceInformation(`$composer`, "297@12586L32,298@12664L7,295@12528L569");
         var10000 = Modifier.Companion as Modifier;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1045319764, "CC(remember):Widgets.kt#9igjgp");
         val `verticalAlignment$iv`: Boolean = `$composer`.changed(var119);
         var `$changed$ivx`: Any = `$composer`.rememberedValue();
         var var181: Any;
         if (!`verticalAlignment$iv` && `$changed$ivx` != Composer.Companion.getEmpty()) {
            var181 = `$changed$ivx`;
         } else {
            var181 = WidgetsKt::Segmented$lambda$3$0$0;
            `$composer`.updateRememberedValue(var181);
            var181 = var181;
         }

         val `modifier$iv`: Function1 = var181 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var10000 = OffsetKt.offset((Modifier)var10000, `modifier$iv`);
         val var149: CompositionLocal = CompositionLocalsKt.getLocalDensity() as CompositionLocal;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         `$changed$ivx` = `$composer`.consume(var149);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         BoxKt.Box(
            BackgroundKt.background-bw27NRU(
                  SurfacesKt.softShadow-egsonGA(
                     SizeKt.height-3ABfNKs(
                        SizeKt.width-3ABfNKs((Modifier)var10000, Dp.box-impl((`$changed$ivx` as Density).toDp-u2uoSUM(Segmented$lambda$2(var121))).unbox-impl()),
                        Dp.constructor-impl((float)30)
                     ),
                     Dp.constructor-impl((float)2),
                     thumb as Shape,
                     Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.06F, 0.0F, 0.0F, 0.0F, 14, null),
                     Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.14F, 0.0F, 0.0F, 0.0F, 14, null)
                  ),
                  if (skin.getDark())
                     Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.14F, 0.0F, 0.0F, 0.0F, 14, null)
                     else
                     skin.getSheet-0d7_KjU(),
                  thumb as Shape
               )
               .then(
                  if (skin.getDark())
                     BorderKt.border-xT4_qwU(
                        Modifier.Companion as Modifier,
                        Dp.constructor-impl((float)0.8),
                        Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null),
                        thumb as Shape
                     )
                     else
                     Modifier.Companion as Modifier
               ),
            `$composer`,
            0
         );
         `$composer`.endReplaceGroup();
      }

      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val var152: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var152);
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
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$Segmented_u24lambda_u243_u242`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -230839711, "C:Widgets.kt#31dvcs");
      `$composer`.startReplaceGroup(408195771);
      ComposerKt.sourceInformation(`$composer`, "*307@13212L15,307@13198L50,312@13430L65,308@13265L513");
      val `$this$forEachIndexed$iv`: java.lang.Iterable = labels;
      var `index$iv`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var79: Int = `index$iv`++;
         if (var79 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val label: java.lang.String = `item$iv` as java.lang.String;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -2099172487, "CC(remember):Widgets.kt#9igjgp");
         var `propagateMinConstraints$iv`: Boolean = (`$dirty` and 896) == 256 or `$composer`.changed(var79);
         var `$changed$ivxx`: Any = `$composerx`.rememberedValue();
         if (!`propagateMinConstraints$iv` && `$changed$ivxx` != Composer.Companion.getEmpty()) {
            var10000 = `$changed$ivxx`;
         } else {
            val `modifier$iv$iv`: Any = WidgetsKt::Segmented$lambda$3$2$0$0$0;
            `$composerx`.updateRememberedValue(`modifier$iv$iv`);
            var10000 = `modifier$iv$iv`;
         }

         val `modifier$iv`: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         var10000 = SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)30))
            .then(MotionKt.rememberTouch(`modifier$iv`, false, 0.0F, 0.97F, null, `$composerx`, 3072, 22).getModifier());
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -2099165461, "CC(remember):Widgets.kt#9igjgp");
         `propagateMinConstraints$iv` = `$composerx`.changed(var79);
         `$changed$ivxx` = `$composerx`.rememberedValue();
         var var185: Any;
         if (!`propagateMinConstraints$iv` && `$changed$ivxx` != Composer.Companion.getEmpty()) {
            var185 = `$changed$ivxx`;
         } else {
            var185 = WidgetsKt::Segmented$lambda$3$2$0$1$0;
            `$composerx`.updateRememberedValue(var185);
            var185 = var185;
         }

         val var166: Function1 = var185 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         val var168: Modifier = PaddingKt.padding-VpY3zN4$default(
            OnGloballyPositionedModifierKt.onGloballyPositioned((Modifier)var10000, var166), Dp.constructor-impl((float)14), 0.0F, 2, null
         );
         val var154: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var154, false);
         val `$changed$iv$ivxx`: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, var168);
         val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `$changed$iv$iv$ivxx`: Int = 6 or 896 and `$changed$iv$ivxx` shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composerx`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composerx`.startReusableNode();
         if (`$composerx`.getInserting()) {
            `$composerx`.createNode(`factory$iv$iv$ivxx`);
         } else {
            `$composerx`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivxx`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composerx`);
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
         );
         androidx.compose.runtime.Updater.set-impl(
            `$this$Layout_u24lambda_u240$iv$ivxx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
         );
         androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivxx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$ivxxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedxxx`: Int = 6 or 112 and 48 shr 6;
         val `$this$Segmented_u24lambda_u243_u242_u240_u242`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -2100182962, "C316@13647L113:Widgets.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            label,
            null,
            if (var79 == selected) skin.getText-0d7_KjU() else skin.getMuted-0d7_KjU(),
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
            T.INSTANCE.getChip(),
            `$composerx`,
            0,
            27648,
            106490
         );
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         `$composerx`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
      }

      `$composerx`.endReplaceGroup();
      ComposerKt.sourceInformationMarkerEnd(`$composerx`);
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

   val var180: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var180 != null) {
      var180.updateScope(WidgetsKt::Segmented$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1143982603, startOffset = 13918, endOffset = 14887)
public fun AuralysSwitch(checked: Boolean, onChange: (Boolean) -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-1143982603);
   ComposerKt.sourceInformation(
      `$composer`, "C(AuralysSwitch)N(checked,onChange)326@14010L7,327@14048L22,327@14034L57,328@14109L81,329@14207L87,330@14299L586:Widgets.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(checked)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onChange)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1143982603, `$dirty`, -1, "com.auralys.desktop.AuralysSwitch (Widgets.kt:325)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `contentAlignment$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `contentAlignment$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 144350475, "CC(remember):Widgets.kt#9igjgp");
      val var44: Boolean = (`$dirty` and 112) == 32 or (`$dirty` and 14) == 4;
      val `propagateMinConstraints$iv`: Any = `$composer`.rememberedValue();
      val var10000: Any;
      if (!var44 && `propagateMinConstraints$iv` != Composer.Companion.getEmpty()) {
         var10000 = `propagateMinConstraints$iv`;
      } else {
         val `$i$f$Box`: Any = WidgetsKt::AuralysSwitch$lambda$0$0;
         `$composer`.updateRememberedValue(`$i$f$Box`);
         var10000 = `$i$f$Box`;
      }

      val `track$delegate`: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var41: Touch = MotionKt.rememberTouch(`track$delegate`, false, 0.0F, 0.96F, null, `$composer`, 3072, 22);
      val var42: State = SingleValueAnimationKt.animateColorAsState-euL9pac(
         if (checked) skin.getInk-0d7_KjU() else skin.getSheet3-0d7_KjU(),
         AnimationSpecKt.tween$default(260, 0, null, 6, null) as AnimationSpec,
         null,
         null,
         `$composer`,
         48,
         12
      );
      val var43: State = AnimateAsStateKt.animateFloatAsState(
         if (checked) 1.0F else 0.0F,
         (
            if (MotionKt.animated())
               Motion.INSTANCE.getSnap() as FiniteAnimationSpec
               else
               AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec
         ) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      val var48: Modifier = PaddingKt.padding-3ABfNKs(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.size-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)52), Dp.constructor-impl((float)32)).then(var41.getModifier()),
               RoundedCornerShapeKt.getCircleShape() as Shape
            ),
            AuralysSwitch$lambda$1(var42),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)4)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var48);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$AuralysSwitch_u24lambda_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1327393053, "C338@14510L369:Widgets.kt#31dvcs");
      BoxKt.Box(
         BackgroundKt.background-bw27NRU(
            SurfacesKt.softShadow-egsonGA(
               SizeKt.size-3ABfNKs(
                  OffsetKt.offset-VpY3zN4$default(
                     Modifier.Companion as Modifier, Dp.constructor-impl(Dp.constructor-impl((float)20) * AuralysSwitch$lambda$2(var43)), 0.0F, 2, null
                  ),
                  Dp.constructor-impl((float)24)
               ),
               Dp.constructor-impl((float)1),
               RoundedCornerShapeKt.getCircleShape() as Shape,
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.12F, 0.0F, 0.0F, 0.0F, 14, null),
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null)
            ),
            if (checked) skin.getOnInk-0d7_KjU() else (if (skin.getDark()) ColorKt.Color(4292467939L) else Color.Companion.getWhite-0d7_KjU()),
            RoundedCornerShapeKt.getCircleShape() as Shape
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

   val var68: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var68 != null) {
      var68.updateScope(WidgetsKt::AuralysSwitch$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1720621473, startOffset = 15273, endOffset = 19817)
public fun AuralysSlider(
   value: Float,
   onValueChange: (Float) -> Unit,
   modifier: Modifier = ...,
   onValueChangeFinished: (() -> Unit)? = ...,
   enabled: Boolean = ...,
   waving: Boolean = ...,
   wavy: Boolean = ...
) {
   `$composer` = `$composer`.startRestartGroup(-1720621473);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(AuralysSlider)N(value,onValueChange,modifier,onValueChangeFinished,enabled,waving,wavy)364@15561L7,365@15586L33,366@15640L34,367@15692L39,368@15758L25,369@15801L69,370@15892L87,381@16589L35,382@16645L43,386@16769L37,388@16873L210,395@17106L734,383@16693L3122:Widgets.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(value)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onValueChange)) 32 else 16;
   }

   if ((var9 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 256 else 128;
   }

   if ((var9 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onValueChangeFinished)) 2048 else 1024;
   }

   if ((var9 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(enabled)) 16384 else 8192;
   }

   if ((var9 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(waving)) 131072 else 65536;
   }

   if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if ((var9 and 64) == 0 && `$composer`.changed(wavy)) 1048576 else 524288;
   }

   if (`$composer`.shouldExecute((`$dirty` and 599187) != 599186, `$dirty` and 1)) {
      `$composer`.startDefaults();
      if ((`$changed` and 1) != 0 && !`$composer`.getDefaultsInvalid()) {
         `$composer`.skipToGroupEnd();
         if ((var9 and 64) != 0) {
            `$dirty` &= -3670017;
         }
      } else {
         if ((var9 and 4) != 0) {
            modifier = Modifier.Companion as Modifier;
         }

         if ((var9 and 8) != 0) {
            onValueChangeFinished = null;
         }

         if ((var9 and 16) != 0) {
            enabled = true;
         }

         if ((var9 and 32) != 0) {
            waving = false;
         }

         if ((var9 and 64) != 0) {
            wavy = Store.INSTANCE.getSettings().getWaveBar();
            `$dirty` &= -3670017;
         }
      }

      `$composer`.endDefaults();
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1720621473, `$dirty`, -1, "com.auralys.desktop.AuralysSlider (Widgets.kt:363)");
      }

      val `width$delegate`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `thick$delegate`: State = (State)`$composer`.consume(`width$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `thick$delegate` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 45183456, "CC(remember):Widgets.kt#9igjgp");
      var `amplitude$delegate`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`amplitude$delegate` === Composer.Companion.getEmpty()) {
         val var84: Any = SnapshotIntStateKt.mutableIntStateOf(1);
         `$composer`.updateRememberedValue(var84);
         var10000 = var84;
      } else {
         var10000 = `amplitude$delegate`;
      }

      val `dragging$delegate`: MutableIntState = var10000 as MutableIntState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 45185185, "CC(remember):Widgets.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var91: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var91);
         var10000 = var91;
      } else {
         var10000 = `it$ivx`;
      }

      val var64: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 45186854, "CC(remember):Widgets.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var95: Any = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var95);
         var10000 = var95;
      } else {
         var10000 = `it$ivxx`;
      }

      val var67: MutableInteractionSource = var10000 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var68: State = HoverInteractionKt.collectIsHoveredAsState(var67 as InteractionSource, `$composer`, 6);
      `thick$delegate` = AnimateAsStateKt.animateDpAsState-AjpBEmI(
         if (!AuralysSlider$lambda$7(var68) && !AuralysSlider$lambda$4(var64)) Dp.constructor-impl((float)4) else Dp.constructor-impl((float)6),
         AnimationSpecKt.tween$default(120, 0, null, 6, null) as AnimationSpec,
         null,
         null,
         `$composer`,
         48,
         12
      );
      `amplitude$delegate` = AnimateAsStateKt.animateDpAsState-AjpBEmI(
         if (wavy && waving) Dp.constructor-impl((float)3) else Dp.constructor-impl((float)0),
         AnimationSpecKt.tween$default(if (MotionKt.animated()) 320 else 0, 0, null, 6, null) as AnimationSpec,
         null,
         null,
         `$composer`,
         0,
         12
      );
      if (wavy && waving && Quality.INSTANCE.getEndless()) {
         `$composer`.startReplaceGroup(1401146217);
         ComposerKt.sourceInformation(`$composer`, "373@16065L42,374@16122L129");
         `it$ivxx` = InfiniteTransitionKt.animateFloat(
            InfiniteTransitionKt.rememberInfiniteTransition("wave", `$composer`, 6, 0),
            0.0F,
            (float) (Math.PI * 2),
            AnimationSpecKt.infiniteRepeatable-9IiC70o$default(
               AnimationSpecKt.tween$default(1900, 0, EasingKt.getLinearEasing(), 2, null) as DurationBasedAnimationSpec, RepeatMode.Restart, 0L, 4, null
            ),
            "phase",
            `$composer`,
            24624 or InfiniteTransition.$stable or InfiniteRepeatableSpec.$stable shl 9,
            0
         );
         `$composer`.endReplaceGroup();
         var10000 = `it$ivxx`;
      } else {
         `$composer`.startReplaceGroup(1401362535);
         `$composer`.endReplaceGroup();
         var10000 = null;
      }

      `it$ivxx` = SnapshotStateKt.rememberUpdatedState(onValueChange, `$composer`, 14 and `$dirty` shr 3);
      val var94: State = SnapshotStateKt.rememberUpdatedState(onValueChangeFinished, `$composer`, 14 and `$dirty` shr 9);
      var10000 = SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)24));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 45221316, "CC(remember):Widgets.kt#9igjgp");
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      var var130: Any;
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         var130 = WidgetsKt::AuralysSlider$lambda$12$0;
         `$composer`.updateRememberedValue(var130);
         var130 = var130;
      } else {
         var130 = `it$ivxxx`;
      }

      val var97: Function1 = var130 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = HoverableKt.hoverable$default(OnRemeasuredModifierKt.onSizeChanged((Modifier)var10000, var97), var67, false, 2, null);
      var130 = enabled;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 45224817, "CC(remember):Widgets.kt#9igjgp");
      var var102: Boolean = (`$dirty` and '\ue000') == 16384 or `$composer`.changed(`it$ivxx`) or `$composer`.changed(var94);
      `it$ivxxx` = `$composer`.rememberedValue();
      var var10002: Any;
      if (!var102 && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxxx`;
      } else {
         val var60: PointerInputEventHandler = new PointerInputEventHandler(
            enabled, (State<? extends Function1<? super java.lang.Float, Unit>>)`it$ivxx`, `dragging$delegate`, var94
         ) {
            {
               this.$enabled = `$enabled`;
               this.$change$delegate = `$change$delegate`;
               this.$width$delegate = `$width$delegate`;
               this.$finished$delegate = `$finished$delegate`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               if (this.$enabled) {
                  val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                     `$this$invoke`, null, null, null, <unrepresentable>::invoke$lambda$0, `$completion`, 7, null
                  );
                  return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
               } else {
                  return Unit.INSTANCE;
               }
            }

            private static final Unit invoke$lambda$0(State $change$delegate, MutableIntState $width$delegate, State $finished$delegate, Offset it) {
               WidgetsKt.access$AuralysSlider$lambda$10(`$change$delegate`)
                  .invoke(WidgetsKt.access$AuralysSlider$at(`$width$delegate`, java.lang.Float.intBitsToFloat((int)(it.unbox-impl() shr 32))));
               val var12: Function0 = WidgetsKt.access$AuralysSlider$lambda$11(`$finished$delegate`);
               if (var12 != null) {
                  var12.invoke();
               }

               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var60);
         var10002 = var60;
      }

      val var98: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var130, var98);
      var130 = enabled;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 45232797, "CC(remember):Widgets.kt#9igjgp");
      var102 = (`$dirty` and '\ue000') == 16384 or `$composer`.changed(`it$ivxx`) or `$composer`.changed(var94);
      `it$ivxxx` = `$composer`.rememberedValue();
      if (!var102 && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxxx`;
      } else {
         val var119: PointerInputEventHandler = new PointerInputEventHandler(
            enabled, var64, (State<? extends Function1<? super java.lang.Float, Unit>>)`it$ivxx`, `dragging$delegate`, var94
         ) {
            {
               this.$enabled = `$enabled`;
               this.$dragging$delegate = `$dragging$delegate`;
               this.$change$delegate = `$change$delegate`;
               this.$width$delegate = `$width$delegate`;
               this.$finished$delegate = `$finished$delegate`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               if (this.$enabled) {
                  val var10000: Any = DragGestureDetectorKt.detectDragGestures(
                     `$this$invoke`,
                     <unrepresentable>::invoke$lambda$0,
                     <unrepresentable>::invoke$lambda$1,
                     <unrepresentable>::invoke$lambda$2,
                     <unrepresentable>::invoke$lambda$3,
                     `$completion`
                  );
                  return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
               } else {
                  return Unit.INSTANCE;
               }
            }

            private static final Unit invoke$lambda$0(MutableState $dragging$delegate, State $change$delegate, MutableIntState $width$delegate, Offset it) {
               WidgetsKt.access$AuralysSlider$lambda$5(`$dragging$delegate`, true);
               WidgetsKt.access$AuralysSlider$lambda$10(`$change$delegate`)
                  .invoke(WidgetsKt.access$AuralysSlider$at(`$width$delegate`, java.lang.Float.intBitsToFloat((int)(it.unbox-impl() shr 32))));
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$1(MutableState $dragging$delegate, State $finished$delegate) {
               WidgetsKt.access$AuralysSlider$lambda$5(`$dragging$delegate`, false);
               val var10000: Function0 = WidgetsKt.access$AuralysSlider$lambda$11(`$finished$delegate`);
               if (var10000 != null) {
                  var10000.invoke();
               }

               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$2(MutableState $dragging$delegate, State $finished$delegate) {
               WidgetsKt.access$AuralysSlider$lambda$5(`$dragging$delegate`, false);
               val var10000: Function0 = WidgetsKt.access$AuralysSlider$lambda$11(`$finished$delegate`);
               if (var10000 != null) {
                  var10000.invoke();
               }

               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$3(State $change$delegate, MutableIntState $width$delegate, PointerInputChange pointer, Offset var3) {
               pointer.consume();
               WidgetsKt.access$AuralysSlider$lambda$10(`$change$delegate`)
                  .invoke(WidgetsKt.access$AuralysSlider$at(`$width$delegate`, java.lang.Float.intBitsToFloat((int)(pointer.getPosition-F1C5BW0() shr 32))));
               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var119);
         var10002 = var119;
      }

      val var99: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var100: Modifier = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var130, var99);
      val var101: Alignment = Alignment.Companion.getCenterStart();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var115: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var101, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var100);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var115, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$AuralysSlider_u24lambda_u2415`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1940075663, "C418@17939L1870,418@17908L1901:Widgets.kt#31dvcs");
      val var128: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -62582125, "CC(remember):Widgets.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 14) == 4 or `$composer`.changed(skin) or (`$dirty` and '\ue000') == 16384 or `$composer`.changed(var68) or (
         (`$dirty` and 3670016 xor 1572864) > 1048576 && `$composer`.changed(wavy) || (`$dirty` and 1572864) == 1048576
      ) or `$composer`.changed(`amplitude$delegate`) or `$composer`.changed(var10000) or `$composer`.changed(`thick$delegate`);
      val `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
         var130 = `it$ivxxxx`;
      } else {
         var130 = WidgetsKt::AuralysSlider$lambda$15$0$0;
         `$composer`.updateRememberedValue(var130);
         var130 = var130;
      }

      val var57: Function1 = var130 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var128, var57, `$composer`, 6);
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

   val var129: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var129 != null) {
      var129.updateScope(WidgetsKt::AuralysSlider$lambda$16);
   }
}

@Composable
@ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
@FunctionKeyMeta(key = -1523927812, startOffset = 20083, endOffset = 22619)
public fun AuralysField(
   value: String,
   onChange: (String) -> Unit,
   placeholder: String,
   modifier: Modifier = ...,
   icon: ImageVector? = ...,
   onEnter: (() -> Unit)? = ...,
   onFocus: ((Boolean) -> Unit)? = ...,
   trailing: (() -> Unit)? = ...,
   autoFocus: Boolean = ...,
   glass: Boolean = ...,
   height: Dp = ...
) {
   `$composer` = `$composer`.startRestartGroup(-1523927812);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(AuralysField)N(value,onChange,placeholder,modifier,icon,onEnter,onFocus,trailing,autoFocus,glass,height:c#ui.unit.Dp)476@20620L7,477@20647L34,478@20702L29,481@20961L52,481@20938L75,482@21030L106,485@21259L55,484@21222L1395:Widgets.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   var `$dirty1`: Int = `$changed1`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(value)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onChange)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(placeholder)) 256 else 128;
   }

   if ((var14 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if ((var14 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(icon)) 16384 else 8192;
   }

   if ((var14 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onEnter)) 131072 else 65536;
   }

   if ((var14 and 64) != 0) {
      `$dirty` |= 1572864;
   } else if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onFocus)) 1048576 else 524288;
   }

   if ((var14 and 128) != 0) {
      `$dirty` |= 12582912;
   } else if ((`$changed` and 12582912) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(trailing)) 8388608 else 4194304;
   }

   if ((var14 and 256) != 0) {
      `$dirty` |= 100663296;
   } else if ((`$changed` and 100663296) == 0) {
      `$dirty` |= if (`$composer`.changed(autoFocus)) 67108864 else 33554432;
   }

   if ((var14 and 512) != 0) {
      `$dirty` |= 805306368;
   } else if ((`$changed` and 805306368) == 0) {
      `$dirty` |= if (`$composer`.changed(glass)) 536870912 else 268435456;
   }

   if ((var14 and 1024) != 0) {
      `$dirty1` = `$changed1` or 6;
   } else if ((`$changed1` and 6) == 0) {
      `$dirty1` = `$changed1` or (if (`$composer`.changed(height)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 306783379) != 306783378 || (`$dirty1` and 3) != 2, `$dirty` and 1)) {
      if ((var14 and 8) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var14 and 16) != 0) {
         icon = null;
      }

      if ((var14 and 32) != 0) {
         onEnter = null;
      }

      if ((var14 and 64) != 0) {
         onFocus = null;
      }

      if ((var14 and 128) != 0) {
         trailing = null;
      }

      if ((var14 and 256) != 0) {
         autoFocus = false;
      }

      if ((var14 and 512) != 0) {
         glass = false;
      }

      if ((var14 and 1024) != 0) {
         height = Dp.constructor-impl((float)40);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1523927812, `$dirty`, `$dirty1`, "com.auralys.desktop.AuralysField (Widgets.kt:475)");
      }

      val var112: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `modifier$iv`: Any = `$composer`.consume(var112);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var111: Skin = `modifier$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 89238686, "CC(remember):Widgets.kt#9igjgp");
      val `horizontalArrangement$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`horizontalArrangement$iv` === Composer.Companion.getEmpty()) {
         val var144: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var144);
         var10000 = var144;
      } else {
         var10000 = `horizontalArrangement$iv`;
      }

      val requester: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 89240441, "CC(remember):Widgets.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var148: Any = new FocusRequester();
         `$composer`.updateRememberedValue(var148);
         var10000 = var148;
      } else {
         var10000 = `it$ivx`;
      }

      val var115: FocusRequester = var10000 as FocusRequester;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (autoFocus) {
         `$composer`.startReplaceGroup(89242045);
         ComposerKt.sourceInformation(`$composer`, "479@20772L44,479@20751L65");
         var10000 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 89242696, "CC(remember):Widgets.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         var var185: Any;
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            var185 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var115, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$requester = `$requester`;
               }

               public final Object invokeSuspend(Object $result) {
                  val `$this$LaunchedEffect`: CoroutineScope = this.L$0 as CoroutineScope;
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        val var4: FocusRequester = this.$requester;

                        try {
                           val var8: Any = Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(var4, 0, 1, null)));
                        } catch (var7: java.lang.Throwable) {
                           val `$this$invokeSuspend_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
                        }

                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  val var3: Function2 = new <anonymous constructor>(this.$requester, `$completion`);
                  var3.L$0 = value;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }) as Function2;
            `$composer`.updateRememberedValue(var185);
            var185 = var185;
         } else {
            var185 = `it$ivx`;
         }

         val var116: Function2 = var185 as Function2;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         EffectsKt.LaunchedEffect(var10000, var116, `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-1528401434);
         `$composer`.endReplaceGroup();
      }

      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 89248752, "CC(remember):Widgets.kt#9igjgp");
      `it$ivx` = `$composer`.rememberedValue();
      var var187: Any;
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         var187 = WidgetsKt::AuralysField_yKJFJhA$lambda$5$0;
         `$composer`.updateRememberedValue(var187);
         var187 = var187;
      } else {
         var187 = `it$ivx`;
      }

      val var117: Function1 = var187 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, var117, `$composer`, 54);
      val var118: State = SingleValueAnimationKt.animateColorAsState-euL9pac(
         if (AuralysField_yKJFJhA$lambda$1(requester))
            Color.copy-wmQWz5c$default(var111.getText-0d7_KjU(), 0.5F, 0.0F, 0.0F, 0.0F, 14, null)
            else
            Color.Companion.getTransparent-0d7_KjU(),
         AnimationSpecKt.tween$default(140, 0, null, 6, null) as AnimationSpec,
         null,
         null,
         `$composer`,
         48,
         12
      );
      var10000 = if (glass) RoundedCornerShapeKt.RoundedCornerShape(50) else RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12));
      `modifier$iv` = PaddingKt.padding-VpY3zN4$default(
         BorderKt.border-xT4_qwU(
            SurfacesKt.surface(
               SizeKt.height-3ABfNKs(modifier, height), if (glass) Surf.Glass else Surf.Control, var10000 as Shape, false, false, `$composer`, 0, 12
            ),
            if (AuralysField_yKJFJhA$lambda$1(requester)) Dp.constructor-impl((float)2) else Dp.constructor-impl((float)0),
            AuralysField_yKJFJhA$lambda$6(var118),
            var10000 as Shape
         ),
         if (glass) Dp.constructor-impl((float)16) else Dp.constructor-impl((float)12),
         0.0F,
         2,
         null
      );
      `it$ivx` = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), (Vertical)`it$ivx`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$AuralysField_yKJFJhA_u24lambda_u247`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1686424447, "C492@21648L936:Widgets.kt#31dvcs");
      if (icon != null) {
         `$composer`.startReplaceGroup(1686411612);
         ComposerKt.sourceInformation(`$composer`, "489@21519L68,490@21600L29");
         IconKt.Icon-ww6aTOc(
            icon,
            null,
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)),
            var111.getFaint-0d7_KjU(),
            `$composer`,
            432 or 14 and `$dirty` shr 12,
            0
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10)), `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1686540386);
         `$composer`.endReplaceGroup();
      }

      val var154: Modifier = RowScope.weight$default(`$this$AuralysField_yKJFJhA_u24lambda_u247`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      val var157: Alignment = Alignment.Companion.getCenterStart();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var157, false);
      val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var154);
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
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 48 shr 6;
      val `$this$AuralysField_yKJFJhA_u24lambda_u247_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -671405584, "C501@22282L21,501@22250L21,502@22398L161,494@21830L744:Widgets.kt#31dvcs");
      if (value.length() == 0) {
         `$composer`.startReplaceGroup(-671408871);
         ComposerKt.sourceInformation(`$composer`, "493@21750L67");
         TextKt.Text-Nvy7gAk(
            placeholder,
            null,
            var111.getFaint-0d7_KjU(),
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
            T.INSTANCE.getBody(),
            `$composer`,
            14 and `$dirty` shr 6,
            24576,
            114682
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-671344484);
         `$composer`.endReplaceGroup();
      }

      val var158: TextStyle = TextStyle.copy-p1EtxEg$default(
         T.INSTANCE.getBody(),
         var111.getText-0d7_KjU(),
         0L,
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
         0L,
         null,
         null,
         null,
         0,
         0,
         null,
         16777214,
         null
      );
      val var83: SolidColor = new SolidColor(var111.getText-0d7_KjU(), null);
      val var84: KeyboardOptions = new KeyboardOptions(
         0, null, 0, if (onEnter != null) ImeAction.Companion.getSearch-eUduSuo() else ImeAction.Companion.getDone-eUduSuo(), null, null, null, 119, null
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -298736037, "CC(remember):Widgets.kt#9igjgp");
      var `$this$cache$iv`: Boolean = (`$dirty` and 458752) == 131072;
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`$this$cache$iv` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxx`;
      } else {
         val var93: Any = WidgetsKt::AuralysField_yKJFJhA$lambda$7$0$0$0;
         `$composer`.updateRememberedValue(var93);
         var10000 = var93;
      }

      var var94: Function1 = var10000 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = var94;
      var187 = null;
      var var10002: Any = null;
      var var10003: Any = null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -298737061, "CC(remember):Widgets.kt#9igjgp");
      `$this$cache$iv` = (`$dirty` and 458752) == 131072;
      `it$ivxx` = `$composer`.rememberedValue();
      val var10004: Any;
      if (!`$this$cache$iv` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10004 = `it$ivxx`;
      } else {
         val var98: Function1 = WidgetsKt::AuralysField_yKJFJhA$lambda$7$0$1$0;
         var10000 = var94;
         var187 = null;
         var10002 = null;
         var10003 = null;
         `$composer`.updateRememberedValue(var98);
         var10004 = var98;
      }

      var94 = var10004 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var99: KeyboardActions = new KeyboardActions((Function1)var10000, (Function1)var187, (Function1)var10002, (Function1)var10003, var94, null, 46, null);
      var10000 = FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), var115);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -298732185, "CC(remember):Widgets.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 3670016) == 1048576;
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var187 = `it$ivxxx`;
      } else {
         var187 = WidgetsKt::AuralysField_yKJFJhA$lambda$7$0$2$0;
         `$composer`.updateRememberedValue(var187);
         var187 = var187;
      }

      val `$this$cache$ivx`: Function1 = var187 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      BasicTextFieldKt.BasicTextField(
         value,
         onChange,
         FocusChangedModifierKt.onFocusChanged((Modifier)var10000, `$this$cache$ivx`),
         false,
         false,
         var158,
         var84,
         var99,
         true,
         0,
         0,
         null,
         null,
         null,
         var83 as Brush,
         null,
         `$composer`,
         100663296 or 14 and `$dirty` or 112 and `$dirty`,
         0,
         48664
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (trailing == null) {
         `$composer`.startReplaceGroup(1687496921);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-499753944);
         ComposerKt.sourceInformation(`$composer`, "509@22603L8");
         trailing.invoke(`$composer`, 14 and `$dirty` shr 21);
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

   val var184: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var184 != null) {
      var184.updateScope(WidgetsKt::AuralysField_yKJFJhA$lambda$8);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1178927937, startOffset = 22844, endOffset = 23181)
public fun CaptionButtons(host: WindowHost, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(-1178927937);
   ComposerKt.sourceInformation(`$composer`, "C(CaptionButtons)N(host,modifier)518@22918L261:Widgets.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(host) else `$composer`.changedInstance(host))) 4 else 2);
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
         ComposerKt.traceEventStart(-1178927937, `$dirty`, -1, "com.auralys.desktop.CaptionButtons (Widgets.kt:517)");
      }

      val `$changed$iv`: Int = 14 and `$dirty` shr 3;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), `$composer`, 14 and `$changed$iv` shr 3 or 112 and `$changed$iv` shr 3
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and `$changed$iv` shr 6;
      val `$this$CaptionButtons_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -2058351687, "C519@22978L14,519@22942L51,520@23083L20,520@23002L102,521@23146L11,521@23113L60:Widgets.kt#31dvcs"
      );
      var var10000: CaptionKind = CaptionKind.Minimize;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -482039503, "CC(remember):Widgets.kt#9igjgp");
      var `invalid$iv`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(host);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var63: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var63 = `it$iv`;
      } else {
         var63 = (new Function0<Unit>(host) {
            {
               super(0, receiver0, WindowHost::class.java, "minimize", "minimize()V", 0);
            }

            public final void invoke() {
               (this.receiver as WindowHost).minimize();
            }
         }) as KFunction;
         `$composer`.updateRememberedValue(var63);
         var63 = var63;
      }

      var var42: KFunction = var63 as KFunction;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CaptionButton(var10000, var42 as () -> Unit, false, `$composer`, 6, 4);
      var10000 = if (host.getMaximized()) CaptionKind.Restore else CaptionKind.Maximize;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -482036137, "CC(remember):Widgets.kt#9igjgp");
      `invalid$iv` = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(host);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var63 = `it$iv`;
      } else {
         var63 = (new Function0<Unit>(host) {
            {
               super(0, receiver0, WindowHost::class.java, "toggleMaximize", "toggleMaximize()V", 0);
            }

            public final void invoke() {
               (this.receiver as WindowHost).toggleMaximize();
            }
         }) as KFunction;
         `$composer`.updateRememberedValue(var63);
         var63 = var63;
      }

      var42 = var63 as KFunction;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CaptionButton(var10000, var42 as () -> Unit, false, `$composer`, 0, 4);
      var10000 = CaptionKind.Close;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -482034130, "CC(remember):Widgets.kt#9igjgp");
      `invalid$iv` = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(host);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var63 = `it$iv`;
      } else {
         var63 = (new Function0<Unit>(host) {
            {
               super(0, receiver0, WindowHost::class.java, "close", "close()V", 0);
            }

            public final void invoke() {
               (this.receiver as WindowHost).close();
            }
         }) as KFunction;
         `$composer`.updateRememberedValue(var63);
         var63 = var63;
      }

      var42 = var63 as KFunction;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CaptionButton(var10000, var42 as () -> Unit, true, `$composer`, 390, 0);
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
      var62.updateScope(WidgetsKt::CaptionButtons$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -973941177, startOffset = 23274, endOffset = 25450)
private fun CaptionButton(kind: CaptionKind, onClick: () -> Unit, danger: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(-973941177);
   ComposerKt.sourceInformation(
      `$composer`, "C(CaptionButton)N(kind,onClick,danger)529@23384L7,530@23409L39,531@23475L25,532@23527L25,541@23927L1521:Widgets.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(kind.ordinal())) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 32 else 16;
   }

   if ((var5 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(danger)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var5 and 4) != 0) {
         danger = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-973941177, `$dirty`, -1, "com.auralys.desktop.CaptionButton (Widgets.kt:528)");
      }

      val source: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val background: Any = `$composer`.consume(source);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = background as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 345403790, "CC(remember):Widgets.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var62: Any = InteractionSourceKt.MutableInteractionSource();
         `$composer`.updateRememberedValue(var62);
         var10000 = var62;
      } else {
         var10000 = `it$iv`;
      }

      val `hovered$delegate`: MutableInteractionSource = var10000 as MutableInteractionSource;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var56: State = PressInteractionKt.collectIsPressedAsState(`hovered$delegate` as InteractionSource, `$composer`, 6);
      val var58: Boolean = CaptionButton$lambda$1(HoverInteractionKt.collectIsHoveredAsState(`hovered$delegate` as InteractionSource, `$composer`, 6))
         || CaptionButton$lambda$2(var56);
      val var60: Long = if (danger && var58)
         Color.copy-wmQWz5c$default(ColorKt.Color(4291046172L), if (CaptionButton$lambda$2(var56)) 0.85F else 1.0F, 0.0F, 0.0F, 0.0F, 14, null)
         else
         (
            if (var58)
               Color.copy-wmQWz5c$default(skin.getText-0d7_KjU(), if (CaptionButton$lambda$2(var56)) 0.16F else 0.09F, 0.0F, 0.0F, 0.0F, 14, null)
               else
               Color.Companion.getTransparent-0d7_KjU()
         );
      val var61: Long = if (danger && var58)
         Color.Companion.getWhite-0d7_KjU()
         else
         Color.copy-wmQWz5c$default(skin.getText-0d7_KjU(), 0.85F, 0.0F, 0.0F, 0.0F, 14, null);
      val var64: Modifier = BackgroundKt.background-bw27NRU$default(
         ClickableKt.clickable-O2vRcR0$default(
            HoverableKt.hoverable$default(
               SizeKt.size-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)46), Dp.constructor-impl((float)32)),
               `hovered$delegate`,
               false,
               2,
               null
            ),
            `hovered$delegate`,
            null,
            false,
            null,
            null,
            onClick,
            28,
            null
         ),
         var60,
         null,
         2,
         null
      );
      val var66: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var66, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var64);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$CaptionButton_u24lambda_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 979930136, "C549@24245L1197,549@24216L1226:Widgets.kt#31dvcs");
      var10000 = SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)10));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1694179534, "CC(remember):Widgets.kt#9igjgp");
      val `invalid$iv`: Boolean = (`$dirty` and 14) == 4 or `$composer`.changed(var61);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      var var73: Any;
      if (!`invalid$iv` && `it$ivx` != Composer.Companion.getEmpty()) {
         var73 = `it$ivx`;
      } else {
         var73 = WidgetsKt::CaptionButton$lambda$3$0$0;
         `$composer`.updateRememberedValue(var73);
         var73 = var73;
      }

      val var67: Function1 = var73 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var10000, var67, `$composer`, 6);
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

   val var71: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var71 != null) {
      var71.updateScope(WidgetsKt::CaptionButton$lambda$4);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -801907585, startOffset = 25829, endOffset = 27191)
public fun Ambient(coverUrl: String?, modifier: Modifier = ..., strong: Boolean = ..., wash: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(-801907585);
   ComposerKt.sourceInformation(`$composer`, "C(Ambient)N(coverUrl,modifier,strong,wash)584@25965L7,585@25991L27,588@26313L93,588@26280L909:Widgets.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(coverUrl)) 4 else 2);
   }

   if ((var6 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((var6 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(strong)) 256 else 128;
   }

   if ((var6 and 8) != 0) {
      `$dirty` |= 3072;
   } else if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(wash)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if ((var6 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var6 and 4) != 0) {
         strong = false;
      }

      if ((var6 and 8) != 0) {
         wash = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-801907585, `$dirty`, -1, "com.auralys.desktop.Ambient (Widgets.kt:583)");
      }

      val playing: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `propagateMinConstraints$iv`: Any = `$composer`.consume(playing);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `propagateMinConstraints$iv` as Skin;
      val var41: Color = CoverTintKt.rememberCoverTint(coverUrl, `$composer`, 14 and `$dirty`);
      var var10000: Color;
      if (!wash) {
         var10000 = null;
      } else {
         var10000 = if (strong) null else PageTint.INSTANCE.getCurrent-QN2ZGVo();
         if (var10000 == null) {
            var10000 = var41;
         }
      }

      val var44: Modifier = CoverTintKt.coverWash-Beb8uqY(
         BackgroundKt.background-bw27NRU$default(modifier, skin.getBg-0d7_KjU(), null, 2, null),
         var10000,
         if (strong) Dp.constructor-impl((float)720) else Dp.constructor-impl((float)420),
         if (strong) 1.7F else 1.0F,
         `$composer`,
         0,
         0
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$Ambient_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2010920461, "C:Widgets.kt#31dvcs");
      if (strong) {
         `$composer`.startReplaceGroup(2010931992);
         ComposerKt.sourceInformation(`$composer`, "590@26557L449,590@26444L562,600@27019L154");
         CrossfadeKt.Crossfade(
            coverUrl,
            SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            AnimationSpecKt.tween$default(if (Quality.INSTANCE.getCoverBlur()) 900 else 0, 0, null, 6, null) as FiniteAnimationSpec,
            null,
            ComposableLambdaKt.rememberComposableLambda(-504745792, true, WidgetsKt::Ambient$lambda$0$0, `$composer`, 54) as Function3,
            `$composer`,
            24624 or 14 and `$dirty`,
            8
         );
         BoxKt.Box(
            BackgroundKt.background$default(
               SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
               Companion.verticalGradient-8A-3gB4$default(
                  Brush.Companion,
                  CollectionsKt.listOf(
                     new Color[]{
                        Color.box-impl(Color.copy-wmQWz5c$default(skin.getBg-0d7_KjU(), 0.18F, 0.0F, 0.0F, 0.0F, 14, null)),
                        Color.box-impl(Color.copy-wmQWz5c$default(skin.getBg-0d7_KjU(), if (skin.getDark()) 0.82F else 0.78F, 0.0F, 0.0F, 0.0F, 14, null))
                     }
                  ),
                  0.0F,
                  0.0F,
                  0,
                  14,
                  null
               ),
               null,
               0.0F,
               6,
               null
            ),
            `$composer`,
            0
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(2011655625);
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

   val var52: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var52 != null) {
      var52.updateScope(WidgetsKt::Ambient$lambda$1);
   }
}

@Composable
@FunctionKeyMeta(key = -1866436468, startOffset = 27296, endOffset = 27683)
public fun Modifier.skeleton(): Modifier {
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1866436468, "C(skeleton)608@27357L7,609@27377L46,610@27443L92,612@27615L13:Widgets.kt#31dvcs");
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-1866436468, `$changed`, -1, "com.auralys.desktop.skeleton (Widgets.kt:607)");
   }

   val t: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
   var `$this$dp$iv`: Any = `$composer`.consume(t);
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val skin: Skin = `$this$dp$iv` as Skin;
   val var18: Float = if (Quality.INSTANCE.getEndless())
      skeleton$lambda$0(
         InfiniteTransitionKt.animateFloat(
            InfiniteTransitionKt.rememberInfiniteTransition("skeleton", `$composer`, 6, 0),
            0.55F,
            1.0F,
            AnimationSpecKt.infiniteRepeatable-9IiC70o$default(
               AnimationSpecKt.tween$default(900, 0, null, 6, null) as DurationBasedAnimationSpec, RepeatMode.Reverse, 0L, 4, null
            ),
            "alpha",
            `$composer`,
            25008 or InfiniteTransition.$stable or InfiniteRepeatableSpec.$stable shl 9,
            0
         )
      )
      else
      0.8F;
   var var10000: Modifier = `$this$skeleton`;
   ComposerKt.sourceInformationMarkerStart(`$composer`, 1650894201, "CC(remember):Widgets.kt#9igjgp");
   val `invalid$iv`: Boolean = `$composer`.changed(var18);
   val `it$iv`: Any = `$composer`.rememberedValue();
   var var23: Any;
   if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
      var23 = `it$iv`;
   } else {
      var23 = WidgetsKt::skeleton$lambda$1$0;
      var10000 = `$this$skeleton`;
      `$composer`.updateRememberedValue(var23);
      var23 = var23;
   }

   `$this$dp$iv` = var23 as Function1;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var19: Modifier = BackgroundKt.background-bw27NRU(
      GraphicsLayerModifierKt.graphicsLayer(var10000, (Function1)`$this$dp$iv`),
      skin.getSheetAlt-0d7_KjU(),
      RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
   );
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var19;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -898110937, startOffset = 27821, endOffset = 28938)
public fun PlayingBars(color: Color, modifier: Modifier = ..., moving: Boolean = ...) {
   `$composer` = `$composer`.startRestartGroup(-898110937);
   ComposerKt.sourceInformation(`$composer`, "C(PlayingBars)N(color:c#ui.graphics.Color,modifier,moving)624@28567L369,624@28538L398:Widgets.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(color)) 4 else 2);
   }

   if ((var6 and 2) != 0) {
      `$dirty` |= 48;
   } else if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((var6 and 4) != 0) {
      `$dirty` |= 384;
   } else if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(moving)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if ((var6 and 2) != 0) {
         modifier = Modifier.Companion as Modifier;
      }

      if ((var6 and 4) != 0) {
         moving = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-898110937, `$dirty`, -1, "com.auralys.desktop.PlayingBars (Widgets.kt:617)");
      }

      val var10000: InfiniteTransition;
      if (moving && Quality.INSTANCE.getEndless()) {
         `$composer`.startReplaceGroup(203824977);
         ComposerKt.sourceInformation(`$composer`, "620@28099L42");
         val a: InfiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition("bars", `$composer`, 6, 0);
         `$composer`.endReplaceGroup();
         var10000 = a;
      } else {
         `$composer`.startReplaceGroup(2023653430);
         `$composer`.endReplaceGroup();
         var10000 = null;
      }

      val var28: State;
      if (var10000 == null) {
         `$composer`.startReplaceGroup(2023676587);
         `$composer`.endReplaceGroup();
         var28 = null;
      } else {
         `$composer`.startReplaceGroup(203827222);
         ComposerKt.sourceInformation(`$composer`, "621@28167L111");
         val b: State = InfiniteTransitionKt.animateFloat(
            var10000,
            0.35F,
            1.0F,
            AnimationSpecKt.infiniteRepeatable-9IiC70o$default(
               AnimationSpecKt.tween$default(520, 0, EasingKt.getLinearEasing(), 2, null) as DurationBasedAnimationSpec, RepeatMode.Reverse, 0L, 4, null
            ),
            "a",
            `$composer`,
            25008 or InfiniteTransition.$stable or InfiniteRepeatableSpec.$stable shl 9,
            0
         );
         `$composer`.endReplaceGroup();
         var28 = b;
      }

      val var29: State;
      if (var10000 == null) {
         `$composer`.startReplaceGroup(2023802540);
         `$composer`.endReplaceGroup();
         var29 = null;
      } else {
         `$composer`.startReplaceGroup(203831285);
         ComposerKt.sourceInformation(`$composer`, "622@28294L110");
         val c: State = InfiniteTransitionKt.animateFloat(
            var10000,
            1.0F,
            0.3F,
            AnimationSpecKt.infiniteRepeatable-9IiC70o$default(
               AnimationSpecKt.tween$default(430, 0, EasingKt.getLinearEasing(), 2, null) as DurationBasedAnimationSpec, RepeatMode.Reverse, 0L, 4, null
            ),
            "b",
            `$composer`,
            25008 or InfiniteTransition.$stable or InfiniteRepeatableSpec.$stable shl 9,
            0
         );
         `$composer`.endReplaceGroup();
         var29 = c;
      }

      val var30: State;
      if (var10000 == null) {
         `$composer`.startReplaceGroup(2023927625);
         `$composer`.endReplaceGroup();
         var30 = null;
      } else {
         `$composer`.startReplaceGroup(203835320);
         ComposerKt.sourceInformation(`$composer`, "623@28420L113");
         val `$this$dp$iv`: State = InfiniteTransitionKt.animateFloat(
            var10000,
            0.5F,
            0.95F,
            AnimationSpecKt.infiniteRepeatable-9IiC70o$default(
               AnimationSpecKt.tween$default(610, 0, EasingKt.getLinearEasing(), 2, null) as DurationBasedAnimationSpec, RepeatMode.Reverse, 0L, 4, null
            ),
            "c",
            `$composer`,
            25008 or InfiniteTransition.$stable or InfiniteRepeatableSpec.$stable shl 9,
            0
         );
         `$composer`.endReplaceGroup();
         var30 = `$this$dp$iv`;
      }

      val var31: Modifier = SizeKt.size-3ABfNKs(modifier, Dp.constructor-impl((float)18));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 203840280, "CC(remember):Widgets.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changed(var28) or `$composer`.changed(var29) or `$composer`.changed(var30) or (`$dirty` and 14) == 4;
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var33: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var33 = `it$iv`;
      } else {
         var33 = WidgetsKt::PlayingBars_KTwxG1Y$lambda$0$0;
         `$composer`.updateRememberedValue(var33);
         var33 = var33;
      }

      val var27: Function1 = var33 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas(var31, var27, `$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var32: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var32 != null) {
      var32.updateScope(WidgetsKt::PlayingBars_KTwxG1Y$lambda$1);
   }
}

fun `Chip$lambda$0`(`$fill$delegate`: State<Color>): Long {
   return (`$fill$delegate`.getValue() as Color).unbox-impl();
}

fun `Tabs$lambda$1`(`$x$delegate`: State<java.lang.Float>): Float {
   return (`$x$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `Tabs$lambda$2`(`$w$delegate`: State<java.lang.Float>): Float {
   return (`$w$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `Segmented$lambda$1`(`$x$delegate`: State<java.lang.Float>): Float {
   return (`$x$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `Segmented$lambda$2`(`$w$delegate`: State<java.lang.Float>): Float {
   return (`$w$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `AuralysSwitch$lambda$1`(`$track$delegate`: State<Color>): Long {
   return (`$track$delegate`.getValue() as Color).unbox-impl();
}

fun `AuralysSwitch$lambda$2`(`$knob$delegate`: State<java.lang.Float>): Float {
   return (`$knob$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `AuralysSlider$lambda$1`(`$width$delegate`: MutableIntState): Int {
   return (`$width$delegate` as IntState).getIntValue();
}

fun `AuralysSlider$lambda$2`(`$width$delegate`: MutableIntState, var1: Int) {
   `$width$delegate`.setIntValue(var1);
}

fun `AuralysSlider$lambda$4`(`$dragging$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$dragging$delegate` as State).getValue() as java.lang.Boolean;
}

fun `AuralysSlider$lambda$5`(`$dragging$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$dragging$delegate`.setValue(var1);
}

fun `AuralysSlider$lambda$7`(`$hovered$delegate`: State<java.lang.Boolean>): Boolean {
   return `$hovered$delegate`.getValue() as java.lang.Boolean;
}

fun `AuralysSlider$lambda$8`(`$thick$delegate`: State<Dp>): Float {
   return (`$thick$delegate`.getValue() as Dp).unbox-impl();
}

fun `AuralysSlider$lambda$9`(`$amplitude$delegate`: State<Dp>): Float {
   return (`$amplitude$delegate`.getValue() as Dp).unbox-impl();
}

fun `AuralysSlider$at`(`width$delegate`: MutableIntState, x: Float): Float {
   return RangesKt.coerceIn(x / (float)AuralysSlider$lambda$1(`width$delegate`), 0.0F, 1.0F);
}

fun `AuralysSlider$lambda$10`(`$change$delegate`: State<? extends Function1<? super java.lang.Float, Unit>>): (java.lang.Float?) -> Unit {
   return `$change$delegate`.getValue() as (java.lang.Float?) -> Unit;
}

fun `AuralysSlider$lambda$11`(`$finished$delegate`: State<? extends Function0<Unit>>): () -> Unit {
   return `$finished$delegate`.getValue() as () -> Unit;
}

fun `AuralysField_yKJFJhA$lambda$1`(`$focused$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$focused$delegate` as State).getValue() as java.lang.Boolean;
}

fun `AuralysField_yKJFJhA$lambda$2`(`$focused$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$focused$delegate`.setValue(var1);
}

fun `AuralysField_yKJFJhA$lambda$6`(`$ring$delegate`: State<Color>): Long {
   return (`$ring$delegate`.getValue() as Color).unbox-impl();
}

fun `CaptionButton$lambda$1`(`$hovered$delegate`: State<java.lang.Boolean>): Boolean {
   return `$hovered$delegate`.getValue() as java.lang.Boolean;
}

fun `CaptionButton$lambda$2`(`$pressed$delegate`: State<java.lang.Boolean>): Boolean {
   return `$pressed$delegate`.getValue() as java.lang.Boolean;
}

fun `skeleton$lambda$0`(`$pulse$delegate`: State<java.lang.Float>): Float {
   return (`$pulse$delegate`.getValue() as java.lang.Number).floatValue();
}

@Composable
@FunctionKeyMeta(key = -985384274, startOffset = 5330, endOffset = 5343)
fun `Reveal$lambda$0`(`$content`: Function2, `$this$AnimatedVisibility`: AnimatedVisibilityScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C124@5332L9:Widgets.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-985384274, `$changed`, -1, "com.auralys.desktop.Reveal.<anonymous> (Widgets.kt:124)");
      }

      `$content`.invoke(`$composer`, 0);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `Reveal$lambda$1`(
   `$visible`: Boolean,
   `$modifier`: Modifier,
   `$enter`: EnterTransition,
   `$exit`: ExitTransition,
   `$content`: Function2,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   Reveal(`$visible`, `$modifier`, `$enter`, `$exit`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1594468571, startOffset = 5529, endOffset = 5750)
fun `Tip$lambda$0`(`$text`: java.lang.String, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C133@5556L44,133@5543L197:Widgets.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1594468571, `$changed`, -1, "com.auralys.desktop.Tip.<anonymous> (Widgets.kt:133)");
      }

      val var41: Modifier = PaddingKt.padding-VpY3zN4(
         SurfacesKt.surface(
            Modifier.Companion as Modifier,
            Surf.Menu,
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)8)) as Shape,
            false,
            false,
            `$composer`,
            54,
            12
         ),
         Dp.constructor-impl((float)10),
         Dp.constructor-impl((float)6)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$Tip_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1517948825, "C134@5713L7,134@5665L61:Widgets.kt#31dvcs");
      val var31: TextStyle = T.INSTANCE.getCaption();
      val `this_$iv`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var36: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         `$text`,
         null,
         (var36 as Skin).getText-0d7_KjU(),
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
         var31,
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
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `Tip$lambda$1`(`$text`: java.lang.String, `$content`: Function2, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Tip(`$text`, `$content`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1249329784, startOffset = 6514, endOffset = 7025)
fun `IconBtn_XW89MRY$lambda$0`(
   `$modifier`: Modifier,
   `$size`: Float,
   `$touch`: Touch,
   `$active`: Boolean,
   `$skin`: Skin,
   `$enabled`: Boolean,
   `$tint`: Color,
   `$iconSize`: Float,
   `$icon`: ImageVector,
   `$description`: java.lang.String,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C161@6524L495:Widgets.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1249329784, `$changed`, -1, "com.auralys.desktop.IconBtn.<anonymous> (Widgets.kt:161)");
      }

      val `modifier$iv`: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(SizeKt.size-3ABfNKs(`$modifier`, `$size`).then(`$touch`.getModifier()), RoundedCornerShapeKt.getCircleShape() as Shape),
         if (`$active`)
            `$skin`.getSelect-0d7_KjU()
            else
            (if (`$touch`.getHovered() && `$enabled`) `$skin`.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU()),
         null,
         2,
         null
      );
      val `contentAlignment$iv`: Alignment = Alignment.Companion.getCenter();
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$IconBtn_XW89MRY_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 55326995, "C169@6847L162:Widgets.kt#31dvcs");
      IconKt.Icon-ww6aTOc(
         `$icon`,
         `$description`,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, `$iconSize`),
         if (!`$enabled`)
            Color.copy-wmQWz5c$default(`$skin`.getFaint-0d7_KjU(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null)
            else
            (if (`$active`) `$skin`.getText-0d7_KjU() else (if (`$tint` != null) `$tint`.unbox-impl() else `$skin`.getText-0d7_KjU())),
         `$composer`,
         0,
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

   return Unit.INSTANCE;
}

fun `IconBtn_XW89MRY$lambda$1`(
   `$icon`: ImageVector,
   `$description`: java.lang.String,
   `$onClick`: Function0,
   `$modifier`: Modifier,
   `$tint`: Color,
   `$size`: Float,
   `$iconSize`: Float,
   `$enabled`: Boolean,
   `$active`: Boolean,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   IconBtn-XW89MRY(
      `$icon`,
      `$description`,
      `$onClick`,
      `$modifier`,
      `$tint`,
      `$size`,
      `$iconSize`,
      `$enabled`,
      `$active`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `Pill$lambda$1`(
   `$label`: java.lang.String,
   `$onClick`: Function0,
   `$modifier`: Modifier,
   `$icon`: ImageVector,
   `$filled`: Boolean,
   `$enabled`: Boolean,
   `$danger`: Boolean,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   Pill(
      `$label`,
      `$onClick`,
      `$modifier`,
      `$icon`,
      `$filled`,
      `$enabled`,
      `$danger`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `Chip$lambda$2`(`$label`: java.lang.String, `$selected`: Boolean, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Chip(`$label`, `$selected`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Tabs$lambda$4$0$0$0$0$0`(`$onSelect`: Function1, `$i`: Int): Unit {
   `$onSelect`.invoke(`$i`);
   return Unit.INSTANCE;
}

fun `Tabs$lambda$4$0$0$0$1$0`(`$spots`: SnapshotStateMap, `$i`: Int, it: LayoutCoordinates): Unit {
   (`$spots` as java.util.Map)
      .put(
         `$i`, TuplesKt.to(java.lang.Float.intBitsToFloat((int)(LayoutCoordinatesKt.positionInParent(it) shr 32)), (float)((int)(it.getSize-YbymL2g() shr 32)))
      );
   return Unit.INSTANCE;
}

fun `Tabs$lambda$4$0$1$0`(`$x$delegate`: State, `$this$offset`: Density): IntOffset {
   return IntOffset.box-impl(IntOffset.constructor-impl((long)MathKt.roundToInt(Tabs$lambda$1(`$x$delegate`)) shl 32 or (long)0 and 4294967295L));
}

fun `Tabs$lambda$5`(
   `$labels`: java.util.List,
   `$selected`: Int,
   `$onSelect`: Function1,
   `$modifier`: Modifier,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   Tabs(`$labels`, `$selected`, `$onSelect`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `Segmented$lambda$3$0$0`(`$x$delegate`: State, `$this$offset`: Density): IntOffset {
   return IntOffset.box-impl(IntOffset.constructor-impl((long)MathKt.roundToInt(Segmented$lambda$1(`$x$delegate`)) shl 32 or (long)0 and 4294967295L));
}

fun `Segmented$lambda$3$2$0$0$0`(`$onSelect`: Function1, `$i`: Int): Unit {
   `$onSelect`.invoke(`$i`);
   return Unit.INSTANCE;
}

fun `Segmented$lambda$3$2$0$1$0`(`$spots`: SnapshotStateMap, `$i`: Int, it: LayoutCoordinates): Unit {
   (`$spots` as java.util.Map)
      .put(
         `$i`, TuplesKt.to(java.lang.Float.intBitsToFloat((int)(LayoutCoordinatesKt.positionInParent(it) shr 32)), (float)((int)(it.getSize-YbymL2g() shr 32)))
      );
   return Unit.INSTANCE;
}

fun `Segmented$lambda$4`(
   `$labels`: java.util.List,
   `$selected`: Int,
   `$onSelect`: Function1,
   `$modifier`: Modifier,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   Segmented(`$labels`, `$selected`, `$onSelect`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `AuralysSwitch$lambda$0$0`(`$onChange`: Function1, `$checked`: Boolean): Unit {
   `$onChange`.invoke(!`$checked`);
   return Unit.INSTANCE;
}

fun `AuralysSwitch$lambda$4`(`$checked`: Boolean, `$onChange`: Function1, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   AuralysSwitch(`$checked`, `$onChange`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `AuralysSlider$lambda$12$0`(`$width$delegate`: MutableIntState, it: IntSize): Unit {
   AuralysSlider$lambda$2(`$width$delegate`, RangesKt.coerceAtLeast((int)(it.unbox-impl() shr 32), 1));
   return Unit.INSTANCE;
}

fun `AuralysSlider$lambda$15$0$0`(
   `$value`: Float,
   `$skin`: Skin,
   `$enabled`: Boolean,
   `$wavy`: Boolean,
   `$phase`: State,
   `$hovered$delegate`: State,
   `$dragging$delegate`: MutableState,
   `$amplitude$delegate`: State,
   `$thick$delegate`: State,
   `$this$Canvas`: DrawScope
): Unit {
   val cy: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) / 2;
   val var34: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) * RangesKt.coerceIn(`$value`, 0.0F, 1.0F);
   val var35: Long = Color.copy-wmQWz5c$default(`$skin`.getText-0d7_KjU(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null);
   val var36: Long = if (!`$enabled`) `$skin`.getFaint-0d7_KjU() else `$skin`.getInk-0d7_KjU();
   val var37: Boolean = `$enabled` && (AuralysSlider$lambda$7(`$hovered$delegate`) || AuralysSlider$lambda$4(`$dragging$delegate`));
   if (`$wavy`) {
      val var39: Float = `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)3));
      DrawScope.drawLine-NGM6Ib0$default(
         `$this$Canvas`,
         var35,
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(var34) shl 32 or (long)java.lang.Float.floatToRawIntBits(cy) and 4294967295L),
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
               cy
            ) and 4294967295L
         ),
         var39,
         StrokeCap.Companion.getRound-KaPHkGw(),
         null,
         0.0F,
         null,
         0,
         480,
         null
      );
      val var45: Float = `$this$Canvas`.toPx-0680j_4(AuralysSlider$lambda$9(`$amplitude$delegate`));
      val var48: Float = `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)18));
      val var61: Double = if (`$phase` != null) (`$phase`.getValue() as java.lang.Number).floatValue() else 0.0F;
      val `y$iv`: Path = SkiaBackedPath_skikoKt.Path();
      `y$iv`.moveTo(0.0F, cy + (float)Math.sin(var61) * var45);
      var var81: Float = 0.0F;

      while (x < fill) {
         var81 = RangesKt.coerceAtMost(var81 + 2.0F, var34);
         `y$iv`.lineTo(var81, cy + (float)Math.sin((double)(var81 / var48 * (float)2) * Math.PI + var61) * var45);
      }

      DrawScope.drawPath-LG529CI$default(
         `$this$Canvas`,
         `y$iv`,
         var36,
         0.0F,
         (new Stroke(var39, 0.0F, StrokeCap.Companion.getRound-KaPHkGw(), 0, null, 26, null)) as DrawStyle,
         null,
         0,
         52,
         null
      );
      if (var37) {
         DrawScope.drawCircle-VaOC9Bg$default(
            `$this$Canvas`,
            var36,
            `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)7)),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(var34) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                  cy + (float)Math.sin((double)(var34 / var48 * (float)2) * Math.PI + var61) * var45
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
   } else {
      val var40: Float = `$this$Canvas`.toPx-0680j_4(AuralysSlider$lambda$8(`$thick$delegate`));
      val var46: Float = (java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - var40) / 2;
      DrawScope.drawRoundRect-u-Aw5IA$default(
         `$this$Canvas`,
         var35,
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var46) and 4294967295L),
         Size.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32))) shl 32 or (long)java.lang.Float.floatToRawIntBits(
               var40
            ) and 4294967295L
         ),
         CornerRadius.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(var40 / (float)2) shl 32 or (long)java.lang.Float.floatToRawIntBits(var40 / (float)2) and 4294967295L
         ),
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
      DrawScope.drawRoundRect-u-Aw5IA$default(
         `$this$Canvas`,
         var36,
         Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var46) and 4294967295L),
         Size.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(RangesKt.coerceAtLeast(var34, var40)) shl 32 or (long)java.lang.Float.floatToRawIntBits(var40) and 4294967295L
         ),
         CornerRadius.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(var40 / (float)2) shl 32 or (long)java.lang.Float.floatToRawIntBits(var40 / (float)2) and 4294967295L
         ),
         null,
         0.0F,
         null,
         0,
         240,
         null
      );
      if (var37) {
         val var57: Float = `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)7));
         val var63: Float = Math.min(var57, java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) / (float)2);
         DrawScope.drawCircle-VaOC9Bg$default(
            `$this$Canvas`,
            var36,
            var57,
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(
                  RangesKt.coerceIn(
                     var34, var63, RangesKt.coerceAtLeast(java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) - var57, var63)
                  )
               ) shl 32 or (long)java.lang.Float.floatToRawIntBits(
                  java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) / (float)2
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
   }

   return Unit.INSTANCE;
}

fun `AuralysSlider$lambda$16`(
   `$value`: Float,
   `$onValueChange`: Function1,
   `$modifier`: Modifier,
   `$onValueChangeFinished`: Function0,
   `$enabled`: Boolean,
   `$waving`: Boolean,
   `$wavy`: Boolean,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   AuralysSlider(
      `$value`,
      `$onValueChange`,
      `$modifier`,
      `$onValueChangeFinished`,
      `$enabled`,
      `$waving`,
      `$wavy`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `AuralysField_yKJFJhA$lambda$5$0`(`$focused$delegate`: MutableState, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   return new WidgetsKt$AuralysField_yKJFJhA$lambda$5$0$$inlined$onDispose$1(`$focused$delegate`);
}

fun `AuralysField_yKJFJhA$lambda$7$0$0$0`(`$onEnter`: Function0, `$this$KeyboardActions`: KeyboardActionScope): Unit {
   if (`$onEnter` != null) {
      `$onEnter`.invoke();
   }

   return Unit.INSTANCE;
}

fun `AuralysField_yKJFJhA$lambda$7$0$1$0`(`$onEnter`: Function0, `$this$KeyboardActions`: KeyboardActionScope): Unit {
   if (`$onEnter` != null) {
      `$onEnter`.invoke();
   }

   return Unit.INSTANCE;
}

fun `AuralysField_yKJFJhA$lambda$7$0$2$0`(`$onFocus`: Function1, `$focused$delegate`: MutableState, it: FocusState): Unit {
   AuralysField_yKJFJhA$lambda$2(`$focused$delegate`, it.isFocused());
   Typing.INSTANCE.setActive(it.isFocused());
   if (`$onFocus` != null) {
      `$onFocus`.invoke(it.isFocused());
   }

   return Unit.INSTANCE;
}

fun `AuralysField_yKJFJhA$lambda$8`(
   `$value`: java.lang.String,
   `$onChange`: Function1,
   `$placeholder`: java.lang.String,
   `$modifier`: Modifier,
   `$icon`: ImageVector,
   `$onEnter`: Function0,
   `$onFocus`: Function1,
   `$trailing`: Function2,
   `$autoFocus`: Boolean,
   `$glass`: Boolean,
   `$height`: Float,
   `$$changed`: Int,
   `$$changed1`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   AuralysField-yKJFJhA(
      `$value`,
      `$onChange`,
      `$placeholder`,
      `$modifier`,
      `$icon`,
      `$onEnter`,
      `$onFocus`,
      `$trailing`,
      `$autoFocus`,
      `$glass`,
      `$height`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      RecomposeScopeImplKt.updateChangedFlags(`$$changed1`),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `CaptionButtons$lambda$1`(`$host`: WindowHost, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int): Unit {
   CaptionButtons(`$host`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `CaptionButton$lambda$3$0$0`(`$kind`: CaptionKind, `$ink`: Long, `$this$Canvas`: DrawScope): Unit {
   val w: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32));
   val var19: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L));
   val var20: Stroke = new Stroke(Math.max(1.0F, `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)1))), 0.0F, 0, 0, null, 30, null);
   switch (WidgetsKt.WhenMappings.$EnumSwitchMapping$0[$kind.ordinal()]) {
      case 1:
         DrawScope.drawLine-NGM6Ib0$default(
            `$this$Canvas`,
            `$ink`,
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19 / (float)2) and 4294967295L
            ),
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19 / (float)2) and 4294967295L
            ),
            var20.getWidth(),
            0,
            null,
            0.0F,
            null,
            0,
            496,
            null
         );
         break;
      case 2:
         DrawScope.drawRect-n-J9OG0$default(
            `$this$Canvas`,
            `$ink`,
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.5F) shl 32 or (long)java.lang.Float.floatToRawIntBits(0.5F) and 4294967295L),
            Size.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w - 1.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19 - 1.0F) and 4294967295L
            ),
            0.0F,
            var20 as DrawStyle,
            null,
            0,
            104,
            null
         );
         break;
      case 3:
         DrawScope.drawRect-n-J9OG0$default(
            `$this$Canvas`,
            `$ink`,
            Offset.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(0.5F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19 * 0.2F + 0.5F) and 4294967295L
            ),
            Size.constructor-impl(
               (long)java.lang.Float.floatToRawIntBits(w * 0.8F - 1.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19 * 0.8F - 1.0F) and 4294967295L
            ),
            0.0F,
            var20 as DrawStyle,
            null,
            0,
            104,
            null
         );
         val var35: Path = SkiaBackedPath_skikoKt.Path();
         var35.moveTo(w * 0.2F + 0.5F, var19 * 0.2F - 0.5F);
         var35.lineTo(w * 0.2F + 0.5F, 0.5F);
         var35.lineTo(w - 0.5F, 0.5F);
         var35.lineTo(w - 0.5F, var19 * 0.8F - 0.5F);
         var35.lineTo(w * 0.8F + 0.5F, var19 * 0.8F - 0.5F);
         DrawScope.drawPath-LG529CI$default(`$this$Canvas`, var35, `$ink`, 0.0F, var20 as DrawStyle, null, 0, 52, null);
         break;
      case 4:
         DrawScope.drawLine-NGM6Ib0$default(
            `$this$Canvas`,
            `$ink`,
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(0.0F) and 4294967295L),
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(w) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19) and 4294967295L),
            var20.getWidth(),
            0,
            null,
            0.0F,
            null,
            0,
            496,
            null
         );
         DrawScope.drawLine-NGM6Ib0$default(
            `$this$Canvas`,
            `$ink`,
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(w) shl 32 or (long)java.lang.Float.floatToRawIntBits(0.0F) and 4294967295L),
            Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(0.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(var19) and 4294967295L),
            var20.getWidth(),
            0,
            null,
            0.0F,
            null,
            0,
            496,
            null
         );
         break;
      default:
         throw new NoWhenBranchMatchedException();
   }

   return Unit.INSTANCE;
}

fun `CaptionButton$lambda$4`(
   `$kind`: CaptionKind, `$onClick`: Function0, `$danger`: Boolean, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   CaptionButton(`$kind`, `$onClick`, `$danger`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -504745792, startOffset = 26557, endOffset = 27006)
fun `Ambient$lambda$0$0`(`$skin`: Skin, url: java.lang.String, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(url):Widgets.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(url)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-504745792, `$dirty`, -1, "com.auralys.desktop.Ambient.<anonymous>.<anonymous> (Widgets.kt:591)");
      }

      if (url != null && Quality.INSTANCE.getCoverBlur()) {
         `$composer`.startReplaceGroup(-201291562);
         ComposerKt.sourceInformation(`$composer`, "592@26642L332");
         SingletonAsyncImageKt.AsyncImage-10Xjiaw(
            ComponentsKt.sized(url, 200),
            null,
            AlphaKt.alpha(
               BlurKt.blur-F8QBwvs(
                  SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
                  Dp.constructor-impl((float)70),
                  BlurredEdgeTreatment.Companion.getUnbounded---Goahg()
               ),
               if (`$skin`.getDark()) 0.5F else 0.34F
            ),
            null,
            null,
            null,
            ContentScale.Companion.getCrop(),
            0.0F,
            null,
            0,
            false,
            `$composer`,
            1572912,
            0,
            1976
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-200954654);
         `$composer`.endReplaceGroup();
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `Ambient$lambda$1`(
   `$coverUrl`: java.lang.String,
   `$modifier`: Modifier,
   `$strong`: Boolean,
   `$wash`: Boolean,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   Ambient(`$coverUrl`, `$modifier`, `$strong`, `$wash`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `skeleton$lambda$1$0`(`$a`: Float, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(`$a`);
   return Unit.INSTANCE;
}

fun `PlayingBars_KTwxG1Y$lambda$0$0`(`$a`: State, `$b`: State, `$c`: State, `$color`: Long, `$this$Canvas`: DrawScope): Unit {
   val bar: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) / 5.0F;
   val var41: java.lang.Iterable = if (`$a` != null && `$b` != null && `$c` != null)
      CollectionsKt.listOf(new java.lang.Float[]{(java.lang.Float)`$a`.getValue(), (java.lang.Float)`$b`.getValue(), (java.lang.Float)`$c`.getValue()})
      else
      CollectionsKt.listOf(new java.lang.Float[]{0.55F, 0.9F, 0.4F});
   var `index$iv`: Int = 0;

   for (Object item$iv : $this$forEachIndexed$iv) {
      val var44: Int = `index$iv`++;
      if (var44 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      val bh: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) * (var43 as java.lang.Number).floatValue();
      DrawScope.drawRoundRect-u-Aw5IA$default(
         `$this$Canvas`,
         `$color`,
         Offset.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits((float)var44 * bar * 2.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(
               java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - bh
            ) and 4294967295L
         ),
         Size.constructor-impl((long)java.lang.Float.floatToRawIntBits(bar) shl 32 or (long)java.lang.Float.floatToRawIntBits(bh) and 4294967295L),
         CornerRadius.constructor-impl(
            (long)java.lang.Float.floatToRawIntBits(bar / 2.0F) shl 32 or (long)java.lang.Float.floatToRawIntBits(bar / 2.0F) and 4294967295L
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

fun `PlayingBars_KTwxG1Y$lambda$1`(
   `$color`: Long, `$modifier`: Modifier, `$moving`: Boolean, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   PlayingBars-KTwxG1Y(`$color`, `$modifier`, `$moving`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$AuralysSlider$lambda$10`(`$change$delegate`: State): Function1 {
   return AuralysSlider$lambda$10(`$change$delegate`);
}

@JvmSynthetic
fun `access$AuralysSlider$at`(`width$delegate`: MutableIntState, x: Float): Float {
   return AuralysSlider$at(`width$delegate`, x);
}

@JvmSynthetic
fun `access$AuralysSlider$lambda$11`(`$finished$delegate`: State): Function0 {
   return AuralysSlider$lambda$11(`$finished$delegate`);
}

@JvmSynthetic
fun `access$AuralysSlider$lambda$5`(`$dragging$delegate`: MutableState, var1: Boolean) {
   AuralysSlider$lambda$5(`$dragging$delegate`, var1);
}

@JvmSynthetic
fun `access$AuralysField_yKJFJhA$lambda$1`(`$focused$delegate`: MutableState): Boolean {
   return AuralysField_yKJFJhA$lambda$1(`$focused$delegate`);
}
// $VF: Class flags could not be determined
@JvmSynthetic
internal class WhenMappings {
   @JvmStatic
   fun {
      val var0: IntArray = new int[CaptionKind.values().length];

      try {
         var0[CaptionKind.Minimize.ordinal()] = 1;
      } catch (var5: NoSuchFieldError) {
      }

      try {
         var0[CaptionKind.Maximize.ordinal()] = 2;
      } catch (var4: NoSuchFieldError) {
      }

      try {
         var0[CaptionKind.Restore.ordinal()] = 3;
      } catch (var3: NoSuchFieldError) {
      }

      try {
         var0[CaptionKind.Close.ordinal()] = 4;
      } catch (var2: NoSuchFieldError) {
      }

      $EnumSwitchMapping$0 = var0;
   }
}
