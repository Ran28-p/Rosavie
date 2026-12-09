package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.time.LocalDateTime
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nDiag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Diag.kt\ncom/auralys/desktop/Diag\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"])
public object Diag {
   private final val flag: File = new File(Store.INSTANCE.getDir(), "running.flag")
   private final val logFile: File = new File(Store.INSTANCE.getDir(), "crash.log")
   private final var startedAt: Long
   private final var boot: Long
   private final var lastMessage: String = ""
   private final var lastLoggedAt: Long

   public fun begin(): Boolean {
      var early: Boolean = false;
      val var2: Diag = this;

      try {
         val var16: Diag = var2;
         boot = WinTune.INSTANCE.bootTimeMs();
         if (flag.exists()) {
            var parts: java.util.List;
            var var20: Long;
            label56: {
               parts = StringsKt.split$default(StringsKt.trim(FilesKt.readText$default(flag, null, 1, null)).toString(), new char[]{' '}, false, 0, 6, null);
               val var18: java.lang.String = CollectionsKt.getOrNull(parts, 0) as java.lang.String;
               if (var18 != null) {
                  val var19: java.lang.Long = StringsKt.toLongOrNull(var18);
                  if (var19 != null) {
                     var20 = var19;
                     break label56;
                  }
               }

               var20 = 0L;
            }

            label51: {
               val var21: java.lang.String = CollectionsKt.getOrNull(parts, 1) as java.lang.String;
               if (var21 != null) {
                  val var22: java.lang.Long = StringsKt.toLongOrNull(var21);
                  if (var22 != null) {
                     var20 = var22;
                     break label51;
                  }
               }

               var20 = var20;
            }

            label46: {
               val var24: java.lang.String = CollectionsKt.getOrNull(parts, 2) as java.lang.String;
               if (var24 != null) {
                  val var25: java.lang.Long = StringsKt.toLongOrNull(var24);
                  if (var25 != null) {
                     var20 = var25;
                     break label46;
                  }
               }

               var20 = 0L;
            }

            val minutes: Long = (var20 - var20) / '\uea60';
            if (var20 > 0L && boot > 0L && Math.abs(boot - var20) > 120000L) {
               var16.log("The previous run ended when Windows was shut down or restarted (it had run about $minutes min).");
            } else if (parts.size() < 3) {
               var16.log("The flag of an older version was left behind (it had run about $minutes min): not counted as a bad run.");
            } else {
               var16.log("The previous run did not end normally (it had run about $minutes min).");
               early = minutes < 10L;
            }
         }

         startedAt = System.currentTimeMillis();
         FilesKt.writeText$default(flag, "${startedAt} ${startedAt} ${boot}", null, 2, null);
         val var17: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var15: java.lang.Throwable) {
         val `$this$begin_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var15));
      }

      return early;
   }

   public fun beat() {
      val var1: Diag = this;

      try {
         var var5: Diag = var1;
         FilesKt.writeText$default(flag, "${startedAt} ${System.currentTimeMillis()} ${boot}", null, 2, null);
         var5 = (Diag)Result.constructor-impl(Unit.INSTANCE);
      } catch (var4: java.lang.Throwable) {
         val `$this$beat_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }

   public fun end() {
      val var1: Diag = this;

      try {
         var var5: Diag = var1;
         var5 = (Diag)Result.constructor-impl(flag.delete());
      } catch (var4: java.lang.Throwable) {
         val `$this$end_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }

   @Synchronized
   public fun log(message: String) {
      val var2: Diag = this;

      try {
         var var14: Diag = var2;
         val now: Long = System.currentTimeMillis();
         val key: java.lang.String = StringsKt.take(message, 300);
         if (key == lastMessage && now - lastLoggedAt < 10000L) {
            return;
         }

         lastMessage = key;
         lastLoggedAt = now;
         if (logFile.length() > 262144L) {
            try {
               val var16: Any = Result.constructor-impl(
                  Files.move(logFile.toPath(), new File(Store.INSTANCE.getDir(), "crash.log.1").toPath(), StandardCopyOption.REPLACE_EXISTING)
               );
            } catch (var12: java.lang.Throwable) {
               val `$this$log_u24lambda_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var12));
            }
         }

         val rt: Runtime = Runtime.getRuntime();
         FilesKt.appendText$default(
            logFile,
            "${LocalDateTime.now()} $message\n  app 1.9.7, ${System.getProperty("os.name")} ${System.getProperty("os.version")}, java ${System.getProperty(
               "java.version"
            )}, ${rt.availableProcessors()} cores, heap max ${rt.maxMemory() / (long)1048576} MB, perf ${Store.INSTANCE.getSettings().getPerf()}, zoom ${Display.INSTANCE
               .getZoom()}, work area ${Display.INSTANCE.getWorkArea().width}x${Display.INSTANCE.getWorkArea().height}, graphics ${RenderMode.INSTANCE
               .getName()}\n\n",
            null,
            2,
            null
         );
         var14 = (Diag)Result.constructor-impl(Unit.INSTANCE);
      } catch (var13: java.lang.Throwable) {
         val `$this$log_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var13));
      }
   }
}
