package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nSystemAutostart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemAutostart.kt\ncom/auralys/desktop/KeepAwake\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n1#2:327\n*E\n"])
public class KeepAwake(api: PowerApi) {
   private final val api: PowerApi
   private final var held: Boolean

   init {
      this.api = api;
   }

   public fun update(wanted: Boolean) {
      if (wanted != this.held) {
         this.held = wanted;
         val var2: KeepAwake = this;

         try {
            var2.api.hold(wanted);
            val var7: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var5: java.lang.Throwable) {
            val `$this$update_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }
   }

   public fun stop() {
      if (this.held) {
         val var1: KeepAwake = this;

         try {
            var1.api.hold(false);
            val var8: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var5: java.lang.Throwable) {
            val `$this$stop_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }

      this.held = false;
      val var6: KeepAwake = this;

      try {
         var6.api.close();
         val var11: Any = Result.constructor-impl(Unit.INSTANCE);
      } catch (var4: java.lang.Throwable) {
         val var9: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }
}
