
package com.auralys.desktop

import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.gestures.DragGestureDetectorKt
import androidx.compose.foundation.gestures.TapGestureDetectorKt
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
import androidx.compose.foundation.layout.Arrangement.Horizontal
import androidx.compose.foundation.layout.Arrangement.Vertical
import androidx.compose.foundation.shape.RoundedCornerShapeKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalMap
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.PointerInputEventHandler
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.OnRemeasuredModifierKt
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import java.util.ArrayList
import java.util.Arrays
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 35121426, startOffset = 1476, endOffset = 2666)
private fun BandSlider(gain: Float, onChange: (Float) -> Unit, modifier: Modifier = ...) {
   `$composer` = `$composer`.startRestartGroup(35121426);
   ComposerKt.sourceInformation(
      `$composer`, "C(BandSlider)N(gain,onChange,modifier)35@1589L7,36@1615L58,42@1885L39,43@1957L44,44@2034L89,38@1782L882:PlayerDialogs.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(gain)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onChange)) 32 else 16;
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
         ComposerKt.traceEventStart(35121426, `$dirty`, -1, "com.auralys.desktop.BandSlider (PlayerDialogs.kt:34)");
      }

      val `height$delegate`: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(`height$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -608043476, "CC(remember):PlayerDialogs.kt#9igjgp");
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var77: Any = SnapshotIntStateKt.mutableIntStateOf(1);
         `$composer`.updateRememberedValue(var77);
         var10000 = var77;
      } else {
         var10000 = `$changed$iv`;
      }

      val `modifier$iv`: MutableIntState = var10000 as MutableIntState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier, Dp.constructor-impl((float)30)), Dp.constructor-impl((float)160));
      ComposerKt.sourceInformationMarkerStart(`$composer`, -608034855, "CC(remember):PlayerDialogs.kt#9igjgp");
      `$changed$iv` = `$composer`.rememberedValue();
      var var92: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         var92 = PlayerDialogsKt::BandSlider$lambda$4$0;
         `$composer`.updateRememberedValue(var92);
         var92 = var92;
      } else {
         var92 = `$changed$iv`;
      }

      val var53: Function1 = var92 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = OnRemeasuredModifierKt.onSizeChanged((Modifier)var10000, var53);
      var92 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -608032546, "CC(remember):PlayerDialogs.kt#9igjgp");
      var var62: Boolean = (`$dirty` and 112) == 32;
      `$changed$iv` = `$composer`.rememberedValue();
      var var10002: Any;
      if (!var62 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10002 = `$changed$iv`;
      } else {
         val var48: PointerInputEventHandler = new PointerInputEventHandler(onChange, `modifier$iv`) {
            {
               this.$onChange = `$onChange`;
               this.$height$delegate = `$height$delegate`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = TapGestureDetectorKt.detectTapGestures$default(
                  `$this$invoke`, null, null, null, <unrepresentable>::invoke$lambda$0, `$completion`, 7, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(Function1 $onChange, MutableIntState $height$delegate, Offset it) {
               `$onChange`.invoke(
                  PlayerDialogsKt.access$BandSlider$at(`$height$delegate`, java.lang.Float.intBitsToFloat((int)(it.unbox-impl() and 4294967295L)))
               );
               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var48);
         var10002 = var48;
      }

      val var54: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var92, var54);
      var92 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -608030037, "CC(remember):PlayerDialogs.kt#9igjgp");
      var62 = (`$dirty` and 112) == 32;
      `$changed$iv` = `$composer`.rememberedValue();
      if (!var62 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10002 = `$changed$iv`;
      } else {
         val var85: PointerInputEventHandler = new PointerInputEventHandler(onChange, `modifier$iv`) {
            {
               this.$onChange = `$onChange`;
               this.$height$delegate = `$height$delegate`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = DragGestureDetectorKt.detectDragGestures$default(
                  `$this$invoke`, null, null, null, <unrepresentable>::invoke$lambda$0, `$completion`, 7, null
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$0(Function1 $onChange, MutableIntState $height$delegate, PointerInputChange change, Offset var3) {
               change.consume();
               `$onChange`.invoke(
                  PlayerDialogsKt.access$BandSlider$at(`$height$delegate`, java.lang.Float.intBitsToFloat((int)(change.getPosition-F1C5BW0() and 4294967295L)))
               );
               return Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var85);
         var10002 = var85;
      }

      val var55: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var56: Modifier = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var92, var55);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var81: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var56);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var81, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$BandSlider_u24lambda_u247`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -240610030, "C46@2172L486,46@2141L517:PlayerDialogs.kt#31dvcs");
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1116139310, "CC(remember):PlayerDialogs.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(skin) or (`$dirty` and 14) == 4;
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var92 = `it$ivx`;
      } else {
         var92 = PlayerDialogsKt::BandSlider$lambda$7$0$0;
         `$composer`.updateRememberedValue(var92);
         var92 = var92;
      }

      val var45: Function1 = var92 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var10000, var45, `$composer`, 6);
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

   val var91: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var91 != null) {
      var91.updateScope(PlayerDialogsKt::BandSlider$lambda$8);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1482852980, startOffset = 2680, endOffset = 4452)
