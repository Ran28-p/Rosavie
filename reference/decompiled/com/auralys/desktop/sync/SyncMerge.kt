package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.PlayEvent
import com.auralys.desktop.SavedItem
import com.auralys.desktop.SavedSong
import com.auralys.desktop.UserPlaylist
import java.util.ArrayList
import java.util.Collections
import java.util.HashMap
import java.util.HashSet
import java.util.IdentityHashMap
import java.util.LinkedHashMap
import java.util.Locale
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSyncMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncMerge.kt\ncom/auralys/desktop/sync/SyncMerge\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,312:1\n2199#2,2:313\n777#2:315\n873#2,2:316\n1855#2,8:318\n777#2:327\n873#2,2:328\n1239#2:330\n2199#2,2:331\n777#2:333\n873#2,2:334\n2199#2,2:336\n2208#2,3:338\n2199#2,2:341\n2199#2,2:343\n777#2:345\n873#2,2:346\n2199#2:348\n2200#2:356\n296#2,2:357\n2199#2,2:359\n2199#2,2:361\n2199#2,2:363\n1192#2,2:365\n777#2:367\n873#2,2:368\n2199#2,2:370\n2199#2,2:372\n2199#2,2:374\n1379#2,2:376\n1408#2,4:378\n1745#2:382\n1820#2,3:383\n1745#2:386\n1820#2,2:387\n1745#2:389\n1820#2,3:390\n1822#2:393\n1745#2:394\n1820#2,3:395\n1745#2:398\n1820#2,3:399\n2199#2,2:402\n2199#2,2:404\n2199#2,2:406\n1#3:326\n460#4,7:349\n*S KotlinDebug\n*F\n+ 1 SyncMerge.kt\ncom/auralys/desktop/sync/SyncMerge\n*L\n97#1:313,2\n99#1:315\n99#1:316,2\n99#1:318,8\n103#1:327\n103#1:328,2\n103#1:330\n116#1:331,2\n117#1:333\n117#1:334,2\n117#1:336,2\n120#1:338,3\n123#1:341,2\n125#1:343,2\n127#1:345\n127#1:346,2\n127#1:348\n127#1:356\n142#1:357,2\n157#1:359,2\n196#1:361,2\n210#1:363,2\n230#1:365,2\n234#1:367\n234#1:368,2\n244#1:370,2\n289#1:372,2\n290#1:374,2\n294#1:376,2\n294#1:378,4\n300#1:382\n300#1:383,3\n301#1:386\n301#1:387,2\n303#1:389\n303#1:390,3\n301#1:393\n305#1:394\n305#1:395,3\n306#1:398\n306#1:399,3\n79#1:402,2\n80#1:404,2\n84#1:406,2\n127#1:349,7\n*E\n"])
public object SyncMerge {
   public final val KINDS: Set<String> = SetsKt.setOf(new java.lang.String[]{"album", "artist", "playlist"})

   public fun normBrowse(id: String): String {
      return StringsKt.removePrefix(StringsKt.trim(id).toString(), "VL");
   }

   private fun nameKey(name: String): String {
      val var10000: java.lang.String = StringsKt.trim(name).toString().toLowerCase(Locale.ROOT);
      return var10000;
   }

   private fun SnapSong.toSaved(): SavedSong {
      val var10000: SavedSong = new SavedSong;
      val var10002: java.lang.String = `$this$toSaved`.getId();
      val var10003: java.lang.String = `$this$toSaved`.getTitle();
      val var10004: java.lang.String = `$this$toSaved`.getArtist();
      var var10005: java.lang.String = `$this$toSaved`.getThumb();
      if (var10005 == null) {
         var10005 = "";
      }

      var10000./* $VF: Unable to resugar constructor */<init>(
         var10002,
         var10003,
         var10004,
         var10005,
         `$this$toSaved`.getDuration(),
         `$this$toSaved`.getArtistId(),
         `$this$toSaved`.getAlbumId(),
         `$this$toSaved`.getAlbum()
      );
      return var10000;
   }

