
package com.auralys.desktop.poster

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.CanvasKt
import androidx.compose.foundation.FocusableKt
import androidx.compose.foundation.ImageKt
import androidx.compose.foundation.ScrollKt
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.BoxWithConstraintsKt
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.FlowLayoutKt
import androidx.compose.foundation.layout.FlowRowScope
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
import androidx.compose.material.icons.Icons.Rounded
import androidx.compose.material.icons.rounded.AddKt
import androidx.compose.material.icons.rounded.AddPhotoAlternateKt
import androidx.compose.material.icons.rounded.CloseKt
import androidx.compose.material.icons.rounded.ContentCopyKt
import androidx.compose.material.icons.rounded.DeleteKt
import androidx.compose.material.icons.rounded.FlipKt
import androidx.compose.material.icons.rounded.KeyboardArrowDownKt
import androidx.compose.material.icons.rounded.KeyboardArrowUpKt
import androidx.compose.material.icons.rounded.RotateRightKt
import androidx.compose.material.icons.rounded.SaveKt
import androidx.compose.material3.IconKt
import androidx.compose.material3.ProgressIndicatorKt
import androidx.compose.material3.TextKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.draw.DrawModifierKt
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.FocusRequesterModifierKt
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.PathEffect.Companion
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.KeyEvent_desktopKt
import androidx.compose.ui.input.key.KeyInputModifierKt
import androidx.compose.ui.input.pointer.AwaitPointerEventScope
import androidx.compose.ui.input.pointer.PointerEvent
import androidx.compose.ui.input.pointer.PointerEventKt
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.PointerEvent_skikoKt
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.PointerIconKt
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.PointerInputEventHandler
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.LayoutCoordinatesKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import com.auralys.desktop.ComponentsKt
import com.auralys.desktop.LeaveGuard
import com.auralys.desktop.MotionKt
import com.auralys.desktop.Nav
import com.auralys.desktop.NavKt
import com.auralys.desktop.Overlay
import com.auralys.desktop.OverlayKt
import com.auralys.desktop.SettingsScreenKt
import com.auralys.desktop.Skin
import com.auralys.desktop.SkinKt
import com.auralys.desktop.SurfacesKt
import com.auralys.desktop.T
import com.auralys.desktop.Toasts
import com.auralys.desktop.Touch
import com.auralys.desktop.WidgetsKt
import com.auralys.desktop.WindowControl
import java.io.File
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.math.MathKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt

internal final var posterScreenSeed: ((PosterController) -> Unit)?
private final val GlowPresets: List<Pair<String, Color>> =
   CollectionsKt.listOf(
      new Pair[]{
         TuplesKt.to("Putih hangat", Color.box-impl(ColorKt.Color(4294961609L))),
         TuplesKt.to("Emas", Color.box-impl(ColorKt.Color(4294953047L))),
         TuplesKt.to("Jingga", Color.box-impl(ColorKt.Color(4294939208L))),
         TuplesKt.to("Merah muda", Color.box-impl(ColorKt.Color(4294933411L))),
         TuplesKt.to("Putih dingin", Color.box-impl(ColorKt.Color(4292731888L)))
      }
   )

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1193845725, startOffset = 4942, endOffset = 6026)
public fun PosterScreen(songs: List<PosterSong>) {
   `$composer` = `$composer`.startRestartGroup(-1193845725);
   ComposerKt.sourceInformation(
      `$composer`, "C(PosterScreen)N(songs)108@5009L7,110@5186L63,111@5271L81,112@5391L575,112@5357L609,129@6009L14,129@5971L53:PosterScreen.kt#jtpkeh"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1193845725, `$dirty`, -1, "com.auralys.desktop.poster.PosterScreen (PosterScreen.kt:107)");
      }

      val scope: CompositionLocal = NavKt.getLocalNav() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `invalid$iv`: Any = `$composer`.consume(scope);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val nav: Nav = `invalid$iv` as Nav;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -529465822, "CC(remember):PosterScreen.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         val var38: Any = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getMain() as CoroutineContext));
         `$composer`.updateRememberedValue(var38);
         var10000 = var38;
      } else {
         var10000 = `$i$f$cache`;
      }

      val controller: CoroutineScope = var10000 as CoroutineScope;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -529463084, "CC(remember):PosterScreen.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val `value$iv`: PosterController = new PosterController(
            songs, controller, null, null, null, null, null, null, null, null, null, null, null, 8188, null
         );
         if (posterScreenSeed != null) {
            posterScreenSeed.invoke(`value$iv`);
         }

         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      } else {
         var10000 = `it$ivx`;
      }

      val var24: PosterController = var10000 as PosterController;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = var24;
      var var10001: Nav = nav;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -529458750, "CC(remember):PosterScreen.kt#9igjgp");
      val var30: Boolean = `$composer`.changedInstance(var24) or `$composer`.changedInstance(nav) or `$composer`.changedInstance(controller);
      `it$ivx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var30 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var20: Function1 = PosterScreenKt::PosterScreen$lambda$2$0;
         var10000 = var24;
         var10001 = nav;
         `$composer`.updateRememberedValue(var20);
         var10002 = var20;
      }

      val var25: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.DisposableEffect(var10000, var10001, var25, `$composer`, PosterController.$stable or Nav.$stable shl 3);
      var10000 = var24;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -529439535, "CC(remember):PosterScreen.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(nav);
      `it$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10001 = (Nav)`it$ivx`;
      } else {
         val var49: Function0 = PosterScreenKt::PosterScreen$lambda$3$0;
         var10000 = var24;
         `$composer`.updateRememberedValue(var49);
         var10001 = var49;
      }

      val var26: Function0 = var10001 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      PosterEditorView((PosterController)var10000, var26, `$composer`, PosterController.$stable);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var48: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var48 != null) {
      var48.updateScope(PosterScreenKt::PosterScreen$lambda$4);
   }
}

internal fun askToLeave(guard: LeaveGuard, go: () -> Unit) {
   Overlay.INSTANCE
      .showDialog(
         ComposableLambdaKt.composableLambdaInstance(-868914271, true, PosterScreenKt::askToLeave$lambda$0) as ((() -> Unit)?, Composer?, Int?) -> Unit
      );
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1748930066, startOffset = 6715, endOffset = 8653)
internal fun PosterEditorView(c: PosterController, onDone: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1748930066);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(PosterEditorView)N(c,onDone)149@6795L29,150@6850L40,150@6829L61,157@7158L306,165@7489L505,175@8029L20,175@8051L31,151@6895L1756:PosterScreen.kt#jtpkeh"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onDone)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1748930066, `$dirty`, -1, "com.auralys.desktop.poster.PosterEditorView (PosterScreen.kt:148)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 1389583279, "CC(remember):PosterScreen.kt#9igjgp");
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var126: Any = new FocusRequester();
         `$composer`.updateRememberedValue(var126);
         var10000 = var126;
      } else {
         var10000 = `$changed$iv`;
      }

      val `modifier$iv`: FocusRequester = var10000 as FocusRequester;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1389585050, "CC(remember):PosterScreen.kt#9igjgp");
      `$changed$iv` = `$composer`.rememberedValue();
      var var158: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         var158 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`modifier$iv`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$focus = `$focus`;
            }

            public final Object invokeSuspend(Object $result) {
               val `$this$LaunchedEffect`: CoroutineScope = this.L$0 as CoroutineScope;
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var4: FocusRequester = this.$focus;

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
               val var3: Function2 = new <anonymous constructor>(this.$focus, `$completion`);
               var3.L$0 = value;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var158);
         var158 = var158;
      } else {
         var158 = `$changed$iv`;
      }

      val var97: Function2 = var158 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var97, `$composer`, 6);
      var10000 = FocusableKt.focusable$default(
         FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), `modifier$iv`),
         false,
         null,
         3,
         null
      );
      var158 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1389595172, "CC(remember):PosterScreen.kt#9igjgp");
      `$changed$iv` = `$composer`.rememberedValue();
      var var10002: Any;
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var94: PointerInputEventHandler = new PointerInputEventHandler(`modifier$iv`) {
            {
               this.$focus = `$focus`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = `$this$invoke`.awaitPointerEventScope(
                  (new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(this.$focus, null) {
                     int label;

                     {
                        super(2, `$completionx`);
                        this.$focus = `$focus`;
                     }

                     // $VF: Irreducible bytecode was duplicated to produce valid code
                     public final Object invokeSuspend(Object $result) {
                        val `$this$awaitPointerEventScope`: AwaitPointerEventScope = this.L$0 as AwaitPointerEventScope;
                        val var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var10000x: Any;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              val var10001: PointerEventPass = PointerEventPass.Initial;
                              val var10002: Continuation = this as Continuation;
                              this.L$0 = `$this$awaitPointerEventScope`;
                              this.label = 1;
                              var10000x = `$this$awaitPointerEventScope`.awaitPointerEvent(var10001, var10002);
                              if (var10000x === var8) {
                                 return var8;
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
                           if (PointerEventType.equals-impl0((var10000x as PointerEvent).getType-7fucELk(), PointerEventType.Companion.getPress-7fucELk())) {
                              val var5: FocusRequester = this.$focus;

                              try {
                                 val var10: Any = Result.constructor-impl(Boxing.boxBoolean(FocusRequester.requestFocus-3ESFkO8$default(var5, 0, 1, null)));
                              } catch (var9: java.lang.Throwable) {
                                 val `$this$invokeSuspend_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var9));
                              }
                           }

                           val var11: PointerEventPass = PointerEventPass.Initial;
                           val var12: Continuation = this as Continuation;
                           this.L$0 = `$this$awaitPointerEventScope`;
                           this.label = 1;
                           var10000x = `$this$awaitPointerEventScope`.awaitPointerEvent(var11, var12);
                        } while (var10000x != var8);

                        return var8;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                        val var3: Function2 = new <anonymous constructor>(this.$focus, `$completionx`);
                        var3.L$0 = value;
                        return var3 as Continuation<Unit>;
                     }

                     public final Object invoke(AwaitPointerEventScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }) as Function2, `$completion`
               );
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
            }
         };
         `$composer`.updateRememberedValue(var94);
         var10002 = var94;
      } else {
         var10002 = `$changed$iv`;
      }

      val var98: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var158, var98);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1389605963, "CC(remember):PosterScreen.kt#9igjgp");
      var var105: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c)) or (`$dirty` and 112) == 32;
      `$changed$iv` = `$composer`.rememberedValue();
      if (!var105 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var158 = `$changed$iv`;
      } else {
         var158 = new Function1<KeyEvent, java.lang.Boolean>(c, onDone) {
            {
               this.$c = `$c`;
               this.$onDone = `$onDone`;
            }

            public final java.lang.Boolean invoke_ZmokQxo/* $VF was: invoke-ZmokQxo*/(Object e) {
               if (!KeyEventType.equals-impl0(KeyEvent_desktopKt.getType-ZmokQxo(e), KeyEventType.Companion.getKeyDown-CS__XNY())) {
                  return false;
               } else {
                  val var10000: Boolean;
                  if (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e) && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getS-EK5gGoQ())) {
                     this.$c.save();
                     var10000 = true;
                  } else if (KeyEvent_desktopKt.isCtrlPressed-ZmokQxo(e)
                     && Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getC-EK5gGoQ())) {
                     this.$c.copy();
                     var10000 = true;
                  } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getDelete-EK5gGoQ())) {
                     if (this.$c.getState().getSelectedSticker() >= 0) {
                        this.$c.deleteSticker();
                        var10000 = true;
                     } else {
                        var10000 = false;
                     }
                  } else if (Key.equals-impl0(KeyEvent_desktopKt.getKey-ZmokQxo(e), Key.Companion.getEscape-EK5gGoQ())) {
                     this.$onDone.invoke();
                     var10000 = true;
                  } else {
                     var10000 = false;
                  }

                  return var10000;
               }
            }
         };
         `$composer`.updateRememberedValue(var158);
         var158 = var158;
      }

      val var99: Function1 = var158 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = KeyInputModifierKt.onKeyEvent((Modifier)var10000, var99);
      var var162: Boolean = true;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1389622758, "CC(remember):PosterScreen.kt#9igjgp");
      var105 = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      `$changed$iv` = `$composer`.rememberedValue();
      if (!var105 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10002 = `$changed$iv`;
      } else {
         val var149: Function1 = PosterScreenKt::PosterEditorView$lambda$4$0;
         var162 = true;
         `$composer`.updateRememberedValue(var149);
         var10002 = var149;
      }

      val var100: Function1 = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10002 = var100;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1389623473, "CC(remember):PosterScreen.kt#9igjgp");
      var105 = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      `$changed$iv` = `$composer`.rememberedValue();
      val var10003: Any;
      if (!var105 && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10003 = `$changed$iv`;
      } else {
         val var95: Function1 = PosterScreenKt::PosterEditorView$lambda$5$0;
         var10002 = var100;
         `$composer`.updateRememberedValue(var95);
         var10003 = var95;
      }

      val var101: Function1 = var10003 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var102: Modifier = PosterDropKt.fileDropTarget((Modifier)var10000, var162, (Function1<? super java.lang.Boolean, Unit>)var10002, var101);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var132: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var102);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var132, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$PosterEditorView_u24lambda_u246`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1110430684, "C178@8170L475:PosterScreen.kt#jtpkeh");
      val var134: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)96), 7, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 6 shr 3 or 112 and 6 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var134);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 6 shr 6;
      val `$this$PosterEditorView_u24lambda_u246_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -292182047, "C179@8276L28,179@8239L66,180@8318L317:PosterScreen.kt#jtpkeh");
      ComponentsKt.PageHeader(
         "Poster lagu",
         null,
         null,
         ComposableLambdaKt.rememberComposableLambda(1891784330, true, PosterScreenKt::PosterEditorView$lambda$6$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3078,
         6
      );
      val `modifier$ivx`: Float;
      val var136: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(
            ColumnScope.weight$default(`$this$PosterEditorView_u24lambda_u246_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null), 0.0F, 1, null
         ),
         `modifier$ivx` = ComponentsKt.getGutter(),
         0.0F,
         Dp.constructor-impl(`modifier$ivx` - Dp.constructor-impl((float)8)),
         0.0F,
         10,
         null
      );
      val var140: Vertical = Alignment.Companion.getTop();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), var140, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var136);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$PosterEditorView_u24lambda_u246_u240_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -364652084, "C181@8456L51,182@8524L29,183@8570L51:PosterScreen.kt#jtpkeh");
      PreviewPane(
         c,
         SizeKt.fillMaxHeight$default(
            RowScope.weight$default(`$this$PosterEditorView_u24lambda_u246_u240_u241`, Modifier.Companion as Modifier, 1.0F, false, 2, null), 0.0F, 1, null
         ),
         `$composer`,
         PosterController.$stable or 14 and `$dirty`
      );
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)20)), `$composer`, 6);
      Controls(
         c,
         SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)384)), 0.0F, 1, null),
         `$composer`,
         48 or PosterController.$stable or 14 and `$dirty`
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
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var157: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var157 != null) {
      var157.updateScope(PosterScreenKt::PosterEditorView$lambda$7);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 827229771, startOffset = 8675, endOffset = 9224)
