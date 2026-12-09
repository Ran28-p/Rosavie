
package com.auralys.desktop

import kotlin.jvm.internal.SourceDebugExtension

private final val noise: Regex =
   new Regex(
      "\\s*[(\\[][^)\\]]*\\b(official|video|audio|lyrics?|lyric video|mv|m/v|hd|4k|visuali[sz]er|remaster(?:ed)?(?: \\d{4})?|\\d{4} remaster(?:ed)?)\\b[^)\\]]*[)\\]]",
      RegexOption.IGNORE_CASE
   )
   private final val remasterTail: Regex =
   new Regex("\\s+-\\s+(?:\\d{4}\\s+)?(?:remaster(?:ed)?|single version|album version|radio edit)\\b.*$", RegexOption.IGNORE_CASE)

private fun cleanTitle(title: String): String {
   val var5: java.lang.CharSequence = StringsKt.trim(remasterTail.replace(noise.replace(title, ""), "")).toString();
   return (if (StringsKt.isBlank(var5)) title else var5) as java.lang.String;
}

@JvmSynthetic
fun `access$cleanTitle`(title: java.lang.String): java.lang.String {
   return cleanTitle(title);
}
