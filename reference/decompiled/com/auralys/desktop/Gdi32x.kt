package com.auralys.desktop

import com.sun.jna.Library
import com.sun.jna.Pointer

private interface Gdi32x : Library {
   public abstract fun CreateBitmap(w: Int, h: Int, planes: Int, bitsPerPixel: Int, bits: Pointer?): Pointer? {
   }

   public abstract fun DeleteObject(obj: Pointer): Boolean {
   }
}