private fun HeaderButtons(c: PosterController, onDone: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(827229771);
   ComposerKt.sourceInformation(`$composer`, "C(HeaderButtons)N(c,onDone)192@8785L437:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onDone)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(827229771, `$dirty`, -1, "com.auralys.desktop.poster.HeaderButtons (PosterScreen.kt:190)");
      }

      val idle: Boolean = c.getExporting() === ExportJob.NONE;
      val var44: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as Horizontal;
      val var45: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
      val `measurePolicy$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(var44, var45, `$composer`, 14 and 432 shr 3 or 112 and 432 shr 3);
      val `$changed$iv$iv`: Int = 112 and 432 shl 3;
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 432 shr 6;
      val `$this$HeaderButtons_u24lambda_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 776847864, "C193@8968L12,193@8900L139,194@9121L12,194@9048L136,195@9193L23:PosterScreen.kt#jtpkeh");
      var var10000: java.lang.String = if (c.getExporting() === ExportJob.SAVE) "Menyimpan…" else "Simpan";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1498959173, "CC(remember):PosterScreen.kt#9igjgp");
      var `invalid$iv`: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var56: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var56 = `it$iv`;
      } else {
         var56 = PosterScreenKt::HeaderButtons$lambda$0$0$0;
         `$composer`.updateRememberedValue(var56);
         var56 = var56;
      }

      var var42: Function0 = var56 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var42, null, SaveKt.getSave(Rounded.INSTANCE), true, idle, false, `$composer`, 24576, 68);
      var10000 = if (c.getExporting() === ExportJob.COPY) "Menyalin…" else "Salin gambar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1498954277, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$iv` = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var56 = `it$iv`;
      } else {
         var56 = PosterScreenKt::HeaderButtons$lambda$0$1$0;
         `$composer`.updateRememberedValue(var56);
         var56 = var56;
      }

      var42 = var56 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var42, null, ContentCopyKt.getContentCopy(Rounded.INSTANCE), false, idle, false, `$composer`, 0, 84);
      WidgetsKt.Pill("Selesai", onDone, null, null, false, false, false, `$composer`, 6 or 112 and `$dirty`, 124);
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

   val var55: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var55 != null) {
      var55.updateScope(PosterScreenKt::HeaderButtons$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1011392174, startOffset = 9327, endOffset = 9656)
private fun PreviewPane(c: PosterController, modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(1011392174);
   ComposerKt.sourceInformation(`$composer`, "C(PreviewPane)N(c,modifier)203@9482L172,203@9390L264:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1011392174, `$dirty`, -1, "com.auralys.desktop.poster.PreviewPane (PosterScreen.kt:202)");
      }

      BoxWithConstraintsKt.BoxWithConstraints(
         PaddingKt.padding-qDBjuR0$default(modifier, 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)6), 7, null),
         Alignment.Companion.getTopCenter(),
         false,
         ComposableLambdaKt.rememberComposableLambda(-289198056, true, PosterScreenKt::PreviewPane$lambda$0, `$composer`, 54) as Function3,
         `$composer`,
         3120,
         4
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(PosterScreenKt::PreviewPane$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1302596861, startOffset = 9678, endOffset = 14075)
private fun PreviewSurface(c: PosterController, modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(1302596861);
   ComposerKt.sourceInformation(
      `$composer`, "C(PreviewSurface)N(c,modifier)212@9765L7,214@9835L34,221@10244L41,223@10351L2674,216@9945L4128:PosterScreen.kt#jtpkeh"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1302596861, `$dirty`, -1, "com.auralys.desktop.poster.PreviewSurface (PosterScreen.kt:211)");
      }

      val shape: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `contentAlignment$iv`: Any = `$composer`.consume(shape);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `contentAlignment$iv` as Skin;
      val var76: RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)14));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1960105343, "CC(remember):PosterScreen.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (`$composer$iv` === Composer.Companion.getEmpty()) {
         val var96: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var96);
         var10000 = var96;
      } else {
         var10000 = `$composer$iv`;
      }

      val var79: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var80: PointerIcon = if (PreviewSurface$lambda$1(var79)) PointerIcon.Companion.getHand() else PointerIcon.Companion.getDefault();
      var10000 = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(
            SurfacesKt.softShadow-egsonGA(
               modifier,
               Dp.constructor-impl((float)16),
               var76 as Shape,
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (skin.getDark()) 0.4F else 0.1F, 0.0F, 0.0F, 0.0F, 14, null),
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), if (skin.getDark()) 0.5F else 0.2F, 0.0F, 0.0F, 0.0F, 14, null)
            ),
            var76 as Shape
         ),
         skin.getSheetAlt-0d7_KjU(),
         null,
         2,
         null
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1960118438, "CC(remember):PosterScreen.kt#9igjgp");
      var var88: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      var var147: Any;
      if (!var88 && `it$ivx` != Composer.Companion.getEmpty()) {
         var147 = `it$ivx`;
      } else {
         var147 = PosterScreenKt::PreviewSurface$lambda$3$0;
         `$composer`.updateRememberedValue(var147);
         var147 = var147;
      }

      val var82: Function1 = var147 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = PointerIconKt.pointerHoverIcon$default(OnGloballyPositionedModifierKt.onGloballyPositioned((Modifier)var10000, var82), var80, false, 2, null);
      var147 = c;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1960124495, "CC(remember):PosterScreen.kt#9igjgp");
      var88 = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      `it$ivx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!var88 && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var74: PointerInputEventHandler = new PointerInputEventHandler(c, var79) {
            {
               this.$c = `$c`;
               this.$overCard$delegate = `$overCard$delegate`;
            }

            public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
               val var10000: Any = `$this$invoke`.awaitPointerEventScope(
                  (
                     new Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object>(this.$c, this.$overCard$delegate, null) {
                        int I$0;
                        int label;

                        {
                           super(2, `$completionx`);
                           this.$c = `$c`;
                           this.$overCard$delegate = `$overCard$delegate`;
                        }

                        // $VF: Irreducible bytecode was duplicated to produce valid code
                        public final Object invokeSuspend(Object $result) {
                           val `$this$awaitPointerEventScope`: AwaitPointerEventScope = this.L$0 as AwaitPointerEventScope;
                           val var18: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           var down: Boolean;
                           var var10000x: Any;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure(`$result`);
                                 down = false;
                                 val var10002: Continuation = this as Continuation;
                                 this.L$0 = `$this$awaitPointerEventScope`;
                                 this.I$0 = false;
                                 this.label = 1;
                                 var10000x = (PointerInputChange)AwaitPointerEventScope.awaitPointerEvent$default(
                                    `$this$awaitPointerEventScope`, null, var10002, 1, null
                                 );
                                 if (var10000x === var18) {
                                    return var18;
                                 }
                                 break;
                              case 1:
                                 down = (boolean)this.I$0;
                                 ResultKt.throwOnFailure(`$result`);
                                 var10000x = (PointerInputChange)`$result`;
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           do {
                              val e: PointerEvent = var10000x as PointerEvent;
                              var10000x = CollectionsKt.firstOrNull((var10000x as PointerEvent).getChanges()) as PointerInputChange;
                              if (var10000x != null) {
                                 val s: Float = (float)((int)(`$this$awaitPointerEventScope`.getSize-YbymL2g() shr 32)) / 1080;
                                 if (!(s <= 0.0F)) {
                                    val var19: Float = java.lang.Float.intBitsToFloat((int)(var10000x.getPosition-F1C5BW0() shr 32)) / s;
                                    val var20: Float = java.lang.Float.intBitsToFloat((int)(var10000x.getPosition-F1C5BW0() and 4294967295L)) / s;
                                    val var22: Int = e.getType-7fucELk();
                                    if (PointerEventType.equals-impl0(var22, PointerEventType.Companion.getPress-7fucELk())) {
                                       if (PointerEvent_skikoKt.isPrimaryPressed-aHzCx-E(e.getButtons-ry648PA())) {
                                          down = (boolean)1;
                                          this.$c.pointerDown(var19, var20);
                                          var10000x.consume();
                                       }
                                    } else if (PointerEventType.equals-impl0(var22, PointerEventType.Companion.getMove-7fucELk())) {
                                       if (down != 0) {
                                          if (!var10000x.getPressed()) {
                                             down = (boolean)0;
                                             this.$c.pointerUp();
                                          } else {
                                             this.$c.pointerMove(var19, var20);
                                             var10000x.consume();
                                          }
                                       } else {
                                          PosterScreenKt.access$PreviewSurface$lambda$2(
                                             this.$overCard$delegate,
                                             PosterEdit.INSTANCE
                                                      .hitSticker(
                                                         this.$c.getState().getStickers() as MutableList<PosterSticker>,
                                                         var19,
                                                         var20,
                                                         this.$c.getState().getStickerImages() as MutableMap<java.lang.String, ImageBitmap>
                                                      )
                                                   >= 0
                                                || PosterEdit.INSTANCE.hitCard(this.$c.getState().getPoses() as MutableList<CardPose>, var19, var20) >= 0
                                          );
                                       }
                                    } else if (PointerEventType.equals-impl0(var22, PointerEventType.Companion.getRelease-7fucELk())) {
                                       if (down != 0) {
                                          down = (boolean)0;
                                          this.$c.pointerUp();
                                          var10000x.consume();
                                       }
                                    } else if (PointerEventType.equals-impl0(var22, PointerEventType.Companion.getExit-7fucELk())) {
                                       PosterScreenKt.access$PreviewSurface$lambda$2(this.$overCard$delegate, false);
                                    } else if (PointerEventType.equals-impl0(var22, PointerEventType.Companion.getScroll-7fucELk())) {
                                       this.$c
                                          .wheel(
                                             var19,
                                             var20,
                                             RangesKt.coerceIn(
                                                -java.lang.Float.intBitsToFloat((int)(var10000x.getScrollDelta-F1C5BW0() and 4294967295L)), -3.0F, 3.0F
                                             )
                                          );
                                       var10000x.consume();
                                    }

                                    if (down != 0 && PointerEventKt.changedToUp(var10000x)) {
                                       down = (boolean)0;
                                       this.$c.pointerUp();
                                    }
                                 }
                              }

                              val var31: Continuation = this as Continuation;
                              this.L$0 = `$this$awaitPointerEventScope`;
                              this.I$0 = down;
                              this.label = 1;
                              var10000x = (PointerInputChange)AwaitPointerEventScope.awaitPointerEvent$default(
                                 `$this$awaitPointerEventScope`, null, var31, 1, null
                              );
                           } while (var10000x != var18);

                           return var18;
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completionx) {
                           val var3: Function2 = new <anonymous constructor>(this.$c, this.$overCard$delegate, `$completionx`);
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
         var147 = c;
         `$composer`.updateRememberedValue(var74);
         var10002 = var74;
      }

      val var83: PointerInputEventHandler = var10002 as PointerInputEventHandler;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var84: Modifier = SuspendingPointerInputFilterKt.pointerInput((Modifier)var10000, var147, var83);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var101: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var84);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var101, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$PreviewSurface_u24lambda_u245`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 241643232, "C276@13043L65:PosterScreen.kt#jtpkeh");
      PosterModelKt.PosterCanvas(
         c.getState(), SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), true, `$composer`, 432 or PosterState.$stable, 0
      );
      if (c.getLoading()) {
         `$composer`.startReplaceGroup(241717507);
         ComposerKt.sourceInformation(`$composer`, "278@13146L548");
         val var104: Modifier = PaddingKt.padding-VpY3zN4(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  PaddingKt.padding-qDBjuR0$default(
                     `$this$PreviewSurface_u24lambda_u245`.align(Modifier.Companion as Modifier, Alignment.Companion.getTopCenter()),
                     0.0F,
                     Dp.constructor-impl((float)10),
                     0.0F,
                     0.0F,
                     13,
                     null
                  ),
                  RoundedCornerShapeKt.RoundedCornerShape(50) as Shape
               ),
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.6F, 0.0F, 0.0F, 0.0F, 14, null),
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)12),
            Dp.constructor-impl((float)6)
         );
         val `propagateMinConstraints$iv`: Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
            Arrangement.INSTANCE.getStart(), `propagateMinConstraints$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
         );
         val `$changed$iv$ivx`: Int = 112 and 384 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var104);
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
         val `$changedxx`: Int = 6 or 112 and 384 shr 6;
         val `$this$PreviewSurface_u24lambda_u245_u241`: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -905665201, "C282@13438L88,283@13543L28,284@13588L92:PosterScreen.kt#jtpkeh");
         ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(
            SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)14)),
            Color.Companion.getWhite-0d7_KjU(),
            Dp.constructor-impl((float)2),
            0L,
            0,
            0.0F,
            `$composer`,
            438,
            56
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
         TextKt.Text-Nvy7gAk(
            "Memotong latar…",
            null,
            Color.Companion.getWhite-0d7_KjU(),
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
            390,
            27648,
            106490
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(242267199);
         `$composer`.endReplaceGroup();
      }

      if (c.getDropHover() && !c.getStickerDropHover()) {
         `$composer`.startReplaceGroup(242325541);
         ComposerKt.sourceInformation(`$composer`, "288@13767L290");
         val var106: Modifier = BorderKt.border-xT4_qwU(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
               Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.55F, 0.0F, 0.0F, 0.0F, 14, null),
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)2),
            Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, null),
            var76 as Shape
         );
         val var111: Alignment = Alignment.Companion.getCenter();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivxx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var111, false);
         val var116: Int = 112 and 48 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var106);
         val var121: Function0 = ComposeUiNode.Companion.getConstructor();
         val var122: Int = 6 or 896 and var116 shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var121);
         } else {
            `$composer`.useNode();
         }

         val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composer`);
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivxx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivxx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivxx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivxx`, ComposeUiNode.Companion.getSetModifier());
         val var126: Int = 14 and var122 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val var128: Int = 6 or 112 and 48 shr 6;
         val var129: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 590511047, "C289@13946L97:PosterScreen.kt#jtpkeh");
         TextKt.Text-Nvy7gAk(
            "Lepaskan foto di sini",
            null,
            Color.Companion.getWhite-0d7_KjU(),
            null,
            0L,
            null,
            null,
            null,
            0L,
            null,
            TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
            0L,
            0,
            false,
            0,
            0,
            null,
            T.INSTANCE.getTitle(),
            `$composer`,
            390,
            0,
            130042
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(242627295);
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

   val var146: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var146 != null) {
      var146.updateScope(PosterScreenKt::PreviewSurface$lambda$6);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 209806316, startOffset = 14179, endOffset = 15246)
private fun Controls(c: PosterController, modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(209806316);
   ComposerKt.sourceInformation(`$composer`, "C(Controls)N(c,modifier)300@14276L21,302@14476L114,302@14427L163,303@14595L649:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(209806316, `$dirty`, -1, "com.auralys.desktop.poster.Controls (PosterScreen.kt:298)");
      }

      val state: PosterState = c.getState();
      val scroll: ScrollState = ScrollKt.rememberScrollState(0, `$composer`, 0, 1);
      val var10000: java.lang.Float = c.getScrollRequest();
      val var10001: Int = scroll.getMaxValue();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -239583618, "CC(remember):PosterScreen.kt#9igjgp");
      val `horizontalAlignment$iv`: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c)) or `$composer`.changed(scroll);
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`horizontalAlignment$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10002 = `$changed$iv`;
      } else {
         val var39: Function2 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(c, scroll, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$c = `$c`;
               this.$scroll = `$scroll`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (this.$c.getScrollRequest() >= 0.0F && this.$scroll.getMaxValue() > 0) {
                        val var10000: ScrollState = this.$scroll;
                        val var10001: Int = (int)(this.$scroll.getMaxValue() * this.$c.getScrollRequest());
                        val var10002: Continuation = this as Continuation;
                        this.label = 1;
                        if (var10000.scrollTo(var10001, var10002) === var2) {
                           return var2;
                        }
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$c, this.$scroll, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var39);
         var10002 = var39;
      }

      val `modifier$iv`: Function2 = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var10001, `modifier$iv`, `$composer`, 0);
      val var42: Modifier = PaddingKt.padding-qDBjuR0$default(
         ScrollKt.verticalScroll$default(modifier, scroll, false, null, false, 14, null), 0.0F, Dp.constructor-impl((float)6), 0.0F, 0.0F, 13, null
      );
      val var44: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)16)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var49: MeasurePolicy = ColumnKt.columnMeasurePolicy(var44, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var42);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var49, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$Controls_u24lambda_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         1617044951,
         "C304@14716L13,305@14738L13,306@14777L301,306@14760L318,311@15087L15,312@15111L15,313@15135L12,314@15156L17,315@15182L18,316@15209L29:PosterScreen.kt#jtpkeh"
      );
      SongsGroup(c, `$composer`, PosterController.$stable or 14 and `$dirty`);
      PhotoGroup(c, `$composer`, PosterController.$stable or 14 and `$dirty`);
      SettingsScreenKt.Group(
         "Susunan",
         ComposableLambdaKt.rememberComposableLambda(844727685, true, PosterScreenKt::Controls$lambda$1$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
         0
      );
      EffectsGroup(c, `$composer`, PosterController.$stable or 14 and `$dirty`);
      StickerGroup(c, `$composer`, PosterController.$stable or 14 and `$dirty`);
      CardGroup(c, `$composer`, PosterController.$stable or 14 and `$dirty`);
      CardStyleGroup(c, `$composer`, PosterController.$stable or 14 and `$dirty`);
      BackgroundGroup(c, `$composer`, PosterController.$stable or 14 and `$dirty`);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)8)), `$composer`, 6);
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
      var52.updateScope(PosterScreenKt::Controls$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1015727008, startOffset = 15268, endOffset = 15463)
