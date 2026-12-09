package com.auralys.desktop

import androidx.compose.runtime.Composer
import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.geometry.Offset
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overlay.kt\ncom/auralys/desktop/Overlay\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,248:1\n85#2:249\n117#2,2:250\n85#2:252\n117#2,2:253\n85#2:255\n117#2,2:256\n*S KotlinDebug\n*F\n+ 1 Overlay.kt\ncom/auralys/desktop/Overlay\n*L\n107#1:249\n107#1:250,2\n109#1:252\n109#1:253,2\n118#1:255\n118#1:256,2\n*E\n"])
public object Overlay {
   public final var dialog: ((() -> Unit) -> Unit)? by SnapshotStateKt.mutableStateOf$default(null, null, 2, null)
      public final get() {
         return (dialog$delegate as State).getValue() as ((() -> Unit)?, Composer?, Int?) -> Unit;
      }

      public final set(<set-?>) {
         dialog$delegate.setValue(var1);
      }


   public final var menu: MenuSpec? by SnapshotStateKt.mutableStateOf$default(null, null, 2, null)
      public final get() {
         return (menu$delegate as State).getValue() as MenuSpec;
      }

      public final set(<set-?>) {
         menu$delegate.setValue(var1);
      }


   public final var busy: Boolean by SnapshotStateKt.mutableStateOf$default(false, null, 2, null)
      public final get() {
         return (busy$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         busy$delegate.setValue(var1);
      }


   public fun showDialog(content: (() -> Unit) -> Unit) {
      this.setMenu(null);
      this.setDialog(content);
   }

   public fun closeDialog() {
      this.setDialog(null);
      this.setBusy(false);
   }

   public fun dismissByUser() {
      if (!this.getBusy()) {
         this.closeDialog();
      }
   }

   public fun showMenu(at: Offset, entries: List<MenuEntry?>, title: String? = ...) {
      this.setMenu(new MenuSpec(at, entries, title, null));
   }

   public fun replaceMenu(spec: MenuSpec) {
      this.setMenu(spec);
   }

   public fun closeMenu() {
      this.setMenu(null);
   }
}
