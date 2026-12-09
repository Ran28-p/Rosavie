
package com.auralys.desktop

import com.metrolist.innertube.YouTube.SearchFilter
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.LongRef

internal fun uiTestSearch(check: (String, Boolean, String) -> Unit) {
   val mixed: java.util.List = CollectionsKt.listOf(
      new YTItem[]{
         uiTestSearch$song$default("a", "Lampu Kota", 200, "MUSIC_VIDEO_TYPE_ATV", null, 16, null),
         uiTestSearch$song$default("b", "Lampu Kota (Official Video)", 210, "MUSIC_VIDEO_TYPE_OMV", null, 16, null),
         uiTestSearch$song$default("c", "Lampu Kota Live", 230, null, null, 24, null),
         new AlbumItem("B1", "P1", null, "Album Contoh", null, null, "", false, 164, null)
      }
   );
   val var18: java.util.List = SearchRanking.INSTANCE.musicOnly(mixed);
   var medley: java.lang.Iterable = var18;
   var cache: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10));

   for (Object item$iv$iv : medley) {
      cache.add((`item$iv$iv` as YTItem).getId());
   }

   check.invoke(
      "search: Lagu keeps no video rows (OMV dropped, ATV, untyped rows and albums kept)",
      cache as java.util.List == CollectionsKt.listOf(new java.lang.String[]{"a", "c", "B1"}),
      CollectionsKt.joinToString$default(var18, null, null, null, 0, null, SearchRankingKt::uiTestSearch$lambda$1, 31, null)
   );
   check.invoke(
      "search: the Video tab is not touched",
      SearchRanking.INSTANCE.forFilter-MldYha4(SearchFilter.Companion.getFILTER_VIDEO-QembvnQ(), "lampu kota", mixed).size() == 4
         && SearchRanking.INSTANCE.forFilter-MldYha4(SearchFilter.Companion.getFILTER_ALBUM-QembvnQ(), "x", mixed).size() == 4,
      ""
   );
   medley = SearchRanking.INSTANCE.forFilter-MldYha4(SearchFilter.Companion.getFILTER_SONG-QembvnQ(), "lampu kota", mixed);
   cache = new ArrayList(CollectionsKt.collectionSizeOrDefault(medley, 10));

   for (Object item$iv$iv : medley) {
      cache.add((var34 as YTItem).getId());
   }

   var var26: LongRef;
   var var42: Boolean;
   label80: {
      check.invoke("search: the Lagu filter drops video rows", cache as java.util.List == CollectionsKt.listOf(new java.lang.String[]{"a", "c", "B1"}), "");
      val var22: java.util.List = CollectionsKt.listOf(
         new SongItem[]{
            uiTestSearch$song$default("m", "Nonstop Hits 2026 Medley", 1500, "MUSIC_VIDEO_TYPE_ATV", null, 16, null),
            uiTestSearch$song$default("s", "Pelan Pelan", 215, "MUSIC_VIDEO_TYPE_ATV", null, 16, null),
            uiTestSearch$song$default("t", "Pelan Pelan (Live)", 250, "MUSIC_VIDEO_TYPE_ATV", null, 16, null)
         }
      );
      val var10002: SongItem = SearchRanking.INSTANCE.pickTopSong("pelan pelan", var22);
      check.invoke(
         "search: a medley does not lead when a proper song matches",
         (if (var10002 != null) var10002.getId() else null) == "s"
            && (CollectionsKt.first(SearchRanking.INSTANCE.forFilter-MldYha4(SearchFilter.Companion.getFILTER_SONG-QembvnQ(), "pelan pelan", var22)) as YTItem)
                  .getId()
               == "s",
         ""
      );
      val var39: SongItem = SearchRanking.INSTANCE.pickTopSong("pelan pelan medley", var22);
      check.invoke("search: a query that asks for a medley keeps the first song", (if (var39 != null) var39.getId() else null) == "m", "");
      check.invoke(
         "search: three titles in one is a medley",
         SearchRanking.INSTANCE.looksLikeMedley("A / B / C")
            && !SearchRanking.INSTANCE.looksLikeMedley("A / B")
            && SearchRanking.INSTANCE.looksLikeMedley("Gabungan Mashup 2026")
            && !SearchRanking.INSTANCE.looksLikeMedley("Lampu Kota"),
         ""
      );
      val var40: SongItem = SearchRanking.INSTANCE
         .pickTopSong(
            "pelan pelan",
            CollectionsKt.listOf(
               new SongItem[]{
                  uiTestSearch$song$default("f", "Pelan Pelan", 1200, "MUSIC_VIDEO_TYPE_ATV", null, 16, null),
                  uiTestSearch$song$default("g", "Pelan Pelan", 210, "MUSIC_VIDEO_TYPE_ATV", null, 16, null),
                  uiTestSearch$song$default("h", "Pelan Pelan", 220, "MUSIC_VIDEO_TYPE_ATV", null, 16, null)
               }
            )
         );
      check.invoke("search: a song far longer than the matching ones does not lead", (if (var40 != null) var40.getId() else null) == "g", "");
      var26 = new LongRef();
      var28 = new TimedLru(2, 300000L, SearchRankingKt::uiTestSearch$lambda$3);
      var28.set("a", 1);
      var26.element = 299999L;
      val var41: Int = var28.get("a") as Int;
      if (var41 != null) {
         if (var41 == 1) {
            var42 = true;
            break label80;
         }
      }

      var42 = false;
   }

   label70: {
      check.invoke("search cache: an answer is kept for 5 minutes (299,999 ms still there)", var42, "");
      var26.element = 300000L;
      check.invoke("search cache: gone at 300,000 ms", var28.get("a") == null && var28.size() == 0, "");
      var26.element = 0L;
      var28.set("a", 1);
      var28.set("b", 2);
      var28.set("c", 3);
      if (var28.get("a") == null) {
         val var43: Int = var28.get("b") as Int;
         if (var43 != null) {
            if (var43 == 2) {
               val var44: Int = var28.get("c") as Int;
               if (var44 != null) {
                  if (var44 == 3) {
                     var42 = true;
                     break label70;
                  }
               }
            }
         }
      }

      var42 = false;
   }

   check.invoke("search cache: the oldest goes when it is full", var42, "");
   check.invoke(
      "search cache: the same words in another case or with extra spaces are one search",
      SearchCache.INSTANCE.key("  Pelan   PELAN ", 0) == SearchCache.INSTANCE.key("pelan pelan", 0)
         && !(SearchCache.INSTANCE.key("x", 0) == SearchCache.INSTANCE.key("x", 1)),
      ""
   );
}

fun `uiTestSearch$song`(id: java.lang.String, title: java.lang.String, seconds: Int, type: java.lang.String, artist: java.lang.String): SongItem {
   return new SongItem(
      id,
      title,
      CollectionsKt.listOf(new Artist(artist, "UC$id")),
      null,
      seconds,
      type,
      null,
      null,
      "",
      false,
      null,
      null,
      null,
      null,
      null,
      false,
      null,
      130760,
      null
   );
}

@JvmSynthetic
fun `uiTestSearch$song$default`(var0: java.lang.String, var1: java.lang.String, var2: Int, var3: java.lang.String, var4: java.lang.String, var5: Int, var6: Any): SongItem {
   if ((var5 and 8) != 0) {
      var3 = null;
   }

   if ((var5 and 16) != 0) {
      var4 = "Kelana";
   }

   return uiTestSearch$song(var0, var1, var2, var3, var4);
}

fun `uiTestSearch$lambda$1`(it: YTItem): java.lang.CharSequence {
   return it.getId();
}

fun `uiTestSearch$lambda$3`(`$now`: LongRef): Long {
   return `$now`.element;
}
