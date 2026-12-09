
package com.auralys.desktop

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimatableKt
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.AnimationSpecKt
import androidx.compose.animation.core.EasingKt
import androidx.compose.foundation.BorderKt
import androidx.compose.foundation.gestures.DragGestureDetectorKt
import androidx.compose.foundation.gestures.TapGestureDetectorKt
import androidx.compose.foundation.layout.BoxKt
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.BoxScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableInferredTarget
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocal
import androidx.compose.runtime.CompositionLocalKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.EffectsKt
import androidx.compose.runtime.MonotonicFrameClockKt
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.awt.ComposeWindow
import androidx.compose.ui.draw.ClipKt
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ColorKt
import androidx.compose.ui.graphics.GraphicsLayerModifierKt
import androidx.compose.ui.graphics.GraphicsLayerScope
import androidx.compose.ui.graphics.RectangleShapeKt
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.PointerIconKt
import androidx.compose.ui.input.pointer.PointerIcon_desktopKt
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.PointerInputEventHandler
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.platform.CompositionLocalsKt
import androidx.compose.ui.res.PainterResources_desktopKt
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.DensityKt
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpKt
import androidx.compose.ui.window.ApplicationScope
import androidx.compose.ui.window.Application_desktopKt
import androidx.compose.ui.window.FrameWindowScope
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.WindowPosition_desktopKt
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.WindowState_desktopKt
import androidx.compose.ui.window.Window_desktopKt
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.memory.MemoryCache
import coil3.memory.MemoryCache.Builder
import com.auralys.desktop.island.IslandDevKt
import com.auralys.desktop.island.IslandHost
import com.auralys.desktop.island.IslandLiveTestKt
import com.auralys.desktop.island.IslandProbeKt
import com.auralys.desktop.poster.CutoutWorkerKt
import com.auralys.desktop.poster.PosterDevKt
import com.auralys.desktop.poster.PosterShotKt
import com.auralys.desktop.poster.PosterTestKt
import com.auralys.desktop.poster.PosterUiTestKt
import com.auralys.desktop.sync.DevSyncTestKt
import com.metrolist.innertube.models.SongItem
import java.awt.Color
import java.awt.Cursor
import java.awt.Dimension
import java.awt.GraphicsConfiguration
import java.awt.Insets
import java.awt.MouseInfo
import java.awt.Point
import java.awt.Rectangle
import java.awt.Toolkit
import java.awt.Window
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable
import org.jetbrains.skiko.SkikoProperties

