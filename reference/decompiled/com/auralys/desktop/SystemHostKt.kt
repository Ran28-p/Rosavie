
package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.FlowKt

@Composable
@FunctionKeyMeta(key = -203848529, startOffset = 5573, endOffset = 6470)
public fun SystemIntegrationHost(player: PlayerController, quit: () -> Unit) {
   `$composer` = `$composer`.startRestartGroup(-203848529);
   ComposerKt.sourceInformation(`$composer`, "C(SystemIntegrationHost)N(player,quit)142@5670L798,142@5649L819:SystemHost.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(quit)) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-203848529, `$dirty`, -1, "com.auralys.desktop.SystemIntegrationHost (SystemHost.kt:141)");
      }

      val var10000: Unit = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1670063149, "CC(remember):SystemHost.kt#9igjgp");
      val `invalid$iv`: Boolean = ((`$dirty` and 14) == 4 || (`$dirty` and 8) != 0 && `$composer`.changedInstance(player)) or (`$dirty` and 112) == 32;
      val `it$iv`: Any = `$composer`.rememberedValue();
      var var16: Any;
      if (!`invalid$iv` && `it$iv` != Composer.Companion.getEmpty()) {
         var16 = `it$iv`;
      } else {
         var16 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(player, quit, null) {
               Object L$1;
               int label;

               {
                  super(2, `$completionx`);
                  this.$player = `$player`;
                  this.$quit = `$quit`;
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               public final Object invokeSuspend(Object $result) {
                  val `$this$LaunchedEffect`: CoroutineScope = this.L$0 as CoroutineScope;
                  val var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var n: IntRef;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        SystemServices.INSTANCE.start(this.$player, this.$quit);
                        BuildersKt.launch$default(
                           `$this$LaunchedEffect`, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$player, null) {
                              int label;

                              {
                                 super(2, `$completionx`);
                                 this.$player = `$player`;
                              }

                              public final Object invokeSuspend(Object $result) {
                                 val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure(`$result`);
                                       val var10001: Continuation = this as Continuation;
                                       this.label = 1;
                                       if (DelayKt.delay(1200L, var10001) === var2) {
                                          return var2;
                                       }
                                       break;
                                    case 1:
                                       ResultKt.throwOnFailure(`$result`);
                                       break;
                                    case 2:
                                       ResultKt.throwOnFailure(`$result`);
                                       return Unit.INSTANCE;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 val var10000: Flow = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0));
                                 val var3: FlowCollector = <unrepresentable>.INSTANCE;
                                 val var10002: Continuation = this as Continuation;
                                 this.label = 2;
                                 return if (var10000.collect(var3, var10002) === var2) var2 else Unit.INSTANCE;
                              }

                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 return (new <anonymous constructor>(this.$player, `$completion`)) as Continuation<Unit>;
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                 return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              private static final SystemServices.Snap invokeSuspend$lambda$0(PlayerController $player) {
                                 return SystemServices.INSTANCE.snapshot(`$player`);
                              }
                           }) as Function2, 3, null
                        );
                        BuildersKt.launch$default(
                           `$this$LaunchedEffect`,
                           null,
                           null,
                           (
                              new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                                 int label;

                                 {
                                    super(2, `$completion`);
                                 }

                                 public final Object invokeSuspend(Object $result) {
                                    val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure(`$result`);
                                          val var10001: Continuation = this as Continuation;
                                          this.label = 1;
                                          if (DelayKt.delay(6000L, var10001) === var2) {
                                             return var2;
                                          }
                                          break;
                                       case 1:
                                          ResultKt.throwOnFailure(`$result`);
                                          break;
                                       case 2:
                                          ResultKt.throwOnFailure(`$result`);
                                          return Unit.INSTANCE;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    val var10000: CoroutineContext = Dispatchers.getIO() as CoroutineContext;
                                    val var3: Function2 = (
                                       new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                                          int label;

                                          {
                                             super(2, `$completion`);
                                          }

                                          public final Object invokeSuspend(Object $result) {
                                             val `$this$withContext`: CoroutineScope = this.L$0 as CoroutineScope;
                                             IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                             switch (this.label) {
                                                case 0:
                                                   ResultKt.throwOnFailure(`$result`);

                                                   try {
                                                      val var7: Any = Result.constructor-impl(
                                                         Boxing.boxBoolean(
                                                            Autostart.Companion.getReal().repair(Store.INSTANCE.getSettings().getStartMinimized())
                                                         )
                                                      );
                                                   } catch (var6: java.lang.Throwable) {
                                                      val `$this$invokeSuspend_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
                                                   }

                                                   return Unit.INSTANCE;
                                                default:
                                                   throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                             }
                                          }

                                          public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                             val var3x: Function2 = new <anonymous constructor>(`$completion`);
                                             var3x.L$0 = value;
                                             return var3x as Continuation<Unit>;
                                          }

                                          public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                             return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                          }
                                       }
                                    ) as Function2;
                                    val var10002: Continuation = this as Continuation;
                                    this.label = 2;
                                    return if (BuildersKt.withContext(var10000, var3, var10002) === var2) var2 else Unit.INSTANCE;
                                 }

                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
                                 }

                                 public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                    return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                 }
                              }
                           ) as Function2,
                           3,
                           null
                        );
                        n = new IntRef();
                        val var10001: Continuation = this as Continuation;
                        this.L$0 = `$this$LaunchedEffect`;
                        this.L$1 = n;
                        this.label = 1;
                        if (DelayKt.delay(4000L, var10001) === var7) {
                           return var7;
                        }
                        break;
                     case 1:
                        n = this.L$1 as IntRef;
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  val var10: Continuation;
                  do {
                     try {
                        val var10000: SystemServices = SystemServices.INSTANCE;
                        n.element++;
                        var10000.tick(n.element);
                        val var9: Any = Result.constructor-impl(Unit.INSTANCE);
                     } catch (var8: java.lang.Throwable) {
                        val `$this$invokeSuspend_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var8));
                     }

                     var10 = this as Continuation;
                     this.L$0 = `$this$LaunchedEffect`;
                     this.L$1 = n;
                     this.label = 1;
                  } while (DelayKt.delay(4000L, var10) != var7);

                  return var7;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  val var3: Function2 = new <anonymous constructor>(this.$player, this.$quit, `$completion`);
                  var3.L$0 = value;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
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
      var15.updateScope(SystemHostKt::SystemIntegrationHost$lambda$1);
   }
}

fun `SystemIntegrationHost$lambda$1`(`$player`: PlayerController, `$quit`: Function0, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   SystemIntegrationHost(`$player`, `$quit`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
