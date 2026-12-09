package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.runtime.snapshots.SnapshotStateList
import java.util.ArrayList
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.TimeUnit
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overlay.kt\ncom/auralys/desktop/Toasts\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,248:1\n2199#2,2:249\n1#3:251\n*S KotlinDebug\n*F\n+ 1 Overlay.kt\ncom/auralys/desktop/Toasts\n*L\n74#1:249,2\n*E\n"])
public object Toasts {
   public final val items: SnapshotStateList<com.auralys.desktop.Toasts.Toast> = SnapshotStateKt.mutableStateListOf()
   private final var counter: Long

   public final var listener: ((String, Boolean) -> Unit)?
      internal set

   private final val waiting: ArrayList<Pair<String, Boolean>> = new ArrayList()
   private final var windowUp: Boolean
   private final val timer: ScheduledExecutorService = Executors.newSingleThreadScheduledExecutor(Toasts::timer$lambda$0)

   @Synchronized
   public fun windowReady() {
      windowUp = true;
      val early: java.util.List = CollectionsKt.toList(waiting);
      waiting.clear();

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         show$default(
            INSTANCE, (`element$iv` as Pair).component1() as java.lang.String, (`element$iv` as Pair).component2() as java.lang.Boolean, null, null, 12, null
         );
      }
   }

   @Synchronized
   public fun show(text: String, error: Boolean = false, actionLabel: String? = null, action: (() -> Unit)? = null) {
      if (!windowUp) {
         waiting.add(TuplesKt.to(text, error));
      } else {
         val toast: Toasts.Toast = new Toasts.Toast((long)(counter++), text, error, actionLabel, action);
         items.add(toast);

         while (items.size() > 3) {
            items.remove(0);
         }

         timer.schedule(
            Toasts::show$lambda$0,
            RangesKt.coerceAtMost(3200L + (long)RangesKt.coerceAtLeast(text.length() - 40, 0) * 55L + (if (action != null) 3500L else 0L), 9000L),
            TimeUnit.MILLISECONDS
         );
         val var8: Toasts = this;

         try {
            var var13: Toasts = var8;
            val var10000: Unit;
            if (listener != null) {
               listener.invoke(text, error);
               var10000 = Unit.INSTANCE;
            } else {
               var10000 = null;
            }

            var13 = (Toasts)Result.constructor-impl(var10000);
         } catch (var11: java.lang.Throwable) {
            val `$this$show_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var11));
         }
      }
   }

   @JvmStatic
   fun `timer$lambda$0`(r: Runnable): Thread {
      val var1: Thread = new Thread(r, "auralys-toast");
      var1.setDaemon(true);
      return var1;
   }

   @JvmStatic
   fun `show$lambda$0`(`$toast`: Toasts.Toast) {
      items.remove(`$toast`);
   }

   @StabilityInferred(parameters = 1)
   public class Toast(id: Long, text: String, error: Boolean, actionLabel: String? = null, action: (() -> Unit)? = null) {
      public final val id: Long
      public final val text: String
      public final val error: Boolean
      public final val actionLabel: String?
      public final val action: (() -> Unit)?

      init {
         this.id = id;
         this.text = text;
         this.error = error;
         this.actionLabel = actionLabel;
         this.action = action;
      }
   }
}