public fun main(args: Array<String>) {
   if (args.length >= 3 && args[0] == "--shot") {
      DevShotKt.devShot(args[1], args[2], if (3 < args.length) args[3] else "light");
   } else if (args.length != 0 && args[0] == "--shelves-test") {
      DevShelvesTestKt.shelvesTest();
   } else if (args.length != 0 && args[0] == "--ui-test") {
      DevUiKt.uiTest();
   } else if (args.length >= 2 && args[0] == "--audio-test") {
      AudioTestKt.audioTest(args[1]);
   } else if (args.length >= 2 && args[0] == "--audio-live-test") {
      val var22: Int = StringsKt.toIntOrNull(args[1]);
      DevAudioLiveTestKt.audioLiveTest((int)(var22 ?: 25));
   } else if (args.length >= 2 && args[0] == "--engine-stress") {
      val var21: Int = StringsKt.toIntOrNull(args[1]);
      DevEngineStressKt.engineStress((int)(var21 ?: 80), ArraysKt.getOrNull(args, 2) as java.lang.String);
   } else if (args.length != 0 && args[0] == "--gapless-live-test") {
      DevGaplessLiveKt.gaplessLiveTest(ArraysKt.getOrNull(args, 1) == "fade");
   } else if (args.length != 0 && args[0] == "--gapless-test") {
      DevGaplessTestKt.gaplessTest();
   } else if (args.length != 0 && args[0] == "--loudness-test") {
      DevLoudnessTestKt.loudnessTest(ArraysKt.getOrNull(args, 1) == "net");
   } else if (args.length != 0 && args[0] == "--store-test") {
      DevStoreTestKt.storeTest();
   } else if (args.length != 0 && args[0] == "--settings-test") {
      DevSettingsTestKt.settingsTest();
   } else if (args.length != 0 && args[0] == "--island-test") {
      IslandDevKt.islandTest();
   } else if (args.length != 0 && args[0] == "--island-bench") {
      IslandDevKt.islandBench();
   } else if (args.length != 0 && args[0] == "--island-probe") {
      IslandProbeKt.islandProbe();
   } else if (args.length != 0 && args[0] == "--island-selftest") {
      IslandDevKt.islandSelfTest();
   } else if (args.length != 0 && args[0] == "--poster-test") {
      PosterTestKt.posterTest();
   } else if (args.length != 0 && args[0] == "--poster-shot") {
      PosterShotKt.posterShot(ArraysKt.drop(args, 1));
   } else if (args.length != 0 && args[0] == "--poster-ui-test") {
      PosterUiTestKt.posterUiTest();
   } else if (args.length != 0 && args[0] == "--cutout-worker") {
      CutoutWorkerKt.cutoutWorkerMain(ArraysKt.drop(args, 1));
   } else if (args.length != 0 && args[0] == "--cutout-test") {
      PosterDevKt.cutoutTest(ArraysKt.drop(args, 1));
   } else if (args.length != 0 && args[0] == "--island-live-test") {
      IslandLiveTestKt.islandLiveTest(ArraysKt.getOrNull(args, 1) as java.lang.String);
   } else if (args.length != 0 && args[0] == "--island-host-test") {
      IslandLiveTestKt.islandHostTest(ArraysKt.getOrNull(args, 1) as java.lang.String);
   } else if (args.length != 0 && args[0] == "--sync-test") {
      DevSyncTestKt.syncTest(ArraysKt.getOrNull(args, 1) as java.lang.String);
   } else if (args.length != 0 && args[0] == "--trust-test") {
      DevTrustTestKt.trustTest();
   } else if (args.length != 0 && args[0] == "--instance-test") {
      DevInstanceTestKt.instanceTest();
   } else if (args.length != 0 && args[0] == "--system-test") {
      DevSystemTestKt.systemTest();
   } else if (args.length >= 3 && args[0] == "--decode-compare") {
      DevDecodeCompareKt.decodeCompare(args[1], args[2]);
   } else if (args.length != 0 && args[0] == "--decode-check") {
      DevDecodeCheckKt.decodeCheck(ArraysKt.getOrNull(args, 1) as java.lang.String, ArraysKt.getOrNull(args, 2) == "holes");
   } else if (args.length != 0 && args[0] == "--video-dispose-test") {
      AboutKt.videoDisposeTest();
   } else if (args.length >= 2 && args[0] == "--video-test") {
      VideoTestKt.videoTest(args[1]);
   } else if (args.length >= 2 && args[0] == "--spotify-test") {
      BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Result<? extends ImportResult>>, Object>(args, null) {
         Object L$1;
         int label;

         {
            super(2, `$completionx`);
            this.$args = `$args`;
         }

         // $VF: Handled exception range with multiple entry points by splitting it
         // $VF: Duplicated exception handlers to handle obfuscated exceptions
         public final Object invokeSuspend(Object $result) {
            var var17: CoroutineScope;
            label46: {
               val `$this$runBlocking`: CoroutineScope = this.L$0 as CoroutineScope;
               val var10: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var4: CoroutineScope = `$this$runBlocking`;
                     val var5: Array<java.lang.String> = this.$args;

                     try {
                        var10000 = var5[1];
                        val var10002: Function2 = <unrepresentable>::invokeSuspend$lambda$0$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(var4);
                        this.label = 1;
                        var10000 = ExtrasKt.importSpotify$default((java.lang.String)var10000, null, var10002, this, 2, null);
                     } catch (var12: java.lang.Throwable) {
                        var17 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var12));
                        break label46;
                     }

                     if (var10000 === var10) {
                        return var10;
                     }
                     break;
                  case 1:
                     var17 = this.L$1 as CoroutineScope;

                     try {
                        ResultKt.throwOnFailure(`$result`);
                        var10000 = `$result`;
                        break;
                     } catch (var13: java.lang.Throwable) {
                        var17 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var13));
                        break label46;
                     }
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               try {
                  var17 = (CoroutineScope)Result.constructor-impl(var10000 as ImportResult);
               } catch (var11: java.lang.Throwable) {
                  var17 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var11));
               }
            }

            if (Result.isSuccess-impl(var17)) {
               val var15: ImportResult = var17 as ImportResult;
               val var20: java.lang.String = (var17 as ImportResult).component1();
               val l: java.util.List = (var17 as ImportResult).component2();
               val w: java.lang.String = var15.component3();
               val var24: SongItem = CollectionsKt.firstOrNull(l) as SongItem;
               System.out.println("OK name=$var20 matched=${l.size()} first=${if (var24 != null) var24.getTitle() else null} warning=$w");
            }

            val var23: java.lang.Throwable = Result.exceptionOrNull-impl(var17);
            if (var23 != null) {
               System.out.println("FAIL ${var23.getMessage()}");
            }

            return Result.box-impl(var17);
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            val var3: Function2 = new <anonymous constructor>(this.$args, `$completion`);
            var3.L$0 = value;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Result<ImportResult>> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         private static final Unit invokeSuspend$lambda$0$0(int d, int t) {
            if (d % 10 == 0) {
               System.out.println("progress $d/$t");
            }

            return Unit.INSTANCE;
         }
      }) as Function2, 1, null);
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else if (args.length >= 4 && args[0] == "--lyrics-test") {
      StringsKt.replace$default(args[1], '_', ' ', false, 4, null);
      StringsKt.replace$default(args[2], '_', ' ', false, 4, null);
      StringsKt.toIntOrNull(args[3]);

      val var14: java.lang.Iterable;
      for (Object element$iv : var14) {
         System.out.println(var18 as java.lang.String);
      }

      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else if (args.length >= 2 && args[0] == "--spotify-web-test") {
      BuildersKt.runBlockingK$default(
         null,
         (
            new Function2<CoroutineScope, Continuation<? super Result<? extends SpotifyWebResult>>, Object>(args, null) {
               Object L$1;
               Object L$2;
               int label;

               {
                  super(2, `$completionx`);
                  this.$args = `$args`;
               }

               // $VF: Handled exception range with multiple entry points by splitting it
               // $VF: Duplicated exception handlers to handle obfuscated exceptions
               public final Object invokeSuspend(Object $result) {
                  var var20: CoroutineScope;
                  label73: {
                     val `$this$runBlocking`: CoroutineScope = this.L$0 as CoroutineScope;
                     val var14: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var10000: Any;
                     switch (this.label) {
                        case 0:
                           label61: {
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = Regex.find$default(new Regex("playlist/([A-Za-z0-9]+)"), this.$args[1], 0, 2, null);
                              if (var10000 != null) {
                                 val var27: java.util.List = var10000.getGroupValues();
                                 if (var27 != null) {
                                    var10000 = var27.get(1) as java.lang.String;
                                    if (var10000 != null) {
                                       break label61;
                                    }
                                 }
                              }

                              var10000 = this.$args[1];
                           }

                           val var18: java.lang.String = (java.lang.String)var10000;
                           val var5: CoroutineScope = `$this$runBlocking`;

                           try {
                              val var29: SpotifyWeb = SpotifyWeb.INSTANCE;
                              val var10002: Function2 = <unrepresentable>::invokeSuspend$lambda$0$0;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(var18);
                              this.L$2 = SpillingKt.nullOutSpilledVariable(var5);
                              this.label = 1;
                              var10000 = (MatchResult)var29.read(var18, var10002, this);
                           } catch (var16: java.lang.Throwable) {
                              var20 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var16));
                              break label73;
                           }

                           if (var10000 === var14) {
                              return var14;
                           }
                           break;
                        case 1:
                           var20 = this.L$2 as CoroutineScope;
                           val id: java.lang.String = this.L$1 as java.lang.String;

                           try {
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = (MatchResult)`$result`;
                              break;
                           } catch (var17: java.lang.Throwable) {
                              var20 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var17));
                              break label73;
                           }
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     try {
                        var20 = (CoroutineScope)Result.constructor-impl(var10000 as SpotifyWebResult);
                     } catch (var15: java.lang.Throwable) {
                        var20 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var15));
                     }
                  }

                  if (Result.isSuccess-impl(var20)) {
                     val var21: SpotifyWebResult = var20 as SpotifyWebResult;
                     System.out
                        .println(
                           "OK tracks=${(var20 as SpotifyWebResult).getTracks().size()} total=${(var20 as SpotifyWebResult).getTotal()} complete=${(var20 as SpotifyWebResult)
                              .getComplete()} diag=${(var20 as SpotifyWebResult).getDiag()}"
                        );

                     val var8: java.lang.Iterable;
                     for (Object element$iv : var8) {
                        System.out.println("  ${(`element$iv` as WebTrack).getTitle()} - ${(`element$iv` as WebTrack).getArtists()}");
                     }
                  }

                  val var30: java.lang.Throwable = Result.exceptionOrNull-impl(var20);
                  if (var30 != null) {
                     System.out.println("FAIL ${var30.getMessage()}");
                  }

                  return Result.box-impl(var20);
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  val var3: Function2 = new <anonymous constructor>(this.$args, `$completion`);
                  var3.L$0 = value;
                  return var3 as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Result<SpotifyWebResult>> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               private static final Unit invokeSuspend$lambda$0$0(int d, int t) {
                  if (d % 20 == 0) {
                     System.out.println("read $d/$t");
                  }

                  return Unit.INSTANCE;
               }
            }
         ) as Function2,
         1,
         null
      );
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else if (args.length >= 2 && args[0] == "--render-test") {
      System.setProperty("skiko.renderApi", args[1]);
      System.out.println("requested ${args[1]} -> Skiko renderApi ${SkikoProperties.INSTANCE.getRenderApi()}");
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else if (args.length != 0 && args[0] == "--update-test") {
      BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         {
            super(2, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            val var10: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var10000: Any;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  var10000 = Updater.INSTANCE;
                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  var10000 = (Updater)var10000.latest(var10001);
                  if (var10000 === var10) {
                     return var10;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  var10000 = (Updater)`$result`;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            System.out.println("this version: 1.9.7, newest on the page: $var10000");

            val var11: java.lang.Iterable;
            for (Object element$iv : var11) {
               val x: java.lang.String = (`element$iv` as Pair).component1() as java.lang.String;
               val y: java.lang.String = (`element$iv` as Pair).component2() as java.lang.String;
               System.out.println("$x newer than $y: ${Updater.INSTANCE.isNewer(x, y)}");
            }

            System.out.println("parse: ${Updater.INSTANCE.parseWindows("<span>Windows</span><span>v1.7.0 · .exe</span> Auralys-Setup-1.6.2.exe")}");
            System.out.println("parse msi: ${Updater.INSTANCE.parseWindows("<span>Windows</span><span>v1.5.8 · .msi</span> Auralys-Setup-1.5.8.msi")}");
            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 1, null);
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else if (args.length >= 2 && args[0] == "--apple-test") {
      BuildersKt.runBlockingK$default(null, (new Function2<CoroutineScope, Continuation<? super Result<? extends ImportResult>>, Object>(args, null) {
         Object L$1;
         int label;

         {
            super(2, `$completionx`);
            this.$args = `$args`;
         }

         // $VF: Handled exception range with multiple entry points by splitting it
         // $VF: Duplicated exception handlers to handle obfuscated exceptions
         public final Object invokeSuspend(Object $result) {
            var var16: CoroutineScope;
            label46: {
               val `$this$runBlocking`: CoroutineScope = this.L$0 as CoroutineScope;
               val var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               var var10000: Any;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var4: CoroutineScope = `$this$runBlocking`;
                     val var5: Array<java.lang.String> = this.$args;

                     try {
                        var10000 = var5[1];
                        val var10001: Function2 = <unrepresentable>::invokeSuspend$lambda$0$0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$runBlocking`);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(var4);
                        this.label = 1;
                        var10000 = ExtrasKt.importApple((java.lang.String)var10000, var10001, this);
                     } catch (var11: java.lang.Throwable) {
                        var16 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var11));
                        break label46;
                     }

                     if (var10000 === var9) {
                        return var9;
                     }
                     break;
                  case 1:
                     var16 = this.L$1 as CoroutineScope;

                     try {
                        ResultKt.throwOnFailure(`$result`);
                        var10000 = `$result`;
                        break;
                     } catch (var12: java.lang.Throwable) {
                        var16 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var12));
                        break label46;
                     }
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               try {
                  var16 = (CoroutineScope)Result.constructor-impl(var10000 as ImportResult);
               } catch (var10: java.lang.Throwable) {
                  var16 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var10));
               }
            }

            if (Result.isSuccess-impl(var16)) {
               val var19: java.lang.String = (var16 as ImportResult).component1();
               val l: java.util.List = (var16 as ImportResult).component2();
               val var10002: SongItem = CollectionsKt.firstOrNull(l) as SongItem;
               System.out.println("OK name=$var19 matched=${l.size()} first=${if (var10002 != null) var10002.getTitle() else null}");
            }

            val var22: java.lang.Throwable = Result.exceptionOrNull-impl(var16);
            if (var22 != null) {
               System.out.println("FAIL ${var22.getMessage()}");
            }

            return Result.box-impl(var16);
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            val var3: Function2 = new <anonymous constructor>(this.$args, `$completion`);
            var3.L$0 = value;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Result<ImportResult>> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         private static final Unit invokeSuspend$lambda$0$0(int d, int t) {
            if (d % 10 == 0) {
               System.out.println("progress $d/$t");
            }

            return Unit.INSTANCE;
         }
      }) as Function2, 1, null);
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else {
      Thread.setDefaultUncaughtExceptionHandler(MainKt::main$lambda$2);
      if (!SingleInstance.INSTANCE.claim()) {
         System.exit(0);
         throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
      } else {
         SingletonImageLoader.setSafe(MainKt::main$lambda$3);
         RenderMode.INSTANCE.apply(Diag.INSTANCE.begin());
         TrustSetup.INSTANCE.apply();
         WinTune.INSTANCE.init();
         Perf.INSTANCE.applyFirstRun();
         StreamCache.trim$default(StreamCache.INSTANCE, 0, 1, null);
         Prefetch.INSTANCE.start();

         try {
            ExtraRules.INSTANCE.pruneHistory();
            val var12: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var10: java.lang.Throwable) {
            val player: Any = Result.constructor-impl(ResultKt.createFailure(var10));
         }

         val var13: PlayerController = new PlayerController(
            CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext))
         );
         val finish: Function0 = MainKt::main$lambda$5;
         Runtime.getRuntime().addShutdownHook(new Thread(MainKt::main$lambda$6, "auralys-shutdown"));
         val launch: LaunchArgs.Plan = LaunchArgs.INSTANCE.plan(args, SystemServices.INSTANCE.trayExpected());
         if (launch.getStartHidden()) {
            WindowControl.startHidden$default(WindowControl.INSTANCE, 0L, 1, null);
         }

         Application_desktopKt.application$default(
            false, ComposableLambdaKt.composableLambdaInstance(-919605887, true, MainKt::main$lambda$7) as Function3, 1, null
         );
      }
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -441070849, startOffset = 24308, endOffset = 25392)
private fun ResizeEdges(window: Window) {
   `$composer` = `$composer`.startRestartGroup(-441070849);
   ComposerKt.sourceInformation(`$composer`, "C(ResizeEdges)N(window)492@24398L992:Main.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changedInstance(window)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 3) != 2, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-441070849, `$dirty`, -1, "com.auralys.desktop.ResizeEdges (Main.kt:489)");
      }

      val edge: Float = Dp.constructor-impl((float)6);
      val var35: Float = Dp.constructor-impl((float)14);
      val var37: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val `measurePolicy$iv`: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 6 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var37);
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
      val `$changedx`: Int = 6 or 112 and 6 shr 6;
      val `$this$ResizeEdges_u24lambda_u240`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -832798794,
         "C493@24436L112,494@24557L111,495@24677L109,496@24795L115,497@24919L107,498@25035L106,499@25150L113,500@25272L112:Main.kt#31dvcs"
      );
      Handle(
         `$this$ResizeEdges_u24lambda_u240`,
         window,
         Alignment.Companion.getCenterStart(),
         SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, edge), 0.0F, 1, null),
         10,
         true,
         false,
         false,
         false,
         `$composer`,
         224640 or 14 and `$changedx` or 112 and `$dirty` shl 3,
         224
      );
      Handle(
         `$this$ResizeEdges_u24lambda_u240`,
         window,
         Alignment.Companion.getCenterEnd(),
         SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(Modifier.Companion as Modifier, edge), 0.0F, 1, null),
         11,
         false,
         true,
         false,
         false,
         `$composer`,
         1600896 or 14 and `$changedx` or 112 and `$dirty` shl 3,
         208
      );
      Handle(
         `$this$ResizeEdges_u24lambda_u240`,
         window,
         Alignment.Companion.getTopCenter(),
         SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, edge), 0.0F, 1, null),
         8,
         false,
         false,
         true,
         false,
         `$composer`,
         12610944 or 14 and `$changedx` or 112 and `$dirty` shl 3,
         176
      );
      Handle(
         `$this$ResizeEdges_u24lambda_u240`,
         window,
         Alignment.Companion.getBottomCenter(),
         SizeKt.fillMaxWidth$default(SizeKt.height-3ABfNKs(Modifier.Companion as Modifier, edge), 0.0F, 1, null),
         9,
         false,
         false,
         false,
         true,
         `$composer`,
         100691328 or 14 and `$changedx` or 112 and `$dirty` shl 3,
         112
      );
      Handle(
         `$this$ResizeEdges_u24lambda_u240`,
         window,
         Alignment.Companion.getTopStart(),
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, var35),
         6,
         true,
         false,
         true,
         false,
         `$composer`,
         12807552 or 14 and `$changedx` or 112 and `$dirty` shl 3,
         160
      );
      Handle(
         `$this$ResizeEdges_u24lambda_u240`,
         window,
         Alignment.Companion.getTopEnd(),
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, var35),
         7,
         false,
         true,
         true,
         false,
         `$composer`,
         14183808 or 14 and `$changedx` or 112 and `$dirty` shl 3,
         144
      );
      Handle(
         `$this$ResizeEdges_u24lambda_u240`,
         window,
         Alignment.Companion.getBottomStart(),
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, var35),
         4,
         true,
         false,
         false,
         true,
         `$composer`,
         100887936 or 14 and `$changedx` or 112 and `$dirty` shl 3,
         96
      );
      Handle(
         `$this$ResizeEdges_u24lambda_u240`,
         window,
         Alignment.Companion.getBottomEnd(),
         SizeKt.size-3ABfNKs(Modifier.Companion as Modifier, var35),
         5,
         false,
         true,
         false,
         true,
         `$composer`,
         102264192 or 14 and `$changedx` or 112 and `$dirty` shl 3,
         80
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

   val var10000: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var10000 != null) {
      var10000.updateScope(MainKt::ResizeEdges$lambda$1);
   }
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 269685633, startOffset = 25414, endOffset = 27283)
private fun BoxScope.Handle(
   window: Window,
   align: Alignment,
   modifier: Modifier,
   cursor: Int,
   left: Boolean = ...,
   right: Boolean = ...,
   top: Boolean = ...,
   bottom: Boolean = ...
) {
   `$composer` = `$composer`.startRestartGroup(269685633);
   ComposerKt.sourceInformation(
      `$composer`, "C(Handle)N(window,align,modifier,cursor,left,right,top,bottom)515@25699L29,516@25751L24,517@25780L1501:Main.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$Handle`)) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if (`$composer`.changedInstance(window)) 32 else 16;
   }

   if ((`$changed` and 384) == 0) {
      `$dirty` |= if (`$composer`.changed(align)) 256 else 128;
   }

   if ((`$changed` and 3072) == 0) {
      `$dirty` |= if (`$composer`.changed(modifier)) 2048 else 1024;
   }

   if ((`$changed` and 24576) == 0) {
      `$dirty` |= if (`$composer`.changed(cursor)) 16384 else 8192;
   }

   if ((var11 and 16) != 0) {
      `$dirty` |= 196608;
   } else if ((`$changed` and 196608) == 0) {
      `$dirty` |= if (`$composer`.changed(left)) 131072 else 65536;
   }

   if ((var11 and 32) != 0) {
      `$dirty` |= 1572864;
   } else if ((`$changed` and 1572864) == 0) {
      `$dirty` |= if (`$composer`.changed(right)) 1048576 else 524288;
   }

   if ((var11 and 64) != 0) {
      `$dirty` |= 12582912;
   } else if ((`$changed` and 12582912) == 0) {
      `$dirty` |= if (`$composer`.changed(top)) 8388608 else 4194304;
   }

   if ((var11 and 128) != 0) {
      `$dirty` |= 100663296;
   } else if ((`$changed` and 100663296) == 0) {
      `$dirty` |= if (`$composer`.changed(bottom)) 67108864 else 33554432;
   }

   if (`$composer`.shouldExecute((`$dirty` and 38347923) != 38347922, `$dirty` and 1)) {
      if ((var11 and 16) != 0) {
         left = false;
      }

      if ((var11 and 32) != 0) {
         right = false;
      }

      if ((var11 and 64) != 0) {
         top = false;
      }

      if ((var11 and 128) != 0) {
         bottom = false;
      }

      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(269685633, `$dirty`, -1, "com.auralys.desktop.Handle (Main.kt:514)");
      }

      val startPointer: ObjectRef = new ObjectRef();
      var var10000: ObjectRef = startPointer;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1469864702, "CC(remember):Main.kt#9igjgp");
      val `$i$f$cache`: Any = `$composer`.rememberedValue();
      var var34: Any;
      if (`$i$f$cache` === Composer.Companion.getEmpty()) {
         var34 = new Point();
         var10000 = startPointer;
         `$composer`.updateRememberedValue(var34);
         var34 = var34;
      } else {
         var34 = `$i$f$cache`;
      }

      val startBounds: Point = var34 as Point;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000.element = startBounds;
      val var24: ObjectRef = new ObjectRef();
      var10000 = var24;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1469866361, "CC(remember):Main.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         var34 = new Rectangle();
         var10000 = var24;
         `$composer`.updateRememberedValue(var34);
         var34 = var34;
      } else {
         var34 = `it$ivx`;
      }

      val `$this$cache$iv`: Rectangle = var34 as Rectangle;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000.element = `$this$cache$iv`;
      val var32: Modifier = `$this$Handle`.align(modifier, align);
      var34 = Cursor.getPredefinedCursor(cursor);
      BoxKt.Box(
         SuspendingPointerInputFilterKt.pointerInput(
            PointerIconKt.pointerHoverIcon$default(var32, PointerIcon_desktopKt.PointerIcon((Cursor)var34), false, 2, null),
            Unit.INSTANCE,
            new PointerInputEventHandler(startPointer, var24, window, left, right, top, bottom) {
               {
                  this.$startPointer = `$startPointer`;
                  this.$startBounds = `$startBounds`;
                  this.$window = `$window`;
                  this.$left = `$left`;
                  this.$right = `$right`;
                  this.$top = `$top`;
                  this.$bottom = `$bottom`;
               }

               public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                  val var10000: Any = DragGestureDetectorKt.detectDragGestures$default(
                     `$this$invoke`, <unrepresentable>::invoke$lambda$0, null, null, <unrepresentable>::invoke$lambda$1, `$completion`, 6, null
                  );
                  return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$0(ObjectRef $startPointer, ObjectRef $startBounds, Window $window, Offset it) {
                  val var10001: Point = MouseInfo.getPointerInfo().getLocation();
                  `$startPointer`.element = var10001;
                  val var4: Rectangle = `$window`.getBounds();
                  `$startBounds`.element = var4;
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$1(
                  ObjectRef $startPointer,
                  Window $window,
                  ObjectRef $startBounds,
                  boolean $left,
                  boolean $right,
                  boolean $top,
                  boolean $bottom,
                  PointerInputChange change,
                  Offset var8
               ) {
                  change.consume();
                  val p: Point = MouseInfo.getPointerInfo().getLocation();
                  val dx: Int = p.x - (`$startPointer`.element as Point).x;
                  val dy: Int = p.y - (`$startPointer`.element as Point).y;
                  val min: Dimension = `$window`.getMinimumSize();
                  var x: Int = (`$startBounds`.element as Rectangle).x;
                  var y: Int = (`$startBounds`.element as Rectangle).y;
                  var w: Int = (`$startBounds`.element as Rectangle).width;
                  var h: Int = (`$startBounds`.element as Rectangle).height;
                  if (`$left`) {
                     w = RangesKt.coerceAtLeast((`$startBounds`.element as Rectangle).width - dx, min.width);
                     x = (`$startBounds`.element as Rectangle).x + (`$startBounds`.element as Rectangle).width - w;
                  }

                  if (`$right`) {
                     w = RangesKt.coerceAtLeast((`$startBounds`.element as Rectangle).width + dx, min.width);
                  }

                  if (`$top`) {
                     h = RangesKt.coerceAtLeast((`$startBounds`.element as Rectangle).height - dy, min.height);
                     y = (`$startBounds`.element as Rectangle).y + (`$startBounds`.element as Rectangle).height - h;
                  }

                  if (`$bottom`) {
                     h = RangesKt.coerceAtLeast((`$startBounds`.element as Rectangle).height + dy, min.height);
                  }

                  `$window`.setBounds(x, y, w, h);
                  return Unit.INSTANCE;
               }
            }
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

   val var33: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var33 != null) {
      var33.updateScope(MainKt::Handle$lambda$2);
   }
}

private suspend fun animateBounds(window: Window, to: Rectangle, ms: Int = ...) {
   var `$continuation`: Continuation;
   label37: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label37;
         }
      }

      `$continuation` = new ContinuationImpl(`$completion`) {
         Object L$0;
         Object L$1;
         Object L$2;
         int I$0;
         long J$0;
         double D$0;
         double D$1;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return MainKt.access$animateBounds(null, null, 0, this as Continuation);
         }
      };
   }

   val `$result`: Any = `$continuation`.result;
   val var13: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var from: Rectangle;
   var start: Long;
   switch ($continuation.label) {
      case 0:
         ResultKt.throwOnFailure(`$result`);
         from = window.getBounds();
         if (from == to) {
            return Unit.INSTANCE;
         }

         start = System.nanoTime();
         break;
      case 1:
         val e: Double = `$continuation`.D$1;
         val t: Double = `$continuation`.D$0;
         start = `$continuation`.J$0;
         ms = `$continuation`.I$0;
         from = `$continuation`.L$2 as Rectangle;
         to = `$continuation`.L$1 as Rectangle;
         window = `$continuation`.L$0 as Window;
         ResultKt.throwOnFailure(`$result`);
         break;
      default:
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
   }

   val var10000: Function1;
   do {
      val var14: Double = RangesKt.coerceIn((double)(System.nanoTime() - start) / 1000000.0 / (double)ms, 0.0, 1.0);
      val var15: Double = 1 - Math.pow((double)1 - var14, 3.0);
      window.setBounds(
         animateBounds$lerp(var15, from.x, to.x),
         animateBounds$lerp(var15, from.y, to.y),
         animateBounds$lerp(var15, from.width, to.width),
         animateBounds$lerp(var15, from.height, to.height)
      );
      if (var14 >= 1.0) {
         return Unit.INSTANCE;
      }

      var10000 = MainKt::animateBounds$lambda$0;
      `$continuation`.L$0 = window;
      `$continuation`.L$1 = to;
      `$continuation`.L$2 = from;
      `$continuation`.I$0 = ms;
      `$continuation`.J$0 = start;
      `$continuation`.D$0 = var14;
      `$continuation`.D$1 = var15;
      `$continuation`.label = 1;
   } while (MonotonicFrameClockKt.withFrameNanos(var10000, $continuation) != var13);

   return var13;
}

@JvmSynthetic
fun `animateBounds$default`(var0: Window, var1: Rectangle, var2: Int, var3: Continuation, var4: Int, var5: Any): Any {
   if ((var4 and 4) != 0) {
      var2 = 280;
   }

   return animateBounds(var0, var1, var2, var3);
}

fun `main$lambda$7$13$4`(`$maximized$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$maximized$delegate` as State).getValue() as java.lang.Boolean;
}

fun `main$lambda$7$13$5`(`$maximized$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$maximized$delegate`.setValue(var1);
}

fun `main$lambda$7$13$7`(`$restore$delegate`: MutableState<Rectangle>): Rectangle {
   return (`$restore$delegate` as State).getValue() as Rectangle;
}

fun `main$lambda$7$13$8`(`$restore$delegate`: MutableState<Rectangle>, var1: Rectangle) {
   `$restore$delegate`.setValue(var1);
}

fun `main$lambda$7$13$10`(`$maximizedBeforeMini$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$maximizedBeforeMini$delegate` as State).getValue() as java.lang.Boolean;
}

fun `main$lambda$7$13$11`(`$maximizedBeforeMini$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$maximizedBeforeMini$delegate`.setValue(var1);
}

fun `main$lambda$7$13$14`(`$beforeMini$delegate`: MutableState<Rectangle>): Rectangle {
   return (`$beforeMini$delegate` as State).getValue() as Rectangle;
}

fun `main$lambda$7$13$15`(`$beforeMini$delegate`: MutableState<Rectangle>, var1: Rectangle) {
   `$beforeMini$delegate`.setValue(var1);
}

fun `main$lambda$7$13$23`(`$wasMinimized$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$wasMinimized$delegate` as State).getValue() as java.lang.Boolean;
}

