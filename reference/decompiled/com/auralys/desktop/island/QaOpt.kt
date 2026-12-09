package com.auralys.desktop.island

private class QaOpt(name: String,
   a: IslandConfig,
   b: IslandConfig,
   on: Set<QaScene>,
   off: Set<QaScene> = SetsKt.emptySet(),
   lyrics: Boolean = true,
   perf: Int = 2
) {
   public final val name: String
   public final val a: IslandConfig
   public final val b: IslandConfig
   public final val on: Set<QaScene>
   public final val off: Set<QaScene>
   public final val lyrics: Boolean
   public final val perf: Int

   init {
      this.name = name;
      this.a = a;
      this.b = b;
      this.on = on;
      this.off = off;
      this.lyrics = lyrics;
      this.perf = perf;
   }
}