public fun EqualizerDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1482852980);
   ComposerKt.sourceInformation(
      `$composer`, "C(EqualizerDialog)N(dismiss)60@2748L7,61@2785L7,62@2811L52,63@2881L51,64@3030L1255,90@4287L163,64@2937L1513:PlayerDialogs.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1482852980, `$dirty`, -1, "com.auralys.desktop.EqualizerDialog (PlayerDialogs.kt:59)");
      }

      val player: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$this$cache$iv`: Any = `$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$this$cache$iv` as Skin;
      val `preset$delegate`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `invalid$iv`: Any = `$composer`.consume(`preset$delegate`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var16: PlayerController = `invalid$iv` as PlayerController;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -907424248, "CC(remember):PlayerDialogs.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var26: Any = SnapshotStateKt.mutableStateOf$default(Store.INSTANCE.getSettings().getEqPreset(), null, 2, null);
         `$composer`.updateRememberedValue(var26);
         var10000 = var26;
      } else {
         var10000 = `$i$f$cache`;
      }

      val var17: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -907422009, "CC(remember):PlayerDialogs.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var28: Any = SnapshotStateKt.mutableStateOf$default(Store.INSTANCE.getSettings().getEqGains(), null, 2, null);
         `$composer`.updateRememberedValue(var28);
         var10000 = var28;
      } else {
         var10000 = `it$ivx`;
      }

      val var19: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      OverlayKt.DialogFrame(
         "Equalizer",
         "Atur nada sesuai selera. Perubahan langsung terdengar.",
         ComposableLambdaKt.rememberComposableLambda(-481057444, true, PlayerDialogsKt::EqualizerDialog$lambda$6, `$composer`, 54) as (Composer?, Int?) -> Unit,
         ComposableLambdaKt.rememberComposableLambda(34463005, true, PlayerDialogsKt::EqualizerDialog$lambda$7, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3510,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var30: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var30 != null) {
      var30.updateScope(PlayerDialogsKt::EqualizerDialog$lambda$8);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -100495537, startOffset = 4466, endOffset = 5594)
public fun SleepDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-100495537);
   ComposerKt.sourceInformation(`$composer`, "C(SleepDialog)N(dismiss)98@4530L7,99@4567L7,104@4935L455,110@5398L194,101@4649L943:PlayerDialogs.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-100495537, `$dirty`, -1, "com.auralys.desktop.SleepDialog (PlayerDialogs.kt:97)");
      }

      val player: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$i$f$getCurrent`: Any = `$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$i$f$getCurrent` as Skin;
      val active: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var10: Any = `$composer`.consume(active);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var12: PlayerController = var10 as PlayerController;
      OverlayKt.DialogFrame(
         "Timer tidur",
         if ((var10 as PlayerController).getSleepRemainingMs() > 0L)
            "Berhenti dalam ${ComponentsKt.formatTime((var10 as PlayerController).getSleepRemainingMs())}."
            else
            (
               if ((var10 as PlayerController).getSleepEndOfSong())
                  "Berhenti setelah lagu ini selesai."
                  else
                  "Musik berhenti sendiri dengan suara yang mengecil pelan."
            ),
         ComposableLambdaKt.rememberComposableLambda(306535991, true, PlayerDialogsKt::SleepDialog$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         ComposableLambdaKt.rememberComposableLambda(982228600, true, PlayerDialogsKt::SleepDialog$lambda$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3462,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(PlayerDialogsKt::SleepDialog$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1480714775, startOffset = 5608, endOffset = 7839)
public fun SoundDialog(dismiss: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1480714775);
   ComposerKt.sourceInformation(`$composer`, "C(SoundDialog)N(dismiss)118@5672L7,119@5709L7,120@5865L1845,151@7712L125,120@5721L2116:PlayerDialogs.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1480714775, `$dirty`, -1, "com.auralys.desktop.SoundDialog (PlayerDialogs.kt:117)");
      }

      val player: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$i$f$getCurrent`: Any = `$composer`.consume(player);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$i$f$getCurrent` as Skin;
      val `this_$iv`: CompositionLocal = NavKt.getLocalPlayer() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var10: Any = `$composer`.consume(`this_$iv`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      OverlayKt.DialogFrame(
         "Gaya suara",
         "Kecepatan dan nada bergerak bersamaan, seperti piringan hitam yang diputar lebih cepat atau lebih pelan.",
         ComposableLambdaKt.rememberComposableLambda(1887746303, true, PlayerDialogsKt::SoundDialog$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         ComposableLambdaKt.rememberComposableLambda(-1731528384, true, PlayerDialogsKt::SoundDialog$lambda$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3510,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(PlayerDialogsKt::SoundDialog$lambda$2);
   }
}

fun `BandSlider$lambda$1`(`$height$delegate`: MutableIntState): Int {
   return (`$height$delegate` as IntState).getIntValue();
}

fun `BandSlider$lambda$2`(`$height$delegate`: MutableIntState, var1: Int) {
   `$height$delegate`.setIntValue(var1);
}

fun `BandSlider$at`(`height$delegate`: MutableIntState, y: Float): Float {
   return (int)(((1.0F - RangesKt.coerceIn(y / (float)BandSlider$lambda$1(`height$delegate`), 0.0F, 1.0F)) * 24.0F - 12.0F) * 2) / 2.0F;
}

fun `EqualizerDialog$lambda$1`(`$preset$delegate`: MutableState<java.lang.String>): java.lang.String {
   return (`$preset$delegate` as State).getValue() as java.lang.String;
}

fun `EqualizerDialog$lambda$2`(`$preset$delegate`: MutableState<java.lang.String>, var1: java.lang.String) {
   `$preset$delegate`.setValue(var1);
}

fun `EqualizerDialog$lambda$4`(`$gains$delegate`: MutableState<java.util.List<java.lang.Float>>): MutableList<java.lang.Float> {
   return (`$gains$delegate` as State).getValue() as MutableList<java.lang.Float>;
}

fun `EqualizerDialog$lambda$5`(`$gains$delegate`: MutableState<java.util.List<java.lang.Float>>, var1: MutableList<java.lang.Float>) {
   `$gains$delegate`.setValue(var1);
}

fun `BandSlider$lambda$4$0`(`$height$delegate`: MutableIntState, it: IntSize): Unit {
   BandSlider$lambda$2(`$height$delegate`, RangesKt.coerceAtLeast((int)(it.unbox-impl() and 4294967295L), 1));
   return Unit.INSTANCE;
}

fun `BandSlider$lambda$7$0$0`(`$skin`: Skin, `$gain`: Float, `$this$Canvas`: DrawScope): Unit {
   val cx: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) / 2;
   DrawScope.drawLine-NGM6Ib0$default(
      `$this$Canvas`,
      Color.copy-wmQWz5c$default(`$skin`.getText-0d7_KjU(), 0.2F, 0.0F, 0.0F, 0.0F, 14, null),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(0.0F) and 4294967295L),
      Offset.constructor-impl(
         (long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(
            java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L))
         ) and 4294967295L
      ),
      `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)3)),
      StrokeCap.Companion.getRound-KaPHkGw(),
      null,
      0.0F,
      null,
      0,
      480,
      null
   );
   val var17: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) / 2;
   val var22: Float = java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) * (1.0F - (`$gain` + 12.0F) / 24.0F);
   DrawScope.drawLine-NGM6Ib0$default(
      `$this$Canvas`,
      `$skin`.getInk-0d7_KjU(),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(var17) and 4294967295L),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(var22) and 4294967295L),
      `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)4)),
      StrokeCap.Companion.getRound-KaPHkGw(),
      null,
      0.0F,
      null,
      0,
      480,
      null
   );
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$Canvas`,
      `$skin`.getInk-0d7_KjU(),
      `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)8)),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(var22) and 4294967295L),
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
   DrawScope.drawCircle-VaOC9Bg$default(
      `$this$Canvas`,
      `$skin`.getSheet-0d7_KjU(),
      `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)3)),
      Offset.constructor-impl((long)java.lang.Float.floatToRawIntBits(cx) shl 32 or (long)java.lang.Float.floatToRawIntBits(var22) and 4294967295L),
      0.0F,
      null,
      null,
      0,
      120,
      null
   );
   return Unit.INSTANCE;
}

fun `BandSlider$lambda$8`(
   `$gain`: Float, `$onChange`: Function1, `$modifier`: Modifier, `$$changed`: Int, `$$default`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   BandSlider(`$gain`, `$onChange`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1), `$$default`);
   return Unit.INSTANCE;
}

fun `EqualizerDialog$lambda$6$0$0$0$0$0`(
   `$name`: java.lang.String, `$player`: PlayerController, `$preset$delegate`: MutableState, `$gains$delegate`: MutableState
): Unit {
   EqualizerDialog$lambda$2(`$preset$delegate`, `$name`);
   EqualizerDialog$lambda$5(`$gains$delegate`, MapsKt.getValue(AudioKt.getEqPresets(), `$name`) as MutableList<java.lang.Float>);
   `$player`.changeEq(`$name`, EqualizerDialog$lambda$4(`$gains$delegate`));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 748398263, startOffset = 3171, endOffset = 3472)
fun `EqualizerDialog$lambda$6$0$0`(
   `$player`: PlayerController,
   `$preset$delegate`: MutableState,
   `$gains$delegate`: MutableState,
   `$this$FlowRow`: FlowRowScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*68@3269L171,68@3242L198:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(748398263, `$changed`, -1, "com.auralys.desktop.EqualizerDialog.<anonymous>.<anonymous>.<anonymous> (PlayerDialogs.kt:67)");
      }

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val name: java.lang.String = `element$iv` as java.lang.String;
         var var10000: java.lang.String = `element$iv` as java.lang.String;
         val var10001: Boolean = EqualizerDialog$lambda$1(`$preset$delegate`) == `element$iv` as java.lang.String;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1058815250, "CC(remember):PlayerDialogs.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changed(name) or `$composer`.changedInstance(`$player`);
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var20: Function0 = PlayerDialogsKt::EqualizerDialog$lambda$6$0$0$0$0$0;
            var10000 = name;
            `$composer`.updateRememberedValue(var20);
            var10002 = var20;
         }

         val var22: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var10001, var22, `$composer`, 0);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `EqualizerDialog$lambda$6$0$1$0$0$0$0`(`$player`: PlayerController, `$gains$delegate`: MutableState, `$i`: Int, `$preset$delegate`: MutableState, g: Float): Unit {
   val var5: java.util.List = CollectionsKt.toMutableList(EqualizerDialog$lambda$4(`$gains$delegate`));
   var5.set(`$i`, g);
   EqualizerDialog$lambda$5(`$gains$delegate`, var5);
   EqualizerDialog$lambda$2(`$preset$delegate`, "Kustom");
   `$player`.changeEq("Kustom", EqualizerDialog$lambda$4(`$gains$delegate`));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -481057444, startOffset = 3030, endOffset = 4285)
fun `EqualizerDialog$lambda$6`(
   `$player`: PlayerController, `$preset$delegate`: MutableState, `$gains$delegate`: MutableState, `$skin`: Skin, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C65@3040L1239:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-481057444, `$changed`, -1, "com.auralys.desktop.EqualizerDialog.<anonymous> (PlayerDialogs.kt:65)");
      }

      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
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
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$EqualizerDialog_u24lambda_u246_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1763718009, "C66@3171L301,66@3061L411,75@3485L30,76@3528L741:PlayerDialogs.kt#31dvcs");
      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(748398263, true, PlayerDialogsKt::EqualizerDialog$lambda$6$0$0, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         57
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)18)), `$composer`, 6);
      val var115: Modifier = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      val var118: Horizontal = Arrangement.INSTANCE.getSpaceBetween() as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(var118, Alignment.Companion.getTop(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
      val `$changed$iv$ivx`: Int = 112 and 54 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var115);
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
      val `$changedxx`: Int = 6 or 112 and 54 shr 6;
      val `$composerx`: Composer = `$composer`;
      val `$this$EqualizerDialog_u24lambda_u246_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -787417577, "C:PlayerDialogs.kt#31dvcs");
      `$composer`.startReplaceGroup(-995231644);
      ComposerKt.sourceInformation(`$composer`, "*78@3682L555");
      val `$this$forEachIndexed$iv`: java.lang.Iterable = AudioKt.getEqBands();
      var `index$iv`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var67: Int = `index$iv`++;
         if (var67 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val label: java.lang.String = `item$iv` as java.lang.String;
         val `horizontalAlignment$iv`: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getCenterHorizontally();
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
         val `measurePolicy$ivxx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), `horizontalAlignment$iv`, `$composerx`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val `$changed$iv$ivxx`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(
            `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
         );
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, `modifier$ivx`);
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
         val `$changed$ivxx`: Int = 14 and `$changed$iv$iv$ivxx` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         val `$changedxxx`: Int = 6 or 112 and 384 shr 6;
         val `$this$EqualizerDialog_u24lambda_u246_u240_u241_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -1614204111, "C79@3767L110,80@3923L216,80@3902L238,85@4165L50:PlayerDialogs.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            if (EqualizerDialog$lambda$4(`$gains$delegate`).get(var67).floatValue() > 0.0F)
               "+${(int)EqualizerDialog$lambda$4(`$gains$delegate`).get(var67).floatValue()}"
               else
               java.lang.String.valueOf((int)EqualizerDialog$lambda$4(`$gains$delegate`).get(var67).floatValue()),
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
            `$composerx`,
            0,
            0,
            131066
         );
         val var122: Float = EqualizerDialog$lambda$4(`$gains$delegate`).get(var67).floatValue();
         ComposerKt.sourceInformationMarkerStart(`$composerx`, -1714634326, "CC(remember):PlayerDialogs.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composerx`.changed(var67) or `$composerx`.changedInstance(`$player`);
         val `it$iv`: Any = `$composerx`.rememberedValue();
         val var123: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var123 = `it$iv`;
         } else {
            val var109: Function1 = PlayerDialogsKt::EqualizerDialog$lambda$6$0$1$0$0$0$0;
            `$composerx`.updateRememberedValue(var109);
            var123 = var109;
         }

         val var119: Function1 = var123 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composerx`);
         BandSlider(var122, var119, null, `$composerx`, 0, 4);
         TextKt.Text-Nvy7gAk(
            label,
            null,
            `$skin`.getFaint-0d7_KjU(),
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
            T.INSTANCE.getCaption(),
            `$composerx`,
            0,
            0,
            131066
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

   return Unit.INSTANCE;
}

fun `EqualizerDialog$lambda$7$0$0`(`$player`: PlayerController, `$preset$delegate`: MutableState, `$gains$delegate`: MutableState): Unit {
   EqualizerDialog$lambda$2(`$preset$delegate`, "Datar");
   val var3: Byte = 10;
   val var4: ArrayList = new ArrayList(10);

   for (int var5 = 0; var5 < var3; var5++) {
      var4.add(0.0F);
   }

   EqualizerDialog$lambda$5(`$gains$delegate`, var4);
   `$player`.changeEq("Datar", EqualizerDialog$lambda$4(`$gains$delegate`));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 34463005, startOffset = 4287, endOffset = 4450)
fun `EqualizerDialog$lambda$7`(
   `$player`: PlayerController,
   `$dismiss`: Function0,
   `$preset$delegate`: MutableState,
   `$gains$delegate`: MutableState,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C91@4317L78,91@4297L99,92@4405L39:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(34463005, `$changed`, -1, "com.auralys.desktop.EqualizerDialog.<anonymous> (PlayerDialogs.kt:91)");
      }

      var var10000: java.lang.String = "Setel ulang";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1240789525, "CC(remember):PlayerDialogs.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$player`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var15: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var15 = `it$iv`;
      } else {
         var15 = PlayerDialogsKt::EqualizerDialog$lambda$7$0$0;
         var10000 = "Setel ulang";
         `$composer`.updateRememberedValue(var15);
         var15 = var15;
      }

      val var6: Function0 = var15 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var6, null, null, false, false, false, `$composer`, 6, 124);
      WidgetsKt.Pill("Selesai", `$dismiss`, null, null, true, false, false, `$composer`, 24582, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `EqualizerDialog$lambda$8`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   EqualizerDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SleepDialog$lambda$0$0$0$0$0`(`$player`: PlayerController, `$m`: Int, `$dismiss`: Function0): Unit {
   `$player`.setSleepTimer(`$m`);
   Toasts.show$default(Toasts.INSTANCE, "Timer tidur $`$m` menit", false, null, null, 14, null);
   `$dismiss`.invoke();
   return Unit.INSTANCE;
}

fun `SleepDialog$lambda$0$0$1$0`(`$player`: PlayerController, `$dismiss`: Function0): Unit {
   `$player`.setSleepEndOfSong();
   Toasts.show$default(Toasts.INSTANCE, "Berhenti setelah lagu ini", false, null, null, 14, null);
   `$dismiss`.invoke();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1146342428, startOffset = 5059, endOffset = 5380)
fun `SleepDialog$lambda$0$0`(`$player`: PlayerController, `$dismiss`: Function0, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C107@5283L83,107@5241L125:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1146342428, `$changed`, -1, "com.auralys.desktop.SleepDialog.<anonymous>.<anonymous> (PlayerDialogs.kt:106)");
      }

      `$composer`.startReplaceGroup(2123447216);
      ComposerKt.sourceInformation(`$composer`, "*106@5147L75,106@5123L99");

      val var25: java.lang.Iterable;
      for (Object element$iv : var25) {
         val `it$iv`: Int = (`$i$f$cache` as java.lang.Number).intValue();
         val var10000: java.lang.String = "$`it$iv` menit";
         var var10001: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 449575007, "CC(remember):PlayerDialogs.kt#9igjgp");
         val `value$iv`: Boolean = `$composer`.changedInstance(`$player`) or `$composer`.changed(`it$iv`) or `$composer`.changed(`$dismiss`);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`value$iv` && `it$ivx` != Composer.Companion.getEmpty()) {
            var10002 = `it$ivx`;
         } else {
            val var19: Function0 = PlayerDialogsKt::SleepDialog$lambda$0$0$0$0$0;
            var10001 = false;
            `$composer`.updateRememberedValue(var19);
            var10002 = var19;
         }

         val var21: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var10001, var21, `$composer`, 48);
      }

      `$composer`.endReplaceGroup();
      var var31: java.lang.String = "Akhir lagu";
      val var32: Boolean = `$player`.getSleepEndOfSong();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2123452783, "CC(remember):PlayerDialogs.kt#9igjgp");
      val var27: Boolean = `$composer`.changedInstance(`$player`) or `$composer`.changed(`$dismiss`);
      val var29: Any = `$composer`.rememberedValue();
      val var33: Any;
      if (!var27 && var29 != Composer.Companion.getEmpty()) {
         var33 = var29;
      } else {
         val var24: Function0 = PlayerDialogsKt::SleepDialog$lambda$0$0$1$0;
         var31 = "Akhir lagu";
         `$composer`.updateRememberedValue(var24);
         var33 = var24;
      }

      val var26: Function0 = var33 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Chip(var31, var32, var26, `$composer`, 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 306535991, startOffset = 4935, endOffset = 5390)
fun `SleepDialog$lambda$0`(`$player`: PlayerController, `$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C105@5059L321,105@4949L431:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(306535991, `$changed`, -1, "com.auralys.desktop.SleepDialog.<anonymous> (PlayerDialogs.kt:105)");
      }

      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(1146342428, true, PlayerDialogsKt::SleepDialog$lambda$0$0, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         57
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SleepDialog$lambda$1$0$0`(`$player`: PlayerController, `$dismiss`: Function0): Unit {
   `$player`.setSleepTimer(null);
   Toasts.show$default(Toasts.INSTANCE, "Timer tidur dimatikan", false, null, null, 14, null);
   `$dismiss`.invoke();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 982228600, startOffset = 5398, endOffset = 5592)
fun `SleepDialog$lambda$1`(`$active`: Boolean, `$player`: PlayerController, `$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C112@5546L40:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(982228600, `$changed`, -1, "com.auralys.desktop.SleepDialog.<anonymous> (PlayerDialogs.kt:111)");
      }

      if (!`$active`) {
         `$composer`.startReplaceGroup(-39827158);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-971119699);
         ComposerKt.sourceInformation(`$composer`, "111@5442L79,111@5420L117");
         var var10000: java.lang.String = "Matikan timer";
         ComposerKt.sourceInformationMarkerStart(`$composer`, -971119033, "CC(remember):PlayerDialogs.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$player`) or `$composer`.changed(`$dismiss`);
         val `it$iv`: Any = `$composer`.rememberedValue();
         var var14: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var14 = `it$iv`;
         } else {
            var14 = PlayerDialogsKt::SleepDialog$lambda$1$0$0;
            var10000 = "Matikan timer";
            `$composer`.updateRememberedValue(var14);
            var14 = var14;
         }

         val var5: Function0 = var14 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var5, null, null, false, false, true, `$composer`, 1572870, 60);
         `$composer`.endReplaceGroup();
      }

      WidgetsKt.Pill("Tutup", `$dismiss`, null, null, !`$active`, false, false, `$composer`, 6, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SleepDialog$lambda$2`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SleepDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SoundDialog$lambda$0$0$0$0$0$0`(`$player`: PlayerController, `$s`: SoundStyle): Unit {
   `$player`.applyStyle(`$s`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1923194842, startOffset = 6008, endOffset = 6835)
fun `SoundDialog$lambda$0$0$0`(`$player`: PlayerController, `$skin`: Skin, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*125@6159L24,125@6145L79,130@6408L103,126@6245L558:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1923194842, `$changed`, -1, "com.auralys.desktop.SoundDialog.<anonymous>.<anonymous>.<anonymous> (PlayerDialogs.kt:123)");
      }

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val s: SoundStyle = `element$iv` as SoundStyle;
         val selected: Boolean = `$player`.getStyle() === `element$iv` as SoundStyle;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1033799571, "CC(remember):PlayerDialogs.kt#9igjgp");
         val `horizontalAlignment$iv`: Boolean = `$composer`.changedInstance(`$player`) or `$composer`.changed(s.ordinal());
         val `$changed$iv`: Any = `$composer`.rememberedValue();
         val var10000: Any;
         if (!`horizontalAlignment$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
            var10000 = `$changed$iv`;
         } else {
            val `modifier$iv$iv`: Any = PlayerDialogsKt::SoundDialog$lambda$0$0$0$0$0$0;
            `$composer`.updateRememberedValue(`modifier$iv$iv`);
            var10000 = `modifier$iv$iv`;
         }

         val `modifier$iv`: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         val var59: Modifier = PaddingKt.padding-VpY3zN4(
            SurfacesKt.surface(
               SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)156))
                  .then(MotionKt.rememberTouch(`modifier$iv`, false, 1.03F, 0.96F, null, `$composer`, 3456, 18).getModifier()),
               Surf.Control,
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)16)) as Shape,
               selected,
               false,
               `$composer`,
               48,
               8
            ),
            Dp.constructor-impl((float)14),
            Dp.constructor-impl((float)12)
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         val var54: MeasurePolicy = ColumnKt.columnMeasurePolicy(
            Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
         );
         val `$changed$iv$iv`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var59);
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
         androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var54, ComposeUiNode.Companion.getSetMeasurePolicy());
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
         val `$changedx`: Int = 6 or 112 and 0 shr 6;
         val `$this$SoundDialog_u24lambda_u240_u240_u240_u240_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1777681171, "C133@6636L30,134@6691L90:PlayerDialogs.kt#31dvcs");
         TextKt.Text-Nvy7gAk(
            s.getLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 0, 0, 131070
         );
         TextKt.Text-Nvy7gAk(
            s.getNote(),
            PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)2), 0.0F, 0.0F, 13, null),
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
            48,
            0,
            131064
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

