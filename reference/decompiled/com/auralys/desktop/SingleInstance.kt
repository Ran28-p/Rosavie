package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import java.io.RandomAccessFile
import java.nio.channels.FileChannel
import java.nio.channels.FileLock
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSingleInstance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleInstance.kt\ncom/auralys/desktop/SingleInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"])
public object SingleInstance {
   private final var channel: FileChannel?
   private final var lock: FileLock?
   private final var seenWake: String = ""

   private final val lockFile: File
      private final get() {
         return new File(AppDirs.INSTANCE.getData(), "instance.lock");
      }


   private final val pidFile: File
      private final get() {
         return new File(AppDirs.INSTANCE.getData(), "instance.pid");
      }


   private final val wakeFile: File
      private final get() {
         return new File(AppDirs.INSTANCE.getData(), "wake.flag");
      }


   public fun claim(): Boolean {
      var file: Boolean;
      try {
         val var12: RandomAccessFile = new RandomAccessFile(this.getLockFile(), "rw");
         val e: FileLock = var12.getChannel().tryLock();
         val var10000: Boolean;
         if (e == null) {
            var12.close();
            var `$this$claim_u24lambda_u243`: SingleInstance = this;

            var var5: Any;
            try {
               var5 = Result.constructor-impl(
                  java.lang.Long.parseLong(StringsKt.trim(FilesKt.readText$default(`$this$claim_u24lambda_u243`.getPidFile(), null, 1, null)).toString())
               );
            } catch (var10: java.lang.Throwable) {
               var5 = Result.constructor-impl(ResultKt.createFailure(var10));
            }

            val running: java.lang.Long = (if (Result.isFailure-impl(var5)) null else var5) as java.lang.Long;
            if (running != null) {
               WinTune.INSTANCE.allowForeground(running);
            }

            `$this$claim_u24lambda_u243` = this;

            try {
               FilesKt.writeText$default(`$this$claim_u24lambda_u243`.getWakeFile(), java.lang.String.valueOf(System.nanoTime()), null, 2, null);
               var5 = Result.constructor-impl(Unit.INSTANCE);
            } catch (var9: java.lang.Throwable) {
               var5 = Result.constructor-impl(ResultKt.createFailure(var9));
            }

            var10000 = false;
         } else {
            channel = var12.getChannel();
            lock = e;
            var var13: SingleInstance = this;

            try {
               FilesKt.writeText$default(var13.getPidFile(), java.lang.String.valueOf(ProcessHandle.current().pid()), null, 2, null);
               val var19: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var8: java.lang.Throwable) {
               val var17: Any = Result.constructor-impl(ResultKt.createFailure(var8));
            }

            var13 = this;

            var var20: Any;
            try {
               var20 = Result.constructor-impl(FilesKt.readText$default(var13.getWakeFile(), null, 1, null));
            } catch (var7: java.lang.Throwable) {
               var20 = Result.constructor-impl(ResultKt.createFailure(var7));
            }

            seenWake = (if (Result.isFailure-impl(var20)) "" else var20) as java.lang.String;
            var10000 = true;
         }

         file = var10000;
      } catch (var11: Exception) {
         file = true;
      }

      return file;
   }

   public fun woken(): Boolean {
      val var2: SingleInstance = this;

      var `$this$woken_u24lambda_u240`: Any;
      try {
         `$this$woken_u24lambda_u240` = Result.constructor-impl(FilesKt.readText$default(var2.getWakeFile(), null, 1, null));
      } catch (var5: java.lang.Throwable) {
         `$this$woken_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      val now: java.lang.String = (if (Result.isFailure-impl(`$this$woken_u24lambda_u240`)) "" else `$this$woken_u24lambda_u240`) as java.lang.String;
      if (now == seenWake) {
         return false;
      } else {
         seenWake = now;
         return true;
      }
   }
}
