package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 0)
internal class Checks {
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

      System.out.println("${if (ok) "PASS  " else "FAIL  "}$name${if (!ok && detail.length() > 0) "  -> $detail" else ""}");
   }

   public fun done(label: String): Nothing {
      System.out.println("");
      System.out
         .println(if (this.fail == 0) "$label: ALL PASS (${this.pass} checks)" else "$label: FAILED (${this.fail} of ${this.pass + this.fail} checks failed)");
      System.out.flush();
      System.exit(if (this.fail == 0) 0 else 1);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}
