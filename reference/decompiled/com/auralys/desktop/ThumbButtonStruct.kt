package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Pointer
import com.sun.jna.Structure
import com.sun.jna.Structure.FieldOrder

@FieldOrder(["dwMask", "iId", "iBitmap", "hIcon", "szTip", "dwFlags"])
@StabilityInferred(parameters = 0)
public open class ThumbButtonStruct : Structure {
   public final var dwMask: Int
      private set

   public final var iId: Int
      private set

   public final var iBitmap: Int
      private set

   public final var hIcon: Pointer?
      private set

   public final var szTip: CharArray = new char[260]
      private set

   public final var dwFlags: Int
      private set

   public fun offsetOf(field: String): Int {
      return this.fieldOffset(field);
   }
}
