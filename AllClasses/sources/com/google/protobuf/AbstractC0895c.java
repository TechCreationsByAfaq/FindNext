package com.google.protobuf;

/* renamed from: com.google.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0895c {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f10790a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f10791b = false;

    static {
        Class<?> r12 = null;
        Class<?> r02 = Class.forName("libcore.io.Memory");     // Catch: Throwable -> L5
    L6:
        f10790a = r02;
        r12 = Class.forName("org.robolectric.Robolectric");     // Catch: Throwable -> L13
    L8:
        if (r12 == null) goto L10;
        boolean r03 = true;
    L11:
        f10791b = r03;
        return;
    L10:
        r03 = false;
    L5:
        r02 = null;
        goto L6
    }

    public static boolean a() {
        if (f10790a != null) goto L5;
    L7:
        return false;
    L5:
        if (f10791b == true) goto L7;
        return true;
    }
}
