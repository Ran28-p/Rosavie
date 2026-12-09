package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Diag
import com.auralys.desktop.SafeFile
import com.auralys.desktop.Store
import java.io.File
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.SerializationStrategy

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSyncStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStore.kt\ncom/auralys/desktop/sync/SyncStateFile\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"])
public object SyncStateFile {
   private final val file: File
      private final get() {
         return new File(Store.INSTANCE.getDir(), "sync-state.json");
      }


   public fun load(): SyncStateData {
      val var1: SyncStateFile = this;

      var it: Any;
      try {
         it = Result.constructor-impl(
            if (var1.getFile().isFile())
               SyncJson.INSTANCE
                  .getJson()
                  .decodeFromString(SyncStateData.Companion.serializer() as DeserializationStrategy, FilesKt.readText$default(var1.getFile(), null, 1, null)) as SyncStateData
               else
               new SyncStateData(null, null, 0L, 7, null)
         );
      } catch (var4: java.lang.Throwable) {
         it = Result.constructor-impl(ResultKt.createFailure(var4));
      }

      var var10000: java.lang.Throwable = Result.exceptionOrNull-impl(it);
      if (var10000 == null) {
         var10000 = (java.lang.Throwable)it;
      } else {
         Diag.INSTANCE.log("sync-state.json could not be read, starting with an empty map: $var10000");
         var10000 = new SyncStateData(null, null, 0L, 7, null);
      }

      return var10000 as SyncStateData;
   }

   public fun save(state: SyncStateData) {
      SafeFile.INSTANCE.write(this.getFile(), SyncJson.INSTANCE.getJson().encodeToString(SyncStateData.Companion.serializer() as SerializationStrategy, state));
   }
}
