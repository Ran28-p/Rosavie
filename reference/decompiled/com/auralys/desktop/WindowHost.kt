package com.auralys.desktop

import androidx.compose.runtime.Composable
import androidx.compose.runtime.internal.FunctionKeyMeta
import androidx.compose.ui.Modifier

public interface WindowHost {
   public val maximized: Boolean

   public abstract fun close() {
   }

   public abstract fun minimize() {
   }

   public abstract fun toggleMaximize() {
   }

   @Composable
   @FunctionKeyMeta(key = 1661108604, startOffset = 4610, endOffset = 4675)
   public abstract fun DragArea(modifier: Modifier, content: () -> Unit) {
   }
}