private fun SongsGroup(c: PosterController) {
   `$composer` = `$composer`.startRestartGroup(-1015727008);
   ComposerKt.sourceInformation(`$composer`, "C(SongsGroup)N(c)323@15348L113,323@15334L127:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1015727008, `$dirty`, -1, "com.auralys.desktop.poster.SongsGroup (PosterScreen.kt:321)");
      }

      SettingsScreenKt.Group(
         "Lagu",
         ComposableLambdaKt.rememberComposableLambda(1938983325, true, PosterScreenKt::SongsGroup$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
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
      var10000.updateScope(PosterScreenKt::SongsGroup$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -591994219, startOffset = 15485, endOffset = 17108)
private fun SongLine(c: PosterController, i: Int, song: PosterSong, last: Boolean) {
   `$composer` = `$composer`.startRestartGroup(-591994219);
   ComposerKt.sourceInformation(`$composer`, "C(SongLine)N(c,i,song,last)330@15587L7,333@15688L41,333@15674L77,334@15756L1350:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(i)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if ((if ((`$changed` and 512) == 0) `$composer`.changed(song) else `$composer`.changedInstance(song))) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(last)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-591994219, `$dirty`, -1, "com.auralys.desktop.poster.SongLine (PosterScreen.kt:329)");
      }

      val state: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `verticalArrangement$iv`: Any = `$composer`.consume(state);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `verticalArrangement$iv` as Skin;
      val var107: PosterState = c.getState();
      val selected: Boolean = var107.getSelected() == i;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1970754850, "CC(remember):PosterScreen.kt#9igjgp");
      val `horizontalAlignment$iv`: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c)) or `$composer`.changed(
         selected
      ) or (`$dirty` and 112) == 32;
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!`horizontalAlignment$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10000 = `$changed$iv`;
      } else {
         val `modifier$iv$iv`: Any = PosterScreenKt::SongLine$lambda$0$0;
         `$composer`.updateRememberedValue(`modifier$iv$iv`);
         var10000 = `modifier$iv$iv`;
      }

      val var109: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var108: Touch = MotionKt.rememberTouch(var109, false, 0.0F, 0.995F, null, `$composer`, 3072, 22);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var110: Modifier = Modifier.Companion as Modifier;
      val var115: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var110);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var115, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SongLine_u24lambda_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 53121673, "C335@15773L1217:PosterScreen.kt#jtpkeh");
      val var118: Modifier = PaddingKt.padding-qDBjuR0$default(
         BackgroundKt.background-bw27NRU$default(
            SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)56))
               .then(var108.getModifier()),
            if (selected) skin.getSelect-0d7_KjU() else (if (var108.getHovered()) skin.getHover-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU()),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)14),
         0.0F,
         Dp.constructor-impl((float)6),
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var118);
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
      val `$this$SongLine_u24lambda_u241_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -1576462602,
         "C344@16150L27,345@16190L29,346@16232L260,350@16552L21,350@16505L137,351@16705L20,351@16655L159,352@16877L19,352@16827L153:PosterScreen.kt#jtpkeh"
      );
      ComponentsKt.Cover-y0ezcJw(song.getCoverUrl(), Dp.constructor-impl((float)36), null, false, null, false, `$composer`, 48, 60);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
      val var127: Modifier = RowScope.weight$default(`$this$SongLine_u24lambda_u241_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val `it$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var127);
      val `factory$iv$iv$ivxx`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$ivxx`: Int = 6 or 896 and `it$iv` shl 6;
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SongLine_u24lambda_u241_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1706768010, "C347@16278L81,348@16376L102:PosterScreen.kt#jtpkeh");
      TextKt.Text-Nvy7gAk(
         song.getTitle(),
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
         song.getArtist(),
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
         TextOverflow.Companion.getEllipsis-gIe3tQ8(),
         false,
         1,
         0,
         null,
         T.INSTANCE.getSmall(),
         `$composer`,
         0,
         24960,
         110586
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var128: ImageVector = KeyboardArrowUpKt.getKeyboardArrowUp(Rounded.INSTANCE);
      var var133: Float = Dp.constructor-impl((float)30);
      var var148: Float = Dp.constructor-impl((float)20);
      var var137: Boolean = i > 0;
      var var101: Long = skin.getMuted-0d7_KjU();
      var10000 = var128;
      var var187: java.lang.String = "Naik";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1473179076, "CC(remember):PosterScreen.kt#9igjgp");
      var `invalid$ivx`: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c)) or (`$dirty` and 112) == 32;
      val `it$ivx`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var105: Function0 = PosterScreenKt::SongLine$lambda$1$0$1$0;
         var10000 = var128;
         var187 = "Naik";
         `$composer`.updateRememberedValue(var105);
         var10002 = var105;
      }

      val var153: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY((ImageVector)var10000, var187, var153, null, Color.box-impl(var101), var133, var148, var137, false, `$composer`, 1769520, 264);
      val var129: ImageVector = KeyboardArrowDownKt.getKeyboardArrowDown(Rounded.INSTANCE);
      var133 = Dp.constructor-impl((float)30);
      var148 = Dp.constructor-impl((float)20);
      var137 = i < CollectionsKt.getLastIndex(var107.getSongs() as java.util.List);
      var101 = skin.getMuted-0d7_KjU();
      var10000 = var129;
      var187 = "Turun";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1473183971, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$ivx` = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c)) or (`$dirty` and 112) == 32;
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxx`;
      } else {
         val var175: Function0 = PosterScreenKt::SongLine$lambda$1$0$2$0;
         var10000 = var129;
         var187 = "Turun";
         `$composer`.updateRememberedValue(var175);
         var10002 = var175;
      }

      val var154: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY((ImageVector)var10000, var187, var154, null, Color.box-impl(var101), var133, var148, var137, false, `$composer`, 1769520, 264);
      val var130: ImageVector = CloseKt.getClose(Rounded.INSTANCE);
      var133 = Dp.constructor-impl((float)30);
      var148 = Dp.constructor-impl((float)18);
      var137 = var107.getSongs().size() > 1;
      var101 = skin.getMuted-0d7_KjU();
      var10000 = var130;
      var187 = "Hapus dari poster";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1473189474, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$ivx` = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c)) or (`$dirty` and 112) == 32;
      val `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxxx`;
      } else {
         val var176: Function0 = PosterScreenKt::SongLine$lambda$1$0$3$0;
         var10000 = var130;
         var187 = "Hapus dari poster";
         `$composer`.updateRememberedValue(var176);
         var10002 = var176;
      }

      val var155: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.IconBtn-XW89MRY((ImageVector)var10000, var187, var155, null, Color.box-impl(var101), var133, var148, var137, false, `$composer`, 1769520, 264);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (!last) {
         `$composer`.startReplaceGroup(-275342715);
         ComposerKt.sourceInformation(`$composer`, "354@17010L90");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth$default(
                     PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)62), 0.0F, 0.0F, 0.0F, 14, null),
                     0.0F,
                     1,
                     null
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
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(54396919);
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

   val var186: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var186 != null) {
      var186.updateScope(PosterScreenKt::SongLine$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1948343724, startOffset = 17130, endOffset = 19517)
private fun PhotoGroup(c: PosterController) {
   `$composer` = `$composer`.startRestartGroup(1948343724);
   ComposerKt.sourceInformation(`$composer`, "C(PhotoGroup)N(c)361@17210L2305,361@17196L2319:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1948343724, `$dirty`, -1, "com.auralys.desktop.poster.PhotoGroup (PosterScreen.kt:359)");
      }

      SettingsScreenKt.Group(
         "Foto",
         ComposableLambdaKt.rememberComposableLambda(608086761, true, PosterScreenKt::PhotoGroup$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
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
      var10000.updateScope(PosterScreenKt::PhotoGroup$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1991412388, startOffset = 19539, endOffset = 20749)
private fun EffectsGroup(c: PosterController) {
   `$composer` = `$composer`.startRestartGroup(-1991412388);
   ComposerKt.sourceInformation(`$composer`, "C(EffectsGroup)N(c)395@19621L1126,395@19607L1140:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1991412388, `$dirty`, -1, "com.auralys.desktop.poster.EffectsGroup (PosterScreen.kt:393)");
      }

      SettingsScreenKt.Group(
         "Efek",
         ComposableLambdaKt.rememberComposableLambda(-1488165031, true, PosterScreenKt::EffectsGroup$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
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
      var10000.updateScope(PosterScreenKt::EffectsGroup$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1367406458, startOffset = 20771, endOffset = 22207)
private fun DropZone(c: PosterController) {
   `$composer` = `$composer`.startRestartGroup(1367406458);
   ComposerKt.sourceInformation(`$composer`, "C(DropZone)N(c)415@20832L7,416@20870L19,416@20856L73,419@21019L1186:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1367406458, `$dirty`, -1, "com.auralys.desktop.poster.DropZone (PosterScreen.kt:414)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `contentAlignment$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `contentAlignment$iv` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -182383251, "CC(remember):PosterScreen.kt#9igjgp");
      val var84: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      val `propagateMinConstraints$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!var84 && `propagateMinConstraints$iv` != Composer.Companion.getEmpty()) {
         var10000 = `propagateMinConstraints$iv`;
      } else {
         val `$i$f$Box`: Any = PosterScreenKt::DropZone$lambda$0$0;
         `$composer`.updateRememberedValue(`$i$f$Box`);
         var10000 = `$i$f$Box`;
      }

      val shape: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var80: Touch = MotionKt.rememberTouch(shape, false, 1.0F, 0.99F, null, `$composer`, 3456, 18);
      val var87: Modifier = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(
            SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)112))
               .then(var80.getModifier()),
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
         ),
         if (c.getDropHover() || var80.getHovered()) skin.getSheet3-0d7_KjU() else skin.getSheetAlt-0d7_KjU(),
         null,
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
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var87);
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
      val `$this$DropZone_u24lambda_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -2124533509, "C429@21375L373,429@21344L404,436@21757L442:PosterScreen.kt#jtpkeh");
      val line: Long = if (c.getDropHover()) skin.getInk-0d7_KjU() else skin.getFaint-0d7_KjU();
      var10000 = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1038362263, "CC(remember):PosterScreen.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changed(line);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      var var109: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var109 = `it$ivx`;
      } else {
         var109 = PosterScreenKt::DropZone$lambda$1$0$0;
         `$composer`.updateRememberedValue(var109);
         var109 = var109;
      }

      val var46: Function1 = var109 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CanvasKt.Canvas((Modifier)var10000, var46, `$composer`, 6);
      val var101: Modifier = PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)20), 0.0F, 2, null);
      val var94: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getCenterHorizontally();
      `it$ivx` = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         (androidx.compose.foundation.layout.Arrangement.Vertical)`it$ivx`, var94, `$composer`, 14 and 438 shr 3 or 112 and 438 shr 3
      );
      val `$changed$iv$ivx`: Int = 112 and 438 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var101);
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
      val `$changedxx`: Int = 6 or 112 and 438 shr 6;
      val `$this$DropZone_u24lambda_u241_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 911301974, "C437@21918L95,438@22026L163:PosterScreen.kt#jtpkeh");
      IconKt.Icon-ww6aTOc(
         AddPhotoAlternateKt.getAddPhotoAlternate(Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)28)),
         skin.getMuted-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      TextKt.Text-Nvy7gAk(
         if (c.getDropHover()) "Lepaskan foto di sini" else "Seret foto ke sini atau klik untuk memilih",
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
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
         130042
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

   val var108: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var108 != null) {
      var108.updateScope(PosterScreenKt::DropZone$lambda$2);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 2138088434, startOffset = 22229, endOffset = 23542)
private fun CardGroup(c: PosterController) {
   `$composer` = `$composer`.startRestartGroup(2138088434);
   ComposerKt.sourceInformation(`$composer`, "C(CardGroup)N(c)445@22291L7,448@22371L1169,448@22356L1184:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2138088434, `$dirty`, -1, "com.auralys.desktop.poster.CardGroup (PosterScreen.kt:444)");
      }

      val state: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var9: Any = `$composer`.consume(state);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = var9 as Skin;
      val var11: PosterState = c.getState();
      SettingsScreenKt.Group(
         "Kartu",
         ComposableLambdaKt.rememberComposableLambda(570833685, true, PosterScreenKt::CardGroup$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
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
      var10000.updateScope(PosterScreenKt::CardGroup$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1010091156, startOffset = 23914, endOffset = 24960)
private fun BackgroundGroup(c: PosterController) {
   `$composer` = `$composer`.startRestartGroup(1010091156);
   ComposerKt.sourceInformation(`$composer`, "C(BackgroundGroup)N(c)476@24000L958,476@23985L973:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1010091156, `$dirty`, -1, "com.auralys.desktop.poster.BackgroundGroup (PosterScreen.kt:474)");
      }

      SettingsScreenKt.Group(
         "Latar",
         ComposableLambdaKt.rememberComposableLambda(-478726793, true, PosterScreenKt::BackgroundGroup$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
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
      var10000.updateScope(PosterScreenKt::BackgroundGroup$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 955089428, startOffset = 24982, endOffset = 25561)
private fun Swatch(name: String, color: Color, selected: Boolean, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(955089428);
   ComposerKt.sourceInformation(
      `$composer`, "C(Swatch)N(name,color:c#ui.graphics.Color,selected,onClick)492@25088L7,493@25112L62,494@25189L370,494@25179L380:PosterScreen.kt#jtpkeh"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(name)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(color)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(selected)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(955089428, `$dirty`, -1, "com.auralys.desktop.poster.Swatch (PosterScreen.kt:491)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var13: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Tip(
         name,
         ComposableLambdaKt.rememberComposableLambda(1710315301, true, PosterScreenKt::Swatch_3IgeMak$lambda$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48 or 14 and `$dirty`
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(PosterScreenKt::Swatch_3IgeMak$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1620008897, startOffset = 25583, endOffset = 28746)
private fun StickerGroup(c: PosterController) {
   `$composer` = `$composer`.startRestartGroup(1620008897);
   ComposerKt.sourceInformation(`$composer`, "C(StickerGroup)N(c)510@25648L7,512@25700L3044,512@25684L3060:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1620008897, `$dirty`, -1, "com.auralys.desktop.poster.StickerGroup (PosterScreen.kt:509)");
      }

      val state: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var9: Any = `$composer`.consume(state);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SettingsScreenKt.Group(
         "Stiker",
         ComposableLambdaKt.rememberComposableLambda(2123256254, true, PosterScreenKt::StickerGroup$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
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
      var10000.updateScope(PosterScreenKt::StickerGroup$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1133286717, startOffset = 28857, endOffset = 29582)
private fun StickerButton(kind: StickerKind, modifier: Modifier, onClick: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1133286717);
   ComposerKt.sourceInformation(`$composer`, "C(StickerButton)N(kind,modifier,onClick)557@28962L7,558@28986L62,560@29095L485:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(kind.ordinal())) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onClick)) 256 else 128;
   }

   if (`$composer`.shouldExecute((`$dirty` and 147) != 146, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1133286717, `$dirty`, -1, "com.auralys.desktop.poster.StickerButton (PosterScreen.kt:556)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      var `horizontalAlignment$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `horizontalAlignment$iv` as Skin;
      val var46: Touch = MotionKt.rememberTouch(onClick, false, 1.03F, 0.95F, null, `$composer`, 3456 or 14 and `$dirty` shr 6, 18);
      val var51: Modifier = PaddingKt.padding-VpY3zN4(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)98)).then(var46.getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
            ),
            if (var46.getHovered()) skin.getSheet3-0d7_KjU() else skin.getSheetAlt-0d7_KjU(),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)4),
         Dp.constructor-impl((float)6)
      );
      `horizontalAlignment$iv` = Alignment.Companion.getCenterHorizontally();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), (androidx.compose.ui.Alignment.Horizontal)`horizontalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var51);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 384 shr 6;
      val `$this$StickerButton_u24lambda_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1794118064, "C564@29350L42,565@29401L173:PosterScreen.kt#jtpkeh");
      PosterStickersKt.StickerPreview(
         kind, SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)44)), `$composer`, 48 or 14 and `$dirty`, 0
      );
      TextKt.Text-Nvy7gAk(
         kind.getLabel(),
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)2), 0.0F, 0.0F, 13, null),
         skin.getText-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
         0L,
         TextOverflow.Companion.getEllipsis-gIe3tQ8(),
         false,
         2,
         0,
         null,
         T.INSTANCE.getCaption(),
         `$composer`,
         48,
         24960,
         109560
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

   val var61: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var61 != null) {
      var61.updateScope(PosterScreenKt::StickerButton$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1663933850, startOffset = 29876, endOffset = 31439)
private fun StickerDropZone(c: PosterController, modifier: Modifier) {
   `$composer` = `$composer`.startRestartGroup(-1663933850);
   ComposerKt.sourceInformation(
      `$composer`,
      "C(StickerDropZone)N(c,modifier)575@29964L7,576@30002L22,576@29988L76,586@30422L397,593@30854L27,593@30883L36,580@30225L1212:PosterScreen.kt#jtpkeh"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1663933850, `$dirty`, -1, "com.auralys.desktop.poster.StickerDropZone (PosterScreen.kt:574)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$i$f$cache` as Skin;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1312591684, "CC(remember):PosterScreen.kt#9igjgp");
      val var88: Boolean = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      var `modifier$iv`: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (!var88 && `modifier$iv` != Composer.Companion.getEmpty()) {
         var10000 = `modifier$iv`;
      } else {
         val `$composer$iv`: Any = PosterScreenKt::StickerDropZone$lambda$0$0;
         `$composer`.updateRememberedValue(`$composer$iv`);
         var10000 = `$composer$iv`;
      }

      val shape: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var84: Touch = MotionKt.rememberTouch(shape, false, 1.0F, 0.99F, null, `$composer`, 3456, 18);
      val var85: RoundedCornerShape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12));
      val var87: Boolean = c.getStickerDropHover() || var84.getHovered();
      val var90: Long = if (c.getStickerDropHover()) skin.getInk-0d7_KjU() else skin.getFaint-0d7_KjU();
      var10000 = BackgroundKt.background-bw27NRU$default(
         ClipKt.clip(SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)98)).then(var84.getModifier()), var85 as Shape),
         if (var87) skin.getSheet3-0d7_KjU() else skin.getSheetAlt-0d7_KjU(),
         null,
         2,
         null
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1312577869, "CC(remember):PosterScreen.kt#9igjgp");
      var `invalid$ivx`: Boolean = `$composer`.changed(var90);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      var var128: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var128 = `it$ivx`;
      } else {
         var128 = PosterScreenKt::StickerDropZone$lambda$1$0;
         `$composer`.updateRememberedValue(var128);
         var128 = var128;
      }

      `modifier$iv` = var128 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = DrawModifierKt.drawBehind((Modifier)var10000, (Function1)`modifier$iv`);
      var var129: Boolean = true;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1312564415, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$ivx` = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      `it$ivx` = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var81: Function1 = PosterScreenKt::StickerDropZone$lambda$2$0;
         var129 = true;
         `$composer`.updateRememberedValue(var81);
         var10002 = var81;
      }

      `modifier$iv` = var10002 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10002 = `modifier$iv`;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1312563478, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$ivx` = (`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(c);
      `it$ivx` = `$composer`.rememberedValue();
      val var10003: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10003 = `it$ivx`;
      } else {
         val var82: Function1 = PosterScreenKt::StickerDropZone$lambda$3$0;
         var10002 = `modifier$iv`;
         `$composer`.updateRememberedValue(var82);
         var10003 = var82;
      }

      `modifier$iv` = var10003 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `modifier$iv` = PosterDropKt.fileDropTarget(
         (Modifier)var10000,
         var129,
         (Function1<? super java.lang.Boolean, Unit>)var10002,
         (Function1<? super java.util.List<? extends File>, Unit>)`modifier$iv`
      );
      val var98: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var114: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var98, false);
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var114, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$StickerDropZone_u24lambda_u244`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1301755421, "C596@30983L448:PosterScreen.kt#jtpkeh");
      val var41: Modifier = PaddingKt.padding-VpY3zN4$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)12), 0.0F, 2, null);
      val var115: androidx.compose.ui.Alignment.Horizontal = Alignment.Companion.getCenterHorizontally();
      val var117: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)6)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = ColumnKt.columnMeasurePolicy(var117, var115, `$composer`, 14 and 438 shr 3 or 112 and 438 shr 3);
      val `$changed$iv$ivx`: Int = 112 and 438 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var41);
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
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedxx`: Int = 6 or 112 and 438 shr 6;
      val `$this$StickerDropZone_u24lambda_u244_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -92044380, "C597@31144L95,598@31252L169:PosterScreen.kt#jtpkeh");
      IconKt.Icon-ww6aTOc(
         AddPhotoAlternateKt.getAddPhotoAlternate(Rounded.INSTANCE),
         null,
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)24)),
         skin.getMuted-0d7_KjU(),
         `$composer`,
         432,
         0
      );
      TextKt.Text-Nvy7gAk(
         if (c.getStickerDropHover()) "Lepaskan di sini" else "Seret stiker ke sini atau klik untuk memilih",
         null,
         skin.getMuted-0d7_KjU(),
         null,
         0L,
         null,
         null,
         null,
         0L,
         null,
         TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()),
         0L,
         0,
         false,
         0,
         0,
         null,
         T.INSTANCE.getCaption(),
         `$composer`,
         0,
         0,
         130042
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

   val var127: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var127 != null) {
      var127.updateScope(PosterScreenKt::StickerDropZone$lambda$5);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1990904047, startOffset = 31573, endOffset = 32437)
