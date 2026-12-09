package com.auralys.desktop

import androidx.compose.runtime.IntState
import androidx.compose.runtime.SnapshotIntStateKt
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import java.io.File
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.util.ArrayList
import java.util.HashMap
import java.util.HashSet
import java.util.LinkedHashMap
import java.util.Map.Entry
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.ScheduledFuture
import java.util.concurrent.TimeUnit
import java.util.concurrent.ConcurrentHashMap.KeySetView
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.LongCompanionObject
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.BooleanRef
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.builtins.BuiltinSerializersKt
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonKt

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Store.kt\ncom/auralys/desktop/Store\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,722:1\n78#2:723\n111#2,2:724\n85#3:726\n117#3,2:727\n1#4:729\n7859#5:730\n7859#5:853\n2199#6,2:731\n777#6:733\n873#6,2:734\n1745#6:736\n1820#6,3:737\n2091#6,3:740\n363#6,7:743\n363#6,7:750\n2091#6,3:757\n363#6,7:760\n777#6:767\n873#6,2:768\n3076#6,3:770\n1855#6,8:773\n1745#6:781\n1820#6,3:782\n777#6:785\n873#6,2:786\n777#6:788\n873#6,2:789\n1671#6:791\n1697#6,3:792\n1700#6,3:802\n1745#6:805\n1820#6,3:806\n1671#6:809\n1697#6,3:810\n1700#6,3:820\n1745#6:823\n1820#6,3:824\n1671#6:827\n1697#6,3:828\n1700#6,3:838\n1745#6:841\n1820#6,3:842\n1745#6:845\n1820#6,3:846\n296#6,2:849\n296#6,2:851\n2199#6,2:854\n1745#6:856\n1820#6,3:857\n2199#6,2:860\n2199#6,2:862\n2199#6,2:864\n2091#6,3:866\n832#6:869\n862#6,2:870\n832#6:872\n862#6,2:873\n2199#6,2:875\n460#7,7:795\n460#7,7:813\n460#7,7:831\n*S KotlinDebug\n*F\n+ 1 Store.kt\ncom/auralys/desktop/Store\n*L\n290#1:723\n290#1:724,2\n292#1:726\n292#1:727,2\n330#1:730\n592#1:853\n330#1:731,2\n369#1:733\n369#1:734,2\n369#1:736\n369#1:737,3\n377#1:740,3\n380#1:743,7\n416#1:750,7\n426#1:757,3\n429#1:760,7\n451#1:767\n451#1:768,2\n455#1:770,3\n471#1:773,8\n471#1:781\n471#1:782,3\n479#1:785\n479#1:786,2\n481#1:788\n481#1:789,2\n483#1:791\n483#1:792,3\n483#1:802,3\n485#1:805\n485#1:806,3\n490#1:809\n490#1:810,3\n490#1:820,3\n492#1:823\n492#1:824,3\n497#1:827\n497#1:828,3\n497#1:838,3\n498#1:841\n498#1:842,3\n509#1:845\n509#1:846,3\n517#1:849,2\n527#1:851,2\n592#1:854,2\n599#1:856\n599#1:857,3\n599#1:860,2\n702#1:862,2\n705#1:864,2\n408#1:866,3\n413#1:869\n413#1:870,2\n554#1:872\n554#1:873,2\n351#1:875,2\n483#1:795,7\n490#1:813,7\n497#1:831,7\n*E\n"])
public object Store {
   public final val dir: File = AppDirs.INSTANCE.getData()
   private final val json: Json = JsonKt.Json$default(null, Store::json$lambda$0, 1, null)
   private final val songs: KSerializer<List<SavedSong>> = BuiltinSerializersKt.ListSerializer(SavedSong.Companion.serializer())
   private final val playlistsSer: KSerializer<List<UserPlaylist>> = BuiltinSerializersKt.ListSerializer(UserPlaylist.Companion.serializer())
   private final val savedSer: KSerializer<List<SavedItem>> = BuiltinSerializersKt.ListSerializer(SavedItem.Companion.serializer())
   private final val eventsSer: KSerializer<List<PlayEvent>> = BuiltinSerializersKt.ListSerializer(PlayEvent.Companion.serializer())
   private final val downloadsSer: KSerializer<List<DownloadEntry>> = BuiltinSerializersKt.ListSerializer(DownloadEntry.Companion.serializer())
   private final val writer: ScheduledExecutorService = Executors.newSingleThreadScheduledExecutor(Store::writer$lambda$0)
   private final val pending: HashMap<String, ScheduledFuture<*>> = new HashMap()
   public final val liked: SnapshotStateList<SavedSong> = SnapshotStateKt.mutableStateListOf()
   public final val playlists: SnapshotStateList<UserPlaylist> = SnapshotStateKt.mutableStateListOf()
   public final val saved: SnapshotStateList<SavedItem> = SnapshotStateKt.mutableStateListOf()
   public final val events: SnapshotStateList<PlayEvent> = SnapshotStateKt.mutableStateListOf()
   public final val downloads: SnapshotStateList<DownloadEntry> = SnapshotStateKt.mutableStateListOf()
   public final val listeningDays: SnapshotStateList<Long> = SnapshotStateKt.mutableStateListOf()

   public final var eventRev: Int by SnapshotIntStateKt.mutableIntStateOf(0)
      public final get() {
         return (eventRev$delegate as IntState).getIntValue();
      }

      public final set(<set-?>) {
         eventRev$delegate.setIntValue(var1);
      }


   public final var settings: Settings by SnapshotStateKt.mutableStateOf$default(
      new Settings(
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
         -1,
         -1,
         -1,
         1023,
         null
      ),
      null,
      2,
      null
   )
      public final get() {
         return (settings$delegate as State).getValue() as Settings;
      }

      public final set(<set-?>) {
         settings$delegate.setValue(var1);
      }


   public const val MAX_EVENTS: Int = 15000

   public final val historyFull: Boolean
      public final get() {
         return events.size() >= 15000;
      }


   private final var startupNotice: String?
   private final val healthy: HashSet<String> = new HashSet()
   private final val backedUp: HashSet<String> = new HashSet()
   private final val damaged: ArrayList<String> = new ArrayList()
   private final val missingFiles: MutableSet<String>

   public final var onLiked: ((SongItem) -> Unit)?
      internal set

   private final val suppliers: HashMap<String, () -> String>
   private final val failedOnce: HashSet<String>

