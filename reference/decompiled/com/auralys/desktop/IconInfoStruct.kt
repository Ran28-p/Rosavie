package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Pointer
import com.sun.jna.Structure
import com.sun.jna.Structure.FieldOrder

@FieldOrder(["fIcon", "xHotspot", "yHotspot", "hbmMask", "hbmColor"])
@StabilityInferred(parameters = 0)
public open class IconInfoStruct : Structure {
   public final var fIcon: Int
      private set

   public final var xHotspot: Int
      private set

   public final var yHotspot: Int
      private set

   public final var hbmMask: Pointer?
      private set

   public final var hbmColor: Pointer?
      private set

   public fun offsetOf(field: String): Int {
      return this.fieldOffset(field);
   }
}
