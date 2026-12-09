package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.pages.HomePage
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nPrefetch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Prefetch.kt\ncom/auralys/desktop/Prefetch\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"])
public object Prefetch {
   private final val scope: CoroutineScope =
      CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO() as CoroutineContext))
      private final var home: Deferred<Result<HomePage>>?

   public fun start() {
      home = BuildersKt.async$default(scope, null, null, (new Function2<CoroutineScope, Continuation<? super Result<? extends HomePage>>, Object>(null) {
         int label;

         {
            super(2, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var3: Backend = Backend.INSTANCE;
                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  if (var3.await(var10001) === var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               case 2:
                  ResultKt.throwOnFailure(`$result`);
                  return Result.box-impl((`$result` as Result).unbox-impl());
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var var4: YouTube = YouTube.INSTANCE;
            val var10003: Continuation = this as Continuation;
            this.label = 2;
            var4 = (YouTube)YouTube.home-0E7RQCE$default(var4, null, null, var10003, 3, null);
            return if (var4 === var2) var2 else Result.box-impl(var4);
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Result<HomePage>> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
      BuildersKt.launch$default(scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         {
            super(2, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);
                  val var10000: Backend = Backend.INSTANCE;
                  val var10001: Continuation = this as Continuation;
                  this.label = 1;
                  if (var10000.await(var10001) === var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure(`$result`);
                  break;
               case 2:
                  ResultKt.throwOnFailure(`$result`);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            val var3: StreamResolver = StreamResolver.INSTANCE;
            val var4: Continuation = this as Continuation;
            this.label = 2;
            return if (var3.prewarm(var4) === var2) var2 else Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (new <anonymous constructor>(`$completion`)) as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
      BuildersKt.launch$default(scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         {
            super(2, `$completion`);
         }

         public final Object invokeSuspend(Object $result) {
            val `$this$launch`: CoroutineScope = this.L$0 as CoroutineScope;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure(`$result`);

                  try {
                     Store.INSTANCE.checkDownloadFiles();
                     val var7: Any = Result.constructor-impl(Unit.INSTANCE);
                  } catch (var6: java.lang.Throwable) {
                     val `$this$invokeSuspend_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var6));
                  }

                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            val var3: Function2 = new <anonymous constructor>(`$completion`);
            var3.L$0 = value;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }
      }) as Function2, 3, null);
   }

   public suspend fun takeHome(): Result<HomePage> {
      var `$continuation`: Continuation;
      label47: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label47;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            Object L$0;
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               val var10000: Any = this.this$0.takeHome-IoAF18A(this as Continuation<? super Result<HomePage>>);
               return if (var10000 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) var10000 else Result.box-impl(var10000);
            }
         };
      }

      var var8: Any;
      var var9: Deferred;
      label50: {
         val `$result`: Any = `$continuation`.result;
         var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var10: Any;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               var9 = home;
               home = null;
               if (var9 == null) {
                  break label50;
               }

               `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(var9);
               `$continuation`.label = 1;
               var10 = var9.await(`$continuation`);
               if (var10 === var8) {
                  return var8;
               }
               break;
            case 1:
               var9 = `$continuation`.L$0 as Deferred;
               ResultKt.throwOnFailure(`$result`);
               var10 = `$result`;
               break;
            case 2:
               var9 = `$continuation`.L$0 as Deferred;
               ResultKt.throwOnFailure(`$result`);
               return (`$result` as Result).unbox-impl();
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         val var3: Result = Result.box-impl((var10 as Result).unbox-impl());
         var10 = if (Result.isSuccess-impl(var3.unbox-impl())) var3 else null;
         if (var10 != null) {
            return var10.unbox-impl();
         }
      }

      var var12: YouTube = YouTube.INSTANCE;
      `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(var9);
      `$continuation`.label = 2;
      var12 = (YouTube)YouTube.home-0E7RQCE$default(var12, null, null, `$continuation`, 3, null);
      return if (var12 === var8) var8 else var12;
   }
}
