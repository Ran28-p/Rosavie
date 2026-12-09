package com.auralys.desktop

import com.sun.jna.Library
import com.sun.jna.Pointer
import com.sun.jna.ptr.PointerByReference

private interface Ole32 : Library {
   public abstract fun CoInitializeEx(reserved: Pointer?, coInit: Int): Int {
   }

   public abstract fun CoUninitialize() {
   }

   public abstract fun CoCreateInstance(clsid: Pointer, outer: Pointer?, clsContext: Int, iid: Pointer, out: PointerByReference): Int {
   }
}
