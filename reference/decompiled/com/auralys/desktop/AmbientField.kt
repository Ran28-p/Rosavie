package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.ui.graphics.Color

@StabilityInferred(parameters = 1)
public class AmbientField(base: Color, a: Color, b: Color, c: Color) : AmbientField(base, a, b, c) {
   public final val base: Color
   public final val a: Color
   public final val b: Color
   public final val c: Color

   fun AmbientField(base: Long, a: Long, b: Long, c: Long) {
      this.base = base;
      this.a = a;
      this.b = b;
      this.c = c;
   }
}
