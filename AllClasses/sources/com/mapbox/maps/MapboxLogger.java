package com.mapbox.maps;

import com.mapbox.common.MapboxMapsAndroidLogger;

/* loaded from: classes.dex */
public final class MapboxLogger {
    public static final void logD(String r12, String r22) {
        kotlin.jvm.internal.l.g(r12, "tag");
        kotlin.jvm.internal.l.g(r22, "message");
        MapboxMapsAndroidLogger.INSTANCE.internalLogD$sdk_base_release(r12, r22);
    }

    public static final void logE(String r12, String r22) {
        kotlin.jvm.internal.l.g(r12, "tag");
        kotlin.jvm.internal.l.g(r22, "message");
        MapboxMapsAndroidLogger.INSTANCE.internalLogE$sdk_base_release(r12, r22);
    }

    public static final void logI(String r12, String r22) {
        kotlin.jvm.internal.l.g(r12, "tag");
        kotlin.jvm.internal.l.g(r22, "message");
        MapboxMapsAndroidLogger.INSTANCE.internalLogI$sdk_base_release(r12, r22);
    }

    public static final void logW(String r12, String r22) {
        kotlin.jvm.internal.l.g(r12, "tag");
        kotlin.jvm.internal.l.g(r22, "message");
        MapboxMapsAndroidLogger.INSTANCE.internalLogW$sdk_base_release(r12, r22);
    }
}