   public fun merge(local: SyncLocal, state: SyncStateData, snap: Snapshot, o: Opts): MergeResult {
      var skipped: Int = 0;
      val snapSongs: HashMap = new HashMap(snap.getSongs().size() * 2);

      for (SnapSong s : snap.getSongs()) {
         if (!StringsKt.isBlank(`localEventMeta$delegate`.getId())) {
            snapSongs.putIfAbsent(`localEventMeta$delegate`.getId(), `localEventMeta$delegate`);
         }
      }

      val var55: Lazy = LazyKt.lazy(SyncMerge::merge$lambda$0);
      val var56: Lazy = LazyKt.lazy(SyncMerge::merge$lambda$2);
      val likedIds: HashSet = new HashSet(local.getLiked().size() * 2);

      val likedAt: java.lang.Iterable;
      for (Object element$iv : likedAt) {
         likedIds.add((finalLiked as SavedSong).getId());
      }

      val var57: HashMap = new HashMap<>(state.getLikedAt());
      var var59: java.lang.Iterable = snap.getLiked();
      val var73: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if (!StringsKt.isBlank((bySid as SnapLiked).getId())) {
            var73.add(bySid);
         }
      }

      var59 = var73 as java.util.List;
      val var68: HashSet = new HashSet();
      val var74: ArrayList = new ArrayList();

      for (Object e$iv : $this$filter$iv) {
         if (var68.add((var85 as SnapLiked).getId())) {
            var74.add(var85);
         }
      }

      val var58: java.util.List;
      for (SnapLiked l : var58) {
         var var10000: java.lang.Long = var65.getAt();
         if (var10000 != null) {
            var10000 = var57.merge(var65.getId(), var10000.longValue(), SyncMerge::merge$lambda$9$1);
         }
      }

      val var62: ArrayList = new ArrayList();
      val `$this$filter$ivx`: java.lang.Iterable = var74;
      val `destination$iv$ivx`: java.util.Collection = new ArrayList();

      for (Object element$iv$ivx : $this$filter$ivx) {
         if (!likedIds.contains((`element$iv$ivx` as SnapLiked).getId())) {
            `destination$iv$ivx`.add(`element$iv$ivx`);
         }
      }

      for (SnapLiked lx : CollectionsKt.sortedWith((java.util.List)destination$iv$ivx, new SyncMerge$merge$$inlined$sortedByDescending$1())) {
         val var77: SavedSong = merge$savedSongOf(snapSongs, var55, var56, lx.getId());
         if (var77 == null) {
            skipped++;
         } else {
            var62.add(var77);
            likedIds.add(lx.getId());
         }
      }

      val var67: java.util.List = if (var62.isEmpty()) local.getLiked() else CollectionsKt.plus(var62, local.getLiked());
      var57.keySet().retainAll(likedIds);
      val var72: LinkedHashMap = new LinkedHashMap();
      val var78: HashSet = new HashSet();

      val `$this$filter$ivxx`: java.lang.Iterable;
      for (Object element$iv : $this$filter$ivxx) {
         var78.add((var101 as UserPlaylist).getId());
      }

      `$this$filter$ivxx` = state.getLinks();
      val `destination$iv$ivxx`: java.util.Collection = new ArrayList();

      for (Object element$iv$ivxx : $this$filter$ivxx) {
         if (var78.contains((`element$iv$ivxx` as PlaylistLink).getLocal())) {
            `destination$iv$ivxx`.add(`element$iv$ivxx`);
         }
      }

      for (Object element$iv : $this$filter$ivxx) {
         var72.put((var103 as PlaylistLink).getLocal(), var103 as PlaylistLink);
      }

      val var84: ArrayList = new ArrayList<>(local.getPlaylists());
      val var90: HashMap = new HashMap();
      val var97: java.lang.Iterable = var84;
      var var111: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var131: Int = var111++;
         if (var131 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         var90.put((var125 as UserPlaylist).getId(), var131);
      }

      val var98: HashMap = new HashMap();

      for (Object element$iv : var105) {
         val var132: UserPlaylist = var126 as UserPlaylist;
         var98.putIfAbsent(merge$sidOf(var72, var132), var132.getId());
      }

      val var106: HashMap = new HashMap();

      for (Object element$iv : var113) {
         val lxx: PlaylistLink = var133 as PlaylistLink;
         val var257: java.lang.String = (var133 as PlaylistLink).getBrowseId();
         if (var257 != null) {
            var106.putIfAbsent(INSTANCE.normBrowse(var257), lxx.getLocal());
         }
      }

      val var114: HashMap = new HashMap();
      val `$this$filter$ivxxx`: java.lang.Iterable = var84;
      val `destination$iv$ivxxx`: java.util.Collection = new ArrayList();

