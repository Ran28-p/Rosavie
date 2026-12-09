package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.unit.DensityKt
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.YouTube.SearchFilter
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.pages.SearchResult
import com.sun.management.GarbageCollectionNotificationInfo
import java.io.File
import java.lang.management.GarbageCollectorMXBean
import java.lang.management.ManagementFactory
import java.lang.management.ThreadInfo
import java.lang.management.ThreadMXBean
import java.util.ArrayList
import java.util.Arrays
import java.util.Collections
import javax.management.Notification
import javax.management.NotificationEmitter
import javax.management.openmbean.CompositeData
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Ref.BooleanRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorKt

public fun audioLiveTest(seconds: Int) {
   BuildersKt.runBlockingK$default(
      null,
      (
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(seconds, null) {
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            long J$0;
            long J$1;
            long J$2;
            long J$3;
            int label;

            {
               super(2, `$completionx`);
               this.$seconds = `$seconds`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               var `$this$runBlocking`: CoroutineScope;
               var gcEvents: java.util.List;
               var started: Long;
               var scope: CoroutineScope;
               var player: PlayerController;
               var songs: java.util.List;
               var renderLoad: BooleanRef;
               var renderJob: Job;
               var samples: java.util.List;
               var mx: ThreadMXBean;
               var cpuAudio0: Long;
               var cpuDecode0: Long;
               var t0: Long;
               var var46: Any;
               label208: {
                  label189: {
                     var var10000: NotificationEmitter;
                     label180: {
                        `$this$runBlocking` = this.L$0 as CoroutineScope;
                        var46 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              System.setProperty(
                                 "auralys.data", new File(System.getProperty("java.io.tmpdir"), "auralys-audiotest-${System.nanoTime()}").getPath()
                              );
                              WinTune.INSTANCE.init();
                              System.out.println("MMCSS Pro Audio available: ${WinTune.enterAudioThread$default(WinTune.INSTANCE, null, 1, null) != null}");
                              System.out
                                 .println("=== Auralys audio live test: ${this.$seconds}s, heap -Xmx=${Runtime.getRuntime().maxMemory() / (long)1048576}MB ===");
                              gcEvents = Collections.synchronizedList(new ArrayList());
                              started = System.nanoTime();

                              for (Object element$iv : var47) {
                                 val var52: GarbageCollectorMXBean = var50 as GarbageCollectorMXBean;
                                 var10000 = var50 as GarbageCollectorMXBean as? NotificationEmitter;
                                 if ((var52 as? NotificationEmitter) != null) {
                                    var10000.addNotificationListener(<unrepresentable>::invokeSuspend$lambda$0$0, null, null);
                                 }
                              }

                              scope = CoroutineScopeKt.CoroutineScope(
                                 SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)
                              );
                              player = new PlayerController(scope);
                              player.changeVolume(0.0F);
                              val var95: Backend = Backend.INSTANCE;
                              val var10001: Continuation = this as Continuation;
                              this.L$0 = `$this$runBlocking`;
                              this.L$1 = gcEvents;
                              this.L$2 = SpillingKt.nullOutSpilledVariable(scope);
                              this.L$3 = player;
                              this.J$0 = started;
                              this.label = 1;
                              if (var95.await(var10001) === var46) {
                                 return var46;
                              }
                              break;
                           case 1:
                              started = this.J$0;
                              player = this.L$3 as PlayerController;
                              scope = this.L$2 as CoroutineScope;
                              gcEvents = this.L$1 as java.util.List;
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           case 2:
                              started = this.J$0;
                              player = this.L$3 as PlayerController;
                              scope = this.L$2 as CoroutineScope;
                              gcEvents = this.L$1 as java.util.List;
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = (NotificationEmitter)(`$result` as Result).unbox-impl();
                              break label180;
                           case 3:
                              started = this.J$0;
                              renderJob = this.L$6 as Job;
                              renderLoad = this.L$5 as BooleanRef;
                              songs = this.L$4 as java.util.List;
                              player = this.L$3 as PlayerController;
                              scope = this.L$2 as CoroutineScope;
                              gcEvents = this.L$1 as java.util.List;
                              ResultKt.throwOnFailure(`$result`);
                              break label189;
                           case 4:
                              t0 = this.J$3;
                              cpuDecode0 = this.J$2;
                              cpuAudio0 = this.J$1;
                              started = this.J$0;
                              mx = this.L$8 as ThreadMXBean;
                              samples = this.L$7 as java.util.List;
                              renderJob = this.L$6 as Job;
                              renderLoad = this.L$5 as BooleanRef;
                              songs = this.L$4 as java.util.List;
                              player = this.L$3 as PlayerController;
                              scope = this.L$2 as CoroutineScope;
                              gcEvents = this.L$1 as java.util.List;
                              ResultKt.throwOnFailure(`$result`);
                              break label208;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        val var96: YouTube = YouTube.INSTANCE;
                        val var10002: java.lang.String = SearchFilter.Companion.getFILTER_SONG-QembvnQ();
                        val var10004: Continuation = this as Continuation;
                        this.L$0 = `$this$runBlocking`;
                        this.L$1 = gcEvents;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(scope);
                        this.L$3 = player;
                        this.J$0 = started;
                        this.label = 2;
                        var10000 = (NotificationEmitter)YouTube.search-MVsJJCw$default(var96, "coldplay yellow", var10002, false, var10004, 4, null);
                        if (var10000 === var46) {
                           return var46;
                        }
                     }

                     val var97: SearchResult = (if (Result.isFailure-impl(var10000)) null else var10000) as SearchResult;
                     var var98: java.util.List = if (var97 != null) var97.getItems() else null;
                     if (var98 == null) {
                        var98 = CollectionsKt.emptyList();
                     }

                     val var51: java.lang.Iterable = var98;
                     val var56: java.util.Collection = new ArrayList();

                     for (Object element$iv$iv : var51) {
                        if (var58 is SongItem) {
                           var56.add(var58);
                        }
                     }

                     songs = var56 as java.util.List;
                     if ((var56 as java.util.List).isEmpty()) {
                        System.out.println("no search results, aborting");
                        System.exit(1);
                        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                     }

                     System.out.println("playing: ${(CollectionsKt.first(songs) as SongItem).getTitle()}");
                     renderLoad = new BooleanRef();
                     renderLoad.element = true;
                     renderJob = BuildersKt.launch$default(
                        `$this$runBlocking`,
                        Dispatchers.getDefault() as CoroutineContext,
                        null,
                        (
                           new Function2<CoroutineScope, Continuation<? super Unit>, Object>(renderLoad, player, null) {
                              Object L$0;
                              long J$0;
                              int label;

                              {
                                 super(2, `$completionx`);
                                 this.$renderLoad = `$renderLoad`;
                                 this.$player = `$player`;
                              }

                              // $VF: Irreducible bytecode was duplicated to produce valid code
                              public final Object invokeSuspend(Object $result) {
                                 val var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 var scene: ImageComposeScene;
                                 var t0: Long;
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure(`$result`);
                                       scene = new ImageComposeScene(
                                          1280,
                                          830,
                                          DensityKt.Density$default(1.0F, 0.0F, 2, null),
                                          null,
                                          ComposableLambdaKt.composableLambdaInstance(-287845838, true, <unrepresentable>::invokeSuspend$lambda$0) as Function2,
                                          8,
                                          null
                                       );
                                       t0 = System.nanoTime();
                                       break;
                                    case 1:
                                       t0 = this.J$0;
                                       scene = this.L$0 as ImageComposeScene;
                                       ResultKt.throwOnFailure(`$result`);
                                       break;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 while (this.$renderLoad.element) {
                                    scene.render(System.nanoTime() - t0);
                                    val var10001: Continuation = this as Continuation;
                                    this.L$0 = scene;
                                    this.J$0 = t0;
                                    this.label = 1;
                                    if (DelayKt.delay(16L, var10001) === var5) {
                                       return var5;
                                    }
                                 }

                                 return Unit.INSTANCE;
                              }

                              public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                 return (new <anonymous constructor>(this.$renderLoad, this.$player, `$completion`)) as Continuation<Unit>;
                              }

                              public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                 return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                              }

                              @Composable
                              @ComposableTarget(
                                 applier = "androidx.compose.ui.UiComposable"
                              )
                              @FunctionKeyMeta(
                                 key = -287845838,
                                 startOffset = 3445,
                                 endOffset = 3474
                              )
                              private static final Unit invokeSuspend$lambda$0(PlayerController $player, Composer $composer, int $changed) {
                                 ComposerKt.sourceInformation(`$composer`, "C60@3447L25:DevAudioLiveTest.kt#31dvcs");
                                 if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                       ComposerKt.traceEventStart(
                                          -287845838,
                                          `$changed`,
                                          -1,
                                          "com.auralys.desktop.audioLiveTest.<anonymous>.<anonymous>.<anonymous> (DevAudioLiveTest.kt:60)"
                                       );
                                    }

                                    AppKt.App(`$player`, NoWindowHost.INSTANCE, null, false, false, null, `$composer`, 48 or PlayerController.$stable, 60);
                                    if (ComposerKt.isTraceInProgress()) {
                                       ComposerKt.traceEventEnd();
                                    }
                                 } else {
                                    `$composer`.skipToGroupEnd();
                                 }

                                 return Unit.INSTANCE;
                              }
                           }
                        ) as Function2,
                        2,
                        null
                     );
                     player.play(songs, 0);
                     val var102: Continuation = this as Continuation;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                     this.L$1 = gcEvents;
                     this.L$2 = SpillingKt.nullOutSpilledVariable(scope);
                     this.L$3 = player;
                     this.L$4 = SpillingKt.nullOutSpilledVariable(songs);
                     this.L$5 = renderLoad;
                     this.L$6 = renderJob;
                     this.J$0 = started;
                     this.label = 3;
                     if (DelayKt.delay(2000L, var102) === var46) {
                        return var46;
                     }
                  }

                  if (player.getError() != null) {
                     System.out.println("playback error: ${player.getError()}");
                  }

                  samples = new ArrayList();
                  mx = ManagementFactory.getThreadMXBean();
                  cpuAudio0 = invokeSuspend$cpuNs(mx, "auralys-audio");
                  cpuDecode0 = invokeSuspend$cpuNs(mx, "auralys-decode");
                  t0 = System.nanoTime();
               }

               while ((System.nanoTime() - t0) / 1000000 < this.$seconds * 1000L) {
                  samples.add(new Sample((System.nanoTime() - t0) / (long)1000000, player.getPositionMs()));
                  val var103: Continuation = this as Continuation;
                  this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                  this.L$1 = gcEvents;
                  this.L$2 = SpillingKt.nullOutSpilledVariable(scope);
                  this.L$3 = player;
                  this.L$4 = SpillingKt.nullOutSpilledVariable(songs);
                  this.L$5 = renderLoad;
                  this.L$6 = renderJob;
                  this.L$7 = samples;
                  this.L$8 = mx;
                  this.J$0 = started;
                  this.J$1 = cpuAudio0;
                  this.J$2 = cpuDecode0;
                  this.J$3 = t0;
                  this.label = 4;
                  if (DelayKt.delay(40L, var103) === var46) {
                     return var46;
                  }
               }

               val wallNs: Long = System.nanoTime() - t0;
               val cpuAudioMs: Double = (invokeSuspend$cpuNs(mx, "auralys-audio") - cpuAudio0) / 1000000.0;
               val cpuDecodeMs: Double = (invokeSuspend$cpuNs(mx, "auralys-decode") - cpuDecode0) / 1000000.0;
               renderLoad.element = false;
               Job.cancel$default(renderJob, null, 1, null);
               val stalls: java.util.List = new ArrayList();
               var lastPos: Long = -1L;
               var lastChangeAt: Long = 0L;

               for (Sample s : samples) {
                  if (`$i$f$forEach`.getPosMs() != lastPos) {
                     if (lastPos >= 0L && `$i$f$forEach`.getAtMs() - lastChangeAt > 220L) {
                        stalls.add(TuplesKt.to(Boxing.boxLong(lastChangeAt), Boxing.boxLong(`$i$f$forEach`.getAtMs() - lastChangeAt)));
                     }

                     lastPos = `$i$f$forEach`.getPosMs();
                     lastChangeAt = `$i$f$forEach`.getAtMs();
                  }
               }

               System.out.println("--- report ---");
               val var99: Int = gcEvents.size();
               val `$this$filterTo$iv$iv`: java.util.Iterator = gcEvents.iterator();
               val var100: java.lang.Comparable;
               if (!`$this$filterTo$iv$iv`.hasNext()) {
                  var100 = null;
               } else {
                  var var72: java.lang.Comparable = Boxing.boxLong(((`$this$filterTo$iv$iv`.next() as Triple).getThird() as java.lang.Number).longValue());

                  while ($this$filterTo$iv$iv.hasNext()) {
                     val var78: java.lang.Comparable = Boxing.boxLong(((`$this$filterTo$iv$iv`.next() as Triple).getThird() as java.lang.Number).longValue());
                     if (var72.compareTo(var78) < 0) {
                        var72 = var78;
                     }
                  }

                  var100 = var72;
               }

               System.out.println("gc events: $var99, longest pause: ${if (var100 as java.lang.Long != null) var100 as java.lang.Long else 0L}ms");
               val var59: java.lang.Iterable = gcEvents;
               val var73: java.util.Collection = new ArrayList();

               for (Object element$iv$ivx : $this$filter$iv) {
                  if (((`element$iv$ivx` as Triple).getThird() as java.lang.Number).longValue() > 15L) {
                     var73.add(`element$iv$ivx`);
                  }
               }

               for (Object element$ivx : $this$filter$iv) {
                  System.out
                     .println(
                        "  gc at ${(`element$ivx` as Triple).getFirst()}ms: ${(`element$ivx` as Triple).getSecond()} ${(`element$ivx` as Triple).getThird()}ms"
                     );
               }

               System.out.println("position stalls (engine position did not advance for >220ms while sampling): ${stalls.size()}");

               for (Object element$ivx : $this$filter$iv) {
                  System.out
                     .println(
                        "  stall at ${((`element$ivx` as Pair).component1() as java.lang.Number).longValue()}ms lasting ${((`element$ivx` as Pair).component2() as java.lang.Number)
                           .longValue()}ms"
                     );
               }

               System.out.println("sound-card underruns (buffer ran dry): ${Engine.INSTANCE.getUnderruns()}");
               val var68: Array<Any> = new Object[]{
                  Boxing.boxDouble((double)wallNs / 1.0E9),
                  Boxing.boxDouble(cpuAudioMs),
                  Boxing.boxDouble(cpuAudioMs * 1000000.0 / (double)wallNs * (double)100),
                  Boxing.boxDouble(cpuDecodeMs),
                  Boxing.boxDouble(cpuDecodeMs * 1000000.0 / (double)wallNs * (double)100),
                  null
               };
               val var71: java.lang.Iterable = gcEvents;
               var var76: Long = 0L;

               for (Object var87 : var71) {
                  var76 += ((var87 as Triple).getThird() as java.lang.Number).longValue();
               }

               var68[5] = Boxing.boxLong(var76);
               val var101: java.lang.String = java.lang.String.format(
                  "cpu over %.1f s: audio thread %.0f ms (%.2f%% of one core), decode thread %.0f ms (%.2f%%); gc pause total %d ms",
                  Arrays.copyOf(var68, var68.length)
               );
               System.out.println((Object)var101);
               System.out
                  .println(
                     "final: playing=${player.getPlaying()} position=${player.getPositionMs()} duration=${player.getDurationMs()} error=${player.getError()}"
                  );
               System.out.println("heap used at end: ${(Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (long)1048576}MB");
               System.out.println("=== done ===");
               player.shutdown();
               Engine.INSTANCE.stop();
               System.exit(0);
               throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               val var3: Function2 = new <anonymous constructor>(this.$seconds, `$completion`);
               var3.L$0 = value;
               return var3 as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            private static final long invokeSuspend$cpuNs(ThreadMXBean mx, java.lang.String name) {
               var var3x: Long = 0L;

               val var2: LongArray;
               for (long var7 : var2) {
                  val var21: ThreadInfo = mx.getThreadInfo(var7);
                  var3x += if (var21 != null && (if (var21.getThreadName() == name) var21 else null) != null)
                     RangesKt.coerceAtLeast(mx.getThreadCpuTime(var7), 0L)
                     else
                     0L;
               }

               return var3x;
            }

            private static final void invokeSuspend$lambda$0$0(
               long $started, java.util.List $gcEvents, GarbageCollectorMXBean $bean, Notification notif, Object var5
            ) {
               if (notif.getType() == "com.sun.management.gc.notification") {
                  val var10000: Any = notif.getUserData();
                  val info: GarbageCollectionNotificationInfo = GarbageCollectionNotificationInfo.from(var10000 as CompositeData);
                  val ms: Long = info.getGcInfo().getDuration();
                  val at: Long = (System.nanoTime() - `$started`) / 1000000;
                  `$gcEvents`.add(new Triple(at, "${`$bean`.getName()}/${info.getGcAction()}", ms));
                  if (ms > 15L) {
                     System.out.println("[gc $atms] ${`$bean`.getName()} ${info.getGcAction()} paused $msms");
                  }
               }
            }
         }
      ) as Function2,
      1,
      null
   );
}
