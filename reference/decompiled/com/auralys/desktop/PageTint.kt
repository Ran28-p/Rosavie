package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.internal.StabilityInferred
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.graphics.Color

@StabilityInferred(parameters = 1)
public object PageTint {
   private final val owners: SnapshotStateList<Pair<Any, Color?>> = SnapshotStateKt.mutableStateListOf()

   public final val current: Color?
      public final get() {
         val var10000: Pair = CollectionsKt.lastOrNull(owners as java.util.List) as Pair;
         return if (var10000 != null) var10000.getSecond() as Color else null;
      }


   public fun put(owner: Any, tint: Color?) {
      CollectionsKt.removeAll(owners as java.util.List, PageTint::put_0Yiz4hI$lambda$0);
      owners.add(TuplesKt.to(owner, tint));
   }

   public fun remove(owner: Any) {
      CollectionsKt.removeAll(owners as java.util.List, PageTint::remove$lambda$0);
   }

   @JvmStatic
   fun `put_0Yiz4hI$lambda$0`(`$owner`: Any, it: Pair): Boolean {
      return it.getFirst() === `$owner`;
   }

   @JvmStatic
   fun `remove$lambda$0`(`$owner`: Any, it: Pair): Boolean {
      return it.getFirst() === `$owner`;
   }
}