   public fun takeNotice(): String? {
      val var1: java.lang.String = startupNotice;
      startupNotice = null;
      return var1;
   }

   private fun <T> load(name: String, decode: (String) -> T): T? {
      val file: File = new File(dir, name);
      if (!file.exists()) {
         healthy.add(name);
         return null;
      } else {
         try {
            val var22: Any = decode.invoke(FilesKt.readText$default(file, null, 1, null));
            healthy.add(name);
            return (T)var22;
         } catch (var21: Exception) {
            Diag.INSTANCE.log("Data file $name is damaged: $var21");

            try {
               var var34: Unit;
               label56: {
                  Files.move(file.toPath(), new File(dir, "$name.damaged-${System.currentTimeMillis()}").toPath(), StandardCopyOption.REPLACE_EXISTING);
                  val var31: Array<File> = dir.listFiles(Store::load$lambda$1$0);
                  if (var31 != null) {
                     val var32: java.util.List = ArraysKt.sortedWith(var31, new Store$load$lambda$1$$inlined$sortedByDescending$1());
                     if (var32 != null && CollectionsKt.drop(var32, 3) != null) {
                        val var30: java.lang.Iterable;
                        for (Object element$iv : var30) {
                           (`element$iv` as File).delete();
                        }

                        var34 = Unit.INSTANCE;
                        break label56;
                     }
                  }

                  var34 = null;
               }

               val var23: Any = Result.constructor-impl(var34);
            } catch (var20: java.lang.Throwable) {
               val `$this$load_u24lambda_u243`: Any = Result.constructor-impl(ResultKt.createFailure(var20));
            }

            val backup: File = new File(dir, "$name.bak");

            var var24: Any;
            try {
               var24 = Result.constructor-impl(decode.invoke(FilesKt.readText$default(backup, null, 1, null)));
            } catch (var19: java.lang.Throwable) {
               var24 = Result.constructor-impl(ResultKt.createFailure(var19));
            }

            val restored: Any = if (Result.isFailure-impl(var24)) null else var24;
            damaged.add(name);
            if (restored != null) {
               healthy.add(name);
               Diag.INSTANCE.log("Data file $name was restored from its backup copy.");

               try {
                  var24 = Result.constructor-impl(Files.copy(backup.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING));
               } catch (var18: java.lang.Throwable) {
                  var24 = Result.constructor-impl(ResultKt.createFailure(var18));
               }
            }

            return (T)restored;
         }
      }
   }

   public fun checkDownloadFiles() {
      var `$this$map$iv`: java.lang.Iterable = downloads as java.lang.Iterable;
      var `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if (!new File((`item$iv$iv` as DownloadEntry).getFile()).isFile()) {
            `destination$iv$iv`.add(`item$iv$iv`);
         }
      }

      `$this$map$iv` = `destination$iv$iv` as java.util.List;
      `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(`destination$iv$iv` as java.util.List, 10));

      for (Object item$iv$iv : $this$filter$iv) {
         `destination$iv$iv`.add((var18 as DownloadEntry).getSong().getId());
      }

