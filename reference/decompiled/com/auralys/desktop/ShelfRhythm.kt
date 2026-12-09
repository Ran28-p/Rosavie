package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.ArrayList
import java.util.LinkedHashMap
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nShelves.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shelves.kt\ncom/auralys/desktop/ShelfRhythm\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,562:1\n460#2,7:563\n296#3,2:570\n296#3,2:572\n*S KotlinDebug\n*F\n+ 1 Shelves.kt\ncom/auralys/desktop/ShelfRhythm\n*L\n199#1:563,7\n200#1:570,2\n204#1:572,2\n*E\n"])
public object ShelfRhythm {
   private final val pages: <unrepresentable> = new LinkedHashMap<java.lang.String, java.util.List<ShelfRhythm.Entry>>() {
      {
         super(16, 0.75F, true);
      }

      @Override
      protected boolean removeEldestEntry(java.util.Map.Entry<java.lang.String, java.util.List<ShelfRhythm.Entry>> eldest) {
         return this.size() > 12;
      }
   }

   @Synchronized
   public fun layoutFor(page: String, title: String, p: ShelfProfile, level: Int, style: String, slot: Int? = null): ShelfLayout {
      val existing: java.util.Map = pages;
      var previous: Any = pages.get(page);
      var var10000: Any;
      if (previous == null) {
         val var25: Any = new ArrayList();
         existing.put(page, var25);
         var10000 = (Integer)var25;
      } else {
         var10000 = (Integer)previous;
      }

      val entries: java.util.List = var10000 as java.util.List;
      previous = (var10000 as java.util.List).iterator();

      while (true) {
         if (previous.hasNext()) {
            val var26: Any = previous.next();
            if (!((var26 as ShelfRhythm.Entry).getTitle() == title)) {
               continue;
            }

            var10000 = var26;
            break;
         }

         var10000 = null;
         break;
      }

      val var19: ShelfRhythm.Entry = var10000 as ShelfRhythm.Entry;
      val var31: Int;
      if (slot != null) {
         var31 = slot;
      } else {
         var10000 = if (var19 != null) var19.getSlot() else null;
         var31 = var10000 ?: entries.size();
      }

      val var20: Int = var31;
      val var22: Triple = new Triple(p, level, style);
      if (var19 != null && var19.getSig() == var22) {
         return var19.getLayout();
      } else {
         val var15: java.util.Iterator = entries.iterator();

         while (true) {
            if (var15.hasNext()) {
               val `element$iv`: Any = var15.next();
               if ((`element$iv` as ShelfRhythm.Entry).getSlot() != var20 - 1) {
                  continue;
               }

               var33 = `element$iv`;
               break;
            }

            var33 = null;
            break;
         }

         val var27: ShelfLayout = ShelfPlan.INSTANCE
            .choose(p, var20, if (var33 as ShelfRhythm.Entry != null) (var33 as ShelfRhythm.Entry).getLayout() else null, level, style);
         if (var19 != null) {
            var19.setSig(var22);
            var19.setLayout(var27);
         } else {
            entries.add(new ShelfRhythm.Entry(title, var20, var22, var27));
         }

         return var27;
      }
   }

   @Synchronized
   public fun reset() {
      pages.clear();
   }

   private class Entry(title: String, slot: Int, sig: Any, layout: ShelfLayout) {
      public final val title: String
      public final val slot: Int

      public final var sig: Any
         internal set

      public final var layout: ShelfLayout
         internal set

      init {
         this.title = title;
         this.slot = slot;
         this.sig = sig;
         this.layout = layout;
      }
   }
}
