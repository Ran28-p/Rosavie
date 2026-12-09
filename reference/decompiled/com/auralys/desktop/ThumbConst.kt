package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.util.ArrayList
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nTaskbarThumbsWin32.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/ThumbConst\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,553:1\n1#2:554\n1745#3:555\n1820#3,3:556\n1745#3:559\n1820#3,3:560\n*S KotlinDebug\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/ThumbConst\n*L\n102#1:555\n102#1:556,3\n101#1:559\n101#1:560,3\n*E\n"])
public object ThumbConst {
   public const val THB_ICON: Int = 2
   public const val THB_TOOLTIP: Int = 4
   public const val THB_FLAGS: Int = 8
   public const val THBF_DISABLED: Int = 1
   public const val THBF_HIDDEN: Int = 8
   public const val CLSCTX_INPROC_SERVER: Int = 1
   public const val COINIT_APARTMENTTHREADED: Int = 2
   public const val GWLP_WNDPROC: Int = -4
   public const val TIP_CHARS: Int = 260
   public const val CLSID_TASKBAR_LIST: String = "56FDF344-FD6D-11d0-958A-006097C9A090"
   public const val IID_TASKBAR_LIST3: String = "EA1AFB91-9E28-4B86-90E9-9E9F8A5EEFAF"

   public fun guid(text: String): ByteArray {
      val p: java.util.List = StringsKt.split$default(StringsKt.trim(text, new char[]{'{', '}'}), new char[]{'-'}, false, 0, 6, null);
      if (p.size() != 5
         || (p.get(0) as java.lang.String).length() != 8
         || (p.get(1) as java.lang.String).length() != 4
         || (p.get(2) as java.lang.String).length() != 4
         || (p.get(3) as java.lang.String).length() != 4
         || (p.get(4) as java.lang.String).length() != 12) {
         throw new IllegalArgumentException(("bad GUID $text").toString());
      } else {
         var var27: java.util.Collection = CollectionsKt.plus(
            CollectionsKt.plus(guid$le(p.get(0) as java.lang.String), guid$le(p.get(1) as java.lang.String)), guid$le(p.get(2) as java.lang.String)
         );
         var var15: java.lang.Iterable = StringsKt.chunked(p.get(3) as java.lang.CharSequence, 2);
         var `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10));

         for (Object item$iv$iv : var15) {
            `destination$iv$iv`.add((byte)Integer.parseInt(`item$iv$iv` as java.lang.String, CharsKt.checkRadix(16)));
         }

         var27 = CollectionsKt.plus(var27, `destination$iv$iv` as java.util.List);
         var15 = StringsKt.chunked(p.get(4) as java.lang.CharSequence, 2);
         `destination$iv$iv` = new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10));

         for (Object item$iv$iv : var15) {
            `destination$iv$iv`.add((byte)Integer.parseInt(var23 as java.lang.String, CharsKt.checkRadix(16)));
         }

         return CollectionsKt.toByteArray(CollectionsKt.plus(var27, `destination$iv$iv` as java.util.List));
      }
   }

   @JvmStatic
   fun `guid$le`(hex: java.lang.String): MutableList<java.lang.Byte> {
      val `$this$map$iv`: java.lang.Iterable = StringsKt.chunked(hex, 2);
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(`$this$map$iv`, 10));

      for (Object item$iv$iv : $this$map$iv) {
         `destination$iv$iv`.add((byte)Integer.parseInt(`item$iv$iv` as java.lang.String, CharsKt.checkRadix(16)));
      }

      return CollectionsKt.reversed(`destination$iv$iv` as java.util.List);
   }
}