private fun LibraryTile(item: StickerLibItem, modifier: Modifier, onPlace: () -> Unit, onRemove: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(1990904047);
   ComposerKt.sourceInformation(`$composer`, "C(LibraryTile)N(item,modifier,onPlace,onRemove)606@31701L7,607@31725L62,609@31834L601:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(item) else `$composer`.changedInstance(item))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onPlace)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onRemove)) 2048 else 1024;
   }

   if (`$composer`.shouldExecute((`$dirty` and 1171) != 1170, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1990904047, `$dirty`, -1, "com.auralys.desktop.poster.LibraryTile (PosterScreen.kt:605)");
      }

      val touch: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `propagateMinConstraints$iv`: Any = `$composer`.consume(touch);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `propagateMinConstraints$iv` as Skin;
      val var74: Touch = MotionKt.rememberTouch(onPlace, false, 1.04F, 0.95F, null, `$composer`, 3456 or 14 and `$dirty` shr 6, 18);
      val var78: Modifier = PaddingKt.padding-3ABfNKs(
         BackgroundKt.background-bw27NRU$default(
            ClipKt.clip(
               SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)74)).then(var74.getModifier()),
               RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)12)) as Shape
            ),
            if (var74.getHovered()) skin.getSheet3-0d7_KjU() else skin.getSheetAlt-0d7_KjU(),
            null,
            2,
            null
         ),
         Dp.constructor-impl((float)8)
      );
      val var82: Alignment = Alignment.Companion.getCenter();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(var82, false);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var78);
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
      val `$this$LibraryTile_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1837605823, "C610@32018L80,612@32242L187:PosterScreen.kt#jtpkeh");
      ImageKt.Image-5h-nEew(
         item.getThumb(),
         null,
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         null,
         ContentScale.Companion.getFit(),
         0.0F,
         null,
         0,
         `$composer`,
         25008,
         232
      );
      val var85: Modifier = OffsetKt.offset-VpY3zN4(
         `$this$LibraryTile_u24lambda_u240`.align(Modifier.Companion as Modifier, Alignment.Companion.getTopEnd()),
         Dp.constructor-impl((float)6),
         Dp.constructor-impl((float)-6)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$ivx`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var85);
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
      val `$changedxx`: Int = 6 or 112 and 0 shr 6;
      val `$this$LibraryTile_u24lambda_u240_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1954458387, "C612@32312L115:PosterScreen.kt#jtpkeh");
      WidgetsKt.IconBtn-XW89MRY(
         CloseKt.getClose(Rounded.INSTANCE),
         "Hapus dari stiker saya",
         onRemove,
         null,
         Color.box-impl(skin.getMuted-0d7_KjU()),
         Dp.constructor-impl((float)22),
         Dp.constructor-impl((float)13),
         false,
         false,
         `$composer`,
         1769520 or 896 and `$dirty` shr 3,
         392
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

   val var91: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var91 != null) {
      var91.updateScope(PosterScreenKt::LibraryTile$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 159885437, startOffset = 32459, endOffset = 34247)
private fun CardStyleGroup(c: PosterController) {
   `$composer` = `$composer`.startRestartGroup(159885437);
   ComposerKt.sourceInformation(`$composer`, "C(CardStyleGroup)N(c)619@32549L1696,619@32529L1716:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(c) else `$composer`.changedInstance(c))) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(159885437, `$dirty`, -1, "com.auralys.desktop.poster.CardStyleGroup (PosterScreen.kt:617)");
      }

      SettingsScreenKt.Group(
         "Gaya kartu",
         ComposableLambdaKt.rememberComposableLambda(-1550708934, true, PosterScreenKt::CardStyleGroup$lambda$0, `$composer`, 54) as (ColumnScope?, Composer?, Int?) -> Unit,
         `$composer`,
         54,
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
      var10000.updateScope(PosterScreenKt::CardStyleGroup$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -497160083, startOffset = 34374, endOffset = 35319)
private fun SliderRow(
   label: String,
   value: Float,
   range: ClosedFloatingPointRange<Float>,
   valueText: String,
   divider: Boolean = ...,
   enabled: Boolean = ...,
   onChange: (Float) -> Unit
) {
   `$composer` = `$composer`.startRestartGroup(-497160083);
   ComposerKt.sourceInformation(
      `$composer`, "C(SliderRow)N(label,value,range,valueText,divider,enabled,onChange)646@34580L7,648@34667L650:PosterScreen.kt#jtpkeh"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(label)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changed(value)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(range)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(valueText)) 2048 else 1024;
   }

   if ((var9 and 16) != 0) {
      `$dirty` |= 24576;
   } else if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(divider)) 16384 else 8192;
   }

   if ((var9 and 32) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(enabled)) 131072 else 65536;
   }

   if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(onChange)) 1048576 else 524288;
   }

   if (`$composer`.shouldExecute((`$dirty` and 599187) != 599186, `$dirty` and 1)) {
      if ((var9 and 16) != 0) {
         divider = true;
      }

      if ((var9 and 32) != 0) {
         enabled = true;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-497160083, `$dirty`, -1, "com.auralys.desktop.poster.SliderRow (PosterScreen.kt:645)");
      }

      val span: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val `$composer$iv`: Any = `$composer`.consume(span);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val skin: Skin = `$composer$iv` as Skin;
      val var104: java.lang.Float = (range.getEndInclusive() as java.lang.Number).floatValue() - (range.getStart() as java.lang.Number).floatValue();
      val var106: Float = var104.floatValue();
      val var103: Float = if ((if (var106 > 0.0F) var104 else null) != null) if (var106 > 0.0F) var104 else null else 1.0F;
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

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$SliderRow_u24lambda_u241`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -442197779, "C649@34684L515:PosterScreen.kt#jtpkeh");
      val var109: Modifier = PaddingKt.padding-qDBjuR0(
         Modifier.Companion as Modifier,
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)10),
         Dp.constructor-impl((float)20),
         if (divider) Dp.constructor-impl((float)6) else Dp.constructor-impl((float)2)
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
      val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var109);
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
      val `$this$SliderRow_u24lambda_u241_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -204954585, "C650@34802L215,654@35093L37,654@35030L159:PosterScreen.kt#jtpkeh");
      val `verticalAlignment$iv`: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      val `modifier$ivx`: Modifier = Modifier.Companion as Modifier;
      var `measurePolicy$ivxx`: MeasurePolicy = RowKt.rowMeasurePolicy(
         Arrangement.INSTANCE.getStart(), `verticalAlignment$iv`, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3
      );
      val `$changed$iv$ivxx`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$ivxx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$ivxx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$ivxx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, `modifier$ivx`);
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
      val `$changedxxx`: Int = 6 or 112 and 384 shr 6;
      val `$this$SliderRow_u24lambda_u241_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 490258371, "C651@34872L60,652@34949L54:PosterScreen.kt#jtpkeh");
      TextKt.Text-Nvy7gAk(
         label,
         RowScope.weight$default(`$this$SliderRow_u24lambda_u241_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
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
         14 and `$dirty`,
         0,
         131068
      );
      TextKt.Text-Nvy7gAk(
         valueText,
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
         T.INSTANCE.getCaption(),
         `$composer`,
         14 and `$dirty` shr 9,
         0,
         131066
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var130: Float = RangesKt.coerceIn((value - (range.getStart() as java.lang.Number).floatValue()) / var103, 0.0F, 1.0F);
      val var131: Modifier = SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      var var134: Float = var130;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1807717794, "CC(remember):PosterScreen.kt#9igjgp");
      val var128: Boolean = (`$dirty` and 3670016) == 1048576 or (`$dirty` and 896) == 256 or `$composer`.changed(var103);
      `measurePolicy$ivxx` = (MeasurePolicy)`$composer`.rememberedValue();
      val var10001: Any;
      if (!var128 && `measurePolicy$ivxx` != Composer.Companion.getEmpty()) {
         var10001 = `measurePolicy$ivxx`;
      } else {
         val var101: Function1 = PosterScreenKt::SliderRow$lambda$1$0$1$0;
         var134 = var130;
         `$composer`.updateRememberedValue(var101);
         var10001 = var101;
      }

      val var127: Function1 = var10001 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.AuralysSlider(var134, var127, var131, null, enabled, false, false, `$composer`, 1573248 or '\ue000' and `$dirty` shr 3, 40);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (divider) {
         `$composer`.startReplaceGroup(-1538268451);
         ComposerKt.sourceInformation(`$composer`, "656@35221L90");
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth$default(
                     PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)20), 0.0F, 0.0F, 0.0F, 14, null),
                     0.0F,
                     1,
                     null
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
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-441595233);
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

   val var137: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var137 != null) {
      var137.updateScope(PosterScreenKt::SliderRow$lambda$2);
   }
}

internal fun PosterController.choosePhoto() {
   PosterFiles.INSTANCE.choosePhoto(WindowControl.INSTANCE.getWindow(), PosterScreenKt::choosePhoto$lambda$0, PosterScreenKt::choosePhoto$lambda$1);
}

internal fun PosterController.chooseStickers() {
   PosterFiles.INSTANCE.chooseStickers(WindowControl.INSTANCE.getWindow(), PosterScreenKt::chooseStickers$lambda$0, PosterScreenKt::chooseStickers$lambda$1);
}

fun `PreviewSurface$lambda$1`(`$overCard$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$overCard$delegate` as State).getValue() as java.lang.Boolean;
}

fun `PreviewSurface$lambda$2`(`$overCard$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$overCard$delegate`.setValue(var1);
}

fun `PosterScreen$lambda$2$0$0`(`$controller`: PosterController, `$nav`: Nav, go: Function0): Boolean {
   val var10000: Boolean;
   if (!`$controller`.isReleased() && `$controller`.needsConfirm()) {
      askToLeave(`$nav`.getLeave(), go);
      var10000 = true;
   } else {
      var10000 = false;
   }

   return var10000;
}

fun `PosterScreen$lambda$2$0`(`$nav`: Nav, `$controller`: PosterController, `$scope`: CoroutineScope, `$this$DisposableEffect`: DisposableEffectScope): DisposableEffectResult {
   val ask: Function1 = PosterScreenKt::PosterScreen$lambda$2$0$0;
   `$nav`.getLeave().setAsk(ask);
   return new PosterScreenKt$PosterScreen$lambda$2$0$$inlined$onDispose$1(`$nav`, ask, `$controller`, `$scope`);
}

fun `PosterScreen$lambda$3$0`(`$nav`: Nav): Unit {
   `$nav`.back();
   return Unit.INSTANCE;
}

fun `PosterScreen$lambda$4`(`$songs`: java.util.List, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PosterScreen(`$songs`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `askToLeave$lambda$0$0$0$0`(`$guard`: LeaveGuard, `$dismiss`: Function0, `$go`: Function0): Unit {
   `$guard`.setAsk(null);
   `$dismiss`.invoke();
   `$go`.invoke();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -2098907624, startOffset = 6331, endOffset = 6524)
fun `askToLeave$lambda$0$0`(`$dismiss`: Function0, `$guard`: LeaveGuard, `$go`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C136@6345L30,137@6403L95,137@6388L126:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2098907624, `$changed`, -1, "com.auralys.desktop.poster.askToLeave.<anonymous>.<anonymous> (PosterScreen.kt:136)");
      }

      WidgetsKt.Pill("Tetap di sini", `$dismiss`, null, null, false, false, false, `$composer`, 6, 124);
      var var10000: java.lang.String = "Keluar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1584404855, "CC(remember):PosterScreen.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$guard`) or `$composer`.changed(`$dismiss`) or `$composer`.changed(`$go`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var14: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var14 = `it$iv`;
      } else {
         var14 = PosterScreenKt::askToLeave$lambda$0$0$0$0;
         var10000 = "Keluar";
         `$composer`.updateRememberedValue(var14);
         var14 = var14;
      }

      val var5: Function0 = var14 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var5, null, null, false, false, true, `$composer`, 1572870, 60);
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
@FunctionKeyMeta(key = -868914271, startOffset = 6246, endOffset = 6530)
fun `askToLeave$lambda$0`(`$guard`: LeaveGuard, `$go`: Function0, dismiss: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "CN(dismiss)135@6331L193,135@6267L257:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(dismiss)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-868914271, `$dirty`, -1, "com.auralys.desktop.poster.askToLeave.<anonymous> (PosterScreen.kt:135)");
      }

      OverlayKt.DialogFrame(
         "Keluar dari poster?",
         "Perubahan belum disimpan.",
         null,
         ComposableLambdaKt.rememberComposableLambda(-2098907624, true, PosterScreenKt::askToLeave$lambda$0$0, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         3126,
         4
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PosterEditorView$lambda$4$0`(`$c`: PosterController, it: Boolean): Unit {
   `$c`.setDropHover(it);
   return Unit.INSTANCE;
}

fun `PosterEditorView$lambda$5$0`(`$c`: PosterController, files: java.util.List): Unit {
   `$c`.openFiles(files);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1891784330, startOffset = 8276, endOffset = 8304)
fun `PosterEditorView$lambda$6$0$0`(`$c`: PosterController, `$onDone`: Function0, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C179@8278L24:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1891784330, `$changed`, -1, "com.auralys.desktop.poster.PosterEditorView.<anonymous>.<anonymous>.<anonymous> (PosterScreen.kt:179)"
         );
      }

      HeaderButtons(`$c`, `$onDone`, `$composer`, PosterController.$stable);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PosterEditorView$lambda$7`(`$c`: PosterController, `$onDone`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PosterEditorView(`$c`, `$onDone`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `HeaderButtons$lambda$0$0$0`(`$c`: PosterController): Unit {
   `$c`.save();
   return Unit.INSTANCE;
}

fun `HeaderButtons$lambda$0$1$0`(`$c`: PosterController): Unit {
   `$c`.copy();
   return Unit.INSTANCE;
}

fun `HeaderButtons$lambda$1`(`$c`: PosterController, `$onDone`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   HeaderButtons(`$c`, `$onDone`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -289198056, startOffset = 9482, endOffset = 9654)
fun `PreviewPane$lambda$0`(`$c`: PosterController, `$this$BoxWithConstraints`: BoxWithConstraintsScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C206@9589L59:PosterScreen.kt#jtpkeh");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$BoxWithConstraints`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-289198056, `$dirty`, -1, "com.auralys.desktop.poster.PreviewPane.<anonymous> (PosterScreen.kt:205)");
      }

      val w: Float = (ComparisonsKt.minOf(
            Dp.box-impl(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM()),
            Dp.box-impl(Dp.constructor-impl(`$this$BoxWithConstraints`.getMaxHeight-D9Ej5fM() * 0.5625F))
         ) as Dp)
         .unbox-impl();
      PreviewSurface(
         `$c`,
         SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, w), Dp.constructor-impl(w * 1.7777778F)),
         `$composer`,
         PosterController.$stable
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PreviewPane$lambda$1`(`$c`: PosterController, `$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PreviewPane(`$c`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PreviewSurface$lambda$3$0`(`$c`: PosterController, it: LayoutCoordinates): Unit {
   `$c`.setPreviewBounds(LayoutCoordinatesKt.boundsInWindow$default(it, false, 1, null));
   return Unit.INSTANCE;
}

fun `PreviewSurface$lambda$6`(`$c`: PosterController, `$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PreviewSurface(`$c`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Controls$lambda$1$0$0$0$0$0`(`$state`: PosterState, `$l`: PosterLayout): Unit {
   `$state`.applyLayout(`$l`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1527104576, startOffset = 14941, endOffset = 15068)
fun `Controls$lambda$1$0$0`(`$state`: PosterState, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*308@15028L24,308@14995L57:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1527104576, `$changed`, -1, "com.auralys.desktop.poster.Controls.<anonymous>.<anonymous>.<anonymous> (PosterScreen.kt:308)"
         );
      }

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val l: PosterLayout = `element$iv` as PosterLayout;
         val var10000: java.lang.String = (`element$iv` as PosterLayout).getLabel();
         val var10001: Boolean = `$state`.getLayout() === `element$iv` as PosterLayout;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2108947778, "CC(remember):PosterScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(l.ordinal());
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var18: Function0 = PosterScreenKt::Controls$lambda$1$0$0$0$0$0;
            `$composer`.updateRememberedValue(var18);
            var10002 = var18;
         }

         val var20: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var10001, var20, `$composer`, 0);
      }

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
@FunctionKeyMeta(key = 844727685, startOffset = 14777, endOffset = 15078)
fun `Controls$lambda$1$0`(`$state`: PosterState, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C307@14941L127,307@14791L277:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(844727685, `$changed`, -1, "com.auralys.desktop.poster.Controls.<anonymous>.<anonymous> (PosterScreen.kt:307)");
      }

      FlowLayoutKt.FlowRow(
         PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)14)),
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(-1527104576, true, PosterScreenKt::Controls$lambda$1$0$0, `$composer`, 54) as Function3,
         `$composer`,
         1573302,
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

fun `Controls$lambda$2`(`$c`: PosterController, `$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   Controls(`$c`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1938983325, startOffset = 15348, endOffset = 15461)
fun `SongsGroup$lambda$0`(`$state`: PosterState, `$c`: PosterController, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*324@15398L55:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1938983325, `$changed`, -1, "com.auralys.desktop.poster.SongsGroup.<anonymous> (PosterScreen.kt:324)");
      }

      val `$this$forEachIndexed$iv`: java.lang.Iterable = `$state`.getSongs() as java.lang.Iterable;
      var `index$iv`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var10: Int = `index$iv`++;
         if (var10 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         SongLine(
            `$c`,
            var10,
            `item$iv` as PosterSong,
            var10 == CollectionsKt.getLastIndex(`$state`.getSongs() as java.util.List),
            `$composer`,
            PosterController.$stable or PosterSong.$stable shl 6
         );
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `SongsGroup$lambda$1`(`$c`: PosterController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SongsGroup(`$c`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SongLine$lambda$0$0`(`$c`: PosterController, `$selected`: Boolean, `$i`: Int): Unit {
   `$c`.selectCard(if (`$selected`) -1 else `$i`);
   return Unit.INSTANCE;
}

fun `SongLine$lambda$1$0$1$0`(`$c`: PosterController, `$i`: Int): Unit {
   `$c`.moveSong(`$i`, -1);
   return Unit.INSTANCE;
}

fun `SongLine$lambda$1$0$2$0`(`$c`: PosterController, `$i`: Int): Unit {
   `$c`.moveSong(`$i`, 1);
   return Unit.INSTANCE;
}

fun `SongLine$lambda$1$0$3$0`(`$c`: PosterController, `$i`: Int): Unit {
   `$c`.removeSong(`$i`);
   return Unit.INSTANCE;
}

fun `SongLine$lambda$2`(`$c`: PosterController, `$i`: Int, `$song`: PosterSong, `$last`: Boolean, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SongLine(`$c`, `$i`, `$song`, `$last`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$2$0$0`(`$c`: PosterController): Unit {
   choosePhoto(`$c`);
   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$2$1$0`(`$c`: PosterController): Unit {
   `$c`.removePhoto();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1868897807, startOffset = 18015, endOffset = 18154)
fun `PhotoGroup$lambda$0$2`(`$c`: PosterController, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C373@18056L19,373@18037L39,374@18116L19,374@18097L39:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1868897807, `$changed`, -1, "com.auralys.desktop.poster.PhotoGroup.<anonymous>.<anonymous> (PosterScreen.kt:373)");
      }

      var var10000: java.lang.String = "Ganti foto";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 714464130, "CC(remember):PosterScreen.kt#9igjgp");
      var `invalid$iv`: Boolean = `$composer`.changedInstance(`$c`);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var22: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var22 = `it$iv`;
      } else {
         var22 = PosterScreenKt::PhotoGroup$lambda$0$2$0$0;
         var10000 = "Ganti foto";
         `$composer`.updateRememberedValue(var22);
         var22 = var22;
      }

      var var4: Function0 = var22 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, null, false, false, false, `$composer`, 6, 124);
      var10000 = "Hapus foto";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 714466050, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(`$c`);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var22 = `it$iv`;
      } else {
         var22 = PosterScreenKt::PhotoGroup$lambda$0$2$1$0;
         var10000 = "Hapus foto";
         `$composer`.updateRememberedValue(var22);
         var22 = var22;
      }

      var4 = var22 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, null, false, false, false, `$composer`, 6, 124);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$3$0`(`$c`: PosterController, it: Float): Unit {
   `$c`.setZoom(it);
   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$4$0`(`$c`: PosterController, `$state`: PosterState, it: Float): Unit {
   `$c`.setPan(it, `$state`.getPhotoPanY());
   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$5$0`(`$c`: PosterController, `$state`: PosterState, it: Float): Unit {
   `$c`.setPan(`$state`.getPhotoPanX(), it);
   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$6$0$0`(`$c`: PosterController): Unit {
   `$c`.fillScreen();
   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$6$1$0`(`$c`: PosterController): Unit {
   `$c`.fitWhole();
   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$6$2$0`(`$c`: PosterController): Unit {
   `$c`.rotatePhoto();
   return Unit.INSTANCE;
}

fun `PhotoGroup$lambda$0$6$3$0`(`$c`: PosterController): Unit {
   `$c`.mirrorPhoto();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1560536326, startOffset = 19179, endOffset = 19485)
fun `PhotoGroup$lambda$0$6`(`$c`: PosterController, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "C382@19219L18,382@19201L37,383@19278L16,383@19259L36,384@19330L19,384@19316L68,385@19420L19,385@19405L62:PosterScreen.kt#jtpkeh"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1560536326, `$changed`, -1, "com.auralys.desktop.poster.PhotoGroup.<anonymous>.<anonymous> (PosterScreen.kt:382)");
      }

      var var10000: java.lang.String = "Isi layar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 731824280, "CC(remember):PosterScreen.kt#9igjgp");
      var `invalid$iv`: Boolean = `$composer`.changedInstance(`$c`);
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var40: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var40 = `it$iv`;
      } else {
         var40 = PosterScreenKt::PhotoGroup$lambda$0$6$0$0;
         var10000 = "Isi layar";
         `$composer`.updateRememberedValue(var40);
         var40 = var40;
      }

      var var4: Function0 = var40 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, null, false, false, false, `$composer`, 6, 124);
      var10000 = "Muat penuh";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 731826166, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(`$c`);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var40 = `it$iv`;
      } else {
         var40 = PosterScreenKt::PhotoGroup$lambda$0$6$1$0;
         var10000 = "Muat penuh";
         `$composer`.updateRememberedValue(var40);
         var40 = var40;
      }

      var4 = var40 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, null, false, false, false, `$composer`, 6, 124);
      var10000 = "Putar";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 731827833, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(`$c`);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var40 = `it$iv`;
      } else {
         var40 = PosterScreenKt::PhotoGroup$lambda$0$6$2$0;
         var10000 = "Putar";
         `$composer`.updateRememberedValue(var40);
         var40 = var40;
      }

      var4 = var40 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, RotateRightKt.getRotateRight(Rounded.INSTANCE), false, false, false, `$composer`, 6, 116);
      var10000 = "Cermin";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 731830713, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$iv` = `$composer`.changedInstance(`$c`);
      `it$iv` = `$composer`.rememberedValue();
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var40 = `it$iv`;
      } else {
         var40 = PosterScreenKt::PhotoGroup$lambda$0$6$3$0;
         var10000 = "Cermin";
         `$composer`.updateRememberedValue(var40);
         var40 = var40;
      }

      var4 = var40 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var4, null, FlipKt.getFlip(Rounded.INSTANCE), false, false, false, `$composer`, 6, 116);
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
@FunctionKeyMeta(key = 608086761, startOffset = 17210, endOffset = 19515)
fun `PhotoGroup$lambda$0`(`$state`: PosterState, `$c`: PosterController, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(608086761, `$changed`, -1, "com.auralys.desktop.poster.PhotoGroup.<anonymous> (PosterScreen.kt:362)");
      }

      val ph: PosterPhoto = `$state`.getPhoto();
      if (`$c`.getLoading() || `$state`.getCutout() === CutoutPhase.RUNNING) {
         `$composer`.startReplaceGroup(255829452);
         ComposerKt.sourceInformation(`$composer`, "365@17336L355");
         val var54: Modifier = SizeKt.height-3ABfNKs(
            PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)14)),
            Dp.constructor-impl((float)40)
         );
         val var67: Vertical = Alignment.Companion.getCenterVertically();
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
         );
         val var99: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var67, `$composer`, 14 and 390 shr 3 or 112 and 390 shr 3);
         val var109: Int = 112 and 390 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val var111: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val var112: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val var113: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var54);
         val var114: Function0 = ComposeUiNode.Companion.getConstructor();
         val var115: Int = 6 or 896 and var109 shl 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
         if (`$composer`.getApplier() !is Applier) {
            ComposablesKt.invalidApplier();
         }

         `$composer`.startReusableNode();
         if (`$composer`.getInserting()) {
            `$composer`.createNode(var114);
         } else {
            `$composer`.useNode();
         }

         val var117: Composer = Updater.constructor-impl(`$composer`);
         Updater.set-impl(var117, var99, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(var117, var112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(var117, var111, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(var117, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(var117, var113, ComposeUiNode.Companion.getSetModifier());
         val var119: Int = 14 and var115 shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
         val var121: Int = 6 or 112 and 390 shr 6;
         val var122: RowScope = RowScopeInstance.INSTANCE as RowScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1610011987, "C366@17530L7,366@17464L98,367@17583L29,368@17633L40:PosterScreen.kt#jtpkeh");
         val var151: Modifier = SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)18));
         val var124: CompositionLocal = SkinKt.getLocalSkin() as CompositionLocal;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
         val var38: Any = `$composer`.consume(var124);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ProgressIndicatorKt.CircularProgressIndicator-4lLiAd8(
            var151, (var38 as Skin).getInk-0d7_KjU(), Dp.constructor-impl((float)2), 0L, 0, 0.0F, `$composer`, 390, 56
         );
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)12)), `$composer`, 6);
         TextKt.Text-Nvy7gAk(
            "Memotong latar…", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 6, 0, 131070
         );
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else if (ph == null) {
         `$composer`.startReplaceGroup(255841380);
         ComposerKt.sourceInformation(`$composer`, "370@17718L59");
         val var51: Modifier = PaddingKt.padding-3ABfNKs(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null), Dp.constructor-impl((float)14)
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val `measurePolicy$ivx`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `value$iv`: Int = 112 and 6 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$ivx`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var51);
         val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
         val `$changed$iv$iv$iv`: Int = 6 or 896 and `value$iv` shl 6;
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
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 6 shr 6;
         val `$this$PhotoGroup_u24lambda_u240_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1312021624, "C370@17764L11:PosterScreen.kt#jtpkeh");
         DropZone(`$c`, `$composer`, PosterController.$stable);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(-658721548);
         ComposerKt.sourceInformation(
            `$composer`,
            "372@18015L139,372@17816L338,376@18306L17,376@18171L152,379@18721L33,379@18562L192,380@18930L33,380@18771L192,381@19179L306,381@18980L505"
         );
         FlowLayoutKt.FlowRow(
            PaddingKt.padding-qDBjuR0(
               SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
               Dp.constructor-impl((float)14),
               Dp.constructor-impl((float)14),
               Dp.constructor-impl((float)14),
               Dp.constructor-impl((float)4)
            ),
            Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
            Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
            null,
            0,
            0,
            ComposableLambdaKt.rememberComposableLambda(1868897807, true, PosterScreenKt::PhotoGroup$lambda$0$2, `$composer`, 54) as Function3,
            `$composer`,
            1573296,
            56
         );
         var var143: java.lang.String = "Ukuran";
         var var153: Float = `$state`.getPhotoZoom();
         var var10002: ClosedFloatingPointRange = RangesKt.rangeTo(0.5F, 3.0F);
         var var10003: java.lang.String = "${MathKt.roundToInt(`$state`.getPhotoZoom() * (float)100)}%";
         var var10004: Boolean = false;
         var var10005: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 255860154, "CC(remember):PosterScreen.kt#9igjgp");
         val var64: Boolean = `$composer`.changedInstance(`$c`);
         val var78: Any = `$composer`.rememberedValue();
         var var10006: Any;
         if (!var64 && var78 != Composer.Companion.getEmpty()) {
            var10006 = var78;
         } else {
            val var45: Function1 = PosterScreenKt::PhotoGroup$lambda$0$3$0;
            var143 = "Ukuran";
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var45);
            var10006 = var45;
         }

         val var48: Function1 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var143, var153, var10002, var10003, var10004, var10005, var48, `$composer`, 6, 48);
         val var49: Pair = PosterEdit.INSTANCE.panLimit(ph.getW(), ph.getH(), `$state`.getPhotoZoom());
         val var57: Float = (var49.component1() as java.lang.Number).floatValue();
         val var65: Float = (var49.component2() as java.lang.Number).floatValue();
         var143 = "Geser kiri-kanan";
         var153 = `$state`.getPhotoPanX();
         var10002 = RangesKt.rangeTo(-Math.max(var57, 1.0F), Math.max(var57, 1.0F));
         var10003 = "${MathKt.roundToInt(`$state`.getPhotoPanX() / (float)1080 * (float)100)}%";
         var10004 = false;
         var10005 = var57 >= 1.0F;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 255873450, "CC(remember):PosterScreen.kt#9igjgp");
         var `invalid$ivx`: Boolean = `$composer`.changedInstance(`$c`) or `$composer`.changedInstance(`$state`);
         var `it$ivx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var10006 = `it$ivx`;
         } else {
            val var141: Function1 = PosterScreenKt::PhotoGroup$lambda$0$4$0;
            var143 = "Geser kiri-kanan";
            var10004 = false;
            `$composer`.updateRememberedValue(var141);
            var10006 = var141;
         }

         var var71: Function1 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var143, var153, var10002, var10003, var10004, var10005, var71, `$composer`, 6, 16);
         var143 = "Geser atas-bawah";
         var153 = `$state`.getPhotoPanY();
         var10002 = RangesKt.rangeTo(-Math.max(var65, 1.0F), Math.max(var65, 1.0F));
         var10003 = "${MathKt.roundToInt(`$state`.getPhotoPanY() / (float)1920 * (float)100)}%";
         var10004 = false;
         var10005 = var65 >= 1.0F;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 255880138, "CC(remember):PosterScreen.kt#9igjgp");
         `invalid$ivx` = `$composer`.changedInstance(`$c`) or `$composer`.changedInstance(`$state`);
         `it$ivx` = `$composer`.rememberedValue();
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var10006 = `it$ivx`;
         } else {
            val var142: Function1 = PosterScreenKt::PhotoGroup$lambda$0$5$0;
            var143 = "Geser atas-bawah";
            var10004 = false;
            `$composer`.updateRememberedValue(var142);
            var10006 = var142;
         }

         var71 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var143, var153, var10002, var10003, var10004, var10005, var71, `$composer`, 6, 16);
         FlowLayoutKt.FlowRow(
            PaddingKt.padding-qDBjuR0(
               SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
               Dp.constructor-impl((float)14),
               Dp.constructor-impl((float)6),
               Dp.constructor-impl((float)14),
               Dp.constructor-impl((float)14)
            ),
            Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
            Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
            null,
            0,
            0,
            ComposableLambdaKt.rememberComposableLambda(1560536326, true, PosterScreenKt::PhotoGroup$lambda$0$6, `$composer`, 54) as Function3,
            `$composer`,
            1573296,
            56
         );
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

fun `PhotoGroup$lambda$1`(`$c`: PosterController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   PhotoGroup(`$c`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `EffectsGroup$lambda$0$0$0$0$0$0`(`$state`: PosterState, `$p`: PosterFxPreset): Unit {
   PosterFxEdit.INSTANCE.setPreset(`$state`, `$p`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1227599180, startOffset = 19944, endOffset = 20136)
fun `EffectsGroup$lambda$0$0$0`(`$state`: PosterState, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*399@20084L36,399@20051L69:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1227599180, `$changed`, -1, "com.auralys.desktop.poster.EffectsGroup.<anonymous>.<anonymous>.<anonymous> (PosterScreen.kt:399)"
         );
      }

      val var21: java.lang.Iterable;
      for (Object element$iv : var21) {
         val p: PosterFxPreset = `element$iv` as PosterFxPreset;
         val var10000: java.lang.String = (`element$iv` as PosterFxPreset).getLabel();
         val var10001: Boolean = `$state`.getPreset() === `element$iv` as PosterFxPreset;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1585387925, "CC(remember):PosterScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(p.ordinal());
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var18: Function0 = PosterScreenKt::EffectsGroup$lambda$0$0$0$0$0$0;
            `$composer`.updateRememberedValue(var18);
            var10002 = var18;
         }

         val var20: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var10001, var20, `$composer`, 0);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `EffectsGroup$lambda$0$0$1$0$0$0`(`$state`: PosterState, `$g`: PosterGrade): Unit {
   PosterFxEdit.INSTANCE.setGrade(`$state`, `$g`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1224883413, startOffset = 20343, endOffset = 20479)
fun `EffectsGroup$lambda$0$0$1`(`$state`: PosterState, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*403@20428L35,403@20396L67:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -1224883413, `$changed`, -1, "com.auralys.desktop.poster.EffectsGroup.<anonymous>.<anonymous>.<anonymous> (PosterScreen.kt:403)"
         );
      }

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val g: PosterGrade = `element$iv` as PosterGrade;
         val var10000: java.lang.String = (`element$iv` as PosterGrade).getLabel();
         val var10001: Boolean = `$state`.getGrade() === `element$iv` as PosterGrade;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1534180513, "CC(remember):PosterScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(g.ordinal());
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var18: Function0 = PosterScreenKt::EffectsGroup$lambda$0$0$1$0$0$0;
            `$composer`.updateRememberedValue(var18);
            var10002 = var18;
         }

         val var20: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var10001, var20, `$composer`, 0);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `EffectsGroup$lambda$0$1$0$0`(`$state`: PosterState, `$s`: FxSlider, it: Float): Unit {
   PosterFxEdit.INSTANCE.setSlider(`$state`, `$s`, it);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1488165031, startOffset = 19621, endOffset = 20747)
fun `EffectsGroup$lambda$0`(`$state`: PosterState, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C396@19631L858,*408@20691L40,408@20591L140:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1488165031, `$changed`, -1, "com.auralys.desktop.poster.EffectsGroup.<anonymous> (PosterScreen.kt:396)");
      }

      val var36: Modifier = PaddingKt.padding-qDBjuR0(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)14),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)8)
      );
      val var39: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var55: MeasurePolicy = ColumnKt.columnMeasurePolicy(var39, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      val `it$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var36);
      val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and `it$iv` shl 6;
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var55, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$EffectsGroup_u24lambda_u240_u240`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 134594885, "C397@19792L29,398@19944L192,398@19834L302,401@20149L71,402@20343L136,402@20233L246:PosterScreen.kt#jtpkeh"
      );
      TextKt.Text-Nvy7gAk(
         "Gaya", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 6, 0, 131070
      );
      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(-1227599180, true, PosterScreenKt::EffectsGroup$lambda$0$0$0, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         57
      );
      TextKt.Text-Nvy7gAk(
         "Warna",
         PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, 0.0F, Dp.constructor-impl((float)4), 0.0F, 0.0F, 13, null),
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
         54,
         0,
         131068
      );
      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(-1224883413, true, PosterScreenKt::EffectsGroup$lambda$0$0$1, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         57
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);

      for (Object element$iv : var37) {
         val var51: FxSlider = var47 as FxSlider;
         val var56: Float = PosterFxEdit.INSTANCE.value(`$state`, var47 as FxSlider);
         val var75: java.lang.String = (var47 as FxSlider).getLabel();
         var var77: Float = var56;
         val var10002: ClosedFloatingPointRange = RangesKt.rangeTo(0.0F, 1.0F);
         val var10003: java.lang.String = "${MathKt.roundToInt(var56 * (float)100)}%";
         val var10004: Boolean = var51 != CollectionsKt.last(FxSlider.getEntries() as java.util.List);
         var var10005: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 406248979, "CC(remember):PosterScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(var51.ordinal());
         val var57: Any = `$composer`.rememberedValue();
         val var10006: Any;
         if (!`invalid$iv` && var57 != Composer.Companion.getEmpty()) {
            var10006 = var57;
         } else {
            val var65: Function1 = PosterScreenKt::EffectsGroup$lambda$0$1$0$0;
            var77 = var56;
            var10005 = false;
            `$composer`.updateRememberedValue(var65);
            var10006 = var65;
         }

         val var66: Function1 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var75, var77, var10002, var10003, var10004, var10005, var66, `$composer`, 0, 32);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `EffectsGroup$lambda$1`(`$c`: PosterController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   EffectsGroup(`$c`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `DropZone$lambda$0$0`(`$c`: PosterController): Unit {
   choosePhoto(`$c`);
   return Unit.INSTANCE;
}

fun `DropZone$lambda$1$0$0`(`$line`: Long, `$this$Canvas`: DrawScope): Unit {
   val inset: Float = `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)1.5));
   val var10002: Long = Offset.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(inset) shl 32 or (long)java.lang.Float.floatToRawIntBits(inset) and 4294967295L
   );
   val var10003: Long = Size.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() shr 32)) - inset * (float)2) shl 32 or (long)java.lang.Float.floatToRawIntBits(
         java.lang.Float.intBitsToFloat((int)(`$this$Canvas`.getSize-NH-jbRc() and 4294967295L)) - inset * (float)2
      ) and 4294967295L
   );
   val var17: Float = `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)12));
   DrawScope.drawRoundRect-u-Aw5IA$default(
      `$this$Canvas`,
      `$line`,
      var10002,
      var10003,
      CornerRadius.constructor-impl((long)java.lang.Float.floatToRawIntBits(var17) shl 32 or (long)java.lang.Float.floatToRawIntBits(var17) and 4294967295L),
      (
         new Stroke(
            `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)1.5)),
            0.0F,
            0,
            0,
            Companion.dashPathEffect$default(
               PathEffect.Companion,
               new float[]{`$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)7)), `$this$Canvas`.toPx-0680j_4(Dp.constructor-impl((float)6))},
               0.0F,
               2,
               null
            ),
            14,
            null
         )
      ) as DrawStyle,
      0.0F,
      null,
      0,
      224,
      null
   );
   return Unit.INSTANCE;
}

fun `DropZone$lambda$2`(`$c`: PosterController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   DropZone(`$c`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `CardGroup$lambda$0$0$0$0`(`$v`: Float, it: CardPose): CardPose {
   return CardPose.copy$default(it, 0.0F, 0.0F, `$v`, 0.0F, 0.0F, 0.0F, 0.0F, 123, null);
}

fun `CardGroup$lambda$0$0$0`(`$c`: PosterController, v: Float): Unit {
   `$c`.updateCard(PosterScreenKt::CardGroup$lambda$0$0$0$0);
   return Unit.INSTANCE;
}

fun `CardGroup$lambda$0$1$0$0`(`$v`: Float, it: CardPose): CardPose {
   return CardPose.copy$default(it, 0.0F, 0.0F, 0.0F, `$v`, 0.0F, 0.0F, 0.0F, 119, null);
}

fun `CardGroup$lambda$0$1$0`(`$c`: PosterController, v: Float): Unit {
   `$c`.updateCard(PosterScreenKt::CardGroup$lambda$0$1$0$0);
   return Unit.INSTANCE;
}

fun `CardGroup$lambda$0$2$0$0`(`$v`: Float, it: CardPose): CardPose {
   return CardPose.copy$default(it, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, `$v`, 0.0F, 95, null);
}

fun `CardGroup$lambda$0$2$0`(`$c`: PosterController, v: Float): Unit {
   `$c`.updateCard(PosterScreenKt::CardGroup$lambda$0$2$0$0);
   return Unit.INSTANCE;
}

fun `CardGroup$lambda$0$3$0$0`(`$v`: Float, it: CardPose): CardPose {
   return CardPose.copy$default(it, 0.0F, 0.0F, 0.0F, 0.0F, `$v`, 0.0F, 0.0F, 111, null);
}

fun `CardGroup$lambda$0$3$0`(`$c`: PosterController, v: Float): Unit {
   `$c`.updateCard(PosterScreenKt::CardGroup$lambda$0$3$0$0);
   return Unit.INSTANCE;
}

fun `CardGroup$lambda$0$4$0$0`(`$v`: Float, it: CardPose): CardPose {
   return CardPose.copy$default(it, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, `$v`, 63, null);
}

fun `CardGroup$lambda$0$4$0`(`$c`: PosterController, v: Float): Unit {
   `$c`.updateCard(PosterScreenKt::CardGroup$lambda$0$4$0$0);
   return Unit.INSTANCE;
}

fun `CardGroup$lambda$0$5$0$0`(`$c`: PosterController, `$sel`: Int): Unit {
   `$c`.resetCard(`$sel`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 570833685, startOffset = 22371, endOffset = 23540)
fun `CardGroup$lambda$0`(
   `$sel`: Int, `$state`: PosterState, `$c`: PosterController, `$skin`: Skin, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(570833685, `$changed`, -1, "com.auralys.desktop.poster.CardGroup.<anonymous> (PosterScreen.kt:449)");
      }

      if (0 > `$sel` || `$sel` >= (`$state`.getPoses() as java.util.Collection).size()) {
         `$composer`.startReplaceGroup(1931780755);
         ComposerKt.sourceInformation(`$composer`, "458@23370L154");
         TextKt.Text-Nvy7gAk(
            "Klik kartu di gambar, atau lagu di daftar.",
            PaddingKt.padding-VpY3zN4(Modifier.Companion as Modifier, Dp.constructor-impl((float)20), Dp.constructor-impl((float)16)),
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
            54,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1930855684);
         ComposerKt.sourceInformation(
            `$composer`,
            "451@22592L44,451@22467L169,452@22728L47,452@22649L126,453@22868L44,453@22788L124,454@23005L44,454@22925L124,455@23156L43,455@23062L137,456@23212L128"
         );
         val pose: CardPose = `$state`.getPoses().get(`$sel`) as CardPose;
         var var10000: java.lang.String = "Ukuran";
         var var10001: Float = pose.getScale();
         var var10002: ClosedFloatingPointRange = RangesKt.rangeTo(0.3F, 1.8F);
         var var10003: java.lang.String = "${MathKt.roundToInt(pose.getScale() * (float)100)}%";
         var var10004: Boolean = false;
         var var10005: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1184635487, "CC(remember):PosterScreen.kt#9igjgp");
         var `propagateMinConstraints$iv`: Boolean = `$composer`.changedInstance(`$c`);
         var `$i$f$getDp`: Any = `$composer`.rememberedValue();
         var var10006: Any;
         if (!`propagateMinConstraints$iv` && `$i$f$getDp` != Composer.Companion.getEmpty()) {
            var10006 = `$i$f$getDp`;
         } else {
            val var51: Function1 = PosterScreenKt::CardGroup$lambda$0$0$0;
            var10000 = "Ukuran";
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var51);
            var10006 = var51;
         }

         var `modifier$iv`: Function1 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var10000, var10001, var10002, var10003, var10004, var10005, `modifier$iv`, `$composer`, 6, 48);
         var10000 = "Putar";
         var10001 = pose.getRotation();
         var10002 = RangesKt.rangeTo(-45.0F, 45.0F);
         var10003 = "${MathKt.roundToInt(pose.getRotation())}°";
         var10004 = false;
         var10005 = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1184631132, "CC(remember):PosterScreen.kt#9igjgp");
         `propagateMinConstraints$iv` = `$composer`.changedInstance(`$c`);
         `$i$f$getDp` = `$composer`.rememberedValue();
         if (!`propagateMinConstraints$iv` && `$i$f$getDp` != Composer.Companion.getEmpty()) {
            var10006 = `$i$f$getDp`;
         } else {
            val var125: Function1 = PosterScreenKt::CardGroup$lambda$0$1$0;
            var10000 = "Putar";
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var125);
            var10006 = var125;
         }

         `modifier$iv` = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var10000, var10001, var10002, var10003, var10004, var10005, `modifier$iv`, `$composer`, 6, 48);
         var10000 = "Miring datar";
         var10001 = pose.getTiltY();
         var10002 = RangesKt.rangeTo(-60.0F, 60.0F);
         var10003 = "${MathKt.roundToInt(pose.getTiltY())}°";
         var10004 = false;
         var10005 = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1184626655, "CC(remember):PosterScreen.kt#9igjgp");
         `propagateMinConstraints$iv` = `$composer`.changedInstance(`$c`);
         `$i$f$getDp` = `$composer`.rememberedValue();
         if (!`propagateMinConstraints$iv` && `$i$f$getDp` != Composer.Companion.getEmpty()) {
            var10006 = `$i$f$getDp`;
         } else {
            val var126: Function1 = PosterScreenKt::CardGroup$lambda$0$2$0;
            var10000 = "Miring datar";
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var126);
            var10006 = var126;
         }

         `modifier$iv` = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var10000, var10001, var10002, var10003, var10004, var10005, `modifier$iv`, `$composer`, 6, 48);
         var10000 = "Miring tegak";
         var10001 = pose.getTiltX();
         var10002 = RangesKt.rangeTo(-45.0F, 45.0F);
         var10003 = "${MathKt.roundToInt(pose.getTiltX())}°";
         var10004 = false;
         var10005 = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1184622271, "CC(remember):PosterScreen.kt#9igjgp");
         `propagateMinConstraints$iv` = `$composer`.changedInstance(`$c`);
         `$i$f$getDp` = `$composer`.rememberedValue();
         if (!`propagateMinConstraints$iv` && `$i$f$getDp` != Composer.Companion.getEmpty()) {
            var10006 = `$i$f$getDp`;
         } else {
            val var127: Function1 = PosterScreenKt::CardGroup$lambda$0$3$0;
            var10000 = "Miring tegak";
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var127);
            var10006 = var127;
         }

         `modifier$iv` = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var10000, var10001, var10002, var10003, var10004, var10005, `modifier$iv`, `$composer`, 6, 48);
         var10000 = "Angkat";
         var10001 = pose.getLift();
         var10002 = RangesKt.rangeTo(0.0F, 1.0F);
         var10003 = "${MathKt.roundToInt(pose.getLift() * (float)100)}%";
         var10004 = false;
         var10005 = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1184617440, "CC(remember):PosterScreen.kt#9igjgp");
         `propagateMinConstraints$iv` = `$composer`.changedInstance(`$c`);
         `$i$f$getDp` = `$composer`.rememberedValue();
         if (!`propagateMinConstraints$iv` && `$i$f$getDp` != Composer.Companion.getEmpty()) {
            var10006 = `$i$f$getDp`;
         } else {
            val var128: Function1 = PosterScreenKt::CardGroup$lambda$0$4$0;
            var10000 = "Angkat";
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var128);
            var10006 = var128;
         }

         `modifier$iv` = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var10000, var10001, var10002, var10003, var10004, var10005, `modifier$iv`, `$composer`, 24582, 32);
         val var58: Modifier = PaddingKt.padding-qDBjuR0(
            Modifier.Companion as Modifier,
            Dp.constructor-impl((float)14),
            Dp.constructor-impl((float)4),
            Dp.constructor-impl((float)14),
            Dp.constructor-impl((float)14)
         );
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
         );
         val var100: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
         val `$changed$iv$iv`: Int = 112 and 0 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
         val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var58);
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
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var100, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
         val `$changedx`: Int = 6 or 112 and 0 shr 6;
         val `$this$CardGroup_u24lambda_u240_u245`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1305717759, "C456@23317L20,456@23292L46:PosterScreen.kt#jtpkeh");
         var10000 = "Atur ulang kartu";
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1897543496, "CC(remember):PosterScreen.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$c`) or `$composer`.changed(`$sel`);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         val var140: Any;
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var140 = `it$ivx`;
         } else {
            val var139: Function0 = PosterScreenKt::CardGroup$lambda$0$5$0$0;
            var10000 = "Atur ulang kartu";
            `$composer`.updateRememberedValue(var139);
            var140 = var139;
         }

         val var44: Function0 = var140 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Pill(var10000, var44, null, null, false, false, false, `$composer`, 6, 124);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         `$composer`.endNode();
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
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

