package com.auralys.desktop

public interface HotkeyApi {
   public abstract fun start(listener: com.auralys.desktop.HotkeyApi.Listener): Boolean {
   }

   public abstract fun setWanted(specs: List<HotkeySpec>) {
   }

   public abstract fun stop() {
   }

   public interface Listener {
      public abstract fun onHotkey(id: Int) {
      }

      public abstract fun onRegistered(spec: HotkeySpec, error: Int) {
      }
   }
}