      for (Object element$iv$ivxxx : $this$filter$ivxxx) {
         if (!var72.containsKey((`element$iv$ivxxx` as UserPlaylist).getId())) {
            `destination$iv$ivxxx`.add(`element$iv$ivxxx`);
         }
      }

      for (Object element$ivx : $this$filter$ivxxx) {
         val var143: UserPlaylist = `element$ivx` as UserPlaylist;
         val var151: java.util.Map = var114;
         val var154: Any = INSTANCE.nameKey(var143.getName());
         val finalSaved: Any = var151.get(var154);
         val var259: Any;
         if (finalSaved == null) {
            val var165: Any = new ArrayList();
            var151.put(var154, var165);
            var259 = var165;
         } else {
            var259 = finalSaved;
         }

         (var259 as java.util.List).add(var143.getId());
      }

      val var123: HashSet = new HashSet();
      val var130: HashSet = new HashSet(var78);
      var var135: Int = 0;
      var var141: Int = 0;
      var var144: Int = 0;

      for (SnapPlaylist f : snap.getPlaylists()) {
         val var155: java.lang.String = StringsKt.trim(var152.getSid()).toString();
         var var260: java.lang.String = var152.getBrowseId();
         var260 = if (var260 != null) (if (!StringsKt.isBlank(var260)) var260 else null) else null;
         var var161: Any = null;
         if (var260 != null) {
            var161 = var106.get(this.normBrowse(var260));
         }

         if (var161 == null && var155.length() > 0) {
            var161 = var98.get(var155);
         }

         if (var161 == null) {
            val var262: java.util.List = var114.get(this.nameKey(var152.getName())) as java.util.List;
            if (var262 == null) {
               var260 = null;
            } else {
               val newEvents: java.util.Iterator = var262.iterator();

               while (true) {
                  if (!newEvents.hasNext()) {
                     var260 = null;
                     break;
                  }

                  val `element$ivx`: Any = newEvents.next();
                  if (!var123.contains(`element$ivx` as java.lang.String) && !var72.containsKey(`element$ivx` as java.lang.String)) {
                     var260 = (java.lang.String)`element$ivx`;
                     break;
                  }
               }

               var260 = var260;
            }

            var161 = var260;
            if (var260 != null) {
               var123.add(var260);
            }
         }

         if (var161 != null) {
            var var168: Int;
            var var173: UserPlaylist;
            var var180: PlaylistLink;
            label610: {
               var168 = (MapsKt.getValue(var90, var161) as java.lang.Number).intValue();
               var173 = var84.get(var168) as UserPlaylist;
               var180 = var72.get(var161) as PlaylistLink;
               if (var180 != null) {
                  var260 = var180.getSid();
                  if (var260 != null) {
                     break label610;
                  }
               }

               var260 = (if (var155.length() == 0) var161 as java.lang.String else var155) as java.lang.String;
            }

            label466: {
               if (var180 != null) {
                  var260 = var180.getBrowseId();
                  if (var260 != null) {
                     break label466;
                  }
               }

               var260 = var260;
            }

            if (var180 == null && (!(var260 == var161) || var260 != null) || var180 != null && var180.getBrowseId() == null && var260 != null) {
               var72.put(var161, new PlaylistLink(var161 as java.lang.String, var260, var260));
               var98.putIfAbsent(var260, var161);
               if (var260 != null) {
                  var260 = var106.putIfAbsent(INSTANCE.normBrowse(var260), var161) as java.lang.String;
               }
            }

            val var202: HashSet = new HashSet(var173.getSongs().size() * 2);

            val var208: java.lang.Iterable;
            for (Object element$ivx : var208) {
               var202.add((`element$ivx` as SavedSong).getId());
            }

            val var209: ArrayList = new ArrayList();

            for (java.lang.String sid : f.getSongs()) {
               if (var202.add(var221)) {
                  val var231: SavedSong = merge$savedSongOf(snapSongs, var55, var56, var221);
                  if (var231 == null) {
                     skipped++;
                  } else {
                     var209.add(var231);
                  }
               }
            }

            if (!var209.isEmpty()) {
               var84.set(var168, UserPlaylist.copy$default(var173, null, null, CollectionsKt.plus(var173.getSongs(), var209), 0L, 11, null));
               var141++;
               var144 += var209.size();
            }
         } else {
            val var167: HashSet = new HashSet();
            val var172: ArrayList = new ArrayList();

            for (java.lang.String sidx : f.getSongs()) {
               if (var167.add(sidx)) {
                  val var192: SavedSong = merge$savedSongOf(snapSongs, var55, var56, sidx);
                  if (var192 == null) {
                     skipped++;
                  } else {
                     var172.add(var192);
                  }
               }
            }

            val var179: java.lang.String = o.getNewPlaylistId().invoke(var130) as java.lang.String;
            var130.add(var179);
            var260 = var179;
            val var193: java.lang.CharSequence = StringsKt.trim(var152.getName()).toString();
            val var10001: Any;
            if (StringsKt.isBlank(var193)) {
               var10001 = "Playlist";
               var260 = var179;
            } else {
               var10001 = var193;
            }

            val var186: UserPlaylist = new UserPlaylist(
               var260, var10001 as java.lang.String, var172, if (var152.getCreatedAt() > 0L) var152.getCreatedAt() else o.getNow()
            );
            var90.put(var179, var84.size());
            var84.add(var186);
            val var194: java.lang.String = (if (var155.length() == 0) var179 else var155) as java.lang.String;
            var72.put(var179, new PlaylistLink(var179, var194, var260));
            var98.putIfAbsent(var194, var179);
            if (var260 != null) {
               var260 = var106.putIfAbsent(INSTANCE.normBrowse(var260), var179);
            }

            var135++;
            var144 += var172.size();
         }
      }

