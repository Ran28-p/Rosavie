package com.auralys.desktop.island

public interface IslandEnv {
   public abstract fun monitor(cursorScreen: Boolean): MonitorPx {
   }

   public open fun fullscreen(): Boolean {
      return false;
   }

   public open fun cursor(): IntArray? {
      return null;
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @Deprecated
      @JvmStatic
      fun fullscreen(`$this`: IslandEnv): Boolean {
         return IslandEnv.access$fullscreen$jd(`$this`);
      }

      @Deprecated
      @JvmStatic
      fun cursor(`$this`: IslandEnv): IntArray {
         return IslandEnv.access$cursor$jd(`$this`);
      }
   }
}
