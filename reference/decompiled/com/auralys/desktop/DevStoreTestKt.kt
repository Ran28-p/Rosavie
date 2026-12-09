
package com.auralys.desktop

import androidx.compose.ui.graphics.Color
import com.metrolist.innertube.models.Artist
import com.metrolist.innertube.models.SongItem
import java.io.File
import java.util.ArrayList
import java.util.NoSuchElementException
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.IntRef
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonKt

public fun storeTest() {
   val dir: File = new File(System.getProperty("java.io.tmpdir"), "auralys-storetest-${System.nanoTime()}");
   dir.mkdirs();
   System.setProperty("auralys.data", dir.getPath());
   val failures: IntRef = new IntRef();
   FilesKt.writeText$default(new File(dir, "liked.json"), "{this is not json", null, 2, null);
   FilesKt.writeText$default(new File(dir, "liked.json.bak"), "[{\"id\":\"a1\",\"title\":\"Song A\",\"artist\":\"Artist\",\"thumb\":\"x\"}]", null, 2, null);
   FilesKt.writeText$default(new File(dir, "playlists.json"), "[[[", null, 2, null);
   FilesKt.writeText$default(new File(dir, "saved.json"), "[{\"kind\":\"album\",\"id\":\"b1\",\"title\":\"Album B\"}]", null, 2, null);
   FilesKt.writeText$default(new File(dir, "settings.json"), "{\"skin\":\"GLASS\",\"volume\":0.5,\"somethingNew\":1}", null, 2, null);
   storeTest$check(
      failures,
      "an old settings file (skin GLASS, no appearance) comes up DARK",
      Store.INSTANCE.getSettings().getAppearance() == "DARK"
         && Store.INSTANCE.getSettings().getSkin() == "GLASS"
         && Store.INSTANCE.getSettings().getVolume() == 0.5F,
      "appearance=${Store.INSTANCE.getSettings().getAppearance()} skin=${Store.INSTANCE.getSettings().getSkin()}"
   );
   storeTest$check(
      failures,
      "damaged file with a backup is restored",
      Store.INSTANCE.getLiked().size() == 1 && (Store.INSTANCE.getLiked().get(0) as SavedSong).getId() == "a1",
      "liked=${Store.INSTANCE.getLiked().size()}"
   );
   storeTest$check$default(failures, "damaged file without a backup comes up empty", Store.INSTANCE.getPlaylists().isEmpty(), null, 8, null);
   storeTest$check$default(failures, "a good file is read as usual", Store.INSTANCE.getSaved().size() == 1, null, 8, null);
   var notice: Array<Any> = dir.listFiles();
   var var10000: Any = notice;
   if (notice == null) {
      var10000 = new File[0];
   }

   var backup: java.util.Collection = new ArrayList(((Object[])var10000).length);

   for (Object item$iv$iv : $this$orEmpty$iv) {
      backup.add(now.getName());
   }

   notice = backup as java.util.List;
   backup = new ArrayList();

   for (Object element$iv$iv : $this$orEmpty$iv) {
      val var60: java.lang.String = var52 as java.lang.String;
      if (StringsKt.contains$default(var60, ".damaged-", false, 2, null)) {
         backup.add(var52);
      }
   }

   val aside: java.util.List = backup as java.util.List;
   storeTest$check(
      failures,
      "both broken files were kept aside, not overwritten",
      (backup as java.util.List).size() == 2,
      CollectionsKt.joinToString$default(backup as java.util.List, null, null, null, 0, null, null, 63, null)
   );
   storeTest$check$default(
      failures,
      "the restored file is back in place",
      StringsKt.contains$default(FilesKt.readText$default(new File(dir, "liked.json"), null, 1, null), "a1", false, 2, null),
      null,
      8,
      null
   );
   notice = Store.INSTANCE.takeNotice();
   val var10002: Boolean = notice != null
      && StringsKt.contains$default(notice as java.lang.CharSequence, "liked", false, 2, null)
      && StringsKt.contains$default(notice as java.lang.CharSequence, "playlists", false, 2, null);
   var var10003: java.lang.String = notice;
   if (notice == null) {
      var10003 = "";
   }

   storeTest$check(failures, "the user is told", var10002, var10003);
   storeTest$check$default(failures, "the notice is shown only once", Store.INSTANCE.takeNotice() == null, null, 8, null);
   Store.INSTANCE
      .toggleLike(
         new SongItem(
            "z9",
            "Song Z",
            CollectionsKt.listOf(new Artist("Zed", "UCzed")),
            null,
            null,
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
            130808,
            null
         )
      );
   Store.INSTANCE.flush();
   val var35: java.lang.String = FilesKt.readText$default(new File(dir, "liked.json"), null, 1, null);
   storeTest$check$default(
      failures,
      "a change is written",
      StringsKt.contains$default(var35, "z9", false, 2, null) && StringsKt.contains$default(var35, "a1", false, 2, null),
      null,
      8,
      null
   );
   var `$this$orEmpty$ivx`: Array<Any> = dir.listFiles();
   var var97: Any = `$this$orEmpty$ivx`;
   if (`$this$orEmpty$ivx` == null) {
      var97 = new File[0];
   }

   `$this$orEmpty$ivx` = (Object[])var97;
   var var46: Int = 0;
   val var53: Int = ((Object[])var97).length;

   while (true) {
      if (var46 >= var53) {
         var92 = true;
         break;
      }

      var10000 = `$this$orEmpty$ivx`[var46].getName();
      if (StringsKt.endsWith$default((java.lang.String)var10000, ".tmp", false, 2, null)) {
         var92 = false;
         break;
      }

      var46++;
   }

   storeTest$check$default(failures, "no temporary file is left", var92, null, 8, null);
   val var43: java.lang.String = FilesKt.readText$default(new File(dir, "liked.json.bak"), null, 1, null);
   storeTest$check$default(
      failures,
      "the first write of the run kept the old file as .bak",
      StringsKt.contains$default(var43, "a1", false, 2, null) && !StringsKt.contains$default(var43, "z9", false, 2, null),
      null,
      8,
      null
   );
   `$this$orEmpty$ivx` = new File(dir, "export.json");
   Store.INSTANCE.exportTo(`$this$orEmpty$ivx`);
   val var44: Store.BackupInfo = Store.INSTANCE.peekBackup(`$this$orEmpty$ivx`);
   storeTest$check(failures, "peekBackup counts", var44.getLiked() == 2 && var44.getSaved() == 1, "liked=${var44.getLiked()} saved=${var44.getSaved()}");

   try {
      val var54: java.lang.Iterable = aside;
      val `element$iv`: Store = Store.INSTANCE;
      val previous: java.util.Iterator = var54.iterator();

      val windowsDark: Any;
      val red: java.lang.String;
      do {
         if (!previous.hasNext()) {
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
         }

         windowsDark = previous.next();
         red = windowsDark as java.lang.String;
      } while (!StringsKt.contains$default(it, "playlists", false, 2, null));

      var48 = Result.constructor-impl(
         `element$iv`.peekBackup(
            new File(dir, "playlists.json.damaged-${StringsKt.substringAfterLast$default(windowsDark as java.lang.String, '-', null, 2, null)}")
         )
      );
   } catch (var28: java.lang.Throwable) {
      var48 = Result.constructor-impl(ResultKt.createFailure(var28));
   }

   storeTest$check$default(failures, "a file that is not a backup is refused", Result.isFailure-impl(var48), null, 8, null);
   FilesKt.writeText$default(new File(dir, "empty.json"), "{}", null, 2, null);
   Store.INSTANCE.importFrom(new File(dir, "empty.json"));
   storeTest$check$default(failures, "import replaced the data", Store.INSTANCE.getLiked().isEmpty(), null, 8, null);
   val `$this$orEmpty$ivxx`: Array<Any> = dir.listFiles();
   var var98: Any = `$this$orEmpty$ivxx`;
   if (`$this$orEmpty$ivxx` == null) {
      var98 = new File[0];
   }

   val var51: Any = var98;
   var var62: Int = 0;
   val var66: Int = ((Object[])var98).length;

   while (true) {
      if (var62 >= var66) {
         var94 = false;
         break;
      }

      var10000 = ((Object[])var51)[var62].getName();
      if (StringsKt.startsWith$default((java.lang.String)var10000, "before-import-", false, 2, null)) {
         var94 = true;
         break;
      }

      var62++;
   }

   storeTest$check$default(failures, "import left a safety copy of what was there", var94, null, 8, null);
   if (dir.listFiles() == null) {
      var10000 = new File[0];
   }

   for (Object element$ivx : var58) {
      var10000 = `element$ivx`.getName();
      if (StringsKt.startsWith$default((java.lang.String)var10000, "before-import-", false, 2, null)) {
         val var99: Store = Store.INSTANCE;
         storeTest$check$default(failures, "the safety copy holds the old library", var99.peekBackup((File)`element$ivx`).getLiked() == 2, null, 8, null);
         val var59: File = new File(dir, "running.flag");
         val var65: Long = System.currentTimeMillis();
         val var71: Long = WinTune.INSTANCE.bootTimeMs();
         FilesKt.writeText$default(var59, "${var65 - (long)120000} ${var65 - (long)'\uea60'}", null, 2, null);
         storeTest$check$default(failures, "a flag left by an older version is not a bad run", !Diag.INSTANCE.begin(), null, 8, null);
         FilesKt.writeText$default(var59, "${var65 - (long)120000} ${var65 - (long)'\uea60'} ${var71 - (long)3600000}", null, 2, null);
         storeTest$check$default(failures, "a run cut off by a Windows restart is not a bad run", !Diag.INSTANCE.begin(), null, 8, null);
         FilesKt.writeText$default(var59, "${var65 - (long)120000} ${var65 - (long)'\uea60'} $var71", null, 2, null);
         storeTest$check$default(failures, "a short run that died in the same Windows session IS a bad run", Diag.INSTANCE.begin(), null, 8, null);
         Diag.INSTANCE.end();
         storeTest$check$default(failures, "a clean exit removes the flag", !var59.exists(), null, 8, null);
         storeTest$check(
            failures, "PAPER becomes LIGHT", storeTest$migrated$default("PAPER", null, 2, null) == "LIGHT", storeTest$migrated$default("PAPER", null, 2, null)
         );
         storeTest$check(
            failures, "GLASS becomes DARK", storeTest$migrated$default("GLASS", null, 2, null) == "DARK", storeTest$migrated$default("GLASS", null, 2, null)
         );
         storeTest$check$default(
            failures,
            "a lower-case skin is understood",
            storeTest$migrated$default("glass", null, 2, null) == "DARK" && storeTest$migrated$default(" paper ", null, 2, null) == "LIGHT",
            null,
            8,
            null
         );
         storeTest$check(
            failures,
            "an unknown skin follows Windows",
            storeTest$migrated$default("NEON", null, 2, null) == "SYSTEM" && storeTest$migrated$default("", null, 2, null) == "SYSTEM",
            storeTest$migrated$default("NEON", null, 2, null)
         );
         storeTest$check$default(
            failures,
            "a valid appearance wins over the old skin",
            storeTest$migrated("GLASS", "LIGHT") == "LIGHT"
               && storeTest$migrated("PAPER", "SYSTEM") == "SYSTEM"
               && storeTest$migrated("PAPER", "DARK") == "DARK",
            null,
            8,
            null
         );
         storeTest$check$default(
            failures,
            "an appearance this version does not know falls back to the skin, or to Windows",
            storeTest$migrated("PAPER", "AUTO") == "LIGHT" && storeTest$migrated("???", "AUTO") == "SYSTEM",
            null,
            8,
            null
         );
         storeTest$check$default(
            failures,
            "parse: unknown and empty mean Windows, case does not matter",
            Appearances.INSTANCE.parse("") === Appearance.SYSTEM
               && Appearances.INSTANCE.parse("weird") === Appearance.SYSTEM
               && Appearances.INSTANCE.parse("dark") === Appearance.DARK
               && Appearances.INSTANCE.parse(null) === Appearance.SYSTEM,
            null,
            8,
            null
         );
         storeTest$check$default(
            failures, "a first start (no settings file) follows Windows", Appearances.INSTANCE.initial(null).getAppearance() == "SYSTEM", null, 8, null
         );
         val var76: Settings = Appearances.INSTANCE
            .initial(
               new Settings(
                  "GLASS",
                  null,
                  0.25F,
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
                  -6,
                  -1,
                  -1,
                  1023,
                  null
               )
            );
         storeTest$check$default(
            failures, "a loaded file is migrated, not replaced", var76.getAppearance() == "DARK" && var76.getVolume() == 0.25F, null, 8, null
         );
         storeTest$check$default(
            failures,
            "the skin that goes with a look",
            Appearances.INSTANCE.legacySkin(true) == "GLASS" && Appearances.INSTANCE.legacySkin(false) == "PAPER",
            null,
            8,
            null
         );
         Store.INSTANCE.update(DevStoreTestKt::storeTest$lambda$8);
         Store.INSTANCE.setAppearance(Appearance.LIGHT);
         Store.INSTANCE.flush();
         val var74: java.lang.String = FilesKt.readText$default(new File(dir, "settings.json"), null, 1, null);
         storeTest$check(
            failures,
            "the new file has both fields",
            StringsKt.contains$default(var74, "\"appearance\":\"LIGHT\"", false, 2, null)
               && StringsKt.contains$default(var74, "\"skin\":\"PAPER\"", false, 2, null),
            StringsKt.take(var74, 80)
         );
         val var77: OldSettings = JsonKt.Json$default(null, DevStoreTestKt::storeTest$lambda$9, 1, null)
            .decodeFromString(OldSettings.Companion.serializer() as DeserializationStrategy, var74) as OldSettings;
         storeTest$check(
            failures,
            "the previous version reads the new file (skin PAPER, same volume)",
            var77.getSkin() == "PAPER" && var77.getVolume() == 0.5F,
            "skin=${var77.getSkin()} volume=${var77.getVolume()}"
         );
         val var80: File = new File(dir, "settings.json.bak");
         storeTest$check$default(
            failures,
            "the file as 1.6.1 wrote it was kept as the .bak of this run",
            var80.isFile() && FilesKt.readText$default(var80, null, 1, null) == "{\"skin\":\"GLASS\",\"volume\":0.5,\"somethingNew\":1}",
            null,
            8,
            null
         );
         Store.INSTANCE.setAppearance(Appearance.DARK);
         storeTest$check$default(
            failures,
            "choosing the dark look writes the old name too",
            Store.INSTANCE.getSettings().getSkin() == "GLASS" && Store.INSTANCE.getSettings().getAppearance() == "DARK",
            null,
            8,
            null
         );
         Store.INSTANCE.setAppearance(Appearance.SYSTEM);
         storeTest$check$default(
            failures,
            "system follows Windows and keeps a sensible old skin",
            Store.INSTANCE.getSettings().getAppearance() == "SYSTEM"
               && Store.INSTANCE.getSettings().getSkin() == Appearances.INSTANCE.legacySkin(SystemTheme.INSTANCE.getDark()),
            null,
            8,
            null
         );
         val var79: java.lang.Boolean = SystemTheme.INSTANCE.probe();
         storeTest$check(failures, "Windows' dark/light setting can be read", var79 != null, "dark=$var79");
         storeTest$check$default(
            failures,
            "the palette follows it while the theme is Ikuti sistem",
            Appearances.INSTANCE.skinFor(Appearance.SYSTEM, true) === SkinKt.getDarkSkin()
               && Appearances.INSTANCE.skinFor(Appearance.SYSTEM, false) === SkinKt.getLightSkin()
               && Appearances.INSTANCE.skinFor(Appearance.LIGHT, true) === SkinKt.getLightSkin()
               && Appearances.INSTANCE.skinFor(Appearance.DARK, false) === SkinKt.getDarkSkin(),
            null,
            8,
            null
         );
         FilesKt.writeText$default(new File(dir, "old-backup.json"), "{\"settings\":{\"skin\":\"GLASS\"}}", null, 2, null);
         Store.INSTANCE.importFrom(new File(dir, "old-backup.json"));
         storeTest$check(
            failures,
            "importing an old backup migrates its look",
            Store.INSTANCE.getSettings().getAppearance() == "DARK",
            Store.INSTANCE.getSettings().getAppearance()
         );
         val var81: Color = CoverTints.INSTANCE.dominant-ijrfgN4(storeTest$solid(220, 40, 40));
         val var83: Color = CoverTints.INSTANCE.dominant-ijrfgN4(storeTest$solid(250, 205, 215));
         val grey: Color = CoverTints.INSTANCE.dominant-ijrfgN4(storeTest$solid(128, 128, 128));
         storeTest$check$default(
            failures,
            "a red cover gives a red tint",
            var81 != null
               && Color.getRed-impl(var81.unbox-impl()) > Color.getBlue-impl(var81.unbox-impl())
               && Color.getRed-impl(var81.unbox-impl()) > Color.getGreen-impl(var81.unbox-impl()),
            null,
            8,
            null
         );
         storeTest$check$default(
            failures,
            "a pastel cover is held to a middle lightness",
            var83 != null
               && (Color.getRed-impl(var83.unbox-impl()) + Color.getGreen-impl(var83.unbox-impl()) + Color.getBlue-impl(var83.unbox-impl())) / 3.0F < 0.7F,
            null,
            8,
            null
         );
         storeTest$check$default(failures, "a grey cover has no tint", grey == null, null, 8, null);
         System.out.println(if (failures.element == 0) "ALL PASS" else "${failures.element} FAILED");
         System.exit(if (failures.element == 0) 0 else 1);
         throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
      }
   }

   throw new NoSuchElementException("Array contains no element matching the predicate.");
}

