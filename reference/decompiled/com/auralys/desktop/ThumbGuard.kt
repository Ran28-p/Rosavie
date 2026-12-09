package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.File
import kotlin.enums.EnumEntries
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTaskbarThumbs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbs.kt\ncom/auralys/desktop/ThumbGuard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,516:1\n1#2:517\n*E\n"])
public class ThumbGuard(dir: File, log: (String) -> Unit) {
   private final val dir: File
   private final val log: (String) -> Unit
   private final val marker: File
   private final val off: File

   init {
      this.dir = dir;
      this.log = log;
      this.marker = new File(this.dir, "thumbbar.start");
      this.off = new File(this.dir, "thumbbar.off");
   }

   public fun isOff(): Boolean {
      val var1: ThumbGuard = this;

      var `$this$isOff_u24lambda_u240`: Any;
      try {
         `$this$isOff_u24lambda_u240` = Result.constructor-impl(var1.off.exists());
      } catch (var4: java.lang.Throwable) {
         `$this$isOff_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$isOff_u24lambda_u240`)) false else `$this$isOff_u24lambda_u240`) as java.lang.Boolean;
   }

   public fun markerPresent(): Boolean {
      val var1: ThumbGuard = this;

      var `$this$markerPresent_u24lambda_u240`: Any;
      try {
         `$this$markerPresent_u24lambda_u240` = Result.constructor-impl(var1.marker.exists());
      } catch (var4: java.lang.Throwable) {
         `$this$markerPresent_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return (if (Result.isFailure-impl(`$this$markerPresent_u24lambda_u240`)) false else `$this$markerPresent_u24lambda_u240`) as java.lang.Boolean;
   }

   public fun begin(): com.auralys.desktop.ThumbGuard.Start {
      if (this.isOff()) {
         return ThumbGuard.Start.OFF;
      } else if (this.markerPresent()) {
         var var1: ThumbGuard = this;

         try {
            SafeFile.INSTANCE.write(var1.off, "thumbbar stopped at ${System.currentTimeMillis()}: the previous run did not come back from a native call\n");
            val var8: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var5: java.lang.Throwable) {
            val `$this$begin_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }

         var1 = this;

         try {
            val var11: Any = Result.constructor-impl(var1.marker.delete());
         } catch (var4: java.lang.Throwable) {
            val var9: Any = Result.constructor-impl(ResultKt.createFailure(var4));
         }

         this.log.invoke("thumbbar: the previous run died inside the taskbar-button code, the feature is off for good");
         return ThumbGuard.Start.DIED;
      } else {
         return ThumbGuard.Start.GO;
      }
   }

   public fun enter(): Boolean {
      val var1: ThumbGuard = this;

      try {
         FilesKt.writeText$default(var1.marker, "inside native code since ${System.currentTimeMillis()}\n", null, 2, null);
         val var6: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var4: java.lang.Throwable) {
         val `$this$enter_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      return this.markerPresent();
   }

   public fun leave() {
      val var1: ThumbGuard = this;

      try {
         val var6: Any = Result.constructor-impl(var1.marker.delete());
      } catch (var4: java.lang.Throwable) {
         val `$this$leave_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }

   public fun clearOff() {
      var var1: ThumbGuard = this;

      try {
         val var8: Any = Result.constructor-impl(var1.off.delete());
      } catch (var5: java.lang.Throwable) {
         val `$this$clearOff_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
      }

      var1 = this;

      try {
         val var11: Any = Result.constructor-impl(var1.marker.delete());
      } catch (var4: java.lang.Throwable) {
         val var9: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }

   public enum class Start {
      GO,
      OFF,
      DIED
      @JvmStatic
      fun getEntries(): EnumEntries<ThumbGuard.Start> {
         return $ENTRIES;
      }
   }
}