fun `CardGroup$lambda$1`(`$c`: PosterController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   CardGroup(`$c`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `BackgroundGroup$lambda$0$0$0`(`$state`: PosterState, it: Float): Unit {
   `$state`.setDim(it);
   return Unit.INSTANCE;
}

fun `BackgroundGroup$lambda$0$1$0`(`$state`: PosterState, it: Float): Unit {
   `$state`.setBlur(it);
   return Unit.INSTANCE;
}

fun `BackgroundGroup$lambda$0$2$0`(`$state`: PosterState, it: Float): Unit {
   `$state`.setGlow(it);
   return Unit.INSTANCE;
}

fun `BackgroundGroup$lambda$0$3$0$0$0`(`$state`: PosterState): Unit {
   `$state`.setGlowTint-Y2TPw74(null);
   return Unit.INSTANCE;
}

fun `BackgroundGroup$lambda$0$3$0$1$0$0`(`$state`: PosterState, `$color`: Long): Unit {
   `$state`.setGlowTint-Y2TPw74(Color.box-impl(`$color`));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1032636476, startOffset = 24715, endOffset = 24942)
fun `BackgroundGroup$lambda$0$3$0`(`$state`: PosterState, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C483@24774L25,483@24733L66,*484@24900L26,484@24855L71:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1032636476, `$changed`, -1, "com.auralys.desktop.poster.BackgroundGroup.<anonymous>.<anonymous>.<anonymous> (PosterScreen.kt:483)"
         );
      }

      var var10000: java.lang.String = "Otomatis";
      val var10001: Boolean = `$state`.getGlowTint-QN2ZGVo() == null;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 226209973, "CC(remember):PosterScreen.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(`$state`);
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var10002 = `it$iv`;
      } else {
         val var28: Function0 = PosterScreenKt::BackgroundGroup$lambda$0$3$0$0$0;
         var10000 = "Otomatis";
         `$composer`.updateRememberedValue(var28);
         var10002 = var28;
      }

      val `$this$forEach$iv`: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Chip(var10000, var10001, `$this$forEach$iv`, `$composer`, 6);

      for (Object element$iv : var29) {
         val var34: java.lang.String = (var31 as Pair).component1() as java.lang.String;
         val color: Long = ((var31 as Pair).component2() as Color).unbox-impl();
         var10000 = var34;
         var var36: Long = color;
         var10002 = `$state`.getGlowTint-QN2ZGVo();
         val var38: Boolean = var10002 != null && Color.equals-impl0(var10002.unbox-impl(), color);
         ComposerKt.sourceInformationMarkerStart(`$composer`, -52262627, "CC(remember):PosterScreen.kt#9igjgp");
         val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(color);
         val `it$ivx`: Any = `$composer`.rememberedValue();
         val var10003: Any;
         if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
            var10003 = `it$ivx`;
         } else {
            val var23: Function0 = PosterScreenKt::BackgroundGroup$lambda$0$3$0$1$0$0;
            var10000 = var34;
            var36 = color;
            `$composer`.updateRememberedValue(var23);
            var10003 = var23;
         }

         val var25: Function0 = var10003 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         Swatch-3IgeMak(var10000, var36, var38, var25, `$composer`, 0);
      }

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
@FunctionKeyMeta(key = -478726793, startOffset = 24000, endOffset = 24958)
fun `BackgroundGroup$lambda$0`(`$state`: PosterState, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "C477@24095L18,477@24010L103,478@24200L19,478@24122L97,479@24313L19,479@24228L104,480@24341L611:PosterScreen.kt#jtpkeh"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-478726793, `$changed`, -1, "com.auralys.desktop.poster.BackgroundGroup.<anonymous> (PosterScreen.kt:477)");
      }

      var var10000: java.lang.String = "Gelap";
      var var10001: Float = `$state`.getDim();
      var var10002: ClosedFloatingPointRange = RangesKt.rangeTo(0.0F, 0.7F);
      var var10003: java.lang.String = "${MathKt.roundToInt(`$state`.getDim() / 0.7F * (float)100)}%";
      var var10004: Boolean = false;
      var var10005: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -494944343, "CC(remember):PosterScreen.kt#9igjgp");
      var `horizontalAlignment$iv`: Boolean = `$composer`.changedInstance(`$state`);
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      var var10006: Any;
      if (!`horizontalAlignment$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10006 = `$changed$iv`;
      } else {
         val var40: Function1 = PosterScreenKt::BackgroundGroup$lambda$0$0$0;
         var10000 = "Gelap";
         var10004 = false;
         var10005 = false;
         `$composer`.updateRememberedValue(var40);
         var10006 = var40;
      }

      var `modifier$iv`: Function1 = var10006 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SliderRow(var10000, var10001, var10002, var10003, var10004, var10005, `modifier$iv`, `$composer`, 6, 48);
      var10000 = "Kabur";
      var10001 = `$state`.getBlur();
      var10002 = RangesKt.rangeTo(0.0F, 1.0F);
      var10003 = "${MathKt.roundToInt(`$state`.getBlur() * (float)100)}%";
      var10004 = false;
      var10005 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -494940982, "CC(remember):PosterScreen.kt#9igjgp");
      `horizontalAlignment$iv` = `$composer`.changedInstance(`$state`);
      `$changed$iv` = `$composer`.rememberedValue();
      if (!`horizontalAlignment$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10006 = `$changed$iv`;
      } else {
         val var87: Function1 = PosterScreenKt::BackgroundGroup$lambda$0$1$0;
         var10000 = "Kabur";
         var10004 = false;
         var10005 = false;
         `$composer`.updateRememberedValue(var87);
         var10006 = var87;
      }

      `modifier$iv` = var10006 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SliderRow(var10000, var10001, var10002, var10003, var10004, var10005, `modifier$iv`, `$composer`, 6, 48);
      var10000 = "Cahaya kartu";
      var10001 = `$state`.getGlow();
      var10002 = RangesKt.rangeTo(0.0F, 1.0F);
      var10003 = "${MathKt.roundToInt(`$state`.getGlow() * (float)100)}%";
      var10004 = false;
      var10005 = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -494937366, "CC(remember):PosterScreen.kt#9igjgp");
      `horizontalAlignment$iv` = `$composer`.changedInstance(`$state`);
      `$changed$iv` = `$composer`.rememberedValue();
      if (!`horizontalAlignment$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var10006 = `$changed$iv`;
      } else {
         val var88: Function1 = PosterScreenKt::BackgroundGroup$lambda$0$2$0;
         var10000 = "Cahaya kartu";
         var10004 = false;
         var10005 = false;
         `$composer`.updateRememberedValue(var88);
         var10006 = var88;
      }

      `modifier$iv` = var10006 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SliderRow(var10000, var10001, var10002, var10003, var10004, var10005, `modifier$iv`, `$composer`, 6, 48);
      val var44: Modifier = PaddingKt.padding-qDBjuR0(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)12),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)14)
      );
      val var46: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var72: MeasurePolicy = ColumnKt.columnMeasurePolicy(var46, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      val `$changed$iv$iv`: Int = 112 and 48 shl 3;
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
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var72, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$BackgroundGroup_u24lambda_u240_u243`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1065101173, "C481@24503L37,482@24715L227,482@24553L389:PosterScreen.kt#jtpkeh");
      TextKt.Text-Nvy7gAk(
         "Warna cahaya", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 6, 0, 131070
      );
      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
         Alignment.Companion.getCenterVertically(),
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(1032636476, true, PosterScreenKt::BackgroundGroup$lambda$0$3$0, `$composer`, 54) as Function3,
         `$composer`,
         1576368,
         49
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

