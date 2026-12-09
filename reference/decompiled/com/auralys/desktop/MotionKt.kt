
package com.auralys.desktop

import androidx.compose.animation.core.AnimateAsStateKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.EasingKt
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.foundation.ClickableKt
import androidx.compose.foundation.HoverableKt
import androidx.compose.foundation.interaction.HoverInteractionKt
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.InteractionSourceKt
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteractionKt
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.input.pointer.AwaitPointerEventScope
import androidx.compose.ui.input.pointer.PointerEvent
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.PointerEvent_skikoKt
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.PointerIconKt
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.PointerInputEventHandler
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.LayoutCoordinatesKt
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt

public fun animated(): Boolean {
   return Store.INSTANCE.getSettings().getAnimations() && Quality.INSTANCE.getLevel() < 2;
}

@Composable
@FunctionKeyMeta(key = 967924280, startOffset = 2328, endOffset = 4013)
public fun rememberTouch(
   onClick: (() -> Unit)?,
   enabled: Boolean = ...,
   hoverScale: Float = ...,
   pressScale: Float = ...,
   onSecondary: ((Offset) -> Unit)? = ...
): Touch {
   ComposerKt.sourceInformationMarkerStart(
      `$composer`,
      967924280,
      "C(rememberTouch)N(onClick,enabled,hoverScale,pressScale,onSecondary)62@2537L39,63@2603L25,64@2655L25,65@2699L40,66@2757L169,72@2997L32,73@3057L77:Motion.kt#31dvcs"
   );
   if ((var7 and 2) != 0) {
      enabled = true;
   }

   if ((var7 and 4) != 0) {
      hoverScale = 1.0F;
   }

   if ((var7 and 8) != 0) {
      pressScale = 0.965F;
   }

   if ((var7 and 16) != 0) {
      onSecondary = null;
   }

   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(967924280, `$changed`, -1, "com.auralys.desktop.rememberTouch (Motion.kt:61)");
   }

   ComposerKt.sourceInformationMarkerStart(`$composer`, -1832663425, "CC(remember):Motion.kt#9igjgp");
   var modifier: Any = `$composer`.rememberedValue();
   var var10000: Any;
   if (modifier === Composer.Companion.getEmpty()) {
      val var35: Any = InteractionSourceKt.MutableInteractionSource();
      `$composer`.updateRememberedValue(var35);
      var10000 = var35;
   } else {
      var10000 = modifier;
   }

   val `hovered$delegate`: MutableInteractionSource = var10000 as MutableInteractionSource;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var25: State = HoverInteractionKt.collectIsHoveredAsState(`hovered$delegate` as InteractionSource, `$composer`, 6);
   val `pressed$delegate`: State = PressInteractionKt.collectIsPressedAsState(`hovered$delegate` as InteractionSource, `$composer`, 6);
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1832658240, "CC(remember):Motion.kt#9igjgp");
   val `it$ivx`: Any = `$composer`.rememberedValue();
   if (`it$ivx` === Composer.Companion.getEmpty()) {
      val var43: Any = SnapshotStateKt.mutableStateOf$default(Offset.box-impl(Offset.Companion.getZero-F1C5BW0()), null, 2, null);
      `$composer`.updateRememberedValue(var43);
      var10000 = var43;
   } else {
      var10000 = `it$ivx`;
   }

   val var27: MutableState = var10000 as MutableState;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   val var28: State = AnimateAsStateKt.animateFloatAsState(
      if (!enabled) 1.0F else (if (rememberTouch$lambda$2(`pressed$delegate`)) pressScale else (if (rememberTouch$lambda$1(var25)) hoverScale else 1.0F)),
      (if (animated()) Motion.INSTANCE.getSnap() as FiniteAnimationSpec else AnimationSpecKt.tween$default(0, 0, null, 6, null) as FiniteAnimationSpec) as AnimationSpec,
      0.0F,
      null,
      null,
      `$composer`,
      0,
      28
   );
   var10000 = Modifier.Companion as Modifier;
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1832648712, "CC(remember):Motion.kt#9igjgp");
   var `it$ivxx`: Any = `$composer`.rememberedValue();
   var var57: Any;
   if (`it$ivxx` === Composer.Companion.getEmpty()) {
      var57 = MotionKt::rememberTouch$lambda$7$0;
      `$composer`.updateRememberedValue(var57);
      var57 = var57;
   } else {
      var57 = `it$ivxx`;
   }

   var var31: Function1 = var57 as Function1;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   var10000 = OnGloballyPositionedModifierKt.onGloballyPositioned((Modifier)var10000, var31);
   ComposerKt.sourceInformationMarkerStart(`$composer`, -1832646747, "CC(remember):Motion.kt#9igjgp");
   val var38: Boolean = `$composer`.changed(var28);
   `it$ivxx` = `$composer`.rememberedValue();
   if (!var38 && `it$ivxx` != Composer.Companion.getEmpty()) {
      var57 = `it$ivxx`;
   } else {
      var57 = MotionKt::rememberTouch$lambda$8$0;
      `$composer`.updateRememberedValue(var57);
      var57 = var57;
   }

   var31 = var57 as Function1;
   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   modifier = HoverableKt.hoverable$default(GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, var31), `hovered$delegate`, false, 2, null);
   if (onClick != null && enabled) {
      modifier = ClickableKt.clickable-O2vRcR0$default(
         PointerIconKt.pointerHoverIcon$default((Modifier)modifier, PointerIcon.Companion.getHand(), false, 2, null),
         `hovered$delegate`,
         null,
         false,
         null,
         null,
         onClick,
         28,
         null
      );
   }

   if (onSecondary != null) {
      `$composer`.startReplaceGroup(-977152527);
      ComposerKt.sourceInformation(`$composer`, "82@3433L527");
      var10000 = modifier;
      var57 = onSecondary;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1832634265, "CC(remember):Motion.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$changed` and '\ue000' xor 24576) > 16384 && `$composer`.changed(onSecondary) || (`$changed` and 24576) == 16384;
      `it$ivxx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxx`;
      } else {
         val var24: PointerInputEventHandler = new PointerInputEventHandler(onSecondary, var27) {
            {
               this.$onSecondary = `$onSecondary`;
               this.$origin$delegate = `$origin$delegate`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = `$this$invoke`.awaitPointerEventScope(
                  (
                     new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(this.$onSecondary, this.$origin$delegate, null) {
                        int label;

                        {
                           super(2, `$completionx`);
                           this.$onSecondary = `$onSecondary`;
                           this.$origin$delegate = `$origin$delegate`;
                        }

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        public final Object invokeSuspend(Object $result) {
                           val `$this$awaitPointerEventScope`: AwaitPointerEventScope = this.L$0 as AwaitPointerEventScope;
                           val var12: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           var var10000x: Any;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure(`$result`);
                                 val var10002: Continuation = this as Continuation;
                                 this.L$0 = `$this$awaitPointerEventScope`;
                                 this.label = 1;
                                 var10000x = AwaitPointerEventScope.awaitPointerEvent$default(`$this$awaitPointerEventScope`, null, var10002, 1, null);
                                 if (var10000x === var12) {
                                    return var12;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure(`$result`);
                                 var10000x = `$result`;
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           do {
                              val event: PointerEvent = var10000x as PointerEvent;
                              if (PointerEventType.equals-impl0((var10000x as PointerEvent).getType-7fucELk(), PointerEventType.Companion.getPress-7fucELk())
                                 && PointerEvent_skikoKt.isSecondaryPressed-aHzCx-E((var10000x as PointerEvent).getButtons-ry648PA())) {
                                 var10000x = CollectionsKt.firstOrNull(event.getChanges()) as PointerInputChange;

                                 val `$this$forEach$iv`: java.lang.Iterable;
                                 for (Object element$iv : $this$forEach$iv) {
                                    (`element$iv` as PointerInputChange).consume();
                                 }

                                 this.$onSecondary
                                    .invoke(
                                       Offset.box-impl(
                                          Offset.plus-MK-Hz9U(
                                             MotionKt.access$rememberTouch$lambda$4(this.$origin$delegate),
                                             if (var10000x != null) var10000x.getPosition-F1C5BW0() else Offset.Companion.getZero-F1C5BW0()
                                          )
                                       )
                                    );
                              }

                              val var14: Continuation = this as Continuation;
                              this.L$0 = `$this$awaitPointerEventScope`;
                              this.label = 1;
                              var10000x = AwaitPointerEventScope.awaitPointerEvent$default(`$this$awaitPointerEventScope`, null, var14, 1, null);
                           } while (var10000x != var12);

                           return var12;
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                           val var3: Function2 = new <anonymous constructor>(this.$onSecondary, this.$origin$delegate, `$completionx`);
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
         var10000 = modifier;
         var57 = onSecondary;
         `$composer`.updateRememberedValue(var24);
         var10002 = var24;
      }

      val var33: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      modifier = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var57, var33);
      `$composer`.endReplaceGroup();
   } else {
      `$composer`.startReplaceGroup(-976574966);
      `$composer`.endReplaceGroup();
   }

   val var34: Touch = new Touch((Modifier)modifier, rememberTouch$lambda$1(var25), rememberTouch$lambda$2(`pressed$delegate`));
   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventEnd();
   }

   ComposerKt.sourceInformationMarkerEnd(`$composer`);
   return var34;
}

@Composable
@FunctionKeyMeta(key = -96056352, startOffset = 4111, endOffset = 4632)
public fun Modifier.appear(index: Int = ..., distance: Float = ...): Modifier {
   `$composer`.startReplaceGroup(-96056352);
   ComposerKt.sourceInformation(`$composer`, "C(appear)N(index,distance)102@4232L34,103@4292L101,103@4271L122,107@4407L124,108@4562L68:Motion.kt#31dvcs");
   if ((var5 and 1) != 0) {
      index = 0;
   }

   if ((var5 and 2) != 0) {
      distance = 14.0F;
   }

   if (ComposerKt.isTraceInProgress()) {
      ComposerKt.traceEventStart(-96056352, `$changed`, -1, "com.auralys.desktop.appear (Motion.kt:100)");
   }

   if (!animated()) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      `$composer`.endReplaceGroup();
      return `$this$appear`;
   } else {
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2115837150, "CC(remember):Motion.kt#9igjgp");
      var `invalid$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`invalid$iv` === Composer.Companion.getEmpty()) {
         val var27: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var27);
         var10000 = var27;
      } else {
         var10000 = `invalid$iv`;
      }

      val `t$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2115835163, "CC(remember):Motion.kt#9igjgp");
      val var20: Boolean = (`$changed` and 112 xor 48) > 32 && `$composer`.changed(index) || (`$changed` and 48) == 32;
      `invalid$iv` = `$composer`.rememberedValue();
      var var33: Any;
      if (!var20 && `invalid$iv` != Composer.Companion.getEmpty()) {
         var33 = `invalid$iv`;
      } else {
         var33 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(index, `t$delegate`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$index = `$index`;
               this.$shown$delegate = `$shown$delegate`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10000: Long = RangesKt.coerceAtMost(this.$index, 12) * 38;
                     val var10001: Continuation = this as Continuation;
                     this.label = 1;
                     if (DelayKt.delay(var10000, var10001) === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               MotionKt.access$appear$lambda$2(this.$shown$delegate, true);
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$index, this.$shown$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var33);
         var33 = var33;
      }

      val var18: Function2 = var33 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var18, `$composer`, 6);
      val var19: State = AnimateAsStateKt.animateFloatAsState(
         if (appear$lambda$1(`t$delegate`)) 1.0F else 0.0F,
         AnimationSpecKt.tween$default(420, 0, EasingKt.getFastOutSlowInEasing(), 2, null) as AnimationSpec,
         0.0F,
         null,
         null,
         `$composer`,
         0,
         28
      );
      var10000 = `$this$appear`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2115826556, "CC(remember):Motion.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(var19) or (
         (`$changed` and 896 xor 384) > 256 && `$composer`.changed(distance) || (`$changed` and 384) == 256
      );
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var33 = `it$ivx`;
      } else {
         var33 = MotionKt::appear$lambda$5$0;
         var10000 = `$this$appear`;
         `$composer`.updateRememberedValue(var33);
         var33 = var33;
      }

      val var21: Function1 = var33 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val `$this$cache$iv`: Modifier = GraphicsLayerModifierKt.graphicsLayer((Modifier)var10000, var21);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }

      `$composer`.endReplaceGroup();
      return `$this$cache$iv`;
   }
}

