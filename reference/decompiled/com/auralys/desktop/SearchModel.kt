package com.auralys.desktop

import androidx.compose.runtime.SnapshotStateKt
import androidx.compose.runtime.State
import androidx.compose.runtime.internal.StabilityInferred
import com.metrolist.innertube.YouTube
import com.metrolist.innertube.YouTube.SearchFilter
import com.metrolist.innertube.models.SearchSuggestions
import com.metrolist.innertube.models.YTItem
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.SourceDebugExtension
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Job

@StabilityInferred(parameters = 0)
@SourceDebugExtension(["SMAP\nScreens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Screens.kt\ncom/auralys/desktop/SearchModel\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,573:1\n85#2:574\n117#2,2:575\n85#2:577\n117#2,2:578\n85#2:580\n117#2,2:581\n85#2:583\n117#2,2:584\n85#2:586\n117#2,2:587\n85#2:589\n117#2,2:590\n85#2:592\n117#2,2:593\n85#2:595\n117#2,2:596\n85#2:598\n117#2,2:599\n*S KotlinDebug\n*F\n+ 1 Screens.kt\ncom/auralys/desktop/SearchModel\n*L\n368#1:574\n368#1:575,2\n369#1:577\n369#1:578,2\n370#1:580\n370#1:581,2\n371#1:583\n371#1:584,2\n372#1:586\n372#1:587,2\n373#1:589\n373#1:590,2\n374#1:592\n374#1:593,2\n382#1:595\n382#1:596,2\n384#1:598\n384#1:599,2\n*E\n"])
public class SearchModel(scope: CoroutineScope) {
   private final val scope: CoroutineScope