fun `main$lambda$7$13$24`(`$wasMinimized$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$wasMinimized$delegate`.setValue(var1);
}

fun `main$lambda$7$1`(`$splash$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$splash$delegate` as State).getValue() as java.lang.Boolean;
}

fun `main$lambda$7$2`(`$splash$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$splash$delegate`.setValue(var1);
}

fun `main$lambda$7$4`(`$mainCreated$delegate`: MutableState<java.lang.Boolean>): Boolean {
   return (`$mainCreated$delegate` as State).getValue() as java.lang.Boolean;
}

fun `main$lambda$7$5`(`$mainCreated$delegate`: MutableState<java.lang.Boolean>, var1: Boolean) {
   `$mainCreated$delegate`.setValue(var1);
}

fun `animateBounds$lerp`(e: Double, a: Int, b: Int): Int {
   return (int)(a + (b - a) * e);
}

fun `main$lambda$2`(var0: Thread, e: java.lang.Throwable) {
   val var10000: Diag = Diag.INSTANCE;
   var10000.log(ExceptionsKt.stackTraceToString(e));
}

fun `main$lambda$3$0`(): MemoryCache {
   return new Builder().maxSizeBytes(41943040L).build();
}

fun `main$lambda$3`(context: PlatformContext): ImageLoader {
   return new coil3.ImageLoader.Builder(context).memoryCache(MainKt::main$lambda$3$0).build();
}

