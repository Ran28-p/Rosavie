package com.auralys.desktop

import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.InnerTube.ExtractionTransport
import com.metrolist.innertubex.InnerTubeLogEvent
import com.metrolist.innertubex.InnerTubeLogLevel
import com.metrolist.innertubex.InnerTubeLogger
import com.metrolist.innertubex.cipher.PlayerConfigRepository
import com.metrolist.innertubex.cipher.RemotePlayerConfigStore
import com.metrolist.innertubex.cipher.YouTubeCipherService
import com.metrolist.innertubex.extraction.AudioQuality
import com.metrolist.innertubex.extraction.ContentHints
import com.metrolist.innertubex.extraction.ExtractedStream
import com.metrolist.innertubex.extraction.ExtractionCipherService
import com.metrolist.innertubex.extraction.InnerTubeExtractor
import com.metrolist.innertubex.extraction.PlaybackNonceKt
import com.metrolist.innertubex.extraction.PlayerConfig
import com.metrolist.innertubex.extraction.PoTokenResult
import com.metrolist.innertubex.extraction.TokenProvider
import com.metrolist.innertubex.extraction.TokenProviderCapabilities
import com.metrolist.innertubex.extraction.YtConfigParser
import com.metrolist.innertubex.extraction.YtConfigParserImpl
import java.io.File
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.SpillingKt
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.MutexKt
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerializationStrategy
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonBuilder
import kotlinx.serialization.json.JsonKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nStreamResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamResolver.kt\ncom/auralys/desktop/StreamResolver\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,128:1\n1#2:129\n117#3,10:130\n*S KotlinDebug\n*F\n+ 1 StreamResolver.kt\ncom/auralys/desktop/StreamResolver\n*L\n89#1:130,10\n*E\n"])
public object StreamResolver {
   private const val CONFIG_URL: String = "https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/library/src/main/assets/player_configs.json"
   private final val mutex: Mutex = MutexKt.Mutex$default(false, 1, null)
   private final var current: com.auralys.desktop.StreamResolver.Bundle?
   private final val configFile: File = new File(Store.INSTANCE.getDir(), "player_configs.json")
   private final val configJson: Json = JsonKt.Json$default(null, StreamResolver::configJson$lambda$0, 1, null)