      val var153: java.util.List = if (var135 > 0 || var141 > 0) var84 else local.getPlaylists();
      val var156: HashSet = new HashSet(local.getSaved().size() * 2);

      val var159: java.lang.Iterable;
      for (Object element$ivx : var159) {
         var156.add(merge$savedKey((`element$ivx` as SavedItem).getKind(), (`element$ivx` as SavedItem).getId()));
      }

      val var160: ArrayList = new ArrayList();

      for (SnapSaved sx : snap.getSaved()) {
         if (!StringsKt.isBlank(sx.getId())) {
            if (!KINDS.contains(sx.getKind())) {
               skipped++;
            } else if (var156.add(merge$savedKey(sx.getKind(), sx.getId()))) {
               val var283: SavedItem = new SavedItem;
               val var10003: java.lang.String = sx.getKind();
               val var10004: java.lang.String = sx.getId();
               val var10005: java.lang.String = sx.getTitle();
               var var10006: java.lang.String = sx.getSubtitle();
               if (var10006 == null) {
                  var10006 = "";
               }

               var283./* $VF: Unable to resugar constructor */<init>(var10003, var10004, var10005, var10006, sx.getThumb());
               var160.add(var283);
            }
         }
      }

      val var164: java.util.List = if (var160.isEmpty()) local.getSaved() else CollectionsKt.plus(local.getSaved(), var160);
      val var171: HashSet = new HashSet(Math.max(16, (local.getEvents().size() + snap.getEvents().size()) * 2));

      val var175: java.lang.Iterable;
      for (Object element$ivx : var175) {
         var171.add(new EvKey((`element$ivx` as PlayEvent).getId(), (`element$ivx` as PlayEvent).getAt()));
      }

      val var176: ArrayList = new ArrayList();

      for (SnapEvent e : snap.getEvents()) {
         if (!StringsKt.isBlank(var190.getId()) && var171.add(new EvKey(var190.getId(), var190.getAt()))) {
            var var276: SnapSong = snapSongs.get(var190.getId()) as SnapSong;
            var276 = if (var276 != null) (if (!StringsKt.isBlank(var276.getTitle())) var276 else null) else null;
            val var278: PlayEvent;
            if (var276 != null) {
               var278 = new PlayEvent;
               val var284: java.lang.String = var190.getId();
               val var286: java.lang.String = var276.getTitle();
               val var287: java.lang.String = var276.getArtist();
               var var288: java.lang.String = var276.getThumb();
               if (var288 == null) {
                  var288 = "";
               }

               var278./* $VF: Unable to resugar constructor */<init>(var284, var286, var287, var288, var190.getAt(), var190.getMs(), var276.getArtistId());
            } else {
               val var279: SavedSong = merge$savedSongOf(snapSongs, var55, var56, var190.getId());
               var278 = if (var279 != null)
                  new PlayEvent(var190.getId(), var279.getTitle(), var279.getArtist(), var279.getThumb(), var190.getAt(), var190.getMs(), var279.getArtistId())
                  else
                  null;
            }

            if (var278 == null) {
               skipped++;
            } else {
               var176.add(var278);
            }
         }
      }

