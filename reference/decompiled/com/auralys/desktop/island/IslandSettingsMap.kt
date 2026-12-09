package com.auralys.desktop.island

import androidx.compose.runtime.internal.StabilityInferred
import com.auralys.desktop.Appearances
import com.auralys.desktop.Settings
import com.auralys.desktop.SystemTheme
import kotlin.jvm.internal.SourceDebugExtension

@StabilityInferred(parameters = 1)
@SourceDebugExtension(["SMAP\nIslandHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IslandHost.kt\ncom/auralys/desktop/island/IslandSettingsMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"])
public object IslandSettingsMap {
   public fun configOf(s: Settings): IslandConfig {
      val var10000: Boolean = s.getIsland() == 1 || s.getIsland() != 0 && s.getPerf() < 2;
      val var10001: IslandStyle = IslandStyle.Companion.parse(s.getIslandStyle());
      val var10002: Boolean = s.getIslandOpen() != 1;
      val var10003: Boolean = s.getIslandFloat();
      val var10004: Int = RangesKt.coerceIn(s.getIslandSize(), 0, 2);
      val var10005: Boolean = s.getIslandScreen() == 1;
      val var10006: Boolean = s.getIslandHideApp();
      val var10007: Boolean = s.getIslandHideFull();
      val var10008: IslandThemeMode = IslandThemeMode.Companion.parse(s.getIslandTheme());
      var var10009: Boolean;
      switch (IslandSettingsMap.WhenMappings.$EnumSwitchMapping$0[Appearances.INSTANCE.parse(s.getAppearance()).ordinal()]) {
         case 1:
            var10009 = true;
            break;
         case 2:
            var10009 = false;
            break;
         case 3:
            val var3: IslandSettingsMap = this;

            var `$this$configOf_u24lambda_u240`: IslandSettingsMap;
            try {
               `$this$configOf_u24lambda_u240` = var3;
               `$this$configOf_u24lambda_u240` = (IslandSettingsMap)Result.constructor-impl(SystemTheme.INSTANCE.getDark());
            } catch (var58: java.lang.Throwable) {
               `$this$configOf_u24lambda_u240` = (IslandSettingsMap)Result.constructor-impl(ResultKt.createFailure(var58));
            }

            var10009 = (if (Result.isFailure-impl(`$this$configOf_u24lambda_u240`)) true else `$this$configOf_u24lambda_u240`) as java.lang.Boolean;
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      val var10010: Boolean = s.getAnimations();
      val var10011: IslandCoverShape = IslandCoverShape.Companion.parse(s.getIslandCover());
      val var10012: Int = RangesKt.coerceIn(s.getIslandSpin(), 0, 2);
      val var2: Int = s.getIslandSizePct();
      return new IslandConfig(
         var10000,
         var10001,
         var10002,
         var10003,
         var10004,
         var10005,
         var10006,
         var10007,
         var10008,
         var10009,
         var10010,
         var10011,
         var10012,
         if (70 <= var2 && var2 < 141) s.getIslandSizePct() else 0,
         RangesKt.coerceIn(s.getIslandTop(), 0, 40),
         RangesKt.coerceIn(s.getIslandFlare(), 0, 2),
         RangesKt.coerceIn(s.getIslandOpacity(), 80, 100),
         RangesKt.coerceIn((long)s.getIslandOpenMs(), 40L, 1000L),
         RangesKt.coerceIn((long)s.getIslandCloseMs(), 100L, 3000L),
         RangesKt.coerceIn(s.getIslandPauseHide(), 0, 600),
         s.getIslandShowCover(),
         s.getIslandShowArtist(),
         s.getIslandShowProgress(),
         s.getIslandShowLyric(),
         s.getIslandShowHeart(),
         s.getIslandShowBars(),
         s.getIslandShowDots(),
         IslandBarsStyle.Companion.parse(s.getIslandBars()),
         IslandProgressStyle.Companion.parse(s.getIslandProgress()),
         IslandAccent.Companion.parse(s.getIslandAccent()),
         RangesKt.coerceIn(s.getIslandAnim(), 0, 3),
         s.getIslandToastSong(),
         s.getIslandToastVolume(),
         s.getIslandToastSync(),
         s.getIslandToastDownload(),
         s.getIslandToastSleep(),
         RangesKt.coerceIn(s.getIslandClickLeft(), 0, 2),
         RangesKt.coerceIn(s.getIslandClickMid(), 0, 2),
         RangesKt.coerceIn(s.getIslandWheel(), 0, 2),
         s.getIslandOnlyPlaying()
      );
   }
}
