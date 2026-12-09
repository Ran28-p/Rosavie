package com.auralys.desktop.island

import java.util.Locale
import kotlin.enums.EnumEntries
import kotlin.jvm.internal.SourceDebugExtension

public enum class IslandProgressStyle {
   TIPIS,
   TEBAL,
   TITIK   @JvmStatic
   public IslandProgressStyle.Companion Companion = new IslandProgressStyle.Companion(null);

   @JvmStatic
   fun getEntries(): EnumEntries<IslandProgressStyle> {
      return $ENTRIES;
   }

   @SourceDebugExtension(["SMAP\nIslandTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandTheme.kt\ncom/auralys/desktop/island/IslandProgressStyle$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n296#2,2:190\n*S KotlinDebug\n*F\n+ 1 IslandTheme.kt\ncom/auralys/desktop/island/IslandProgressStyle$Companion\n*L\n51#1:190,2\n*E\n"])
   public companion object {
      public fun parse(name: String?): IslandProgressStyle {
         val var4: java.util.Iterator = (IslandProgressStyle.getEntries() as java.lang.Iterable).iterator();

         var var8: Any;
         while (true) {
            if (!var4.hasNext()) {
               var8 = null;
               break;
            }

            var `element$iv`: Any;
            var var10: java.lang.String;
            label25: {
               `element$iv` = var4.next();
               var8 = (`element$iv` as IslandProgressStyle).name();
               if (name != null) {
                  var10 = StringsKt.trim(name).toString();
                  if (var10 != null) {
                     var10 = var10.toUpperCase(Locale.ROOT);
                     break label25;
                  }
               }

               var10 = null;
            }

            if (var8 == var10) {
               var8 = (IslandProgressStyle)`element$iv`;
               break;
            }
         }

         var8 = var8;
         if (var8 == null) {
            var8 = IslandProgressStyle.TIPIS;
         }

         return var8;
      }
   }
}
