package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Found.Timed
import com.metrolist.innertube.models.SongItem
import java.io.StringReader
import java.lang.runtime.SwitchBootstraps
import java.net.URI
import java.net.URLEncoder
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.net.http.HttpClient.Redirect
import java.net.http.HttpResponse.BodyHandlers
import java.time.Duration
import java.util.ArrayList
import java.util.Base64
import java.util.Locale
import javax.xml.parsers.DocumentBuilderFactory
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlin.jvm.internal.Ref.ObjectRef
import kotlin.reflect.KFunction
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorKt
import kotlinx.coroutines.TimeoutKt
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ChannelKt
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonElementKt
import kotlinx.serialization.json.JsonKt
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import org.w3c.dom.Document
import org.w3c.dom.Element
import org.w3c.dom.Node
import org.w3c.dom.NodeList
import org.xml.sax.InputSource

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nLyrics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Lyrics.kt\ncom/auralys/desktop/Lyrics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,452:1\n1745#2:453\n1820#2,2:454\n777#2:457\n873#2,2:458\n1822#2:460\n2091#2,3:463\n777#2:466\n873#2,2:467\n777#2:469\n873#2,2:470\n1745#2:472\n1820#2,3:473\n2199#2,2:476\n1801#2,10:478\n2199#2:488\n1801#2,10:489\n2199#2:499\n2200#2:501\n1811#2:502\n2200#2:504\n1811#2:505\n1227#2:506\n777#2:507\n873#2,2:508\n777#2:510\n873#2,2:511\n1227#2:513\n777#2:514\n873#2,2:515\n1801#2,10:517\n2199#2:527\n2200#2:529\n1811#2:530\n777#2:531\n873#2,2:532\n1227#2:534\n1745#2:535\n1820#2,3:536\n296#2,2:541\n296#2,2:543\n1227#2:546\n2208#2,3:547\n777#2:550\n873#2,2:551\n1745#2:553\n1820#2,3:554\n1#3:456\n1#3:500\n1#3:503\n1#3:528\n1878#4,2:461\n1422#5,2:539\n783#5:545\n*S KotlinDebug\n*F\n+ 1 Lyrics.kt\ncom/auralys/desktop/Lyrics\n*L\n142#1:453\n142#1:454,2\n149#1:457\n149#1:458,2\n142#1:460\n189#1:463,3\n201#1:466\n201#1:467,2\n235#1:469\n235#1:470,2\n239#1:472\n239#1:473,3\n261#1:476,2\n274#1:478,10\n274#1:488\n279#1:489,10\n279#1:499\n279#1:501\n279#1:502\n274#1:504\n274#1:505\n282#1:506\n301#1:507\n301#1:508,2\n303#1:510\n303#1:511,2\n304#1:513\n342#1:514\n342#1:515,2\n343#1:517,10\n343#1:527\n343#1:529\n343#1:530\n347#1:531\n347#1:532,2\n348#1:534\n349#1:535\n349#1:536,3\n375#1:541,2\n378#1:543,2\n414#1:546\n444#1:547,3\n352#1:550\n352#1:551,2\n388#1:553\n388#1:554,3\n279#1:500\n274#1:503\n343#1:528\n184#1:461,2\n364#1:539,2\n394#1:545\n*E\n"])
public object Lyrics {
   private final val http: HttpClient
   private final val json: Json = JsonKt.Json$default(null, Lyrics::json$lambda$0, 1, null)
   private final val timeTag: Regex = new Regex("\\[(\\d+):(\\d+)(?:[.:](\\d+))?]")
   private final val wordTag: Regex = new Regex("<\\d+:\\d+(?:[.:]\\d+)?>")
   private const val SOURCE_TIMEOUT_MS: Long = 8000L
   private final var lastGoodMirror: String?
   private final val background: CoroutineScope =
      CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getIO() as CoroutineContext))
      private final val lyricsPlusMirrors: List<String> =
      CollectionsKt.listOf(
         new java.lang.String[]{
            "https://lyricsplus.prjktla.my.id", "https://lyricsplus.binimum.org", "https://lyricsplus.atomix.one", "https://lyricsplus.prjktla.workers.dev"
         }
      )

   public suspend fun load(song: SongItem): LyricsState {
      return BuildersKt.withContext(
         Dispatchers.getIO() as CoroutineContext,
         (
            new Function2<CoroutineScope, Continuation<? super LyricsState>, Object>(song, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
         ) as Function2,
         `$completion`
      );
   }

   public fun probe(title: String, artist: String, durationSec: Int, videoId: String = ""): List<String> {
      val q: Query = new Query(title, artist, null, durationSec, videoId);
      val var38: java.lang.Iterable = CollectionsKt.listOf(new Pair[]{TuplesKt.to("BetterLyrics", new Function1<Query, Found>(this) {
         {
            super(1, receiver0, Lyrics::class.java, "betterLyrics", "betterLyrics(Lcom/auralys/desktop/Query;)Lcom/auralys/desktop/Found;", 0);
         }

         public final Found invoke(Query p0) {
            return Lyrics.access$betterLyrics(this.receiver as Lyrics, p0);
         }
      }), TuplesKt.to("LyricsPlus", new Function1<Query, Found>(this) {
         {
            super(1, receiver0, Lyrics::class.java, "lyricsPlus", "lyricsPlus(Lcom/auralys/desktop/Query;)Lcom/auralys/desktop/Found;", 0);
         }

         public final Found invoke(Query p0) {
            return Lyrics.access$lyricsPlus(this.receiver as Lyrics, p0);
         }
      }), TuplesKt.to("LrcLib", new Function1<Query, Found>(this) {
         {
            super(1, receiver0, Lyrics::class.java, "lrcLib", "lrcLib(Lcom/auralys/desktop/Query;)Lcom/auralys/desktop/Found;", 0);
         }

         public final Found invoke(Query p0) {
            return Lyrics.access$lrcLib(this.receiver as Lyrics, p0);
         }
      }), TuplesKt.to("Unison", new Function1<Query, Found>(this) {
         {
            super(1, receiver0, Lyrics::class.java, "unison", "unison(Lcom/auralys/desktop/Query;)Lcom/auralys/desktop/Found;", 0);
         }

         public final Found invoke(Query p0) {
            return Lyrics.access$unison(this.receiver as Lyrics, p0);
         }
      }), TuplesKt.to("KuGou", new Function1<Query, Found>(this) {
         {
            super(1, receiver0, Lyrics::class.java, "kugou", "kugou(Lcom/auralys/desktop/Query;)Lcom/auralys/desktop/Found;", 0);
         }

         public final Found invoke(Query p0) {
            return Lyrics.access$kugou(this.receiver as Lyrics, p0);
         }
      })});
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var38, 10));

      for (Object item$iv$iv : var38) {
         val name: java.lang.String = (`item$iv$iv` as Pair).component1() as java.lang.String;
         val fetch: KFunction = (`item$iv$iv` as Pair).component2() as KFunction;
         val t0: Long = System.currentTimeMillis();
         val var19: Lyrics = INSTANCE;

         var `$this$probe_u24lambda_u240_u240`: Any;
         try {
            `$this$probe_u24lambda_u240_u240` = Result.constructor-impl((fetch as Function1).invoke(q) as Found);
         } catch (var37: java.lang.Throwable) {
            `$this$probe_u24lambda_u240_u240` = Result.constructor-impl(ResultKt.createFailure(var37));
         }

         val ms: Long = System.currentTimeMillis() - t0;
         val f: Found = (if (Result.isFailure-impl(`$this$probe_u24lambda_u240_u240`)) null else `$this$probe_u24lambda_u240_u240`) as Found;
         var var10000: java.lang.String;
         switch (SwitchBootstraps.typeSwitch<"typeSwitch",Found.Timed,Found.Text>(f, 0)) {
            case -1:
               val var42: java.lang.Throwable = Result.exceptionOrNull-impl(`$this$probe_u24lambda_u240_u240`);
               if (var42 != null) {
                  var10000 = "error ${var42.getMessage()}";
                  if (var10000 != null) {
                     break;
                  }
               }

               var10000 = "nothing";
               break;
            case 0:
               val `$this$filter$iv`: java.lang.Iterable = (f as Found.Timed).getLines();
               val `destination$iv$ivx`: java.util.Collection = new ArrayList();

               for (Object element$iv$iv : $this$filter$iv) {
                  if (!StringsKt.isBlank((`element$iv$iv` as LyricLine).getText())) {
                     `destination$iv$ivx`.add(`element$iv$iv`);
                  }
               }

               val sung: java.util.List = `destination$iv$ivx` as java.util.List;
               val var41: Int = (`destination$iv$ivx` as java.util.List).size();
               val var10001: LyricLine = CollectionsKt.firstOrNull(`destination$iv$ivx` as java.util.List) as LyricLine;
               val var43: java.lang.Long = if (var10001 != null) var10001.getMs() else null;
               val var10002: LyricLine = CollectionsKt.lastOrNull(sung) as LyricLine;
               val var44: java.lang.Long = if (var10002 != null) var10002.getMs() else null;
               val var10003: LyricLine = CollectionsKt.firstOrNull(sung) as LyricLine;
               var10000 = "synced $var41 lines, first=$var43 last=$var44 \"${if (var10003 != null) var10003.getText() else null}\"";
               break;
            case 1:
               var10000 = "plain ${(f as Found.Text).getText().length()} chars";
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }

         `destination$iv$iv`.add("$name ($ms ms): $var10000");
      }

      return `destination$iv$iv` as MutableList<java.lang.String>;
   }

   private fun enc(s: String): String {
      val var10000: java.lang.String = URLEncoder.encode(s, Charsets.UTF_8);
      return StringsKt.replace$default(var10000, "+", "%20", false, 4, null);
   }

   private fun get(url: String, timeoutSec: Long = 6L): String? {
      val var4: Lyrics = this;

      var `$this$get_u24lambda_u240`: Lyrics;
      try {
         `$this$get_u24lambda_u240` = var4;
         val res: HttpResponse = http.send(
            HttpRequest.newBuilder(new URI(url))
               .timeout(Duration.ofSeconds(timeoutSec))
               .header("User-Agent", "Auralys Desktop (DAPZ.DEV)")
               .header("Accept", "application/json")
               .GET()
               .build(),
            BodyHandlers.ofString()
         );
         val var9: Int = res.statusCode();
         `$this$get_u24lambda_u240` = (Lyrics)Result.constructor-impl(if (200 <= var9 && var9 < 300) res.body() as java.lang.String else null);
      } catch (var10: java.lang.Throwable) {
         `$this$get_u24lambda_u240` = (Lyrics)Result.constructor-impl(ResultKt.createFailure(var10));
      }

      return (if (Result.isFailure-impl(`$this$get_u24lambda_u240`)) null else `$this$get_u24lambda_u240`) as java.lang.String;
   }

   private fun tree(body: String): JsonElement? {
      val var2: Lyrics = this;

      var `$this$tree_u24lambda_u240`: Lyrics;
      try {
         `$this$tree_u24lambda_u240` = var2;
         `$this$tree_u24lambda_u240` = (Lyrics)Result.constructor-impl(json.parseToJsonElement(body));
      } catch (var5: java.lang.Throwable) {
         `$this$tree_u24lambda_u240` = (Lyrics)Result.constructor-impl(ResultKt.createFailure(var5));
      }

      return (if (Result.isFailure-impl(`$this$tree_u24lambda_u240`)) null else `$this$tree_u24lambda_u240`) as JsonElement;
   }

   private fun JsonElement?.obj(key: String): JsonElement? {
      return if ((`$this$obj` as? JsonObject) != null) (`$this$obj` as? JsonObject).get(key) as JsonElement else null;
   }

   private fun JsonElement?.text(): String? {
      return if ((`$this$text` as? JsonPrimitive) != null) JsonElementKt.getContentOrNull(`$this$text` as? JsonPrimitive) else null;
   }

   private fun JsonElement?.number(): Long? {
      return if ((`$this$number` as? JsonPrimitive) != null) JsonElementKt.getLongOrNull(`$this$number` as? JsonPrimitive) else null;
   }

   private fun norm(s: String): String {
      val var10000: java.lang.String = s.toLowerCase(Locale.ROOT);
      return StringsKt.trim(new Regex("[^\\p{L}\\p{N}]+").replace(var10000, " ")).toString();
   }

   private fun isLatin(s: String): Boolean {
      val `$this$none$iv`: java.lang.CharSequence = s;
      var var4: Int = 0;

      var var10000: Boolean;
      while (true) {
         if (var4 >= `$this$none$iv`.length()) {
            var10000 = true;
            break;
         }

         val `element$iv`: Char = `$this$none$iv`.charAt(var4);
         if (Character.isLetter(`element$iv`) && `element$iv` > 591) {
            var10000 = false;
            break;
         }

         var4++;
      }

      return var10000;
   }

   private fun sameTitle(a: String?, q: Query): Boolean {
      if (a == null || StringsKt.isBlank(a)) {
         return true;
      } else {
         val var12: java.lang.String = this.norm(a);
         if (var12.length() != 0) {
            val `$this$any$iv`: java.lang.Iterable = q.getTitles();
            var var10000: Boolean;
            if (`$this$any$iv` is java.util.Collection && (`$this$any$iv` as java.util.Collection).isEmpty()) {
               var10000 = false;
            } else {
               label82: {
                  for (Object element$iv : $this$any$iv) {
                     val t: java.lang.String = `element$iv` as java.lang.String;
                     val it: java.lang.String = INSTANCE.norm(`element$iv` as java.lang.String);
                     if (it.length() > 0
                        && (
                           INSTANCE.isLatin(a) != INSTANCE.isLatin(t)
                              || StringsKt.contains$default(var12, it, false, 2, null)
                              || StringsKt.contains$default(it, var12, false, 2, null)
                        )) {
                        var10000 = true;
                        break label82;
                     }
                  }

                  var10000 = false;
               }
            }

            if (!var10000) {
               return false;
            }
         }

         return true;
      }
   }

   private fun sameArtist(a: String?, q: Query): Boolean {
      if (a == null) {
         return true;
      } else {
         val x: java.lang.String = this.norm(a);
         val y: java.lang.String = this.norm(q.getArtist());
         return y.length() == 0
            || x.length() == 0
            || this.isLatin(a) != this.isLatin(q.getArtist())
            || StringsKt.contains$default(x, y, false, 2, null)
            || StringsKt.contains$default(y, x, false, 2, null);
      }
   }

   private fun fits(lines: List<LyricLine>, durationSec: Int): Boolean {
      val length: java.lang.Iterable = lines;
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : $this$filter$iv) {
         if (!StringsKt.isBlank((`element$iv$iv` as LyricLine).getText())) {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

      val sung: java.util.List = `destination$iv$iv` as java.util.List;
      if ((`destination$iv$iv` as java.util.List).size() < 3
         || (CollectionsKt.last(`destination$iv$iv` as java.util.List) as LyricLine).getMs()
            <= (CollectionsKt.first(`destination$iv$iv` as java.util.List) as LyricLine).getMs()) {
         return false;
      } else if (durationSec <= 0) {
         return true;
      } else {
         return (CollectionsKt.last(sung) as LyricLine).getMs() <= durationSec * 1000L + 15000
            && (CollectionsKt.last(sung) as LyricLine).getMs() >= durationSec * 1000L * 3 / 10;
      }
   }

   private fun timed(source: String, lines: List<LyricLine>, q: Query): Timed? {
      val var10000: java.util.List = if (INSTANCE.fits(lines, q.getDurationSec())) lines else null;
      return if (var10000 != null) new Found.Timed(source, var10000) else null;
   }

   private fun betterLyrics(q: Query): Found? {
      for (java.lang.String title : q.getTitles()) {
         var var10000: java.lang.String = this.enc(title);
         val var10001: java.lang.String = this.enc(q.getArtist());
         val var10002: java.lang.String = if (q.getDurationSec() > 0) "&d=${q.getDurationSec()}" else "";
         var var10003: java.lang.String = q.getAlbum();
         var10003 = if (var10003 != null) "&al=${INSTANCE.enc(var10003)}" else null;
         if (var10003 == null) {
            var10003 = "";
         }

         var10000 = get$default(this, "https://lyrics-api.boidu.dev/getLyrics?s=$var10000&a=$var10001$var10002$var10003", 0L, 2, null);
         if (var10000 != null) {
            var10000 = INSTANCE.text(INSTANCE.obj(INSTANCE.tree(var10000), "ttml"));
            if (var10000 != null) {
               val var6: Found.Timed = this.timed("BetterLyrics · Apple Music", this.parseTtml(var10000), q);
               if (var6 != null) {
                  return var6;
               }
            }
         }
      }

      return null;
   }

   private fun lyricsPlus(q: Query): Found? {
      var var34: java.util.List;
      label54: {
         if (lastGoodMirror != null) {
            val jobs: java.lang.String = lastGoodMirror;
            val var10000: java.util.Collection = CollectionsKt.listOf(lastGoodMirror);
            val `$this$forEach$iv`: java.lang.Iterable = lyricsPlusMirrors;
            val it: java.util.Collection = new ArrayList();

            for (Object element$iv$iv : $this$forEach$iv) {
               if (!(var15 as java.lang.String == jobs)) {
                  it.add(var15);
               }
            }

            var34 = CollectionsKt.plus(var10000, it as java.util.List);
            if (var34 != null) {
               break label54;
            }
         }

         var34 = lyricsPlusMirrors;
      }

      val hosts: java.util.List = var34;

      for (java.lang.String title : q.getTitles()) {
         val answers: Channel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
         val var20: java.lang.Iterable = hosts;
         val var25: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(hosts, 10));

         for (Object item$iv$iv : $this$map$iv) {
            var25.add(
               BuildersKt.launch$default(
                  background,
                  null,
                  null,
                  (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var30 as java.lang.String, title, q, answers, null) {
                     Object L$0;
                     Object L$1;
                     int label;

                     {
                        super(2, `$completionx`);
                        this.$host = `$host`;
                        this.$title = `$title`;
                        this.$q = `$q`;
                        this.$answers = `$answers`;
                     }

                     public final Object invokeSuspend(Object $result) {
                        val var15: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0: {
                              ResultKt.throwOnFailure(`$result`);
                              var var10000: java.lang.String = this.$host;
                              val var10001: java.lang.String = Lyrics.access$enc(Lyrics.INSTANCE, this.$title);
                              val var10002: java.lang.String = Lyrics.access$enc(Lyrics.INSTANCE, this.$q.getArtist());
                              val var10003: java.lang.String = if (this.$q.getDurationSec() > 0) "&duration=${this.$q.getDurationSec()}" else "";
                              var var10004: java.lang.String = this.$q.getAlbum();
                              var10004 = if (var10004 != null) "&album=${Lyrics.access$enc(Lyrics.INSTANCE, var10004)}" else null;
                              if (var10004 == null) {
                                 var10004 = "";
                              }

                              var var16: java.lang.String;
                              label36: {
                                 var16 = "$var10000/v2/lyrics/get?title=$var10001&artist=$var10002$var10003$var10004";
                                 var10000 = Lyrics.get$default(Lyrics.INSTANCE, var16, 0L, 2, null);
                                 if (var10000 != null) {
                                    val var24: JsonElement = Lyrics.access$tree(Lyrics.INSTANCE, var10000);
                                    if (var24 != null) {
                                       val var25: java.util.List = Lyrics.access$parseLyricsPlus(Lyrics.INSTANCE, var24);
                                       if (var25 != null) {
                                          var26 = if (Lyrics.access$fits(Lyrics.INSTANCE, var25, this.$q.getDurationSec())) var25 else null;
                                          break label36;
                                       }
                                    }
                                 }

                                 var26 = null;
                              }

                              val var27: Channel = this.$answers;
                              val var28: Pair = TuplesKt.to(this.$host, var26);
                              val var29: Continuation = this as Continuation;
                              this.L$0 = SpillingKt.nullOutSpilledVariable(var16);
                              this.L$1 = SpillingKt.nullOutSpilledVariable(var26);
                              this.label = 1;
                              if (var27.send(var28, var29) === var15) {
                                 return var15;
                              }
                              break;
                           }
                           case 1: {
                              val lines: java.util.List = this.L$1 as java.util.List;
                              val url: java.lang.String = this.L$0 as java.lang.String;
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           }
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (new <anonymous constructor>(this.$host, this.$title, this.$q, this.$answers, `$completion`)) as Continuation<Unit>;
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                     }
                  }) as Function2,
                  3,
                  null
               )
            );
         }

         val var19: java.util.List = var25 as java.util.List;
         val var21: Pair = BuildersKt.runBlockingK$default(
            null,
            (
               new Function2<CoroutineScope, Continuation<? super Pair<? extends java.lang.String, ? extends java.util.List<? extends LyricLine>>>, Object>(
                  hosts, answers, null
               ) {
                  int label;

                  {
                     super(2, `$completionx`);
                     this.$hosts = `$hosts`;
                     this.$answers = `$answers`;
                  }

                  public final Object invokeSuspend(Object $result) {
                     val var2: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var10000: Any;
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);
                           val var10001: Function2 = (
                              new Function2<CoroutineScope, Continuation<? super Pair<? extends java.lang.String, ? extends java.util.List<? extends LyricLine>>>, Object>(
                                 this.$hosts, this.$answers, null
                              ) {
                                 Object L$0;
                                 Object L$1;
                                 int I$0;
                                 int I$1;
                                 int I$2;
                                 int label;

                                 {
                                    super(2, `$completionx`);
                                    this.$hosts = `$hosts`;
                                    this.$answers = `$answers`;
                                 }

                                 // $VF: Irreducible bytecode was duplicated to produce valid code
                                 public final Object invokeSuspend(Object $result) {
                                    val var11: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    var found: ObjectRef;
                                    var var3: Int;
                                    var var4: Channel;
                                    var var5: Int;
                                    switch (this.label) {
                                       case 0:
                                          ResultKt.throwOnFailure(`$result`);
                                          found = new ObjectRef();
                                          var3 = this.$hosts.size();
                                          var4 = this.$answers;
                                          var5 = 0;
                                          if (0 >= var3) {
                                             return found.element;
                                          }
                                          break;
                                       case 1:
                                          val it: Int = this.I$2;
                                          var5 = this.I$1;
                                          var3 = this.I$0;
                                          var4 = this.L$1 as Channel;
                                          found = this.L$0 as ObjectRef;
                                          ResultKt.throwOnFailure(`$result`);
                                          val host: java.lang.String = (`$result` as Pair).component1() as java.lang.String;
                                          val lines: java.util.List = (`$result` as Pair).component2() as java.util.List;
                                          if (lines != null) {
                                             found.element = TuplesKt.to(host, lines);
                                          }

                                          if (++var5 >= var3) {
                                             return found.element;
                                          }
                                          break;
                                       default:
                                          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    while (true) {
                                       if (found.element == null) {
                                          this.L$0 = found;
                                          this.L$1 = var4;
                                          this.I$0 = var3;
                                          this.I$1 = var5;
                                          this.I$2 = var5;
                                          this.label = 1;
                                          val var10000: Any = var4.receive(this);
                                          if (var10000 === var11) {
                                             return var11;
                                          }

                                          val var15: java.lang.String = (var10000 as Pair).component1() as java.lang.String;
                                          val var16: java.util.List = (var10000 as Pair).component2() as java.util.List;
                                          if (var16 != null) {
                                             found.element = TuplesKt.to(var15, var16);
                                          }

                                          if (++var5 >= var3) {
                                             return found.element;
                                          }
                                       } else if (++var5 >= var3) {
                                          return found.element;
                                       }
                                    }
                                 }

                                 public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (new <anonymous constructor>(this.$hosts, this.$answers, `$completion`)) as Continuation<Unit>;
                                 }

                                 public final Object invoke(
                                    CoroutineScope p1, Continuation<? super Pair<java.lang.String, ? extends java.util.List<LyricLine>>> p2
                                 ) {
                                    return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                                 }
                              }
                           ) as Function2;
                           val var10002: Continuation = this as Continuation;
                           this.label = 1;
                           var10000 = TimeoutKt.withTimeoutOrNull(7000L, var10001, var10002);
                           if (var10000 === var2) {
                              return var2;
                           }
                           break;
                        case 1:
                           ResultKt.throwOnFailure(`$result`);
                           var10000 = `$result`;
                           break;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     return var10000;
                  }

                  public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                     return (new <anonymous constructor>(this.$hosts, this.$answers, `$completion`)) as Continuation<Unit>;
                  }

                  public final Object invoke(CoroutineScope p1, Continuation<? super Pair<java.lang.String, ? extends java.util.List<LyricLine>>> p2) {
                     return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
                  }
               }
            ) as Function2,
            1,
            null
         ) as Pair;

         val var23: java.lang.Iterable;
         for (Object element$iv : var23) {
            Job.cancel$default(var27 as Job, null, 1, null);
         }

         if (var21 != null) {
            lastGoodMirror = var21.getFirst() as java.lang.String;
            return new Found.Timed("LyricsPlus", var21.getSecond() as MutableList<LyricLine>);
         }
      }

      return null;
   }

   private fun parseLyricsPlus(root: JsonElement): List<LyricLine> {
      val `$this$sortedBy$iv`: JsonElement = this.obj(root, "lyrics");
      var var10000: JsonArray = `$this$sortedBy$iv` as? JsonArray;
      if ((`$this$sortedBy$iv` as? JsonArray) == null) {
         return CollectionsKt.emptyList();
      } else {
         val var40: java.lang.Iterable = var10000 as java.lang.Iterable;
         val `destination$iv$iv`: java.util.Collection = new ArrayList();

         for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            val row: JsonElement = `element$iv$iv$iv` as JsonElement;
            val var49: java.lang.Long = INSTANCE.number(INSTANCE.obj(`element$iv$iv$iv` as JsonElement, "time"));
            val var54: LyricLine;
            if (var49 == null) {
               var54 = null;
            } else {
               val start: Long = var49;
               val var50: java.lang.Long = INSTANCE.number(INSTANCE.obj(row, "duration"));
               val duration: Long = var50 ?: 0L;
               val text: JsonElement = INSTANCE.obj(row, "syllabus");
               var var51: java.util.List = (text as? JsonArray) as java.util.List;
               if ((text as? JsonArray) as java.util.List == null) {
                  var51 = CollectionsKt.emptyList();
               }

               val `$this$mapNotNull$ivx`: java.lang.Iterable = var51;
               val `destination$iv$ivx`: java.util.Collection = new ArrayList();

               for (Object element$iv$iv$ivx : $this$mapNotNull$ivx) {
                  val var52: java.lang.String = INSTANCE.text(INSTANCE.obj(`element$iv$iv$ivx` as JsonElement, "text"));
                  if (var52 != null) {
                     `destination$iv$ivx`.add(var52);
                  }
               }

               val var44: java.lang.CharSequence = CollectionsKt.joinToString$default(
                  `destination$iv$ivx` as java.util.List, "", null, null, 0, null, null, 62, null
               );
               if (StringsKt.isBlank(var44)) {
                  var10000 = INSTANCE.text(INSTANCE.obj(row, "text"));
                  if (var10000 == null) {
                     var10000 = "";
                  }
               } else {
                  var10000 = var44;
               }

               val var45: java.lang.String = StringsKt.trim(new Regex("\\s+").replace(var10000 as java.lang.String, " ")).toString();
               var54 = if (var45.length() == 0) null else new LyricLine(start, var45, if (duration > 0L) start + duration else 0L);
            }

            if (var54 != null) {
               `destination$iv$iv`.add(var54);
            }
         }

         return this.withGaps(CollectionsKt.sortedWith(`destination$iv$iv` as java.util.List, new Lyrics$parseLyricsPlus$$inlined$sortedBy$1()));
      }
   }

   private fun lrcLib(q: Query): Found? {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Trying to make ternary but have no SSA-Form! How is this possible?
      //   at org.jetbrains.java.decompiler.modules.decompiler.SimplifyExprentsHelper.buildIff(SimplifyExprentsHelper.java:1073)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SimplifyExprentsHelper.simplifyStackVarsStatement(SimplifyExprentsHelper.java:74)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SimplifyExprentsHelper.simplifyStackVarsStatement(SimplifyExprentsHelper.java:71)
      //   at org.jetbrains.java.decompiler.modules.decompiler.EliminateLoopsHelper.eliminateLoops(EliminateLoopsHelper.java:24)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 2
      // 002: aload 1
      // 003: invokevirtual com/auralys/desktop/Query.getTitles ()Ljava/util/List;
      // 006: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 00b: astore 3
      // 00c: aload 3
      // 00d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 012: ifeq 457
      // 015: aload 3
      // 016: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 01b: checkcast java/lang/String
      // 01e: astore 4
      // 020: aload 0
      // 021: aload 0
      // 022: aload 4
      // 024: invokespecial com/auralys/desktop/Lyrics.enc (Ljava/lang/String;)Ljava/lang/String;
      // 027: aload 0
      // 028: aload 1
      // 029: invokevirtual com/auralys/desktop/Query.getArtist ()Ljava/lang/String;
      // 02c: invokespecial com/auralys/desktop/Lyrics.enc (Ljava/lang/String;)Ljava/lang/String;
      // 02f: aload 1
      // 030: invokevirtual com/auralys/desktop/Query.getDurationSec ()I
      // 033: ifle 042
      // 036: aload 1
      // 037: invokevirtual com/auralys/desktop/Query.getDurationSec ()I
      // 03a: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "&duration=\u0001" ]
      // 03f: goto 045
      // 042: ldc_w ""
      // 045: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "https://lrclib.net/api/get?track_name=\u0001&artist_name=\u0001\u0001" ]
      // 04a: lconst_0
      // 04b: bipush 2
      // 04c: aconst_null
      // 04d: invokestatic com/auralys/desktop/Lyrics.get$default (Lcom/auralys/desktop/Lyrics;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;
      // 050: astore 6
      // 052: aload 6
      // 054: ifnull 0b4
      // 057: aload 6
      // 059: astore 8
      // 05b: bipush 0
      // 05c: istore 9
      // 05e: getstatic com/auralys/desktop/Lyrics.INSTANCE Lcom/auralys/desktop/Lyrics;
      // 061: astore 10
      // 063: nop
      // 064: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 067: pop
      // 068: aload 10
      // 06a: astore 11
      // 06c: bipush 0
      // 06d: istore 12
      // 06f: getstatic com/auralys/desktop/Lyrics.json Lkotlinx/serialization/json/Json;
      // 072: getstatic com/auralys/desktop/LrcLibEntry.Companion Lcom/auralys/desktop/LrcLibEntry$Companion;
      // 075: invokevirtual com/auralys/desktop/LrcLibEntry$Companion.serializer ()Lkotlinx/serialization/KSerializer;
      // 078: checkcast kotlinx/serialization/DeserializationStrategy
      // 07b: aload 8
      // 07d: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
      // 080: checkcast com/auralys/desktop/LrcLibEntry
      // 083: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 086: astore 11
      // 088: goto 09b
      // 08b: astore 12
      // 08d: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 090: pop
      // 091: aload 12
      // 093: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 096: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 099: astore 11
      // 09b: aload 11
      // 09d: astore 10
      // 09f: aload 10
      // 0a1: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 0a4: ifeq 0ab
      // 0a7: aconst_null
      // 0a8: goto 0ad
      // 0ab: aload 10
      // 0ad: checkcast com/auralys/desktop/LrcLibEntry
      // 0b0: nop
      // 0b1: goto 0b5
      // 0b4: aconst_null
      // 0b5: astore 5
      // 0b7: aload 5
      // 0b9: ifnull 166
      // 0bc: aload 5
      // 0be: invokevirtual com/auralys/desktop/LrcLibEntry.getInstrumental ()Ljava/lang/Boolean;
      // 0c1: bipush 1
      // 0c2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c5: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0c8: ifne 166
      // 0cb: aload 5
      // 0cd: invokevirtual com/auralys/desktop/LrcLibEntry.getSyncedLyrics ()Ljava/lang/String;
      // 0d0: astore 6
      // 0d2: aload 6
      // 0d4: ifnull 130
      // 0d7: aload 6
      // 0d9: astore 8
      // 0db: aload 8
      // 0dd: astore 9
      // 0df: bipush 0
      // 0e0: istore 10
      // 0e2: aload 9
      // 0e4: checkcast java/lang/CharSequence
      // 0e7: invokestatic kotlin/text/StringsKt.isBlank (Ljava/lang/CharSequence;)Z
      // 0ea: ifne 0f1
      // 0ed: bipush 1
      // 0ee: goto 0f2
      // 0f1: bipush 0
      // 0f2: nop
      // 0f3: ifeq 0fb
      // 0f6: aload 8
      // 0f8: goto 0fc
      // 0fb: aconst_null
      // 0fc: astore 7
      // 0fe: aload 7
      // 100: ifnull 130
      // 103: aload 7
      // 105: astore 10
      // 107: bipush 0
      // 108: istore 11
      // 10a: getstatic com/auralys/desktop/Lyrics.INSTANCE Lcom/auralys/desktop/Lyrics;
      // 10d: ldc "LrcLib"
      // 10f: getstatic com/auralys/desktop/Lyrics.INSTANCE Lcom/auralys/desktop/Lyrics;
      // 112: aload 10
      // 114: invokespecial com/auralys/desktop/Lyrics.parseLrc (Ljava/lang/String;)Ljava/util/List;
      // 117: aload 1
      // 118: invokespecial com/auralys/desktop/Lyrics.timed (Ljava/lang/String;Ljava/util/List;Lcom/auralys/desktop/Query;)Lcom/auralys/desktop/Found$Timed;
      // 11b: nop
      // 11c: astore 8
      // 11e: aload 8
      // 120: ifnull 130
      // 123: aload 8
      // 125: astore 10
      // 127: bipush 0
      // 128: istore 11
      // 12a: aload 10
      // 12c: checkcast com/auralys/desktop/Found
      // 12f: areturn
      // 130: aload 2
      // 131: ifnonnull 166
      // 134: aload 5
      // 136: invokevirtual com/auralys/desktop/LrcLibEntry.getPlainLyrics ()Ljava/lang/String;
      // 139: dup
      // 13a: ifnull 163
      // 13d: astore 7
      // 13f: aload 7
      // 141: astore 8
      // 143: bipush 0
      // 144: istore 9
      // 146: aload 8
      // 148: checkcast java/lang/CharSequence
      // 14b: invokestatic kotlin/text/StringsKt.isBlank (Ljava/lang/CharSequence;)Z
      // 14e: ifne 155
      // 151: bipush 1
      // 152: goto 156
      // 155: bipush 0
      // 156: nop
      // 157: ifeq 15f
      // 15a: aload 7
      // 15c: goto 165
      // 15f: aconst_null
      // 160: goto 165
      // 163: pop
      // 164: aconst_null
      // 165: astore 2
      // 166: bipush 2
      // 167: anewarray 135
      // 16a: astore 7
      // 16c: aload 7
      // 16e: bipush 0
      // 16f: aload 0
      // 170: aload 4
      // 172: invokespecial com/auralys/desktop/Lyrics.enc (Ljava/lang/String;)Ljava/lang/String;
      // 175: aload 0
      // 176: aload 1
      // 177: invokevirtual com/auralys/desktop/Query.getArtist ()Ljava/lang/String;
      // 17a: invokespecial com/auralys/desktop/Lyrics.enc (Ljava/lang/String;)Ljava/lang/String;
      // 17d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "https://lrclib.net/api/search?track_name=\u0001&artist_name=\u0001" ]
      // 182: aastore
      // 183: aload 7
      // 185: bipush 1
      // 186: aload 0
      // 187: aload 1
      // 188: invokevirtual com/auralys/desktop/Query.getArtist ()Ljava/lang/String;
      // 18b: aload 4
      // 18d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 192: invokespecial com/auralys/desktop/Lyrics.enc (Ljava/lang/String;)Ljava/lang/String;
      // 195: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "https://lrclib.net/api/search?q=\u0001" ]
      // 19a: aastore
      // 19b: aload 7
      // 19d: invokestatic kotlin/collections/CollectionsKt.listOf ([Ljava/lang/Object;)Ljava/util/List;
      // 1a0: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a5: astore 6
      // 1a7: aload 6
      // 1a9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1ae: ifeq 00c
      // 1b1: aload 6
      // 1b3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1b8: checkcast java/lang/String
      // 1bb: astore 7
      // 1bd: aload 0
      // 1be: aload 7
      // 1c0: lconst_0
      // 1c1: bipush 2
      // 1c2: aconst_null
      // 1c3: invokestatic com/auralys/desktop/Lyrics.get$default (Lcom/auralys/desktop/Lyrics;Ljava/lang/String;JILjava/lang/Object;)Ljava/lang/String;
      // 1c6: dup
      // 1c7: ifnull 228
      // 1ca: astore 11
      // 1cc: bipush 0
      // 1cd: istore 12
      // 1cf: getstatic com/auralys/desktop/Lyrics.INSTANCE Lcom/auralys/desktop/Lyrics;
      // 1d2: astore 13
      // 1d4: nop
      // 1d5: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 1d8: pop
      // 1d9: aload 13
      // 1db: astore 14
      // 1dd: bipush 0
      // 1de: istore 15
      // 1e0: getstatic com/auralys/desktop/Lyrics.json Lkotlinx/serialization/json/Json;
      // 1e3: getstatic com/auralys/desktop/LrcLibEntry.Companion Lcom/auralys/desktop/LrcLibEntry$Companion;
      // 1e6: invokevirtual com/auralys/desktop/LrcLibEntry$Companion.serializer ()Lkotlinx/serialization/KSerializer;
      // 1e9: invokestatic kotlinx/serialization/builtins/BuiltinSerializersKt.ListSerializer (Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;
      // 1ec: checkcast kotlinx/serialization/DeserializationStrategy
      // 1ef: aload 11
      // 1f1: invokevirtual kotlinx/serialization/json/Json.decodeFromString (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
      // 1f4: checkcast java/util/List
      // 1f7: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 1fa: astore 14
      // 1fc: goto 20f
      // 1ff: astore 15
      // 201: getstatic kotlin/Result.Companion Lkotlin/Result$Companion;
      // 204: pop
      // 205: aload 15
      // 207: invokestatic kotlin/ResultKt.createFailure (Ljava/lang/Throwable;)Ljava/lang/Object;
      // 20a: invokestatic kotlin/Result.constructor-impl (Ljava/lang/Object;)Ljava/lang/Object;
      // 20d: astore 14
      // 20f: aload 14
      // 211: astore 13
      // 213: aload 13
      // 215: invokestatic kotlin/Result.isFailure-impl (Ljava/lang/Object;)Z
      // 218: ifeq 21f
      // 21b: aconst_null
      // 21c: goto 221
      // 21f: aload 13
      // 221: checkcast java/util/List
      // 224: nop
      // 225: goto 22a
      // 228: pop
      // 229: aconst_null
      // 22a: dup
      // 22b: ifnonnull 232
      // 22e: pop
      // 22f: invokestatic kotlin/collections/CollectionsKt.emptyList ()Ljava/util/List;
      // 232: checkcast java/lang/Iterable
      // 235: astore 9
      // 237: nop
      // 238: bipush 0
      // 239: istore 10
      // 23b: aload 9
      // 23d: astore 11
      // 23f: new java/util/ArrayList
      // 242: dup
      // 243: invokespecial java/util/ArrayList.<init> ()V
      // 246: checkcast java/util/Collection
      // 249: astore 12
      // 24b: bipush 0
      // 24c: istore 13
      // 24e: aload 11
      // 250: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 255: astore 14
      // 257: aload 14
      // 259: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25e: ifeq 2b6
      // 261: aload 14
      // 263: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 268: astore 15
      // 26a: aload 15
      // 26c: checkcast com/auralys/desktop/LrcLibEntry
      // 26f: astore 16
      // 271: bipush 0
      // 272: istore 17
      // 274: aload 16
      // 276: invokevirtual com/auralys/desktop/LrcLibEntry.getInstrumental ()Ljava/lang/Boolean;
      // 279: bipush 1
      // 27a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 27d: invokestatic kotlin/jvm/internal/Intrinsics.areEqual (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 280: ifne 2a5
      // 283: getstatic com/auralys/desktop/Lyrics.INSTANCE Lcom/auralys/desktop/Lyrics;
      // 286: aload 16
      // 288: invokevirtual com/auralys/desktop/LrcLibEntry.getTrackName ()Ljava/lang/String;
      // 28b: aload 1
      // 28c: invokespecial com/auralys/desktop/Lyrics.sameTitle (Ljava/lang/String;Lcom/auralys/desktop/Query;)Z
      // 28f: ifeq 2a5
      // 292: getstatic com/auralys/desktop/Lyrics.INSTANCE Lcom/auralys/desktop/Lyrics;
      // 295: aload 16
      // 297: invokevirtual com/auralys/desktop/LrcLibEntry.getArtistName ()Ljava/lang/String;
      // 29a: aload 1
      // 29b: invokespecial com/auralys/desktop/Lyrics.sameArtist (Ljava/lang/String;Lcom/auralys/desktop/Query;)Z
      // 29e: ifeq 2a5
      // 2a1: bipush 1
      // 2a2: goto 2a6
      // 2a5: bipush 0
      // 2a6: ifeq 257
      // 2a9: aload 12
      // 2ab: aload 15
      // 2ad: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 2b2: pop
      // 2b3: goto 257
      // 2b6: aload 12
      // 2b8: checkcast java/util/List
      // 2bb: nop
      // 2bc: checkcast java/lang/Iterable
      // 2bf: astore 9
      // 2c1: nop
      // 2c2: bipush 0
      // 2c3: istore 10
      // 2c5: aload 9
      // 2c7: astore 11
      // 2c9: new java/util/ArrayList
      // 2cc: dup
      // 2cd: invokespecial java/util/ArrayList.<init> ()V
      // 2d0: checkcast java/util/Collection
      // 2d3: astore 12
      // 2d5: bipush 0
      // 2d6: istore 13
      // 2d8: aload 11
      // 2da: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 2df: astore 14
      // 2e1: aload 14
      // 2e3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2e8: ifeq 33a
      // 2eb: aload 14
      // 2ed: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f2: astore 15
      // 2f4: aload 15
      // 2f6: checkcast com/auralys/desktop/LrcLibEntry
      // 2f9: astore 16
      // 2fb: bipush 0
      // 2fc: istore 17
      // 2fe: aload 1
      // 2ff: invokevirtual com/auralys/desktop/Query.getDurationSec ()I
      // 302: ifle 325
      // 305: aload 16
      // 307: invokevirtual com/auralys/desktop/LrcLibEntry.getDuration ()Ljava/lang/Double;
      // 30a: ifnull 325
      // 30d: aload 16
      // 30f: invokevirtual com/auralys/desktop/LrcLibEntry.getDuration ()Ljava/lang/Double;
      // 312: invokevirtual java/lang/Double.doubleValue ()D
      // 315: aload 1
      // 316: invokevirtual com/auralys/desktop/Query.getDurationSec ()I
      // 319: i2d
      // 31a: dsub
      // 31b: invokestatic java/lang/Math.abs (D)D
      // 31e: ldc2_w 6.0
      // 321: dcmpg
      // 322: ifgt 329
      // 325: bipush 1
      // 326: goto 32a
      // 329: bipush 0
      // 32a: ifeq 2e1
      // 32d: aload 12
      // 32f: aload 15
      // 331: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 336: pop
      // 337: goto 2e1
      // 33a: aload 12
      // 33c: checkcast java/util/List
      // 33f: nop
      // 340: checkcast java/lang/Iterable
      // 343: astore 9
      // 345: nop
      // 346: bipush 0
      // 347: istore 10
      // 349: aload 9
      // 34b: new com/auralys/desktop/Lyrics$lrcLib$$inlined$sortedBy$1
      // 34e: dup
      // 34f: aload 1
      // 350: invokespecial com/auralys/desktop/Lyrics$lrcLib$$inlined$sortedBy$1.<init> (Lcom/auralys/desktop/Query;)V
      // 353: checkcast java/util/Comparator
      // 356: invokestatic kotlin/collections/CollectionsKt.sortedWith (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
      // 359: astore 8
      // 35b: aload 8
      // 35d: checkcast java/lang/Iterable
      // 360: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 365: astore 11
      // 367: aload 11
      // 369: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 36e: ifeq 3d7
      // 371: aload 11
      // 373: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 378: checkcast com/auralys/desktop/LrcLibEntry
      // 37b: astore 12
      // 37d: bipush 0
      // 37e: istore 13
      // 380: aload 12
      // 382: invokevirtual com/auralys/desktop/LrcLibEntry.getSyncedLyrics ()Ljava/lang/String;
      // 385: dup
      // 386: ifnull 3c9
      // 389: astore 14
      // 38b: aload 14
      // 38d: astore 15
      // 38f: bipush 0
      // 390: istore 16
      // 392: aload 15
      // 394: checkcast java/lang/CharSequence
      // 397: invokestatic kotlin/text/StringsKt.isBlank (Ljava/lang/CharSequence;)Z
      // 39a: ifne 3a1
      // 39d: bipush 1
      // 39e: goto 3a2
      // 3a1: bipush 0
      // 3a2: nop
      // 3a3: ifeq 3ab
      // 3a6: aload 14
      // 3a8: goto 3ac
      // 3ab: aconst_null
      // 3ac: dup
      // 3ad: ifnull 3c9
      // 3b0: astore 15
      // 3b2: bipush 0
      // 3b3: istore 16
      // 3b5: getstatic com/auralys/desktop/Lyrics.INSTANCE Lcom/auralys/desktop/Lyrics;
      // 3b8: ldc "LrcLib"
      // 3ba: getstatic com/auralys/desktop/Lyrics.INSTANCE Lcom/auralys/desktop/Lyrics;
      // 3bd: aload 15
      // 3bf: invokespecial com/auralys/desktop/Lyrics.parseLrc (Ljava/lang/String;)Ljava/util/List;
      // 3c2: aload 1
      // 3c3: invokespecial com/auralys/desktop/Lyrics.timed (Ljava/lang/String;Ljava/util/List;Lcom/auralys/desktop/Query;)Lcom/auralys/desktop/Found$Timed;
      // 3c6: goto 3cb
      // 3c9: pop
      // 3ca: aconst_null
      // 3cb: astore 12
      // 3cd: aload 12
      // 3cf: ifnull 367
      // 3d2: aload 12
      // 3d4: goto 3d8
      // 3d7: aconst_null
      // 3d8: astore 9
      // 3da: aload 9
      // 3dc: ifnull 3ec
      // 3df: aload 9
      // 3e1: astore 11
      // 3e3: bipush 0
      // 3e4: istore 12
      // 3e6: aload 11
      // 3e8: checkcast com/auralys/desktop/Found
      // 3eb: areturn
      // 3ec: aload 2
      // 3ed: ifnonnull 1a7
      // 3f0: aload 8
      // 3f2: checkcast java/lang/Iterable
      // 3f5: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 3fa: astore 10
      // 3fc: aload 10
      // 3fe: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 403: ifeq 452
      // 406: aload 10
      // 408: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 40d: checkcast com/auralys/desktop/LrcLibEntry
      // 410: astore 11
      // 412: bipush 0
      // 413: istore 12
      // 415: aload 11
      // 417: invokevirtual com/auralys/desktop/LrcLibEntry.getPlainLyrics ()Ljava/lang/String;
      // 41a: dup
      // 41b: ifnull 444
      // 41e: astore 13
      // 420: aload 13
      // 422: astore 14
      // 424: bipush 0
      // 425: istore 15
      // 427: aload 14
      // 429: checkcast java/lang/CharSequence
      // 42c: invokestatic kotlin/text/StringsKt.isBlank (Ljava/lang/CharSequence;)Z
      // 42f: ifne 436
      // 432: bipush 1
      // 433: goto 437
      // 436: bipush 0
      // 437: nop
      // 438: ifeq 440
      // 43b: aload 13
      // 43d: goto 446
      // 440: aconst_null
      // 441: goto 446
      // 444: pop
      // 445: aconst_null
      // 446: astore 11
      // 448: aload 11
      // 44a: ifnull 3fc
      // 44d: aload 11
      // 44f: goto 453
      // 452: aconst_null
      // 453: astore 2
      // 454: goto 1a7
      // 457: aload 2
      // 458: dup
      // 459: ifnull 46f
      // 45c: astore 5
      // 45e: bipush 0
      // 45f: istore 6
      // 461: new com/auralys/desktop/Found$Text
      // 464: dup
      // 465: ldc "LrcLib"
      // 467: aload 5
      // 469: invokespecial com/auralys/desktop/Found$Text.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 46c: goto 471
      // 46f: pop
      // 470: aconst_null
      // 471: checkcast com/auralys/desktop/Found
      // 474: areturn
   }

   private fun unison(q: Query): Found? {
      for (java.lang.String title : q.getTitles()) {
         var var10000: java.lang.String = this.enc(title);
         val var10001: java.lang.String = this.enc(q.getArtist());
         var var10002: java.lang.String = q.getAlbum();
         var10002 = if (var10002 != null) "&album=${INSTANCE.enc(var10002)}" else null;
         if (var10002 == null) {
            var10002 = "";
         }

         var10000 = get$default(
            this,
            "https://unison.boidu.dev/lyrics?song=$var10000&artist=$var10001$var10002${if (q.getDurationSec() > 0) "&duration=${q.getDurationSec()}" else ""}",
            0L,
            2,
            null
         );
         if (var10000 != null) {
            val var25: JsonElement = INSTANCE.tree(var10000);
            if (var25 != null) {
               val var26: JsonElement = if (INSTANCE.text(INSTANCE.obj(var25, "success")) == "true") var25 else null;
               if (var26 != null) {
                  val var27: JsonElement = this.obj(var26, "data");
                  if (var27 != null) {
                     var10000 = this.text(this.obj(var27, "lyrics"));
                     if (var10000 != null) {
                        var10000 = if (!StringsKt.isBlank(var10000)) var10000 else null;
                        if (var10000 != null) {
                           var10000 = this.text(this.obj(var27, "format"));
                           if (var10000 == null) {
                              var10000 = "";
                           }

                           var10000 = this.text(this.obj(var27, "syncType"));
                           if (var10000 == null) {
                              var10000 = "";
                           }

                           if (StringsKt.equals(var10000, "plain", true)) {
                              return new Found.Text("Unison", var10000);
                           }

                           if (StringsKt.equals(var10000, "ttml", true)) {
                              val var20: Found.Timed = this.timed("Unison", this.parseTtml(var10000), q);
                              if (var20 != null) {
                                 return var20;
                              }
                           } else {
                              val var21: Found.Timed = this.timed("Unison", this.parseLrc(var10000), q);
                              if (var21 != null) {
                                 return var21;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   private fun kugou(q: Query): Found? {
      var keyword: java.lang.String;
      var seconds: Int;
      var var10000: JsonElement;
      label193: {
         keyword = "${kugou$bare(q.getCleanTitle())} - ${kugou$bare(q.getArtist())}";
         seconds = q.getDurationSec();
         val candidate: java.lang.String = get$default(
            this, "https://mobileservice.kugou.com/api/v3/search/song?version=9108&plat=0&pagesize=8&showtype=0&keyword=${this.enc(keyword)}", 0L, 2, null
         );
         if (candidate != null) {
            val id: JsonElement = INSTANCE.tree(candidate);
            if (id != null) {
               val key: JsonElement = this.obj(id, "data");
               if (key != null) {
                  var10000 = this.obj(key, "info");
                  break label193;
               }
            }
         }

         var10000 = null;
      }

      var var83: java.util.List = (var10000 as? JsonArray) as java.util.List;
      if ((var10000 as? JsonArray) as java.util.List == null) {
         var83 = CollectionsKt.emptyList();
      }

      var var24: java.lang.Iterable = var83;
      var content: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : var24) {
         if (INSTANCE.sameTitle(INSTANCE.text(INSTANCE.obj(`$this$all$iv` as JsonElement, "songname")), q)
            && INSTANCE.sameArtist(INSTANCE.text(INSTANCE.obj(`$this$all$iv` as JsonElement, "singername")), q)) {
            content.add(`$this$all$iv`);
         }
      }

      var24 = content as java.util.List;
      content = new ArrayList();

      for (Object element$iv$iv$iv : var24) {
         val var16: JsonElement = var68 as JsonElement;
         val var84: java.lang.String = INSTANCE.text(INSTANCE.obj(var68 as JsonElement, "hash"));
         val var85: Pair;
         if (var84 == null) {
            var85 = null;
         } else {
            var var95: Int;
            label171: {
               val var19: JsonElement = INSTANCE.obj(var16, "duration");
               val var10001: JsonPrimitive = var19 as? JsonPrimitive;
               if ((var19 as? JsonPrimitive) != null) {
                  val var94: Int = JsonElementKt.getIntOrNull(var10001);
                  if (var94 != null) {
                     var95 = var94;
                     break label171;
                  }
               }

               var95 = -1;
            }

            var85 = TuplesKt.to(var84, var95);
         }

         if (var85 != null) {
            content.add(var85);
         }
      }

      var24 = content as java.util.List;
      content = new ArrayList();

      for (Object element$iv$ivx : var24) {
         if (seconds <= 0 || Math.abs(((`element$iv$ivx` as Pair).getSecond() as java.lang.Number).intValue() - seconds) <= 8) {
            content.add(`element$iv$ivx`);
         }
      }

      var24 = CollectionsKt.sortedWith(content as java.util.List, new Lyrics$kugou$$inlined$sortedBy$1(seconds));
      content = new ArrayList(CollectionsKt.collectionSizeOrDefault(var24, 10));

      for (Object item$iv$iv : var24) {
         content.add((var58 as Pair).getFirst() as java.lang.String);
      }

      val var42: java.util.Iterator = (content as java.util.List).iterator();

      while (true) {
         if (var42.hasNext()) {
            val var49: JsonElement = CollectionsKt.firstOrNull(kugou$candidates(q, "hash=${var42.next() as java.lang.String}")) as JsonElement;
            if (var49 == null) {
               continue;
            }

            var10000 = var49;
            break;
         }

         var10000 = null;
         break;
      }

      if (var10000 == null) {
         var10000 = CollectionsKt.firstOrNull(kugou$candidates(q, "keyword=${this.enc(keyword)}${if (seconds > 0) "&duration=${seconds * 1000}" else ""}")) as JsonElement;
         if (var10000 == null) {
            return null;
         }
      }

      val var87: java.lang.String = this.text(this.obj(var10000, "id"));
      if (var87 == null) {
         return null;
      } else {
         val var88: java.lang.String = this.text(this.obj(var10000, "accesskey"));
         if (var88 == null) {
            return null;
         } else {
            var var97: JsonElement;
            label136: {
               var89 = this;
               val var54: java.lang.String = get$default(
                  this,
                  "https://lyrics.kugou.com/download?fmt=lrc&charset=utf8&client=pc&ver=1&id=${this.enc(var87)}&accesskey=${this.enc(var88)}",
                  0L,
                  2,
                  null
               );
               if (var54 != null) {
                  var97 = INSTANCE.tree(var54);
                  var89 = this;
                  if (var97 != null) {
                     var97 = this.obj(var97, "content");
                     break label136;
                  }
               }

               var97 = null;
            }

            val var90: java.lang.String = var89.text(var97);
            if (var90 == null) {
               return null;
            } else {
               val var43: java.lang.String = var90;
               val var60: Lyrics = this;

               var var65: Lyrics;
               try {
                  var65 = var60;
                  val var91: ByteArray = Base64.getDecoder().decode(var43);
                  var65 = (Lyrics)Result.constructor-impl(new java.lang.String(var91, Charsets.UTF_8));
               } catch (var23: java.lang.Throwable) {
                  var65 = (Lyrics)Result.constructor-impl(ResultKt.createFailure(var23));
               }

               val var92: java.lang.String = (if (Result.isFailure-impl(var65)) null else var65) as java.lang.String;
               if (var92 == null) {
                  return null;
               } else {
                  val var55: java.lang.String = this.stripKugouCredits(var92);
                  if (!StringsKt.isBlank(var55)) {
                     val var72: java.util.Iterator = StringsKt.lineSequence(var55).iterator();

                     while (true) {
                        if (!var72.hasNext()) {
                           var93 = true;
                           break;
                        }

                        val var80: java.lang.String = timeTag.replace(var72.next() as java.lang.String, "");
                        if (!StringsKt.isBlank(var80) && !StringsKt.contains$default(var80, "纯音乐", false, 2, null)) {
                           var93 = false;
                           break;
                        }
                     }

                     if (!var93) {
                        return this.timed("KuGou", this.parseLrc(var55), q);
                     }
                  }

                  return null;
               }
            }
         }
      }
   }

   private fun stripKugouCredits(lrc: String): String {
      val stamped: Regex = new Regex("\\[\\d{2}:\\d{2}\\.\\d{2,3}].*");
      val credit: Regex = new Regex(".+][^\\[]+[:：].+");
      val lines: java.util.List = SequencesKt.toList(SequencesKt.filter(StringsKt.lineSequence(lrc), Lyrics::stripKugouCredits$lambda$0));
      if (lines.isEmpty()) {
         return "";
      } else {
         val it: java.util.Iterator = (RangesKt.downTo(Math.min(30, CollectionsKt.getLastIndex(lines)), 0) as java.lang.Iterable).iterator();

         var var10000: Any;
         while (true) {
            if (it.hasNext()) {
               val `$this$firstOrNull$iv`: Any = it.next();
               if (!credit.matches(lines.get((`$this$firstOrNull$iv` as java.lang.Number).intValue()) as java.lang.CharSequence)) {
                  continue;
               }

               var10000 = `$this$firstOrNull$iv`;
               break;
            }

            var10000 = null;
            break;
         }

         val body: java.util.List = CollectionsKt.drop(lines, if (var10000 as Int != null) (var10000 as Int).intValue() + 1 else 0);
         val var23: java.util.Iterator = ((new IntRange(0, Math.min(30, CollectionsKt.getLastIndex(body)))) as java.lang.Iterable).iterator();

         while (true) {
            if (var23.hasNext()) {
               val var14: Any = var23.next();
               if (!credit.matches(body.get(CollectionsKt.getLastIndex(body) - (var14 as java.lang.Number).intValue()) as java.lang.CharSequence)) {
                  continue;
               }

               var10000 = var14;
               break;
            }

            var10000 = null;
            break;
         }

         return CollectionsKt.joinToString$default(
            CollectionsKt.dropLast(body, if (var10000 as Int != null) (var10000 as Int).intValue() + 1 else 0), "\n", null, null, 0, null, null, 62, null
         );
      }
   }

   private fun parseLrc(lrc: String): List<LyricLine> {
      return SequencesKt.toList(
         SequencesKt.sortedWith(SequencesKt.flatMapIterable(StringsKt.lineSequence(lrc), Lyrics::parseLrc$lambda$0), new Lyrics$parseLrc$$inlined$sortedBy$1())
      );
   }

   private fun parseTtml(xml: String): List<LyricLine> {
      val lines: Lyrics = this;

      var `$this$sortedBy$iv`: Lyrics;
      try {
         `$this$sortedBy$iv` = lines;
         val p: DocumentBuilderFactory = DocumentBuilderFactory.newInstance();

         try {
            p.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            val var26: Any = Result.constructor-impl(Unit.INSTANCE);
         } catch (var17: java.lang.Throwable) {
            val `$this$parseTtml_u24lambda_u240_u240`: Any = Result.constructor-impl(ResultKt.createFailure(var17));
         }

         p.setXIncludeAware(false);
         `$this$sortedBy$iv` = (Lyrics)Result.constructor-impl(p.newDocumentBuilder().parse(new InputSource(new StringReader(xml))));
      } catch (var18: java.lang.Throwable) {
         `$this$sortedBy$iv` = (Lyrics)Result.constructor-impl(ResultKt.createFailure(var18));
      }

      val var10000: Document = (if (Result.isFailure-impl(`$this$sortedBy$iv`)) null else `$this$sortedBy$iv`) as Document;
      if (var10000 == null) {
         return CollectionsKt.emptyList();
      } else {
         val paragraphs: NodeList = var10000.getElementsByTagName("p");
         val var19: ArrayList = new ArrayList();
         var var21: Int = 0;

         for (int var23 = paragraphs.getLength(); i < var23; i++) {
            val var27: Node = paragraphs.item(var21);
            val var30: Element = var27 as? Element;
            if ((var27 as? Element) != null) {
               var var10001: java.lang.String = var30.getAttribute("begin");
               val var31: java.lang.Long = this.ttmlTime(var10001);
               if (var31 != null) {
                  val begin: Long = var31;
                  var10001 = var30.getAttribute("end");
                  val var32: java.lang.Long = this.ttmlTime(var10001);
                  val var28: Long = var32 ?: 0L;
                  val var14: StringBuilder = new StringBuilder();
                  INSTANCE.collectTtml(var30, var14);
                  val var33: java.lang.String = var14.toString();
                  val text: java.lang.String = StringsKt.trim(new Regex("\\s+").replace(var33, " ")).toString();
                  if (text.length() > 0) {
                     var19.add(new LyricLine(begin, text, var28));
                  }
               }
            }
         }

         return this.withGaps(CollectionsKt.sortedWith(var19, new Lyrics$parseTtml$$inlined$sortedBy$1()));
      }
   }

   private fun collectTtml(node: Node, out: StringBuilder) {
      for (Node child = node.getFirstChild(); child != null; child = child.getNextSibling()) {
         val var4: Short = child.getNodeType();
         if (var4 == 3) {
            out.append(child.getNodeValue());
         } else if (var4 == 1) {
            val e: Element = child as Element;
            if (!((child as Element).getAttribute("ttm:role") == "x-bg")) {
               this.collectTtml(e, out);
            }
         }
      }
   }

   private fun ttmlTime(value: String): Long? {
      val v: java.lang.String = StringsKt.removeSuffix(StringsKt.trim(value).toString(), "s");
      if (v.length() == 0) {
         return null;
      } else {
         val parts: java.util.List = StringsKt.split$default(v, new char[]{':'}, false, 0, 6, null);
         var var8: Double = 0.0;

         for (java.lang.String part : parts) {
            val var9: Double = var8 * 60;
            val var10001: java.lang.Double = StringsKt.toDoubleOrNull(part);
            if (var10001 == null) {
               return null;
            }

            var8 = var9 + var10001;
         }

         return (long)(var8 * (double)1000);
      }
   }

   private fun withGaps(lines: List<LyricLine>): List<LyricLine> {
      val out: ArrayList = new ArrayList(lines.size() + 8);
      val `$this$forEachIndexed$iv`: java.lang.Iterable = lines;
      var `index$iv`: Int = 0;

      for (Object item$iv : $this$forEachIndexed$iv) {
         val var8: Int = `index$iv`++;
         if (var8 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         val line: LyricLine = `item$iv` as LyricLine;
         out.add(`item$iv` as LyricLine);
         val next: LyricLine = CollectionsKt.getOrNull(lines, var8 + 1) as LyricLine;
         if (next != null && line.getEndMs() > 0L && next.getMs() - line.getEndMs() >= 7000L) {
            out.add(new LyricLine(line.getEndMs() + (long)300, "", 0L, 4, null));
         }
      }

      return out;
   }

   @JvmStatic
   fun `kugou$bare`(s: java.lang.String): java.lang.String {
      val var4: java.lang.CharSequence = StringsKt.trim(new Regex("[(（].*?[)）]").replace(s, "")).toString();
      return (if (StringsKt.isBlank(var4)) s else var4) as java.lang.String;
   }

   @JvmStatic
   fun `kugou$candidates`(`$q`: Query, query: java.lang.String): MutableList<JsonElement> {
      var var19: JsonElement;
      label58: {
         val var10000: java.lang.String = get$default(INSTANCE, "https://lyrics.kugou.com/search?ver=1&man=yes&client=pc&$query", 0L, 2, null);
         if (var10000 != null) {
            var19 = INSTANCE.tree(var10000);
            if (var19 != null) {
               var19 = INSTANCE.obj(var19, "candidates");
               break label58;
            }
         }

         var19 = null;
      }

      var var20: java.util.List = (var19 as? JsonArray) as java.util.List;
      if ((var19 as? JsonArray) as java.util.List == null) {
         var20 = CollectionsKt.emptyList();
      }

      val var13: java.lang.Iterable = var20;
      val `destination$iv$iv`: java.util.Collection = new ArrayList();

      for (Object element$iv$iv : var13) {
         label45: {
            val c: JsonElement = `element$iv$iv` as JsonElement;
            var it: java.lang.String = INSTANCE.text(INSTANCE.obj(`element$iv$iv` as JsonElement, "song"));
            if (it == null || INSTANCE.sameTitle(it, `$q`)) {
               it = INSTANCE.text(INSTANCE.obj(c, "singer"));
               if (it == null || INSTANCE.sameArtist(it, `$q`)) {
                  var21 = true;
                  break label45;
               }
            }

            var21 = false;
         }

         if (var21) {
            `destination$iv$iv`.add(`element$iv$iv`);
         }
      }

      return `destination$iv$iv` as MutableList<JsonElement>;
   }

   @JvmStatic
   fun JsonBuilder.`json$lambda$0`(): Unit {
      `$this$Json`.setIgnoreUnknownKeys(true);
      `$this$Json`.setLenient(true);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `stripKugouCredits$lambda$0`(`$stamped`: Regex, it: java.lang.String): Boolean {
      return `$stamped`.matches(it);
   }

   @JvmStatic
   fun `parseLrc$lambda$0`(line: java.lang.String): java.lang.Iterable {
      var tags: java.util.List;
      var var25: Int;
      label29: {
         tags = SequencesKt.toList(Regex.findAll$default(timeTag, line, 0, 2, null));
         val var10000: MatchResult = CollectionsKt.lastOrNull(tags) as MatchResult;
         if (var10000 != null) {
            val var24: IntRange = var10000.getRange();
            if (var24 != null) {
               var25 = var24.getLast() + 1;
               break label29;
            }
         }

         var25 = 0;
      }

      val var26: java.lang.String = line.substring(var25);
      val text: java.lang.String = StringsKt.trim(wordTag.replace(var26, "")).toString();
      val var21: java.lang.Iterable = tags;
      val `destination$iv$iv`: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(tags, 10));

      for (Object item$iv$iv : $this$map$iv) {
         val m: MatchResult = `item$iv$iv` as MatchResult;
         val min: Long = java.lang.Long.parseLong((`item$iv$iv` as MatchResult).getGroupValues().get(1) as java.lang.String);
         val sec: Long = java.lang.Long.parseLong((`item$iv$iv` as MatchResult).getGroupValues().get(2) as java.lang.String);
         val it: java.lang.String = m.getGroupValues().get(3) as java.lang.String;
         `destination$iv$iv`.add(
            new LyricLine(
               min * (long)'\uea60'
                  + sec * (long)1000
                  + (if (it.length() == 0) 0L else java.lang.Long.parseLong(StringsKt.take(StringsKt.padEnd(it, 3, '0'), 3))),
               text,
               0L,
               4,
               null
            )
         );
      }

      return `destination$iv$iv` as java.util.List;
   }

   @JvmStatic
   fun {
      val var10000: HttpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(4L)).followRedirects(Redirect.NORMAL).build();
      http = var10000;
   }
}
