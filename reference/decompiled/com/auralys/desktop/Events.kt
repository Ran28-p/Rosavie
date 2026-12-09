package com.auralys.desktop

import com.auralys.desktop.Engine.Callbacks
import java.util.ArrayList
import java.util.Collections
import java.util.concurrent.CountDownLatch
import java.util.concurrent.atomic.AtomicInteger
import kotlin.jvm.functions.Function0

private class Events {
   public final val log: MutableList<String> = Collections.synchronizedList(new ArrayList())
   public final val ended: CountDownLatch = new CountDownLatch(1)
   public final val starts: AtomicInteger = new AtomicInteger()
   public final val ends: AtomicInteger = new AtomicInteger()
   public final val errors: AtomicInteger = new AtomicInteger()

   public final var lastTime: Long = -1L
      internal set

   public final var firstTime: Long = -1L
      internal set

   public fun callbacks(tag: String, onStartHook: () -> Unit = Events::callbacks$lambda$0): Callbacks {
      return new Engine.Callbacks(
         Events::callbacks$lambda$1,
         Events::callbacks$lambda$2,
         Events::callbacks$lambda$3,
         Events::callbacks$lambda$4,
         Events::callbacks$lambda$5,
         Events::callbacks$lambda$6
      );
   }

   @JvmStatic
   fun `callbacks$lambda$1`(`this$0`: Events, `$tag`: java.lang.String, it: Long): Unit {
      `this$0`.log.add("$`$tag`:ready");
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `callbacks$lambda$2`(`this$0`: Events, `$tag`: java.lang.String, ms: Long): Unit {
      if (`this$0`.firstTime < 0L) {
         `this$0`.firstTime = ms;
      }

      `this$0`.lastTime = ms;
      `this$0`.log.add("$`$tag`:time");
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `callbacks$lambda$3`(it: Boolean): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `callbacks$lambda$4`(`this$0`: Events, `$tag`: java.lang.String): Unit {
      `this$0`.log.add("$`$tag`:end");
      `this$0`.ends.incrementAndGet();
      `this$0`.ended.countDown();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `callbacks$lambda$5`(`this$0`: Events, `$tag`: java.lang.String, it: java.lang.String): Unit {
      `this$0`.log.add("$`$tag`:error $it");
      `this$0`.errors.incrementAndGet();
      `this$0`.ended.countDown();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `callbacks$lambda$6`(`this$0`: Events, `$tag`: java.lang.String, `$onStartHook`: Function0, ms: Long): Unit {
      `this$0`.log.add("$`$tag`:start $ms");
      `this$0`.starts.incrementAndGet();
      `$onStartHook`.invoke();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `callbacks$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }
}
