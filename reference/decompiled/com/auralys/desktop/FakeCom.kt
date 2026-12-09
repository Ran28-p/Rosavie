package com.auralys.desktop

import java.util.ArrayList

private class FakeCom(guard: ThumbGuard) : ThumbBarCom {
   private final val guard: ThumbGuard
   public final val log: ArrayList<String>

   public final var createHr: Int
      internal set

   public final var addHr: Int
      internal set

   public final var updateHr: Int
      internal set

   public final var throwOnAdd: Boolean
      internal set

   public final var onAdd: () -> Unit
      internal set

   public final var markerDuringCreate: Boolean
      internal set

   public final var markerDuringAdd: Boolean
      internal set

   public final var markerDuringUpdate: Boolean
      internal set

   public final var lastButtons: List<ThumbButtonSpec>
      internal set

   init {
      this.guard = guard;
      this.log = new ArrayList<>();
      this.onAdd = FakeCom::onAdd$lambda$0;
      this.lastButtons = CollectionsKt.emptyList();
   }

   public override fun create(): Int {
      this.log.add("create");
      this.markerDuringCreate = this.guard.markerPresent();
      return this.createHr;
   }

   public override fun add(hwnd: Long, buttons: List<ThumbButtonSpec>): Int {
      this.log.add("add");
      this.markerDuringAdd = this.guard.markerPresent();
      this.lastButtons = buttons;
      this.onAdd.invoke();
      if (this.throwOnAdd) {
         throw new IllegalStateException("boom");
      } else {
         return this.addHr;
      }
   }

   public override fun update(hwnd: Long, buttons: List<ThumbButtonSpec>): Int {
      this.log.add("update");
      this.markerDuringUpdate = this.guard.markerPresent();
      this.lastButtons = buttons;
      return this.updateHr;
   }

   public override fun release() {
      this.log.add("release");
   }

   public override fun dispose() {
      this.log.add("dispose");
   }

   @JvmStatic
   fun `onAdd$lambda$0`(): Unit {
      return Unit.INSTANCE;
   }
}
