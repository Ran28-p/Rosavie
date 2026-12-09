package com.auralys.desktop

import androidx.compose.runtime.CompositionLocalKt
import androidx.compose.runtime.ProvidableCompositionLocal

public final val LocalNav: ProvidableCompositionLocal<Nav> = CompositionLocalKt.staticCompositionLocalOf(NavKt::LocalNav$lambda$0)
public final val LocalPlayer: ProvidableCompositionLocal<PlayerController> = CompositionLocalKt.staticCompositionLocalOf(NavKt::LocalPlayer$lambda$0)

fun `LocalNav$lambda$0`(): Nav {
   throw new IllegalStateException("Nav not provided".toString());
}

fun `LocalPlayer$lambda$0`(): PlayerController {
   throw new IllegalStateException("Player not provided".toString());
}
