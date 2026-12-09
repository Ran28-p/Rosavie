package com.auralys.desktop.poster

internal fun keepLargest(alpha: ByteArray, w: Int, h: Int) {
   val label: IntArray = new int[w * h];
   var best: Int = 0;
   var bestSize: Int = 0;
   var next: Int = 0;
   val queue: IntArray = new int[w * h];
   var i: Int = 0;

   for (int var9 = alpha.length; start < var9; start++) {
      if ((alpha[i] and 255) >= 32 && label[i] == 0) {
         next++;
         var head: Int = 0;
         queue[0++] = i;
         label[i] = next;

         var tail: Int;
         while (head < tail) {
            val p: Int = queue[head++];
            val x: Int = p % w;
            val y: Int = p / w;
            if (x > 0 && label[p - 1] == 0 && (alpha[p - 1] and 255) >= 32) {
               label[p - 1] = next;
               queue[tail++] = p - 1;
            }

            if (x < w - 1 && label[p + 1] == 0 && (alpha[p + 1] and 255) >= 32) {
               label[p + 1] = next;
               queue[tail++] = p + 1;
            }

            if (y > 0 && label[p - w] == 0 && (alpha[p - w] and 255) >= 32) {
               label[p - w] = next;
               queue[tail++] = p - w;
            }

            if (y < h - 1 && label[p + w] == 0 && (alpha[p + w] and 255) >= 32) {
               label[p + w] = next;
               queue[tail++] = p + w;
            }
         }

         if (tail > bestSize) {
            bestSize = tail;
            best = next;
         }
      }
   }

   i = 0;

   for (int var16 = alpha.length; start < var16; start++) {
      if (label[i] != best) {
         alpha[i] = 0;
      }
   }
}

internal fun PosterState.clean(): PosterState {
   `$this$clean`.setGrade(PosterGrade.ASLI);
   `$this$clean`.setFxBloom(0.0F);
   `$this$clean`.setFxLeak(0.0F);
   `$this$clean`.setFxStreak(0.0F);
   `$this$clean`.setFxSparkle(0.0F);
   `$this$clean`.setFxGrain(0.0F);
   `$this$clean`.setFxRim(0.0F);
   `$this$clean`.getStickers().clear();
   `$this$clean`.getStickerImages().clear();
   `$this$clean`.setSelectedSticker(-1);
   `$this$clean`.setPreset(null);
   return `$this$clean`;
}
