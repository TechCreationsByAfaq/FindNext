package com.mapbox.common.module.cronet;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class CronetTimeoutKt {
    private static final long SECOND_AS_MILLISECONDS = 1000;

    public static final /* synthetic */ long access$nowMilliseconds() {
        return nowMilliseconds();
    }

    private static final long nowMilliseconds() {
        return SystemClock.elapsedRealtime();
    }
}