fun `SoundDialog$lambda$0$0$2$0`(`$player`: PlayerController, it: Float): Unit {
   `$player`.changeSpeed((float)((int)((0.5F + it * 1.5F) * (float)20)) / 20.0F);
   return Unit.INSTANCE;
}

fun `SoundDialog$lambda$0$0$4$0`(`$player`: PlayerController, it: Float): Unit {
   `$player`.changeReverb((float)((int)(it * (float)20)) / 20.0F);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1887746303, startOffset = 5865, endOffset = 7710)
fun `SoundDialog$lambda$0`(`$player`: PlayerController, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C121@5875L1829:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1887746303, `$changed`, -1, "com.auralys.desktop.SoundDialog.<anonymous> (PlayerDialogs.kt:121)");
      }

      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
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
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SoundDialog_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         2035750248,
         "C122@6008L827,122@5896L939,138@6848L30,139@6891L231,143@7179L63,143@7135L147,144@7295L29,145@7337L227,149@7606L48,149@7577L117:PlayerDialogs.kt#31dvcs"
      );
      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(1923194842, true, PlayerDialogsKt::SoundDialog$lambda$0$0$0, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         57
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)), `$composer`, 6);
      var `invalid$iv`: androidx.compose.ui.Alignment.Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
      var `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `invalid$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      var `$changed$iv$ivx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
      var `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      var `$changedxx`: Int = 6 or 112 and 384 shr 6;
      var `$this$SoundDialog_u24lambda_u240_u240_u243`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1762149399, "C140@6961L74,141@7052L56:PlayerDialogs.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Kecepatan dan nada",
         RowScope.weight$default(`$this$SoundDialog_u24lambda_u240_u240_u243`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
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
         6,
         0,
         131068
      );
      val var106: Array<Any> = new Object[]{`$player`.getSpeed()};
      val var110: java.lang.String = java.lang.String.format("%.2f", Arrays.copyOf(var106, var106.length));
      TextKt.Text-Nvy7gAk(
         "$var110x", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 0, 0, 131070
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var111: Float = (`$player`.getSpeed() - 0.5F) / 1.5F;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 342803348, "CC(remember):PlayerDialogs.kt#9igjgp");
      val var76: Boolean = `$composer`.changedInstance(`$player`);
      var var80: Any = `$composer`.rememberedValue();
      var var114: Any;
      if (!var76 && var80 != Composer.Companion.getEmpty()) {
         var114 = var80;
      } else {
         val var63: Function1 = PlayerDialogsKt::SoundDialog$lambda$0$0$2$0;
         `$composer`.updateRememberedValue(var63);
         var114 = var63;
      }

      val var67: Function1 = var114 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(
         var111, var67, SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), null, false, false, false, `$composer`, 1573248, 56
      );
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)6)), `$composer`, 6);
      `invalid$iv` = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      `modifier$ivx` = Modifier.Companion as Modifier;
      `measurePolicy$ivx` = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), `invalid$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      `$changed$iv$ivx` = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$ivx` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$ivx` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$ivx` = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
      `factory$iv$iv$ivx` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$ivx` = 6 or 896 and `$changed$iv$ivx` shl 6;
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash()
      );
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
      `$changed$ivx` = 14 and `$changed$iv$iv$ivx` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      `$changedxx` = 6 or 112 and 384 shr 6;
      `$this$SoundDialog_u24lambda_u240_u240_u243` = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1046366716, "C146@7407L68,147@7492L58:PlayerDialogs.kt#31dvcs");
      TextKt.Text-Nvy7gAk(
         "Gema ruangan",
         RowScope.weight$default(`$this$SoundDialog_u24lambda_u240_u240_u243`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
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
         6,
         0,
         131068
      );
      TextKt.Text-Nvy7gAk(
         "${(int)(`$player`.getReverb() * (float)100)}%",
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
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var113: Float = `$player`.getReverb();
      ComposerKt.sourceInformationMarkerStart(`$composer`, 342816997, "CC(remember):PlayerDialogs.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$player`);
      var80 = `$composer`.rememberedValue();
      if (!`invalid$ivx` && var80 != Composer.Companion.getEmpty()) {
         var114 = var80;
      } else {
         val var109: Function1 = PlayerDialogsKt::SoundDialog$lambda$0$0$4$0;
         `$composer`.updateRememberedValue(var109);
         var114 = var109;
      }

      val var70: Function1 = var114 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(
         var113, var70, SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), null, false, false, false, `$composer`, 1573248, 56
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

