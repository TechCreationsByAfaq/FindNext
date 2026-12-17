package com.mapbox.common.module.okhttp;

import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.l;
import okhttp3.Headers;
import okhttp3.Response;

/* loaded from: classes.dex */
public final class HttpCallbackKt {
    public static final /* synthetic */ HashMap access$generateOutputHeaders(Response r02) {
        return generateOutputHeaders(r02);
    }

    private static final HashMap<String, String> generateOutputHeaders(Response r52) {
        HashMap<String, String> r02 = new HashMap();
        Headers r53 = r52.f14346f;
        int r12 = r53.size();
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L5;
        String r32 = r53.e(r22).toLowerCase(Locale.ROOT);
        l.f(r32, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        r02.put(r32, r53.l(r22));
        r22 = r22 + 1;
        goto L3
    L5:
        return r02;
    }
}
