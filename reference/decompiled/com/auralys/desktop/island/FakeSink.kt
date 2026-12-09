package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Memory
import com.sun.jna.Pointer

@StabilityInferred(parameters = 0)
internal class FakeSink : IslandSink {
   public final var mem: Memory?
      internal set

   public final var w: Int
      internal set

   public final var h: Int
      internal set

   public final var presented: Int
      internal set

   public final var hidden: Int
      internal set

   public final var prepares: Int
      internal set

   public final var boxChanges: Int
      internal set

   public final var lastBox: BoxPx?
      internal set

   private final val gate: FrameGate = new FrameGate()

   public final var visible: Boolean
      private set

   public override fun prepare(w: Int, h: Int): IslandPixels {
      val need: Int = this.prepares++;
      this.w = w;
      this.h = h;
      val var6: Long = (long)w * h * 4;
      if (this.mem == null || this.mem.size() < (long)w * h * 4) {
         this.mem = new Memory(var6);
      }

      val var10000: Memory = this.mem;
      var10000.clear(var6);
      this.gate.reset(Pointer.nativeValue(this.mem as Pointer), w * h * 4);
      return new IslandPixels(Pointer.nativeValue(this.mem as Pointer), w * 4);
   }

   public override fun present(box: BoxPx): Boolean {
      val geometry: Boolean = !(this.lastBox == box) || !this.visible;
      if (!geometry && !this.gate.changed()) {
         return false;
      } else {
         var var4: Int = this.presented++;
         if (geometry) {
            var4 = this.boxChanges++;
         }

         this.lastBox = box;
         this.visible = true;
         return true;
      }
   }

   public override fun hide() {
      val var1: Int = this.hidden++;
      this.visible = false;
      this.gate.forceNext();
   }

   public fun release() {
      this.gate.release();
      if (this.mem != null) {
         this.mem.close();
      }

      this.mem = null;
   }

   public fun pixel(x: Int, y: Int): Int {
      val var10000: Memory = this.mem;
      return var10000.getInt(((long)y * (long)this.w + (long)x) * (long)4);
   }
}