   private final val configRepository: <unrepresentable> =
      new PlayerConfigRepository() {
         private final StreamResolver.SavedConfig saved;
         private final boolean enabled;
         private final java.lang.String sourceUrl;
         private final java.lang.String defaultSourceUrl;
         private java.lang.String cachedJson;
         private long cachedAtMs;
         private java.lang.String cachedSourceUrl;
         private java.lang.String cachedEtag;

         {
            val var1: <unrepresentable> = this;

            var `$this$saved_u24lambda_u240`: <unrepresentable>;
            try {
               `$this$saved_u24lambda_u240` = var1 as <unrepresentable>;
               `$this$saved_u24lambda_u240` = Result.constructor-impl(
                  StreamResolver.access$getConfigJson$p()
                     .decodeFromString(
                        StreamResolver.SavedConfig.Companion.serializer() as DeserializationStrategy,
                        FilesKt.readText$default(StreamResolver.access$getConfigFile$p(), null, 1, null)
                     ) as StreamResolver.SavedConfig
               );
            } catch (var5: java.lang.Throwable) {
               `$this$saved_u24lambda_u240` = Result.constructor-impl(ResultKt.createFailure(var5));
            }

            this.saved = (
               if (Result.isFailure-impl(`$this$saved_u24lambda_u240`))
                  new StreamResolver.SavedConfig(null, 0L, null, null, 15, null)
                  else
                  `$this$saved_u24lambda_u240`
            ) as StreamResolver.SavedConfig;
            this.enabled = true;
            this.sourceUrl = "https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/library/src/main/assets/player_configs.json";
            this.defaultSourceUrl = "https://raw.githubusercontent.com/ZemerTeam/zemer-cipher/master/library/src/main/assets/player_configs.json";
            this.cachedJson = this.saved.getJson();
            this.cachedAtMs = this.saved.getAtMs();
            this.cachedSourceUrl = this.saved.getUrl();
            this.cachedEtag = this.saved.getEtag();
         }

         private final void save() {
            val var1: <unrepresentable> = this;

            try {
               SafeFile.INSTANCE
                  .write(
                     StreamResolver.access$getConfigFile$p(),
                     StreamResolver.access$getConfigJson$p()
                        .encodeToString(
                           StreamResolver.SavedConfig.Companion.serializer() as SerializationStrategy,
                           new StreamResolver.SavedConfig(var1.getCachedJson(), var1.getCachedAtMs(), var1.getCachedSourceUrl(), var1.getCachedEtag())
                        )
                  );
               val var6: Any = Result.constructor-impl(Unit.INSTANCE);
            } catch (var4: java.lang.Throwable) {
               val `$this$save_u24lambda_u241`: Any = Result.constructor-impl(ResultKt.createFailure(var4));
            }
         }

         public boolean getEnabled() {
            return this.enabled;
         }

         public java.lang.String getSourceUrl() {
            return this.sourceUrl;
         }

         public java.lang.String getDefaultSourceUrl() {
            return this.defaultSourceUrl;
         }

         public java.lang.String getCachedJson() {
            return this.cachedJson;
         }

         public void setCachedJson(java.lang.String value) {
            this.cachedJson = value;
            this.save();
         }

         public long getCachedAtMs() {
            return this.cachedAtMs;
         }

         public void setCachedAtMs(long value) {
            this.cachedAtMs = value;
            this.save();
         }

         public java.lang.String getCachedSourceUrl() {
            return this.cachedSourceUrl;
         }

         public void setCachedSourceUrl(java.lang.String value) {
            this.cachedSourceUrl = value;
            this.save();
         }

         public java.lang.String getCachedEtag() {
            return this.cachedEtag;
         }

         public void setCachedEtag(java.lang.String value) {
            this.cachedEtag = value;
            this.save();
         }
      }

   private final val tokenProvider: <unrepresentable> =
      new TokenProvider() {
         private final TokenProviderCapabilities capabilities;

         {
            this.capabilities = new TokenProviderCapabilities(SetsKt.emptySet(), false);
         }

         public TokenProviderCapabilities getCapabilities() {
            return this.capabilities;
         }

         public Object getPoToken(
            java.lang.String videoId, java.lang.String visitorData, java.lang.String cookie, Continuation<? super PoTokenResult> $completion
         ) {
            return null;
         }

         public Object close(Continuation<? super Unit> $completion) {
            return Unit.INSTANCE;
         }
      }

   private final val logger: InnerTubeLogger = StreamResolver::logger$lambda$0