   public final var query: String
      public final get() {
         return (this.query$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.query$delegate.setValue(var1);
      }


   public final var filter: Int
      public final get() {
         return ((this.filter$delegate as State).getValue() as java.lang.Number).intValue();
      }

      public final set(<set-?>) {
         this.filter$delegate.setValue(var1);
      }


   public final var results: List<YTItem>?
      public final get() {
         return (this.results$delegate as State).getValue() as MutableList<YTItem>;
      }

      public final set(<set-?>) {
         this.results$delegate.setValue(var1);
      }


   public final var loading: Boolean
      public final get() {
         return (this.loading$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.loading$delegate.setValue(var1);
      }


   public final var failed: String?
      public final get() {
         return (this.failed$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.failed$delegate.setValue(var1);
      }


   public final var suggestions: List<String>
      public final get() {
         return (this.suggestions$delegate as State).getValue() as MutableList<java.lang.String>;
      }

      public final set(<set-?>) {
         this.suggestions$delegate.setValue(var1);
      }


   public final var showSuggestions: Boolean
      public final get() {
         return (this.showSuggestions$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.showSuggestions$delegate.setValue(var1);
      }


   private final var suggestJob: Job?
   private final var runJob: Job?
   private final var token: Int

   public final var continuation: String?
      public final get() {
         return (this.continuation$delegate as State).getValue() as java.lang.String;
      }

      public final set(<set-?>) {
         this.continuation$delegate.setValue(var1);
      }


   public final var loadingMore: Boolean
      public final get() {
         return (this.loadingMore$delegate as State).getValue() as java.lang.Boolean;
      }

      public final set(<set-?>) {
         this.loadingMore$delegate.setValue(var1);
      }


   init {
      this.scope = scope;
      this.query$delegate = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
      this.filter$delegate = SnapshotStateKt.mutableStateOf$default(
         ExtraRules.INSTANCE.searchFilter(Store.INSTANCE.getSettings().getSearchStart()), null, 2, null
      );
      this.results$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
      this.loading$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
      this.failed$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
      this.suggestions$delegate = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
      this.showSuggestions$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
      this.continuation$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
      this.loadingMore$delegate = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
   }

   public fun onQueryChange(text: String) {
      this.setQuery(text);
      this.setShowSuggestions(true);
      if (this.suggestJob != null) {
         Job.cancel$default(this.suggestJob, null, 1, null);
      }

      if (StringsKt.isBlank(text)) {
         this.setSuggestions(CollectionsKt.emptyList());
      } else {
         this.suggestJob = BuildersKt.launch$default(
            this.scope, null, null, (new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, text, null) {
               Object L$0;
               int label;

               {
                  super(2, `$completionx`);
                  this.this$0 = `$receiver`;
                  this.$text = `$text`;
               }

               public final Object invokeSuspend(Object $result) {
                  var var3: SearchModel;
                  var var10000: YouTube;
                  label41: {
                     var var4: Any;
                     label40: {
                        var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure(`$result`);
                              val var10001: Continuation = this as Continuation;
                              this.label = 1;
                              if (DelayKt.delay(200L, var10001) === var4) {
                                 return var4;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure(`$result`);
                              break;
                           case 2:
                              ResultKt.throwOnFailure(`$result`);
                              break label40;
                           case 3:
                              var3 = this.L$0 as SearchModel;
                              ResultKt.throwOnFailure(`$result`);
                              var10000 = (YouTube)(`$result` as Result).unbox-impl();
                              break label41;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var10000 = Backend.INSTANCE;
                        val var7: Continuation = this as Continuation;
                        this.label = 2;
                        if (((Backend)var10000).await(var7) === var4) {
                           return var4;
                        }
                     }

                     var3 = this.this$0;
                     var10000 = YouTube.INSTANCE;
                     val var8: java.lang.String = this.$text;
                     val var10002: Continuation = this as Continuation;
                     this.L$0 = this.this$0;
                     this.label = 3;
                     var10000 = (YouTube)var10000.searchSuggestions-gIAlu-s(var8, var10002);
                     if (var10000 === var4) {
                        return var4;
                     }
                  }

                  val var9: SearchSuggestions = (if (Result.isFailure-impl(var10000)) null else var10000) as SearchSuggestions;
                  var var10: java.util.List = if (var9 != null) var9.getQueries() else null;
                  if (var10 == null) {
                     var10 = CollectionsKt.emptyList();
                  }

                  var3.setSuggestions(CollectionsKt.take(var10, 7));
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (new <anonymous constructor>(this.this$0, this.$text, `$completion`)) as Continuation<Unit>;
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return (this.create(p1, p2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
               }
            }) as Function2, 3, null
         );
      }
   }

   public fun run() {
      val q: java.lang.String = StringsKt.trim(this.getQuery()).toString();
      if (q.length() != 0) {
         this.setShowSuggestions(false);
         if (this.suggestJob != null) {
            Job.cancel$default(this.suggestJob, null, 1, null);
         }

         if (this.runJob != null) {
            Job.cancel$default(this.runJob, null, 1, null);
         }

         this.token++;
         val mine: Int = this.token;
         this.setLoading(true);
         this.setLoadingMore(false);
         this.setFailed(null);
         this.setContinuation(null);
         if (Store.INSTANCE.getSettings().getSaveSearches()) {
            Store.INSTANCE.rememberSearch(q);
         }

         val shownFilter: Int = this.getFilter();
         val cacheKey: java.lang.String = SearchCache.INSTANCE.key(q, shownFilter);
         val var5: SearchHit = SearchCache.INSTANCE.getResults().get(cacheKey);
         if (var5 != null) {
            this.setResults(this.shown(var5.getItems()));
            this.setContinuation(var5.getContinuation());
            this.setLoading(false);
         } else {
            this.runJob = BuildersKt.launch$default(
               this.scope,
               null,
               null,
               (
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(mine, this, q, shownFilter, cacheKey, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.stats.Statement.getVarDefinitions()" because "stat" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1468)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:1679)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1496)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1545)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.remapClashingNames(VarDefinitionHelper.java:1458)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.rerunClashing(VarProcessor.java:99)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.invokeProcessors(ClassWriter.java:118)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeClass(ClassWriter.java:352)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.NewExprent.toJava(NewExprent.java:407)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:761)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:727)
      
               ) as Function2,
               3,
               null
            );
         }
      }
   }

   private fun shown(items: List<YTItem>): List<YTItem> {
      return ExtraRules.INSTANCE.withoutExplicit(items, Store.INSTANCE.getSettings().getHideExplicit());
   }

   public fun loadMore() {
      val var10000: java.lang.String = this.getContinuation();
      if (var10000 != null) {
         if (!this.getLoadingMore()) {
            this.setLoadingMore(true);
            val mine: Int = this.token;
            BuildersKt.launch$default(
               this.scope,
               null,
               null,
               (
                  new Function2<CoroutineScope, Continuation<? super Unit>, Object>(mine, this, var10000, null)// $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.stats.Statement.getVarDefinitions()" because "stat" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1468)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingExprent(VarDefinitionHelper.java:1679)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1496)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.iterateClashingNames(VarDefinitionHelper.java:1545)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarDefinitionHelper.remapClashingNames(VarDefinitionHelper.java:1458)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.rerunClashing(VarProcessor.java:99)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.invokeProcessors(ClassWriter.java:118)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeClass(ClassWriter.java:352)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.NewExprent.toJava(NewExprent.java:407)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:761)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:727)
      
               ) as Function2,
               3,
               null
            );
         }
      }
   }

   public companion object {
      public final val filters: List<Pair<String, SearchFilter>>
   }
}
