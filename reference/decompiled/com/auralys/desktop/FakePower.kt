package com.auralys.desktop

import java.util.ArrayList

private class FakePower : PowerApi {
   public final val calls: ArrayList<Boolean> = new ArrayList()

   public final var closed: Boolean
      internal set

   public override fun hold(on: Boolean) {
      this.calls.add(on);
   }

   public override fun close() {
      this.closed = true;
   }
}