fun `storeTest$check`(failures: IntRef, name: java.lang.String, ok: Boolean, detail: java.lang.String) {
   System.out.println("${if (ok) "PASS " else "FAIL "}$name${if (detail.length() > 0) "  [$detail]" else ""}");
   if (!ok) {
      val var4: Int = failures.element++;
   }
}

@JvmSynthetic
fun `storeTest$check$default`(var0: IntRef, var1: java.lang.String, var2: Boolean, var3: java.lang.String, var4: Int, var5: Any) {
   if ((var4 and 8) != 0) {
      var3 = "";
   }

   storeTest$check(var0, var1, var2, var3);
}

fun `storeTest$migrated`(skin: java.lang.String, appearance: java.lang.String): java.lang.String {
   return Appearances.INSTANCE
      .migrate(
         new Settings(
            skin,
            appearance,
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
         )
      )
      .getAppearance();
}

@JvmSynthetic
fun `storeTest$migrated$default`(var0: java.lang.String, var1: java.lang.String, var2: Int, var3: Any): java.lang.String {
   if ((var2 and 2) != 0) {
      var1 = "";
   }

   return storeTest$migrated(var0, var1);
}

fun `storeTest$solid`(r: Int, g: Int, b: Int): IntArray {
   var var3: Int = 0;

   val var4: IntArray;
   for (var4 = new int[4096]; var3 < 4096; var3++) {
      var4[var3] = -16777216 or r shl 16 or g shl 8 or b;
   }

   return var4;
}

fun `storeTest$lambda$8`(it: Settings): Settings {
   return Settings.copy$default(
      it,
      null,
      null,
      0.5F,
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
      -5,
      -1,
      -1,
      1023,
      null
   );
}

fun JsonBuilder.`storeTest$lambda$9`(): Unit {
   `$this$Json`.setIgnoreUnknownKeys(true);
   return Unit.INSTANCE;
}
