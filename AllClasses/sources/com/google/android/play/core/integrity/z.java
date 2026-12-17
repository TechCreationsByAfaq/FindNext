package com.google.android.play.core.integrity;

import android.content.Context;

/* loaded from: classes.dex */
final class z {

    /* renamed from: a, reason: collision with root package name */
    private static s f10651a;

    public static synchronized s a(Context r32) {
        monitor-enter(z.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (f10651a != null) goto L12;
        q r12 = new q(null);     // Catch: Throwable -> L10
        Context r22 = r32.getApplicationContext();     // Catch: Throwable -> L10
        if (r22 == null) goto L9;
        r32 = r22;
    L9:
        r12.a(r32);     // Catch: Throwable -> L10
        f10651a = r12.b();     // Catch: Throwable -> L10
    L12:
        s r33 = f10651a;     // Catch: Throwable -> L10
        monitor-exit(z.class);
        return r33;
    }
}
