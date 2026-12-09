package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import com.auralys.desktop.Diag
import com.auralys.desktop.WinTune
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nIslandHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandHost.kt\ncom/auralys/desktop/island/IslandRunner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"])
internal class IslandRunner(source: IslandSource,
   act: IslandActions,
   perf: () -> Int,
   loadCover: (String, (ImageBitmap?, Color?) -> Unit) -> Unit,
   config: () -> IslandConfig,
   onFault: (String) -> Unit,
   envWrap: (IslandWindow) -> IslandEnv = IslandRunner::_init_$lambda$0,
   paceWithCompositor: Boolean = true
) : Thread("auralys-island") {
   private final val source: IslandSource
   private final val act: IslandActions
   private final val perf: () -> Int
   private final val loadCover: (String, (ImageBitmap?, Color?) -> Unit) -> Unit
   private final val config: () -> IslandConfig
   private final val onFault: (String) -> Unit
   private final val envWrap: (IslandWindow) -> IslandEnv
   private final val paceWithCompositor: Boolean
   private final val tasks: ConcurrentLinkedQueue<(IslandRunner) -> Unit>
   private final var stopping: Boolean
   private final var ready: Boolean

   public final lateinit var window: IslandWindow
      private set

   public final lateinit var core: IslandCore
      private set

   private final val clock: () -> Long

   public final val isReady: Boolean
      public final get() {
         return this.ready;
      }


   init {
      this.source = source;
      this.act = act;
      this.perf = perf;
      this.loadCover = loadCover;
      this.config = config;
      this.onFault = onFault;
      this.envWrap = envWrap;
      this.paceWithCompositor = paceWithCompositor;
      this.tasks = new ConcurrentLinkedQueue<>();
      this.clock = IslandRunner::clock$lambda$0;
      this.setDaemon(true);
      this.setPriority(3);
   }

   public fun post(task: (IslandRunner) -> Unit) {
      this.tasks.add(task);
      if (this.ready) {
         this.getWindow().wake();
      }
   }

   public fun requestStop() {
      this.stopping = true;
      if (this.ready) {
         this.getWindow().wake();
      }
   }

   public override fun run() {
      label155: {
         label156: {
            try {
               try {
                  val var56: Boolean;
                  while (!this.stopping) {
                     val now: Long = (this.clock.invoke() as java.lang.Number).longValue();
                     val at: Long = if (this.tasks.isEmpty()) this.getCore().nextWake() else now;
                     this.getWindow().waitForWork(if (at == java.lang.Long.MAX_VALUE) -1L else RangesKt.coerceAtLeast(at - now, 0L));
                     this.getWindow().pump();

                     while (true) {
                        val var10000: Function1 = this.tasks.poll();
                        if (var10000 == null) {
                           val drew: Boolean = this.getCore().advance();
                           val wantFine: Boolean = this.getCore().wantsFineTimer();
                           if (wantFine != var56) {
                              var56 = wantFine;
                              if (wantFine) {
                                 WinTune.INSTANCE.timerBegin();
                              } else {
                                 WinTune.INSTANCE.timerEnd();
                              }
                           }

                           val var50: Boolean;
                           this.getCore().setMinFrameMs(if (var50 && (this.perf.invoke() as java.lang.Number).intValue() == 0) 8L else 15L);
                           if (drew && var50 && this.getCore().wantsVsync()) {
                              val t0: Long = System.nanoTime();
                              if (!this.getWindow().vsync()) {
                                 var50 = false;
                              } else {
                                 val var54: Int;
                                 if (System.nanoTime() - t0 < 1000000L) {
                                    if (++var54 >= 4) {
                                       var50 = false;
                                    }
                                 } else {
                                    var54 = 0;
                                 }
                              }
                           }
                           break;
                        }

                        var10000.invoke(this);
                     }
                  }

                  if (var56) {
                     WinTune.INSTANCE.timerEnd();
                  }
                  break label156;
               } catch (var19: java.lang.Throwable) {
                  this.onFault.invoke("${(var19.getClass()::class).getSimpleName()}: ${var19.getMessage()}");
               }
            } catch (var20: java.lang.Throwable) {
               var `$this$run_u24lambda_u245`: IslandRunner = this;

               try {
                  if (`$this$run_u24lambda_u245`.core != null) {
                     `$this$run_u24lambda_u245`.getCore().close();
                  }

                  val var45: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var14: java.lang.Throwable) {
                  val `$this$run_u24lambda_u245x`: Any = Result.constructor-impl(ResultKt.createFailure(var14));
               }

               `$this$run_u24lambda_u245` = this;

               try {
                  if (`$this$run_u24lambda_u245`.window != null) {
                     `$this$run_u24lambda_u245`.getWindow().destroy();
                  }

                  val var47: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var13: java.lang.Throwable) {
                  val var46: Any = Result.constructor-impl(ResultKt.createFailure(var13));
               }
            }

            var t: IslandRunner = this;

            try {
               if (t.core != null) {
                  t.getCore().close();
               }

               val var35: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var16: java.lang.Throwable) {
               val var34: Any = Result.constructor-impl(ResultKt.createFailure(var16));
            }

            t = this;

            try {
               if (t.window != null) {
                  t.getWindow().destroy();
               }

               val var37: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var15: java.lang.Throwable) {
               val var36: Any = Result.constructor-impl(ResultKt.createFailure(var15));
            }
         }

         var var31: IslandRunner = this;

         try {
            var var40: IslandRunner = var31;
            if (var31.core != null) {
               var40.getCore().close();
            }

            var40 = (IslandRunner)Result.constructor-impl(Unit.INSTANCE);
         } catch (var18: java.lang.Throwable) {
            val var39: Any = Result.constructor-impl(ResultKt.createFailure(var18));
         }

         var31 = this;

         try {
            var var43: IslandRunner = var31;
            if (var31.window != null) {
               var43.getWindow().destroy();
            }

            var43 = (IslandRunner)Result.constructor-impl(Unit.INSTANCE);
         } catch (var17: java.lang.Throwable) {
            val var42: Any = Result.constructor-impl(ResultKt.createFailure(var17));
         }
      }
   }

   @JvmStatic
   fun `_init_$lambda$0`(it: IslandWindow): IslandEnv {
      return it;
   }

   @JvmStatic
   fun `clock$lambda$0`(): Long {
      return System.nanoTime() / 1000000L;
   }

   @JvmStatic
   fun `run$lambda$0`(`this$0`: IslandRunner): Unit {
      if (`this$0`.ready) {
         `this$0`.getWindow().wake();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `run$lambda$1`(`this$0`: IslandRunner, url: java.lang.String): Unit {
      `this$0`.loadCover.invoke(url, new Function2<ImageBitmap, Color, Unit>(`this$0`, url) {
         {
            this.this$0 = `$receiver`;
            this.$url = `$url`;
         }

         public final void invoke_0Yiz4hI/* $VF was: invoke-0Yiz4hI*/(ImageBitmap bmp, Color tint) {
            this.this$0.post(<unrepresentable>::invoke_0Yiz4hI$lambda$0);
         }

         private static final Unit invoke_0Yiz4hI$lambda$0(java.lang.String $url, ImageBitmap $bmp, Color $tint, IslandRunner r) {
            r.getCore().setCover-t9lfQc4(`$url`, `$bmp`, `$tint`);
            return Unit.INSTANCE;
         }
      });
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `run$lambda$2`(): Long {
      return System.nanoTime();
   }

   @JvmStatic
   fun `run$lambda$3`(`this$0`: IslandRunner, it: java.lang.String): Unit {
      try {
         Diag.INSTANCE.log(it);
         val var6: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var5: java.lang.Throwable) {
         val `$this$run_u24lambda_u243_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      return Unit.INSTANCE;
   }
}
