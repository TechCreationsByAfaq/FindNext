package com.mapbox.common;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxMapsAndroidLogger {
    public static final MapboxMapsAndroidLogger INSTANCE = null;
    public static final String SDK_IDENTIFIER = "maps-android";

    static {
        INSTANCE = new MapboxMapsAndroidLogger();
    }

    private MapboxMapsAndroidLogger() {
    }

    public final void internalLogD$sdk_base_release(String r32, String r42) {
        l.g(r32, "tag");
        l.g(r42, "message");
        Log.debug(r42, "maps-android\\".concat(r32));     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        android.util.Log.d("maps-android\\".concat(r32), r42);
    }

    public final void internalLogE$sdk_base_release(String r32, String r42) {
        l.g(r32, "tag");
        l.g(r42, "message");
        Log.error(r42, "maps-android\\".concat(r32));     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        android.util.Log.e("maps-android\\".concat(r32), r42);
    }

    public final void internalLogI$sdk_base_release(String r32, String r42) {
        l.g(r32, "tag");
        l.g(r42, "message");
        Log.info(r42, "maps-android\\".concat(r32));     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        android.util.Log.i("maps-android\\".concat(r32), r42);
    }

    public final void internalLogW$sdk_base_release(String r32, String r42) {
        l.g(r32, "tag");
        l.g(r42, "message");
        Log.warning(r42, "maps-android\\".concat(r32));     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        android.util.Log.w("maps-android\\".concat(r32), r42);
    }
}
