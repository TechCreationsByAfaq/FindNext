package com.google.android.gms.common.api.internal;

/* renamed from: com.google.android.gms.common.api.internal.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0855o {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10290a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10291b;

    public C0855o(Object r12, String r22) {
        this.f10290a = r12;
        this.f10291b = r22;
    }

    public final String a() {
        return this.f10291b + "@" + System.identityHashCode(this.f10290a);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0855o) == true) goto L8;
        return false;
    L8:
        C0855o r53 = (C0855o) r52;
        Object r12 = r53.f10290a;
        if (this.f10290a == r12) goto L11;
    L13:
        return false;
    L11:
        if (this.f10291b.equals(r53.f10291b) == false) goto L13;
        return true;
    }

    public final int hashCode() {
        int r02 = System.identityHashCode(this.f10290a) * 31;
        return this.f10291b.hashCode() + r02;
    }
}