      var var184: java.util.List = local.getEvents();
      var var191: Int = 0;
      var var198: Int = 0;
      var var205: java.util.List = CollectionsKt.emptyList();
      if (!var176.isEmpty()) {
         val var212: ArrayList = new ArrayList(local.getEvents().size() + var176.size());
         var212.addAll(local.getEvents());
         var212.addAll(var176);
         val var217: java.util.List = var212;
         if (var212.size() > 1) {
            CollectionsKt.sortWith(var217, new SyncMerge$merge$$inlined$sortByDescending$1());
         }

         val var225: java.util.List = if (var212.size() > o.getMaxEvents()) var212.subList(0, o.getMaxEvents()) else var212;
         val var281: java.util.Set = Collections.newSetFromMap(new IdentityHashMap());
         val var226: java.util.Set = var281;
         var281.addAll(var176);
         val `$this$filter$ivxxxx`: java.lang.Iterable = var225;
         val `destination$iv$ivxxxx`: java.util.Collection = new ArrayList();

         for (Object element$iv$ivxxxx : $this$filter$ivxxxx) {
            if (var226.contains(`element$iv$ivxxxx` as PlayEvent)) {
               `destination$iv$ivxxxx`.add(`element$iv$ivxxxx`);
            }
         }

         var205 = `destination$iv$ivxxxx` as java.util.List;
         var191 = (`destination$iv$ivxxxx` as java.util.List).size();
         if (var191 > 0) {
            var198 = var212.size() - var225.size();
            var184 = new ArrayList(var225);
         }
      }

      val var213: HashSet = new HashSet(local.getDays().size() * 2);

      val var219: java.lang.Iterable;
      for (Object element$ivx : var219) {
         var213.add((`element$ivx` as java.lang.Number).longValue());
      }

      var var220: Int = 0;
      val var228: java.util.Iterator = snap.getDays().iterator();

      while (var228.hasNext()) {
         if (var213.add((var228.next() as java.lang.Number).longValue())) {
            var220++;
         }
      }

      for (PlayEvent ex : survivors) {
         if (var213.add(o.getDayOf().invoke(ex.getAt()))) {
            var220++;
         }
      }

      val var230: java.util.List = if (var220 > 0) CollectionsKt.sorted(var213) else local.getDays();
      var var241: Int = 0;
      val var238: java.util.List;
      if (local.getSearches().size() >= o.getSearchCap()) {
         var238 = local.getSearches();
      } else {
         val var243: HashSet = new HashSet<>(local.getSearches());
         val var245: ArrayList = new ArrayList();

         for (java.lang.String q : snap.getSearches()) {
            val var251: java.lang.String = StringsKt.trim(var250).toString();
            if (var251.length() > 0 && var243.add(var251)) {
               var245.add(var251);
            }
         }

         val var249: java.util.List = CollectionsKt.take(var245, o.getSearchCap() - local.getSearches().size());
         var241 = var249.size();
         var238 = if (var249.isEmpty()) local.getSearches() else CollectionsKt.plus(local.getSearches(), var249);
      }

