package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.sun.jna.Function
import com.sun.jna.Memory
import com.sun.jna.Native
import com.sun.jna.Pointer
import com.sun.jna.Structure
import com.sun.jna.ptr.PointerByReference
import java.util.ArrayList
import java.util.HashMap
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nTaskbarThumbsWin32.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/Win32ThumbBarCom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,553:1\n1#2:554\n12850#3:555\n13197#3,3:556\n2208#4,3:559\n2118#4,4:562\n2199#4,2:566\n*S KotlinDebug\n*F\n+ 1 TaskbarThumbsWin32.kt\ncom/auralys/desktop/Win32ThumbBarCom\n*L\n275#1:555\n275#1:556,3\n276#1:559,3\n320#1:562,4\n333#1:566,2\n*E\n"])
public class Win32ThumbBarCom : ThumbBarCom {
   private final val ole: Ole32 by LazyKt.lazy(Win32ThumbBarCom::ole_delegate$lambda$0)
      private final get() {
         return this.ole$delegate.getValue() as Ole32;
      }


   private final val gdi: Gdi32x by LazyKt.lazy(Win32ThumbBarCom::gdi_delegate$lambda$0)
      private final get() {
         return this.gdi$delegate.getValue() as Gdi32x;
      }


   private final val user: User32x by LazyKt.lazy(Win32ThumbBarCom::user_delegate$lambda$0)
      private final get() {
         return this.user$delegate.getValue() as User32x;
      }


   private final var obj: Pointer?
   private final val icons: HashMap<ThumbIcon, Pointer> = new HashMap()

   public override fun create(): Int {
      this.release();
      val ref: PointerByReference = new PointerByReference();
      val iid: Memory = new Memory(16L);
      iid.write(0L, ThumbConst.INSTANCE.guid("56FDF344-FD6D-11d0-958A-006097C9A090"), 0, 16);
      val hr: Memory = new Memory(16L);
      hr.write(0L, ThumbConst.INSTANCE.guid("EA1AFB91-9E28-4B86-90E9-9E9F8A5EEFAF"), 0, 16);
      val var7: Int = this.getOle().CoCreateInstance(iid as Pointer, null, 1, hr as Pointer, ref);
      if (var7 < 0) {
         return var7;
      } else {
         val var10000: Pointer = ref.getValue();
         if (var10000 == null) {
            return -1;
         } else {
            this.obj = var10000;
            val var9: Int = this.call(var10000, ThumbVtable.INSTANCE.getHR_INIT());
            if (var9 < 0) {
               this.release();
               return var9;
            } else {
               return 0;
            }
         }
      }
   }

   public override fun add(hwnd: Long, buttons: List<ThumbButtonSpec>): Int {
      return this.send(ThumbVtable.INSTANCE.getADD_BUTTONS(), hwnd, buttons);
   }

   public override fun update(hwnd: Long, buttons: List<ThumbButtonSpec>): Int {
      return this.send(ThumbVtable.INSTANCE.getUPDATE_BUTTONS(), hwnd, buttons);
   }

