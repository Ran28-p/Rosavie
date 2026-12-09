package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Native
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nAmbientMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbientMode.kt\ncom/auralys/desktop/WindowsAwakeLock\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,564:1\n1#2:565\n*E\n"])
public class WindowsAwakeLock : AwakeLock {
   private final val windows: Boolean

   private final val kernel: com.auralys.desktop.WindowsAwakeLock.Kernel?
      private final get() {
         return this.kernel$delegate.getValue() as WindowsAwakeLock.Kernel;
      }


   private final val thread: ExecutorService
      private final get() {
         return this.thread$delegate.getValue() as ExecutorService;
      }


   public override fun hold() {
      this.call(ES_CONTINUOUS or 2);
   }

   public override fun release() {
      this.call(ES_CONTINUOUS);
   }

   private fun call(flags: Int) {
      if (this.windows) {
         val var2: WindowsAwakeLock = this;

         try {
            var2.getThread().execute(WindowsAwakeLock::call$lambda$0$0);
            val var7: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var5: java.lang.Throwable) {
            val `$this$call_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }
   }

   @JvmStatic
   fun `kernel_delegate$lambda$0`(`this$0`: WindowsAwakeLock): WindowsAwakeLock.Kernel {
      var `$this$kernel_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$kernel_delegate_u24lambda_u240_u240` = Result.constructor-impl(
            Native.load("kernel32", WindowsAwakeLock.Kernel.class) as WindowsAwakeLock.Kernel
         );
      } catch (var4: java.lang.Throwable) {
         `$this$kernel_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$kernel_delegate_u24lambda_u240_u240`)) null else `$this$kernel_delegate_u24lambda_u240_u240`) as WindowsAwakeLock.Kernel;
   }

   @JvmStatic
   fun `thread_delegate$lambda$0$0`(r: Runnable): Thread {
      val var1: Thread = new Thread(r, "auralys-awake");
      var1.setDaemon(true);
      return var1;
   }

   @JvmStatic
   fun `thread_delegate$lambda$0`(): ExecutorService {
      return Executors.newSingleThreadExecutor(WindowsAwakeLock::thread_delegate$lambda$0$0);
   }

   @JvmStatic
   fun `call$lambda$0$0`(`$this_runCatching`: WindowsAwakeLock, `$flags`: Int) {
      val var2: WindowsAwakeLock = `$this_runCatching`;

      try {
         val var10000: WindowsAwakeLock.Kernel = var2.getKernel();
         val var6: Any = Result.constructor-impl(if (var10000 != null) var10000.SetThreadExecutionState(`$flags`) else null);
      } catch (var5: java.lang.Throwable) {
         val `$this$call_u24lambda_u240_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }
   }

   private companion object {
      public final val ES_CONTINUOUS: Int
      public const val ES_DISPLAY_REQUIRED: Int
   }

   private interface Kernel : Library {
      public abstract fun SetThreadExecutionState(flags: Int): Int {
      }
   }
}
