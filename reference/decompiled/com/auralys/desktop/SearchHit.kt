package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.YTItem

@StabilityInferred(parameters = 0)
public class SearchHit(items: List<YTItem>, continuation: String?) {
   public final val items: List<YTItem>
   public final val continuation: String?

   init {
      this.items = items;
      this.continuation = continuation;
   }
}