   public suspend fun prewarm() {
      var `$continuation`: Continuation;
      label40: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label40;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            Object L$0;
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.prewarm(this as Continuation<? super Unit>);
            }
         };
      }

      val `$result`: Any = `$continuation`.result;
      val var7: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      var var10000: Any;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure(`$result`);
            val var2: StreamResolver = this;

            try {
               val var13: StreamResolver = var2;
               `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(var2);
               `$continuation`.label = 1;
               var10000 = var13.bundle(`$continuation`);
            } catch (var9: java.lang.Throwable) {
               val var12: Any = Result.constructor-impl(ResultKt.createFailure(var9));
               return Unit.INSTANCE;
            }

            if (var10000 === var7) {
               return var7;
            }
            break;
         case 1:
            var `$this$prewarm_u24lambda_u240`: StreamResolver = `$continuation`.L$0 as StreamResolver;

            try {
               ResultKt.throwOnFailure(`$result`);
               var10000 = `$result`;
               break;
            } catch (var10: java.lang.Throwable) {
               `$this$prewarm_u24lambda_u240` = (StreamResolver)Result.constructor-impl(ResultKt.createFailure(var10));
               return Unit.INSTANCE;
            }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      try {
         val var15: Any = Result.constructor-impl(var10000 as StreamResolver.Bundle);
      } catch (var8: java.lang.Throwable) {
         val var14: Any = Result.constructor-impl(ResultKt.createFailure(var8));
      }

      return Unit.INSTANCE;
   }

   private suspend fun bundle(): com.auralys.desktop.StreamResolver.Bundle {
      label67: {
         var `$continuation`: Continuation;
         label65: {
            if (`$completion` is <unrepresentable>) {
               `$continuation` = `$completion` as <unrepresentable>;
               if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
                  `$continuation`.label -= Integer.MIN_VALUE;
                  break label65;
               }
            }

            `$continuation` = new ContinuationImpl(this, `$completion`) {
               Object L$0;
               Object L$1;
               int label;

               {
                  super(`$completion`);
                  this.this$0 = `this$0`;
               }

               @Nullable
               public final Object invokeSuspend(@NotNull Object $result) {
                  this.result = `$result`;
                  this.label |= Integer.MIN_VALUE;
                  return StreamResolver.access$bundle(this.this$0, this as Continuation);
               }
            };
         }

         val `$result`: Any = `$continuation`.result;
         val var17: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var `$this$withLock_u24default$iv`: Mutex;
         var `owner$iv`: Any;
         switch ($continuation.label) {
            case 0: {
               ResultKt.throwOnFailure(`$result`);
               val var20: ExtractionTransport = YouTube.INSTANCE.extractionTransport();
               if (current != null) {
                  val var21: StreamResolver.Bundle = current;
                  val var10000: StreamResolver.Bundle = if (current.getGeneration() == var20.getGeneration()) var21 else null;
                  if (var10000 != null) {
                     return var10000;
                  }
               }

               `$this$withLock_u24default$iv` = mutex;
               `owner$iv` = null;
               `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(var20);
               `$continuation`.L$1 = `$this$withLock_u24default$iv`;
               `$continuation`.label = 1;
               if (`$this$withLock_u24default$iv`.lock(null, `$continuation`) === var17) {
                  return var17;
               }
               break;
            }
            case 1: {
               `owner$iv` = null;
               `$this$withLock_u24default$iv` = `$continuation`.L$1 as Mutex;
               val transport: ExtractionTransport = `$continuation`.L$0 as ExtractionTransport;
               ResultKt.throwOnFailure(`$result`);
               break;
            }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         try {
            label57: {
               val var24: ExtractionTransport = YouTube.INSTANCE.extractionTransport();
               if (current != null) {
                  val parser: StreamResolver.Bundle = current;
                  if ((if (current.getGeneration() == var24.getGeneration()) parser else null) != null) {
                     break label57;
                  }
               }

               val store: RemotePlayerConfigStore = new RemotePlayerConfigStore(var24.getHttpClient(), configRepository, logger);
               val cipher: YouTubeCipherService = new YouTubeCipherService(var24.getHttpClient(), store, logger);
               val var26: YtConfigParser = (new YtConfigParserImpl(var24.getHttpClient(), var24.getInnerTube(), store, logger, null, 16, null)) as YtConfigParser;
               current = new StreamResolver.Bundle(var24.getGeneration(), new InnerTubeExtractor(new YtConfigParser(var26) {
                  {
                     this.$parser = `$parser`;
                     this.$$delegate_0 = `$parser`;
                  }

                  // $VF: Handled exception range with multiple entry points by splitting it
                  // $VF: Duplicated exception handlers to handle obfuscated exceptions
                  public Object fetchConfig(java.lang.String videoId, boolean useLoginCookies, Continuation<? super PlayerConfig> $completion) {
                     var `$continuation`: Continuation;
                     label59: {
                        if (`$completion` is <unrepresentable>) {
                           `$continuation` = `$completion` as <unrepresentable>;
                           if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
                              `$continuation`.label -= Integer.MIN_VALUE;
                              break label59;
                           }
                        }

                        `$continuation` = new ContinuationImpl(this, `$completion`) {
                           Object L$0;
                           Object L$1;
                           boolean Z$0;
                           int label;

                           {
                              super(`$completionx`);
                              this.this$0 = `this$0`;
                           }

                           public final Object invokeSuspend(Object $result) {
                              this.result = `$result`;
                              this.label |= Integer.MIN_VALUE;
                              return this.this$0.fetchConfig(null, false, this as Continuation<? super PlayerConfig>);
                           }
                        };
                     }

                     val `$result`: Any = `$continuation`.result;
                     val var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     var var15: Any;
                     switch ($continuation.label) {
                        case 0:
                           ResultKt.throwOnFailure(`$result`);

                           try {
                              var15 = this.$parser;
                              val var10002: Boolean = useLoginCookies;
                              `$continuation`.L$0 = videoId;
                              `$continuation`.Z$0 = useLoginCookies;
                              `$continuation`.label = 1;
                              var15 = (YtConfigParser)var15.fetchConfig(videoId, var10002, `$continuation`);
                           } catch (var10: IllegalStateException) {
                              var15 = this.$parser;
                              `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(videoId);
                              `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(var10);
                              `$continuation`.Z$0 = useLoginCookies;
                              `$continuation`.label = 2;
                              var15 = (YtConfigParser)var15.fetchEmbeddedConfig(videoId, false, `$continuation`);
                              if (var15 === var8) {
                                 return var8;
                              }

                              return var15 as PlayerConfig;
                           }

                           if (var15 === var8) {
                              return var8;
                           }
                           break;
                        case 1:
                           useLoginCookies = `$continuation`.Z$0;
                           videoId = `$continuation`.L$0 as java.lang.String;

                           try {
                              ResultKt.throwOnFailure(`$result`);
                              var15 = (YtConfigParser)`$result`;
                              break;
                           } catch (var11: IllegalStateException) {
                              var15 = this.$parser;
                              `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(`$continuation`.L$0 as java.lang.String);
                              `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(var11);
                              `$continuation`.Z$0 = useLoginCookies;
                              `$continuation`.label = 2;
                              var15 = (YtConfigParser)var15.fetchEmbeddedConfig(videoId, false, `$continuation`);
                              if (var15 === var8) {
                                 return var8;
                              }

                              return var15 as PlayerConfig;
                           }
                        case 2:
                           useLoginCookies = `$continuation`.Z$0;
                           val var5: IllegalStateException = `$continuation`.L$1 as IllegalStateException;
                           videoId = `$continuation`.L$0 as java.lang.String;
                           ResultKt.throwOnFailure(`$result`);
                           return `$result` as PlayerConfig;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     try {
                        return var15 as PlayerConfig;
                     } catch (var9: IllegalStateException) {
                        var15 = this.$parser;
                        `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(videoId);
                        `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(var9);
                        `$continuation`.Z$0 = useLoginCookies;
                        `$continuation`.label = 2;
                        var15 = (YtConfigParser)var15.fetchEmbeddedConfig(videoId, false, `$continuation`);
                        return if (var15 === var8) var8 else var15 as PlayerConfig;
                     }
                  }

                  public Object fetchEmbeddedConfig(java.lang.String videoId, boolean useLoginCookies, Continuation<? super PlayerConfig> $completion) {
                     return this.$$delegate_0.fetchEmbeddedConfig(videoId, useLoginCookies, `$completion`);
                  }
               }, cipher as ExtractionCipherService, var24.getInnerTube(), null, tokenProvider, null, logger, 40, null));
            }
         } catch (var18: java.lang.Throwable) {
            `$this$withLock_u24default$iv`.unlock(`owner$iv`);
         }

         `$this$withLock_u24default$iv`.unlock(`owner$iv`);
      }
   }

   public suspend fun resolve(videoId: String, quality: AudioQuality = ...): ExtractedStream {
      var `$continuation`: Continuation;
      label34: {
         if (`$completion` is <unrepresentable>) {
            `$continuation` = `$completion` as <unrepresentable>;
            if (((`$completion` as <unrepresentable>).label and Integer.MIN_VALUE) != 0) {
               `$continuation`.label -= Integer.MIN_VALUE;
               break label34;
            }
         }

         `$continuation` = new ContinuationImpl(this, `$completion`) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
               super(`$completion`);
               this.this$0 = `this$0`;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object $result) {
               this.result = `$result`;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.resolve(null, null, this as Continuation<? super ExtractedStream>);
            }
         };
      }

      var var10000: InnerTubeExtractor;
      label28: {
         val `$result`: Any = `$continuation`.result;
         val var8: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         var var11: ContentHints;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure(`$result`);
               var11 = new ContentHints(null, null, null, null, null, null, null, false, null, false, null, 2047, null)
                  .withStreamCapabilities(false, false, true);
               `$continuation`.L$0 = videoId;
               `$continuation`.L$1 = quality;
               `$continuation`.L$2 = var11;
               `$continuation`.label = 1;
               var10000 = this.bundle(`$continuation`);
               if (var10000 === var8) {
                  return var8;
               }
               break;
            case 1:
               var11 = `$continuation`.L$2 as ContentHints;
               quality = `$continuation`.L$1 as AudioQuality;
               videoId = `$continuation`.L$0 as java.lang.String;
               ResultKt.throwOnFailure(`$result`);
               var10000 = `$result`;
               break;
            case 2:
               var11 = `$continuation`.L$2 as ContentHints;
               quality = `$continuation`.L$1 as AudioQuality;
               videoId = `$continuation`.L$0 as java.lang.String;
               ResultKt.throwOnFailure(`$result`);
               var10000 = (InnerTubeExtractor)`$result`;
               break label28;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var10000 = (var10000 as StreamResolver.Bundle).getExtractor();
         val var10003: java.util.Set = SetsKt.emptySet();
         val var10005: java.lang.String = PlaybackNonceKt.generateClientPlaybackNonce();
         `$continuation`.L$0 = SpillingKt.nullOutSpilledVariable(videoId);
         `$continuation`.L$1 = SpillingKt.nullOutSpilledVariable(quality);
         `$continuation`.L$2 = SpillingKt.nullOutSpilledVariable(var11);
         `$continuation`.label = 2;
         var10000 = (InnerTubeExtractor)var10000.extract(videoId, var11, var10003, quality, var10005, `$continuation`);
         if (var10000 === var8) {
            return var8;
         }
      }

      if (var10000 == null) {
         throw new IllegalArgumentException("Tidak ada stream yang bisa diputar".toString());
      } else {
         return var10000;
      }
   }

   @JvmStatic
   fun JsonBuilder.`configJson$lambda$0`(): Unit {
      `$this$Json`.setIgnoreUnknownKeys(true);
      return Unit.INSTANCE;
   }

   @JvmStatic
   fun `logger$lambda$0`(event: InnerTubeLogEvent) {
      if (event.getLevel() != InnerTubeLogLevel.DEBUG && System.getenv("AURALYS_DEBUG") != null) {
         System.out.println("[innertubex ${event.getLevel()}] ${event.getTag()}: ${event.getMessage()} ${event.getDetails()}");
      }
   }

   private class Bundle(generation: Long, extractor: InnerTubeExtractor) {
      public final val generation: Long
      public final val extractor: InnerTubeExtractor

      init {
         this.generation = generation;
         this.extractor = extractor;
      }
   }

   @Serializable
   private class SavedConfig(json: String = "", atMs: Long = 0L, url: String = "", etag: String = "") {
      public final val json: String
      public final val atMs: Long
      public final val url: String
      public final val etag: String

      init {
         this.json = json;
         this.atMs = atMs;
         this.url = url;
         this.etag = etag;
      }

      fun SavedConfig() {
         this(null, 0L, null, null, 15, null);
      }

      public companion object {
         public fun serializer(): KSerializer<com.auralys.desktop.StreamResolver.SavedConfig> {
            return StreamResolver.SavedConfig.$serializer.INSTANCE as KSerializer<StreamResolver.SavedConfig>;
         }
      }
   }
}
