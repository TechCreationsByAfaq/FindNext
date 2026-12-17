package com.google.protobuf;

import java.util.Collections;

/* renamed from: com.google.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0930u {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0930u f10882a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0930u f10883b = null;

    static {
        C0930u r02 = new C0930u();
        Collections.emptyMap();
        f10883b = r02;
    }

    public static C0930u a() {
        C0930u r02 = f10882a;
        if (r02 == null) goto L5;
    L25:
        return r02;
    L5:
        monitor-enter(C0930u.class);
        r02 = f10882a;     // Catch: Throwable -> L19
        if (r02 != null) goto L21;
        Class r22 = AbstractC0928t.f10878a;     // Catch: Throwable -> L19
        C0930u r32 = null;
        if (r22 != null) goto L29;
    L15:
        if (r32 != null) goto L18;
        r32 = f10883b;     // Catch: Throwable -> L19
    L18:
        f10882a = r32;     // Catch: Throwable -> L19
        r02 = r32;
        goto L21
    L29:
        r32 = (C0930u) r22.getDeclaredMethod("getEmptyRegistry", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L26 Throwable -> L19
    L21:
        monitor-exit(C0930u.class);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }
}
