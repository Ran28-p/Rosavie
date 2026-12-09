package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.models.SongItem
import com.metrolist.innertube.models.YTItem

@StabilityInferred(parameters = 1)
public class Detail(kind: String,
   title: String,
   subtitle: String,
   thumb: String?,
   round: Boolean,
   description: String?,
   songs: List<SongItem>,
   sections: List<Pair<String, List<YTItem>>>,
   continuation: String? = null
) {
   public final val kind: String
   public final val title: String
   public final val subtitle: String
   public final val thumb: String?
   public final val round: Boolean
   public final val description: String?
   public final val songs: List<SongItem>
   public final val sections: List<Pair<String, List<YTItem>>>
   public final val continuation: String?

   init {
      this.kind = kind;
      this.title = title;
      this.subtitle = subtitle;
      this.thumb = thumb;
      this.round = round;
      this.description = description;
      this.songs = songs;
      this.sections = sections;
      this.continuation = continuation;
   }
}
