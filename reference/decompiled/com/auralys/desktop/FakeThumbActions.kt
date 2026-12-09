package com.auralys.desktop

import java.util.ArrayList

private class FakeThumbActions : ThumbActions {
   public final val calls: ArrayList<String> = new ArrayList()

   public override fun like() {
      this.calls.add("like");
   }

   public override fun previous() {
      this.calls.add("previous");
   }

   public override fun playPause() {
      this.calls.add("playPause");
   }

   public override fun next() {
      this.calls.add("next");
   }
}