fun `BackgroundGroup$lambda$1`(`$c`: PosterController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   BackgroundGroup(`$c`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1710315301, startOffset = 25189, endOffset = 25559)
fun `Swatch_3IgeMak$lambda$0`(`$touch`: Touch, `$selected`: Boolean, `$skin`: Skin, `$color`: Long, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C495@25199L354:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1710315301, `$changed`, -1, "com.auralys.desktop.poster.Swatch.<anonymous> (PosterScreen.kt:495)");
      }

      BoxKt.Box(
         BorderKt.border-xT4_qwU(
            BackgroundKt.background-bw27NRU$default(
               ClipKt.clip(
                  PaddingKt.padding-3ABfNKs(
                     BorderKt.border-xT4_qwU(
                        SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)32)).then(`$touch`.getModifier()),
                        Dp.constructor-impl((float)2),
                        if (`$selected`) `$skin`.getInk-0d7_KjU() else Color.Companion.getTransparent-0d7_KjU(),
                        RoundedCornerShapeKt.getCircleShape() as Shape
                     ),
                     Dp.constructor-impl((float)4)
                  ),
                  RoundedCornerShapeKt.getCircleShape() as Shape
               ),
               `$color`,
               null,
               2,
               null
            ),
            Dp.constructor-impl((float)0.8),
            `$skin`.getHairline-0d7_KjU(),
            RoundedCornerShapeKt.getCircleShape() as Shape
         ),
         `$composer`,
         0
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `Swatch_3IgeMak$lambda$1`(
   `$name`: java.lang.String, `$color`: Long, `$selected`: Boolean, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   Swatch-3IgeMak(`$name`, `$color`, `$selected`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$0$0$0`(`$c`: PosterController): Unit {
   chooseStickers(`$c`);
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$1$0$0`(`$c`: PosterController): Unit {
   PosterController.addSticker$default(`$c`, StickerKind.BURUNG, null, 2, null);
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$1$1$0`(`$c`: PosterController): Unit {
   PosterController.addSticker$default(`$c`, StickerKind.KILAU, null, 2, null);
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$2$0$0$0$0$0`(`$c`: PosterController, `$item`: StickerLibItem): Unit {
   `$c`.placeLibrarySticker(`$item`.getKey());
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$2$0$0$0$1$0`(`$c`: PosterController, `$item`: StickerLibItem): Unit {
   `$c`.removeFromLibrary(`$item`.getKey());
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$3$0`(`$c`: PosterController, it: Float): Unit {
   `$c`.setStickerScale((float)Math.pow((double)2.0F, (double)it));
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$4$0`(`$c`: PosterController, it: Float): Unit {
   `$c`.setStickerRotation(it);
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$5$0$0`(`$c`: PosterController): Unit {
   `$c`.flipSticker();
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$5$1$0`(`$c`: PosterController): Unit {
   `$c`.duplicateSticker();
   return Unit.INSTANCE;
}

fun `StickerGroup$lambda$0$5$2$0`(`$c`: PosterController): Unit {
   `$c`.deleteSticker();
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -256183435, startOffset = 28386, endOffset = 28728)
fun `StickerGroup$lambda$0$5`(`$c`: PosterController, `$state`: PosterState, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C546@28419L19,546@28404L62,547@28500L24,547@28483L134,548@28648L21,548@28634L80:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-256183435, `$changed`, -1, "com.auralys.desktop.poster.StickerGroup.<anonymous>.<anonymous> (PosterScreen.kt:546)");
      }

      var var10000: java.lang.String = "Cermin";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1379144088, "CC(remember):PosterScreen.kt#9igjgp");
      val `$this$cache$iv`: Boolean = `$composer`.changedInstance(`$c`);
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var34: Any;
      if (!`$this$cache$iv` && `$i$f$cache` != Composer.Companion.getEmpty()) {
         var34 = `$i$f$cache`;
      } else {
         var34 = PosterScreenKt::StickerGroup$lambda$0$5$0$0;
         var10000 = "Cermin";
         `$composer`.updateRememberedValue(var34);
         var34 = var34;
      }

      val var5: Function0 = var34 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var5, null, FlipKt.getFlip(Rounded.INSTANCE), false, false, false, `$composer`, 6, 116);
      val var16: Boolean = `$state`.getStickers().size() < 30;
      val `$this$cache$ivx`: ImageVector = ContentCopyKt.getContentCopy(Rounded.INSTANCE);
      var10000 = "Gandakan";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1379141491, "CC(remember):PosterScreen.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$c`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var34 = `it$ivx`;
      } else {
         var34 = PosterScreenKt::StickerGroup$lambda$0$5$1$0;
         var10000 = "Gandakan";
         `$composer`.updateRememberedValue(var34);
         var34 = var34;
      }

      val var19: Function0 = var34 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var19, null, `$this$cache$ivx`, false, var16, false, `$composer`, 6, 84);
      val var17: ImageVector = DeleteKt.getDelete(Rounded.INSTANCE);
      var10000 = "Hapus";
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1379136758, "CC(remember):PosterScreen.kt#9igjgp");
      val `invalid$ivxx`: Boolean = `$composer`.changedInstance(`$c`);
      val `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
         var34 = `it$ivxx`;
      } else {
         var34 = PosterScreenKt::StickerGroup$lambda$0$5$2$0;
         var10000 = "Hapus";
         `$composer`.updateRememberedValue(var34);
         var34 = var34;
      }

      val var18: Function0 = var34 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, var18, null, var17, false, false, true, `$composer`, 1572870, 52);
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
@FunctionKeyMeta(key = 2123256254, startOffset = 25700, endOffset = 28744)
fun `StickerGroup$lambda$0`(`$c`: PosterController, `$skin`: Skin, `$state`: PosterState, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C513@25710L376,519@26174L403,524@26586L121:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(2123256254, `$changed`, -1, "com.auralys.desktop.poster.StickerGroup.<anonymous> (PosterScreen.kt:513)");
      }

      var var93: Modifier = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)14),
         Dp.constructor-impl((float)14),
         Dp.constructor-impl((float)20),
         0.0F,
         8,
         null
      );
      val var116: Vertical = Alignment.Companion.getCenterVertically();
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      var `$this$dp$iv`: MeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), var116, `$composer`, 14 and 384 shr 3 or 112 and 384 shr 3);
      var `$changed$iv$iv`: Int = 112 and 384 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var93);
      var `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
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

      var `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `$this$dp$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      var `$changedx`: Int = 6 or 112 and 384 shr 6;
      var `$this$StickerGroup_u24lambda_u240_u242`: RowScope = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1661998655, "C514@25872L22,514@25850L71,515@25934L27,516@25974L102:PosterScreen.kt#jtpkeh");
      var var10000: java.lang.String = "Tambah stiker";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 330708024, "CC(remember):PosterScreen.kt#9igjgp");
      val `$i$f$forEach`: Boolean = `$composer`.changedInstance(`$c`);
      val `element$iv`: Any = `$composer`.rememberedValue();
      var var282: Any;
      if (!`$i$f$forEach` && `element$iv` != Composer.Companion.getEmpty()) {
         var282 = `element$iv`;
      } else {
         var282 = PosterScreenKt::StickerGroup$lambda$0$0$0$0;
         var10000 = "Tambah stiker";
         `$composer`.updateRememberedValue(var282);
         var282 = var282;
      }

      val `$composer$iv`: Function0 = var282 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var10000, `$composer$iv`, null, AddKt.getAdd(Rounded.INSTANCE), false, false, false, `$composer`, 6, 116);
      SpacerKt.Spacer(RowScope.weight$default(`$this$StickerGroup_u24lambda_u240_u242`, Modifier.Companion as Modifier, 1.0F, false, 2, null), `$composer`, 0);
      TextKt.Text-Nvy7gAk(
         "${`$state`.getStickers().size()} dari 30",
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
         T.INSTANCE.getCaption(),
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
      var93 = PaddingKt.padding-qDBjuR0$default(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)14),
         Dp.constructor-impl((float)10),
         Dp.constructor-impl((float)14),
         0.0F,
         8,
         null
      );
      val var106: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
      );
      `$this$dp$iv` = RowKt.rowMeasurePolicy(var106, Alignment.Companion.getTop(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      `$changed$iv$iv` = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$iv` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$iv` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$iv` = ComposedModifierKt.materializeModifier(`$composer`, var93);
      `factory$iv$iv$iv` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$iv` = 6 or 896 and `$changed$iv$iv` shl 6;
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

      `$this$Layout_u24lambda_u240$iv$iv` = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `$this$dp$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      `$changed$iv` = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
      `$changedx` = 6 or 112 and 48 shr 6;
      `$this$StickerGroup_u24lambda_u240_u242` = RowScopeInstance.INSTANCE as RowScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, -1190826127, "C520@26375L36,520@26318L93,521@26480L35,521@26424L91,522@26528L39:PosterScreen.kt#jtpkeh"
      );
      val var272: StickerKind = StickerKind.BURUNG;
      var282 = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)76));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 100135197, "CC(remember):PosterScreen.kt#9igjgp");
      var `invalid$ivx`: Boolean = `$composer`.changedInstance(`$c`);
      var `it$ivx`: Any = `$composer`.rememberedValue();
      var var10002: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var252: Function0 = PosterScreenKt::StickerGroup$lambda$0$1$0$0;
         `$composer`.updateRememberedValue(var252);
         var10002 = var252;
      }

      var var222: Function0 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      StickerButton(var272, (Modifier)var282, var222, `$composer`, 54);
      val var273: StickerKind = StickerKind.KILAU;
      var282 = SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, Dp.constructor-impl((float)76));
      ComposerKt.sourceInformationMarkerStart(`$composer`, 100138556, "CC(remember):PosterScreen.kt#9igjgp");
      `invalid$ivx` = `$composer`.changedInstance(`$c`);
      `it$ivx` = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivx`;
      } else {
         val var253: Function0 = PosterScreenKt::StickerGroup$lambda$0$1$1$0;
         `$composer`.updateRememberedValue(var253);
         var10002 = var253;
      }

      var222 = var10002 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      StickerButton(var273, (Modifier)var282, var222, `$composer`, 54);
      StickerDropZone(
         `$c`,
         RowScope.weight$default(`$this$StickerGroup_u24lambda_u240_u242`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
         `$composer`,
         PosterController.$stable
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      TextKt.Text-Nvy7gAk(
         "Stiker saya",
         PaddingKt.padding-qDBjuR0(
            Modifier.Companion as Modifier,
            Dp.constructor-impl((float)20),
            Dp.constructor-impl((float)14),
            Dp.constructor-impl((float)20),
            Dp.constructor-impl((float)8)
         ),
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
         6,
         0,
         131068
      );
      if (`$c`.getLibrary().isEmpty()) {
         `$composer`.startReplaceGroup(1944745252);
         ComposerKt.sourceInformation(`$composer`, "526@26755L128");
         TextKt.Text-Nvy7gAk(
            "Belum ada.",
            PaddingKt.padding-qDBjuR0$default(
               Modifier.Companion as Modifier, Dp.constructor-impl((float)20), 0.0F, Dp.constructor-impl((float)20), Dp.constructor-impl((float)14), 2, null
            ),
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
            54,
            0,
            131064
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1944905243);
         ComposerKt.sourceInformation(`$composer`, "529@26992L578");
         var93 = PaddingKt.padding-qDBjuR0$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Dp.constructor-impl((float)14),
            0.0F,
            Dp.constructor-impl((float)14),
            Dp.constructor-impl((float)14),
            2,
            null
         );
         val var112: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical;
         ComposerKt.sourceInformationMarkerStart(
            `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
         );
         `$this$dp$iv` = ColumnKt.columnMeasurePolicy(var112, Alignment.Companion.getStart(), `$composer`, 14 and 54 shr 3 or 112 and 54 shr 3);
         `$changed$iv$iv` = 112 and 54 shl 3;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
         `compositeKeyHash$iv$iv` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
         `localMap$iv$iv` = `$composer`.getCurrentCompositionLocalMap();
         `materialized$iv$iv` = ComposedModifierKt.materializeModifier(`$composer`, var93);
         `factory$iv$iv$iv` = ComposeUiNode.Companion.getConstructor();
         `$changed$iv$iv$iv` = 6 or 896 and `$changed$iv$iv` shl 6;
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

         `$this$Layout_u24lambda_u240$iv$iv` = Updater.constructor-impl(`$composer`);
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `$this$dp$iv`, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
         Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
         Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
         `$changed$iv` = 14 and `$changed$iv$iv$iv` shr 6;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
         `$changedx` = 6 or 112 and 54 shr 6;
         val `$composerx`: Composer = `$composer`;
         val var218: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 634145231, "C:PosterScreen.kt#jtpkeh");
         `$composer`.startReplaceGroup(-1780658369);
         ComposerKt.sourceInformation(`$composer`, "*531@27202L336");

         for (Object element$ivx : var225) {
            `it$ivx` = `element$ivx` as java.util.List;
            val var244: Horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo"
            );
            val `modifier$iv`: Modifier = Modifier.Companion as Modifier;
            val `measurePolicy$ivx`: MeasurePolicy = RowKt.rowMeasurePolicy(
               var244, Alignment.Companion.getTop(), `$composerx`, 14 and 48 shr 3 or 112 and 48 shr 3
            );
            val `$changed$iv$ivx`: Int = 112 and 48 shl 3;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
            );
            val `compositeKeyHash$iv$ivx`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composerx`, 0));
            val `localMap$iv$ivx`: CompositionLocalMap = `$composerx`.getCurrentCompositionLocalMap();
            val `materialized$iv$ivx`: Modifier = ComposedModifierKt.materializeModifier(`$composerx`, `modifier$iv`);
            val `factory$iv$iv$ivx`: Function0 = ComposeUiNode.Companion.getConstructor();
            val `$changed$iv$iv$ivx`: Int = 6 or 896 and `$changed$iv$ivx` shl 6;
            ComposerKt.sourceInformationMarkerStart(
               `$composerx`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
            );
            if (`$composerx`.getApplier() !is Applier) {
               ComposablesKt.invalidApplier();
            }

            `$composerx`.startReusableNode();
            if (`$composerx`.getInserting()) {
               `$composerx`.createNode(`factory$iv$iv$ivx`);
            } else {
               `$composerx`.useNode();
            }

            val `$this$Layout_u24lambda_u240$iv$ivx`: Composer = Updater.constructor-impl(`$composerx`);
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `measurePolicy$ivx`, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `localMap$iv$ivx`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `compositeKeyHash$iv$ivx`, ComposeUiNode.Companion.getSetCompositeKeyHash());
            Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$ivx`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
            Updater.set-impl(`$this$Layout_u24lambda_u240$iv$ivx`, `materialized$iv$ivx`, ComposeUiNode.Companion.getSetModifier());
            val `$changed$ivx`: Int = 14 and `$changed$iv$iv$ivx` shr 6;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            val `$changedxx`: Int = 6 or 112 and 48 shr 6;
            val `$composerxx`: Composer = `$composerx`;
            val `$this$StickerGroup_u24lambda_u240_u242_u240_u240`: RowScope = RowScopeInstance.INSTANCE as RowScope;
            ComposerKt.sourceInformationMarkerStart(`$composerx`, -1287009814, "C:PosterScreen.kt#jtpkeh");
            `$composerx`.startReplaceGroup(-1426989720);
            ComposerKt.sourceInformation(`$composerx`, "*532@27355L35,532@27403L33,532@27306L131");

            val `$this$forEach$iv`: java.lang.Iterable;
            for (Object element$ivxx : $this$forEach$iv) {
               val item: StickerLibItem = `element$ivxx` as StickerLibItem;
               var var275: StickerLibItem = `element$ivxx` as StickerLibItem;
               var282 = RowScope.weight$default(`$this$StickerGroup_u24lambda_u240_u242_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null);
               ComposerKt.sourceInformationMarkerStart(`$composerxx`, 1943857370, "CC(remember):PosterScreen.kt#9igjgp");
               var `invalid$ivxx`: Boolean = `$composerxx`.changedInstance(`$c`) or `$composerxx`.changedInstance(item);
               var `it$ivxx`: Any = `$composerxx`.rememberedValue();
               if (!`invalid$ivxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
                  var10002 = `it$ivxx`;
               } else {
                  val var82: Function0 = PosterScreenKt::StickerGroup$lambda$0$2$0$0$0$0$0;
                  var275 = item;
                  `$composerxx`.updateRememberedValue(var82);
                  var10002 = var82;
               }

               var var84: Function0 = var10002 as Function0;
               ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
               var10002 = var84;
               ComposerKt.sourceInformationMarkerStart(`$composerxx`, 1943858904, "CC(remember):PosterScreen.kt#9igjgp");
               `invalid$ivxx` = `$composerxx`.changedInstance(`$c`) or `$composerxx`.changedInstance(item);
               `it$ivxx` = `$composerxx`.rememberedValue();
               val var298: Any;
               if (!`invalid$ivxx` && `it$ivxx` != Composer.Companion.getEmpty()) {
                  var298 = `it$ivxx`;
               } else {
                  val var85: Function0 = PosterScreenKt::StickerGroup$lambda$0$2$0$0$0$1$0;
                  var10002 = var84;
                  `$composerxx`.updateRememberedValue(var85);
                  var298 = var85;
               }

               var84 = var298 as Function0;
               ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
               LibraryTile(var275, (Modifier)var282, (Function0<Unit>)var10002, var84, `$composerxx`, StickerLibItem.$stable);
            }

            `$composerxx`.endReplaceGroup();
            `$composerxx`.startReplaceGroup(-1426984187);
            ComposerKt.sourceInformation(`$composerxx`, "*533@27487L27");
            val var255: Int = 4 - `it$ivx`.size();

            for (int var256 = 0; var256 < var255; var256++) {
               SpacerKt.Spacer(
                  RowScope.weight$default(`$this$StickerGroup_u24lambda_u240_u242_u240_u240`, Modifier.Companion as Modifier, 1.0F, false, 2, null),
                  `$composerxx`,
                  0
               );
            }

            `$composerxx`.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(`$composerxx`);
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
         `$composer`.endReplaceGroup();
      }

      val var102: Int = `$state`.getSelectedSticker();
      if (0 > var102 || var102 >= (`$state`.getStickers() as java.util.Collection).size()) {
         `$composer`.startReplaceGroup(1946708420);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1945672462);
         ComposerKt.sourceInformation(`$composer`, "541@27712L90,543@28008L33,543@27928L113,544@28146L28,544@28054L120,545@28386L342,545@28187L541");
         val var114: PosterSticker = `$state`.getStickers().get(var102) as PosterSticker;
         BoxKt.Box(
            BackgroundKt.background-bw27NRU$default(
               SizeKt.height-3ABfNKs(
                  SizeKt.fillMaxWidth$default(
                     PaddingKt.padding-qDBjuR0$default(Modifier.Companion as Modifier, Dp.constructor-impl((float)20), 0.0F, 0.0F, 0.0F, 14, null),
                     0.0F,
                     1,
                     null
                  ),
                  Dp.constructor-impl((float)1)
               ),
               `$skin`.getHairline-0d7_KjU(),
               null,
               2,
               null
            ),
            `$composer`,
            0
         );
         var10000 = "Ukuran";
         val var290: Float = MathKt.log2(var114.getScale());
         var10002 = RangesKt.rangeTo(-2.0F, 2.0F);
         var var300: java.lang.String = "${MathKt.roundToInt(var114.getScale() * (float)100)}%";
         var var10004: Boolean = false;
         var var10005: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 339868383, "CC(remember):PosterScreen.kt#9igjgp");
         var `invalid$ivxxx`: Boolean = `$composer`.changedInstance(`$c`);
         `$this$dp$iv` = (MeasurePolicy)`$composer`.rememberedValue();
         var var10006: Any;
         if (!`invalid$ivxxx` && `$this$dp$iv` != Composer.Companion.getEmpty()) {
            var10006 = `$this$dp$iv`;
         } else {
            val var92: Function1 = PosterScreenKt::StickerGroup$lambda$0$3$0;
            var10000 = "Ukuran";
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var92);
            var10006 = var92;
         }

         val var126: Function1 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var10000, var290, (ClosedFloatingPointRange<java.lang.Float>)var10002, var300, var10004, var10005, var126, `$composer`, 6, 48);
         var10000 = "Putar";
         val var291: Float = var114.getRotation();
         var10002 = RangesKt.rangeTo(-180.0F, 180.0F);
         var300 = "${MathKt.roundToInt(var114.getRotation())}°";
         var10004 = false;
         var10005 = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 339872794, "CC(remember):PosterScreen.kt#9igjgp");
         `invalid$ivxxx` = `$composer`.changedInstance(`$c`);
         `$this$dp$iv` = (MeasurePolicy)`$composer`.rememberedValue();
         if (!`invalid$ivxxx` && `$this$dp$iv` != Composer.Companion.getEmpty()) {
            var10006 = `$this$dp$iv`;
         } else {
            val var271: Function1 = PosterScreenKt::StickerGroup$lambda$0$4$0;
            var10000 = "Putar";
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var271);
            var10006 = var271;
         }

         val var127: Function1 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var10000, var291, (ClosedFloatingPointRange<java.lang.Float>)var10002, var300, var10004, var10005, var127, `$composer`, 24582, 32);
         FlowLayoutKt.FlowRow(
            PaddingKt.padding-qDBjuR0(
               SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
               Dp.constructor-impl((float)14),
               Dp.constructor-impl((float)6),
               Dp.constructor-impl((float)14),
               Dp.constructor-impl((float)14)
            ),
            Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
            Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
            null,
            0,
            0,
            ComposableLambdaKt.rememberComposableLambda(-256183435, true, PosterScreenKt::StickerGroup$lambda$0$5, `$composer`, 54) as Function3,
            `$composer`,
            1573296,
            56
         );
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

fun `StickerGroup$lambda$1`(`$c`: PosterController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StickerGroup(`$c`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StickerButton$lambda$1`(`$kind`: StickerKind, `$modifier`: Modifier, `$onClick`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StickerButton(`$kind`, `$modifier`, `$onClick`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `StickerDropZone$lambda$0$0`(`$c`: PosterController): Unit {
   chooseStickers(`$c`);
   return Unit.INSTANCE;
}

fun `StickerDropZone$lambda$1$0`(`$line`: Long, `$this$drawBehind`: DrawScope): Unit {
   val inset: Float = `$this$drawBehind`.toPx-0680j_4(Dp.constructor-impl((float)1.5));
   val var10002: Long = Offset.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(inset) shl 32 or (long)java.lang.Float.floatToRawIntBits(inset) and 4294967295L
   );
   val var10003: Long = Size.constructor-impl(
      (long)java.lang.Float.floatToRawIntBits(java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() shr 32)) - inset * (float)2) shl 32 or (long)java.lang.Float.floatToRawIntBits(
         java.lang.Float.intBitsToFloat((int)(`$this$drawBehind`.getSize-NH-jbRc() and 4294967295L)) - inset * (float)2
      ) and 4294967295L
   );
   val var17: Float = `$this$drawBehind`.toPx-0680j_4(Dp.constructor-impl((float)12));
   DrawScope.drawRoundRect-u-Aw5IA$default(
      `$this$drawBehind`,
      `$line`,
      var10002,
      var10003,
      CornerRadius.constructor-impl((long)java.lang.Float.floatToRawIntBits(var17) shl 32 or (long)java.lang.Float.floatToRawIntBits(var17) and 4294967295L),
      (
         new Stroke(
            `$this$drawBehind`.toPx-0680j_4(Dp.constructor-impl((float)1.5)),
            0.0F,
            0,
            0,
            Companion.dashPathEffect$default(
               PathEffect.Companion,
               new float[]{`$this$drawBehind`.toPx-0680j_4(Dp.constructor-impl((float)7)), `$this$drawBehind`.toPx-0680j_4(Dp.constructor-impl((float)6))},
               0.0F,
               2,
               null
            ),
            14,
            null
         )
      ) as DrawStyle,
      0.0F,
      null,
      0,
      224,
      null
   );
   return Unit.INSTANCE;
}

