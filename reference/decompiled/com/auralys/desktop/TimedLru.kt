package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.LinkedHashMap

@StabilityInferred(parameters = 0)
public class TimedLru<K, V>(maxEntries: Int, ttlMs: Long, clock: () -> Long = TimedLru::_init_$lambda$0) {
   private final val maxEntries: Int
   private final val ttlMs: Long
   private final val clock: () -> Long
   private final val map: <unrepresentable>

   init {
      this.maxEntries = maxEntries;
      this.ttlMs = ttlMs;
      this.clock = clock;
      this.map = new LinkedHashMap<K, TimedLru.Entry<V>>(this) {
         {
            super(16, 0.75F, true);
            this.this$0 = `$receiver`;
         }

         @Override
         protected boolean removeEldestEntry(java.util.Map.Entry<K, TimedLru.Entry<V>> eldest) {
            return this.size() > TimedLru.access$getMaxEntries$p(this.this$0);
         }
      };
   }

   @Synchronized
   public operator fun get(key: Any): Any? {
      val var10000: TimedLru.Entry = this.map.get(key) as TimedLru.Entry;
      if (var10000 == null) {
         return null;
      } else if ((this.clock.invoke() as java.lang.Number).longValue() - var10000.getAt() >= this.ttlMs) {
         this.map.remove(key);
         return null;
      } else {
         return (V)var10000.getValue();
      }
   }

   @Synchronized
   public operator fun set(key: Any, value: Any) {
      this.map.put(key, new TimedLru.Entry<>(value, (this.clock.invoke() as java.lang.Number).longValue()));
   }

   @Synchronized
   public fun size(): Int {
      return this.map.size();
   }

   @JvmStatic
   fun `_init_$lambda$0`(): Long {
      return System.currentTimeMillis();
   }

   private class Entry<V>(value: Any, at: Long) {
      public final val value: Any
      public final val at: Long

      init {
         this.value = (V)value;
         this.at = at;
      }
   }
}
