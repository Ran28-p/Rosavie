package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.lang.management.ManagementFactory
import java.lang.management.OperatingSystemMXBean
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nWinTune.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WinTune.kt\ncom/auralys/desktop/Perf\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n1#2:147\n*E\n"])
public object Perf {
   private final val cores: Int = Runtime.getRuntime().availableProcessors()

   private final val ramGb: Double by LazyKt.lazy(Perf::ramGb_delegate$lambda$0)
      private final get() {
         return (ramGb$delegate.getValue() as java.lang.Number).doubleValue();
      }


   public final val weak: Boolean
      public final get() {
         return cores <= 2 || this.getRamGb() < 5.0;
      }


   public final val mid: Boolean
      public final get() {
         return cores <= 4 || this.getRamGb() < 8.0;
      }


   public fun applyFirstRun() {
      if (!Store.INSTANCE.getSettings().getPerfAuto()) {
         val level: Int = if (this.getWeak()) 2 else (if (this.getMid()) 1 else (if (!Store.INSTANCE.getSettings().getGlassFull()) 1 else 0));
         Store.INSTANCE.update(Perf::applyFirstRun$lambda$0);
         if (level > 0) {
            Toasts.show$default(
               Toasts.INSTANCE,
               if (level == 2)
                  "PC ini terdeteksi ringan: Mode Ringan dinyalakan supaya tetap lancar. Ubah di Pengaturan > Tampilan."
                  else
                  "Mode Seimbang dinyalakan supaya lancar di PC ini. Ubah di Pengaturan > Tampilan.",
               false,
               null,
               null,
               14,
               null
            );
         }
      }
   }

   @JvmStatic
   fun `ramGb_delegate$lambda$0`(): Double {
      val var0: Perf = INSTANCE;

      var `$this$ramGb_delegate_u24lambda_u240_u240`: Any;
      try {
         val var10000: OperatingSystemMXBean = ManagementFactory.getOperatingSystemMXBean();
         `$this$ramGb_delegate_u24lambda_u240_u240` = Result.constructor-impl(
            (double)(var10000 as com.sun.management.OperatingSystemMXBean).getTotalMemorySize() / 1.0737418E9F
         );
      } catch (var3: java.lang.Throwable) {
         `$this$ramGb_delegate_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      return ((if (Result.isFailure-impl(`$this$ramGb_delegate_u24lambda_u240_u240`)) 16.0 else `$this$ramGb_delegate_u24lambda_u240_u240`) as java.lang.Number)
         .doubleValue();
   }

   @JvmStatic
   fun `applyFirstRun$lambda$0`(`$level`: Int, it: Settings): Settings {
      return Settings.copy$default(
         it,
         null,
         null,
         0.0F,
         null,
         false,
         false,
         false,
         false,
         0.0F,
         null,
         0.0F,
         false,
         false,
         null,
         null,
         0,
         false,
         false,
         null,
         null,
         false,
         null,
         null,
         0,
         false,
         null,
         false,
         false,
         true,
         `$level`,
         true,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         false,
         0,
         null,
         null,
         false,
         0,
         false,
         false,
         0,
         0,
         false,
         false,
         0,
         0,
         0,
         false,
         false,
         0,
         false,
         false,
         0,
         false,
         false,
         false,
         0,
         false,
         false,
         0,
         null,
         0,
         false,
         0,
         0,
         false,
         false,
         null,
         null,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         false,
         false,
         false,
         false,
         false,
         false,
         false,
         null,
         null,
         null,
         0,
         false,
         false,
         false,
         false,
         false,
         0,
         0,
         0,
         false,
         -1879048193,
         -1,
         -1,
         1023,
         null
      );
   }
}