      val var244: SyncCounts = new SyncCounts(var135, var141, var144, var62.size(), var160.size(), var191, var241, var220, skipped, var198);
      val var285: java.util.Collection = var72.values();
      return new MergeResult(
         new SyncLocal(var67, var153, var164, var184, var230, var238), new SyncStateData(CollectionsKt.toList(var285), var57, state.getLastSyncAt()), var244
      );
   }

   public fun buildSnapshot(local: SyncLocal, state: SyncStateData, now: Long): Snapshot {
      val songs: LinkedHashMap = new LinkedHashMap();

      val links: java.lang.Iterable;
      for (Object element$iv : links) {
         buildSnapshot$put(songs, `$this$mapTo$iv$iv` as SavedSong);
      }

      for (Object element$iv : links) {
         val `$i$f$associateByTo`: java.lang.Iterable;
         for (Object element$ivx : $i$f$associateByTo) {
            buildSnapshot$put(songs, `element$ivx` as SavedSong);
         }
      }

      for (PlayEvent e : local.getEvents()) {
         if (!songs.containsKey(var77.getId())) {
            val var84: java.util.Map = songs;
            val var91: java.lang.String = var77.getId();
            val var10000: java.lang.String = var77.getId();
            val var10001: java.lang.String = var77.getTitle();
            val var10002: java.lang.String = var77.getArtist();
            val var10003: java.lang.String = var77.getArtistId();
            var var10004: Any = null;
            var var10005: Any = null;
            var var10006: Any = null;
            val var94: java.lang.CharSequence = var77.getThumb();
            val var10007: java.lang.CharSequence;
            if (StringsKt.isBlank(var94)) {
               var10004 = null;
               var10005 = null;
               var10006 = null;
               var10007 = null;
            } else {
               var10007 = var94;
            }

            var84.put(
               var91,
               new SnapSong(
                  var10000,
                  var10001,
                  var10002,
                  var10003,
                  (java.lang.String)var10004,
                  (java.lang.String)var10005,
                  (Integer)var10006,
                  var10007 as java.lang.String
               )
            );
         }
      }

      var var78: java.lang.Iterable = state.getLinks();
      val var102: java.util.Map = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var78, 10)), 16));

      for (Object element$iv$iv : $this$associateBy$iv) {
         var102.put((var117 as PlaylistLink).getLocal(), var117);
      }

      val var75: java.util.Map = var102;
      val var144: java.util.Collection = songs.values();
      val var145: java.util.List = CollectionsKt.toList(var144);
      var78 = local.getLiked();
      var `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var78, 10));

      for (Object item$iv$iv : $this$associateBy$iv) {
         `destination$iv$ivx`.add(new SnapLiked((var113 as SavedSong).getId(), state.getLikedAt().get((var113 as SavedSong).getId())));
      }

      val var136: java.util.List = `destination$iv$ivx` as java.util.List;
      var78 = local.getPlaylists();
      `destination$iv$ivx` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var78, 10));

      for (Object item$iv$iv : $this$associateBy$iv) {
         var var119: UserPlaylist;
         var var128: PlaylistLink;
         var var139: java.lang.String;
         label71: {
            var119 = var114 as UserPlaylist;
            var128 = var75.get((var114 as UserPlaylist).getId()) as PlaylistLink;
            if (var128 != null) {
               var139 = var128.getSid();
               if (var139 != null) {
                  break label71;
               }
            }

            var139 = var119.getId();
         }

         val var141: java.lang.String = var119.getName();
         val var130: java.lang.Iterable = var119.getSongs();
         val var18: Long = var119.getCreatedAt();
         val `destination$iv$ivxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var130, 10));

         for (Object item$iv$ivx : var130) {
            `destination$iv$ivxx`.add((`item$iv$ivx` as SavedSong).getId());
         }

         `destination$iv$ivx`.add(
            new SnapPlaylist(var139, var141, var18, `destination$iv$ivxx` as MutableList<java.lang.String>, if (var128 != null) var128.getBrowseId() else null)
         );
      }

      val var137: java.util.List = `destination$iv$ivx` as java.util.List;
      var78 = local.getSaved();
      `destination$iv$ivx` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var78, 10));

      for (Object item$iv$iv : $this$associateBy$iv) {
         val var120: SavedItem = var115 as SavedItem;
         val var140: java.lang.String = (var115 as SavedItem).getKind();
         val var142: java.lang.String = (var115 as SavedItem).getId();
         val var129: java.lang.CharSequence = var120.getSubtitle();
         `destination$iv$ivx`.add(
            new SnapSaved(var140, var142, var120.getTitle(), (if (StringsKt.isBlank(var129)) null else var129) as java.lang.String, var120.getThumb())
         );
      }

      val var138: java.util.List = `destination$iv$ivx` as java.util.List;
      var78 = local.getEvents();
      `destination$iv$ivx` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var78, 10));

      for (Object item$iv$iv : $this$associateBy$iv) {
         `destination$iv$ivx`.add(new SnapEvent((var116 as PlayEvent).getId(), (var116 as PlayEvent).getAt(), (var116 as PlayEvent).getMs()));
      }

      return new Snapshot(
         1, "windows", now, var145, var136, var137, var138, `destination$iv$ivx` as MutableList<SnapEvent>, local.getSearches(), local.getDays()
      );
   }

   @JvmStatic
   fun `merge$lambda$1`(`$localMeta$delegate`: Lazy<? extends HashMap<java.lang.String, SavedSong>>): MutableMap<java.lang.String, SavedSong> {
      return `$localMeta$delegate`.getValue() as MutableMap<java.lang.String, SavedSong>;
   }

   @JvmStatic
   fun `merge$lambda$3`(`$localEventMeta$delegate`: Lazy<? extends HashMap<java.lang.String, PlayEvent>>): MutableMap<java.lang.String, PlayEvent> {
      return `$localEventMeta$delegate`.getValue() as MutableMap<java.lang.String, PlayEvent>;
   }

   @JvmStatic
   fun `merge$savedSongOf`(
      snapSongs: HashMap<java.lang.String, SnapSong>,
      `localMeta$delegate`: Lazy<? extends HashMap<java.lang.String, SavedSong>>,
      `localEventMeta$delegate`: Lazy<? extends HashMap<java.lang.String, PlayEvent>>,
      id: java.lang.String
   ): SavedSong {
      val s: SnapSong = snapSongs.get(id) as SnapSong;
      if (s != null && !StringsKt.isBlank(s.getTitle())) {
         return INSTANCE.toSaved(s);
      } else {
         val var5: SavedSong = merge$lambda$1(`localMeta$delegate`).get(id);
         label17:
         if (var5 != null) {
            return var5;
         } else {
            val var8: PlayEvent = merge$lambda$3(`localEventMeta$delegate`).get(id);
            return if (var8 != null)
               new SavedSong(var8.getId(), var8.getTitle(), var8.getArtist(), var8.getThumb(), null, var8.getArtistId(), null, null, 192, null)
               else
               null;
         }
      }
   }

   @JvmStatic
   fun `merge$sidOf`(links: LinkedHashMap<java.lang.String, PlaylistLink>, p: UserPlaylist): java.lang.String {
      val var10000: PlaylistLink = links.get(p.getId()) as PlaylistLink;
      if (var10000 != null) {
         val var2: java.lang.String = var10000.getSid();
         if (var2 != null) {
            return var2;
         }
      }

      return p.getId();
   }

   @JvmStatic
   fun `merge$savedKey`(kind: java.lang.String, id: java.lang.String): java.lang.String {
      return "$kind|${if (kind == "playlist") INSTANCE.normBrowse(id) else StringsKt.trim(id).toString()}";
   }

   @JvmStatic
   fun `buildSnapshot$put`(songs: LinkedHashMap<java.lang.String, SnapSong>, s: SavedSong) {
      var var10000: LinkedHashMap = songs;
      val var10001: java.lang.String = s.getId();
      val var10002: java.lang.String = s.getId();
      val var10003: java.lang.String = s.getTitle();
      val var10004: java.lang.String = s.getArtist();
      val var10005: java.lang.String = s.getArtistId();
      val var10006: java.lang.String = s.getAlbum();
      val var10007: java.lang.String = s.getAlbumId();
      val var10008: Int = s.getDuration();
      val var2: java.lang.CharSequence = s.getThumb();
      val var10009: java.lang.CharSequence;
      if (StringsKt.isBlank(var2)) {
         var10000 = songs;
         var10009 = null;
      } else {
         var10009 = var2;
      }

      var10000.putIfAbsent(var10001, new SnapSong(var10002, var10003, var10004, var10005, var10006, var10007, var10008, var10009 as java.lang.String));
   }

   @JvmStatic
   fun `merge$lambda$0`(`$local`: SyncLocal): HashMap {
      val var1: HashMap = new HashMap();
      val m: HashMap = var1;

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         m.putIfAbsent((`element$iv` as SavedSong).getId(), `element$iv` as SavedSong);
      }

      for (Object element$iv : $this$forEach$iv) {
         val `$this$forEach$ivx`: java.lang.Iterable;
         for (Object element$ivx : $this$forEach$ivx) {
            m.putIfAbsent((`element$ivx` as SavedSong).getId(), `element$ivx` as SavedSong);
         }
      }

      return var1;
   }

   @JvmStatic
   fun `merge$lambda$2`(`$local`: SyncLocal): HashMap {
      val var1: HashMap = new HashMap();
      val m: HashMap = var1;

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         m.putIfAbsent((`element$iv` as PlayEvent).getId(), `element$iv` as PlayEvent);
      }

      return var1;
   }

   @JvmStatic
   fun `merge$lambda$9$0`(a: java.lang.Long, b: java.lang.Long): java.lang.Long {
      return Math.min(a, b);
   }

   @JvmStatic
   fun `merge$lambda$9$1`(`$tmp0`: Function2, p0: Any, p1: Any): java.lang.Long {
      return `$tmp0`.invoke(p0, p1) as java.lang.Long;
   }
}
