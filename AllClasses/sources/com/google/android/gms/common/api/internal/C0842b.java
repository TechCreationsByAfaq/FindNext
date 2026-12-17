package com.google.android.gms.common.api.internal;

import java.util.Arrays;

/* renamed from: com.google.android.gms.common.api.internal.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0842b {

    /* renamed from: a, reason: collision with root package name */
    public final int f10234a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.i f10235b;

    /* renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.common.api.e f10236c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10237d;

    public C0842b(com.google.android.gms.common.api.i r32, com.google.android.gms.common.api.e r42, String r52) {
        this.f10235b = r32;
        this.f10236c = r42;
        this.f10237d = r52;
        this.f10234a = Arrays.hashCode(new Object[]{r32, r42, r52});
    }

    public final boolean equals(Object r52) {
        if (r52 != null) goto L6;
        return false;
    L6:
        if (r52 != this) goto L9;
        return true;
    L9:
        if ((r52 instanceof C0842b) == true) goto L11;
        return false;
    L11:
        C0842b r53 = (C0842b) r52;
        if (com.google.android.gms.common.internal.I.j(this.f10235b, r53.f10235b) == true) goto L14;
    L18:
        return false;
    L14:
        if (com.google.android.gms.common.internal.I.j(this.f10236c, r53.f10236c) == false) goto L18;
        if (com.google.android.gms.common.internal.I.j(this.f10237d, r53.f10237d) == false) goto L18;
        return true;
    }

    public final int hashCode() {
        return this.f10234a;
    }
}
