package com.auralys.desktop

import java.net.SocketTimeoutException
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.TimeoutKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

public suspend fun <T> withLimit(ms: Long, what: String = ..., block: (CoroutineScope, Continuation<T>) -> Any?): T {
   var `$continuation`: Continuation;
   label37: {
      if (`$completion` is <unrepresentable>) {
         `$continuation` = `$completion` as <unrepresentable>;
         if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
            `$continuation`.label -= Integer.MIN_VALUE;
            break label37;
         }
      }

      `$continuation` = new ContinuationImpl(`$completion`) {
         long J$0;
         Object L$0;
         Object L$1;
         int label;

         {
            super(`$completion`);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object $result) {
            this.result = `$result`;
            this.label |= Integer.MIN_VALUE;
            return ErrorsKt.withLimit(0L, null, null, this as Continuation<? super T>);
         }
      };
   }

   val `$result`: Any = `$continuation`.result;
   val var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var var10000: Any;
   switch ($continuation.label) {
      case 0:
         ResultKt.throwOnFailure(`$result`);

         try {
            `$continuation`.L$0 = what;
            `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(block);
            `$continuation`.J$0 = ms;
            `$continuation`.label = 1;
            var10000 = TimeoutKt.withTimeout(ms, block, `$continuation`);
         } catch (var12: TimeoutCancellationException) {
            throw new SocketTimeoutException(what);
         }

         if (var10000 === var9) {
            return var9;
         }
         break;
      case 1:
         ms = `$continuation`.J$0;
         block = `$continuation`.L$1 as Function2;
         what = `$continuation`.L$0 as java.lang.String;

         try {
            ResultKt.throwOnFailure(`$result`);
            var10000 = `$result`;
            break;
         } catch (var11: TimeoutCancellationException) {
            throw new SocketTimeoutException(`$continuation`.L$0 as java.lang.String);
         }
      default:
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
   }

   try {
      return var10000;
   } catch (var10: TimeoutCancellationException) {
      throw new SocketTimeoutException(what);
   }
}

@JvmSynthetic
fun `withLimit$default`(var0: Long, var2: java.lang.String, var3: Function2, var4: Continuation, var5: Int, var6: Any): Any {
   if ((var5 and 2) != 0) {
      var2 = "Waktu habis";
   }

   return withLimit(var0, var2, var3, var4);
}
