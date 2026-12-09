package com.auralys.desktop.sync

import androidx.compose.runtime.internal.StabilityInferred
import java.io.IOException

@StabilityInferred(parameters = 0)
public class SyncAuthException(message: String) : IOException(message)
