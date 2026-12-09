package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.Locale
import kotlin.enums.EnumEntries
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTaskbarThumbs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbs.kt\ncom/auralys/desktop/ThumbBarEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,516:1\n399#1,8:517\n399#1,8:525\n399#1,8:534\n1#2:533\n*S KotlinDebug\n*F\n+ 1 TaskbarThumbs.kt\ncom/auralys/desktop/ThumbBarEngine\n*L\n309#1:517,8\n316#1:525,8\n385#1:534,8\n*E\n"])
public class ThumbBarEngine(com: ThumbBarCom,
   subclass: WindowSubclass,
   guard: ThumbGuard,
   log: (String) -> Unit,
   toast: (String) -> Unit,
   nanoClock: () -> Long = ThumbBarEngine::_init_$lambda$0
) {
   private final val com: ThumbBarCom
   private final val subclass: WindowSubclass
   private final val guard: ThumbGuard
   private final val log: (String) -> Unit
   private final val toast: (String) -> Unit
   private final val nanoClock: () -> Long

   public final var phase: com.auralys.desktop.ThumbBarEngine.Phase
      private set

   public final var stopReason: String?
      private set

   private final var hwnd: Long
   private final var last: List<ThumbButtonSpec>
   private final var state: ThumbState
   private final var stale: Boolean
   private final var slowReported: Boolean

   init {
      this.com = com;
      this.subclass = subclass;
      this.guard = guard;
      this.log = log;
      this.toast = toast;
      this.nanoClock = nanoClock;
      this.phase = ThumbBarEngine.Phase.IDLE;
      this.last = CollectionsKt.emptyList();
      this.state = new ThumbState(true, false, false, false);
   }

   public fun start(hwnd: Long, initial: ThumbState) {
      if (this.phase === ThumbBarEngine.Phase.IDLE) {
         switch (ThumbBarEngine.WhenMappings.$EnumSwitchMapping$0[this.guard.begin().ordinal()]) {
            case 1:
               this.stop("switched off after an earlier problem", true);
               return;
            case 2:
               this.stop("the previous run died here", true);
               this.toast.invoke("Tombol di pratinjau taskbar dimatikan karena ada masalah");
               return;
            case 3:
               this.hwnd = hwnd;
               this.state = initial;
               if (!this.guard.enter()) {
                  stop$default(this, "the guard marker could not be written", false, 2, null);
                  return;
               } else {
                  label74: {
                     label73: {
                        label72: {
                           label71: {
                              try {
                                 try {
                                    if (!this.subclass.install(hwnd)) {
                                       stop$default(this, "the window procedure could not be replaced", false, 2, null);
                                       break label74;
                                    }

                                    val `$i$f$timed`: Long = (this.nanoClock.invoke() as java.lang.Number).longValue();
                                    val var21: Int = this.com.create();
                                    val var11: Long = ((this.nanoClock.invoke() as java.lang.Number).longValue() - `$i$f$timed`) / 1000000;
                                    if (var11 > 50L && !this.slowReported) {
                                       this.slowReported = true;
                                       this.log.invoke("thumbbar: create took $var11 ms (it should take microseconds)");
                                    }

                                    if (this.failed(var21)) {
                                       stop$default(this, "ITaskbarList3 could not be created (HRESULT ${this.hex(var21)})", false, 2, null);
                                       break label73;
                                    }

                                    this.subclass.setEnabled(initial.getEnabled());
                                    this.last = ThumbButtonModel.INSTANCE.build(initial);
                                    val `t0$ivx`: Long = (this.nanoClock.invoke() as java.lang.Number).longValue();
                                    val `r$ivx`: Int = this.com.add(hwnd, this.last);
                                    val `ms$ivx`: Long = ((this.nanoClock.invoke() as java.lang.Number).longValue() - `t0$ivx`) / 1000000;
                                    if (`ms$ivx` > 50L && !this.slowReported) {
                                       this.slowReported = true;
                                       this.log.invoke("thumbbar: add took $`ms$ivx` ms (it should take microseconds)");
                                    }

                                    if (this.failed(`r$ivx`)) {
                                       stop$default(this, "ThumbBarAddButtons failed (HRESULT ${this.hex(`r$ivx`)})", false, 2, null);
                                       break label72;
                                    }

                                    this.phase = ThumbBarEngine.Phase.ACTIVE;
                                    break label71;
                                 } catch (var15: java.lang.Throwable) {
                                    stop$default(this, "exception ${var15.getClass().getSimpleName()}: ${var15.getMessage()}", false, 2, null);
                                 }
                              } catch (var16: java.lang.Throwable) {
                                 this.guard.leave();
                              }

                              this.guard.leave();
                           }

                           this.guard.leave();
                        }

                        this.guard.leave();
                     }

                     this.guard.leave();
                  }

                  this.guard.leave();
               }
            default:
               throw new NoWhenBranchMatchedException();
         }
      }
   }

   public fun update(s: ThumbState) {
      if (this.phase === ThumbBarEngine.Phase.ACTIVE) {
         this.state = s;
         this.subclass.setEnabled(s.getEnabled());
         if (this.stale && s.getEnabled()) {
            this.stale = false;
            this.readd();
         } else {
            val specs: java.util.List = ThumbButtonModel.INSTANCE.build(s);
            if (!(specs == this.last)) {
               this.last = specs;
               this.batch("ThumbBarUpdateButtons", ThumbBarEngine::update$lambda$0);
            }
         }
      }
   }

   public fun onTaskbarButtonCreated() {
      if (this.phase === ThumbBarEngine.Phase.ACTIVE) {
         if (!this.state.getEnabled()) {
            this.stale = true;
         } else {
            this.readd();
         }
      }
   }

   private fun readd() {
      this.last = ThumbButtonModel.INSTANCE.build(this.state);
      this.batch("re-adding the buttons", ThumbBarEngine::readd$lambda$0);
   }

   public fun stop() {
      this.stop("closing", true);
   }

   private fun stop(reason: String, quiet: Boolean = false) {
      if (this.phase != ThumbBarEngine.Phase.STOPPED || this.stopReason == null) {
         this.phase = ThumbBarEngine.Phase.STOPPED;
         this.stopReason = reason;
         var var3: ThumbBarEngine = this;

         try {
            var3.subclass.setEnabled(false);
            val var14: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var9: java.lang.Throwable) {
            val `$this$stop_u24lambda_u243`: Any = Result.constructor-impl(ResultKt.createFailure(var9));
         }

         var3 = this;

         try {
            var3.subclass.uninstall();
            val var17: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var8: java.lang.Throwable) {
            val var15: Any = Result.constructor-impl(ResultKt.createFailure(var8));
         }

         var3 = this;

         try {
            var3.com.dispose();
            val var20: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var7: java.lang.Throwable) {
            val var18: Any = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         var3 = this;

         try {
            var3.guard.leave();
            val var23: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var6: java.lang.Throwable) {
            val var21: Any = Result.constructor-impl(ResultKt.createFailure(var6));
         }

         if (!quiet) {
            this.log.invoke("thumbbar: stopped for this session: $reason");
         }
      }
   }

   private fun batch(what: String, call: () -> Int) {
      if (!this.guard.enter()) {
         stop$default(this, "the guard marker could not be written", false, 2, null);
      } else {
         label55: {
            label56: {
               try {
                  try {
                     val `t0$iv`: Long = (this.nanoClock.invoke() as java.lang.Number).longValue();
                     val var16: Int = (call.invoke() as java.lang.Number).intValue();
                     val `ms$iv`: Long = ((this.nanoClock.invoke() as java.lang.Number).longValue() - `t0$iv`) / 1000000;
                     if (`ms$iv` > 50L && !this.slowReported) {
                        this.slowReported = true;
                        this.log.invoke("thumbbar: $what took $`ms$iv` ms (it should take microseconds)");
                     }

                     if (this.failed(var16)) {
                        stop$default(this, "$what failed (HRESULT ${this.hex(var16)})", false, 2, null);
                     }
                     break label56;
                  } catch (var12: java.lang.Throwable) {
                     stop$default(this, "$what threw ${var12.getClass().getSimpleName()}: ${var12.getMessage()}", false, 2, null);
                  }
               } catch (var13: java.lang.Throwable) {
                  this.guard.leave();
               }

               this.guard.leave();
               return;
            }

            this.guard.leave();
         }
      }
   }

   private fun failed(hr: Int): Boolean {
      return hr < 0;
   }

   private fun hex(hr: Int): String {
      var var10000: java.lang.String = Integer.toHexString(hr);
      var10000 = var10000.toUpperCase(Locale.ROOT);
      return "0x$var10000";
   }

   private inline fun <T> timed(what: String, block: () -> T): T {
      val t0: Long = (this.nanoClock.invoke() as java.lang.Number).longValue();
      val r: Any = block.invoke();
      val ms: Long = ((this.nanoClock.invoke() as java.lang.Number).longValue() - t0) / 1000000;
      if (ms > 50L && !this.slowReported) {
         this.slowReported = true;
         this.log.invoke("thumbbar: $what took $ms ms (it should take microseconds)");
      }

      return (T)r;
   }

   @JvmStatic
   fun `_init_$lambda$0`(): Long {
      return System.nanoTime();
   }

   @JvmStatic
   fun `update$lambda$0`(`this$0`: ThumbBarEngine, `$specs`: java.util.List): Int {
      return `this$0`.com.update(`this$0`.hwnd, `$specs`);
   }

   @JvmStatic
   fun `readd$lambda$0`(`this$0`: ThumbBarEngine): Int {
      `this$0`.com.release();
      val c: Int = `this$0`.com.create();
      return if (`this$0`.failed(c)) c else `this$0`.com.add(`this$0`.hwnd, `this$0`.last);
   }

   public enum class Phase {
      IDLE,
      ACTIVE,
      STOPPED
      @JvmStatic
      fun getEntries(): EnumEntries<ThumbBarEngine.Phase> {
         return $ENTRIES;
      }
   }
}
