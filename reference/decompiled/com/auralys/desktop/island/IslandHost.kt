package com.auralys.desktop.island

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.SkiaImageAsset_skikoKt
import coil3.Image
import coil3.ImageLoader
import coil3.Image_nonAndroidKt
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import coil3.request.ImageRequest.Builder
import com.auralys.desktop.AppDirs
import com.auralys.desktop.ComponentsKt
import com.auralys.desktop.CoverTints
import com.auralys.desktop.Diag
import com.auralys.desktop.PlayerController
import com.auralys.desktop.Quality
import com.auralys.desktop.SafeFile
import com.auralys.desktop.Store
import com.auralys.desktop.SystemTheme
import com.auralys.desktop.Toasts
import com.auralys.desktop.WindowActivity
import com.metrolist.innertube.models.SongItem
import java.awt.EventQueue
import java.awt.Frame
import java.awt.Window
import java.awt.event.ComponentAdapter
import java.awt.event.ComponentEvent
import java.awt.event.WindowAdapter
import java.awt.event.WindowEvent
import java.io.File
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.FlowKt
import org.jetbrains.skia.Bitmap

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandHost.kt\ncom/auralys/desktop/island/IslandHost\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"])
public object IslandHost {
   private final val marker: File
      private final get() {
         return new File(AppDirs.INSTANCE.getData(), "island.off");
      }


   private final var failed: Boolean
   private final var runner: IslandRunner?
   internal final var testEnvWrap: ((IslandWindow) -> IslandEnv)?

   internal final val runnerForTest: IslandRunner?
      internal final get() {
         return runner;
      }


   private final var scope: CoroutineScope?
   private final var player: PlayerController?
   private final var openApp: () -> Unit = IslandHost::openApp$lambda$0
   private final var mainWindow: Window?
   private final var started: Boolean

   public final val failedThisRun: Boolean
      public final get() {
         return failed;
      }


