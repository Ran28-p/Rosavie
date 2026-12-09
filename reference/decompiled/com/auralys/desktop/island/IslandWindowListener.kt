package com.auralys.desktop.island

public interface IslandWindowListener {
   public abstract fun move(x: Float, y: Float) {
   }

   public abstract fun leave() {
   }

   public abstract fun leftDown(x: Float, y: Float) {
   }

   public abstract fun leftUp(x: Float, y: Float) {
   }

   public abstract fun middle() {
   }

   public abstract fun right() {
   }

   public abstract fun wheel(steps: Int) {
   }

   public abstract fun display() {
   }

   public abstract fun overButton(): Boolean {
   }
}
