package com.mapbox.common;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxCommonLogger {
    public static final MapboxCommonLogger INSTANCE = null;
    private static final String SDK_IDENTIFIER = "common";

    static {
        INSTANCE = new MapboxCommonLogger();
    }

    private MapboxCommonLogger() {
    }

    public final void logD$common_release(String r22, String r32) {
        l.g(r22, "tag");
        l.g(r32, "message");
        Log.debug(r32, "common\\".concat(r22));
    }

    public final void logE$common_release(String r22, String r32) {
        l.g(r22, "tag");
        l.g(r32, "message");
        Log.error(r32, "common\\".concat(r22));
    }

    public final void logI$common_release(String r22, String r32) {
        l.g(r22, "tag");
        l.g(r32, "message");
        Log.info(r32, "common\\".concat(r22));
    }

    public final void logW$common_release(String r22, String r32) {
        l.g(r22, "tag");
        l.g(r32, "message");
        Log.warning(r32, "common\\".concat(r22));
    }
}
