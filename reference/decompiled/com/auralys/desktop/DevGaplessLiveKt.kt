package com.auralys.desktop

import com.metrolist.innertube.YouTube
import com.metrolist.innertube.YouTube.SearchFilter
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.pages.SearchResult
import java.io.File
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Ref.IntRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt

public fun gaplessLiveTest(fade: Boolean) {
   BuildersKt.runBlockingK$default(
      null,
      (
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(fade, null) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            {
               super(2, `$completionx`);
               this.$fade = `$fade`;
            }

            public final Object invokeSuspend(Object $result) {
               var player: PlayerController;
               var failures: IntRef;
               var everLoadingAfterStart: IntRef;
               label139: {
                  var var15: Any;
                  var var16: CoroutineScope;
                  var var17: java.util.List;
                  var var23: IntRef;
                  label123: {
                     var var10000: Any;
                     label115: {
                        var15 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              System.setProperty(
                                 "auralys.data", new File(System.getProperty("java.io.tmpdir"), "auralys-gaplesslive-${System.nanoTime()}").getPath()
                              );
                              WinTune.INSTANCE.init();
                              System.out
                                 .println("=== Auralys gapless live test (${if (this.$fade) "crossfade 4 s" else "gapless"}), three real songs, silent ===");
                              if (this.$fade) {
                                 Store.INSTANCE.update(<unrepresentable>::invokeSuspend$lambda$0);
                              }

                              Engine.INSTANCE.syncPrefs();
                              var16 = CoroutineScopeKt.CoroutineScope(
                                 SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)
                              );
                              player = new PlayerController(var16);
                              player.changeVolume(0.0F);
                              var10000 = Backend.INSTANCE;
                              val var10001: Continuation = this as Continuation;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(var16);
                              this.L$1 = player;
                              this.label = 1;
                              if (((Backend)var10000).await(var10001) === var15) {
                                 return var15;
                              }
                              break;
                           case 1:
                              player = this.L$1 as PlayerController;
                              var16 = this.L$0 as CoroutineScope;
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           case 2:
                              player = this.L$1 as PlayerController;
                              var16 = this.L$0 as CoroutineScope;
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = (SearchResult)(`$result` as Result).unbox-impl();
                              break label115;
                           case 3:
                              var23 = this.L$5 as IntRef;
                              everLoadingAfterStart = this.L$4 as IntRef;
                              failures = this.L$3 as IntRef;
                              var17 = this.L$2 as java.util.List;
                              player = this.L$1 as PlayerController;
                              var16 = this.L$0 as CoroutineScope;
                              ResultKt.throwOnFailure(`$result`);
                              break label123;
                           case 4:
                              var23 = this.L$5 as IntRef;
                              everLoadingAfterStart = this.L$4 as IntRef;
                              failures = this.L$3 as IntRef;
                              var17 = this.L$2 as java.util.List;
                              player = this.L$1 as PlayerController;
                              var16 = this.L$0 as CoroutineScope;
                              ResultKt.throwOnFailure(`$result`);
                              break label139;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var10000 = YouTube.INSTANCE;
                        val var10002: java.lang.String = SearchFilter.Companion.getFILTER_SONG-QembvnQ();
                        val var10004: Continuation = this as Continuation;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(var16);
                        this.L$1 = player;
                        this.label = 2;
                        var10000 = (SearchResult)YouTube.search-MVsJJCw$default((YouTube)var10000, "coldplay", var10002, false, var10004, 4, null);
                        if (var10000 === var15) {
                           return var15;
                        }
                     }

                     var10000 = if (Result.isFailure-impl(var10000)) null else var10000;
                     var var31: java.util.List = if (var10000 != null) var10000.getItems() else null;
                     if (var31 == null) {
                        var31 = CollectionsKt.emptyList();
                     }

                     val var18: java.lang.Iterable = var31;
                     var `destination$iv$iv`: java.util.Collection = new ArrayList();

                     for (Object element$iv$iv : var18) {
                        if (`element$iv$iv` is SongItem) {
                           `destination$iv$iv`.add(`element$iv$iv`);
                        }
                     }

                     val var19: java.lang.Iterable = `destination$iv$iv` as java.util.List;
                     `destination$iv$iv` = new ArrayList();

                     for (Object element$iv$ivx : var19) {
                        val var32: Int = (`element$iv$ivx` as SongItem).getDuration();
                        val var14: Int = (int)(var32 ?: 0);
                        if (90 <= var14 && var14 < 401) {
                           `destination$iv$iv`.add(`element$iv$ivx`);
                        }
                     }

                     var17 = CollectionsKt.take(`destination$iv$iv` as java.util.List, 3);
                     if (var17.size() < 3) {
                        System.out.println("not enough search results");
                        System.exit(1);
                        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                     }

                     System.out
                        .println(
                           "queue: ${CollectionsKt.joinToString$default(var17, " | ", null, null, 0, null, <unrepresentable>::invokeSuspend$lambda$2, 30, null)}"
                        );
                     player.play(var17, 0);
                     failures = new IntRef();
                     everLoadingAfterStart = new IntRef();
                     var23 = new IntRef();
                     val var10003: Boolean = this.$fade;
                     val var10007: Continuation = this as Continuation;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(var16);
                     this.L$1 = player;
                     this.L$2 = var17;
                     this.L$3 = failures;
                     this.L$4 = everLoadingAfterStart;
                     this.L$5 = var23;
                     this.label = 3;
                     if (invokeSuspend$transition(failures, var17, player, var10003, everLoadingAfterStart, var23, 0, var10007) === var15) {
                        return var15;
                     }
                  }

                  val var33: Boolean = this.$fade;
                  val var34: Continuation = this as Continuation;
                  this.L$0 = SpillingKt.nullOutSpilledVariable(var16);
                  this.L$1 = player;
                  this.L$2 = SpillingKt.nullOutSpilledVariable(var17);
                  this.L$3 = failures;
                  this.L$4 = everLoadingAfterStart;
                  this.L$5 = SpillingKt.nullOutSpilledVariable(var23);
                  this.label = 4;
                  if (invokeSuspend$transition(failures, var17, player, var33, everLoadingAfterStart, var23, 1, var34) === var15) {
                     return var15;
                  }
               }

               System.out.println("--- report ---");
               System.out.println("sound-card underruns (buffer ran dry): ${Engine.INSTANCE.getUnderruns()}");
               System.out.println("final: index=${player.getIndex()} playing=${player.getPlaying()} error=${player.getError()}");
               System.out
                  .println(
                     if (failures.element == 0 && everLoadingAfterStart.element == 0 && player.getError() == null)
                        "GAPLESS LIVE TEST PASS"
                        else
                        "GAPLESS LIVE TEST FAIL (failures=${failures.element}, not gapless=${everLoadingAfterStart.element})"
                  );
               player.shutdown();
               Engine.INSTANCE.stop();
               System.exit(if (failures.element == 0 && everLoadingAfterStart.element == 0) 0 else 1);
               throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$fade, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            private static final Object invokeSuspend$waitFor(
               java.lang.String what, long ms, Function0<java.lang.Boolean> cond, Continuation<? super java.lang.Boolean> $completionx
            ) {
               var `$continuation`: Continuation;
               label37: {
                  if (`$completionx` is <unrepresentable>) {
                     `$continuation` = `$completionx` as <unrepresentable>;
                     if (((`$completionx` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
                        `$continuation`.label -= Integer.MIN_VALUE;
                        break label37;
                     }
                  }

                  `$continuation` = new ContinuationImpl(`$completionx`) {
                     Object L$0;
                     Object L$1;
                     long J$0;
                     long J$1;
                     int label;

                     {
                        super(`$completion`);
                     }

                     public final Object invokeSuspend(Object $result) {
                        this.result = `$result`;
                        this.label |= Integer.MIN_VALUE;
                        return <unrepresentable>.access$invokeSuspend$waitFor(null, 0L, null, this as Continuation);
                     }
                  };
               }

               val `$result`: Any = `$continuation`.result;
               val var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var end: Long;
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     end = System.currentTimeMillis() + ms;
                     break;
                  case 1:
                     end = `$continuation`.J$1;
                     ms = `$continuation`.J$0;
                     cond = `$continuation`.L$1 as Function0;
                     what = `$continuation`.L$0 as java.lang.String;
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               while (System.currentTimeMillis() < end) {
                  if (cond.invoke() as java.lang.Boolean) {
                     return Boxing.boxBoolean(true);
                  }

                  `$continuation`.L$0 = what;
                  `$continuation`.L$1 = cond;
                  `$continuation`.J$0 = ms;
                  `$continuation`.J$1 = end;
                  `$continuation`.label = 1;
                  if (DelayKt.delay(50L, `$continuation`) === var9) {
                     return var9;
                  }
               }

               System.out.println("  timeout waiting for $what");
               return Boxing.boxBoolean(false);
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            private static final Object invokeSuspend$transition(
               IntRef failures,
               java.util.List<SongItem> songs,
               PlayerController player,
               boolean $fade,
               IntRef everLoadingAfterStart,
               IntRef everPaused,
               int from,
               Continuation<? super Unit> $completionx
            ) {
               var `$continuation`: Continuation;
               label127: {
                  if (`$completionx` is <unrepresentable>) {
                     `$continuation` = `$completionx` as <unrepresentable>;
                     if (((`$completionx` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
                        `$continuation`.label -= Integer.MIN_VALUE;
                        break label127;
                     }
                  }

                  `$continuation` = new ContinuationImpl(`$completionx`) {
                     Object L$0;
                     Object L$1;
                     Object L$2;
                     Object L$3;
                     Object L$4;
                     Object L$5;
                     boolean Z$0;
                     int I$0;
                     int I$1;
                     int I$2;
                     long J$0;
                     long J$1;
                     long J$2;
                     long J$3;
                     long J$4;
                     int label;

                     {
                        super(`$completion`);
                     }

                     public final Object invokeSuspend(Object $result) {
                        this.result = `$result`;
                        this.label |= Integer.MIN_VALUE;
                        return <unrepresentable>.access$invokeSuspend$transition(null, null, null, false, null, null, 0, this as Continuation);
                     }
                  };
               }

               var next: SongItem;
               var dur: Long;
               var jumpTo: Long;
               var t0: Long;
               var switchedAt: Long;
               var sawLoading: Boolean;
               var sawPaused: Boolean;
               var var25: Any;
               label145: {
                  label117: {
                     label133: {
                        val `$result`: Any = `$continuation`.result;
                        var25 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var var10000: Any;
                        switch ($continuation.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = "song $from playing";
                              val var10002: Function0 = <unrepresentable>::invokeSuspend$transition$lambda$3;
                              `$continuation`.L$0 = failures;
                              `$continuation`.L$1 = songs;
                              `$continuation`.L$2 = player;
                              `$continuation`.L$3 = everLoadingAfterStart;
                              `$continuation`.L$4 = everPaused;
                              `$continuation`.Z$0 = `$fade`;
                              `$continuation`.I$0 = from;
                              `$continuation`.label = 1;
                              var10000 = invokeSuspend$waitFor((java.lang.String)var10000, 60000L, var10002, `$continuation`);
                              if (var10000 === var25) {
                                 return var25;
                              }
                              break;
                           case 1:
                              from = `$continuation`.I$0;
                              `$fade` = `$continuation`.Z$0;
                              everPaused = `$continuation`.L$4 as IntRef;
                              everLoadingAfterStart = `$continuation`.L$3 as IntRef;
                              player = `$continuation`.L$2 as PlayerController;
                              songs = `$continuation`.L$1 as java.util.List;
                              failures = `$continuation`.L$0 as IntRef;
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = `$result`;
                              break;
                           case 2:
                              from = `$continuation`.I$0;
                              `$fade` = `$continuation`.Z$0;
                              next = `$continuation`.L$5 as SongItem;
                              everPaused = `$continuation`.L$4 as IntRef;
                              everLoadingAfterStart = `$continuation`.L$3 as IntRef;
                              player = `$continuation`.L$2 as PlayerController;
                              songs = `$continuation`.L$1 as java.util.List;
                              failures = `$continuation`.L$0 as IntRef;
                              ResultKt.throwOnFailure(`$result`);
                              break label133;
                           case 3:
                              from = `$continuation`.I$0;
                              `$fade` = `$continuation`.Z$0;
                              next = `$continuation`.L$5 as SongItem;
                              everPaused = `$continuation`.L$4 as IntRef;
                              everLoadingAfterStart = `$continuation`.L$3 as IntRef;
                              player = `$continuation`.L$2 as PlayerController;
                              songs = `$continuation`.L$1 as java.util.List;
                              failures = `$continuation`.L$0 as IntRef;
                              ResultKt.throwOnFailure(`$result`);
                              break label117;
                           case 4:
                              val lastPos: Long = `$continuation`.J$4;
                              sawPaused = (boolean)`$continuation`.I$2;
                              sawLoading = (boolean)`$continuation`.I$1;
                              switchedAt = `$continuation`.J$3;
                              t0 = `$continuation`.J$2;
                              jumpTo = `$continuation`.J$1;
                              dur = `$continuation`.J$0;
                              from = `$continuation`.I$0;
                              `$fade` = `$continuation`.Z$0;
                              next = `$continuation`.L$5 as SongItem;
                              everPaused = `$continuation`.L$4 as IntRef;
                              everLoadingAfterStart = `$continuation`.L$3 as IntRef;
                              player = `$continuation`.L$2 as PlayerController;
                              songs = `$continuation`.L$1 as java.util.List;
                              failures = `$continuation`.L$0 as IntRef;
                              ResultKt.throwOnFailure(`$result`);
                              break label145;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        if (!var10000 as java.lang.Boolean) {
                           val var26: Int = failures.element++;
                           return Unit.INSTANCE;
                        }

                        next = songs.get(from + 1) as SongItem;
                        var10000 = "song ${from + 1} in the cache";
                        val var33: Function0 = <unrepresentable>::invokeSuspend$transition$lambda$4;
                        `$continuation`.L$0 = failures;
                        `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(songs);
                        `$continuation`.L$2 = player;
                        `$continuation`.L$3 = everLoadingAfterStart;
                        `$continuation`.L$4 = everPaused;
                        `$continuation`.L$5 = SpillingKt.nullOutSpilledVariable(next);
                        `$continuation`.Z$0 = `$fade`;
                        `$continuation`.I$0 = from;
                        `$continuation`.label = 2;
                        if (invokeSuspend$waitFor((java.lang.String)var10000, 40000L, var33, `$continuation`) === var25) {
                           return var25;
                        }
                     }

                     `$continuation`.L$0 = failures;
                     `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(songs);
                     `$continuation`.L$2 = player;
                     `$continuation`.L$3 = everLoadingAfterStart;
                     `$continuation`.L$4 = everPaused;
                     `$continuation`.L$5 = SpillingKt.nullOutSpilledVariable(next);
                     `$continuation`.Z$0 = `$fade`;
                     `$continuation`.I$0 = from;
                     `$continuation`.label = 3;
                     if (DelayKt.delay(3000L, `$continuation`) === var25) {
                        return var25;
                     }
                  }

                  dur = player.getDurationMs();
                  jumpTo = dur - (if (`$fade`) 9000 else 5000);
                  System.out.println("  song $from: duration ${dur / (long)1000} s, jumping to ${(dur - (long)(if (`$fade`) 9000 else 5000)) / (long)1000} s");
                  player.seek(jumpTo);
                  t0 = System.nanoTime();
                  switchedAt = -1L;
                  sawLoading = false;
                  sawPaused = false;
               }

               while (System.nanoTime() - t0 < 25000000000L) {
                  if (player.getIndex() == from + 1 && switchedAt < 0L) {
                     switchedAt = (System.nanoTime() - t0) / 1000000;
                  }

                  if (switchedAt >= 0L && System.nanoTime() - t0 > (switchedAt + 3000) * 1000000L) {
                     break;
                  }

                  if (player.getLoading()) {
                     sawLoading = (boolean)1;
                  }

                  if (!player.getPlaying() && player.getPositionMs() > 1500L) {
                     sawPaused = (boolean)1;
                  }

                  val var28: Long = player.getPositionMs();
                  `$continuation`.L$0 = failures;
                  `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(songs);
                  `$continuation`.L$2 = player;
                  `$continuation`.L$3 = everLoadingAfterStart;
                  `$continuation`.L$4 = everPaused;
                  `$continuation`.L$5 = SpillingKt.nullOutSpilledVariable(next);
                  `$continuation`.Z$0 = `$fade`;
                  `$continuation`.I$0 = from;
                  `$continuation`.J$0 = dur;
                  `$continuation`.J$1 = jumpTo;
                  `$continuation`.J$2 = t0;
                  `$continuation`.J$3 = switchedAt;
                  `$continuation`.I$1 = sawLoading;
                  `$continuation`.I$2 = sawPaused;
                  `$continuation`.J$4 = var28;
                  `$continuation`.label = 4;
                  if (DelayKt.delay(25L, `$continuation`) === var25) {
                     return var25;
                  }
               }

               val gapless: Boolean = switchedAt >= 0L && sawLoading == 0 && sawPaused == 0;
               System.out
                  .println(
                     "  song $from -> ${from + 1}: switched after $switchedAt ms, loading seen=${sawLoading != 0}, paused seen=${sawPaused != 0}, index=${player.getIndex()}, position now ${player.getPositionMs()} ms => ${if (switchedAt
                              >= 0L
                           && sawLoading == 0
                           && sawPaused == 0)
                        "GAPLESS"
                        else
                        "NOT gapless (old path)"}"
                  );
               if (switchedAt < 0L) {
                  val var22: Int = failures.element++;
               }

               if (!gapless) {
                  val var29: Int = everLoadingAfterStart.element++;
               }

               if (sawPaused != 0) {
                  val var30: Int = everPaused.element++;
               }

               return Unit.INSTANCE;
            }

            private static final Settings invokeSuspend$lambda$0(Settings it) {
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
                  false,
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
                  4,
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
                  -1,
                  -1025,
                  -1,
                  1023,
                  null
               );
            }

            private static final java.lang.CharSequence invokeSuspend$lambda$2(SongItem it) {
               return it.getTitle();
            }

            private static final boolean invokeSuspend$transition$lambda$3(PlayerController $player, int $from) {
               return `$player`.getIndex() == `$from` && `$player`.getPlaying() && `$player`.getDurationMs() > 0L && `$player`.getPositionMs() > 1500L;
            }

            private static final boolean invokeSuspend$transition$lambda$4(SongItem $next) {
               return StreamCache.INSTANCE.cached(`$next`.getId()) != null;
            }
         }
      ) as Function2,
      1,
      null
   );
}
