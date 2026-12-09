package com.auralys.desktop

import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$itemsIndexed$2\n*L\n1#1,523:1\n*E\n"])
internal class `DetailScreensKt$LocalPlaylistScreen$lambda$3$0$$inlined$itemsIndexed$default$1` : Function1<Integer, Object> {
   fun `DetailScreensKt$LocalPlaylistScreen$lambda$3$0$$inlined$itemsIndexed$default$1`(`$key`: Function2, `$items`: java.util.List) {
      this.$key = `$key`;
      this.$items = `$items`;
   }

   fun invoke(index: Int): Any {
      return this.$key.invoke(index, this.$items.get(index));
   }
}
