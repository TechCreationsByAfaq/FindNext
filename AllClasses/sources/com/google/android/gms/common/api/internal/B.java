package com.google.android.gms.common.api.internal;

/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.common.c[] f10174a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10175b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10176c;

    public B(com.google.android.gms.common.c[] r22, boolean r32, int r42) {
        this.f10174a = r22;
        boolean r02 = false;
        if (r22 == null) goto L6;
        if (r32 == false) goto L6;
        r02 = true;
    L6:
        this.f10175b = r02;
        this.f10176c = r42;
    }

    public static A a() {
        A r02 = new A();
        r02.f10171b = true;
        r02.f10173d = 0;
        return r02;
    }
}
