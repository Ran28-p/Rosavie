package com.auralys.desktop

import java.io.File

public fun instanceTest() {
   System.setProperty("auralys.data", new File(System.getProperty("java.io.tmpdir"), "auralys-instance-test").getPath());
   val first: Boolean = SingleInstance.INSTANCE.claim();
   System.out.println("claim=$first pid=${ProcessHandle.current().pid()}");
   if (!first) {
      System.exit(0);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   } else {
      val until: Long = System.currentTimeMillis() + 12000;
      var woke: Boolean = false;

      while (System.currentTimeMillis() < until) {
         if (SingleInstance.INSTANCE.woken()) {
            woke = true;
            System.out.println("woken by the second start");
            break;
         }

         Thread.sleep(200L);
      }

      System.out.println(if (woke) "INSTANCE OK" else "INSTANCE PROBLEM (nobody woke the first start)");
      System.exit(if (woke) 0 else 1);
      throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
   }
}
