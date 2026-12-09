package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTrayIntegration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrayIntegration.kt\ncom/auralys/desktop/TrayMenuModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n1#2:394\n*E\n"])
public object TrayMenuModel {
   public final val idle: TrayState = new TrayState(false, false, null, null, false, false)

   public fun clip(text: String, max: Int): String {
      return if (text.length() <= max) text else "${StringsKt.trimEnd(StringsKt.take(text, max - 1)).toString()}…";
   }

   public fun items(s: TrayState): List<TrayItem> {
      var var10000: java.lang.String;
      label42: {
         if (s.getHasSong()) {
            var var3: java.lang.CharSequence = s.getTitle();
            if (var3 != null && !StringsKt.isBlank(var3)) {
               var3 = s.getArtist();
               var10000 = if (var3 == null || StringsKt.isBlank(var3)) this.clip(s.getTitle(), 48) else this.clip("${s.getTitle()} · ${s.getArtist()}", 48);
               break label42;
            }
         }

         var10000 = "Belum ada lagu";
      }

      val var7: java.util.List = CollectionsKt.createListBuilder();
      var7.add(new TrayItem(TrayCommand.PLAY_PAUSE, if (s.getPlaying()) "Jeda" else "Putar", s.getHasSong(), null, 8, null));
      var7.add(new TrayItem(TrayCommand.PREVIOUS, "Sebelumnya", s.getHasSong(), null, 8, null));
      var7.add(new TrayItem(TrayCommand.NEXT, "Berikutnya", s.getHasSong(), null, 8, null));
      var7.add(TrayItem.Companion.getSEPARATOR());
      var7.add(new TrayItem(null, var10000, false, null, 8, null));
      var7.add(TrayItem.Companion.getSEPARATOR());
      var7.add(new TrayItem(TrayCommand.OPEN, "Buka Auralys", false, null, 12, null));
      if (s.getIslandAvailable()) {
         var7.add(new TrayItem(TrayCommand.ISLAND, "Dynamic Island", false, s.getIslandOn(), 4, null));
      }

      var7.add(TrayItem.Companion.getSEPARATOR());
      var7.add(new TrayItem(TrayCommand.QUIT, "Keluar", false, null, 12, null));
      return CollectionsKt.build(var7);
   }

   public fun tooltip(s: TrayState): String {
      if (s.getHasSong()) {
         val var2: java.lang.CharSequence = s.getTitle();
         if (var2 != null && !StringsKt.isBlank(var2)) {
            var var13: TrayMenuModel = this;
            val var10001: java.lang.String = if (s.getPlaying()) "" else "dijeda · ";
            val var10002: java.lang.String = s.getTitle();
            var var10003: java.lang.String = s.getArtist();
            if (var10003 != null) {
               val var10: Boolean = !StringsKt.isBlank(var10003);
               var13 = this;
               var10003 = if (var10) var10003 else null;
               if ((if (var10) var10003 else null) != null) {
                  val var12: java.lang.String = " · $var10003";
                  var13 = this;
                  if (var12 != null) {
                     return this.clip("Auralys · $var10001$var10002$var12", 120);
                  }
               }
            }

            return var13.clip("Auralys · $var10001$var10002", 120);
         }
      }

      return "Auralys";
   }
}