fun `SoundDialog$lambda$1$0$0`(`$player`: PlayerController): Unit {
   `$player`.applyStyle(SoundStyle.NORMAL);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1731528384, startOffset = 7712, endOffset = 7837)
fun `SoundDialog$lambda$1`(`$player`: PlayerController, `$dismiss`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C152@7742L40,152@7722L61,153@7792L39:PlayerDialogs.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1731528384, `$changed`, -1, "com.auralys.desktop.SoundDialog.<anonymous> (PlayerDialogs.kt:152)");
      }

      var var10000: java.lang.String = "Setel ulang";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1846432472, "CC(remember):PlayerDialogs.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$player`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var13: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var13 = `it$iv`;
      } else {
         var13 = PlayerDialogsKt::SoundDialog$lambda$1$0$0;
         var10000 = "Setel ulang";
         `$composer`.updateRememberedValue(var13);
         var13 = var13;
      }

      val var4: Function0 = var13 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, null, false, false, false, `$composer`, 6, 124);
      WidgetsKt.Pill("Selesai", `$dismiss`, null, null, true, false, false, `$composer`, 24582, 108);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SoundDialog$lambda$2`(`$dismiss`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SoundDialog(`$dismiss`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$BandSlider$at`(`height$delegate`: MutableIntState, y: Float): Float {
   return BandSlider$at(`height$delegate`, y);
}
