package com.auralys.desktop

import java.util.Locale
import kotlin.enums.EnumEntries
import kotlin.jvm.internal.SourceDebugExtension

public enum class ShadeLevel {
   OFF,
   SOFT,
   STRONG   @JvmStatic
   public ShadeLevel.Companion Companion = new ShadeLevel.Companion(null);
   @JvmStatic
   private ShadeLevel DEFAULT = ShadeLevel.SOFT;

   @JvmStatic
   fun getEntries(): EnumEntries<ShadeLevel> {
      return $ENTRIES;
   }

   @SourceDebugExtension(["SMAP\nShade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shade.kt\ncom/auralys/desktop/ShadeLevel$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,363:1\n296#2,2:364\n*S KotlinDebug\n*F\n+ 1 Shade.kt\ncom/auralys/desktop/ShadeLevel$Companion\n*L\n51#1:364,2\n*E\n"])
   public companion object {
      public final val DEFAULT: ShadeLevel

      public fun parse(name: String?): ShadeLevel {
         val var4: java.util.Iterator = (ShadeLevel.getEntries() as java.lang.Iterable).iterator();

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
               var8 = (`element$iv` as ShadeLevel).name();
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
               var8 = (ShadeLevel)`element$iv`;
               break;
            }
         }

         var8 = var8;
         if (var8 == null) {
            var8 = this.getDEFAULT();
         }

         return var8;
      }
   }
}
