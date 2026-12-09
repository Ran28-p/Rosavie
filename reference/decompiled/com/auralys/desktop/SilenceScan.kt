package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPcmEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PcmEngine.kt\ncom/auralys/desktop/SilenceScan\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,897:1\n1#2:898\n*E\n"])
internal object SilenceScan {
   private final val pool: ExecutorService by LazyKt.lazy(SilenceScan::pool_delegate$lambda$0)
      private final get() {
         return pool$delegate.getValue() as ExecutorService;
      }


   public fun submit(track: PcmTrack, open: () -> PcmSource) {
      this.getPool().execute(SilenceScan::submit$lambda$0);
   }

   public fun tailEnd(open: () -> PcmSource): Long {
      label48: {
         val src: PcmSource = open.invoke() as PcmSource;

         label45: {
            try {
               val rate: Int = src.getSampleRate();
               if (src.getDurationMs() < 8000L) {
                  break label45;
               }

               var pos: Long = src.seek(src.getDurationMs() - (long)3500) * rate / 1000;
               var lastLoud: Long = -1L;

               while (true) {
                  val var10000: PcmBlock = src.next();
                  if (var10000 == null) {
                     val end: Long = Math.max(
                        if (lastLoud < 0L) pos - (long)rate * (long)2500 / (long)1000 else lastLoud + 1L + (long)rate * (long)40 / (long)1000,
                        pos - (long)rate * (long)2500 / (long)1000
                     );
                     val var18: Long = if (end >= pos - rate / 100) java.lang.Long.MAX_VALUE else end;
                     break;
                  }

                  val i: Int = Silence.INSTANCE.lastLoud(var10000);
                  if (i >= 0) {
                     lastLoud = pos + i;
                  }

                  pos += var10000.getFrames();
               }
            } catch (var20: java.lang.Throwable) {
               src.close();
            }

            src.close();
         }

         src.close();
      }
   }

   @JvmStatic
   fun `pool_delegate$lambda$0$0`(r: Runnable): Thread {
      val var1: Thread = new Thread(r, "auralys-scan");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   }

   @JvmStatic
   fun `pool_delegate$lambda$0`(): ExecutorService {
      return Executors.newSingleThreadExecutor(SilenceScan::pool_delegate$lambda$0$0);
   }

   @JvmStatic
   fun `submit$lambda$0`(`$track`: PcmTrack, `$open`: Function0) {
      if (!`$track`.getClosed()) {
         val var4: SilenceScan = INSTANCE;

         var `$this$submit_u24lambda_u240_u240`: Any;
         try {
            `$this$submit_u24lambda_u240_u240` = Result.constructor-impl(var4.tailEnd(`$open`));
         } catch (var7: java.lang.Throwable) {
            `$this$submit_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var7));
         }

         val end: Long = ((if (Result.isFailure-impl(`$this$submit_u24lambda_u240_u240`)) java.lang.Long.MAX_VALUE else `$this$submit_u24lambda_u240_u240`) as java.lang.Number)
            .longValue();
         if (!`$track`.getClosed()) {
            `$track`.getFeeder().setEndAtFrame(end);
         }
      }
   }
}