   public fun markerPresent(): Boolean {
      val var1: IslandHost = this;

      var `$this$markerPresent_u24lambda_u240`: Any;
      try {
         `$this$markerPresent_u24lambda_u240` = Result.constructor-impl(var1.getMarker().exists());
      } catch (var4: java.lang.Throwable) {
         `$this$markerPresent_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$markerPresent_u24lambda_u240`)) false else `$this$markerPresent_u24lambda_u240`) as java.lang.Boolean;
   }

   public fun clearMarker() {
      val var1: IslandHost = this;

      try {
         val var6: Any = Result.constructor-impl(var1.getMarker().delete());
      } catch (var4: java.lang.Throwable) {
         val `$this$clearMarker_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }

   public fun start(p: PlayerController, window: Window, openApp: () -> Unit) {
      if (!started) {
         started = true;
         var var10000: java.lang.String = System.getProperty("os.name");
         if (var10000 == null) {
            var10000 = "";
         }

         if (StringsKt.startsWith$default(var10000, "Windows", false, 2, null)) {
            if (!this.markerPresent()) {
               player = p;
               mainWindow = window;
               openApp = openApp;
               val sc: CoroutineScope = CoroutineScopeKt.CoroutineScope(
                  SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext)
               );
               scope = sc;
               Toasts.INSTANCE.setListener(IslandHost::start$lambda$0);
               BuildersKt.launch$default(sc, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(p, null) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.$p = `$p`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val `$this$launch`: CoroutineScope = this.L$0 as CoroutineScope;
                     val var6: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);

                           try {
                              val var8: Any = Result.constructor-impl(SystemTheme.INSTANCE.probe());
                           } catch (var7: java.lang.Throwable) {
                              val `$this$invokeSuspend_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
                           }

                           val var10000: Flow = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$1));
                           val var10001: FlowCollector = new FlowCollector(`$this$launch`, this.$p) {
                              {
                                 this.$$this$launch = `$$this$launch`;
                                 this.$p = `$p`;
                              }

                              public final Object emit(IslandConfig cfg, Continuation<? super Unit> $completionx) {
                                 val var3x: CoroutineScope = this.$$this$launch;
                                 val var4: PlayerController = this.$p;

                                 var it: Any;
                                 try {
                                    if (cfg.getEnabled() && IslandHost.access$getRunner$p() == null && !IslandHost.access$getFailed$p()) {
                                       IslandHost.access$startRunner(IslandHost.INSTANCE, var4);
                                    }

                                    val var10000x: IslandRunner = IslandHost.access$getRunner$p();
                                    val var10: Unit;
                                    if (var10000x != null) {
                                       var10000x.post(<unrepresentable>::emit$lambda$0$0);
                                       var10 = Unit.INSTANCE;
                                    } else {
                                       var10 = null;
                                    }

                                    it = Result.constructor-impl(var10);
                                 } catch (var7: java.lang.Throwable) {
                                    it = Result.constructor-impl(ResultKt.createFailure(var7));
                                 }

                                 val var11: java.lang.Throwable = Result.exceptionOrNull-impl(it);
                                 if (var11 != null) {
                                    IslandHost.INSTANCE.fail("settings: $var11");
                                 }

                                 return Unit.INSTANCE;
                              }

                              private static final Unit emit$lambda$0$0(IslandConfig $cfg, IslandRunner r) {
                                 r.getCore().setConfig(`$cfg`);
                                 return Unit.INSTANCE;
                              }
                           };
                           val var10002: Continuation = this as Continuation;
                           this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$launch`);
                           this.label = 1;
                           if (var10000.collect(var10001, var10002) === var6) {
                              return var6;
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
                     val var3: Function2 = new <anonymous constructor>(this.$p, `$completion`);
                     var3.L$0 = value;
                     return var3 as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                     return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }

                  private static final IslandConfig invokeSuspend$lambda$1() {
                     return IslandSettingsMap.INSTANCE.configOf(Store.INSTANCE.getSettings());
                  }
               }) as Function2, 3, null);
               this.attachWindowListeners(window);
            }
         }
      }
   }

   private fun startRunner(p: PlayerController) {
      val act: IslandActions = new IslandActions();
      act.setPrevious(IslandHost::startRunner$lambda$0);
      act.setToggle(IslandHost::startRunner$lambda$1);
      act.setNext(IslandHost::startRunner$lambda$2);
      act.setToggleLike(IslandHost::startRunner$lambda$3);
      act.setSetVolume(IslandHost::startRunner$lambda$4);
      act.setSeekTo(IslandHost::startRunner$lambda$5);
      act.setOpenApp(IslandHost::startRunner$lambda$6);
      act.setOpenSettings(IslandHost::startRunner$lambda$7);
      var var10000: CoroutineScope = scope;
      val var5: IslandRunner = new IslandRunner;
      val var10002: IslandSource = new PlayerIslandSource(p);
      val var10004: Function0 = IslandHost::startRunner$lambda$8;
      val var10005: Function2 = IslandHost::startRunner$lambda$9;
      val var10006: Function0 = IslandHost::startRunner$lambda$10;
      val var10007: Function1 = IslandHost::startRunner$lambda$11;
      var var10008: Function1 = testEnvWrap;
      if (testEnvWrap == null) {
         var10008 = IslandHost::startRunner$lambda$12;
      }

      var5./* $VF: Unable to resugar constructor */<init>(var10002, act, var10004, var10005, var10006, var10007, var10008, false, 128, null);
      runner = var5;
      var5.start();
      Diag.INSTANCE.log("island: started");
      var5.post(IslandHost::startRunner$lambda$13);
      var10000 = scope;
      BuildersKt.launch$default(var10000, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(p, null) {
         int label;

         {
            super(2, `$completionx`);
            this.$p = `$p`;
         }

         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var10000: Flow = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(<unrepresentable>::invokeSuspend$lambda$0));
                  val var10001: FlowCollector = <unrepresentable>.INSTANCE;
                  val var10002: Continuation = this as Continuation;
                  this.label = 1;
                  if (var10000.collect(var10001, var10002) === var2) {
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
            return (new <anonymous constructor>(this.$p, `$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         private static final IslandHost.Sig invokeSuspend$lambda$0(PlayerController $p) {
            var var21: java.lang.String;
            var var23: Boolean;
            var var10001: Boolean;
            var var10002: Int;
            var var10003: Long;
            var var10004: Long;
            var var10005: Float;
            label19: {
               val var10000: SongItem = `$p`.getCurrent();
               var21 = if (var10000 != null) var10000.getId() else null;
               var10001 = `$p`.getPlaying();
               var10002 = System.identityHashCode(`$p`.getLyrics());
               var10003 = `$p`.getLyricOffsetMs();
               var10004 = `$p`.getDurationMs();
               var10005 = `$p`.getVolume();
               val var10006: SongItem = `$p`.getCurrent();
               if (var10006 != null) {
                  val var22: java.lang.String = var10006.getId();
                  if (var22 != null) {
                     var23 = Store.INSTANCE.isLiked(var22);
                     break label19;
                  }
               }

               var23 = false;
            }

            return new IslandHost.Sig(var21, var10001, var10002, var10003, var10004, var10005, var23);
         }
      }) as Function2, 3, null);
      this.pushWindowActive();
   }

   private fun attachWindowListeners(w: Window) {
      val focus: <unrepresentable> = new WindowAdapter() {
         @Override
         public void windowGainedFocus(WindowEvent e) {
            IslandHost.access$pushWindowActive(IslandHost.INSTANCE);
         }

         @Override
         public void windowLostFocus(WindowEvent e) {
            IslandHost.access$pushWindowActive(IslandHost.INSTANCE);
         }

         @Override
         public void windowIconified(WindowEvent e) {
            IslandHost.access$pushWindowActive(IslandHost.INSTANCE);
         }

         @Override
         public void windowDeiconified(WindowEvent e) {
            IslandHost.access$pushWindowActive(IslandHost.INSTANCE);
         }

         @Override
         public void windowActivated(WindowEvent e) {
            IslandHost.access$pushWindowActive(IslandHost.INSTANCE);
         }

         @Override
         public void windowDeactivated(WindowEvent e) {
            IslandHost.access$pushWindowActive(IslandHost.INSTANCE);
         }
      };
      w.addWindowFocusListener(focus);
      w.addWindowListener(focus);
      w.addWindowStateListener(focus);
      w.addComponentListener(new ComponentAdapter() {
         @Override
         public void componentShown(ComponentEvent e) {
            IslandHost.access$pushWindowActive(IslandHost.INSTANCE);
         }

         @Override
         public void componentHidden(ComponentEvent e) {
            IslandHost.access$pushWindowActive(IslandHost.INSTANCE);
         }
      });
   }

   private fun mainActive(): Boolean {
      if (mainWindow == null) {
         return false;
      } else {
         val w: Window = mainWindow;
         val var5: Boolean = (mainWindow as? Frame) != null && ((mainWindow as? Frame).getExtendedState() and 1) != 0;
         return mainWindow.isShowing() && w.isActive() && !var5 && !WindowActivity.INSTANCE.getMinimized();
      }
   }

   private fun pushWindowActive() {
      val a: Boolean = this.mainActive();
      if (runner != null) {
         runner.post(IslandHost::pushWindowActive$lambda$0);
      }
   }

   public fun fail(reason: String) {
      if (!failed) {
         failed = true;
         Diag.INSTANCE.log("Island stopped: $reason");
         var var2: IslandHost = this;

         try {
            SafeFile.INSTANCE.write(var2.getMarker(), "island stopped at ${System.currentTimeMillis()}: $reason\n");
            val var11: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var7: java.lang.Throwable) {
            val `$this$fail_u24lambda_u242`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         var2 = this;

         try {
            var var13: IslandHost = var2;
            Toasts.show$default(Toasts.INSTANCE, "Dynamic Island dimatikan karena ada masalah", false, null, null, 14, null);
            var13 = (IslandHost)Result.constructor-impl(Unit.INSTANCE);
         } catch (var6: java.lang.Throwable) {
            val var12: Any = Result.constructor-impl(ResultKt.createFailure(var6));
         }

         var2 = this;

         try {
            var var16: IslandHost = var2;
            val var10000: Unit;
            if (runner != null) {
               runner.requestStop();
               var10000 = Unit.INSTANCE;
            } else {
               var10000 = null;
            }

            var16 = (IslandHost)Result.constructor-impl(var10000);
         } catch (var5: java.lang.Throwable) {
            val var15: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }
   }

   public fun stop() {
      var var1: IslandHost = this;

      try {
         var var9: IslandHost = var1;
         Toasts.INSTANCE.setListener(null);
         var9 = (IslandHost)Result.constructor-impl(Unit.INSTANCE);
      } catch (var6: java.lang.Throwable) {
         val `$this$stop_u24lambda_u242`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
      }

      var1 = this;

      try {
         var var12: IslandHost = var1;
         if (runner != null) {
            runner.requestStop();
         }

         val var10000: Unit;
         if (runner != null) {
            runner.join(1500L);
            var10000 = Unit.INSTANCE;
         } else {
            var10000 = null;
         }

         var12 = (IslandHost)Result.constructor-impl(var10000);
      } catch (var5: java.lang.Throwable) {
         val var11: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      var1 = this;

      try {
         var var15: IslandHost = var1;
         val var19: Unit;
         if (scope != null) {
            CoroutineScopeKt.cancel$default(scope, null, 1, null);
            var19 = Unit.INSTANCE;
         } else {
            var19 = null;
         }

         var15 = (IslandHost)Result.constructor-impl(var19);
      } catch (var4: java.lang.Throwable) {
         val var14: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      runner = null;
   }

   internal fun loadCover(sc: CoroutineScope, url: String, deliver: (ImageBitmap?, Color?) -> Unit) {
      BuildersKt.launch$default(sc, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(deliver, url, null) {
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         Object L$5;
         Object L$6;
         Object L$7;
         Object L$8;
         int I$0;
         int label;

         {
            super(2, `$completionx`);
            this.$deliver = `$deliver`;
            this.$url = `$url`;
         }

         // $VF: Handled exception range with multiple entry points by splitting it
         // $VF: Duplicated exception handlers to handle obfuscated exceptions
         public final Object invokeSuspend(Object $result) {
            var bmp: ObjectRef;
            var tint: ObjectRef;
            label75: {
               var var15: ObjectRef;
               var var10000: CoverTints;
               label78: {
                  val `$this$launch`: CoroutineScope = this.L$0 as CoroutineScope;
                  val var16: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  var var6: java.lang.String;
                  var var23: CoroutineScope;
                  var var31: Int;
                  var var32: PlatformContext;
                  var var33: ImageLoader;
                  var var35: ImageRequest;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure(`$result`);
                        bmp = new ObjectRef();
                        tint = new ObjectRef();
                        val var5: CoroutineScope = `$this$launch`;
                        var6 = this.$url;

                        try {
                           var23 = var5;
                           var31 = if (Quality.INSTANCE.getLevel() == 2) 128 else 192;
                           var32 = PlatformContext.INSTANCE;
                           var33 = SingletonImageLoader.get(PlatformContext.INSTANCE);
                           var10000 = new Builder(var32);
                           var var10001: java.lang.String = ComponentsKt.sized(var6, var31);
                           if (var10001 == null) {
                              var10001 = var6;
                           }

                           var35 = var10000.data(var10001).size(var31, var31).build();
                           this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$launch`);
                           this.L$1 = bmp;
                           this.L$2 = tint;
                           this.L$3 = var6;
                           this.L$4 = SpillingKt.nullOutSpilledVariable(var5);
                           this.L$5 = SpillingKt.nullOutSpilledVariable(var32);
                           this.L$6 = SpillingKt.nullOutSpilledVariable(var33);
                           this.L$7 = SpillingKt.nullOutSpilledVariable(var35);
                           this.I$0 = var31;
                           this.label = 1;
                           var10000 = var33.execute(var35, this);
                        } catch (var21: java.lang.Throwable) {
                           var23 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var21));
                           break label75;
                        }

                        if (var10000 === var16) {
                           return var16;
                        }
                        break;
                     case 1:
                        var31 = this.I$0;
                        var35 = this.L$7 as ImageRequest;
                        var33 = this.L$6 as ImageLoader;
                        var32 = this.L$5 as PlatformContext;
                        var23 = this.L$4 as CoroutineScope;
                        var6 = this.L$3 as java.lang.String;
                        tint = this.L$2 as ObjectRef;
                        bmp = this.L$1 as ObjectRef;

                        try {
                           ResultKt.throwOnFailure(`$result`);
                           var10000 = `$result`;
                           break;
                        } catch (var18: java.lang.Throwable) {
                           var23 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var18));
                           break label75;
                        }
                     case 2:
                        var31 = this.I$0;
                        var15 = this.L$8 as ObjectRef;
                        var35 = this.L$7 as ImageRequest;
                        val result: SuccessResult = this.L$6 as SuccessResult;
                        var33 = this.L$5 as ImageLoader;
                        var32 = this.L$4 as PlatformContext;
                        var23 = this.L$3 as CoroutineScope;
                        tint = this.L$2 as ObjectRef;
                        bmp = this.L$1 as ObjectRef;

                        try {
                           ResultKt.throwOnFailure(`$result`);
                           var10000 = (CoverTints)`$result`;
                           break label78;
                        } catch (var19: java.lang.Throwable) {
                           var23 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var19));
                           break label75;
                        }
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     var var34: SuccessResult;
                     var var41: ImageBitmap;
                     label59: {
                        var34 = var10000 as? SuccessResult;
                        if ((var10000 as? SuccessResult) != null) {
                           val var39: Image = var34.getImage();
                           if (var39 != null) {
                              val var40: Bitmap = Image_nonAndroidKt.toBitmap$default(var39, 0, 0, 3, null);
                              if (var40 != null) {
                                 var41 = SkiaImageAsset_skikoKt.asComposeImageBitmap(var40);
                                 break label59;
                              }
                           }
                        }

                        var41 = null;
                     }

                     bmp.element = var41;
                     var15 = tint;
                     var10000 = CoverTints.INSTANCE;
                     this.L$0 = SpillingKt.nullOutSpilledVariable(`$this$launch`);
                     this.L$1 = bmp;
                     this.L$2 = tint;
                     this.L$3 = SpillingKt.nullOutSpilledVariable(var23);
                     this.L$4 = SpillingKt.nullOutSpilledVariable(var32);
                     this.L$5 = SpillingKt.nullOutSpilledVariable(var33);
                     this.L$6 = SpillingKt.nullOutSpilledVariable(var34);
                     this.L$7 = SpillingKt.nullOutSpilledVariable(var35);
                     this.L$8 = tint;
                     this.I$0 = var31;
                     this.label = 2;
                     var10000 = (CoverTints)var10000.of-6MYuD4A(var6, this);
                  } catch (var20: java.lang.Throwable) {
                     var23 = (CoroutineScope)Result.constructor-impl(ResultKt.createFailure(var20));
                     break label75;
                  }

                  if (var10000 === var16) {
                     return var16;
                  }
               }

               try {
                  var15.element = var10000;
                  val var28: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var17: java.lang.Throwable) {
                  val var27: Any = Result.constructor-impl(ResultKt.createFailure(var17));
               }
            }

            this.$deliver.invoke(bmp.element, tint.element);
            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            val var3: Function2 = new <anonymous constructor>(this.$deliver, this.$url, `$completion`);
            var3.L$0 = value;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
   }

   @JvmStatic
   fun `openApp$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `start$lambda$0$0$0`(`$kind`: IslandToastKind, `$text`: java.lang.String, r: IslandRunner): Unit {
      r.getCore().showToast(`$kind`, `$text`);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `start$lambda$0`(text: java.lang.String, var1: Boolean): Unit {
      val var10000: IslandToastKind = IslandToastKinds.INSTANCE.classify(text);
      if (var10000 != null) {
         if (runner != null) {
            runner.post(IslandHost::start$lambda$0$0$0);
         }
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$0$0`(`$p`: PlayerController) {
      `$p`.previous();
   }

   @JvmStatic
   fun `startRunner$lambda$0`(`$p`: PlayerController): Unit {
      EventQueue.invokeLater(IslandHost::startRunner$lambda$0$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$1$0`(`$p`: PlayerController) {
      `$p`.toggle();
   }

   @JvmStatic
   fun `startRunner$lambda$1`(`$p`: PlayerController): Unit {
      EventQueue.invokeLater(IslandHost::startRunner$lambda$1$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$2$0`(`$p`: PlayerController) {
      PlayerController.next$default(`$p`, false, 1, null);
   }

   @JvmStatic
   fun `startRunner$lambda$2`(`$p`: PlayerController): Unit {
      EventQueue.invokeLater(IslandHost::startRunner$lambda$2$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$3$0`(`$p`: PlayerController) {
      val var10000: SongItem = `$p`.getCurrent();
      if (var10000 != null) {
         Store.INSTANCE.toggleLike(var10000);
      }
   }

   @JvmStatic
   fun `startRunner$lambda$3`(`$p`: PlayerController): Unit {
      EventQueue.invokeLater(IslandHost::startRunner$lambda$3$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$4$0`(`$p`: PlayerController, `$v`: Float) {
      `$p`.changeVolume(`$v`);
   }

   @JvmStatic
   fun `startRunner$lambda$4`(`$p`: PlayerController, v: Float): Unit {
      EventQueue.invokeLater(IslandHost::startRunner$lambda$4$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$5$0`(`$p`: PlayerController, `$ms`: Long) {
      `$p`.seek(`$ms`);
   }

   @JvmStatic
   fun `startRunner$lambda$5`(`$p`: PlayerController, ms: Long): Unit {
      EventQueue.invokeLater(IslandHost::startRunner$lambda$5$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$6$0`() {
      openApp.invoke();
   }

   @JvmStatic
   fun `startRunner$lambda$6`(): Unit {
      EventQueue.invokeLater(IslandHost::startRunner$lambda$6$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$7$0`() {
      openApp.invoke();
   }

   @JvmStatic
   fun `startRunner$lambda$7`(): Unit {
      IslandNav.INSTANCE.setSettingsRequest(System.nanoTime());
      EventQueue.invokeLater(IslandHost::startRunner$lambda$7$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$8`(): Int {
      return Quality.INSTANCE.getLevel();
   }

   @JvmStatic
   fun `startRunner$lambda$9`(`$sc`: CoroutineScope, url: java.lang.String, deliver: Function2): Unit {
      INSTANCE.loadCover$AuralysDesktop_app(`$sc`, url, deliver);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$10`(): IslandConfig {
      return IslandSettingsMap.INSTANCE.configOf(Store.INSTANCE.getSettings());
   }

   @JvmStatic
   fun `startRunner$lambda$11`(it: java.lang.String): Unit {
      INSTANCE.fail(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `startRunner$lambda$12`(it: IslandWindow): IslandEnv {
      return it;
   }

   @JvmStatic
   fun `startRunner$lambda$13`(it: IslandRunner): Unit {
      it.getCore().sourceChanged();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `pushWindowActive$lambda$0`(`$a`: Boolean, r: IslandRunner): Unit {
      r.getCore().setAppActive(`$a`);
      return Unit.INSTANCE;
   }

   private class Sig(id: String?, playing: Boolean, lyrics: Int, offset: Long, duration: Long, volume: Float, liked: Boolean) {
      public final val id: String?
      public final val playing: Boolean
      public final val lyrics: Int
      public final val offset: Long
      public final val duration: Long
      public final val volume: Float
      public final val liked: Boolean

      init {
         this.id = id;
         this.playing = playing;
         this.lyrics = lyrics;
         this.offset = offset;
         this.duration = duration;
         this.volume = volume;
         this.liked = liked;
      }

      public override operator fun equals(other: Any?): Boolean {
         return other is IslandHost.Sig
            && (other as IslandHost.Sig).id == this.id
            && (other as IslandHost.Sig).playing == this.playing
            && (other as IslandHost.Sig).lyrics == this.lyrics
            && (other as IslandHost.Sig).offset == this.offset
            && (other as IslandHost.Sig).duration == this.duration
            && (other as IslandHost.Sig).volume == this.volume
            && (other as IslandHost.Sig).liked == this.liked;
      }

      public override fun hashCode(): Int {
         return (if (this.id != null) this.id.hashCode() else 0) * 31 + this.lyrics;
      }
   }
}
