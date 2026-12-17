package com.mapbox.common;

import android.content.Context;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxSDKCommon {
    public static final MapboxSDKCommon INSTANCE = null;
    private static Context appContext;

    static {
        INSTANCE = new MapboxSDKCommon();
    }

    private MapboxSDKCommon() {
    }

    public final Context getContext() {
        Context r02 = appContext;
        if (r02 == null) goto L5;
        return r02;
    L5:
        l.l("appContext");
        throw null;
    }

    public final MapboxSDKCommon invoke(Context r22) {
        l.g(r22, "context");
        Context r23 = r22.getApplicationContext();
        l.f(r23, "context.applicationContext");
        appContext = r23;
        return this;
    }
}