   private fun send(slot: Int, hwnd: Long, buttons: List<ThumbButtonSpec>): Int {
      if (this.obj == null) {
         return -1;
      } else {
         val p: Pointer = this.obj;
         if (!buttons.isEmpty() && buttons.size() <= 7) {
            val var10000: Array<Structure> = new ThumbButtonStruct().toArray(buttons.size());
            val `$this$forEachIndexed$iv`: Array<Any> = var10000;
            val `destination$iv$iv`: java.util.Collection = new ArrayList(var10000.length);

            for (Object item$iv$iv : $this$map$iv) {
               val var15: Structure = i as Structure;
               `destination$iv$iv`.add(var15 as ThumbButtonStruct);
            }

            val arr: java.util.List = `destination$iv$iv` as java.util.List;
            val var22: java.lang.Iterable = buttons;
            var var25: Int = 0;

            for (Object item$iv : $this$forEachIndexed$iv) {
               val var28: Int = var25++;
               if (var28 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               val var29: ThumbButtonSpec = var27 as ThumbButtonSpec;
               val var31: ThumbButtonStruct = arr.get(var28) as ThumbButtonStruct;
               var31.dwMask = 14;
               var31.iId = var29.getId();
               var31.iBitmap = 0;
               var31.hIcon = this.icon(var29.getIcon());
               val var17: CharArray = new char[260];
               val var33: CharArray = StringsKt.take(var29.getTooltip(), 259).toCharArray();
               ArraysKt.copyInto$default(var33, var17, 0, 0, 0, 14, null);
               var31.szTip = var17;
               var31.dwFlags = (if (!var29.getEnabled()) 1 else 0) or (if (var29.getHidden()) 8 else 0);
               var31.write();
            }

            return this.call(p, slot, new Pointer(hwnd), buttons.size(), (arr.get(0) as ThumbButtonStruct).getPointer());
         } else {
            return -1;
         }
      }
   }

   private fun icon(which: ThumbIcon): Pointer? {
      val size: Pointer = this.icons.get(which);
      if (size != null) {
         return size;
      } else {
         val dark: Win32ThumbBarCom = this;

         var h: Any;
         try {
            h = Result.constructor-impl(dark.getUser().GetSystemMetrics(49));
         } catch (var6: java.lang.Throwable) {
            h = Result.constructor-impl(ResultKt.createFailure(var6));
         }

         val var7: Int = RangesKt.coerceIn(((if (Result.isFailure-impl(h)) 16 else h) as java.lang.Number).intValue(), 16, 32);
         val var10000: Pointer = this.makeIcon(ThumbGlyphs.INSTANCE.render(which, var7, TaskbarTheme.INSTANCE.systemUsesLight() == true), var7);
         if (var10000 == null) {
            return null;
         } else {
            this.icons.put(which, var10000);
            return var10000;
         }
      }
   }

   private fun makeIcon(argb: IntArray, size: Int): Pointer? {
      val pixels: Memory = new Memory(size * size * 4L);
      var color: Int = 0;
      val mask: Int = argb.length;
      val info: IntArray = new int[argb.length];

      for (; color < mask; color++) {
         info[color] = ThumbGlyphs.INSTANCE.premultiply(argb[color]);
      }

      pixels.write(0L, info, 0, argb.length);
      val var10000: Pointer = this.getGdi().CreateBitmap(size, size, 1, 32, pixels as Pointer);
      if (var10000 == null) {
         return null;
      } else {
         val var12: Pointer = this.getGdi().CreateBitmap(size, size, 1, 1, null);
         if (var12 == null) {
            this.getGdi().DeleteObject(var10000);
            return null;
         } else {
            val var13: IconInfoStruct = new IconInfoStruct();
            var13.fIcon = 1;
            var13.hbmMask = var12;
            var13.hbmColor = var10000;
            var13.write();
            val var14: User32x = this.getUser();
            val var10001: Pointer = var13.getPointer();
            val h: Pointer = var14.CreateIconIndirect(var10001);
            this.getGdi().DeleteObject(var10000);
            this.getGdi().DeleteObject(var12);
            return h;
         }
      }
   }

   internal fun debugBuildIcons(): Int {
      val `$this$count$iv`: java.lang.Iterable = ThumbIcon.getEntries() as java.lang.Iterable;
      val var10000: Int;
      if (`$this$count$iv` is java.util.Collection && (`$this$count$iv` as java.util.Collection).isEmpty()) {
         var10000 = 0;
      } else {
         val `count$iv`: Int = 0;

         for (Object element$iv : $this$count$iv) {
            if (this.icon(`element$iv` as ThumbIcon) != null) {
               if (++`count$iv` < 0) {
                  CollectionsKt.throwCountOverflow();
               }
            }
         }

         var10000 = `count$iv`;
      }

      this.dispose();
      return var10000;
   }

   public override fun release() {
      if (this.obj != null) {
         val p: Pointer = this.obj;
         this.obj = null;
         val var2: Win32ThumbBarCom = this;

         try {
            val var7: Any = Result.constructor-impl(var2.call(p, ThumbVtable.INSTANCE.getRELEASE()));
         } catch (var5: java.lang.Throwable) {
            val `$this$release_u24lambda_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var5));
         }
      }
   }

   public override fun dispose() {
      this.release();

      val `$this$forEach$iv`: java.lang.Iterable;
      for (Object element$iv : $this$forEach$iv) {
         val h: Pointer = `element$iv` as Pointer;
         val var7: Win32ThumbBarCom = this;

         try {
            val var13: User32x = var7.getUser();
            val var12: Any = Result.constructor-impl(var13.DestroyIcon(h));
         } catch (var10: java.lang.Throwable) {
            val `$this$dispose_u24lambda_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var10));
         }
      }

      this.icons.clear();
   }

   private fun call(self: Pointer, slot: Int, vararg args: Any?): Int {
      val fn: Pointer = self.getPointer(0L).getPointer((long)slot * (long)Native.POINTER_SIZE);
      val all: Array<Any> = new Object[args.length + 1];
      all[0] = self;
      ArraysKt.copyInto$default(args, all, 1, 0, 0, 12, null);
      return Function.getFunction(fn, 63).invokeInt(all);
   }

   @JvmStatic
   fun `ole_delegate$lambda$0`(): Ole32 {
      return Native.load("ole32", Ole32.class) as Ole32;
   }

   @JvmStatic
   fun `gdi_delegate$lambda$0`(): Gdi32x {
      return Native.load("gdi32", Gdi32x.class) as Gdi32x;
   }

   @JvmStatic
   fun `user_delegate$lambda$0`(): User32x {
      return Native.load("user32", User32x.class) as User32x;
   }
}
