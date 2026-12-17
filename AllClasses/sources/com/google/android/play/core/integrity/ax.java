package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
final class ax {

    /* renamed from: a, reason: collision with root package name */
    private static aw f10568a;

    public static synchronized aw a(Context r32) {
        monitor-enter(ax.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (f10568a != null) goto L12;
        u r12 = new u(null);     // Catch: Throwable -> L10
        Context r22 = r32.getApplicationContext();     // Catch: Throwable -> L10
        if (r22 == null) goto L9;
        r32 = r22;
    L9:
        r12.a(r32);     // Catch: Throwable -> L10
        f10568a = r12.b();     // Catch: Throwable -> L10
    L12:
        aw r33 = f10568a;     // Catch: Throwable -> L10
        monitor-exit(ax.class);
        return r33;
    }
}
