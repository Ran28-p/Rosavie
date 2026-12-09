package com.auralys.desktop

private class Checks2 {
   public final var total: Int
      internal set

   public final var fails: Int
      internal set

   public fun check(name: String, ok: Boolean, detail: String = "") {
      var var4: Int = this.total++;
      if (!ok) {
         var4 = this.fails++;
         System.out.println("  FAIL $name $detail");
      }
   }
}
