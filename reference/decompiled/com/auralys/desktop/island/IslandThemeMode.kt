package com.auralys.desktop.island

import java.util.Locale
import kotlin.enums.EnumEntries
import kotlin.jvm.internal.SourceDebugExtension

public enum class IslandThemeMode {
   GELAP,
   TERANG,
   SISTEM,
   SAMPUL   @JvmStatic
   public IslandThemeMode.Companion Companion = new IslandThemeMode.Companion(null);

   @JvmStatic
   fun getEntries(): EnumEntries<IslandThemeMode> {
      return $ENTRIES;
   }

   @SourceDebugExtension(["SMAP\nIslandTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandTheme.kt\ncom/auralys/desktop/island/IslandThemeMode$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n296#2,2:190\n*S KotlinDebug\n*F\n+ 1 IslandTheme.kt\ncom/auralys/desktop/island/IslandThemeMode$Companion\n*L\n17#1:190,2\n*E\n"])
   public companion object {
      public fun parse(name: String?): IslandThemeMode {
         val var4: java.util.Iterator = (IslandThemeMode.getEntries() as java.lang.Iterable).iterator();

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
               var8 = (`element$iv` as IslandThemeMode).name();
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
               var8 = (IslandThemeMode)`element$iv`;
               break;
            }
         }

         var8 = var8;
         if (var8 == null) {
            var8 = IslandThemeMode.GELAP;
         }

         return var8;
      }
   }
}
