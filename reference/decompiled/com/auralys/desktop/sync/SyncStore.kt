package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.runtime.snapshots.MutableSnapshot
import androidx.compose.runtime.snapshots.SnapshotApplyConflictException
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.snapshots.Snapshot.Companion
import com.auralys.desktop.Diag
import com.auralys.desktop.Settings
import com.auralys.desktop.Store
import com.auralys.desktop.Streaks
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nSyncStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncStore.kt\ncom/auralys/desktop/sync/SyncStore\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n1#1,108:1\n454#2,4:109\n462#2,5:118\n458#2,10:123\n150#3,5:113\n*S KotlinDebug\n*F\n+ 1 SyncStore.kt\ncom/auralys/desktop/sync/SyncStore\n*L\n84#1:109,4\n84#1:118,5\n84#1:123,10\n84#1:113,5\n*E\n"])
public object SyncStore {
   public const val SEARCH_CAP: Int = 12

   public fun readLocal(): SyncLocal {
      return new SyncLocal(
         Store.INSTANCE.getLiked().toList(),
         Store.INSTANCE.getPlaylists().toList(),
         Store.INSTANCE.getSaved().toList(),
         Store.INSTANCE.getEvents().toList(),
         Store.INSTANCE.getListeningDays().toList(),
         Store.INSTANCE.getSettings().getRecentSearches()
      );
   }

   private fun opts(): Opts {
      return new Opts((new Function1<java.lang.Long, java.lang.Long>(Streaks.INSTANCE) {
         {
            super(1, receiver0, Streaks::class.java, "dayOf", "dayOf(J)J", 0);
         }

         public final java.lang.Long invoke(long p0) {
            return (this.receiver as Streaks).dayOf(p0);
         }
      }) as Function1, 15000, 12, System.currentTimeMillis(), null, 16, null);
   }

   public fun plan(snap: Snapshot): MergeResult {
      return SyncMerge.INSTANCE.merge(this.readLocal(), SyncStateFile.INSTANCE.load(), snap, this.opts());
   }

   public fun buildSnapshot(): Snapshot {
      return SyncMerge.INSTANCE.buildSnapshot(this.readLocal(), SyncStateFile.INSTANCE.load(), System.currentTimeMillis());
   }

   public fun apply(snap: Snapshot): MergeResult {
      label111: {
         val var2: Byte = 6;
         var var3: Int = 0;

         val result: MergeResult;
         val c: SyncCounts;
         val likedChanged: Boolean;
         val playlistsChanged: Boolean;
         val savedChanged: Boolean;
         val eventsChanged: Boolean;
         val daysChanged: Boolean;
         while (true) {
            if (var3 >= var2) {
               throw new IllegalStateException("Data terus berubah saat digabung");
            }

            result = SyncMerge.INSTANCE.merge(INSTANCE.readLocal(), SyncStateFile.INSTANCE.load(), snap, INSTANCE.opts());
            c = result.getCounts();
            likedChanged = c.getNewLiked() > 0;
            playlistsChanged = c.getNewPlaylists() > 0 || c.getPlaylistsExtended() > 0;
            savedChanged = c.getNewSaved() > 0;
            eventsChanged = c.getNewEvents() > 0;
            daysChanged = c.getNewDays() > 0;

            try {
               val `$this$withMutableSnapshot_u24lambda_u240$iv`: MutableSnapshot = Companion.takeMutableSnapshot$default(
                  androidx.compose.runtime.snapshots.Snapshot.Companion, null, null, 3, null
               );
               var `hasError$iv`: Boolean = false;

               try {
                  try {
                     val var43: <unknown>;
                     val var44: Any;
                     try {
                        if (likedChanged) {
                           INSTANCE.replace(Store.INSTANCE.getLiked(), result.getLocal().getLiked());
                        }

                        if (playlistsChanged) {
                           INSTANCE.replace(Store.INSTANCE.getPlaylists(), result.getLocal().getPlaylists());
                        }

                        if (savedChanged) {
                           INSTANCE.replace(Store.INSTANCE.getSaved(), result.getLocal().getSaved());
                        }

                        if (eventsChanged) {
                           INSTANCE.replace(Store.INSTANCE.getEvents(), result.getLocal().getEvents());
                        }

                        if (daysChanged) {
                           INSTANCE.replace(Store.INSTANCE.getListeningDays(), result.getLocal().getDays());
                        }
                     } catch (var26: java.lang.Throwable) {
                        var43.restoreCurrent((androidx.compose.runtime.snapshots.Snapshot)var44);
                     }

                     var43.restoreCurrent((androidx.compose.runtime.snapshots.Snapshot)var44);
                  } catch (var27: java.lang.Throwable) {
                     `hasError$iv` = true;
                     throw var27;
                  }
               } catch (var28: java.lang.Throwable) {
                  if (!`hasError$iv`) {
                     `$this$withMutableSnapshot_u24lambda_u240$iv`.apply().check();
                  }

                  `$this$withMutableSnapshot_u24lambda_u240$iv`.dispose();
               }

               `$this$withMutableSnapshot_u24lambda_u240$iv`.apply().check();
               `$this$withMutableSnapshot_u24lambda_u240$iv`.dispose();
               break;
            } catch (var29: SnapshotApplyConflictException) {
               var3++;
            }
         }

         SyncStateFile.INSTANCE.save(SyncStateData.copy$default(result.getState(), null, null, System.currentTimeMillis(), 3, null));
         if (c.getNewSearches() > 0) {
            Store.INSTANCE.update(SyncStore::apply$lambda$0$1);
         }

         Store.INSTANCE.syncCommit(likedChanged, playlistsChanged, savedChanged, eventsChanged, daysChanged);
         Diag.INSTANCE.log("sync: applied $c");
         return result;
      }
   }

   private fun <T> replace(list: SnapshotStateList<T>, items: List<T>) {
      list.clear();
      list.addAll(items);
   }

   @JvmStatic
   fun `apply$lambda$0$1`(`$result`: MergeResult, it: Settings): Settings {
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
         `$result`.getLocal().getSearches(),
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
}
