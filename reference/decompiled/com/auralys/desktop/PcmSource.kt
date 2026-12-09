package com.auralys.desktop

public interface PcmSource : AutoCloseable {
   public val sampleRate: Int
   public val durationMs: Long

   public abstract fun next(): PcmBlock? {
   }

   public abstract fun seek(ms: Long): Long {
   }
}
