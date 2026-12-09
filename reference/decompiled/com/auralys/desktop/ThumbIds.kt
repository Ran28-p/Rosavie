package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred

@StabilityInferred(parameters = 1)
public object ThumbIds {
   public const val LIKE: Int = 23041
   public const val PREVIOUS: Int = 23042
   public const val PLAY_PAUSE: Int = 23043
   public const val NEXT: Int = 23044
   public final val all: List<Int> = CollectionsKt.listOf(new Integer[]{23041, 23042, 23043, 23044})

   public fun action(id: Int): ThumbAction? {
      var var10000: ThumbAction;
      switch (id) {
         case 23041:
            var10000 = ThumbAction.LIKE;
            break;
         case 23042:
            var10000 = ThumbAction.PREVIOUS;
            break;
         case 23043:
            var10000 = ThumbAction.PLAY_PAUSE;
            break;
         case 23044:
            var10000 = ThumbAction.NEXT;
            break;
         default:
            var10000 = null;
      }

      return var10000;
   }
}
