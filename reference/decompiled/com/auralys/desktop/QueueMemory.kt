package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.SongItem
import java.io.File
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonKt

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSettingsExtra.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsExtra.kt\ncom/auralys/desktop/QueueMemory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1745#2:206\n1820#2,3:207\n1745#2:211\n1820#2,3:212\n1#3:210\n*S KotlinDebug\n*F\n+ 1 SettingsExtra.kt\ncom/auralys/desktop/QueueMemory\n*L\n74#1:206\n74#1:207,3\n98#1:211\n98#1:212,3\n*E\n"])
public object QueueMemory {
   private final val json: Json = JsonKt.Json$default(null, QueueMemory::json$lambda$0, 1, null)
   private const val MAX: Int = 200

   public fun encode(songs: List<SongItem>, index: Int, positionMs: Long): String {
      val from: Int = if (songs.size() > 200) RangesKt.coerceIn(index - 20, 0, songs.size() - 200) else 0;
      val kept: java.util.List = CollectionsKt.take(CollectionsKt.drop(songs, from), 200);
      val var10000: Json = json;
      val var10001: SerializationStrategy = QueueFile.Companion.serializer() as SerializationStrategy;
      val `$this$map$iv`: java.lang.Iterable = kept;
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(kept, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add(StoreKt.toSaved(`item$iv$iv` as SongItem));
      }

      return var10000.encodeToString(
         var10001, new QueueFile(`destination$iv$iv` as MutableList<SavedSong>, index - from, RangesKt.coerceAtLeast(positionMs, 0L))
      );
   }

   public fun decode(text: String): QueueFile? {
      val var2: QueueMemory = this;

      var it: QueueMemory;
      try {
         it = var2;
         it = (QueueMemory)Result.constructor-impl(json.decodeFromString(QueueFile.Companion.serializer() as DeserializationStrategy, text) as QueueFile);
      } catch (var7: java.lang.Throwable) {
         it = (QueueMemory)Result.constructor-impl(ResultKt.createFailure(var7));
      }

      var var10000: QueueFile = (if (Result.isFailure-impl(it)) null else it) as QueueFile;
      if (var10000 != null) {
         label43: {
            if (!var10000.getSongs().isEmpty()) {
               val var5: Int = var10000.getSongs().size();
               val var6: Int = var10000.getIndex();
               if (0 <= var6 && var6 < var5) {
                  var11 = true;
                  break label43;
               }
            }

            var11 = false;
         }

         var10000 = if (var11) var10000 else null;
      } else {
         var10000 = null;
      }

      return var10000;
   }

   private fun file(): File {
      return new File(Store.INSTANCE.getDir(), "queue.json");
   }

   public fun save(player: PlayerController) {
      if (Store.INSTANCE.getSettings().getResumeQueue()) {
         val q: java.util.List = player.getQueue();
         if (!q.isEmpty()) {
            val var3: Int = q.size();
            val `$this$save_u24lambda_u240`: Int = player.getIndex();
            if (0 <= `$this$save_u24lambda_u240` && `$this$save_u24lambda_u240` < var3) {
               val var7: QueueMemory = this;

               try {
                  SafeFile.INSTANCE.write(var7.file(), var7.encode(q, player.getIndex(), player.livePosition()));
                  val var10: Any = Result.constructor-impl(Unit.INSTANCE);
               } catch (var6: java.lang.Throwable) {
                  val var8: Any = Result.constructor-impl(ResultKt.createFailure(var6));
               }

               return;
            }
         }
      }
   }

   public fun forget() {
      val var1: QueueMemory = this;

      try {
         val var6: Any = Result.constructor-impl(var1.file().delete());
      } catch (var4: java.lang.Throwable) {
         val `$this$forget_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
      }
   }

   public fun restore(player: PlayerController) {
      val f: File = this.file();
      if (f.isFile()) {
         val `$i$f$map`: QueueMemory = this;

         var `$this$mapTo$iv$iv`: QueueMemory;
         try {
            `$this$mapTo$iv$iv` = `$i$f$map`;
            `$this$mapTo$iv$iv` = (QueueMemory)Result.constructor-impl(FilesKt.readText$default(f, null, 1, null));
         } catch (var16: java.lang.Throwable) {
            `$this$mapTo$iv$iv` = (QueueMemory)Result.constructor-impl(ResultKt.createFailure(var16));
         }

         val var10000: QueueFile = this.decode((if (Result.isFailure-impl(`$this$mapTo$iv$iv`)) "" else `$this$mapTo$iv$iv`) as java.lang.String);
         if (var10000 != null) {
            val `$this$map$iv`: java.lang.Iterable = var10000.getSongs();
            val var21: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

            for (Object item$iv$iv : $this$map$iv) {
               var21.add(StoreKt.toSong(`item$iv$iv` as SavedSong));
            }

            player.restoreQueue(var21 as MutableList<SongItem>, var10000.getIndex(), var10000.getPositionMs());
         }
      }
   }

   @JvmStatic
   fun JsonBuilder.`json$lambda$0`(): Unit {
      `$this$Json`.setIgnoreUnknownKeys(true);
      `$this$Json`.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }
}
