package com.google.android.gms.common.api.internal;

/* renamed from: com.google.android.gms.common.api.internal.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0860u {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC0862w f10300a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0862w f10301b;

    /* renamed from: c, reason: collision with root package name */
    public C0857q f10302c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10303d;

    /* renamed from: e, reason: collision with root package name */
    public int f10304e;

    public final C0861v a() {
        boolean r12 = false;
        if (this.f10300a == null) goto L5;
        boolean r02 = true;
    L6:
        com.google.android.gms.common.internal.I.a("Must set register function", r02);
        if (this.f10301b == null) goto L9;
        boolean r03 = true;
    L10:
        com.google.android.gms.common.internal.I.a("Must set unregister function", r03);
        if (this.f10302c == null) goto L13;
        r12 = true;
    L13:
        com.google.android.gms.common.internal.I.a("Must set holder", r12);
        C0855o r04 = this.f10302c.f10296c;
        com.google.android.gms.common.internal.I.h(r04, "Key must not be null");
        return new C0861v(new W(this, this.f10302c, this.f10303d, this.f10304e), new X(this, r04));
    L9:
        r03 = false;
        goto L10
    L5:
        r02 = false;
        goto L6
    }
}
