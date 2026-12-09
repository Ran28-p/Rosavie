package com.auralys.desktop.island

import com.sun.jna.Library
import com.sun.jna.Pointer
import com.sun.jna.ptr.PointerByReference

private interface Gdi32 : Library {
   public abstract fun CreateCompatibleDC(dc: Pointer?): Pointer? {
   }

   public abstract fun CreateDIBSection(dc: Pointer?, bmi: Pointer, usage: Int, bits: PointerByReference, section: Pointer?, offset: Int): Pointer? {
   }

   public abstract fun SelectObject(dc: Pointer, obj: Pointer): Pointer? {
   }

   public abstract fun DeleteObject(obj: Pointer): Boolean {
   }

   public abstract fun DeleteDC(dc: Pointer): Boolean {
   }
}
