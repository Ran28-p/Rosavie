package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Pointer
import java.nio.ByteBuffer

@StabilityInferred(parameters = 0)
public class FrameGate {
   private final var cur: ByteBuffer?
   private final var prev: ByteBuffer?
   private final var force: Boolean = true

   public fun reset(addr: Long, bytes: Int) {
      this.cur = new Pointer(addr).getByteBuffer(0L, (long)bytes);
      this.prev = ByteBuffer.allocateDirect(bytes);
      this.force = true;
   }

   public fun forceNext() {
      this.force = true;
   }

   public fun release() {
      this.cur = null;
      this.prev = null;
   }

   public fun changed(): Boolean {
      if (this.cur == null) {
         return true;
      } else {
         val c: ByteBuffer = this.cur;
         if (this.prev == null) {
            return true;
         } else {
            val p: ByteBuffer = this.prev;
            this.cur.clear();
            p.clear();
            if (!this.force && c.mismatch(p) == -1) {
               return false;
            } else {
               this.force = false;
               c.clear();
               p.clear();
               p.put(c);
               return true;
            }
         }
      }
   }
}
