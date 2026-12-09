package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.SongItem
import com.sun.jna.Native
import java.awt.Window
import javax.swing.SwingUtilities
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.ObjectRef

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTaskbarThumbs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbs.kt\ncom/auralys/desktop/ThumbBarService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,516:1\n1#2:517\n*E\n"])
public object ThumbBarService {
   private final var started: Boolean
   private final var thread: Win32ComThread?
   private final var engine: ThumbBarEngine?
   private final var subclass: Win32Subclass?

   public final var failedThisSession: Boolean
      private set

   private final val guard: ThumbGuard by LazyKt.lazy(ThumbBarService::guard_delegate$lambda$0)
      private final get() {
         return guard$delegate.getValue() as ThumbGuard;
      }


   public fun offForGood(): Boolean {
      return this.getGuard().isOff();
   }

   public fun retry() {
      this.getGuard().clearOff();
   }

   public fun snapshot(player: PlayerController): ThumbState {
      val song: SongItem = player.getCurrent();
      return new ThumbState(Store.INSTANCE.getSettings().getThumbBar(), song != null, player.getPlaying(), song != null && Store.INSTANCE.isLiked(song.getId()));
   }

   public fun start(window: Window, player: PlayerController, initial: ThumbState) {
      if (!started) {
         started = true;
         var var10000: java.lang.String = System.getProperty("os.name");
         if (var10000 == null) {
            var10000 = "";
         }

         if (StringsKt.startsWith$default(var10000, "Windows", false, 2, null) && Native.POINTER_SIZE == 8) {
            if (!this.getGuard().isOff()) {
               try {
                  val t: Long = Native.getComponentID(window);
                  if (t == 0L) {
                     Diag.INSTANCE.log("thumbbar: the window has no native handle yet");
                     return;
                  }

                  val log: Function1 = ThumbBarService::start$lambda$0;
                  val router: ThumbClickRouter = new ThumbClickRouter(new PlayerThumbActions(player), ThumbBarService::start$lambda$1, 0L, 4, null);
                  val tx: Win32ComThread = new Win32ComThread();
                  val eng: ObjectRef = new ObjectRef();
                  val sub: Win32Subclass = new Win32Subclass(new SubclassListener(router, tx, eng) {
                     {
                        this.$router = `$router`;
                        this.$t = `$t`;
                        this.$eng = `$eng`;
                     }

                     @Override
                     public void onClick(int id) {
                        SwingUtilities.invokeLater(<unrepresentable>::onClick$lambda$0);
                     }

                     @Override
                     public void onTaskbarButtonCreated() {
                        this.$t.post(<unrepresentable>::onTaskbarButtonCreated$lambda$1);
                     }

                     private static final void onClick$lambda$0(<unrepresentable> this$0, ThumbClickRouter $router, int $id) {
                        try {
                           val var7: Any = Result.constructor-impl(`$router`.click(`$id`));
                        } catch (var6: java.lang.Throwable) {
                           val `$this$onClick_u24lambda_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
                        }
                     }

                     private static final Unit onTaskbarButtonCreated$lambda$1(ObjectRef $eng) {
                        val var10000: ThumbBarEngine;
                        if (`$eng`.element == null) {
                           Intrinsics.throwUninitializedPropertyAccessException("eng");
                           var10000 = null;
                        } else {
                           var10000 = `$eng`.element as ThumbBarEngine;
                        }

                        var10000.onTaskbarButtonCreated();
                        return Unit.INSTANCE;
                     }
                  }, log, ThumbBarService::start$lambda$2);
                  eng.element = new ThumbBarEngine(new Win32ThumbBarCom(), sub, this.getGuard(), log, ThumbBarService::start$lambda$3, null, 32, null);
                  if (!tx.start()) {
                     Diag.INSTANCE.log("thumbbar: the COM thread could not start");
                     return;
                  }

                  thread = tx;
                  val var12: ThumbBarEngine;
                  if (eng.element == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("eng");
                     var12 = null;
                  } else {
                     var12 = eng.element as ThumbBarEngine;
                  }

                  engine = var12;
                  subclass = sub;
                  tx.post(ThumbBarService::start$lambda$4);
               } catch (var11: java.lang.Throwable) {
                  failedThisSession = true;
                  Diag.INSTANCE.log("thumbbar: start failed: ${var11.getClass().getSimpleName()}: ${var11.getMessage()}");
               }
            }
         }
      }
   }

   public fun push(s: ThumbState) {
      if (engine != null) {
         if (thread != null) {
            thread.post(ThumbBarService::push$lambda$0);
         }
      }
   }

   public fun stop() {
      val e: ThumbBarService = this;

      try {
         var var6: ThumbBarService = e;
         val var10000: Unit;
         if (subclass != null) {
            subclass.uninstall();
            var10000 = Unit.INSTANCE;
         } else {
            var10000 = null;
         }

         var6 = (ThumbBarService)Result.constructor-impl(var10000);
      } catch (var4: java.lang.Throwable) {
         val `$this$stop_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      if (engine != null) {
         val var5: ThumbBarEngine = engine;
         engine = null;
         if (thread != null) {
            thread.stop(ThumbBarService::stop$lambda$1);
         }

         thread = null;
      }
   }

   @JvmStatic
   fun `guard_delegate$lambda$0$0`(it: java.lang.String): Unit {
      Diag.INSTANCE.log(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `guard_delegate$lambda$0`(): ThumbGuard {
      return new ThumbGuard(AppDirs.INSTANCE.getData(), ThumbBarService::guard_delegate$lambda$0$0);
   }

   @JvmStatic
   fun `start$lambda$0`(it: java.lang.String): Unit {
      Diag.INSTANCE.log(it);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `start$lambda$1`(): Long {
      return System.nanoTime() / 1000000;
   }

   @JvmStatic
   fun `start$lambda$2$0`(`$eng`: ObjectRef): Unit {
      val var10000: ThumbBarEngine;
      if (`$eng`.element == null) {
         Intrinsics.throwUninitializedPropertyAccessException("eng");
         var10000 = null;
      } else {
         var10000 = `$eng`.element as ThumbBarEngine;
      }

      var10000.stop();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `start$lambda$2`(`$t`: Win32ComThread, `$eng`: ObjectRef): Unit {
      `$t`.post(ThumbBarService::start$lambda$2$0);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `start$lambda$3`(it: java.lang.String): Unit {
      Toasts.show$default(Toasts.INSTANCE, it, true, null, null, 12, null);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `start$lambda$4`(`$eng`: ObjectRef, `$hwnd`: Long, `$initial`: ThumbState): Unit {
      var var10000: ThumbBarEngine;
      if (`$eng`.element == null) {
         Intrinsics.throwUninitializedPropertyAccessException("eng");
         var10000 = null;
      } else {
         var10000 = `$eng`.element as ThumbBarEngine;
      }

      var10000.start(`$hwnd`, `$initial`);
      if (`$eng`.element == null) {
         Intrinsics.throwUninitializedPropertyAccessException("eng");
         var10000 = null;
      } else {
         var10000 = `$eng`.element as ThumbBarEngine;
      }

      if (var10000.getPhase() === ThumbBarEngine.Phase.STOPPED) {
         failedThisSession = true;
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `push$lambda$0`(`$e`: ThumbBarEngine, `$s`: ThumbState): Unit {
      `$e`.update(`$s`);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `stop$lambda$1`(`$e`: ThumbBarEngine): Unit {
      `$e`.stop();
      return Unit.INSTANCE;
   }
}