fun `rememberTouch$lambda$1`(`$hovered$delegate`: State<java.lang.Boolean>): Boolean {
   return `$hovered$delegate`.getValue() as java.lang.Boolean;
}

fun `rememberTouch$lambda$2`(`$pressed$delegate`: State<java.lang.Boolean>): Boolean {
   return `$pressed$delegate`.getValue() as java.lang.Boolean;
}

fun `rememberTouch$lambda$4`(`$origin$delegate`: MutableState<Offset>): Long {
   return ((`$origin$delegate` as State).getValue() as Offset).unbox-impl();
}

fun `rememberTouch$lambda$5`(`$origin$delegate`: MutableState<Offset>, var1: Long) {
   `$origin$delegate`.setValue(Offset.box-impl(var1));
}

fun `rememberTouch$lambda$6`(`$scale$delegate`: State<java.lang.Float>): Float {
   return (`$scale$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `appear$lambda$1`(`$shown$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$shown$delegate` as State).getValue() as java.lang.Boolean;
}

fun `appear$lambda$2`(`$shown$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$shown$delegate`.setValue(var1);
}

fun `appear$lambda$4`(`$t$delegate`: State<java.lang.Float>): Float {
   return (`$t$delegate`.getValue() as java.lang.Number).floatValue();
}

fun `rememberTouch$lambda$7$0`(`$origin$delegate`: MutableState, it: LayoutCoordinates): Unit {
   rememberTouch$lambda$5(`$origin$delegate`, LayoutCoordinatesKt.positionInRoot(it));
   return Unit.INSTANCE;
}

fun `rememberTouch$lambda$8$0`(`$scale$delegate`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setScaleX(rememberTouch$lambda$6(`$scale$delegate`));
   `$this$graphicsLayer`.setScaleY(rememberTouch$lambda$6(`$scale$delegate`));
   return Unit.INSTANCE;
}

fun `appear$lambda$5$0`(`$distance`: Float, `$t$delegate`: State, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha(appear$lambda$4(`$t$delegate`));
   `$this$graphicsLayer`.setTranslationY((1.0F - appear$lambda$4(`$t$delegate`)) * `$distance`);
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$rememberTouch$lambda$4`(`$origin$delegate`: MutableState): Long {
   return rememberTouch$lambda$4(`$origin$delegate`);
}

@JvmSynthetic
fun `access$appear$lambda$2`(`$shown$delegate`: MutableState, var1: Boolean) {
   appear$lambda$2(`$shown$delegate`, var1);
}
