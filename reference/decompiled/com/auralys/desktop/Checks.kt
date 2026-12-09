package com.auralys.desktop

private class Checks {
   public final var pass: Int
      internal set

   public final var fail: Int
      internal set

   public fun check(name: String, ok: Boolean, detail: String = "") {
      if (ok) {
         val var4: Int = this.pass++;
      } else {
         val var5: Int = this.fail++;
      }

      System.out.println("${if (ok) "PASS " else "FAIL "}$name${if (detail.length() > 0) "  [$detail]" else ""}");
   }
}
