package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Library
import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.WString
import com.sun.jna.ptr.IntByReference
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nWinTune.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WinTune.kt\ncom/auralys/desktop/WinTune\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"])
public object WinTune {
   private final val windows: Boolean

   private final val kernel: com.auralys.desktop.WinTune.Kernel32?
      private final get() {
         return kernel$delegate.getValue() as WinTune.Kernel32;
      }


   private final val user32: com.auralys.desktop.WinTune.User32?
      private final get() {
         return user32$delegate.getValue() as WinTune.User32;
      }


   private final val winmm: com.auralys.desktop.WinTune.Winmm?
      private final get() {
         return winmm$delegate.getValue() as WinTune.Winmm;
      }


   private final val avrt: com.auralys.desktop.WinTune.Avrt?
      private final get() {
         return avrt$delegate.getValue() as WinTune.Avrt;
      }


   public fun init() {
      if (windows) {
         val var1: WinTune = this;

         try {
            val var10000: WinTune.Kernel32 = var1.getKernel();
            if (var10000 == null) {
               return;
            }

            val me: Pointer = var10000.GetCurrentProcess();
            var10000.SetPriorityClass(me, 32768);
            val state: Memory = new Memory(12L);
            state.setInt(0L, 1);
            state.setInt(4L, 1);
            state.setInt(8L, 0);
            val var9: Any = Result.constructor-impl(var10000.SetProcessInformation(me, 4, state as Pointer, 12));
         } catch (var7: java.lang.Throwable) {
            val `$this$init_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var7));
         }
      }
   }

   public fun bootTimeMs(): Long {
      if (!windows) {
         return 0L;
      } else {
         val var1: WinTune = this;

         var `$this$bootTimeMs_u24lambda_u240`: Any;
         try {
            val var10000: WinTune.Kernel32 = var1.getKernel();
            if (var10000 == null) {
               return 0L;
            }

            `$this$bootTimeMs_u24lambda_u240` = Result.constructor-impl((System.currentTimeMillis() - var10000.GetTickCount64()) / (long)10000 * (long)10000);
         } catch (var6: java.lang.Throwable) {
            `$this$bootTimeMs_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var6));
         }

