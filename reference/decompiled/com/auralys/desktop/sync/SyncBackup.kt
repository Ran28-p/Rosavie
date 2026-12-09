package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Diag
import com.auralys.desktop.Store
import java.io.File
import java.nio.file.Files
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSyncStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStore.kt\ncom/auralys/desktop/sync/SyncBackup\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n7859#2:109\n2199#3:110\n2200#3:112\n1#4:111\n*S KotlinDebug\n*F\n+ 1 SyncStore.kt\ncom/auralys/desktop/sync/SyncBackup\n*L\n47#1:109\n47#1:110\n47#1:112\n*E\n"])
public object SyncBackup {
   private final val names: List<String> =
      CollectionsKt.listOf(new java.lang.String[]{"liked.json", "playlists.json", "saved.json", "events.json", "days.json", "settings.json", "sync-state.json"})

   public fun make(): File {
      Store.INSTANCE.flush();
      val root: File = new File(Store.INSTANCE.getDir(), "sync-backup");
      val stamp: java.lang.String = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
      var target: File = new File(root, stamp);
      var n: Int = 1;

      while (target.exists()) {
         target = new File(root, "$stamp-${n++}");
      }

      target.mkdirs();
      var copied: Int = 0;

      for (java.lang.String name : names) {
         val `$this$sortedByDescending$iv`: File = new File(Store.INSTANCE.getDir(), name);
         if (`$this$sortedByDescending$iv`.isFile()) {
            Files.copy(`$this$sortedByDescending$iv`.toPath(), new File(target, name).toPath());
            copied++;
         }
      }

      val var10000: Array<File> = root.listFiles(SyncBackup::make$lambda$0);
      if (var10000 != null) {
         val var22: java.util.List = ArraysKt.sortedWith(var10000, new SyncBackup$make$$inlined$sortedByDescending$1());
         if (var22 != null && CollectionsKt.drop(var22, 3) != null) {
            val var20: java.lang.Iterable;
            for (Object element$iv : var20) {
               val it: File = `element$iv` as File;
               val var15: SyncBackup = INSTANCE;

               try {
                  val var21: Any = Result.constructor-impl(FilesKt.deleteRecursively(it));
               } catch (var18: java.lang.Throwable) {
                  val `$this$make_u24lambda_u242_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var18));
               }
            }
         }
      }

      Diag.INSTANCE.log("sync: safety copy of $copied files made");
      return target;
   }

   @JvmStatic
   fun `make$lambda$0`(f: File): Boolean {
      return f.isDirectory();
   }
}
