package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.Locale
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSkin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Skin.kt\ncom/auralys/desktop/Appearances\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n296#2,2:198\n2091#2,3:200\n*S KotlinDebug\n*F\n+ 1 Skin.kt\ncom/auralys/desktop/Appearances\n*L\n96#1:198,2\n104#1:200,3\n*E\n"])
public object Appearances {
   public fun parse(name: String?): Appearance {
      val var4: java.util.Iterator = (Appearance.getEntries() as java.lang.Iterable).iterator();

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
            var8 = (`element$iv` as Appearance).name();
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
            var8 = (Appearance)`element$iv`;
            break;
         }
      }

      var8 = var8;
      if (var8 == null) {
         var8 = Appearance.SYSTEM;
      }

      return var8;
   }

   public fun migrate(s: Settings): Settings {
      val mapped: java.lang.Iterable = Appearance.getEntries() as java.lang.Iterable;
      var var10000: Boolean;
      if (mapped is java.util.Collection && (mapped as java.util.Collection).isEmpty()) {
         var10000 = false;
      } else {
         val var4: java.util.Iterator = mapped.iterator();

         while (true) {
            if (!var4.hasNext()) {
               var10000 = false;
               break;
            }

            if ((var4.next() as Appearance).name() == s.getAppearance()) {
               var10000 = true;
               break;
            }
         }
      }

      if (var10000) {
         return s;
      } else {
         val var10: java.lang.String = StringsKt.trim(s.getSkin()).toString().toUpperCase(Locale.ROOT);
         return Settings.copy$default(
            s,
            null,
            (if (var10 == "PAPER") Appearance.LIGHT else (if (var10 == "GLASS") Appearance.DARK else Appearance.SYSTEM)).name(),
            0.0F,
            null,
            false,
            false,
            false,
            false,
            0.0F,
            null,
            0.0F,
            false,
            false,
            null,
            null,
            0,
            false,
            false,
            null,
            null,
            false,
            null,
            null,
            0,
            false,
            null,
            false,
            false,
            false,
            0,
            false,
            0,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            null,
            false,
            0,
            null,
            null,
            false,
            0,
            false,
            false,
            0,
            0,
            false,
            false,
            0,
            0,
            0,
            false,
            false,
            0,
            false,
            false,
            0,
            false,
            false,
            false,
            0,
            false,
            false,
            0,
            null,
            0,
            false,
            0,
            0,
            false,
            false,
            null,
            null,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            null,
            null,
            null,
            0,
            false,
            false,
            false,
            false,
            false,
            0,
            0,
            0,
            false,
            -3,
            -1,
            -1,
            1023,
            null
         );
      }
   }

   public fun initial(loaded: Settings?): Settings {
      return if (loaded != null)
         this.migrate(loaded)
         else
         new Settings(
            null,
            "SYSTEM",
            0.0F,
            null,
            false,
            false,
            false,
            false,
            0.0F,
            null,
            0.0F,
            false,
            false,
            null,
            null,
            0,
            false,
            false,
            null,
            null,
            false,
            null,
            null,
            0,
            false,
            null,
            false,
            false,
            false,
            0,
            false,
            0,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            null,
            false,
            0,
            null,
            null,
            false,
            0,
            false,
            false,
            0,
            0,
            false,
            false,
            0,
            0,
            0,
            false,
            false,
            0,
            false,
            false,
            0,
            false,
            false,
            false,
            0,
            false,
            false,
            0,
            null,
            0,
            false,
            0,
            0,
            false,
            false,
            null,
            null,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            0,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            null,
            null,
            null,
            0,
            false,
            false,
            false,
            false,
            false,
            0,
            0,
            0,
            false,
            -3,
            -1,
            -1,
            1023,
            null
         );
   }

   public fun legacySkin(dark: Boolean): String {
      return if (dark) "GLASS" else "PAPER";
   }

   public fun skinFor(appearance: Appearance, systemDark: Boolean): Skin {
      var var10000: Skin;
      switch (Appearances.WhenMappings.$EnumSwitchMapping$0[appearance.ordinal()]) {
         case 1:
            var10000 = SkinKt.getLightSkin();
            break;
         case 2:
            var10000 = SkinKt.getDarkSkin();
            break;
         case 3:
            var10000 = if (systemDark) SkinKt.getDarkSkin() else SkinKt.getLightSkin();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   public fun current(): Skin {
      return this.skinFor(this.parse(Store.INSTANCE.getSettings().getAppearance()), SystemTheme.INSTANCE.getDark());
   }
}
