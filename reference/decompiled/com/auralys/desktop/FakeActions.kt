package com.auralys.desktop

import java.util.ArrayList

private class FakeActions : PlayerActions {
   public final val calls: ArrayList<String> = new ArrayList()

   public final var failNext: Boolean
      internal set

   public override fun playPause() {
      this.calls.add("playPause");
   }

   public override fun next() {
      if (this.failNext) {
         throw new IllegalStateException("boom");
      } else {
         this.calls.add("next");
      }
   }

   public override fun previous() {
      this.calls.add("previous");
   }

   public override fun stop() {
      this.calls.add("stop");
   }

   public override fun volumeUp() {
      this.calls.add("volumeUp");
   }

   public override fun volumeDown() {
      this.calls.add("volumeDown");
   }
}
