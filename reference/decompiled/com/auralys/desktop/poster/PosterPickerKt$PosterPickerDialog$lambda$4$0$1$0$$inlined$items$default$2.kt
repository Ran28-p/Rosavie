package com.auralys.desktop.poster

import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.SourceDebugExtension

// $VF: Class flags could not be determined
@SourceDebugExtension(["SMAP\nLazyDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt$items$2\n*L\n1#1,523:1\n*E\n"])
internal class `PosterPickerKt$PosterPickerDialog$lambda$4$0$1$0$$inlined$items$default$2` : Function1<Integer, Object> {
   fun `PosterPickerKt$PosterPickerDialog$lambda$4$0$1$0$$inlined$items$default$2`(`$key`: Function1, `$items`: java.util.List) {
      this.$key = `$key`;
      this.$items = `$items`;
   }

   fun invoke(index: Int): Any {
      return this.$key.invoke(this.$items.get(index));
   }
}