         return ((if (Result.isFailure-impl(`$this$bootTimeMs_u24lambda_u240`)) 0L else `$this$bootTimeMs_u24lambda_u240`) as java.lang.Number).longValue();
      }
   }

   public fun allowForeground(pid: Long) {
      if (windows) {
         val var3: WinTune = this;

         try {
            val var10000: WinTune.User32 = var3.getUser32();
            val var8: Any = Result.constructor-impl(if (var10000 != null) var10000.AllowSetForegroundWindow((int)pid) else null);
         } catch (var6: java.lang.Throwable) {
            val `$this$allowForeground_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
         }
      }
   }

   public fun timerBegin() {
      if (windows) {
         val var1: WinTune = this;

         try {
            val var10000: WinTune.Winmm = var1.getWinmm();
            val var6: Any = Result.constructor-impl(if (var10000 != null) var10000.timeBeginPeriod(1) else null);
         } catch (var4: java.lang.Throwable) {
            val `$this$timerBegin_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
         }
      }
   }

   public fun timerEnd() {
      if (windows) {
         val var1: WinTune = this;

         try {
            val var10000: WinTune.Winmm = var1.getWinmm();
            val var6: Any = Result.constructor-impl(if (var10000 != null) var10000.timeEndPeriod(1) else null);
         } catch (var4: java.lang.Throwable) {
            val `$this$timerEnd_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
         }
      }
   }

   public fun enterAudioThread(task: String = "Pro Audio"): Pointer? {
      if (!windows) {
         return null;
      } else {
         val var2: WinTune = this;

         var `$this$enterAudioThread_u24lambda_u240`: Any;
         try {
            val var10000: WinTune.Avrt = var2.getAvrt();
            if (var10000 == null) {
               return null;
            }

            val var9: Pointer = var10000.AvSetMmThreadCharacteristicsW(new WString(task), new IntByReference(0));
            if (var9 == null) {
               return null;
            }

            var10000.AvSetMmThreadPriority(var9, 1);
            `$this$enterAudioThread_u24lambda_u240` = Result.constructor-impl(var9);
         } catch (var7: java.lang.Throwable) {
            `$this$enterAudioThread_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         return (if (Result.isFailure-impl(`$this$enterAudioThread_u24lambda_u240`)) null else `$this$enterAudioThread_u24lambda_u240`) as Pointer;
      }
   }

   public fun leaveAudioThread(handle: Pointer?) {
      if (handle != null) {
         val var2: WinTune = this;

         try {
            val var10000: WinTune.Avrt = var2.getAvrt();
            val var7: Any = Result.constructor-impl(if (var10000 != null) var10000.AvRevertMmThreadCharacteristics(handle) else null);
         } catch (var5: java.lang.Throwable) {
            val `$this$leaveAudioThread_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }
   }

   @JvmStatic
   fun `kernel_delegate$lambda$0`(): WinTune.Kernel32 {
      val var0: WinTune = INSTANCE;

      var `$this$kernel_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$kernel_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("kernel32", WinTune.Kernel32.class) as WinTune.Kernel32);
      } catch (var3: java.lang.Throwable) {
         `$this$kernel_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      return (if (Result.isFailure-impl(`$this$kernel_delegate_u24lambda_u240_u240`)) null else `$this$kernel_delegate_u24lambda_u240_u240`) as WinTune.Kernel32;
   }

   @JvmStatic
   fun `user32_delegate$lambda$0`(): WinTune.User32 {
      val var0: WinTune = INSTANCE;

      var `$this$user32_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$user32_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("user32", WinTune.User32.class) as WinTune.User32);
      } catch (var3: java.lang.Throwable) {
         `$this$user32_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      return (if (Result.isFailure-impl(`$this$user32_delegate_u24lambda_u240_u240`)) null else `$this$user32_delegate_u24lambda_u240_u240`) as WinTune.User32;
   }

   @JvmStatic
   fun `winmm_delegate$lambda$0`(): WinTune.Winmm {
      val var0: WinTune = INSTANCE;

      var `$this$winmm_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$winmm_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("winmm", WinTune.Winmm.class) as WinTune.Winmm);
      } catch (var3: java.lang.Throwable) {
         `$this$winmm_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      return (if (Result.isFailure-impl(`$this$winmm_delegate_u24lambda_u240_u240`)) null else `$this$winmm_delegate_u24lambda_u240_u240`) as WinTune.Winmm;
   }

   @JvmStatic
   fun `avrt_delegate$lambda$0`(): WinTune.Avrt {
      val var0: WinTune = INSTANCE;

      var `$this$avrt_delegate_u24lambda_u240_u240`: Any;
      try {
         `$this$avrt_delegate_u24lambda_u240_u240` = Result.constructor-impl(Native.load("avrt", WinTune.Avrt.class) as WinTune.Avrt);
      } catch (var3: java.lang.Throwable) {
         `$this$avrt_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      return (if (Result.isFailure-impl(`$this$avrt_delegate_u24lambda_u240_u240`)) null else `$this$avrt_delegate_u24lambda_u240_u240`) as WinTune.Avrt;
   }

   @JvmStatic
   fun {
      var var10000: java.lang.String = System.getProperty("os.name");
      if (var10000 == null) {
         var10000 = "";
      }

      windows = StringsKt.startsWith$default(var10000, "Windows", false, 2, null);
      kernel$delegate = LazyKt.lazy(WinTune::kernel_delegate$lambda$0);
      user32$delegate = LazyKt.lazy(WinTune::user32_delegate$lambda$0);
      winmm$delegate = LazyKt.lazy(WinTune::winmm_delegate$lambda$0);
      avrt$delegate = LazyKt.lazy(WinTune::avrt_delegate$lambda$0);
   }

   private interface Avrt : Library {
      public abstract fun AvSetMmThreadCharacteristicsW(task: WString, index: IntByReference): Pointer? {
      }

      public abstract fun AvSetMmThreadPriority(handle: Pointer, priority: Int): Boolean {
      }

      public abstract fun AvRevertMmThreadCharacteristics(handle: Pointer): Boolean {
      }
   }

   private interface Kernel32 : Library {
      public abstract fun GetCurrentProcess(): Pointer {
      }

      public abstract fun SetPriorityClass(process: Pointer, priorityClass: Int): Boolean {
      }

      public abstract fun SetProcessInformation(process: Pointer, informationClass: Int, info: Pointer, size: Int): Boolean {
      }

      public abstract fun GetTickCount64(): Long {
      }
   }

   private interface User32 : Library {
      public abstract fun AllowSetForegroundWindow(pid: Int): Boolean {
      }
   }

   private interface Winmm : Library {
      public abstract fun timeBeginPeriod(ms: Int): Int {
      }

      public abstract fun timeEndPeriod(ms: Int): Int {
      }
   }
}
