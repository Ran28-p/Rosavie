
package com.auralys.desktop

import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import java.io.File
import java.util.ArrayList
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorKt
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonKt

private fun fakeSong(id: String, explicit: Boolean = false): SongItem {
   return new SongItem(
      id,
      "Song $id",
      CollectionsKt.listOf(new Artist("Artist", "ch$id")),
      null,
      200,
      null,
      null,
      null,
      "http://x/$id.jpg",
      explicit,
      null,
      null,
      null,
      null,
      null,
      false,
      null,
      130280,
      null
   );
}

@JvmSynthetic
fun `fakeSong$default`(var0: java.lang.String, var1: Boolean, var2: Int, var3: Any): SongItem {
   if ((var2 and 2) != 0) {
      var1 = false;
   }

   return fakeSong(var0, var1);
}

public fun settingsTest() {
   var dir: File;
   var failures: IntRef;
   var checks: IntRef;
   var now: Long;
   var var98: Boolean;
   label383: {
      dir = new File(System.getProperty("java.io.tmpdir"), "auralys-settingstest-${System.nanoTime()}");
      dir.mkdirs();
      System.setProperty("auralys.data", dir.getPath());
      failures = new IntRef();
      checks = new IntRef();
      System.out.println("AURALYS SETTINGS-TEST (no window, no network, throw-away data folder)");
      val d: Settings = new Settings(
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
      );
      settingsTest$check$default(checks, failures, "radio on pick is on", d.getRadioOnPick(), null, 16, null);
      settingsTest$check$default(checks, failures, "radio size 0 (all)", d.getRadioSize() == 0, null, 16, null);
      settingsTest$check$default(checks, failures, "resume queue off", !d.getResumeQueue(), null, 16, null);
      settingsTest$check$default(checks, failures, "shuffle on start off", !d.getShuffleOnStart(), null, 16, null);
      settingsTest$check$default(checks, failures, "start volume -1 (last)", d.getStartVolume() == -1, null, 16, null);
      settingsTest$check$default(checks, failures, "previous restarts after 3 s (as before)", d.getPrevRestartSec() == 3, null, 16, null);
      settingsTest$check$default(checks, failures, "wave bar on", d.getWaveBar(), null, 16, null);
      settingsTest$check$default(checks, failures, "melt cards on", d.getMeltCards(), null, 16, null);
      settingsTest$check$default(checks, failures, "list density 0 (Nyaman)", d.getListDensity() == 0, null, 16, null);
      settingsTest$check$default(checks, failures, "corner style 1 (Sedang, as before)", d.getCornerStyle() == 1, null, 16, null);
      settingsTest$check$default(checks, failures, "start page Beranda", d.getStartPage() == 0, null, 16, null);
      settingsTest$check$default(checks, failures, "greeting and recent shown", d.getShowGreeting() && d.getShowRecentHome(), null, 16, null);
      settingsTest$check$default(checks, failures, "lyrics nudge 500 ms (as before)", d.getLyricsNudgeMs() == 500, null, 16, null);
      settingsTest$check$default(checks, failures, "plain lyrics and source shown", d.getLyricsPlain() && d.getLyricsSource(), null, 16, null);
      settingsTest$check$default(checks, failures, "search starts on Lagu", d.getSearchStart() == 0, null, 16, null);
      settingsTest$check$default(checks, failures, "explicit songs shown", !d.getHideExplicit(), null, 16, null);
      settingsTest$check$default(checks, failures, "cache kept on exit", !d.getClearCacheOnExit(), null, 16, null);
      settingsTest$check$default(checks, failures, "searches are saved", d.getSaveSearches(), null, 16, null);
      settingsTest$check$default(checks, failures, "history kept for ever", d.getHistoryDays() == 0, null, 16, null);
      settingsTest$check$default(checks, failures, "title shown, not on top", !d.getHideTitle() && !d.getAlwaysOnTop(), null, 16, null);
      val json: Json = JsonKt.Json$default(null, DevSettingsTestKt::settingsTest$lambda$0, 1, null);
      val old: Settings = json.decodeFromString(
         Settings.Companion.serializer() as DeserializationStrategy,
         "{\"skin\":\"GLASS\",\"volume\":0.5,\"autoplay\":false,\"lyricsSize\":2,\"somethingNew\":1}"
      ) as Settings;
      settingsTest$check$default(
         checks, failures, "old file keeps its own values", old.getVolume() == 0.5F && !old.getAutoplay() && old.getLyricsSize() == 2, null, 16, null
      );
      settingsTest$check$default(
         checks,
         failures,
         "old file gets the new defaults",
         old.getRadioOnPick() && old.getPrevRestartSec() == 3 && old.getCornerStyle() == 1 && old.getLyricsNudgeMs() == 500,
         null,
         16,
         null
      );
      val changed: Settings = new Settings(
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
         10,
         true,
         false,
         50,
         0,
         false,
         false,
         1,
         2,
         2,
         false,
         false,
         0,
         false,
         false,
         0,
         false,
         false,
         false,
         90,
         true,
         true,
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
         -15130625,
         -15,
         1023,
         null
      );
      settingsTest$check$default(
         checks,
         failures,
         "changed values round-trip",
         json.decodeFromString(
               Settings.Companion.serializer() as DeserializationStrategy,
               json.encodeToString(Settings.Companion.serializer() as SerializationStrategy, changed)
            ) as Settings
            == changed,
         null,
         16,
         null
      );
      settingsTest$check$default(
         checks,
         failures,
         "start page 0/1/2/other",
         ExtraRules.INSTANCE.startRoute(0) == Route.Home.INSTANCE
            && ExtraRules.INSTANCE.startRoute(1) == Route.Explore.INSTANCE
            && ExtraRules.INSTANCE.startRoute(2) == new Route.Library(0, 1, null)
            && ExtraRules.INSTANCE.startRoute(9) == Route.Home.INSTANCE,
         null,
         16,
         null
      );
      settingsTest$check$default(
         checks,
         failures,
         "corner scale",
         ExtraRules.INSTANCE.cornerScale(0) < 1.0F
            && ExtraRules.INSTANCE.cornerScale(1) == 1.0F
            && ExtraRules.INSTANCE.cornerScale(2) > 1.0F
            && ExtraRules.INSTANCE.cornerScale(7) == 1.0F,
         null,
         16,
         null
      );
      settingsTest$check$default(
         checks,
         failures,
         "row height Nyaman 56 / Rapat 46",
         ExtraRules.INSTANCE.rowHeightDp(0) == 56 && ExtraRules.INSTANCE.rowHeightDp(1) == 46 && ExtraRules.INSTANCE.rowHeightDp(5) == 56,
         null,
         16,
         null
      );
      settingsTest$check$default(
         checks,
         failures,
         "previous: 3 s rule as before",
         ExtraRules.INSTANCE.restartsSong(3500L, 3, 4) && !ExtraRules.INSTANCE.restartsSong(2500L, 3, 4),
         null,
         16,
         null
      );
      settingsTest$check$default(
         checks,
         failures,
         "previous: first song always restarts",
         ExtraRules.INSTANCE.restartsSong(100L, 0, 0) && ExtraRules.INSTANCE.restartsSong(100L, 3, 0),
         null,
         16,
         null
      );
      settingsTest$check$default(checks, failures, "previous: 0 = never restarts, goes back", !ExtraRules.INSTANCE.restartsSong(60000L, 0, 3), null, 16, null);
      settingsTest$check$default(
         checks,
         failures,
         "previous: 10 s rule",
         !ExtraRules.INSTANCE.restartsSong(9000L, 10, 2) && ExtraRules.INSTANCE.restartsSong(11000L, 10, 2),
         null,
         16,
         null
      );
      now = 1800000000000L;
      settingsTest$check$default(
         checks,
         failures,
         "history cutoff 0 = never",
         ExtraRules.INSTANCE.historyCutoff(0, 1800000000000L) == null && ExtraRules.INSTANCE.historyCutoff(-5, 1800000000000L) == null,
         null,
         16,
         null
      );
      val var10003: java.lang.Long = ExtraRules.INSTANCE.historyCutoff(30, 1800000000000L);
      val ten: Long = 1800000000000L - 2592000000L;
      if (var10003 != null) {
         if (var10003 == ten) {
            var98 = true;
            break label383;
         }
      }

      var98 = false;
   }

   settingsTest$check$default(checks, failures, "history cutoff 30 days", var98, null, 16, null);
   settingsTest$check$default(
      checks,
      failures,
      "start volume",
      ExtraRules.INSTANCE.startVolume(-1) == null && ExtraRules.INSTANCE.startVolume(50) == 0.5F && ExtraRules.INSTANCE.startVolume(250) == 1.0F,
      null,
      16,
      null
   );
   settingsTest$check$default(
      checks,
      failures,
      "search filter clamped",
      ExtraRules.INSTANCE.searchFilter(-3) == 0 && ExtraRules.INSTANCE.searchFilter(4) == 4 && ExtraRules.INSTANCE.searchFilter(99) == 4,
      null,
      16,
      null
   );
   val mixed: java.lang.Iterable = (new IntRange(1, 30)) as java.lang.Iterable;
   val dec: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(mixed, 10));
   val bigDec: java.util.Iterator = mixed.iterator();

   while (bigDec.hasNext()) {
      dec.add(fakeSong$default("s${(bigDec as IntIterator).nextInt()}", false, 2, null));
   }

   settingsTest$check$default(
      checks,
      failures,
      "radio slice 0 = all, 10 = ten",
      ExtraRules.INSTANCE.radioSlice(dec as java.util.List, 0).size() == 30
         && ExtraRules.INSTANCE.radioSlice(dec as java.util.List, 10).size() == 10
         && (CollectionsKt.first(ExtraRules.INSTANCE.radioSlice(dec as java.util.List, 10)) as SongItem).getId() == "s1",
      null,
      16,
      null
   );
   val var35: java.util.List = CollectionsKt.listOf(
      new SongItem[]{fakeSong$default("a", false, 2, null), fakeSong("b", true), fakeSong$default("c", false, 2, null)}
   );
   var var37: java.util.List = ExtraRules.INSTANCE.withoutExplicit(var35, true);
   val `destination$iv$ivx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var37, 10));

   for (Object item$iv$iv : q) {
      `destination$iv$ivx`.add((player as SongItem).getId());
   }

   var var10000: IntRef;
   var var10001: IntRef;
   var var10002: java.lang.String;
   label343: {
      settingsTest$check$default(
         checks,
         failures,
         "explicit songs are dropped only when asked",
         `destination$iv$ivx` as java.util.List == CollectionsKt.listOf(new java.lang.String[]{"a", "c"})
            && ExtraRules.INSTANCE.withoutExplicit(var35, false).size() == 3,
         null,
         16,
         null
      );
      var37 = CollectionsKt.listOf(
         new SongItem[]{fakeSong$default("one", false, 2, null), fakeSong$default("two", false, 2, null), fakeSong$default("three", false, 2, null)}
      );
      var42 = QueueMemory.INSTANCE.decode(QueueMemory.INSTANCE.encode(var37, 1, 12345L));
      var10000 = checks;
      var10001 = failures;
      var10002 = "queue memory round trip";
      if (var42 != null) {
         val var44: java.lang.Iterable = var42.getSongs();
         val `destination$iv$ivxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var44, 10));

         for (Object item$iv$iv : var44) {
            `destination$iv$ivxx`.add((`$this$map$iv` as SavedSong).getId());
         }

         val var90: java.util.List = `destination$iv$ivxx` as java.util.List;
         var10000 = checks;
         var10001 = failures;
         var10002 = "queue memory round trip";
         if (var90 == CollectionsKt.listOf(new java.lang.String[]{"one", "two", "three"}) && var42.getIndex() == 1 && var42.getPositionMs() == 12345L) {
            var98 = true;
            break label343;
         }
      }

      var98 = false;
   }

   settingsTest$check$default(var10000, var10001, var10002, var98, null, 16, null);
   settingsTest$check$default(
      checks,
      failures,
      "queue memory keeps title/artist/cover",
      var42 != null
         && var42.getSongs().get(1).getTitle() == "Song two"
         && var42.getSongs().get(1).getArtist() == "Artist"
         && StringsKt.endsWith$default(var42.getSongs().get(1).getThumb(), "two.jpg", false, 2, null),
      null,
      16,
      null
   );
   settingsTest$check$default(
      checks,
      failures,
      "damaged queue file is ignored",
      QueueMemory.INSTANCE.decode("{this is not json") == null && QueueMemory.INSTANCE.decode("") == null,
      null,
      16,
      null
   );
   settingsTest$check$default(
      checks,
      failures,
      "empty queue is ignored",
      QueueMemory.INSTANCE.decode(QueueMemory.INSTANCE.encode(CollectionsKt.emptyList(), 0, 0L)) == null,
      null,
      16,
      null
   );
   settingsTest$check$default(
      checks,
      failures,
      "index outside the songs is ignored",
      QueueMemory.INSTANCE.decode("{\"songs\":[{\"id\":\"a\",\"title\":\"t\",\"artist\":\"x\",\"thumb\":\"u\"}],\"index\":4,\"positionMs\":0}") == null,
      null,
      16,
      null
   );
   val var100: QueueFile = QueueMemory.INSTANCE.decode(QueueMemory.INSTANCE.encode(var37, 0, -5L));
   settingsTest$check$default(checks, failures, "negative position is clamped", var100 != null && var100.getPositionMs() == 0L, null, 16, null);
   val `$this$map$ivx`: java.lang.Iterable = (new IntRange(1, 300)) as java.lang.Iterable;
   val `destination$iv$ivxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$ivx`, 10));
   val var62: java.util.Iterator = `$this$map$ivx`.iterator();

   while (var62.hasNext()) {
      `destination$iv$ivxx`.add(fakeSong$default("b${(var62 as IntIterator).nextInt()}", false, 2, null));
   }

   var var55: PlayerController;
   label301: {
      val var46: java.util.List = `destination$iv$ivxx` as java.util.List;
      val var50: QueueFile = QueueMemory.INSTANCE.decode(QueueMemory.INSTANCE.encode(`destination$iv$ivxx` as MutableList<SongItem>, 250, 1000L));
      settingsTest$check$default(
         checks,
         failures,
         "a long queue keeps 200 songs around the current one",
         var50 != null && var50.getSongs().size() == 200 && var50.getSongs().get(var50.getIndex()).getId() == "b251",
         null,
         16,
         null
      );
      val var53: QueueFile = QueueMemory.INSTANCE.decode(QueueMemory.INSTANCE.encode(var46, 299, 0L));
      settingsTest$check$default(
         checks, failures, "the end of a long queue is kept", var53 != null && var53.getSongs().get(var53.getIndex()).getId() == "b300", null, 16, null
      );
      var55 = new PlayerController(
         CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault() as CoroutineContext))
      );
      var55.restoreQueue(var37, 1, 12345L);
      if (var55.getQueue().size() == 3 && var55.getIndex() == 1) {
         val var101: SongItem = var55.getCurrent();
         if ((if (var101 != null) var101.getId() else null) == "two") {
            var98 = true;
            break label301;
         }
      }

      var98 = false;
   }

   settingsTest$check$default(checks, failures, "restored queue is in place", var98, null, 16, null);
   settingsTest$check$default(
      checks,
      failures,
      "restored song is paused with its position and length",
      !var55.getPlaying() && !var55.getLoading() && var55.getPositionMs() == 12345L && var55.getDurationMs() == 200000L,
      null,
      16,
      null
   );
   var55.restoreQueue(CollectionsKt.listOf(fakeSong$default("other", false, 2, null)), 0, 0L);
   settingsTest$check$default(checks, failures, "a queue that already exists is not replaced", var55.getQueue().size() == 3, null, 16, null);
   Store.INSTANCE.update(DevSettingsTestKt::settingsTest$lambda$5);
   settingsTest$check$default(
      checks, failures, "title shows the song while playing", ThumbTitle.INSTANCE.format("Song", "Art", true) == "Song - Art", null, 16, null
   );
   Store.INSTANCE.update(DevSettingsTestKt::settingsTest$lambda$6);
   settingsTest$check$default(checks, failures, "title stays Auralys when hidden", ThumbTitle.INSTANCE.format("Song", "Art", true) == "Auralys", null, 16, null);
   val var59: Long = 86400000L;
   Store.INSTANCE.getEvents().clear();

   for (Object element$iv : var64) {
      val `$i$f$mapTo`: Long = (var76 as java.lang.Number).longValue();
      Store.INSTANCE.getEvents().add(new PlayEvent("e$`$i$f$mapTo`", "t", "a", "", now - `$i$f$mapTo` * var59, 1000L, null, 64, null));
   }

   val var94: Store = Store.INSTANCE;
   val var96: java.lang.Long = ExtraRules.INSTANCE.historyCutoff(90, now);
   var94.pruneEvents(var96);
   val var65: java.lang.Iterable = Store.INSTANCE.getEvents() as java.lang.Iterable;
   var `destination$iv$ivxxx`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var65, 10));

   for (Object item$iv$iv : var65) {
      `destination$iv$ivxxx`.add((var82 as PlayEvent).getId());
   }

   settingsTest$check$default(
      checks,
      failures,
      "90 days: the plays of 100 and 400 days ago are gone",
      CollectionsKt.sorted(`destination$iv$ivxxx` as java.util.List) == CollectionsKt.listOf(new java.lang.String[]{"e2", "e20", "e45"}),
      null,
      16,
      null
   );
   val var95: Store = Store.INSTANCE;
   val var97: java.lang.Long = ExtraRules.INSTANCE.historyCutoff(30, now);
   var95.pruneEvents(var97);
   val var67: java.lang.Iterable = Store.INSTANCE.getEvents() as java.lang.Iterable;
   `destination$iv$ivxxx` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var67, 10));

   for (Object item$iv$iv : var67) {
      `destination$iv$ivxxx`.add((var83 as PlayEvent).getId());
   }

   settingsTest$check$default(
      checks,
      failures,
      "30 days: only the last 20 days stay",
      CollectionsKt.sorted(`destination$iv$ivxxx` as java.util.List) == CollectionsKt.listOf(new java.lang.String[]{"e2", "e20"}),
      null,
      16,
      null
   );
   Store.INSTANCE.pruneEvents(now - (long)1000 * var59);
   settingsTest$check$default(checks, failures, "a cutoff that matches nothing changes nothing", Store.INSTANCE.getEvents().size() == 2, null, 16, null);
   Store.INSTANCE.flush();
   val var73: java.lang.String = FilesKt.readText$default(new File(dir, "events.json"), null, 1, null);
   settingsTest$check$default(
      checks,
      failures,
      "the pruned history is written",
      StringsKt.contains$default(var73, "\"e2\"", false, 2, null) && !StringsKt.contains$default(var73, "\"e400\"", false, 2, null),
      null,
      16,
      null
   );
   System.out
      .println(
         if (failures.element == 0) "SETTINGS TEST: ALL PASS (${checks.element} checks)" else "SETTINGS TEST: ${failures.element} FAILED of ${checks.element}"
      );
   System.exit(if (failures.element == 0) 0 else 1);
   throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
}

fun `settingsTest$check`(checks: IntRef, failures: IntRef, name: java.lang.String, ok: Boolean, detail: java.lang.String) {
   var var5: Int = checks.element++;
   System.out.println("${if (ok) "PASS " else "FAIL "}$name${if (detail.length() > 0) "  [$detail]" else ""}");
   if (!ok) {
      var5 = failures.element++;
   }
}

@JvmSynthetic
fun `settingsTest$check$default`(var0: IntRef, var1: IntRef, var2: java.lang.String, var3: Boolean, var4: java.lang.String, var5: Int, var6: Any) {
   if ((var5 and 16) != 0) {
      var4 = "";
   }

   settingsTest$check(var0, var1, var2, var3, var4);
}

fun JsonBuilder.`settingsTest$lambda$0`(): Unit {
   `$this$Json`.setIgnoreUnknownKeys(true);
   `$this$Json`.setEncodeDefaults(true);
   return Unit.INSTANCE;
}

fun `settingsTest$lambda$5`(it: Settings): Settings {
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
      -5,
      1023,
      null
   );
}

fun `settingsTest$lambda$6`(it: Settings): Settings {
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
      true,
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
      -5,
      1023,
      null
   );
}
