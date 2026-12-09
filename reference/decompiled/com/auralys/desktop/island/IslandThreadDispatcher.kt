package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineDispatcher

@StabilityInferred(parameters = 0)
public class IslandThreadDispatcher(wake: () -> Unit) : CoroutineDispatcher {
   private final val wake: () -> Unit
   private final val queue: ConcurrentLinkedQueue<Runnable>
   private final var closed: Boolean

   init {
      this.wake = wake;
      this.queue = new ConcurrentLinkedQueue<>();
   }

   public open fun dispatch(context: CoroutineContext, block: Runnable) {
      if (!this.closed) {
         this.queue.add(block);
         this.wake.invoke();
      }
   }

   public fun hasWork(): Boolean {
      return !this.queue.isEmpty();
   }

   public fun drain(): Boolean {
      var ran: Int;
      for (ran = 0; ran < 10000; ran++) {
         val var10000: Runnable = this.queue.poll();
         if (var10000 == null) {
            break;
         }

         var10000.run();
      }

      return ran > 0;
   }

   public fun close() {
      this.closed = true;
      this.queue.clear();
   }

   private companion object {
      public const val LIMIT: Int
   }
}
