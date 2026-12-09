package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import java.io.FileNotFoundException
import java.io.IOException
import java.net.ConnectException
import java.net.SocketException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.net.http.HttpTimeoutException
import java.nio.channels.ClosedChannelException
import java.nio.file.FileSystemException
import java.nio.file.NoSuchFileException
import java.util.ArrayList
import javax.net.ssl.SSLException
import javax.sound.sampled.LineUnavailableException
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.TimeoutCancellationException

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nErrors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Errors.kt\ncom/auralys/desktop/Errors\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n3076#2,3:99\n2091#2,3:102\n2091#2,3:105\n2091#2,3:108\n812#2,12:111\n2091#2,3:124\n2091#2,3:127\n2091#2,3:130\n812#2,12:133\n812#2,12:145\n2091#2,3:157\n2091#2,3:160\n2091#2,3:163\n2091#2,3:166\n1#3:123\n*S KotlinDebug\n*F\n+ 1 Errors.kt\ncom/auralys/desktop/Errors\n*L\n28#1:99,3\n36#1:102,3\n42#1:105,3\n47#1:108,3\n47#1:111,12\n48#1:124,3\n49#1:127,3\n50#1:130,3\n55#1:133,12\n65#1:145,12\n74#1:157,3\n76#1:160,3\n78#1:163,3\n79#1:166,3\n*E\n"])
public object Errors {
   private fun chain(e: Throwable): List<Throwable> {
      val out: ArrayList = new ArrayList(4);

      for (java.lang.Throwable var10 = e; var10 != null && out.size() < 8; var10 = var10.getCause()) {
         val `$this$none$iv`: java.lang.Iterable = out;
         var var10000: Boolean;
         if (out is java.util.Collection && (out as java.util.Collection).isEmpty()) {
            var10000 = true;
         } else {
            label51: {
               for (Object element$iv : $this$none$iv) {
                  if (`element$iv` as java.lang.Throwable === var10) {
                     var10000 = false;
                     break label51;
                  }
               }

               var10000 = true;
            }
         }

         if (!var10000) {
            break;
         }

         out.add(var10);
      }

      return out;
   }

   private fun isDiskFull(e: Throwable): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.chain(e);
      val var9: Boolean;
      if (`$this$any$iv` is java.util.Collection && (`$this$any$iv` as java.util.Collection).isEmpty()) {
         var9 = false;
      } else {
         for (Object element$iv : $this$any$iv) {
            val t: java.lang.Throwable = `element$iv` as java.lang.Throwable;
            var var10000: java.lang.String = (`element$iv` as java.lang.Throwable).getMessage();
            if (var10000 == null) {
               var10000 = "";
            }

            if (t is IOException
               && (
                  StringsKt.contains(var10000, "not enough space", true)
                     || StringsKt.contains(var10000, "No space left", true)
                     || StringsKt.contains(var10000, "disk is full", true)
               )) {
               return true;
            }
         }

         var9 = false;
      }

