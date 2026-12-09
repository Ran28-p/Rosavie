package com.auralys.desktop

public interface RegistryApi {
   public abstract fun getString(path: String, name: String): String? {
   }

   public abstract fun setString(path: String, name: String, value: String): Boolean {
   }

   public abstract fun deleteValue(path: String, name: String): Boolean {
   }
}
