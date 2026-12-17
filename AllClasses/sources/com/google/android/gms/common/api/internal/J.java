package com.google.android.gms.common.api.internal;

import c5.p0;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final C0842b f10200a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.c f10201b;

    public /* synthetic */ J(C0842b r12, com.google.android.gms.common.c r22) {
        this.f10200a = r12;
        this.f10201b = r22;
    }

    public final boolean equals(Object r42) {
        if (r42 != null) goto L5;
    L12:
        return false;
    L5:
        if ((r42 instanceof J) == false) goto L12;
        J r43 = (J) r42;
        if (com.google.android.gms.common.internal.I.j(this.f10200a, r43.f10200a) == false) goto L12;
        if (com.google.android.gms.common.internal.I.j(this.f10201b, r43.f10201b) == false) goto L12;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10200a, this.f10201b});
    }

    public final String toString() {
        p0 r02 = new p0(this);
        r02.b(this.f10200a, "key");
        r02.b(this.f10201b, "feature");
        return r02.toString();
    }
}
