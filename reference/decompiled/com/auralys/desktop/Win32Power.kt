package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Native
import java.util.concurrent.LinkedBlockingQueue
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nSystemAutostart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemAutostart.kt\ncom/auralys/desktop/Win32Power\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n1#2:327\n*E\n"])
public class Win32Power : PowerApi {
   private final val kernel: com.auralys.desktop.Win32Power.Kernel32? by LazyKt.lazy(Win32Power::kernel_delegate$lambda$0)
      private final get() {
         return this.kernel$delegate.getValue() as Win32Power.Kernel32;
      }


   private final val queue: LinkedBlockingQueue<Int> = new LinkedBlockingQueue()
   private final var thread: Thread?

   @Synchronized
   public override fun hold(on: Boolean) {
      var var10000: java.lang.String = System.getProperty("os.name");
      if (var10000 == null) {
         var10000 = "";
      }

      if (StringsKt.startsWith$default(var10000, "Windows", false, 2, null)) {
         if (this.thread == null) {
            if (!on) {
               return;
            }

            val var2: Thread = new Thread(Win32Power::hold$lambda$0, "auralys-keep-awake");
            var2.setDaemon(true);
            var2.start();
            this.thread = var2;
         }

         this.queue.put(if (on) 1 else 0);
      }
   }

   @Synchronized
   public override fun close() {
      if (this.thread != null) {
         val t: Thread = this.thread;
         this.thread = null;
         this.queue.put(-1);
         val var2: Win32Power = this;

         try {
            var var6: Win32Power = var2;
            t.join(500L);
            var6 = (Win32Power)Result.constructor-impl(Unit.INSTANCE);
         } catch (var5: java.lang.Throwable) {
            val `$this$close_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }
   }

   @JvmStatic
   fun `kernel_delegate$lambda$0`(`this$0`: Win32Power): Win32Power.Kernel32 {
      var `$this$kernel_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$kernel_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("kernel32", Win32Power.Kernel32.class) as Win32Power.Kernel32);
      } catch (var4: java.lang.Throwable) {
         `$this$kernel_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$kernel_delegate_u24lambda_u240_u240`)) null else `$this$kernel_delegate_u24lambda_u240_u240`) as Win32Power.Kernel32;
   }

   @JvmStatic
   fun `hold$lambda$0`(`this$0`: Win32Power) {
      label69: {
         val k: Win32Power.Kernel32 = `this$0`.getKernel();

         try {
            while (true) {
               val want: Int = `this$0`.queue.take();
               if (want < 0) {
                  break;
               }

               try {
                  val var10000: Int;
                  if (k != null) {
                     var var10001: Int;
                     label58: {
                        if (want != null) {
                           if (want == 1) {
                              var10001 = -2147483647;
                              break label58;
                           }
                        }

                        var10001 = Integer.MIN_VALUE;
                     }

                     var10000 = k.SetThreadExecutionState(var10001);
                  } else {
                     var10000 = null;
                  }

                  val var17: Any = Result.constructor-impl(var10000);
               } catch (var9: java.lang.Throwable) {
                  val var16: Any = Result.constructor-impl(ResultKt.createFailure(var9));
               }
            }
         } catch (var10: java.lang.Throwable) {
            try {
               val var15: Any = Result.constructor-impl(if (k != null) k.SetThreadExecutionState(Integer.MIN_VALUE) else null);
            } catch (var7: java.lang.Throwable) {
               val `$this$hold_u24lambda_u240_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
            }
         }

         try {
            val var14: Any = Result.constructor-impl(if (k != null) k.SetThreadExecutionState(Integer.MIN_VALUE) else null);
         } catch (var8: java.lang.Throwable) {
            val `$this$hold_u24lambda_u240_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var8));
         }
      }
   }

   public companion object {
      private const val ES_CONTINUOUS: Int
      private const val ES_SYSTEM_REQUIRED: Int
   }

   private interface Kernel32 : Library {
      public abstract fun SetThreadExecutionState(flags: Int): Int {
      }
   }
}
