package com.mapbox.common;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxOptions {
    public static final MapboxOptions INSTANCE = null;

    static {
        INSTANCE = new MapboxOptions();
    }

    private MapboxOptions() {
    }

    public static final String getAccessToken() {
        String r02 = MapboxOptionsImpl.getAccessToken();
        l.f(r02, "getAccessToken()");
        return r02;
    }

    public static /* synthetic */ void getAccessToken$annotations() {
    }

    public static final void setAccessToken(String r12) {
        l.g(r12, "value");
        MapboxOptionsImpl.setAccessToken(r12);
    }
}