fun `main$lambda$5`(`$closing`: AtomicBoolean, `$player`: PlayerController): Unit {
   if (`$closing`.compareAndSet(false, true)) {
      try {
         ThumbBarService.INSTANCE.stop();
         val var13: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var11: java.lang.Throwable) {
         val var2: Any = Result.constructor-impl(ResultKt.createFailure(var11));
      }

      try {
         `$player`.shutdown();
         val var16: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var10: java.lang.Throwable) {
         val var14: Any = Result.constructor-impl(ResultKt.createFailure(var10));
      }

      try {
         IslandHost.INSTANCE.stop();
         val var19: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var9: java.lang.Throwable) {
         val var17: Any = Result.constructor-impl(ResultKt.createFailure(var9));
      }

      try {
         Store.INSTANCE.flush();
         val var22: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var8: java.lang.Throwable) {
         val var20: Any = Result.constructor-impl(ResultKt.createFailure(var8));
      }

      try {
         Engine.INSTANCE.stop();
         val var25: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var7: java.lang.Throwable) {
         val var23: Any = Result.constructor-impl(ResultKt.createFailure(var7));
      }

      try {
         if (Store.INSTANCE.getSettings().getClearCacheOnExit()) {
            StreamCache.INSTANCE.clear();
         }

         val var28: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var6: java.lang.Throwable) {
         val var26: Any = Result.constructor-impl(ResultKt.createFailure(var6));
      }

      try {
         SpotifyWeb.INSTANCE.killLive();
         val var31: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var5: java.lang.Throwable) {
         val var29: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      try {
         SystemServices.INSTANCE.stop();
         val var34: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var4: java.lang.Throwable) {
         val var32: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      Diag.INSTANCE.end();
   }

   return Unit.INSTANCE;
}

fun `main$lambda$6`(`$finish`: Function0) {
   `$finish`.invoke();
}

fun `main$lambda$7$6$0`(`$mainCreated$delegate`: MutableState): Unit {
   main$lambda$7$5(`$mainCreated$delegate`, true);
   return Unit.INSTANCE;
}

fun `main$lambda$7$7$0`(`$splash$delegate`: MutableState): Unit {
   main$lambda$7$2(`$splash$delegate`, false);
   return Unit.INSTANCE;
}

fun `main$lambda$7$11$0`(`$quit`: Function0): Unit {
   SystemServices.INSTANCE.closeRequested(`$quit`);
   return Unit.INSTANCE;
}

fun `main$lambda$7$12$0`(`$closeWindow`: Function0): Unit {
   `$closeWindow`.invoke();
   return Unit.INSTANCE;
}

fun `main$lambda$7$13$12$0`(`$this_Window`: FrameWindowScope, `$skinNow`: Skin): Unit {
   val z: Float = Display.INSTANCE.getZoom();
   val a: Rectangle = Display.INSTANCE.getWorkArea();
   `$this_Window`.getWindow()
      .setMinimumSize(
         if (Mini.INSTANCE.getActive())
            new Dimension(380, 150)
            else
            new Dimension(Math.min((int)((float)980 * z), a.width), Math.min((int)((float)640 * z), a.height))
      );
   `$this_Window`.getWindow().setBackground(new Color(ColorKt.toArgb-8_81llA(`$skinNow`.getBg-0d7_KjU())));
   WindowControl.INSTANCE.setWindow(`$this_Window`.getWindow() as Window);
   return Unit.INSTANCE;
}

fun `main$lambda$7$13$27$0$0`(`$reveal`: Animatable, `$this$graphicsLayer`: GraphicsLayerScope): Unit {
   `$this$graphicsLayer`.setAlpha((`$reveal`.getValue() as java.lang.Number).floatValue());
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1256815996, startOffset = 23639, endOffset = 24162)
fun `main$lambda$7$13$27`(
   `$reveal`: Animatable,
   `$shape`: Shape,
   `$skinNow`: Skin,
   `$maximized$delegate`: MutableState,
   `$player`: PlayerController,
   `$host`: <unrepresentable>,
   `$this_Window`: FrameWindowScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C475@23769L24,472@23657L491:Main.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(1256815996, `$changed`, -1, "com.auralys.desktop.main.<anonymous>.<anonymous>.<anonymous> (Main.kt:472)");
      }

      val var10000: Modifier = SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 914366164, "CC(remember):Main.kt#9igjgp");
      val `propagateMinConstraints$iv`: Boolean = `$composer`.changedInstance(`$reveal`);
      val `$changed$iv`: Any = `$composer`.rememberedValue();
      var var46: Any;
      if (!`propagateMinConstraints$iv` && `$changed$iv` != Composer.Companion.getEmpty()) {
         var46 = `$changed$iv`;
      } else {
         var46 = MainKt::main$lambda$7$13$27$0$0;
         `$composer`.updateRememberedValue(var46);
         var46 = var46;
      }

      val `modifier$iv`: Function1 = var46 as Function1;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var39: Modifier = ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(var10000, `modifier$iv`), `$shape`)
         .then(
            if (main$lambda$7$13$4(`$maximized$delegate`))
               Modifier.Companion as Modifier
               else
               BorderKt.border-xT4_qwU(Modifier.Companion as Modifier, Dp.constructor-impl((float)1), `$skinNow`.getHairline-0d7_KjU(), `$shape`)
         );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
      );
      val var44: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
      val `$changed$iv$iv`: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var39);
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
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var44, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(
         `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
      );
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
      val `$changed$ivx`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$main_u24lambda_u247_u2413_u2427_u241`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1625599382, "C479@23979L79:Main.kt#31dvcs");
      AppKt.App(
         `$player`,
         `$host`,
         ExtraRules.INSTANCE.startRoute(Store.INSTANCE.getSettings().getStartPage()),
         false,
         false,
         null,
         `$composer`,
         48 or PlayerController.$stable,
         56
      );
      if (!main$lambda$7$13$4(`$maximized$delegate`) && !Mini.INSTANCE.getActive()) {
         `$composer`.startReplaceGroup(-640293879);
         ComposerKt.sourceInformation(`$composer`, "480@24111L19");
         ResizeEdges(`$this_Window`.getWindow() as Window, `$composer`, ComposeWindow.$stable);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1625744492);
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

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 252815932, startOffset = 13538, endOffset = 24172)
fun `main$lambda$7$13`(
   `$player`: PlayerController,
   `$state`: WindowState,
   `$withSplash`: Boolean,
   `$splash$delegate`: MutableState,
   `$closeWindow`: Function0,
   `$winW`: Int,
   `$winH`: Int,
   `$this$Window`: FrameWindowScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(
      `$composer`,
      "C295@13676L28,296@13730L83,297@13874L447,297@13851L470,306@14486L350,306@14465L371,317@14866L34,318@14928L45,319@15013L34,321@15119L371,321@15108L382,328@15540L24,329@15595L45,330@15733L975,330@15678L1030,350@16851L100,350@16830L121,355@17134L89,355@17113L110,360@17425L264,360@17404L285,369@17885L404,369@17864L425,380@18476L924,380@18455L945,398@19527L34,401@19823L418,401@19802L439,413@20282L3044,469@23403L7,471@23639L523,471@23538L624:Main.kt#31dvcs"
   );
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$Window`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(252815932, `$dirty`, -1, "com.auralys.desktop.main.<anonymous>.<anonymous> (Main.kt:295)");
      }

      TaskbarThumbsKt.ThumbBarHost(`$this$Window`.getWindow() as Window, `$player`, `$composer`, ComposeWindow.$stable or PlayerController.$stable shl 3);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1857018993, "CC(remember):Main.kt#9igjgp");
      var scope: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (scope === Composer.Companion.getEmpty()) {
         val away: Any = AnimatableKt.Animatable$default(if (`$withSplash`) 0.0F else 1.0F, 0.0F, 2, null);
         `$composer`.updateRememberedValue(away);
         var10000 = away;
      } else {
         var10000 = scope;
      }

      val `maximized$delegate`: Animatable = var10000 as Animatable;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = main$lambda$7$1(`$splash$delegate`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1857014021, "CC(remember):Main.kt#9igjgp");
      var var38: Boolean = `$composer`.changedInstance(`maximized$delegate`);
      scope = `$composer`.rememberedValue();
      var var182: Any;
      if (!var38 && scope != Composer.Companion.getEmpty()) {
         var182 = scope;
      } else {
         var182 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`maximized$delegate`, `$splash$delegate`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$reveal = `$reveal`;
               this.$splash$delegate = `$splash$delegate`;
            }

            public final Object invokeSuspend(Object $result) {
               val var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     if (MainKt.access$main$lambda$7$1(this.$splash$delegate)) {
                        return Unit.INSTANCE;
                     }

                     val var10000: Animatable = this.$reveal;
                     val var10001: java.lang.Float = Boxing.boxFloat(1.0F);
                     val var10002: AnimationSpec = AnimationSpecKt.tween$default(520, 0, EasingKt.getFastOutSlowInEasing(), 2, null) as AnimationSpec;
                     val var10005: Continuation = this as Continuation;
                     this.label = 1;
                     if (Animatable.animateTo$default(var10000, var10001, var10002, null, null, var10005, 12, null) === var4) {
                        return var4;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Toasts.INSTANCE.windowReady();
               val var5: java.lang.String = Store.INSTANCE.takeNotice();
               if (var5 != null) {
                  Toasts.show$default(Toasts.INSTANCE, var5, true, null, null, 12, null);
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$reveal, this.$splash$delegate, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var182);
         var182 = var182;
      }

      val var34: Function2 = var182 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var34, `$composer`, 0);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856994534, "CC(remember):Main.kt#9igjgp");
      var38 = `$composer`.changedInstance(`$state`) or (`$dirty` and 14) == 4;
      scope = `$composer`.rememberedValue();
      if (!var38 && scope != Composer.Companion.getEmpty()) {
         var182 = scope;
      } else {
         var182 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$state`, `$this$Window`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$state = `$state`;
               this.$this_Window = `$this_Window`;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10001: Continuation = this as Continuation;
                     this.label = 1;
                     if (DelayKt.delay(1000L, var10001) === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               val var3: Continuation;
               do {
                  if (SingleInstance.INSTANCE.woken()) {
                     WindowControl.INSTANCE.show();
                     this.$state.setMinimized(false);
                     this.$this_Window.getWindow().toFront();
                     this.$this_Window.getWindow().requestFocus();
                  }

                  var3 = this as Continuation;
                  this.label = 1;
               } while (DelayKt.delay(1000L, var3) != var2);

               return var2;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$state, this.$this_Window, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var182);
         var182 = var182;
      }

      val var35: Function2 = var182 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var35, `$composer`, 6);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856982690, "CC(remember):Main.kt#9igjgp");
      val `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val var74: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var74);
         var10000 = var74;
      } else {
         var10000 = `it$ivx`;
      }

      val `restore$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856980695, "CC(remember):Main.kt#9igjgp");
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxx` === Composer.Companion.getEmpty()) {
         val var81: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(var81);
         var10000 = var81;
      } else {
         var10000 = `it$ivxx`;
      }

      val var40: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856977986, "CC(remember):Main.kt#9igjgp");
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxx` === Composer.Companion.getEmpty()) {
         val var94: Any = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(var94);
         var10000 = var94;
      } else {
         var10000 = `it$ivxxx`;
      }

      val var45: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var46: Skin = Appearances.INSTANCE.current();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856974257, "CC(remember):Main.kt#9igjgp");
      val `invalid$ivx`: Boolean = (`$dirty` and 14) == 4 or `$composer`.changed(var46);
      var `it$ivxxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxxxx`;
      } else {
         val `this_$iv`: Any = MainKt::main$lambda$7$13$12$0;
         `$composer`.updateRememberedValue(`this_$iv`);
         var10000 = `this_$iv`;
      }

      scope = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.SideEffect((Function0)scope, `$composer`, 0);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 773894976, "CC(rememberCoroutineScope)N(getContext)763@35102L68:Effects.kt#9igjgp");
      ComposerKt.sourceInformationMarkerStart(`$composer`, 683736516, "CC(remember):Effects.kt#9igjgp");
      var `$changed$iv`: Any = `$composer`.rememberedValue();
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var155: Any = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE as CoroutineContext, `$composer`);
         `$composer`.updateRememberedValue(var155);
         var10000 = var155;
      } else {
         var10000 = `$changed$iv`;
      }

      val var29: CoroutineScope = var10000 as CoroutineScope;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856959351, "CC(remember):Main.kt#9igjgp");
      var `it$ivxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         val var129: Any = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
         `$composer`.updateRememberedValue(var129);
         var10000 = var129;
      } else {
         var10000 = `it$ivxxxxx`;
      }

      `it$ivxx` = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      var10000 = Mini.INSTANCE.getActive();
      var182 = Store.INSTANCE.getSettings().getMiniLyrics();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856954005, "CC(remember):Main.kt#9igjgp");
      val `invalid$ivxx`: Boolean = (`$dirty` and 14) == 4;
      `it$ivxxxxx` = `$composer`.rememberedValue();
      val var10002: Any;
      if (!`invalid$ivxx` && `it$ivxxxxx` != Composer.Companion.getEmpty()) {
         var10002 = `it$ivxxxxx`;
      } else {
         val var33: Function2 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
               `$this$Window`, (MutableState<Rectangle>)`it$ivxx`, `restore$delegate`, var45, null
            ) {
               int I$0;
               int I$1;
               Object L$0;
               int label;

               {
                  super(2, `$completionx`);
                  this.$this_Window = `$this_Window`;
                  this.$beforeMini$delegate = `$beforeMini$delegate`;
                  this.$maximized$delegate = `$maximized$delegate`;
                  this.$maximizedBeforeMini$delegate = `$maximizedBeforeMini$delegate`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        if (Mini.INSTANCE.getActive()) {
                           if (MainKt.access$main$lambda$7$13$14(this.$beforeMini$delegate) == null) {
                              MainKt.access$main$lambda$7$13$15(this.$beforeMini$delegate, this.$this_Window.getWindow().getBounds());
                              MainKt.access$main$lambda$7$13$11(this.$maximizedBeforeMini$delegate, MainKt.access$main$lambda$7$13$4(this.$maximized$delegate));
                           }

                           MainKt.access$main$lambda$7$13$5(this.$maximized$delegate, false);
                           val hx: Int = if (Store.INSTANCE.getSettings().getMiniLyrics()) 282 else 184;
                           var var15: Rectangle = MainKt.access$main$lambda$7$13$14(this.$beforeMini$delegate);
                           if (var15 == null) {
                              var15 = this.$this_Window.getWindow().getBounds();
                           }

                           val rightx: Int = var15.x + var15.width;
                           this.$this_Window.getWindow().setAlwaysOnTop(true);
                           val var16: Window = this.$this_Window.getWindow() as Window;
                           val var10001: Rectangle = new Rectangle(rightx - 500, RangesKt.coerceAtLeast(this.$this_Window.getWindow().getY(), 20) + 0, 500, hx);
                           val var10003: Continuation = this as Continuation;
                           this.I$0 = hx;
                           this.I$1 = rightx;
                           this.label = 1;
                           if (MainKt.animateBounds$default(var16, var10001, 0, var10003, 4, null) === var7) {
                              return var7;
                           }

                           return Unit.INSTANCE;
                        }

                        this.$this_Window.getWindow().setAlwaysOnTop(false);
                        val var10000: Rectangle = MainKt.access$main$lambda$7$13$14(this.$beforeMini$delegate);
                        if (var10000 != null) {
                           val var14: Window = this.$this_Window.getWindow() as Window;
                           this.L$0 = SpillingKt.nullOutSpilledVariable(var10000);
                           this.label = 2;
                           if (MainKt.animateBounds$default(var14, var10000, 0, this, 4, null) === var7) {
                              return var7;
                           }
                        }
                        break;
                     case 1:
                        val right: Int = this.I$1;
                        val h: Int = this.I$0;
                        ResultKt.throwOnFailure(`$result`);
                        return Unit.INSTANCE;
                     case 2:
                        val it: Rectangle = this.L$0 as Rectangle;
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  if (MainKt.access$main$lambda$7$13$14(this.$beforeMini$delegate) != null) {
                     MainKt.access$main$lambda$7$13$5(this.$maximized$delegate, MainKt.access$main$lambda$7$13$10(this.$maximizedBeforeMini$delegate));
                  }

                  MainKt.access$main$lambda$7$13$15(this.$beforeMini$delegate, null);
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (
                     new <anonymous constructor>(
                        this.$this_Window, this.$beforeMini$delegate, this.$maximized$delegate, this.$maximizedBeforeMini$delegate, `$completion`
                     )
                  ) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var33);
         var10002 = var33;
      }

      `it$ivxx` = var10002 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, var182, (Function2)`it$ivxx`, `$composer`, 0);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856919104, "CC(remember):Main.kt#9igjgp");
      val `invalid$ivxxx`: Boolean = `$composer`.changedInstance(`maximized$delegate`);
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxx` && `it$ivxxxxx` != Composer.Companion.getEmpty()) {
         var182 = `it$ivxxxxx`;
      } else {
         var182 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`maximized$delegate`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$reveal = `$reveal`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10001: Continuation = this as Continuation;
                     this.label = 1;
                     if (DelayKt.delay(2500L, var10001) === var2) {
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

               if ((this.$reveal.getValue() as java.lang.Number).floatValue() < 1.0F) {
                  val var10000: Animatable = this.$reveal;
                  val var3: java.lang.Float = Boxing.boxFloat(1.0F);
                  val var10002: Continuation = this as Continuation;
                  this.label = 2;
                  if (var10000.snapTo(var3, var10002) === var2) {
                     return var2;
                  }
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$reveal, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var182);
         var182 = var182;
      }

      `it$ivxx` = var182 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivxx`, `$composer`, 6);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856910059, "CC(remember):Main.kt#9igjgp");
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         var182 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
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
                     if (DelayKt.delay(5000L, var10001) === var2) {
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

               val var10000: Updater = Updater.INSTANCE;
               val var10002: Continuation = this as Continuation;
               this.label = 2;
               return if (var10000.check(false, var10002) === var2) var2 else Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var182);
         var182 = var182;
      } else {
         var182 = `it$ivxxxxx`;
      }

      `it$ivxx` = var182 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivxx`, `$composer`, 6);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856900572, "CC(remember):Main.kt#9igjgp");
      val `invalid$ivxxxx`: Boolean = `$composer`.changedInstance(`$player`) or (`$dirty` and 14) == 4 or `$composer`.changedInstance(`$state`);
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (!`invalid$ivxxxx` && `it$ivxxxxx` != Composer.Companion.getEmpty()) {
         var182 = `it$ivxxxxx`;
      } else {
         var182 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`$player`, `$this$Window`, `$state`, null) {
            int label;

            {
               super(2, `$completionx`);
               this.$player = `$player`;
               this.$this_Window = `$this_Window`;
               this.$state = `$state`;
            }

            public final Object invokeSuspend(Object $result) {
               val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure(`$result`);
                     val var10001: Continuation = this as Continuation;
                     this.label = 1;
                     if (DelayKt.delay(2500L, var10001) === var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure(`$result`);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               IslandHost.INSTANCE.start(this.$player, this.$this_Window.getWindow() as Window, <unrepresentable>::invokeSuspend$lambda$0);
               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (new <anonymous constructor>(this.$player, this.$this_Window, this.$state, `$completion`)) as Continuation<Unit>;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
            }

            private static final Unit invokeSuspend$lambda$0(WindowState $state, FrameWindowScope $this_Window) {
               `$state`.setMinimized(false);
               `$this_Window`.getWindow().toFront();
               `$this_Window`.getWindow().requestFocus();
               return Unit.INSTANCE;
            }
         }) as Function2;
         `$composer`.updateRememberedValue(var182);
         var182 = var182;
      }

      `it$ivxx` = var182 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivxx`, `$composer`, 6);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856885712, "CC(remember):Main.kt#9igjgp");
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         var182 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int label;

               {
                  super(2, `$completion`);
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               public final Object invokeSuspend(Object $result) {
                  var var2: Any;
                  label27: {
                     var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           if (!RenderMode.INSTANCE.getRaisedThisRun()) {
                              break label27;
                           }

                           val var10001: Continuation = this as Continuation;
                           this.label = 1;
                           if (DelayKt.delay(1500L, var10001) === var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure(`$result`);
                           break;
                        case 2:
                           ResultKt.throwOnFailure(`$result`);
                           Diag.INSTANCE.beat();
                           break label27;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     Toasts.show$default(
                        Toasts.INSTANCE,
                        "Auralys sempat bermasalah saat dibuka, jadi sekarang memakai mode grafis yang lebih kompatibel. Ubah di Pengaturan > Tampilan > Mode grafis.",
                        false,
                        null,
                        null,
                        14,
                        null
                     );
                  }

                  while (true) {
                     val var3: Continuation = this as Continuation;
                     this.label = 2;
                     if (DelayKt.delay(30000L, var3) === var2) {
                        return var2;
                     }

                     Diag.INSTANCE.beat();
                  }
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var182);
         var182 = var182;
      } else {
         var182 = `it$ivxxxxx`;
      }

      `it$ivxx` = var182 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivxx`, `$composer`, 6);
      var10000 = Unit.INSTANCE;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856866280, "CC(remember):Main.kt#9igjgp");
      `it$ivxxxxx` = `$composer`.rememberedValue();
      if (`it$ivxxxxx` === Composer.Companion.getEmpty()) {
         var182 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
               int I$0;
               int I$1;
               long J$0;
               int label;

               {
                  super(2, `$completion`);
               }

               // $VF: Irreducible bytecode was duplicated to produce valid code
               public final Object invokeSuspend(Object $result) {
                  val var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var seen: Int;
                  var burst: Int;
                  var since: Long;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        seen = Engine.INSTANCE.getUnderruns();
                        burst = 0;
                        since = System.nanoTime();
                        val var10001: Continuation = this as Continuation;
                        this.I$0 = seen;
                        this.I$1 = 0;
                        this.J$0 = since;
                        this.label = 1;
                        if (DelayKt.delay(4000L, var10001) === var8) {
                           return var8;
                        }
                        break;
                     case 1:
                        since = this.J$0;
                        burst = this.I$1;
                        seen = this.I$0;
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  val var9: Continuation;
                  do {
                     val now: Int = Engine.INSTANCE.getUnderruns();
                     if (now > seen) {
                        burst += now - seen;
                        seen = now;
                     }

                     if (System.nanoTime() - since > 60000000000L) {
                        burst = 0;
                        since = System.nanoTime();
                     }

                     if (burst >= 3 && Store.INSTANCE.getSettings().getPerf() < 2 && !Store.INSTANCE.getSettings().getPerfLowered()) {
                        val next: Int = Store.INSTANCE.getSettings().getPerf() + 1;
                        Store.INSTANCE.update(<unrepresentable>::invokeSuspend$lambda$0);
                        Toasts.show$default(
                           Toasts.INSTANCE,
                           "Suara sempat putus-putus, jadi Auralys memakai Mode ${if (next == 2) "Ringan" else "Seimbang"} supaya lebih lancar. Ubah di Pengaturan > Tampilan.",
                           false,
                           null,
                           null,
                           14,
                           null
                        );
                        burst = 0;
                     }

                     var9 = this as Continuation;
                     this.I$0 = seen;
                     this.I$1 = burst;
                     this.J$0 = since;
                     this.label = 1;
                  } while (DelayKt.delay(4000L, var9) != var8);

                  return var8;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }

               private static final Settings invokeSuspend$lambda$0(int $next, Settings it) {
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
                     `$next`,
                     false,
                     0,
                     false,
                     false,
                     false,
                     false,
                     false,
                     false,
                     false,
                     true,
                     null,
                     false,
                     0,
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
                     -536870913,
                     -129,
                     -1,
                     1023,
                     null
                  );
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var182);
         var182 = var182;
      } else {
         var182 = `it$ivxxxxx`;
      }

      `it$ivxx` = var182 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivxx`, `$composer`, 6);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856833538, "CC(remember):Main.kt#9igjgp");
      var `it$ivxxxxxx`: Any = `$composer`.rememberedValue();
      if (`it$ivxxxxxx` === Composer.Companion.getEmpty()) {
         `$changed$iv` = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
         `$composer`.updateRememberedValue(`$changed$iv`);
         var10000 = `$changed$iv`;
      } else {
         var10000 = `it$ivxxxxxx`;
      }

      `it$ivxxx` = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var80: Boolean = `$state`.isMinimized() || WindowControl.INSTANCE.getHidden();
      var10000 = var80;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856823682, "CC(remember):Main.kt#9igjgp");
      val `invalid$ivxxxxx`: Boolean = `$composer`.changed(var80) or `$composer`.changedInstance(`maximized$delegate`);
      val `it$ivxxxxxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivxxxxx` && `it$ivxxxxxxx` != Composer.Companion.getEmpty()) {
         var182 = `it$ivxxxxxxx`;
      } else {
         var182 = (
            new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var80, `maximized$delegate`, (MutableState<java.lang.Boolean>)`it$ivxxx`, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$away = `$away`;
                  this.$reveal = `$reveal`;
                  this.$wasMinimized$delegate = `$wasMinimized$delegate`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        WindowActivity.INSTANCE.setMinimized(this.$away);
                        if (this.$away) {
                           MainKt.access$main$lambda$7$13$24(this.$wasMinimized$delegate, true);
                           return Unit.INSTANCE;
                        }

                        if (!MainKt.access$main$lambda$7$13$23(this.$wasMinimized$delegate)) {
                           return Unit.INSTANCE;
                        }

                        MainKt.access$main$lambda$7$13$24(this.$wasMinimized$delegate, false);
                        val var10000: Animatable = this.$reveal;
                        val var10001: java.lang.Float = Boxing.boxFloat(0.0F);
                        val var10002: Continuation = this as Continuation;
                        this.label = 1;
                        if (var10000.snapTo(var10001, var10002) === var2) {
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

                  val var3: Animatable = this.$reveal;
                  val var4: java.lang.Float = Boxing.boxFloat(1.0F);
                  val var5: AnimationSpec = AnimationSpecKt.tween$default(320, 0, EasingKt.getFastOutSlowInEasing(), 2, null) as AnimationSpec;
                  val var10005: Continuation = this as Continuation;
                  this.label = 2;
                  return if (Animatable.animateTo$default(var3, var4, var5, null, null, var10005, 12, null) === var2) var2 else Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$away, this.$reveal, this.$wasMinimized$delegate, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }
         ) as Function2;
         `$composer`.updateRememberedValue(var182);
         var182 = var182;
      }

      `it$ivxxxx` = var182 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      EffectsKt.LaunchedEffect(var10000, (Function2)`it$ivxxxx`, `$composer`, 0);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1856806368, "CC(remember):Main.kt#9igjgp");
      `$changed$iv` = `$composer`.rememberedValue();
      if (`$changed$iv` === Composer.Companion.getEmpty()) {
         val var156: Any = new WindowHost(`restore$delegate`, `$closeWindow`, var29, `maximized$delegate`, `$state`, `$this$Window`, `$winW`, `$winH`, var40) {
            {
               this.$maximized$delegate = `$maximized$delegate`;
               this.$closeWindow = `$closeWindow`;
               this.$scope = `$scope`;
               this.$reveal = `$reveal`;
               this.$state = `$state`;
               this.$this_Window = `$this_Window`;
               this.$winW = `$winW`;
               this.$winH = `$winH`;
               this.$restore$delegate = `$restore$delegate`;
            }

            @Override
            public boolean getMaximized() {
               return MainKt.access$main$lambda$7$13$4(this.$maximized$delegate);
            }

            @Override
            public void close() {
               this.$closeWindow.invoke();
            }

            @Override
            public void minimize() {
               BuildersKt.launch$default(
                  this.$scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$reveal, this.$state, null) {
                     int label;

                     {
                        super(2, `$completionx`);
                        this.$reveal = `$reveal`;
                        this.$state = `$state`;
                     }

                     public final Object invokeSuspend(Object $result) {
                        val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              val var10000: Animatable = this.$reveal;
                              val var10001: java.lang.Float = Boxing.boxFloat(0.0F);
                              val var10002: AnimationSpec = AnimationSpecKt.tween$default(170, 0, null, 6, null) as AnimationSpec;
                              val var10005: Continuation = this as Continuation;
                              this.label = 1;
                              if (Animatable.animateTo$default(var10000, var10001, var10002, null, null, var10005, 12, null) === var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        this.$state.setMinimized(true);
                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (new <anonymous constructor>(this.$reveal, this.$state, `$completion`)) as Continuation<Unit>;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }) as Function2, 3, null
               );
            }

            @Override
            public void toggleMaximize() {
               if (MainKt.access$main$lambda$7$13$4(this.$maximized$delegate)) {
                  var var10000: Rectangle = MainKt.access$main$lambda$7$13$7(this.$restore$delegate);
                  if (var10000 == null) {
                     var10000 = new Rectangle(this.$this_Window.getWindow().getX() + 60, this.$this_Window.getWindow().getY() + 40, this.$winW, this.$winH);
                  }

                  val gc: Rectangle = var10000;
                  MainKt.access$main$lambda$7$13$5(this.$maximized$delegate, false);
                  BuildersKt.launch$default(
                     this.$scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$this_Window, gc, null) {
                        int label;

                        {
                           super(2, `$completionx`);
                           this.$this_Window = `$this_Window`;
                           this.$target = `$target`;
                        }

                        public final Object invokeSuspend(Object $result) {
                           val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure(`$result`);
                                 val var10000x: Window = this.$this_Window.getWindow() as Window;
                                 val var10001: Rectangle = this.$target;
                                 val var10003: Continuation = this as Continuation;
                                 this.label = 1;
                                 if (MainKt.animateBounds$default(var10000x, var10001, 0, var10003, 4, null) === var2) {
                                    return var2;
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
                           return (new <anonymous constructor>(this.$this_Window, this.$target, `$completion`)) as Continuation<Unit>;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                           return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                        }
                     }) as Function2, 3, null
                  );
               } else {
                  MainKt.access$main$lambda$7$13$8(this.$restore$delegate, this.$this_Window.getWindow().getBounds());
                  val var5: GraphicsConfiguration = this.$this_Window.getWindow().getGraphicsConfiguration();
                  val screen: Rectangle = var5.getBounds();
                  val inset: Insets = Toolkit.getDefaultToolkit().getScreenInsets(var5);
                  val target: Rectangle = new Rectangle(
                     screen.x + inset.left, screen.y + inset.top, screen.width - inset.left - inset.right, screen.height - inset.top - inset.bottom
                  );
                  MainKt.access$main$lambda$7$13$5(this.$maximized$delegate, true);
                  BuildersKt.launch$default(
                     this.$scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$this_Window, target, null) {
                        int label;

                        {
                           super(2, `$completionx`);
                           this.$this_Window = `$this_Window`;
                           this.$target = `$target`;
                        }

                        public final Object invokeSuspend(Object $result) {
                           val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure(`$result`);
                                 val var10000: Window = this.$this_Window.getWindow() as Window;
                                 val var10001: Rectangle = this.$target;
                                 val var10003: Continuation = this as Continuation;
                                 this.label = 1;
                                 if (MainKt.animateBounds$default(var10000, var10001, 0, var10003, 4, null) === var2) {
                                    return var2;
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
                           return (new <anonymous constructor>(this.$this_Window, this.$target, `$completion`)) as Continuation<Unit>;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                           return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                        }
                     }) as Function2, 3, null
                  );
               }
            }

            @Composable
            @ComposableInferredTarget(
               scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
            )
            @FunctionKeyMeta(
               key = -409352460,
               startOffset = 21852,
               endOffset = 23286
            )
            @Override
            public void DragArea(Modifier modifier, Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, int $changed) {
               `$composer`.startReplaceGroup(-409352460);
               ComposerKt.sourceInformation(`$composer`, "C(DragArea)N(modifier,content)444@21967L29,445@22045L29,448@22205L57,446@22103L1157:Main.kt#31dvcs");
               if (ComposerKt.isTraceInProgress()) {
                  ComposerKt.traceEventStart(
                     -409352460, `$changed`, -1, "com.auralys.desktop.main.<anonymous>.<anonymous>.<anonymous>.<no name provided>.DragArea (Main.kt:443)"
                  );
               }

               val startPointer: ObjectRef = new ObjectRef();
               var var10000: ObjectRef = startPointer;
               ComposerKt.sourceInformationMarkerStart(`$composer`, 1749280881, "CC(remember):Main.kt#9igjgp");
               val `$composer$iv`: Any = `$composer`.rememberedValue();
               var var59: Any;
               if (`$composer$iv` === Composer.Companion.getEmpty()) {
                  var59 = new Point();
                  var10000 = startPointer;
                  `$composer`.updateRememberedValue(var59);
                  var59 = var59;
               } else {
                  var59 = `$composer$iv`;
               }

               val startLocation: Point = var59 as Point;
               ComposerKt.sourceInformationMarkerEnd(`$composer`);
               var10000.element = startLocation;
               val var38: ObjectRef = new ObjectRef();
               var10000 = var38;
               ComposerKt.sourceInformationMarkerStart(`$composer`, 1749283377, "CC(remember):Main.kt#9igjgp");
               var `it$ivx`: Any = `$composer`.rememberedValue();
               if (`it$ivx` === Composer.Companion.getEmpty()) {
                  var59 = new Point();
                  var10000 = var38;
                  `$composer`.updateRememberedValue(var59);
                  var59 = var59;
               } else {
                  var59 = `it$ivx`;
               }

               val `modifier$iv`: Point = var59 as Point;
               ComposerKt.sourceInformationMarkerEnd(`$composer`);
               var10000.element = `modifier$iv`;
               var var58: Modifier = modifier;
               var59 = Unit.INSTANCE;
               ComposerKt.sourceInformationMarkerStart(`$composer`, 1749288525, "CC(remember):Main.kt#9igjgp");
               val var43: Boolean = (`$changed` and 896 xor 384) > 256 && `$composer`.changed(this) || (`$changed` and 384) == 256;
               `it$ivx` = `$composer`.rememberedValue();
               val var10002: Any;
               if (!var43 && `it$ivx` != Composer.Companion.getEmpty()) {
                  var10002 = `it$ivx`;
               } else {
                  val var37: PointerInputEventHandler = new PointerInputEventHandler(this) {
                     {
                        this.this$0 = `$receiver`;
                     }

                     public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                        val var10000x: Any = TapGestureDetectorKt.detectTapGestures$default(
                           `$this$invoke`, <unrepresentable>::invoke$lambda$0, null, null, null, `$completion`, 14, null
                        );
                        return if (var10000x === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000x else Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$0(<unrepresentable> this$0, Offset it) {
                        `this$0`.toggleMaximize();
                        return Unit.INSTANCE;
                     }
                  };
                  var58 = modifier;
                  `$composer`.updateRememberedValue(var37);
                  var10002 = var37;
               }

               val var39: PointerInputEventHandler = var10002 as PointerInputEventHandler;
               ComposerKt.sourceInformationMarkerEnd(`$composer`);
               val var40: Modifier = SuspendingPointerInputFilterKt.pointerInput(
                  SuspendingPointerInputFilterKt.pointerInput(var58, var59, var39),
                  Unit.INSTANCE,
                  new PointerInputEventHandler(startPointer, var38, this.$this_Window, this.$maximized$delegate) {
                     {
                        this.$startPointer = `$startPointer`;
                        this.$startLocation = `$startLocation`;
                        this.$this_Window = `$this_Window`;
                        this.$maximized$delegate = `$maximized$delegate`;
                     }

                     public final Object invoke(PointerInputScope $this$invoke, Continuation<? super Unit> $completion) {
                        val var10000: Any = DragGestureDetectorKt.detectDragGestures$default(
                           `$this$invoke`, <unrepresentable>::invoke$lambda$0, null, null, <unrepresentable>::invoke$lambda$1, `$completion`, 6, null
                        );
                        return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$0(ObjectRef $startPointer, ObjectRef $startLocation, FrameWindowScope $this_Window, Offset it) {
                        var var10001: Point = MouseInfo.getPointerInfo().getLocation();
                        `$startPointer`.element = var10001;
                        var10001 = `$this_Window`.getWindow().getLocation();
                        `$startLocation`.element = var10001;
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$1(
                        FrameWindowScope $this_Window,
                        ObjectRef $startLocation,
                        ObjectRef $startPointer,
                        MutableState $maximized$delegate,
                        PointerInputChange change,
                        Offset var5
                     ) {
                        if (!MainKt.access$main$lambda$7$13$4(`$maximized$delegate`)) {
                           change.consume();
                           val p: Point = MouseInfo.getPointerInfo().getLocation();
                           `$this_Window`.getWindow()
                              .setLocation(
                                 (`$startLocation`.element as Point).x + p.x - (`$startPointer`.element as Point).x,
                                 (`$startLocation`.element as Point).y + p.y - (`$startPointer`.element as Point).y
                              );
                        }

                        return Unit.INSTANCE;
                     }
                  }
               );
               ComposerKt.sourceInformationMarkerStart(
                  `$composer`, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo"
               );
               val var56: MeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
               val `$changed$iv$iv`: Int = 112 and 0 shl 3;
               ComposerKt.sourceInformationMarkerStart(
                  `$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh"
               );
               val `compositeKeyHash$iv$iv`: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
               val `localMap$iv$iv`: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
               val `materialized$iv$iv`: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var40);
               val `factory$iv$iv$iv`: Function0 = ComposeUiNode.Companion.getConstructor();
               val `$changed$iv$iv$iv`: Int = 6 or 896 and `$changed$iv$iv` shl 6;
               ComposerKt.sourceInformationMarkerStart(
                  `$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp"
               );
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
               androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var56, ComposeUiNode.Companion.getSetMeasurePolicy());
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$iv`, `localMap$iv$iv`, ComposeUiNode.Companion.getSetResolvedCompositionLocals()
               );
               androidx.compose.runtime.Updater.set-impl(
                  `$this$Layout_u24lambda_u240$iv$iv`, `compositeKeyHash$iv$iv`, ComposeUiNode.Companion.getSetCompositeKeyHash()
               );
               androidx.compose.runtime.Updater.reconcile-impl(
                  `$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion()
               );
               androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, `materialized$iv$iv`, ComposeUiNode.Companion.getSetModifier());
               val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
               ComposerKt.sourceInformationMarkerStart(`$composer`, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
               val `$changedx`: Int = 6 or 112 and 0 shr 6;
               val `$this$DragArea_u24lambda_u243`: BoxScope = BoxScopeInstance.INSTANCE as BoxScope;
               ComposerKt.sourceInformationMarkerStart(`$composer`, -1607029856, "C463@23249L9:Main.kt#31dvcs");
               content.invoke(`$composer`, 14 and `$changed` shr 3);
               ComposerKt.sourceInformationMarkerEnd(`$composer`);
               ComposerKt.sourceInformationMarkerEnd(`$composer`);
               `$composer`.endNode();
               ComposerKt.sourceInformationMarkerEnd(`$composer`);
               ComposerKt.sourceInformationMarkerEnd(`$composer`);
               ComposerKt.sourceInformationMarkerEnd(`$composer`);
               if (ComposerKt.isTraceInProgress()) {
                  ComposerKt.traceEventEnd();
               }

               `$composer`.endReplaceGroup();
            }
         };
         `$composer`.updateRememberedValue(var156);
         var10000 = var156;
      } else {
         var10000 = `$changed$iv`;
      }

      val var104: <unrepresentable> = var10000 as <unrepresentable>;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      val var105: Shape = RectangleShapeKt.getRectangleShape();
      `it$ivxxxxxx` = CompositionLocalsKt.getLocalDensity() as CompositionLocal;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
      val var154: Any = `$composer`.consume((CompositionLocal)`it$ivxxxxxx`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      CompositionLocalKt.CompositionLocalProvider(
         CompositionLocalsKt.getLocalDensity()
            .provides(DensityKt.Density((var154 as Density).getDensity() * Display.INSTANCE.getZoom(), (var154 as Density).getFontScale())),
         ComposableLambdaKt.rememberComposableLambda(1256815996, true, MainKt::main$lambda$7$13$27, `$composer`, 54) as Function2,
         `$composer`,
         48 or ProvidedValue.$stable
      );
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
@FunctionKeyMeta(key = -919605887, startOffset = 11359, endOffset = 24178)
fun `main$lambda$7`(
   `$withSplash`: Boolean, `$finish`: Function0, `$player`: PlayerController, `$this$application`: ApplicationScope, `$composer`: Composer, `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C258@11383L39,259@11450L40,271@12362L193,275@12575L89,281@12829L35,282@12903L39:Main.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$application`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-919605887, `$dirty`, -1, "com.auralys.desktop.main.<anonymous> (Main.kt:258)");
      }

      ComposerKt.sourceInformationMarkerStart(`$composer`, 1022006376, "CC(remember):Main.kt#9igjgp");
      var state: Any = `$composer`.rememberedValue();
      var var10000: Any;
      if (state === Composer.Companion.getEmpty()) {
         val `$this$cache$iv`: Any = SnapshotStateKt.mutableStateOf$default(`$withSplash`, null, 2, null);
         `$composer`.updateRememberedValue(`$this$cache$iv`);
         var10000 = `$this$cache$iv`;
      } else {
         var10000 = state;
      }

      val `mainCreated$delegate`: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1022008521, "CC(remember):Main.kt#9igjgp");
      var `it$ivx`: Any = `$composer`.rememberedValue();
      if (`it$ivx` === Composer.Companion.getEmpty()) {
         val `$this$cache$iv`: Any = SnapshotStateKt.mutableStateOf$default(!`$withSplash`, null, 2, null);
         `$composer`.updateRememberedValue(`$this$cache$iv`);
         var10000 = `$this$cache$iv`;
      } else {
         var10000 = `it$ivx`;
      }

      val area: MutableState = var10000 as MutableState;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (main$lambda$7$1(`mainCreated$delegate`)) {
         `$composer`.startReplaceGroup(1022010507);
         ComposerKt.sourceInformation(`$composer`, "260@11533L22,260@11566L18,260@11511L74");
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1022011159, "CC(remember):Main.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            val var68: Any = MainKt::main$lambda$7$6$0;
            `$composer`.updateRememberedValue(var68);
            var10000 = var68;
         } else {
            var10000 = `it$ivx`;
         }

         val var29: Function0 = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         var10000 = var29;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1022012211, "CC(remember):Main.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         var var101: Any;
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            var101 = MainKt::main$lambda$7$7$0;
            var10000 = var29;
            `$composer`.updateRememberedValue(var101);
            var101 = var101;
         } else {
            var101 = `it$ivx`;
         }

         val var30: Function0 = var101 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         SplashKt.SplashWindow((Function0<Unit>)var10000, var30, `$composer`, 54);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1617625761);
         `$composer`.endReplaceGroup();
      }

      if (`$withSplash`) {
         `$composer`.startReplaceGroup(1617903614);
         ComposerKt.sourceInformation(`$composer`, "264@11919L35,264@11898L56,265@12013L31,265@11992L52");
         var10000 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1022023524, "CC(remember):Main.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         var var103: Any;
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            var103 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(area, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$mainCreated$delegate = `$mainCreated$delegate`;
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
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  MainKt.access$main$lambda$7$5(this.$mainCreated$delegate, true);
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$mainCreated$delegate, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }) as Function2;
            `$composer`.updateRememberedValue(var103);
            var103 = var103;
         } else {
            var103 = `it$ivx`;
         }

         val var31: Function2 = var103 as Function2;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         EffectsKt.LaunchedEffect(var10000, var31, `$composer`, 6);
         var10000 = Unit.INSTANCE;
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1022026528, "CC(remember):Main.kt#9igjgp");
         `it$ivx` = `$composer`.rememberedValue();
         if (`it$ivx` === Composer.Companion.getEmpty()) {
            var103 = (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(`mainCreated$delegate`, null) {
               int label;

               {
                  super(2, `$completionx`);
                  this.$splash$delegate = `$splash$delegate`;
               }

               public final Object invokeSuspend(Object $result) {
                  val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        val var10001: Continuation = this as Continuation;
                        this.label = 1;
                        if (DelayKt.delay(7000L, var10001) === var2) {
                           return var2;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure(`$result`);
                        break;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  MainKt.access$main$lambda$7$2(this.$splash$delegate, false);
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.$splash$delegate, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }) as Function2;
            `$composer`.updateRememberedValue(var103);
            var103 = var103;
         } else {
            var103 = `it$ivx`;
         }

         val var32: Function2 = var103 as Function2;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         EffectsKt.LaunchedEffect(var10000, var32, `$composer`, 6);
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1618091009);
         `$composer`.endReplaceGroup();
      }

      val var33: Rectangle = Display.INSTANCE.getWorkArea();
      val var34: Int = Math.min(1280, (int)((double)var33.width * 0.94));
      val var40: Int = Math.min(830, (int)((double)var33.height * 0.94));
      state = WindowState_desktopKt.rememberWindowState-Y_qrr4g(
         null,
         false,
         WindowPosition_desktopKt.WindowPosition-YgX7TsA(
            Dp.constructor-impl((float)(var33.x + (var33.width - var34) / 2)), Dp.constructor-impl((float)(var33.y + (var33.height - var40) / 2))
         ) as WindowPosition,
         DpKt.DpSize-YgX7TsA(Dp.constructor-impl((float)var34), Dp.constructor-impl((float)var40)),
         `$composer`,
         0,
         3
      );
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1022044570, "CC(remember):Main.kt#9igjgp");
      val var76: Boolean = `$composer`.changed(`$finish`) or (`$dirty` and 14) == 4;
      var `it$ivxx`: Any = `$composer`.rememberedValue();
      if (!var76 && `it$ivxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxx`;
      } else {
         val `invalid$iv`: Any = new Function0(`$finish`, `$this$application`) {
            {
               this.$finish = `$finish`;
               this.$this_application = `$this_application`;
            }

            public final Void invoke() {
               this.$finish.invoke();
               this.$this_application.exitApplication();
               System.exit(0);
               throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
         };
         `$composer`.updateRememberedValue(`invalid$iv`);
         var10000 = `invalid$iv`;
      }

      val var58: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SystemHostKt.SystemIntegrationHost(`$player`, var58, `$composer`, PlayerController.$stable);
      ComposerKt.sourceInformationMarkerStart(`$composer`, 1022055016, "CC(remember):Main.kt#9igjgp");
      var `invalid$ivx`: Boolean = `$composer`.changed(var58);
      var `it$ivxxx`: Any = `$composer`.rememberedValue();
      if (!`invalid$ivx` && `it$ivxxx` != Composer.Companion.getEmpty()) {
         var10000 = `it$ivxxx`;
      } else {
         val `$i$f$cachex`: Any = MainKt::main$lambda$7$11$0;
         `$composer`.updateRememberedValue(`$i$f$cachex`);
         var10000 = `$i$f$cachex`;
      }

      val var66: Function0 = var10000 as Function0;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (main$lambda$7$4(area)) {
         `$composer`.startReplaceGroup(1619345021);
         ComposerKt.sourceInformation(`$composer`, "289@13312L27,284@13005L17,293@13538L10634,283@12968L11204");
         val var67: Boolean = !WindowControl.INSTANCE.getHidden();
         val var77: java.lang.String = ThumbTitle.INSTANCE.of(`$player`);
         `invalid$ivx` = Store.INSTANCE.getSettings().getAlwaysOnTop();
         `it$ivxx` = PainterResources_desktopKt.painterResource("icon.png", `$composer`, 6);
         ComposerKt.sourceInformationMarkerStart(`$composer`, 1022058258, "CC(remember):Main.kt#9igjgp");
         val `invalid$ivxx`: Boolean = `$composer`.changed(var66);
         val `it$ivxxxx`: Any = `$composer`.rememberedValue();
         if (!`invalid$ivxx` && `it$ivxxxx` != Composer.Companion.getEmpty()) {
            var10000 = `it$ivxxxx`;
         } else {
            val `value$iv`: Any = MainKt::main$lambda$7$12$0;
            `$composer`.updateRememberedValue(`value$iv`);
            var10000 = `value$iv`;
         }

         `it$ivxxx` = var10000 as Function0;
         ComposerKt.sourceInformationMarkerEnd(`$composer`);
         Window_desktopKt.Window(
            (Function0)`it$ivxxx`,
            (WindowState)state,
            var67,
            var77,
            (Painter)`it$ivxx`,
            true,
            false,
            false,
            false,
            false,
            `invalid$ivx`,
            null,
            null,
            ComposableLambdaKt.rememberComposableLambda(252815932, true, MainKt::main$lambda$7$13, `$composer`, 54) as Function3,
            `$composer`,
            196608 or Painter.$stable shl 12,
            3072,
            7104
         );
         `$composer`.endReplaceGroup();
      } else {
         `$composer`.startReplaceGroup(1630112065);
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

fun `ResizeEdges$lambda$1`(`$window`: Window, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ResizeEdges(`$window`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}

fun `Handle$lambda$2`(
   `$this_Handle`: BoxScope,
   `$window`: Window,
   `$align`: Alignment,
   `$modifier`: Modifier,
   `$cursor`: Int,
   `$left`: Boolean,
   `$right`: Boolean,
   `$top`: Boolean,
   `$bottom`: Boolean,
   `$$changed`: Int,
   `$$default`: Int,
   `$composer`: Composer,
   `$force`: Int
): Unit {
   Handle(
      `$this_Handle`,
      `$window`,
      `$align`,
      `$modifier`,
      `$cursor`,
      `$left`,
      `$right`,
      `$top`,
      `$bottom`,
      `$composer`,
      RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1),
      `$$default`
   );
   return Unit.INSTANCE;
}

fun `animateBounds$lambda$0`(it: Long): Unit {
   return Unit.INSTANCE;
}

@JvmSynthetic
fun `access$animateBounds`(window: Window, to: Rectangle, ms: Int, `$completion`: Continuation): Any {
   return animateBounds(window, to, ms, `$completion`);
}

@JvmSynthetic
fun `access$main$lambda$7$1`(`$splash$delegate`: MutableState): Boolean {
   return main$lambda$7$1(`$splash$delegate`);
}

@JvmSynthetic
fun `access$main$lambda$7$13$14`(`$beforeMini$delegate`: MutableState): Rectangle {
   return main$lambda$7$13$14(`$beforeMini$delegate`);
}

@JvmSynthetic
fun `access$main$lambda$7$13$15`(`$beforeMini$delegate`: MutableState, var1: Rectangle) {
   main$lambda$7$13$15(`$beforeMini$delegate`, var1);
}

@JvmSynthetic
fun `access$main$lambda$7$13$11`(`$maximizedBeforeMini$delegate`: MutableState, var1: Boolean) {
   main$lambda$7$13$11(`$maximizedBeforeMini$delegate`, var1);
}

@JvmSynthetic
fun `access$main$lambda$7$13$4`(`$maximized$delegate`: MutableState): Boolean {
   return main$lambda$7$13$4(`$maximized$delegate`);
}

@JvmSynthetic
fun `access$main$lambda$7$13$5`(`$maximized$delegate`: MutableState, var1: Boolean) {
   main$lambda$7$13$5(`$maximized$delegate`, var1);
}

@JvmSynthetic
fun `access$main$lambda$7$13$10`(`$maximizedBeforeMini$delegate`: MutableState): Boolean {
   return main$lambda$7$13$10(`$maximizedBeforeMini$delegate`);
}

@JvmSynthetic
fun `access$main$lambda$7$13$24`(`$wasMinimized$delegate`: MutableState, var1: Boolean) {
   main$lambda$7$13$24(`$wasMinimized$delegate`, var1);
}

@JvmSynthetic
fun `access$main$lambda$7$13$23`(`$wasMinimized$delegate`: MutableState): Boolean {
   return main$lambda$7$13$23(`$wasMinimized$delegate`);
}

@JvmSynthetic
fun `access$main$lambda$7$13$7`(`$restore$delegate`: MutableState): Rectangle {
   return main$lambda$7$13$7(`$restore$delegate`);
}

@JvmSynthetic
fun `access$main$lambda$7$13$8`(`$restore$delegate`: MutableState, var1: Rectangle) {
   main$lambda$7$13$8(`$restore$delegate`, var1);
}

@JvmSynthetic
fun `access$main$lambda$7$5`(`$mainCreated$delegate`: MutableState, var1: Boolean) {
   main$lambda$7$5(`$mainCreated$delegate`, var1);
}

@JvmSynthetic
fun `access$main$lambda$7$2`(`$splash$delegate`: MutableState, var1: Boolean) {
   main$lambda$7$2(`$splash$delegate`, var1);
}
