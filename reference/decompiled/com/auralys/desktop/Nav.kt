package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.metrolist.innertube.models.Album
import com.metrolist.innertube.models.AlbumItem
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.ArtistItem
import com.metrolist.innertube.models.EpisodeItem
import com.metrolist.innertube.models.PlaylistItem
import com.metrolist.innertube.models.PodcastItem
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem
import java.lang.runtime.SwitchBootstraps
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nNav.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Nav.kt\ncom/auralys/desktop/Nav\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1#2:125\n363#3,7:126\n296#3,2:133\n*S KotlinDebug\n*F\n+ 1 Nav.kt\ncom/auralys/desktop/Nav\n*L\n103#1:126,7\n114#1:133,2\n*E\n"])
public class Nav(start: Route, player: PlayerController) {
   private final val player: PlayerController
   public final val stack: SnapshotStateList<Route>

   public final val route: Route
      public final get() {
         return CollectionsKt.last(this.stack as java.util.List) as Route;
      }


   public final val canBack: Boolean
      public final get() {
         return this.stack.size() > 1;
      }


   public final val leave: LeaveGuard

   public final var onNavigate: () -> Unit
      internal set

   init {
      this.player = player;
      this.stack = SnapshotStateKt.mutableStateListOf(new Route[]{start});
      this.leave = new LeaveGuard();
      this.onNavigate = Nav::onNavigate$lambda$0;
   }

   public fun root(r: Route) {
      this.leave.run(Nav::root$lambda$0);
   }

   public fun push(r: Route) {
      this.leave.run(Nav::push$lambda$0);
   }

   public fun back() {
      this.leave.run(Nav::back$lambda$0);
   }

   public fun open(item: YTItem, context: List<SongItem> = CollectionsKt.emptyList()) {
      switch (SwitchBootstraps.typeSwitch<"typeSwitch",SongItem,AlbumItem,PlaylistItem,PodcastItem,ArtistItem,EpisodeItem>(item, 0)) {
         case 0:
            if (Store.INSTANCE.getSettings().getRadioOnPick()) {
               this.player.playRadio(item as SongItem);
            } else {
               val var10000: PlayerController = this.player;
               val var11: java.util.List = (if (context.isEmpty()) CollectionsKt.listOf(item) else context) as java.util.List;
               var `index$iv`: Int = 0;
               val var6: java.util.Iterator = context.iterator();

               while (true) {
                  if (!var6.hasNext()) {
                     var15 = -1;
                     break;
                  }

                  if ((var6.next() as SongItem).getId() == (item as SongItem).getId()) {
                     var15 = `index$iv`;
                     break;
                  }

                  `index$iv`++;
               }

               var10000.play(var11, RangesKt.coerceAtLeast(var15, 0));
            }
            break;
         case 1:
            this.push(new Route.Album((item as AlbumItem).getBrowseId()));
            break;
         case 2:
            this.push(new Route.Playlist((item as PlaylistItem).getId()));
            break;
         case 3:
            this.push(new Route.Playlist((item as PodcastItem).getId()));
            break;
         case 4:
            this.push(new Route.Artist((item as ArtistItem).getId()));
            break;
         case 5:
            PlayerController.play$default(this.player, CollectionsKt.listOf((item as EpisodeItem).asSongItem()), 0, 2, null);
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }
   }

   public fun openArtist(song: SongItem) {
      val var4: java.util.Iterator = song.getArtists().iterator();

      var var10000: Any;
      while (true) {
         if (var4.hasNext()) {
            val it: Any = var4.next();
            if ((it as Artist).getId() == null) {
               continue;
            }

            var10000 = (Artist)it;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000;
      if (var10000 != null) {
         val var11: java.lang.String = var10000.getId();
         if (var11 != null) {
            this.push(new Route.Artist(var11));
            return;
         }
      }

      Toasts.show$default(Toasts.INSTANCE, "Halaman artis tidak tersedia", false, null, null, 14, null);
   }

   public fun openAlbum(song: SongItem) {
      val var10000: Album = song.getAlbum();
      if (var10000 != null) {
         val var4: java.lang.String = var10000.getId();
         if (var4 != null) {
            this.push(new Route.Album(var4));
            return;
         }
      }

      Toasts.show$default(Toasts.INSTANCE, "Album tidak tersedia", false, null, null, 14, null);
   }

   @JvmStatic
   fun `onNavigate$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `root$lambda$0`(`this$0`: Nav, `$r`: Route): Unit {
      `this$0`.stack.clear();
      `this$0`.stack.add(`$r`);
      `this$0`.onNavigate.invoke();
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `push$lambda$0`(`this$0`: Nav, `$r`: Route): Unit {
      if (!(CollectionsKt.lastOrNull(`this$0`.stack as java.util.List) == `$r`)) {
         `this$0`.stack.add(`$r`);
         `this$0`.onNavigate.invoke();
      }

      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `back$lambda$0`(`this$0`: Nav): Unit {
      if (`this$0`.stack.size() > 1) {
         `this$0`.stack.remove(CollectionsKt.getLastIndex(`this$0`.stack as java.util.List));
      }

      return Unit.INSTANCE;
   }
}