fun `StickerDropZone$lambda$2$0`(`$c`: PosterController, it: Boolean): Unit {
   `$c`.setStickerDropHover(it);
   return Unit.INSTANCE;
}

fun `StickerDropZone$lambda$3$0`(`$c`: PosterController, files: java.util.List): Unit {
   `$c`.importStickers(files);
   return Unit.INSTANCE;
}

fun `StickerDropZone$lambda$5`(`$c`: PosterController, `$modifier`: Modifier, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   StickerDropZone(`$c`, `$modifier`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `LibraryTile$lambda$1`(
   `$item`: StickerLibItem, `$modifier`: Modifier, `$onPlace`: Function0, `$onRemove`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int
): Unit {
   LibraryTile(`$item`, `$modifier`, `$onPlace`, `$onRemove`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `CardStyleGroup$lambda$0$0$0$0$0$0`(`$state`: PosterState, `$m`: CardMaterial): Unit {
   PosterStyleEdit.INSTANCE.setMaterial(`$state`, `$m`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -255029291, startOffset = 32872, endOffset = 33030)
fun `CardStyleGroup$lambda$0$0$0`(`$state`: PosterState, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*623@32973L41,623@32926L88:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            -255029291, `$changed`, -1, "com.auralys.desktop.poster.CardStyleGroup.<anonymous>.<anonymous>.<anonymous> (PosterScreen.kt:623)"
         );
      }

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val m: CardMaterial = `element$iv` as CardMaterial;
         val var10000: java.lang.String = (`element$iv` as CardMaterial).getLabel();
         val var10001: Boolean = PosterStyleEdit.INSTANCE.isLit(`$state`, `element$iv` as CardMaterial);
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1290457388, "CC(remember):PosterScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(m.ordinal());
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var18: Function0 = PosterScreenKt::CardStyleGroup$lambda$0$0$0$0$0$0;
            `$composer`.updateRememberedValue(var18);
            var10002 = var18;
         }

         val var20: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var10001, var20, `$composer`, 0);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `CardStyleGroup$lambda$0$1$0$0`(`$state`: PosterState, `$s`: CardSlider, it: Float): Unit {
   PosterStyleEdit.INSTANCE.setSlider(`$state`, `$s`, it);
   return Unit.INSTANCE;
}

fun `CardStyleGroup$lambda$0$2$0$0`(`$state`: PosterState, `$s`: ShadowSlider, it: Float): Unit {
   PosterStyleEdit.INSTANCE.setSlider(`$state`, `$s`, it);
   return Unit.INSTANCE;
}

fun `CardStyleGroup$lambda$0$3$0`(`$state`: PosterState, it: Float): Unit {
   PosterStyleEdit.INSTANCE.setShadowAngle(`$state`, it);
   return Unit.INSTANCE;
}

fun `CardStyleGroup$lambda$0$4$0$0$0`(`$state`: PosterState, `$t`: ShadowTone): Unit {
   PosterStyleEdit.INSTANCE.setShadowTone(`$state`, `$t`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 868143967, startOffset = 33944, endOffset = 34084)
fun `CardStyleGroup$lambda$0$4`(`$state`: PosterState, `$this$FlowRow`: FlowRowScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C*637@34029L43,637@33992L80:PosterScreen.kt#jtpkeh");
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(868143967, `$changed`, -1, "com.auralys.desktop.poster.CardStyleGroup.<anonymous>.<anonymous> (PosterScreen.kt:637)");
      }

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val t: ShadowTone = `element$iv` as ShadowTone;
         val var10000: java.lang.String = (`element$iv` as ShadowTone).getLabel();
         val var10001: Boolean = `$state`.getShadowTone() === `element$iv` as ShadowTone;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -1036826949, "CC(remember):PosterScreen.kt#9igjgp");
         val `invalid$iv`: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(t.ordinal());
         val `it$iv`: Any = `$composer`.rememberedValue();
         val var10002: Any;
         if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
            var10002 = `it$iv`;
         } else {
            val var18: Function0 = PosterScreenKt::CardStyleGroup$lambda$0$4$0$0$0;
            `$composer`.updateRememberedValue(var18);
            var10002 = var18;
         }

         val var20: Function0 = var10002 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         WidgetsKt.Chip(var10000, var10001, var20, `$composer`, 0);
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `CardStyleGroup$lambda$0$5$0$0`(`$state`: PosterState): Unit {
   PosterStyleEdit.INSTANCE.reset(`$state`);
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1550708934, startOffset = 32549, endOffset = 34245)
fun `CardStyleGroup$lambda$0`(`$state`: PosterState, `$this$Group`: ColumnScope, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(
      `$composer`, "C620@32559L481,630@33269L105,635@33707L45,635@33605L147,636@33944L140,636@33761L323,639@34093L146:PosterScreen.kt#jtpkeh"
   );
   if (`$composer`.shouldExecute((`$changed` and 17) != 16, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1550708934, `$changed`, -1, "com.auralys.desktop.poster.CardStyleGroup.<anonymous> (PosterScreen.kt:620)");
      }

      var var48: Modifier = PaddingKt.padding-qDBjuR0(
         SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)14),
         Dp.constructor-impl((float)20),
         Dp.constructor-impl((float)8)
      );
      val var59: androidx.compose.foundation.layout.Arrangement.Vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)10)) as androidx.compose.foundation.layout.Arrangement.Vertical;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      var var117: MeasurePolicy = ColumnKt.columnMeasurePolicy(var59, Alignment.Companion.getStart(), `$composer`, 14 and 48 shr 3 or 112 and 48 shr 3);
      var `$changed$iv$iv`: Int = 112 and 48 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      var `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      var `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      var `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var48);
      var `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
      var `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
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

      var `$this$Layout_u24lambda_u240$iv$iv`: Composer = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var117, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      var `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      var `$changedx`: Int = 6 or 112 and 48 shr 6;
      val `$this$CardStyleGroup_u24lambda_u240_u245`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1703573091, "C621@32720L29,622@32872L158,622@32762L268:PosterScreen.kt#jtpkeh");
      TextKt.Text-Nvy7gAk(
         "Kaca", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, T.INSTANCE.getTitle(), `$composer`, 6, 0, 131070
      );
      FlowLayoutKt.FlowRow(
         null,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(-255029291, true, PosterScreenKt::CardStyleGroup$lambda$0$0$0, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         57
      );
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.startReplaceGroup(122382938);
      ComposerKt.sourceInformation(`$composer`, "*628@33207L43,628@33147L103");

      for (Object element$iv : var49) {
         val var99: CardSlider = var84 as CardSlider;
         val var118: Float = PosterStyleEdit.INSTANCE.value(`$state`, var84 as CardSlider);
         val var10000: java.lang.String = (var84 as CardSlider).getLabel();
         var var168: Float = var118;
         val var10002: ClosedFloatingPointRange = RangesKt.rangeTo(0.0F, 1.0F);
         val var10003: java.lang.String = "${MathKt.roundToInt(var118 * (float)100)}%";
         var var10004: Boolean = false;
         var var10005: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1047537685, "CC(remember):PosterScreen.kt#9igjgp");
         val `measurePolicy$iv$iv`: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(var99.ordinal());
         val var125: Any = `$composer`.rememberedValue();
         val var10006: Any;
         if (!`measurePolicy$iv$iv` && var125 != Composer.Companion.getEmpty()) {
            var10006 = var125;
         } else {
            val var149: Function1 = PosterScreenKt::CardStyleGroup$lambda$0$1$0$0;
            var168 = var118;
            var10004 = false;
            var10005 = false;
            `$composer`.updateRememberedValue(var149);
            var10006 = var149;
         }

         val var153: Function1 = var10006 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var10000, var168, var10002, var10003, var10004, var10005, var153, `$composer`, 0, 48);
      }

      `$composer`.endReplaceGroup();
      TextKt.Text-Nvy7gAk(
         "Bayangan",
         PaddingKt.padding-qDBjuR0$default(
            Modifier.Companion as Modifier, Dp.constructor-impl((float)20), Dp.constructor-impl((float)14), 0.0F, Dp.constructor-impl((float)0), 4, null
         ),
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
         54,
         0,
         131068
      );
      `$composer`.startReplaceGroup(122393690);
      ComposerKt.sourceInformation(`$composer`, "*633@33543L43,633@33483L103");

      for (Object element$iv : var51) {
         val var100: ShadowSlider = var88 as ShadowSlider;
         val var119: Float = PosterStyleEdit.INSTANCE.value(`$state`, var88 as ShadowSlider);
         val var164: java.lang.String = (var88 as ShadowSlider).getLabel();
         var var170: Float = var119;
         val var176: ClosedFloatingPointRange = RangesKt.rangeTo(0.0F, 1.0F);
         val var178: java.lang.String = "${MathKt.roundToInt(var119 * (float)100)}%";
         var var180: Boolean = false;
         var var182: Boolean = false;
         ComposerKt.sourceInformationMarkerStart(`$composer`, -2068751588, "CC(remember):PosterScreen.kt#9igjgp");
         val var123: Boolean = `$composer`.changedInstance(`$state`) or `$composer`.changed(var100.ordinal());
         val var126: Any = `$composer`.rememberedValue();
         val var184: Any;
         if (!var123 && var126 != Composer.Companion.getEmpty()) {
            var184 = var126;
         } else {
            val var150: Function1 = PosterScreenKt::CardStyleGroup$lambda$0$2$0$0;
            var170 = var119;
            var180 = false;
            var182 = false;
            `$composer`.updateRememberedValue(var150);
            var184 = var150;
         }

         val var154: Function1 = var184 as Function1;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SliderRow(var164, var170, var176, var178, var180, var182, var154, `$composer`, 0, 48);
      }

      `$composer`.endReplaceGroup();
      var var165: java.lang.String = "Arah";
      val var171: Float = `$state`.getShadowAngle();
      val var177: ClosedFloatingPointRange = RangesKt.rangeTo(0.0F, 360.0F);
      val var179: java.lang.String = "${MathKt.roundToInt(`$state`.getShadowAngle())}°";
      var var181: Boolean = false;
      var var183: Boolean = false;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 122403239, "CC(remember):PosterScreen.kt#9igjgp");
      val var76: Boolean = `$composer`.changedInstance(`$state`);
      val var101: Any = `$composer`.rememberedValue();
      val var185: Any;
      if (!var76 && var101 != Composer.Companion.getEmpty()) {
         var185 = var101;
      } else {
         val var47: Function1 = PosterScreenKt::CardStyleGroup$lambda$0$3$0;
         var165 = "Arah";
         var181 = false;
         var183 = false;
         `$composer`.updateRememberedValue(var47);
         var185 = var47;
      }

      val var52: Function1 = var185 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SliderRow(var165, var171, var177, var179, var181, var183, var52, `$composer`, 24582, 32);
      FlowLayoutKt.FlowRow(
         PaddingKt.padding-qDBjuR0$default(
            SizeKt.fillMaxWidth$default(Modifier.Companion as Modifier, 0.0F, 1, null),
            Dp.constructor-impl((float)14),
            Dp.constructor-impl((float)8),
            Dp.constructor-impl((float)14),
            0.0F,
            8,
            null
         ),
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as Horizontal,
         Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)8)) as androidx.compose.foundation.layout.Arrangement.Vertical,
         null,
         0,
         0,
         ComposableLambdaKt.rememberComposableLambda(868143967, true, PosterScreenKt::CardStyleGroup$lambda$0$4, `$composer`, 54) as Function3,
         `$composer`,
         1573296,
         56
      );
      var48 = PaddingKt.padding-qDBjuR0(
         Modifier.Companion as Modifier,
         Dp.constructor-impl((float)14),
         Dp.constructor-impl((float)12),
         Dp.constructor-impl((float)14),
         Dp.constructor-impl((float)14)
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      var117 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      `$changed$iv$iv` = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      `compositeKeyHash$iv$iv` = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      `localMap$iv$iv` = `$composer`.getCurrentCompositionLocalMap();
      `materialized$iv$iv` = ComposedModifierKt.materializeModifier(`$composer`, var48);
      `factory$iv$iv$iv` = ComposeUiNode.Companion.getConstructor();
      `$changed$iv$iv$iv` = 6 or 896 and `$changed$iv$iv` shl 6;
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

      `$this$Layout_u24lambda_u240$iv$iv` = Updater.constructor-impl(`$composer`);
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var117, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      `$changed$iv` = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      `$changedx` = 6 or 112 and 0 shr 6;
      val var158: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -548099164, "C639@34204L32,639@34174L63:PosterScreen.kt#jtpkeh");
      var165 = "Atur ulang gaya kartu";
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1367793632, "CC(remember):PosterScreen.kt#9igjgp");
      val `invalid$ivx`: Boolean = `$composer`.changedInstance(`$state`);
      val `it$ivx`: Any = `$composer`.rememberedValue();
      val var174: Any;
      if (!`invalid$ivx` && `it$ivx` != Composer.Companion.getEmpty()) {
         var174 = `it$ivx`;
      } else {
         val var173: Function0 = PosterScreenKt::CardStyleGroup$lambda$0$5$0$0;
         var165 = "Atur ulang gaya kartu";
         `$composer`.updateRememberedValue(var173);
         var174 = var173;
      }

      val var40: Function0 = var174 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      WidgetsKt.Pill(var165, var40, null, null, false, false, false, `$composer`, 6, 124);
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

