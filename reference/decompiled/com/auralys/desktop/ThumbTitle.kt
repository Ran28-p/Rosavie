package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.SongItem
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTaskbarThumbs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbs.kt\ncom/auralys/desktop/ThumbTitle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,516:1\n1#2:517\n994#3:518\n1069#3,3:519\n*S KotlinDebug\n*F\n+ 1 TaskbarThumbs.kt\ncom/auralys/desktop/ThumbTitle\n*L\n119#1:518\n119#1:519,3\n*E\n"])
public object ThumbTitle {
   public const val APP: String = "Auralys"

   public fun format(title: String?, artist: String?, playing: Boolean): String {
      label48:
      if (playing && title != null && !StringsKt.isBlank(title) && !Store.INSTANCE.getSettings().getHideTitle()) {
         val var8: java.lang.String = this.clean(title);
         var var10000: java.lang.String = if (artist != null) INSTANCE.clean(artist) else null;
         if (var10000 == null) {
            var10000 = "";
         }

         return if (var8.length() == 0) "Auralys" else TrayMenuModel.INSTANCE.clip(if (var10000.length() == 0) var8 else "$var8 - $var10000", 80);
      } else {
         return "Auralys";
      }
   }

   private fun clean(s: String): String {
      val `$this$mapTo$iv$iv`: java.lang.CharSequence = s;
      val `destination$iv$iv`: java.util.Collection = new ArrayList(s.length());

      for (int var7 = 0; var7 < $this$mapTo$iv$iv.length(); var7++) {
         val `item$iv$iv`: Char = `$this$mapTo$iv$iv`.charAt(var7);
         `destination$iv$iv`.add(if (`item$iv$iv` < ' ') ' ' else `item$iv$iv`);
      }

      return new Regex(" {2,}")
         .replace(
            StringsKt.trim(CollectionsKt.joinToString$default(`destination$iv$iv` as java.util.List, "", null, null, 0, null, null, 62, null)).toString(), " "
         );
   }

   public fun of(player: PlayerController): String {
      var var10000: ThumbTitle = this;
      val var10001: SongItem = player.getCurrent();
      val var7: java.lang.String = if (var10001 != null) var10001.getTitle() else null;
      val var10002: SongItem = player.getCurrent();
      val var8: java.lang.String;
      if (var10002 != null) {
         val var6: java.lang.String = ComponentsKt.artistsOf(var10002);
         var10000 = this;
         var8 = var6;
      } else {
         var8 = null;
      }

      return var10000.format(var7, var8, player.getPlaying());
   }
}
