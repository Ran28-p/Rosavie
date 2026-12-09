package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.IOException

@StabilityInferred(parameters = 0)
public class HttpFailure(code: Int) : IOException("Server menolak (HTTP $code)") {
   public final val code: Int

   init {
      this.code = code;
   }
}
