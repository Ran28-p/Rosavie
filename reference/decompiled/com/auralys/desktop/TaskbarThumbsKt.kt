
package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import java.awt.Window
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.FlowKt

@Composable
@FunctionKeyMeta(key = -2044922101, startOffset = 19269, endOffset = 19931)
public fun ThumbBarHost(window: Window, player: PlayerController) {
   `$composer` = `$composer`.startRestartGroup(-2044922101);
   ComposerKt.sourceInformation(`$composer`, "C(ThumbBarHost)N(window,player)503@19364L565,503@19343L586:TaskbarThumbs.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(window)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-2044922101, `$dirty`, -1, "com.auralys.desktop.ThumbBarHost (TaskbarThumbs.kt:502)");
      }

      val var10000: Unit = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1924886112, "CC(remember):TaskbarThumbs.kt#9igjgp");
      val `invalid$iv`: Boolean = `$composer`.changedInstance(window) or (
         (`$dirty` and 112) == 32 || (`$dirty` and 64) != 0 && `$composer`.changedInstance(player)
      );
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var16: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var16 = `it$iv`;
      } else {
         var16 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(window, player, null) {
               long J$0;
               int I$0;
               int label;

               {
                  super(2, `$completionx`);
                  this.$window = `$window`;
                  this.$player = `$player`;
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               public final Object invokeSuspend(Object $result) {
                  val var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var6: Long;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        var6 = 0L;
                        break;
                     case 1:
                        val ready: Boolean = (boolean)this.I$0;
                        var6 = this.J$0;
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     case 2:
                        var6 = this.J$0;
                        ResultKt.throwOnFailure(`$result`);
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  val var10001: Continuation;
                  do {
                     val var7: Boolean = Store.INSTANCE.getSettings().getThumbBar()
                        && this.$window.isShowing()
                        && !WindowControl.INSTANCE.getHidden()
                        && !WindowActivity.INSTANCE.getMinimized();
                     if (var7 == 0) {
                        var6 = 0L;
                     } else if (var6 == 0L) {
                        var6 = System.nanoTime();
                     }

                     if (var7 != 0 && System.nanoTime() - var6 >= 6000000000L) {
                        ThumbBarService.INSTANCE.start(this.$window, this.$player, ThumbBarService.INSTANCE.snapshot(this.$player));
                        val var10000: Flow = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0));
                        val var8: FlowCollector = <unrepresentable>.INSTANCE;
                        val var10002: Continuation = this as Continuation;
                        this.J$0 = var6;
                        this.label = 2;
                        if (var10000.collect(var8, var10002) === var5) {
                           return var5;
                        }

                        return Unit.INSTANCE;
                     }

                     var10001 = this as Continuation;
                     this.J$0 = var6;
                     this.I$0 = var7;
                     this.label = 1;
                  } while (DelayKt.delay(500L, var10001) != var5);

                  return var5;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$window, this.$player, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               private static final ThumbState invokeSuspend$lambda$0(PlayerController $player) {
                  return ThumbBarService.INSTANCE.snapshot(`$player`);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var16);
         var16 = var16;
      }

      val var5: Function2 = var16 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var5, `$composer`, 6);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var15: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var15 != null) {
      var15.updateScope(TaskbarThumbsKt::ThumbBarHost$lambda$1);
   }
}

fun `ThumbBarHost$lambda$1`(`$window`: Window, `$player`: PlayerController, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ThumbBarHost(`$window`, `$player`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