fun `CardStyleGroup$lambda$1`(`$c`: PosterController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   CardStyleGroup(`$c`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `SliderRow$lambda$1$0$1$0`(`$onChange`: Function1, `$range`: ClosedFloatingPointRange, `$span`: Float, it: Float): Unit {
   `$onChange`.invoke((`$range`.getStart() as java.lang.Number).floatValue() + it * `$span`);
   return Unit.INSTANCE;
}

fun `SliderRow$lambda$2`(
   `$label`: java.lang.String,
   `$value`: Float,
   `$range`: ClosedFloatingPointRange,
   `$valueText`: java.lang.String,
   `$divider`: Boolean,
   `$enabled`: Boolean,
   `$onChange`: Function1,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   SliderRow(
      `$label`,
      `$value`,
      `$range`,
      `$valueText`,
      `$divider`,
      `$enabled`,
      `$onChange`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `choosePhoto$lambda$0`(`$this_choosePhoto`: PosterController, f: File): Unit {
   if (f != null && !`$this_choosePhoto`.isReleased()) {
      `$this_choosePhoto`.openFiles(CollectionsKt.listOf(f));
   }

   return Unit.INSTANCE;
}

fun `choosePhoto$lambda$1`(msg: java.lang.String): Unit {
   Toasts.show$default(Toasts.INSTANCE, msg, true, null, null, 12, null);
   return Unit.INSTANCE;
}

fun `chooseStickers$lambda$0`(`$this_chooseStickers`: PosterController, files: java.util.List): Unit {
   if (!files.isEmpty() && !`$this_chooseStickers`.isReleased()) {
      `$this_chooseStickers`.importStickers(files);
   }

   return Unit.INSTANCE;
}

fun `chooseStickers$lambda$1`(msg: java.lang.String): Unit {
   Toasts.show$default(Toasts.INSTANCE, msg, true, null, null, 12, null);
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$PreviewSurface$lambda$2`(`$overCard$delegate`: MutableState, var1: Boolean) {
   PreviewSurface$lambda$2(`$overCard$delegate`, var1);
}
