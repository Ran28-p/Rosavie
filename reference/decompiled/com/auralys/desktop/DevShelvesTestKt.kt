
package com.auralys.desktop

import androidx.compose.foundation.BackgroundKt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraintsKt
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.ColumnKt
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ColumnScopeInstance
import androidx.compose.foundation.layout.SizeKt
import androidx.compose.runtime.Applier
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.ComposablesKt
import androidx.compose.runtime.Composer
import androidx.compose.runtime.ComposerKt
import androidx.compose.runtime.CompositionLocalKt
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.ProvidedValue
import androidx.compose.runtime.RecomposeScopeImplKt
import androidx.compose.runtime.ScopeUpdateScope
import androidx.compose.runtime.internal.ComposableLambdaKt
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Alignment
import androidx.compose.ui.ComposedModifierKt
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.MeasurePolicy
import androidx.compose.ui.node.ComposeUiNode
import androidx.compose.ui.unit.Dp
import com.metrolist.innertube.models.Album
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.ArtistItem
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import java.util.ArrayList
import java.util.HashSet
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef

public fun shelvesTest() {
   System.out.println("=== SHELVES TEST: layouts by content, one size class per row (no window, no data folder) ===");
   val pass: IntRef = new IntRef();
   val fail: IntRef = new IntRef();
   val songs12: ShelfProfile = shelvesTest$profile$default(12, 0, 0, 0, 0, 0, 62, null);
   val albums10: ShelfProfile = shelvesTest$profile$default(0, 0, 10, 0, 0, 0, 59, null);
   val artists8: ShelfProfile = shelvesTest$profile$default(0, 0, 0, 0, 8, 0, 47, null);
   val videos6: ShelfProfile = shelvesTest$profile$default(6, 6, 0, 0, 0, 0, 60, null);
   val playlists8: ShelfProfile = shelvesTest$profile$default(0, 0, 0, 8, 0, 0, 55, null);
   val mixedSongsAlbums: ShelfProfile = shelvesTest$profile$default(5, 0, 5, 0, 0, 0, 58, null);
   val songsAndArtists: ShelfProfile = shelvesTest$profile$default(6, 0, 0, 0, 3, 0, 46, null);
   val fewSongs: ShelfProfile = shelvesTest$profile$default(5, 0, 0, 0, 0, 0, 62, null);
   shelvesTest$check(
      pass,
      fail,
      "a shelf of 12 songs fits list, big, tile and small",
      ShelfPlan.INSTANCE.eligible(songs12, 0) == SetsKt.setOf(new ShelfLayout[]{ShelfLayout.LIST, ShelfLayout.BIG, ShelfLayout.TILE, ShelfLayout.SMALL}),
      java.lang.String.valueOf(ShelfPlan.INSTANCE.eligible(songs12, 0))
   );
   shelvesTest$check$default(pass, fail, "5 songs are too few for a list", !ShelfPlan.INSTANCE.eligible(fewSongs, 0).contains(ShelfLayout.LIST), null, 16, null);
   shelvesTest$check$default(pass, fail, "albums never get a list", !ShelfPlan.INSTANCE.eligible(albums10, 0).contains(ShelfLayout.LIST), null, 16, null);
   shelvesTest$check$default(
      pass,
      fail,
      "a shelf with artists is small only (artists stay round and small)",
      ShelfPlan.INSTANCE.eligible(artists8, 0) == SetsKt.setOf(ShelfLayout.SMALL)
         && ShelfPlan.INSTANCE.eligible(songsAndArtists, 0) == SetsKt.setOf(ShelfLayout.SMALL),
      null,
      16,
      null
   );
   shelvesTest$check$default(pass, fail, "a shelf of videos fits wide", ShelfPlan.INSTANCE.eligible(videos6, 0).contains(ShelfLayout.WIDE), null, 16, null);
   shelvesTest$check(
      pass,
      fail,
      "a shelf of playlists fits tile and big, never wide (a square cover cut to 16:9 is a flat strip)",
      ShelfPlan.INSTANCE.eligible(playlists8, 0) == SetsKt.setOf(new ShelfLayout[]{ShelfLayout.BIG, ShelfLayout.TILE, ShelfLayout.SMALL}),
      java.lang.String.valueOf(ShelfPlan.INSTANCE.eligible(playlists8, 0))
   );
   shelvesTest$check$default(
      pass, fail, "albums never get wide cards either", !ShelfPlan.INSTANCE.eligible(albums10, 0).contains(ShelfLayout.WIDE), null, 16, null
   );
   shelvesTest$check$default(
      pass,
      fail,
      "3 items are too few for tiles, 4 are enough",
      !ShelfPlan.INSTANCE.eligible(shelvesTest$profile$default(0, 0, 0, 3, 0, 0, 55, null), 0).contains(ShelfLayout.TILE)
         && ShelfPlan.INSTANCE.eligible(shelvesTest$profile$default(0, 0, 0, 4, 0, 0, 55, null), 0).contains(ShelfLayout.TILE),
      null,
      16,
      null
   );
   shelvesTest$check(
      pass,
      fail,
      "songs mixed with albums: no list (it would drop the albums), no wide",
      ShelfPlan.INSTANCE.eligible(mixedSongsAlbums, 0) == SetsKt.setOf(new ShelfLayout[]{ShelfLayout.BIG, ShelfLayout.TILE, ShelfLayout.SMALL}),
      java.lang.String.valueOf(ShelfPlan.INSTANCE.eligible(mixedSongsAlbums, 0))
   );
   shelvesTest$check$default(
      pass,
      fail,
      "an empty shelf is small",
      ShelfPlan.INSTANCE.eligible(shelvesTest$profile$default(0, 0, 0, 0, 0, 0, 63, null), 0) == SetsKt.setOf(ShelfLayout.SMALL),
      null,
      16,
      null
   );
   var var44: java.lang.Iterable = CollectionsKt.listOf(new ShelfProfile[]{songs12, albums10, videos6, playlists8});
   var var10000: Boolean;
   if (var44 is java.util.Collection && (var44 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val profiles: java.util.Iterator = var44.iterator();

      while (true) {
         if (!profiles.hasNext()) {
            var10000 = true;
            break;
         }

         if (!(ShelfPlan.INSTANCE.eligible(profiles.next() as ShelfProfile, 2) == SetsKt.setOf(ShelfLayout.SMALL))) {
            var10000 = false;
            break;
         }
      }
   }

   shelvesTest$check$default(pass, fail, "performance level 2 always the old small cards", var10000, null, 16, null);
   shelvesTest$check$default(
      pass,
      fail,
      "slot 0 of a song shelf is big (the first section is big)",
      ShelfPlan.INSTANCE.choose(songs12, 0, null, 0, "VARIASI") === ShelfLayout.BIG,
      null,
      16,
      null
   );
   shelvesTest$check$default(
      pass, fail, "slot 1 of a song shelf is a list", ShelfPlan.INSTANCE.choose(songs12, 1, ShelfLayout.BIG, 0, "VARIASI") === ShelfLayout.LIST, null, 16, null
   );
   shelvesTest$check$default(
      pass,
      fail,
      "slot 2 of a playlist shelf is tiles",
      ShelfPlan.INSTANCE.choose(playlists8, 2, ShelfLayout.LIST, 0, "VARIASI") === ShelfLayout.TILE,
      null,
      16,
      null
   );
   shelvesTest$check$default(
      pass,
      fail,
      "slot 2 of a shelf of videos is wide (a tile slot becomes wide for real videos)",
      ShelfPlan.INSTANCE.choose(videos6, 2, ShelfLayout.LIST, 0, "VARIASI") === ShelfLayout.WIDE,
      null,
      16,
      null
   );
   var44 = (new IntRange(0, 19)) as java.lang.Iterable;
   if (var44 is java.util.Collection && (var44 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label550: {
         val var55: java.util.Iterator = var44.iterator();

         while (var55.hasNext()) {
            if (ShelfPlan.INSTANCE.choose(playlists8, (var55 as IntIterator).nextInt(), null, 0, "VARIASI") === ShelfLayout.WIDE) {
               var10000 = false;
               break label550;
            }
         }

         var10000 = true;
      }
   }

   shelvesTest$check$default(pass, fail, "a playlist shelf is never wide, at any slot", var10000, null, 16, null);
   shelvesTest$check(
      pass,
      fail,
      "slot 1 of an album shelf cannot be a list: big, or tiles after a big one",
      ShelfPlan.INSTANCE.choose(albums10, 1, null, 0, "VARIASI") === ShelfLayout.BIG
         && ShelfPlan.INSTANCE.choose(albums10, 1, ShelfLayout.BIG, 0, "VARIASI") === ShelfLayout.TILE,
      java.lang.String.valueOf(ShelfPlan.INSTANCE.choose(albums10, 1, ShelfLayout.BIG, 0, "VARIASI"))
   );
   shelvesTest$check$default(
      pass,
      fail,
      "the same big layout twice in a row is avoided when another fits",
      ShelfPlan.INSTANCE.choose(playlists8, 0, ShelfLayout.BIG, 0, "VARIASI") != ShelfLayout.BIG,
      null,
      16,
      null
   );
   var44 = CollectionsKt.listOf(new ShelfProfile[]{songs12, albums10, videos6, playlists8, artists8});
   if (var44 is java.util.Collection && (var44 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var56: java.util.Iterator = var44.iterator();

      while (true) {
         if (!var56.hasNext()) {
            var10000 = true;
            break;
         }

         val var65: ShelfProfile = var56.next() as ShelfProfile;
         val other: java.lang.Iterable = (new IntRange(0, 9)) as java.lang.Iterable;
         if (other is java.util.Collection && (other as java.util.Collection).isEmpty()) {
            var10000 = true;
         } else {
            label552: {
               val capped: java.util.Iterator = other.iterator();

               while (capped.hasNext()) {
                  if (ShelfPlan.INSTANCE.choose(var65, (capped as IntIterator).nextInt(), null, 0, "SERAGAM") != ShelfLayout.SMALL) {
                     var10000 = false;
                     break label552;
                  }
               }

               var10000 = true;
            }
         }

         if (!var10000) {
            var10000 = false;
            break;
         }
      }
   }

   shelvesTest$check$default(pass, fail, "Seragam = small everywhere", var10000, null, 16, null);
   var44 = CollectionsKt.listOf(new ShelfProfile[]{songs12, albums10, videos6});
   if (var44 is java.util.Collection && (var44 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var57: java.util.Iterator = var44.iterator();

      while (true) {
         if (!var57.hasNext()) {
            var10000 = true;
            break;
         }

         val px: ShelfProfile = var57.next() as ShelfProfile;
         val `$this$all$ivx`: java.lang.Iterable = (new IntRange(0, 9)) as java.lang.Iterable;
         if (`$this$all$ivx` is java.util.Collection && (`$this$all$ivx` as java.util.Collection).isEmpty()) {
            var10000 = true;
         } else {
            label554: {
               val var88: java.util.Iterator = `$this$all$ivx`.iterator();

               while (var88.hasNext()) {
                  if (ShelfPlan.INSTANCE.choose(px, (var88 as IntIterator).nextInt(), null, 2, "VARIASI") != ShelfLayout.SMALL) {
                     var10000 = false;
                     break label554;
                  }
               }

               var10000 = true;
            }
         }

         if (!var10000) {
            var10000 = false;
            break;
         }
      }
   }

   shelvesTest$check$default(pass, fail, "level 2 = small everywhere", var10000, null, 16, null);
   var var50: Boolean = true;
   var var54: Int = 0;

   for (ShelfProfile pxx : CollectionsKt.listOf(
      new ShelfProfile[]{
         songs12,
         albums10,
         artists8,
         videos6,
         playlists8,
         mixedSongsAlbums,
         songsAndArtists,
         fewSongs,
         shelvesTest$profile$default(3, 0, 0, 0, 0, 2, 30, null),
         shelvesTest$profile$default(0, 0, 4, 4, 0, 0, 51, null),
         shelvesTest$profile$default(0, 0, 0, 0, 0, 0, 63, null)
      }
   )) {
      for (int slot = 0; slot < 20; slot++) {
         for (int level = 0; level < 3; level++) {
            for (ShelfLayout previous : CollectionsKt.plus(CollectionsKt.listOf(null), (java.lang.Iterable)ShelfLayout.getEntries())) {
               val var95: ShelfLayout = ShelfPlan.INSTANCE.choose(pxx, var73, var89, var78, "VARIASI");
               var54++;
               if (!ShelfPlan.INSTANCE.eligible(pxx, var78).contains(var95)) {
                  var50 = false;
               }
            }
         }
      }
   }

   shelvesTest$check$default(pass, fail, "every choice fits the whole shelf (no item left out, no mixed sizes), $var54 cases", var50, null, 16, null);
   ShelfRhythm.INSTANCE.reset();
   val var64: java.util.List = CollectionsKt.listOf(
      new ShelfProfile[]{songs12, songs12, albums10, playlists8, songs12, videos6, albums10, songs12, playlists8, songs12}
   );
   var var74: java.lang.Iterable = var64;
   val var90: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var64, 10));
   var listFull: Int = 0;

   for (Object item$iv$iv : $this$mapIndexed$iv) {
      val var23: Int = listFull++;
      if (var23 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      var90.add(ShelfRhythm.layoutFor$default(ShelfRhythm.INSTANCE, "home", "section $var23", tiny as ShelfProfile, 0, "VARIASI", null, 32, null));
   }

   val var69: java.util.List = var90 as java.util.List;
   shelvesTest$check(
      pass,
      fail,
      "a home page gets a varied rhythm",
      CollectionsKt.toSet(var90 as java.util.List).size() >= 3,
      java.lang.String.valueOf(var90 as java.util.List)
   );
   var74 = RangesKt.until(1, var69.size()) as java.lang.Iterable;
   if (var74 is java.util.Collection && (var74 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var85: java.util.Iterator = var74.iterator();

      while (true) {
         if (!var85.hasNext()) {
            var10000 = true;
            break;
         }

         val var91: Int = (var85 as IntIterator).nextInt();
         if (var69.get(var91) != ShelfLayout.SMALL && var69.get(var91) === var69.get(var91 - 1)) {
            var10000 = false;
            break;
         }
      }
   }

   shelvesTest$check(pass, fail, "no two neighbouring sections share the same non-small layout", var10000, java.lang.String.valueOf(var69));
   val `$this$mapIndexed$ivx`: java.lang.Iterable = var64;
   val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var64, 10));
   var `index$iv$ivx`: Int = 0;

   for (Object item$iv$iv : $this$mapIndexed$ivx) {
      val var112: Int = `index$iv$ivx`++;
      if (var112 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      `destination$iv$ivx`.add(
         ShelfRhythm.layoutFor$default(ShelfRhythm.INSTANCE, "home", "section $var112", var110 as ShelfProfile, 0, "VARIASI", null, 32, null)
      );
   }

   shelvesTest$check$default(
      pass, fail, "the layouts stay put when the page recomposes or is visited again", `destination$iv$ivx` as java.util.List == var69, null, 16, null
   );
   shelvesTest$check$default(
      pass,
      fail,
      "another page starts its own rhythm (slot 0 = big)",
      ShelfRhythm.layoutFor$default(ShelfRhythm.INSTANCE, "explore", "section 0", songs12, 0, "VARIASI", null, 32, null) === ShelfLayout.BIG,
      null,
      16,
      null
   );
   shelvesTest$check$default(
      pass,
      fail,
      "changing the setting re-chooses (Seragam = small)",
      ShelfRhythm.layoutFor$default(ShelfRhythm.INSTANCE, "home", "section 0", songs12, 0, "SERAGAM", null, 32, null) === ShelfLayout.SMALL,
      null,
      16,
      null
   );
   ShelfRhythm.INSTANCE.reset();

   for (int i = 0; i < 40; i++) {
      ShelfRhythm.layoutFor$default(ShelfRhythm.INSTANCE, "page$var98", "t", songs12, 0, "VARIASI", null, 32, null);
   }

   var var151: Boolean;
   label346: {
      shelvesTest$check$default(
         pass,
         fail,
         "the page memory is capped and an evicted page starts again",
         ShelfRhythm.layoutFor$default(ShelfRhythm.INSTANCE, "page0", "t", songs12, 0, "VARIASI", null, 32, null) === ShelfLayout.BIG,
         null,
         16,
         null
      );
      val var99: ShelfFill.Fit = ShelfFill.fit-lDy3nrA$default(
         ShelfFill.INSTANCE, shelvesTest$px(1640.0F), shelvesTest$px(216.0F), shelvesTest$px(264.0F), shelvesTest$px(8.0F), 0, 16, null
      );
      shelvesTest$check(
         pass,
         fail,
         "full screen (1920 px): big cards, 7 of them, filling the row",
         var99.getCount() == 7 && Math.abs(var99.getSize-D9Ej5fM() * (float)7 + 48.0F - 1640.0F) < 0.01F,
         "${var99.getCount()} x ${var99.getSize-D9Ej5fM()}"
      );
      var102 = ShelfFill.fit-lDy3nrA$default(
         ShelfFill.INSTANCE, shelvesTest$px(1636.0F), shelvesTest$px(340.0F), shelvesTest$px(460.0F), shelvesTest$px(12.0F), 0, 16, null
      );
      if (var102.getCount() == 4) {
         val var106: Float = var102.getSize-D9Ej5fM();
         if (340.0F <= var106 && var106 <= 460.0F) {
            var151 = true;
            break label346;
         }
      }

      var151 = false;
   }

   shelvesTest$check(pass, fail, "full screen: four list columns", var151, "${var102.getCount()} x ${var102.getSize-D9Ej5fM()}");
   val var107: ShelfFill.Fit = ShelfFill.fit-lDy3nrA$default(
      ShelfFill.INSTANCE, shelvesTest$px(696.0F), shelvesTest$px(340.0F), shelvesTest$px(460.0F), shelvesTest$px(12.0F), 0, 16, null
   );
   shelvesTest$check(
      pass,
      fail,
      "the smallest window: two list columns, as before",
      var107.getCount() == 2 && var107.getSize-D9Ej5fM() >= 340.0F,
      "${var107.getCount()} x ${var107.getSize-D9Ej5fM()}"
   );
   val var109: ShelfFill.Fit = ShelfFill.fit-lDy3nrA$default(
      ShelfFill.INSTANCE, shelvesTest$px(200.0F), shelvesTest$px(340.0F), shelvesTest$px(460.0F), shelvesTest$px(12.0F), 0, 16, null
   );
   shelvesTest$check$default(
      pass, fail, "a page narrower than one column still gets one", var109.getCount() == 1 && var109.getSize-D9Ej5fM() == 340.0F, null, 16, null
   );
   val var111: ShelfFill.Fit = ShelfFill.INSTANCE
      .fit-lDy3nrA(shelvesTest$px(1624.0F), shelvesTest$px(296.0F), shelvesTest$px(400.0F), shelvesTest$px(10.0F), 4);
   shelvesTest$check(
      pass,
      fail,
      "a short shelf gets fewer, wider tiles (never wider than 400)",
      var111.getCount() == 4 && var111.getSize-D9Ej5fM() <= 400.0F && var111.getSize-D9Ej5fM() >= 296.0F,
      "${var111.getCount()} x ${var111.getSize-D9Ej5fM()}"
   );
   var var113: java.lang.Iterable = RangesKt.step((new IntRange(400, 3400)) as IntProgression, 1) as java.lang.Iterable;
   if (var113 is java.util.Collection && (var113 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      label557: {
         val var120: java.util.Iterator = var113.iterator();

         while (var120.hasNext()) {
            val `$this$all$iv`: ShelfFill.Fit = ShelfFill.fit-lDy3nrA$default(
               ShelfFill.INSTANCE,
               shelvesTest$px((float)(var120 as IntIterator).nextInt()),
               shelvesTest$px(176.0F),
               shelvesTest$px(216.0F),
               shelvesTest$px(2.0F),
               0,
               16,
               null
            );
            val `$i$f$all`: Float = `$this$all$iv`.getSize-D9Ej5fM();
            if (!(176.0F <= `$i$f$all`) || !(`$i$f$all` <= 216.0F) || `$this$all$iv`.getCount() < 1) {
               var10000 = false;
               break label557;
            }
         }

         var10000 = true;
      }
   }

   shelvesTest$check$default(pass, fail, "the size never leaves its range, 3000 widths", var10000, null, 16, null);
   shelvesTest$check$default(pass, fail, "a list of 8 songs on a full screen is 4 columns of 2 rows", ShelfFill.INSTANCE.listRows(8, 4) == 2, null, 16, null);
   shelvesTest$check$default(
      pass, fail, "a list of 8 songs on the smallest window is 2 columns of 4 rows (as before)", ShelfFill.INSTANCE.listRows(8, 2) == 4, null, 16, null
   );
   var113 = (new IntRange(8, 60)) as java.lang.Iterable;
   if (var113 is java.util.Collection && (var113 as java.util.Collection).isEmpty()) {
      var10000 = true;
   } else {
      val var121: java.util.Iterator = var113.iterator();

      while (true) {
         if (!var121.hasNext()) {
            var10000 = true;
            break;
         }

         val n: Int = (var121 as IntIterator).nextInt();
         val `$this$all$ivxx`: java.lang.Iterable = (new IntRange(1, 6)) as java.lang.Iterable;
         if (`$this$all$ivxx` is java.util.Collection && (`$this$all$ivxx` as java.util.Collection).isEmpty()) {
            var10000 = true;
         } else {
            label560: {
               val var32: java.util.Iterator = `$this$all$ivxx`.iterator();

               while (var32.hasNext()) {
                  val var36: Int = ShelfFill.INSTANCE.listRows(n, (var32 as IntIterator).nextInt());
                  if (2 > var36 || var36 >= 5) {
                     var10000 = false;
                     break label560;
                  }
               }

               var10000 = true;
            }
         }

         if (!var10000) {
            var10000 = false;
            break;
         }
      }
   }

   shelvesTest$check$default(pass, fail, "list rows stay between 2 and 4", var10000, null, 16, null);
   val var119: ShelfProfile = ShelfPlan.INSTANCE
      .profileOf(
         CollectionsKt.listOf(
            new YTItem[]{
               shelvesTest$song("a", false),
               shelvesTest$song("b", false),
               new AlbumItem("m1", "p1", "p1", "Album satu", null, null, "", false, 128, null),
               new ArtistItem("u1", "Artis satu", null, null, null, null, null, false, 128, null)
            }
         )
      );
   shelvesTest$check(
      pass,
      fail,
      "profileOf counts songs, albums and artists",
      var119.getTotal() == 4 && var119.getSongs() == 2 && var119.getAlbums() == 1 && var119.getArtists() == 1 && var119.getOthers() == 0,
      java.lang.String.valueOf(var119)
   );
   shelvesTest$check$default(
      pass, fail, "a shelf with an artist is small", ShelfPlan.INSTANCE.choose(var119, 0, null, 0, "VARIASI") === ShelfLayout.SMALL, null, 16, null
   );
   System.out.println("SHELVES-TEST: ${pass.element} passed, ${fail.element} failed");
   System.out.println(if (fail.element == 0) "ALL PASS" else "FAILED");
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1668407060, startOffset = 10350, endOffset = 11581)
public fun ShelvesGallery(player: PlayerController, songs: List<SongItem>) {
   `$composer` = `$composer`.startRestartGroup(-1668407060);
   ComposerKt.sourceInformation(`$composer`, "C(ShelvesGallery)N(player,songs)138@10471L36,139@10531L1048,139@10512L1067:DevShelvesTest.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if ((if ((`$changed` and 8) == 0) `$composer`.changed(player) else `$composer`.changedInstance(player))) 4 else 2);
   }

   if ((`$changed` and 48) == 0) {
      `$dirty` |= if ((if ((`$changed` and 64) == 0) `$composer`.changed(songs) else `$composer`.changedInstance(songs))) 32 else 16;
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1668407060, `$dirty`, -1, "com.auralys.desktop.ShelvesGallery (DevShelvesTest.kt:136)");
      }

      val skin: Skin = Appearances.INSTANCE.current();
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1316379344, "CC(remember):DevShelvesTest.kt#9igjgp");
      val `it$iv`: Any = `$composer`.rememberedValue();
      val var10000: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val `value$iv`: Any = new Nav(Route.Home.INSTANCE, player);
         `$composer`.updateRememberedValue(`value$iv`);
         var10000 = `value$iv`;
      } else {
         var10000 = `it$iv`;
      }

      val var7: Nav = var10000 as Nav;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      SkinKt.AuralysTheme(
         skin,
         ComposableLambdaKt.rememberComposableLambda(-1781925160, true, DevShelvesTestKt::ShelvesGallery$lambda$1, `$composer`, 54) as (Composer?, Int?) -> Unit,
         `$composer`,
         48
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   val var16: ScopeUpdateScope = `$composer`.endRestartGroup();
   if (var16 != null) {
      var16.updateScope(DevShelvesTestKt::ShelvesGallery$lambda$2);
   }
}

fun `shelvesTest$check`(pass: IntRef, fail: IntRef, name: java.lang.String, ok: Boolean, detail: java.lang.String) {
   if (ok) {
      val var5: Int = pass.element++;
   } else {
      val var6: Int = fail.element++;
   }

   System.out.println("${if (ok) "PASS " else "FAIL "}$name${if (detail.length() == 0) "" else "  [$detail]"}");
}

@JvmSynthetic
fun `shelvesTest$check$default`(var0: IntRef, var1: IntRef, var2: java.lang.String, var3: Boolean, var4: java.lang.String, var5: Int, var6: Any) {
   if ((var5 and 16) != 0) {
      var4 = "";
   }

   shelvesTest$check(var0, var1, var2, var3, var4);
}

fun `shelvesTest$profile`(songs: Int, videos: Int, albums: Int, playlists: Int, artists: Int, others: Int): ShelfProfile {
   return new ShelfProfile(songs + albums + playlists + artists + others, songs, videos, albums, playlists, artists, others);
}

@JvmSynthetic
fun `shelvesTest$profile$default`(var0: Int, var1: Int, var2: Int, var3: Int, var4: Int, var5: Int, var6: Int, var7: Any): ShelfProfile {
   if ((var6 and 1) != 0) {
      var0 = 0;
   }

   if ((var6 and 2) != 0) {
      var1 = 0;
   }

   if ((var6 and 4) != 0) {
      var2 = 0;
   }

   if ((var6 and 8) != 0) {
      var3 = 0;
   }

   if ((var6 and 16) != 0) {
      var4 = 0;
   }

   if ((var6 and 32) != 0) {
      var5 = 0;
   }

   return shelvesTest$profile(var0, var1, var2, var3, var4, var5);
}

fun `shelvesTest$px`(f: Float): Float {
   return Dp.constructor-impl(f);
}

fun `shelvesTest$song`(id: java.lang.String, video: Boolean): SongItem {
   return new SongItem(
      id,
      "Lagu $id",
      CollectionsKt.listOf(new Artist("Artis", null)),
      new Album("Album", "A$id"),
      200,
      null,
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
      130784,
      null
   );
}

fun `ShelvesGallery$lambda$1$0$0$2$0$0`(var0: YTItem, var1: java.util.List): Unit {
   return Unit.INSTANCE;
}

fun `ShelvesGallery$lambda$1$0$0$2$1$0`(var0: YTItem, var1: java.util.List): Unit {
   return Unit.INSTANCE;
}

fun `ShelvesGallery$lambda$1$0$0$2$2$0`(var0: YTItem, var1: java.util.List): Unit {
   return Unit.INSTANCE;
}

fun `ShelvesGallery$lambda$1$0$0$2$3$0`(var0: YTItem, var1: java.util.List): Unit {
   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = 1796971906, startOffset = 10802, endOffset = 11563)
fun `ShelvesGallery$lambda$1$0$0`(`$songs`: java.util.List, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C144@11026L523:DevShelvesTest.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(
            1796971906, `$changed`, -1, "com.auralys.desktop.ShelvesGallery.<anonymous>.<anonymous>.<anonymous> (DevShelvesTest.kt:142)"
         );
      }

      ShelfRhythm.INSTANCE.reset();
      var `modifier$iv`: java.lang.Iterable = `$songs`;
      val `$composer$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
         val `$i$f$Layout`: SongItem = `measurePolicy$iv$iv` as SongItem;
         val var10000: Album = (`measurePolicy$iv$iv` as SongItem).getAlbum();
         val var89: AlbumItem;
         if (var10000 != null) {
            var89 = new AlbumItem;
            val var10002: java.lang.String = var10000.getId();
            val var10003: java.lang.String = var10000.getId();
            val var10004: java.lang.String = var10000.getId();
            val var10005: java.lang.String = var10000.getName();
            val var10006: java.util.List = `$i$f$Layout`.getArtists();
            var var10008: java.lang.String = `$i$f$Layout`.getThumbnail();
            if (var10008 == null) {
               var10008 = "";
            }

            var89./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004, var10005, var10006, null, var10008, false, 128, null);
         } else {
            var89 = null;
         }

         if (var89 != null) {
            `$composer$iv`.add(var89);
         }
      }

      `modifier$iv` = `$composer$iv` as java.util.List;
      val `horizontalAlignment$iv`: HashSet = new HashSet();
      val var48: ArrayList = new ArrayList();

      for (Object e$iv : $this$mapNotNull$iv) {
         if (`horizontalAlignment$iv`.add((`$i$f$Column` as AlbumItem).getId())) {
            var48.add(`$i$f$Column`);
         }
      }

      val albums: java.util.List = var48;
      val var44: Modifier = BackgroundKt.background-bw27NRU$default(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null), `$skin`.getBg-0d7_KjU(), null, 2, null
      );
      ComposerKt.sourceInformationMarkerStart(
         `$composer`, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo"
      );
      val var54: MeasurePolicy = ColumnKt.columnMeasurePolicy(
         Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), `$composer`, 14 and 0 shr 3 or 112 and 0 shr 3
      );
      val var56: Int = 112 and 0 shl 3;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
      val var58: Int = java.lang.Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(`$composer`, 0));
      val var59: CompositionLocalMap = `$composer`.getCurrentCompositionLocalMap();
      val var60: Modifier = ComposedModifierKt.materializeModifier(`$composer`, var44);
      val var61: Function0 = ComposeUiNode.Companion.getConstructor();
      val `$changed$iv$iv$iv`: Int = 6 or 896 and var56 shl 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16216L9:Composables.kt#9igjgp");
      if (`$composer`.getApplier() !is Applier) {
         ComposablesKt.invalidApplier();
      }

      `$composer`.startReusableNode();
      if (`$composer`.getInserting()) {
         `$composer`.createNode(var61);
      } else {
         `$composer`.useNode();
      }

      val `$this$Layout_u24lambda_u240$iv$iv`: Composer = androidx.compose.runtime.Updater.constructor-impl(`$composer`);
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var54, ComposeUiNode.Companion.getSetMeasurePolicy());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var59, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var58, ComposeUiNode.Companion.getSetCompositeKeyHash());
      androidx.compose.runtime.Updater.reconcile-impl(`$this$Layout_u24lambda_u240$iv$iv`, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      androidx.compose.runtime.Updater.set-impl(`$this$Layout_u24lambda_u240$iv$iv`, var60, ComposeUiNode.Companion.getSetModifier());
      val `$changed$iv`: Int = 14 and `$changed$iv$iv$iv` shr 6;
      ComposerKt.sourceInformationMarkerStart(`$composer`, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
      val `$changedx`: Int = 6 or 112 and 0 shr 6;
      val `$this$ShelvesGallery_u24lambda_u241_u240_u240_u242`: ColumnScope = ColumnScopeInstance.INSTANCE as ColumnScope;
      ComposerKt.sourceInformationMarkerStart(
         `$composer`,
         -1147785529,
         "C145@11144L11,145@11099L68,146@11276L11,146@11188L111,147@11411L11,147@11320L114,148@11508L11,148@11455L76:DevShelvesTest.kt#31dvcs"
      );
      var var90: java.lang.String = "Quick picks";
      var var10001: java.util.List = CollectionsKt.take(`$songs`, 12);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -314118985, "CC(remember):DevShelvesTest.kt#9igjgp");
      var `it$iv`: Any = `$composer`.rememberedValue();
      var var97: Any;
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var41: Function2 = DevShelvesTestKt::ShelvesGallery$lambda$1$0$0$2$0$0;
         var90 = "Quick picks";
         `$composer`.updateRememberedValue(var41);
         var97 = var41;
      } else {
         var97 = `it$iv`;
      }

      var var42: Function2 = var97 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ShelvesKt.AdaptiveShelf(var90, var10001, var42, null, 1, `$composer`, 24966, 8);
      var90 = "Rilis baru";
      var10001 = CollectionsKt.take(if (albums.size() >= 4) albums else CollectionsKt.drop(`$songs`, 1), 10);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -314114761, "CC(remember):DevShelvesTest.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var83: Function2 = DevShelvesTestKt::ShelvesGallery$lambda$1$0$0$2$1$0;
         var90 = "Rilis baru";
         `$composer`.updateRememberedValue(var83);
         var97 = var83;
      } else {
         var97 = `it$iv`;
      }

      var42 = var97 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ShelvesKt.AdaptiveShelf(var90, var10001, var42, null, 0, `$composer`, 24966, 8);
      var90 = "Album untukmu";
      var10001 = CollectionsKt.take(if (albums.size() >= 4) albums else CollectionsKt.drop(`$songs`, 2), 10);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -314110441, "CC(remember):DevShelvesTest.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var84: Function2 = DevShelvesTestKt::ShelvesGallery$lambda$1$0$0$2$2$0;
         var90 = "Album untukmu";
         `$composer`.updateRememberedValue(var84);
         var97 = var84;
      } else {
         var97 = `it$iv`;
      }

      var42 = var97 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ShelvesKt.AdaptiveShelf(var90, var10001, var42, null, 2, `$composer`, 24966, 8);
      var90 = "Pilihan lagu";
      var10001 = CollectionsKt.take(CollectionsKt.drop(`$songs`, 4), 9);
      ComposerKt.sourceInformationMarkerStart(`$composer`, -314107337, "CC(remember):DevShelvesTest.kt#9igjgp");
      `it$iv` = `$composer`.rememberedValue();
      if (`it$iv` === Composer.Companion.getEmpty()) {
         val var85: Function2 = DevShelvesTestKt::ShelvesGallery$lambda$1$0$0$2$3$0;
         var90 = "Pilihan lagu";
         `$composer`.updateRememberedValue(var85);
         var97 = var85;
      } else {
         var97 = `it$iv`;
      }

      var42 = var97 as Function2;
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ShelvesKt.AdaptiveShelf(var90, var10001, var42, null, 3, `$composer`, 24966, 8);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      `$composer`.endNode();
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      ComposerKt.sourceInformationMarkerEnd(`$composer`);
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1192142270, startOffset = 10619, endOffset = 11573)
fun `ShelvesGallery$lambda$1$0`(
   `$nav`: Nav,
   `$player`: PlayerController,
   `$songs`: java.util.List,
   `$skin`: Skin,
   `$this$BoxWithConstraints`: BoxWithConstraintsScope,
   `$composer`: Composer,
   `$changed`: Int
): Unit {
   ComposerKt.sourceInformation(`$composer`, "C141@10802L761,141@10633L930:DevShelvesTest.kt#31dvcs");
   var `$dirty`: Int = `$changed`;
   if ((`$changed` and 6) == 0) {
      `$dirty` = `$changed` or (if (`$composer`.changed(`$this$BoxWithConstraints`)) 4 else 2);
   }

   if (`$composer`.shouldExecute((`$dirty` and 19) != 18, `$dirty` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1192142270, `$dirty`, -1, "com.auralys.desktop.ShelvesGallery.<anonymous>.<anonymous> (DevShelvesTest.kt:141)");
      }

      CompositionLocalKt.CompositionLocalProvider(
         new ProvidedValue[]{
            NavKt.getLocalNav().provides(`$nav`),
            NavKt.getLocalPlayer().provides(`$player`),
            SurfacesKt.getLocalBackdrop().provides(null),
            ComponentsKt.getLocalWideRows().provides(true),
            ComponentsKt.getLocalPageWidth().provides(Dp.box-impl(`$this$BoxWithConstraints`.getMaxWidth-D9Ej5fM()))
         },
         ComposableLambdaKt.rememberComposableLambda(1796971906, true, DevShelvesTestKt::ShelvesGallery$lambda$1$0$0, `$composer`, 54) as Function2,
         `$composer`,
         48
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

@Composable
@ComposableTarget(applier = "androidx.compose.ui.UiComposable")
@FunctionKeyMeta(key = -1781925160, startOffset = 10531, endOffset = 11579)
fun `ShelvesGallery$lambda$1`(`$nav`: Nav, `$player`: PlayerController, `$songs`: java.util.List, `$skin`: Skin, `$composer`: Composer, `$changed`: Int): Unit {
   ComposerKt.sourceInformation(`$composer`, "C140@10619L954,140@10576L997:DevShelvesTest.kt#31dvcs");
   if (`$composer`.shouldExecute((`$changed` and 3) != 2, `$changed` and 1)) {
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventStart(-1781925160, `$changed`, -1, "com.auralys.desktop.ShelvesGallery.<anonymous> (DevShelvesTest.kt:140)");
      }

      BoxWithConstraintsKt.BoxWithConstraints(
         SizeKt.fillMaxSize$default(Modifier.Companion as Modifier, 0.0F, 1, null),
         null,
         false,
         ComposableLambdaKt.rememberComposableLambda(-1192142270, true, DevShelvesTestKt::ShelvesGallery$lambda$1$0, `$composer`, 54) as Function3,
         `$composer`,
         3078,
         6
      );
      if (ComposerKt.isTraceInProgress()) {
         ComposerKt.traceEventEnd();
      }
   } else {
      `$composer`.skipToGroupEnd();
   }

   return Unit.INSTANCE;
}

fun `ShelvesGallery$lambda$2`(`$player`: PlayerController, `$songs`: java.util.List, `$$changed`: Int, `$composer`: Composer, `$force`: Int): Unit {
   ShelvesGallery(`$player`, `$songs`, `$composer`, RecomposeScopeImplKt.updateChangedFlags(`$$changed` or 1));
   return Unit.INSTANCE;
}
