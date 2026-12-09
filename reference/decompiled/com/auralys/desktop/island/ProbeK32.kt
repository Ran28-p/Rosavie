package com.auralys.desktop.island

import com.sun.jna.Library
import com.sun.jna.Pointer
import com.sun.jna.WString

private interface ProbeK32 : Library {
   public abstract fun CreateEventW(a: Pointer?, manual: Boolean, initial: Boolean, name: WString?): Pointer? {
   }

   public abstract fun WaitForSingleObject(h: Pointer, ms: Int): Int {
   }
}
