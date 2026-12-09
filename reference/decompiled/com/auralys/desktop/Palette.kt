package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object Palette {
   public final var search: SearchModel?
      internal set

   private final val content: (() -> Unit) -> Unit
   internal final var seedQuery: String = ""

   public final val isOpen: Boolean
      public final get() {
         return Overlay.INSTANCE.getDialog() === content;
      }


   public fun open() {
      Overlay.INSTANCE.showDialog(content);
   }

   public fun toggle() {
      if (this.isOpen()) {
         Overlay.INSTANCE.closeDialog();
      } else if (Overlay.INSTANCE.getDialog() == null && Overlay.INSTANCE.getMenu() == null) {
         this.open();
      }
   }
}
