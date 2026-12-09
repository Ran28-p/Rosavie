package com.auralys.desktop

private class FakeTrayApi : TrayApi {
   public open var supported: Boolean = true
      internal final set

   public final var failAdds: Int
      internal set

   public final var adds: Int
      internal set

   public final var removes: Int
      internal set

   public final var updates: Int
      internal set

   public final var handle: Long = 100L
      internal set

   public final var items: List<TrayItem>?
      internal set

   public final var tip: String?
      internal set

   public final var present: Boolean
      internal set

   public override fun add(items: List<TrayItem>, tooltip: String, handler: TrayHandler): Boolean {
      if (this.failAdds > 0) {
         this.failAdds += -1;
         return false;
      } else {
         val var4: Int = this.adds++;
         this.present = true;
         this.items = items;
         this.tip = tooltip;
         return true;
      }
   }

   public override fun update(items: List<TrayItem>, tooltip: String) {
      val var3: Int = this.updates++;
      this.items = items;
      this.tip = tooltip;
   }

   public override fun remove() {
      val var1: Int = this.removes++;
      this.present = false;
   }

   public override fun taskbarHandle(): Long {
      return this.handle;
   }
}
