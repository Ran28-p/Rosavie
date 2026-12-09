package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSystemHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SystemHost.kt\ncom/auralys/desktop/StoreIslandToggle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"])
public object StoreIslandToggle : IslandToggle {
   public open val available: Boolean
      public open get() {
         return true;
      }


   public open var enabled: Boolean
      public open get() {
         val it: Settings = Store.INSTANCE.getSettings();
         return it.getIsland() == 1 || it.getIsland() != 0 && it.getPerf() < 2;
      }

      public open set(v) {
         Store.INSTANCE.update(StoreIslandToggle::_set_enabled_$lambda$0);
      }


   @JvmStatic
   fun `_set_enabled_$lambda$0`(`$v`: Boolean, it: Settings): Settings {
      return Settings.copy$default(
         it,
         null,
         null,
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
         if (`$v`) 1 else 0,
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
         -1,
         -1,
         -17,
         1023,
         null
      );
   }
}
