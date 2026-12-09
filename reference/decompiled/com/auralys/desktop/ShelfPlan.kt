package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.ArtistItem
import com.metrolist.innertube.models.PlaylistItem
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import java.lang.runtime.SwitchBootstraps
import java.util.LinkedHashSet
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nShelves.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Shelves.kt\ncom/auralys/desktop/ShelfPlan\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,562:1\n296#2,2:563\n296#2,2:565\n*S KotlinDebug\n*F\n+ 1 Shelves.kt\ncom/auralys/desktop/ShelfPlan\n*L\n177#1:563,2\n179#1:565,2\n*E\n"])
public object ShelfPlan {
   public const val LIST_MIN_SONGS: Int = 8
   public const val MIN_CARDS: Int = 3
   public const val TILE_MIN: Int = 4
   public final val rhythm: List<ShelfLayout> =
      CollectionsKt.listOf(
         new ShelfLayout[]{
            ShelfLayout.BIG,
            ShelfLayout.LIST,
            ShelfLayout.TILE,
            ShelfLayout.SMALL,
            ShelfLayout.LIST,
            ShelfLayout.BIG,
            ShelfLayout.TILE,
            ShelfLayout.LIST,
            ShelfLayout.SMALL,
            ShelfLayout.BIG
         }
      )

   public fun profileOf(items: List<YTItem>): ShelfProfile {
      var songs: Int = 0;
      var videos: Int = 0;
      var albums: Int = 0;
      var playlists: Int = 0;
      var artists: Int = 0;
      var others: Int = 0;

      for (YTItem item : items) {
         switch (SwitchBootstraps.typeSwitch<"typeSwitch",SongItem,AlbumItem,PlaylistItem,ArtistItem>(item, 0)) {
            case 0:
               if ((item as SongItem).isEpisode()) {
                  others++;
               } else {
                  songs++;
                  if ((item as SongItem).isVideoSong()) {
                     videos++;
                  }
               }
               break;
            case 1:
               albums++;
               break;
            case 2:
               playlists++;
               break;
            case 3:
               artists++;
               break;
            default:
               others++;
         }
      }

      return new ShelfProfile(items.size(), songs, videos, albums, playlists, artists, others);
   }

   public fun eligible(p: ShelfProfile, level: Int): Set<ShelfLayout> {
      val out: LinkedHashSet = SetsKt.linkedSetOf(new ShelfLayout[]{ShelfLayout.SMALL});
      if (level < 2 && p.getTotal() != 0) {
         if (p.getSongs() == p.getTotal() && p.getTotal() >= 8) {
            out.add(ShelfLayout.LIST);
         }

         if (p.getTotal() >= 3 && p.getArtists() == 0 && p.getOthers() == 0) {
            out.add(ShelfLayout.BIG);
         }

         if (p.getTotal() >= 3 && p.getVideos() == p.getTotal()) {
            out.add(ShelfLayout.WIDE);
         }

         if (p.getTotal() >= 4 && p.getArtists() == 0 && p.getOthers() == 0) {
            out.add(ShelfLayout.TILE);
         }

         return out;
      } else {
         return out;
      }
   }

   private fun fallback(p: ShelfProfile): List<ShelfLayout> {
      return if (p.getTotal() <= 0 || p.getSongs() != p.getTotal())
         CollectionsKt.listOf(new ShelfLayout[]{ShelfLayout.BIG, ShelfLayout.TILE, ShelfLayout.SMALL})
         else
         (
            if (p.getVideos() * 2 >= p.getTotal())
               CollectionsKt.listOf(new ShelfLayout[]{ShelfLayout.WIDE, ShelfLayout.LIST, ShelfLayout.BIG, ShelfLayout.TILE, ShelfLayout.SMALL})
               else
               CollectionsKt.listOf(new ShelfLayout[]{ShelfLayout.LIST, ShelfLayout.BIG, ShelfLayout.TILE, ShelfLayout.SMALL})
         );
   }

   public fun choose(p: ShelfProfile, slot: Int, previous: ShelfLayout?, level: Int, style: String): ShelfLayout {
      if (!(style == "SERAGAM") && level < 2) {
         val fits: java.util.Set = this.eligible(p, level);
         val slotLayout: ShelfLayout = rhythm.get(Math.floorMod(slot, rhythm.size()));
         val order: java.util.List = CollectionsKt.distinct(
            CollectionsKt.plus(
               CollectionsKt.listOf(if (slotLayout === ShelfLayout.TILE && fits.contains(ShelfLayout.WIDE)) ShelfLayout.WIDE else slotLayout), this.fallback(p)
            )
         );
         var var13: java.util.Iterator = order.iterator();

         var var10000: Any;
         while (true) {
            if (var13.hasNext()) {
               val `element$iv`: Any = var13.next();
               if (!fits.contains(`element$iv` as ShelfLayout)) {
                  continue;
               }

               var10000 = `element$iv`;
               break;
            }

            var10000 = null;
            break;
         }

         var10000 = var10000 as ShelfLayout;
         if (var10000 as ShelfLayout == null) {
            var10000 = ShelfLayout.SMALL;
         }

         var pick: ShelfLayout = (ShelfLayout)var10000;
         if (var10000 === previous && var10000 != ShelfLayout.SMALL) {
            var13 = order.iterator();

            while (true) {
               if (!var13.hasNext()) {
                  var10000 = null;
                  break;
               }

               val var20: Any = var13.next();
               if (fits.contains(var20 as ShelfLayout) && var20 as ShelfLayout != previous) {
                  var10000 = var20;
                  break;
               }
            }

            var10000 = var10000 as ShelfLayout;
            if (var10000 as ShelfLayout == null) {
               var10000 = var10000;
            }

            pick = (ShelfLayout)var10000;
         }

         return pick;
      } else {
         return ShelfLayout.SMALL;
      }
   }
}
