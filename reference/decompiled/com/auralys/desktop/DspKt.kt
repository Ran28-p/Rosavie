package com.auralys.desktop

internal fun equalPower(p: Float): Pair<Float, Float> {
   return TuplesKt.to(
      (float)Math.cos((double)(p * (float) (Math.PI / 2))) * (float)Math.sqrt((double)2.0F),
      (float)Math.sin((double)(p * (float) (Math.PI / 2))) * (float)Math.sqrt((double)2.0F)
   );
}