      return var9;
   }

   private fun isLocalFile(e: Throwable): Boolean {
      val `$this$any$iv`: java.lang.Iterable = this.chain(e);
      var var10000: Boolean;
      if (`$this$any$iv` is java.util.Collection && (`$this$any$iv` as java.util.Collection).isEmpty()) {
         var10000 = false;
      } else {
         val var4: java.util.Iterator = `$this$any$iv`.iterator();

         while (true) {
            if (!var4.hasNext()) {
               var10000 = false;
               break;
            }

            val it: java.lang.Throwable = var4.next() as java.lang.Throwable;
            if (it is NoSuchFileException || it is FileNotFoundException || it is FileSystemException) {
               var10000 = true;
               break;
            }
         }
      }

      return var10000 || this.isDiskFull(e);
   }

   public fun isNetwork(e: Throwable): Boolean {
      val all: java.util.List = this.chain(e);
      var `$this$any$iv`: java.lang.Iterable = all;
      var var10000: Boolean;
      if (all is java.util.Collection && (all as java.util.Collection).isEmpty()) {
         var10000 = false;
      } else {
         val var5: java.util.Iterator = `$this$any$iv`.iterator();

         while (true) {
            if (!var5.hasNext()) {
               var10000 = false;
               break;
            }

            if (var5.next() as java.lang.Throwable is HttpFailure) {
               var10000 = true;
               break;
            }
         }
      }

      if (var10000) {
         `$this$any$iv` = all;
         val var26: java.util.Collection = new ArrayList();

         for (Object element$iv$iv : $this$any$iv) {
            if (`element$iv$iv` is HttpFailure) {
               var26.add(`element$iv$iv`);
            }
         }

         val var18: HttpFailure = CollectionsKt.first(var26 as java.util.List) as HttpFailure;
         return var18.getCode() == 429 || var18.getCode() >= 500;
      } else {
         `$this$any$iv` = all;
         if (all is java.util.Collection && (all as java.util.Collection).isEmpty()) {
            var10000 = false;
         } else {
            val var19: java.util.Iterator = `$this$any$iv`.iterator();

            while (true) {
               if (!var19.hasNext()) {
                  var10000 = false;
                  break;
               }

               val var27: java.lang.Throwable = var19.next() as java.lang.Throwable;
               if (var27 is UnknownHostException || var27 is ConnectException || var27 is SocketException || var27 is SocketTimeoutException) {
                  var10000 = true;
                  break;
               }
            }
         }

         if (var10000) {
            return true;
         } else {
            `$this$any$iv` = all;
            if (all is java.util.Collection && (all as java.util.Collection).isEmpty()) {
               var10000 = false;
            } else {
               val var20: java.util.Iterator = `$this$any$iv`.iterator();

               while (true) {
                  if (!var20.hasNext()) {
                     var10000 = false;
                     break;
                  }

                  val var28: java.lang.Throwable = var20.next() as java.lang.Throwable;
                  if (var28 is HttpTimeoutException || var28 is SSLException || var28 is TimeoutCancellationException || var28 is ClosedChannelException) {
                     var10000 = true;
                     break;
                  }
               }
            }

            if (var10000) {
               return true;
            } else {
               `$this$any$iv` = all;
               if (all is java.util.Collection && (all as java.util.Collection).isEmpty()) {
                  var10000 = false;
               } else {
                  val var21: java.util.Iterator = `$this$any$iv`.iterator();

                  while (true) {
                     if (!var21.hasNext()) {
                        var10000 = false;
                        break;
                     }

                     if (var21.next() as java.lang.Throwable is IOException) {
                        var10000 = true;
                        break;
                     }
                  }
               }

               return var10000 && !this.isLocalFile(e);
            }
         }
      }
   }

   public fun isRetryable(e: Throwable): Boolean {
      val `$this$filterIsInstance$iv`: java.lang.Iterable = this.chain(e);
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filterIsInstance$iv) {
         if (`element$iv$iv` is HttpFailure) {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

      val failure: HttpFailure = CollectionsKt.firstOrNull(`destination$iv$iv` as java.util.List) as HttpFailure;
      if (failure == null) {
         return this.isNetwork(e);
      } else {
         return failure.getCode() == 403 || failure.getCode() == 410 || failure.getCode() == 429 || failure.getCode() >= 500;
      }
   }

   public fun friendly(e: Throwable, action: String = "memutar"): String {
      val all: java.util.List = this.chain(e);
      val `$i$f$any`: java.lang.Iterable = all;
      val it: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filterIsInstance$iv) {
         if (`element$iv$iv` is HttpFailure) {
            it.add(`element$iv$iv`);
         }
      }

      val detail: HttpFailure = CollectionsKt.firstOrNull(it as java.util.List) as HttpFailure;
      if (detail != null) {
         val var36: Int = detail.getCode();
         return if (var36 == 403 || var36 == 410)
            "Link lagu ditolak atau sudah kedaluwarsa. Coba putar lagi."
            else
            (
               if (var36 == 404)
                  "Lagu ini tidak ditemukan di server."
                  else
                  (
                     if (var36 == 429)
                        "Terlalu banyak permintaan. Tunggu sebentar lalu coba lagi."
                        else
                        (
                           if (500 <= var36 && var36 < 600)
                              "Server sedang bermasalah. Coba lagi sebentar lagi."
                              else
                              "Server menolak permintaan (HTTP ${detail.getCode()})."
                        )
                  )
            );
      } else {
         val var13: java.lang.Iterable = all;
         var var10000: Boolean;
         if (all is java.util.Collection && (all as java.util.Collection).isEmpty()) {
            var10000 = false;
         } else {
            val var23: java.util.Iterator = var13.iterator();

            while (true) {
               if (!var23.hasNext()) {
                  var10000 = false;
                  break;
               }

               if (var23.next() as java.lang.Throwable is OutOfMemoryError) {
                  var10000 = true;
                  break;
               }
            }
         }

         if (var10000) {
            return "Memori habis. Tutup aplikasi lain lalu coba lagi.";
         } else if (this.isDiskFull(e)) {
            return "Ruang disk penuh. Kosongkan sedikit ruang lalu coba lagi.";
         } else {
            val `$this$any$ivx`: java.lang.Iterable = all;
            if (all is java.util.Collection && (all as java.util.Collection).isEmpty()) {
               var10000 = false;
            } else {
               val var24: java.util.Iterator = `$this$any$ivx`.iterator();

               while (true) {
                  if (!var24.hasNext()) {
                     var10000 = false;
                     break;
                  }

                  if (var24.next() as java.lang.Throwable is UnknownHostException) {
                     var10000 = true;
                     break;
                  }
               }
            }

            if (var10000) {
               return "Tidak ada koneksi internet.";
            } else if (this.isNetwork(e)) {
               return "Koneksi internet bermasalah atau terlalu lambat. Coba lagi.";
            } else {
               val `$this$any$ivxx`: java.lang.Iterable = all;
               if (all is java.util.Collection && (all as java.util.Collection).isEmpty()) {
                  var10000 = false;
               } else {
                  val var25: java.util.Iterator = `$this$any$ivxx`.iterator();

                  while (true) {
                     if (!var25.hasNext()) {
                        var10000 = false;
                        break;
                     }

                     val var34: java.lang.Throwable = var25.next() as java.lang.Throwable;
                     if (var34 is NoSuchFileException || var34 is FileNotFoundException) {
                        var10000 = true;
                        break;
                     }
                  }
               }

               if (var10000) {
                  return "File lagu tidak ditemukan. Mungkin sudah terhapus.";
               } else {
                  val `$this$any$ivxxx`: java.lang.Iterable = all;
                  if (all is java.util.Collection && (all as java.util.Collection).isEmpty()) {
                     var10000 = false;
                  } else {
                     val var26: java.util.Iterator = `$this$any$ivxxx`.iterator();

                     while (true) {
                        if (!var26.hasNext()) {
                           var10000 = false;
                           break;
                        }

                        label147: {
                           val var35: java.lang.Throwable = var26.next() as java.lang.Throwable;
                           if (var35 !is LineUnavailableException) {
                              val var43: java.lang.String = var35.getMessage();
                              if (var43 == null || !StringsKt.contains(var43, "No line matching", true)) {
                                 val var44: java.lang.String = var35.getMessage();
                                 if (var44 == null || !StringsKt.contains(var44, "Perangkat suara", true)) {
                                    var10000 = false;
                                    break label147;
                                 }
                              }
                           }

                           var10000 = true;
                        }

                        if (var10000) {
                           var10000 = true;
                           break;
                        }
                     }
                  }

                  if (var10000) {
                     return "Perangkat suara tidak bisa dipakai. Cek speaker atau headset, lalu coba lagi.";
                  } else {
                     label134: {
                        val var47: java.lang.String = e.getMessage();
                        if (var47 != null) {
                           val var48: java.lang.String = StringsKt.trim(var47).toString();
                           if (var48 != null) {
                              val var49: Sequence = StringsKt.lineSequence(var48);
                              if (var49 != null) {
                                 val var50: java.lang.String = SequencesKt.firstOrNull(var49) as java.lang.String;
                                 if (var50 != null) {
                                    var51 = StringsKt.trim(var50).toString();
                                    break label134;
                                 }
                              }
                           }
                        }

                        var51 = null;
                     }

                     if (var51 == null) {
                        var51 = "";
                     }

                     var var52: java.lang.String = action;
                     val var22: java.lang.CharSequence = var51;
                     val var10001: Any;
                     if (StringsKt.isBlank(var51)) {
                        var var53: java.lang.String = (e.getClass()::class).getSimpleName();
                        if (var53 == null) {
                           var53 = "kesalahan tak dikenal";
                        }

                        var10001 = var53;
                        var52 = action;
                     } else {
                        var10001 = var22;
                     }

                     return "Gagal $var52: ${StringsKt.take(var10001 as java.lang.String, 110)}";
                  }
               }
            }
         }
      }
   }
}
