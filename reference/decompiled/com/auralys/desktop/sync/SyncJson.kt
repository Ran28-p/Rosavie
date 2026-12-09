package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonKt

@StabilityInferred(parameters = 1)
public object SyncJson {
   public final val json: Json = JsonKt.Json$default(null, SyncJson::json$lambda$0, 1, null)

   @JvmStatic
   fun JsonBuilder.`json$lambda$0`(): Unit {
      `$this$Json`.setIgnoreUnknownKeys(true);
      `$this$Json`.setExplicitNulls(false);
      `$this$Json`.setEncodeDefaults(true);
      `$this$Json`.setCoerceInputValues(true);
      return Unit.INSTANCE;
   }
}
