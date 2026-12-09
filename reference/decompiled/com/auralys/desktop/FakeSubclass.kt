package com.auralys.desktop

import java.util.ArrayList

private class FakeSubclass : WindowSubclass {
   public final val log: ArrayList<String> = new ArrayList()

   public final var installOk: Boolean = true
      internal set

   public final var isOn: Boolean = true
      internal set

   public override fun install(hwnd: Long): Boolean {
      this.log.add("install");
      return this.installOk;
   }

   public override fun setEnabled(on: Boolean) {
      this.isOn = on;
      this.log.add("enabled=$on");
   }

   public override fun uninstall() {
      this.log.add("uninstall");
   }
}
