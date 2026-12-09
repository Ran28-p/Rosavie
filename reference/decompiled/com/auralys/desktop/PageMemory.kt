package com.auralys.desktop

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.internal.StabilityInferred
import java.util.HashMap
import java.util.LinkedHashMap
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nScreens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Screens.kt\ncom/auralys/desktop/PageMemory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,573:1\n1#2:574\n460#3,7:575\n*S KotlinDebug\n*F\n+ 1 Screens.kt\ncom/auralys/desktop/PageMemory\n*L\n104#1:575,7\n*E\n"])
public object PageMemory {
   private final val pages: <unrepresentable> = new LinkedHashMap<Object, PageMemory.Entry>() {
      {
         super(16, 0.75F, true);
      }

      @Override
      protected boolean removeEldestEntry(java.util.Map.Entry<Object, PageMemory.Entry> eldest) {
         return this.size() > 24;
      }
   }

   private final val scrolls: HashMap<Any, LazyListState> = new HashMap()
   private const val FRESH_MS: Long = 300000L

   @Synchronized
   public fun get(key: Any?): Any? {
      var var8: Any;
      if (key != null) {
         var8 = pages.get(key);
         if (var8 != null) {
            var8 = if (System.currentTimeMillis() - var8.getAt() < 300000L) var8 else null;
            if (var8 != null) {
               return var8.getData();
            }
         }

         var8 = null;
      } else {
         var8 = null;
      }

      return var8;
   }

   @Synchronized
   public fun put(key: Any?, data: Any) {
      if (key != null) {
         pages.put(key, new PageMemory.Entry(data, System.currentTimeMillis()));
      }
   }

   @Synchronized
   public fun scroll(key: Any): LazyListState {
      if (scrolls.size() > 40) {
         scrolls.clear();
      }

      val `$this$getOrPut$iv`: java.util.Map = scrolls;
      val `value$iv`: Any = scrolls.get(key);
      val var10000: Any;
      if (`value$iv` == null) {
         val var7: Any = new LazyListState(0, 0, 3, null);
         `$this$getOrPut$iv`.put(key, var7);
         var10000 = var7;
      } else {
         var10000 = `value$iv`;
      }

      return var10000 as LazyListState;
   }

   @Synchronized
   public fun clear() {
      pages.clear();
      scrolls.clear();
      HomeMemory.INSTANCE.clear();
   }

   private class Entry(data: Any, at: Long) {
      public final val data: Any
      public final val at: Long

      init {
         this.data = data;
         this.at = at;
      }
   }
}
