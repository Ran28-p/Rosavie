package com.auralys.desktop

import com.auralys.desktop.HotkeyApi.Listener
import java.util.HashSet
import kotlin.jvm.internal.SourceDebugExtension

@SourceDebugExtension(["SMAP\nDevSystemTest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevSystemTest.kt\ncom/auralys/desktop/FakeHotkeyApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,534:1\n3076#2,3:535\n*S KotlinDebug\n*F\n+ 1 DevSystemTest.kt\ncom/auralys/desktop/FakeHotkeyApi\n*L\n32#1:535,3\n*E\n"])
private class FakeHotkeyApi : HotkeyApi {
   public final var startCalls: Int
      internal set

   public final var started: Boolean
      internal set

   public final var lastWanted: List<HotkeySpec> = CollectionsKt.emptyList()
      internal set

   public final val owned: HashSet<Int> = new HashSet()
   public final val registered: HashSet<Int> = new HashSet()

   public final var listener: Listener?
      internal set

   public override fun start(listener: Listener): Boolean {
      val var2: Int = this.startCalls++;
      this.started = true;
      this.listener = listener;
      return true;
   }

   public override fun setWanted(specs: List<HotkeySpec>) {
      this.lastWanted = specs;
      CollectionsKt.removeAll(this.registered, FakeHotkeyApi::setWanted$lambda$0);

      for (HotkeySpec s : specs) {
         if (!this.registered.contains(s.getId())) {
            if (this.owned.contains(s.getId())) {
               if (this.listener != null) {
                  this.listener.onRegistered(s, 1409);
               }
            } else {
               this.registered.add(s.getId());
               if (this.listener != null) {
                  this.listener.onRegistered(s, 0);
               }
            }
         }
      }
   }

   public override fun stop() {
      this.started = false;
      this.registered.clear();
   }

   public fun fire(id: Int): Unit? {
      val var10000: Unit;
      if (this.listener != null) {
         this.listener.onHotkey(id);
         var10000 = Unit.INSTANCE;
      } else {
         var10000 = null;
      }

      return var10000;
   }

   @JvmStatic
   fun `setWanted$lambda$0`(`$specs`: java.util.List, id: Int): Boolean {
      val `$this$none$iv`: java.lang.Iterable = `$specs`;
      val var10000: Boolean;
      if (`$specs` is java.util.Collection && (`$specs` as java.util.Collection).isEmpty()) {
         var10000 = true;
      } else {
         for (Object element$iv : $this$none$iv) {
            if ((`element$iv` as HotkeySpec).getId() == id) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }
}