      val gone: java.util.List = `destination$iv$iv` as java.util.List;
      missingFiles.clear();
      missingFiles.addAll(gone);
      if (!gone.isEmpty()) {
         this.setEventRev(this.getEventRev() + 1);
      }
   }

   public fun isLiked(id: String): Boolean {
      val `$this$any$iv`: java.lang.Iterable = liked as java.lang.Iterable;
      var var10000: Boolean;
      if (liked as java.lang.Iterable is java.util.Collection && ((liked as java.lang.Iterable) as java.util.Collection).isEmpty()) {
         var10000 = false;
      } else {
         val var4: java.util.Iterator = `$this$any$iv`.iterator();

         while (true) {
            if (!var4.hasNext()) {
               var10000 = false;
               break;
            }

            if ((var4.next() as SavedSong).getId() == id) {
               var10000 = true;
               break;
            }
         }
      }

      return var10000;
   }

   public fun toggleLike(song: SongItem) {
      val `$this$indexOfFirst$iv`: java.util.List = liked as java.util.List;
      var `index$iv`: Int = 0;
      val var6: java.util.Iterator = `$this$indexOfFirst$iv`.iterator();

      var var10000: Int;
      while (true) {
         if (!var6.hasNext()) {
            var10000 = -1;
            break;
         }

         if ((var6.next() as SavedSong).getId() == song.getId()) {
            var10000 = `index$iv`;
            break;
         }

         `index$iv`++;
      }

      if (var10000 >= 0) {
         liked.remove(var10000);
      } else {
         liked.add(0, StoreKt.toSaved(song));
      }

      this.persist("liked.json", Store::toggleLike$lambda$1);
      if (var10000 < 0) {
         if (onLiked != null) {
            onLiked.invoke(song);
         }
      }
   }

   public fun createPlaylist(name: String, first: SongItem? = null): UserPlaylist {
      val var10000: java.lang.String = "pl-${System.currentTimeMillis()}";
      val var4: java.lang.CharSequence = StringsKt.trim(name).toString();
      val playlist: UserPlaylist = new UserPlaylist(
         var10000,
         (if (StringsKt.isBlank(var4)) "Playlist baru" else var4) as java.lang.String,
         CollectionsKt.listOfNotNull(if (first != null) StoreKt.toSaved(first) else null),
         0L,
         8,
         null
      );
      playlists.add(0, playlist);
      this.savePlaylists();
      return playlist;
   }

   public fun renamePlaylist(id: String, name: String) {
      this.editPlaylist(id, Store::renamePlaylist$lambda$0);
   }

   public fun deletePlaylist(id: String) {
      CollectionsKt.removeAll(playlists as java.util.List, Store::deletePlaylist$lambda$0);
      this.savePlaylists();
   }

   public fun addToPlaylist(id: String, song: SongItem): Boolean {
      val added: BooleanRef = new BooleanRef();
      this.editPlaylist(id, Store::addToPlaylist$lambda$0);
      return added.element;
   }

   public fun removeFromPlaylist(id: String, songId: String) {
      this.editPlaylist(id, Store::removeFromPlaylist$lambda$0);
   }

   private fun editPlaylist(id: String, change: (UserPlaylist) -> UserPlaylist) {
      val `$this$indexOfFirst$iv`: java.util.List = playlists as java.util.List;
      var `index$iv`: Int = 0;
      val var7: java.util.Iterator = `$this$indexOfFirst$iv`.iterator();

      var var10000: Int;
      while (true) {
         if (!var7.hasNext()) {
            var10000 = -1;
            break;
         }

         if ((var7.next() as UserPlaylist).getId() == id) {
            var10000 = `index$iv`;
            break;
         }

         `index$iv`++;
      }

      if (var10000 >= 0) {
         playlists.set(var10000, change.invoke(playlists.get(var10000)));
         this.savePlaylists();
      }
   }

   private fun savePlaylists() {
      this.persist("playlists.json", Store::savePlaylists$lambda$0);
   }

   public fun isSaved(kind: String, id: String): Boolean {
      val `$this$any$iv`: java.lang.Iterable = saved as java.lang.Iterable;
      var var10000: Boolean;
      if (saved as java.lang.Iterable is java.util.Collection && ((saved as java.lang.Iterable) as java.util.Collection).isEmpty()) {
         var10000 = false;
      } else {
         val var5: java.util.Iterator = `$this$any$iv`.iterator();

         while (true) {
            if (!var5.hasNext()) {
               var10000 = false;
               break;
            }

            val it: SavedItem = var5.next() as SavedItem;
            if (it.getKind() == kind && it.getId() == id) {
               var10000 = true;
               break;
            }
         }
      }

      return var10000;
   }

   public fun toggleSaved(item: SavedItem) {
      val `$this$indexOfFirst$iv`: java.util.List = saved as java.util.List;
      var `index$iv`: Int = 0;
      val var6: java.util.Iterator = `$this$indexOfFirst$iv`.iterator();

      var var10000: Int;
      while (true) {
         if (!var6.hasNext()) {
            var10000 = -1;
            break;
         }

         val it: SavedItem = var6.next() as SavedItem;
         if (it.getKind() == item.getKind() && it.getId() == item.getId()) {
            var10000 = `index$iv`;
            break;
         }

         `index$iv`++;
      }

      if (var10000 >= 0) {
         saved.remove(var10000);
      } else {
         saved.add(0, item);
      }

      this.persist("saved.json", Store::toggleSaved$lambda$1);
   }

   public fun addEvent(song: SongItem, listenedMs: Long) {
      if (this.getSettings().getSaveHistory()) {
         val var10000: SnapshotStateList = events;
         val var10004: java.lang.String = song.getId();
         val var10005: java.lang.String = song.getTitle();
         val var10006: java.lang.String = ComponentsKt.artistsOf(song);
         val var10007: java.lang.String = song.getThumbnail();
         val var10008: Long = System.currentTimeMillis();
         val var10010: Artist = CollectionsKt.firstOrNull(song.getArtists()) as Artist;
         var10000.add(0, new PlayEvent(var10004, var10005, var10006, var10007, var10008, listenedMs, if (var10010 != null) var10010.getId() else null));

         while (events.size() > 15000) {
            events.remove(CollectionsKt.getLastIndex(events as java.util.List));
         }

         val today: Long = Streaks.INSTANCE.dayOf(System.currentTimeMillis());
         if (!listeningDays.contains(today)) {
            listeningDays.add(today);
            this.persist("days.json", Store::addEvent$lambda$0);
         }

         this.setEventRev(this.getEventRev() + 1);
         this.persist("events.json", Store::addEvent$lambda$1);
         Streaks.INSTANCE.refreshRecovery();
      }
   }

   public fun playMillisOn(day: Long): Long {
      var `$this$filter$iv`: java.lang.Iterable = events as java.lang.Iterable;
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if (Streaks.INSTANCE.dayOf((var9 as PlayEvent).getAt()) == day) {
            `destination$iv$iv`.add(var9);
         }
      }

      `$this$filter$iv` = `destination$iv$iv` as java.util.List;
      var var17: Long = 0L;

      for (Object var19 : $this$filter$iv) {
         var17 += (var19 as PlayEvent).getMs();
      }

      return var17;
   }

   public fun pruneEvents(before: Long) {
      val `$this$none$iv`: java.lang.Iterable = events as java.lang.Iterable;
      var var10000: Boolean;
      if (events as java.lang.Iterable is java.util.Collection && ((events as java.lang.Iterable) as java.util.Collection).isEmpty()) {
         var10000 = true;
      } else {
         label39: {
            for (Object element$iv : $this$none$iv) {
               if ((`element$iv` as PlayEvent).getAt() < before) {
                  var10000 = false;
                  break label39;
               }
            }

            var10000 = true;
         }
      }

      if (!var10000) {
         CollectionsKt.removeAll(events as java.util.List, Store::pruneEvents$lambda$1);
         this.setEventRev(this.getEventRev() + 1);
         this.persist("events.json", Store::pruneEvents$lambda$2);
      }
   }

   public fun clearHistory() {
      events.clear();
      listeningDays.clear();
      this.setEventRev(this.getEventRev() + 1);
      this.persist("events.json", Store::clearHistory$lambda$0);
      this.persist("days.json", Store::clearHistory$lambda$1);
   }

   public fun recentSongs(limit: Int = 200): List<SavedSong> {
      var `$this$map$iv`: java.lang.Iterable = events as java.lang.Iterable;
      val `$this$mapTo$iv$iv`: HashSet = new HashSet();
      val `destination$iv$iv`: ArrayList = new ArrayList();

      for (Object e$iv : $this$distinctBy$iv) {
         if (`$this$mapTo$iv$iv`.add((`e$iv` as PlayEvent).getId())) {
            `destination$iv$iv`.add(`e$iv`);
         }
      }

      `$this$map$iv` = CollectionsKt.take(`destination$iv$iv`, limit);
      val var14: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

      for (Object item$iv$iv : $this$distinctBy$iv) {
         var14.add(
            new SavedSong(
               (var18 as PlayEvent).getId(),
               (var18 as PlayEvent).getTitle(),
               (var18 as PlayEvent).getArtist(),
               (var18 as PlayEvent).getThumb(),
               null,
               (var18 as PlayEvent).getArtistId(),
               null,
               null,
               192,
               null
            )
         );
      }

      return var14 as MutableList<SavedSong>;
   }

   public fun stats(days: Int?, year: Int? = null, top: Int = 8): Stats {
      val zone: ZoneId = ZoneId.systemDefault();
      val today: LocalDate = LocalDate.now(zone);
      var var190: java.util.List;
      if (year != null) {
         val bySong: java.lang.Iterable = events as java.lang.Iterable;
         val topArtists: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            label155: {
               val var10000: Int = stats$dayOf(zone, (last14 as PlayEvent).getAt()).getYear();
               if (year != null) {
                  if (var10000 == year) {
                     var189 = true;
                     break label155;
                  }
               }

               var189 = false;
            }

            if (var189) {
               topArtists.add(last14);
            }
         }

         var190 = topArtists as java.util.List;
      } else if (days == null) {
         var190 = events.toList();
      } else {
         val var82: java.lang.Iterable = events as java.lang.Iterable;
         val var90: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$filter$iv) {
            if (stats$dayOf(zone, (var105 as PlayEvent).getAt()).isAfter(today.minusDays((long)days.intValue()))) {
               var90.add(var105);
            }
         }

         var190 = var90 as java.util.List;
      }

      val var85: java.lang.Iterable = var190;
      val var95: java.util.Map = new LinkedHashMap();

      for (Object element$iv$ivx : $this$groupBy$iv) {
         val `destination$iv$iv`: Any = (`element$iv$ivx` as PlayEvent).getId();
         val it: Any = var95.get(`destination$iv$iv`);
         val var191: Any;
         if (it == null) {
            val var163: Any = new ArrayList();
            var95.put(`destination$iv$iv`, var163);
            var191 = var163;
         } else {
            var191 = it;
         }

         (var191 as java.util.List).add(`element$iv$ivx`);
      }

      val var87: java.lang.Iterable = var95.values();
      val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var87, 10));

      for (Object item$iv$iv : $this$map$iv) {
         val var129: java.util.List = var123 as java.util.List;
         val `$i$f$mapTo`: PlayEvent = CollectionsKt.first(var123 as java.util.List) as PlayEvent;
         val var192: java.lang.String = `$i$f$mapTo`.getId();
         val var10001: java.lang.String = `$i$f$mapTo`.getTitle();
         val var10002: java.lang.String = `$i$f$mapTo`.getArtist();
         val var10003: java.lang.String = `$i$f$mapTo`.getThumb();
         val var10004: Int = var129.size();
         val it: java.lang.Iterable = var129;
         var `answer$iv$iv$iv`: Long = 0L;

         for (Object var30 : it) {
            `answer$iv$iv$iv` += (var30 as PlayEvent).getMs();
         }

         `destination$iv$ivx`.add(new Ranked(var192, var10001, var10002, var10003, var10004, `answer$iv$iv$iv` / (long)'\uea60'));
      }

      val var86: java.util.List = CollectionsKt.take(
         CollectionsKt.sortedWith(
            `destination$iv$ivx` as java.util.List, new Store$stats$$inlined$thenByDescending$1(new Store$stats$$inlined$compareByDescending$1())
         ),
         top
      );
      val `$this$groupBy$ivx`: java.lang.Iterable = var190;
      val `destination$iv$ivxx`: java.util.Map = new LinkedHashMap();

      for (Object element$iv$ivx : $this$groupBy$ivx) {
         val var134: PlayEvent = `element$iv$ivx` as PlayEvent;
         var var194: java.lang.String = (`element$iv$ivx` as PlayEvent).getArtistId();
         if (var194 == null) {
            var194 = StringsKt.substringBefore$default(var134.getArtist(), ", ", null, 2, null);
         }

         val var170: Any = `destination$iv$ivxx`.get(var194);
         val var195: Any;
         if (var170 == null) {
            val var174: Any = new ArrayList();
            `destination$iv$ivxx`.put(var194, var174);
            var195 = var174;
         } else {
            var195 = var170;
         }

         (var195 as java.util.List).add(`element$iv$ivx`);
      }

      val `$this$map$ivx`: java.lang.Iterable = `destination$iv$ivxx`.entrySet();
      val `destination$iv$ivxxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$ivx`, 10));

      for (Object item$iv$iv : $this$map$ivx) {
         val var154: java.lang.String = (var136 as Entry).getKey() as java.lang.String;
         val var160: java.util.List = (var136 as Entry).getValue() as java.util.List;
         val var166: java.lang.String = StringsKt.substringBefore$default((CollectionsKt.first(var160) as PlayEvent).getArtist(), ", ", null, 2, null);
         val var202: java.lang.String = "${var160.size()} putar";
         val var204: java.lang.String = (CollectionsKt.first(var160) as PlayEvent).getThumb();
         val var205: Int = var160.size();
         val var171: java.lang.Iterable = var160;
         var var184: Long = 0L;

         for (Object var186 : var171) {
            var184 += (var186 as PlayEvent).getMs();
         }

         `destination$iv$ivxxx`.add(new Ranked(var154, var166, var202, var204, var205, var184 / (long)'\uea60'));
      }

      val var93: java.util.List = CollectionsKt.take(
         CollectionsKt.sortedWith(
            `destination$iv$ivxxx` as java.util.List, new Store$stats$$inlined$thenByDescending$2(new Store$stats$$inlined$compareByDescending$2())
         ),
         Math.max(6, top)
      );
      val var99: ListeningStreak = Streaks.compute$default(Streaks.INSTANCE, 0L, 1, null);
      val `$this$groupBy$ivxx`: java.lang.Iterable = events as java.lang.Iterable;
      val `destination$iv$ivxxxx`: java.util.Map = new LinkedHashMap();

      for (Object element$iv$ivx : $this$groupBy$ivxx) {
         val var167: Any = stats$dayOf(zone, (`element$iv$ivx` as PlayEvent).getAt());
         val var178: Any = `destination$iv$ivxxxx`.get(var167);
         val var197: Any;
         if (var178 == null) {
            val var181: Any = new ArrayList();
            `destination$iv$ivxxxx`.put(var167, var181);
            var197 = var181;
         } else {
            var197 = var178;
         }

         (var197 as java.util.List).add(`element$iv$ivx`);
      }

      val var104: java.util.Map = `destination$iv$ivxxxx`;
      val `$this$map$ivxx`: java.lang.Iterable = RangesKt.downTo(13, 0) as java.lang.Iterable;
      var `destination$iv$ivxxxxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$ivxx`, 10));
      val var150: java.util.Iterator = `$this$map$ivxx`.iterator();

      while (var150.hasNext()) {
         var190 = var104.get(today.minusDays((long)(var150 as IntIterator).nextInt())) as java.util.List;
         val var199: Int;
         if (var190 == null) {
            var199 = 0;
         } else {
            val var172: java.lang.Iterable = var190;
            var var176: Long = 0L;

            for (Object var182 : var172) {
               var176 += (var182 as PlayEvent).getMs();
            }

            var199 = (int)(var176 / '\uea60');
         }

         `destination$iv$ivxxxxx`.add(var199);
      }

      val var110: java.util.List = `destination$iv$ivxxxxx` as java.util.List;
      val var118: java.lang.Iterable = var190;
      var var127: Long = 0L;

      for (Object var145 : var118) {
         var127 += (var145 as PlayEvent).getMs();
      }

      val var200: Long = var127 / '\uea60';
      val var201: Int = var190.size();
      val var203: Int = var95.size();
      val var10005: Int = var99.getCurrent();
      val var10006: Int = var99.getLongest();
      val var10007: Boolean = var99.getLit();
      val var119: java.lang.Iterable = var190;
      `destination$iv$ivxxxxx` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var190, 10));

      for (Object item$iv$iv : var119) {
         `destination$iv$ivxxxxx`.add(stats$dayOf(zone, (var158 as PlayEvent).getAt()));
      }

      return new Stats(
         var200,
         var201,
         var203,
         var86,
         var93,
         var10005,
         var10006,
         var10007,
         var110,
         CollectionsKt.toSet(`destination$iv$ivxxxxx` as java.util.List).size(),
         `destination$iv$ivxx`.size()
      );
   }

   public fun downloadFor(id: String): DownloadEntry? {
      val var10000: DownloadEntry;
      if (missingFiles.contains(id)) {
         var10000 = null;
      } else {
         val var4: java.util.Iterator = (downloads as java.lang.Iterable).iterator();

         while (true) {
            if (!var4.hasNext()) {
               var8 = null;
               break;
            }

            val `element$iv`: Any = var4.next();
            if ((`element$iv` as DownloadEntry).getSong().getId() == id) {
               var8 = `element$iv`;
               break;
            }
         }

         var10000 = var8 as DownloadEntry;
      }

      return var10000;
   }

   public fun addDownload(entry: DownloadEntry) {
      missingFiles.remove(entry.getSong().getId());
      CollectionsKt.removeAll(downloads as java.util.List, Store::addDownload$lambda$0);
      downloads.add(0, entry);
      this.persist("downloads.json", Store::addDownload$lambda$1);
   }

   public fun removeDownload(id: String) {
      val var4: java.util.Iterator = (downloads as java.lang.Iterable).iterator();

      var var10000: Any;
      while (true) {
         if (var4.hasNext()) {
            val `element$iv`: Any = var4.next();
            if (!((`element$iv` as DownloadEntry).getSong().getId() == id)) {
               continue;
            }

            var10000 = `element$iv`;
            break;
         }

         var10000 = null;
         break;
      }

      var10000 = var10000 as DownloadEntry;
      if (var10000 as DownloadEntry != null) {
         val var9: DownloadEntry = (DownloadEntry)var10000;
         val var11: Store = INSTANCE;

         var var12: Any;
         try {
            var12 = Result.constructor-impl(new File(var9.getFile()).delete());
         } catch (var8: java.lang.Throwable) {
            var12 = Result.constructor-impl(ResultKt.createFailure(var8));
         }

         Result.box-impl(var12);
      }

      CollectionsKt.removeAll(downloads as java.util.List, Store::removeDownload$lambda$2);
      missingFiles.remove(id);
      this.persist("downloads.json", Store::removeDownload$lambda$3);
   }

   public fun update(block: (Settings) -> Settings) {
      this.setSettings(block.invoke(this.getSettings()) as Settings);
      this.persist("settings.json", Store::update$lambda$0);
   }

   public fun setAppearance(appearance: Appearance) {
      var var10000: Boolean;
      switch (Store.WhenMappings.$EnumSwitchMapping$0[appearance.ordinal()]) {
         case 1:
            var10000 = true;
            break;
         case 2:
            var10000 = false;
            break;
         case 3:
            var10000 = SystemTheme.INSTANCE.getDark();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      this.update(Store::setAppearance$lambda$0);
   }

   public fun rememberSearch(query: String) {
      val q: java.lang.String = StringsKt.trim(query).toString();
      if (q.length() != 0) {
         this.update(Store::rememberSearch$lambda$0);
      }
   }

   public fun syncCommit(likedChanged: Boolean, playlistsChanged: Boolean, savedChanged: Boolean, eventsChanged: Boolean, daysChanged: Boolean) {
      if (likedChanged) {
         this.persist("liked.json", Store::syncCommit$lambda$0);
      }

      if (playlistsChanged) {
         this.savePlaylists();
      }

      if (savedChanged) {
         this.persist("saved.json", Store::syncCommit$lambda$1);
      }

      if (eventsChanged) {
         this.setEventRev(this.getEventRev() + 1);
         this.persist("events.json", Store::syncCommit$lambda$2);
      }

      if (daysChanged) {
         this.persist("days.json", Store::syncCommit$lambda$3);
      }

      if (eventsChanged || daysChanged) {
         val var10: Store = this;

         try {
            var var11: Store = var10;
            Streaks.INSTANCE.refreshRecovery();
            var11 = (Store)Result.constructor-impl(Unit.INSTANCE);
         } catch (var9: java.lang.Throwable) {
            val `$this$syncCommit_u24lambda_u244`: Any = Result.constructor-impl(ResultKt.createFailure(var9));
         }
      }
   }

   public fun exportTo(file: File) {
      SafeFile.INSTANCE
         .write(
            file,
            json.encodeToString(
               Backup.Companion.serializer() as SerializationStrategy,
               new Backup(
                  Settings.copy$default(
                     this.getSettings(),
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
                     -9,
                     -1,
                     -1,
                     1023,
                     null
                  ),
                  liked.toList(),
                  playlists.toList(),
                  saved.toList(),
                  events.toList(),
                  listeningDays.toList()
               )
            )
         );
   }

   public fun peekBackup(file: File): com.auralys.desktop.Store.BackupInfo {
      val backup: Backup = json.decodeFromString(Backup.Companion.serializer() as DeserializationStrategy, FilesKt.readText$default(file, null, 1, null)) as Backup;
      return new Store.BackupInfo(backup.getLiked().size(), backup.getPlaylists().size(), backup.getSaved().size(), backup.getEvents().size());
   }

   public fun importFrom(file: File) {
      val backup: Backup = json.decodeFromString(Backup.Companion.serializer() as DeserializationStrategy, FilesKt.readText$default(file, null, 1, null)) as Backup;
      val `$this$forEach$iv`: Store = this;

      try {
         var var36: Unit;
         label47: {
            `$this$forEach$iv`.exportTo(new File(dir, "before-import-${System.currentTimeMillis()}.json"));
            val var10000: Array<File> = dir.listFiles(Store::importFrom$lambda$0$0);
            if (var10000 != null) {
               val var34: java.util.List = ArraysKt.sortedWith(var10000, new Store$importFrom$lambda$0$$inlined$sortedByDescending$1());
               if (var34 != null && CollectionsKt.drop(var34, 3) != null) {
                  val var26: java.lang.Iterable;
                  for (Object element$iv : var26) {
                     (it as File).delete();
                  }

                  var36 = Unit.INSTANCE;
                  break label47;
               }
            }

            var36 = null;
         }

         val var20: Any = Result.constructor-impl(var36);
      } catch (var15: java.lang.Throwable) {
         val `$i$f$forEach`: Any = Result.constructor-impl(ResultKt.createFailure(var15));
      }

      liked.clear();
      liked.addAll(backup.getLiked());
      playlists.clear();
      playlists.addAll(backup.getPlaylists());
      saved.clear();
      saved.addAll(backup.getSaved());
      events.clear();
      events.addAll(CollectionsKt.take(backup.getEvents(), 15000));
      listeningDays.clear();
      val var37: java.util.Collection = backup.getDays();
      val var16: java.lang.Iterable = backup.getEvents();
      val var24: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10));

      for (Object item$iv$iv : var16) {
         var24.add(Streaks.INSTANCE.dayOf((var30 as PlayEvent).getAt()));
      }

      for (Object element$iv : var17) {
         listeningDays.add((var25 as java.lang.Number).longValue());
      }

      this.setEventRev(this.getEventRev() + 1);
      this.update(Store::importFrom$lambda$3);
      this.persist("liked.json", Store::importFrom$lambda$4);
      this.savePlaylists();
      this.persist("saved.json", Store::importFrom$lambda$5);
      this.persist("events.json", Store::importFrom$lambda$6);
      this.persist("days.json", Store::importFrom$lambda$7);
   }

   @Synchronized
   private fun persist(name: String, text: () -> String) {
      suppliers.put(name, text);
      val var10000: ScheduledFuture = pending.get(name);
      if (var10000 != null) {
         var10000.cancel(false);
      }

      pending.put(name, writer.schedule(Store::persist$lambda$0, 350L, TimeUnit.MILLISECONDS));
   }

   private fun writeNow(name: String) {
      val var10000: Function0;
      synchronized (this) {
         pending.remove(name);
         var10000 = suppliers.remove(name);
      }

      if (var10000 != null) {
         val text: Function0 = var10000;
         val file: File = new File(dir, name);

         try {
            if (healthy.contains(name) && backedUp.add(name) && file.isFile()) {
               val var4: Store = this;

               try {
                  var var13: Store = var4;
                  var13 = (Store)Result.constructor-impl(Files.copy(file.toPath(), new File(dir, "$name.bak").toPath(), StandardCopyOption.REPLACE_EXISTING));
               } catch (var8: java.lang.Throwable) {
                  val var12: Any = Result.constructor-impl(ResultKt.createFailure(var8));
               }
            }

            SafeFile.INSTANCE.write(file, text.invoke() as java.lang.String);
            healthy.add(name);
         } catch (var10: Exception) {
            if (failedOnce.add(name)) {
               Diag.INSTANCE.log("Could not save $name: $var10");
               startupNotice = "Data tidak bisa disimpan ke disk (${Errors.INSTANCE.friendly(var10, "menyimpan")}). Perubahan terbaru bisa hilang.";
            }
         }
      }
   }

   public fun flush() {
      synchronized (this) {
         val var4: java.lang.Iterable;
         for (Object element$iv : var4) {
            (var7 as ScheduledFuture).cancel(false);
         }

         val var23: java.util.Set = suppliers.keySet();
         CollectionsKt.toList(var23);
      }

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val var21: java.lang.String = var20 as java.lang.String;
         val var25: Store = INSTANCE;
         var25.writeNow(var21);
      }

      val var12: Store = this;

      try {
         var var16: Store = var12;
         var16 = (Store)Result.constructor-impl(writer.submit(Store::flush$lambda$2$0).get(3L, TimeUnit.SECONDS));
      } catch (var10: java.lang.Throwable) {
         val var15: Any = Result.constructor-impl(ResultKt.createFailure(var10));
      }
   }

   @JvmStatic
   fun `stats$dayOf`(zone: ZoneId, at: Long): LocalDate {
      return Instant.ofEpochMilli(at).atZone(zone).toLocalDate();
   }

   @JvmStatic
   fun JsonBuilder.`json$lambda$0`(): Unit {
      `$this$Json`.setIgnoreUnknownKeys(true);
      `$this$Json`.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `writer$lambda$0`(r: Runnable): Thread {
      val var1: Thread = new Thread(r, "auralys-store");
      var1.setDaemon(true);
      return var1;
   }

   @JvmStatic
   fun `load$lambda$1$0`(`$name`: java.lang.String, f: File): Boolean {
      val var10000: java.lang.String = f.getName();
      return StringsKt.startsWith$default(var10000, "$`$name`.damaged-", false, 2, null);
   }

   @JvmStatic
   fun `_init_$lambda$0`(it: java.lang.String): java.util.List {
      return json.decodeFromString(songs as DeserializationStrategy, it) as java.util.List;
   }

   @JvmStatic
   fun `_init_$lambda$2`(it: java.lang.String): java.util.List {
      return json.decodeFromString(playlistsSer as DeserializationStrategy, it) as java.util.List;
   }

   @JvmStatic
   fun `_init_$lambda$4`(it: java.lang.String): java.util.List {
      return json.decodeFromString(savedSer as DeserializationStrategy, it) as java.util.List;
   }

   @JvmStatic
   fun `_init_$lambda$6`(it: java.lang.String): java.util.List {
      return json.decodeFromString(eventsSer as DeserializationStrategy, it) as java.util.List;
   }

   @JvmStatic
   fun `_init_$lambda$8`(it: java.lang.String): java.util.List {
      return json.decodeFromString(
         BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(LongCompanionObject.INSTANCE)) as DeserializationStrategy, it
      ) as java.util.List;
   }

   @JvmStatic
   fun `_init_$lambda$11`(it: java.lang.String): java.util.List {
      return json.decodeFromString(downloadsSer as DeserializationStrategy, it) as java.util.List;
   }

   @JvmStatic
   fun `_init_$lambda$13`(it: java.lang.String): Settings {
      return json.decodeFromString(Settings.Companion.serializer() as DeserializationStrategy, it) as Settings;
   }

   @JvmStatic
   fun `_init_$lambda$14`(it: java.lang.String): java.lang.CharSequence {
      return StringsKt.removeSuffix(it, ".json");
   }

   @JvmStatic
   fun `toggleLike$lambda$1`(): java.lang.String {
      return json.encodeToString(songs as SerializationStrategy, liked.toList());
   }

   @JvmStatic
   fun `renamePlaylist$lambda$0`(`$name`: java.lang.String, it: UserPlaylist): UserPlaylist {
      var var10000: UserPlaylist = it;
      var var10001: Any = null;
      val var2: java.lang.CharSequence = StringsKt.trim(`$name`).toString();
      val var10002: Any;
      if (StringsKt.isBlank(var2)) {
         val var6: java.lang.String = it.getName();
         var10000 = it;
         var10001 = null;
         var10002 = var6;
      } else {
         var10002 = var2;
      }

      return UserPlaylist.copy$default(var10000, (java.lang.String)var10001, var10002 as java.lang.String, null, 0L, 13, null);
   }

   @JvmStatic
   fun `deletePlaylist$lambda$0`(`$id`: java.lang.String, it: UserPlaylist): Boolean {
      return it.getId() == `$id`;
   }

   @JvmStatic
   fun `addToPlaylist$lambda$0`(`$song`: SongItem, `$added`: BooleanRef, p: UserPlaylist): UserPlaylist {
      val `$this$any$iv`: java.lang.Iterable = p.getSongs();
      var var10000: Boolean;
      if (`$this$any$iv` is java.util.Collection && (`$this$any$iv` as java.util.Collection).isEmpty()) {
         var10000 = false;
      } else {
         val var5: java.util.Iterator = `$this$any$iv`.iterator();

         while (true) {
            if (!var5.hasNext()) {
               var10000 = false;
               break;
            }

            if ((var5.next() as SavedSong).getId() == `$song`.getId()) {
               var10000 = true;
               break;
            }
         }
      }

      val var11: UserPlaylist;
      if (var10000) {
         var11 = p;
      } else {
         val var9: UserPlaylist = UserPlaylist.copy$default(p, null, null, CollectionsKt.plus(p.getSongs(), StoreKt.toSaved(`$song`)), 0L, 11, null);
         `$added`.element = true;
         var11 = var9;
      }

      return var11;
   }

   @JvmStatic
   fun `removeFromPlaylist$lambda$0`(`$songId`: java.lang.String, p: UserPlaylist): UserPlaylist {
      val `$this$filterNot$iv`: java.lang.Iterable = p.getSongs();
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filterNot$iv) {
         if (!((`element$iv$iv` as SavedSong).getId() == `$songId`)) {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

      return UserPlaylist.copy$default(p, null, null, `destination$iv$iv` as java.util.List, 0L, 11, null);
   }

   @JvmStatic
   fun `savePlaylists$lambda$0`(): java.lang.String {
      return json.encodeToString(playlistsSer as SerializationStrategy, playlists.toList());
   }

   @JvmStatic
   fun `toggleSaved$lambda$1`(): java.lang.String {
      return json.encodeToString(savedSer as SerializationStrategy, saved.toList());
   }

   @JvmStatic
   fun `addEvent$lambda$0`(): java.lang.String {
      return json.encodeToString(
         BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(LongCompanionObject.INSTANCE)) as SerializationStrategy, listeningDays.toList()
      );
   }

   @JvmStatic
   fun `addEvent$lambda$1`(): java.lang.String {
      return json.encodeToString(eventsSer as SerializationStrategy, events.toList());
   }

   @JvmStatic
   fun `pruneEvents$lambda$1`(`$before`: Long, it: PlayEvent): Boolean {
      return it.getAt() < `$before`;
   }

   @JvmStatic
   fun `pruneEvents$lambda$2`(): java.lang.String {
      return json.encodeToString(eventsSer as SerializationStrategy, events.toList());
   }

   @JvmStatic
   fun `clearHistory$lambda$0`(): java.lang.String {
      return "[]";
   }

   @JvmStatic
   fun `clearHistory$lambda$1`(): java.lang.String {
      return "[]";
   }

   @JvmStatic
   fun `addDownload$lambda$0`(`$entry`: DownloadEntry, it: DownloadEntry): Boolean {
      return it.getSong().getId() == `$entry`.getSong().getId();
   }

   @JvmStatic
   fun `addDownload$lambda$1`(): java.lang.String {
      return json.encodeToString(downloadsSer as SerializationStrategy, downloads.toList());
   }

   @JvmStatic
   fun `removeDownload$lambda$2`(`$id`: java.lang.String, it: DownloadEntry): Boolean {
      return it.getSong().getId() == `$id`;
   }

   @JvmStatic
   fun `removeDownload$lambda$3`(): java.lang.String {
      return json.encodeToString(downloadsSer as SerializationStrategy, downloads.toList());
   }

   @JvmStatic
   fun `update$lambda$0`(): java.lang.String {
      return json.encodeToString(Settings.Companion.serializer() as SerializationStrategy, INSTANCE.getSettings());
   }

   @JvmStatic
   fun `setAppearance$lambda$0`(`$appearance`: Appearance, `$dark`: Boolean, it: Settings): Settings {
      return Settings.copy$default(
         it,
         Appearances.INSTANCE.legacySkin(`$dark`),
         `$appearance`.name(),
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
         -4,
         -1,
         -1,
         1023,
         null
      );
   }

   @JvmStatic
   fun `rememberSearch$lambda$0`(`$q`: java.lang.String, it: Settings): Settings {
      val var10022: java.util.Collection = CollectionsKt.listOf(`$q`);
      val `$this$filterNot$iv`: java.lang.Iterable = it.getRecentSearches();
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filterNot$iv) {
         if (!StringsKt.equals(`element$iv$iv` as java.lang.String, `$q`, true)) {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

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
         CollectionsKt.take(CollectionsKt.plus(var10022, `destination$iv$iv` as java.util.List), 12),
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
         -2097153,
         -1,
         -1,
         1023,
         null
      );
   }

   @JvmStatic
   fun `syncCommit$lambda$0`(): java.lang.String {
      return json.encodeToString(songs as SerializationStrategy, liked.toList());
   }

   @JvmStatic
   fun `syncCommit$lambda$1`(): java.lang.String {
      return json.encodeToString(savedSer as SerializationStrategy, saved.toList());
   }

   @JvmStatic
   fun `syncCommit$lambda$2`(): java.lang.String {
      return json.encodeToString(eventsSer as SerializationStrategy, events.toList());
   }

   @JvmStatic
   fun `syncCommit$lambda$3`(): java.lang.String {
      return json.encodeToString(
         BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(LongCompanionObject.INSTANCE)) as SerializationStrategy, listeningDays.toList()
      );
   }

   @JvmStatic
   fun `importFrom$lambda$0$0`(f: File): Boolean {
      val var10000: java.lang.String = f.getName();
      return StringsKt.startsWith$default(var10000, "before-import-", false, 2, null);
   }

   @JvmStatic
   fun `importFrom$lambda$3`(`$backup`: Backup, now: Settings): Settings {
      return Settings.copy$default(
         Appearances.INSTANCE.migrate(`$backup`.getSettings()),
         null,
         null,
         0.0F,
         now.getVisitorData(),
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
         now.getDownloadDir(),
         0,
         false,
         null,
         false,
         false,
         now.getHardwareTuned(),
         now.getPerf(),
         now.getPerfAuto(),
         now.getZoom(),
         now.getMediaKeys(),
         now.getGlobalHotkeys(),
         now.getTrayIcon(),
         now.getCloseToTray(),
         now.getStartMinimized(),
         now.getKeepAwake(),
         now.getThumbBar(),
         now.getPerfLowered(),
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
         now.getClearCacheOnExit(),
         false,
         0,
         false,
         now.getAlwaysOnTop(),
         now.getIsland(),
         now.getIslandStyle(),
         now.getIslandOpen(),
         now.getIslandFloat(),
         now.getIslandSize(),
         now.getIslandScreen(),
         now.getIslandHideApp(),
         now.getIslandHideFull(),
         now.getIslandTheme(),
         now.getIslandCover(),
         now.getIslandSpin(),
         now.getIslandSizePct(),
         now.getIslandTop(),
         now.getIslandFlare(),
         now.getIslandOpacity(),
         now.getIslandOpenMs(),
         now.getIslandCloseMs(),
         now.getIslandPauseHide(),
         now.getIslandShowCover(),
         now.getIslandShowArtist(),
         now.getIslandShowProgress(),
         now.getIslandShowLyric(),
         now.getIslandShowHeart(),
         now.getIslandShowBars(),
         now.getIslandShowDots(),
         now.getIslandBars(),
         now.getIslandProgress(),
         now.getIslandAccent(),
         now.getIslandAnim(),
         now.getIslandToastSong(),
         now.getIslandToastVolume(),
         now.getIslandToastSync(),
         now.getIslandToastDownload(),
         now.getIslandToastSleep(),
         now.getIslandClickLeft(),
         now.getIslandClickMid(),
         now.getIslandWheel(),
         now.getIslandOnlyPlaying(),
         264241143,
         2147483392,
         7,
         0,
         null
      );
   }

   @JvmStatic
   fun `importFrom$lambda$4`(): java.lang.String {
      return json.encodeToString(songs as SerializationStrategy, liked.toList());
   }

   @JvmStatic
   fun `importFrom$lambda$5`(): java.lang.String {
      return json.encodeToString(savedSer as SerializationStrategy, saved.toList());
   }

   @JvmStatic
   fun `importFrom$lambda$6`(): java.lang.String {
      return json.encodeToString(eventsSer as SerializationStrategy, events.toList());
   }

   @JvmStatic
   fun `importFrom$lambda$7`(): java.lang.String {
      return json.encodeToString(
         BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(LongCompanionObject.INSTANCE)) as SerializationStrategy, listeningDays.toList()
      );
   }

   @JvmStatic
   fun `persist$lambda$0`(`$name`: java.lang.String) {
      INSTANCE.writeNow(`$name`);
   }

   @JvmStatic
   fun `flush$lambda$2$0`() {
   }

   @JvmStatic
   fun {
      var var10000: java.util.List = INSTANCE.load("liked.json", Store::_init_$lambda$0);
      if (var10000 != null) {
         liked.addAll(var10000);
      }

      var10000 = INSTANCE.load("playlists.json", Store::_init_$lambda$2);
      if (var10000 != null) {
         playlists.addAll(var10000);
      }

      var10000 = INSTANCE.load("saved.json", Store::_init_$lambda$4);
      if (var10000 != null) {
         saved.addAll(var10000);
      }

      var10000 = INSTANCE.load("events.json", Store::_init_$lambda$6);
      if (var10000 != null) {
         events.addAll(var10000);
      }

      var10000 = INSTANCE.load("days.json", Store::_init_$lambda$8);
      if (var10000 != null) {
         listeningDays.addAll(var10000);
      }

      val loadedSettings: java.lang.Iterable;
      for (Object element$iv : loadedSettings) {
         val d: Long = Streaks.INSTANCE.dayOf((var20 as PlayEvent).getAt());
         if (!listeningDays.contains(d)) {
            listeningDays.add(d);
         }
      }

      CollectionsKt.sort(listeningDays as java.util.List);
      var10000 = INSTANCE.load("downloads.json", Store::_init_$lambda$11);
      if (var10000 != null) {
         downloads.addAll(var10000);
      }

      INSTANCE.setSettings(Appearances.INSTANCE.initial(INSTANCE.load("settings.json", Store::_init_$lambda$13)));
      if (!damaged.isEmpty()) {
         startupNotice = "Sebagian data tersimpan rusak (${CollectionsKt.joinToString$default(
            damaged, null, null, null, 0, null, Store::_init_$lambda$14, 31, null
         )}). Yang bisa dipulihkan dari cadangan sudah dipulihkan; file rusak disimpan di folder data.";
      }

      val var27: KeySetView = ConcurrentHashMap.newKeySet();
      missingFiles = var27;
      suppliers = new HashMap<>();
      failedOnce = new HashSet<>();
   }

   @StabilityInferred(parameters = 1)
   public class BackupInfo(liked: Int, playlists: Int, saved: Int, plays: Int) {
      public final val liked: Int
      public final val playlists: Int
      public final val saved: Int
      public final val plays: Int

      init {
         this.liked = liked;
         this.playlists = playlists;
         this.saved = saved;
         this.plays = plays;
      }
   }
}
