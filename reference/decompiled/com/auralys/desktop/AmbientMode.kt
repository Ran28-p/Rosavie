package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nAmbientMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AmbientMode.kt\ncom/auralys/desktop/AmbientMode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,564:1\n85#2:565\n117#2,2:566\n85#2:568\n117#2,2:569\n*S KotlinDebug\n*F\n+ 1 AmbientMode.kt\ncom/auralys/desktop/AmbientMode\n*L\n95#1:565\n95#1:566,2\n99#1:568\n99#1:569,2\n*E\n"])
public object AmbientMode {
   public final var active: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (active$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         active$delegate.setValue(var1);
      }


   public final var chrome: Boolean by SnapshotStateKt.mutableStateOf$default(true, null, 2, null)
      public final get() {
         return (chrome$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         chrome$delegate.setValue(var1);
      }


   public final val idle: IdleClock = new IdleClock(3000L)

   public final var awakeLock: AwakeLock = (new WindowsAwakeLock()) as AwakeLock
      internal set

   public fun open() {
      idle.poke(AmbientModeKt.nowMs());
      this.setChrome(true);
      this.setActive(true);
   }

   public fun close() {
      this.setActive(false);
      this.setChrome(true);
   }

   public fun toggle(hasSong: Boolean) {
      if (this.getActive()) {
         this.close();
      } else if (hasSong) {
         this.open();
      } else {
         Toasts.show$default(Toasts.INSTANCE, "Putar lagu dulu untuk membuka Mode ambient.", false, null, null, 14, null);
      }
   }

   public fun poke() {
      idle.poke(AmbientModeKt.nowMs());
   }
}
