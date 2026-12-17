package a2;

import A.AbstractC0028w;

/* renamed from: a2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0598l {

    /* renamed from: a, reason: collision with root package name */
    public final String f8398a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8399b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8400c;

    public C0598l(String r22, String r32, String r42) {
        kotlin.jvm.internal.l.g(r32, "name");
        kotlin.jvm.internal.l.g(r42, "role");
        this.f8398a = r22;
        this.f8399b = r32;
        this.f8400c = r42;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0598l) == true) goto L8;
        return false;
    L8:
        C0598l r53 = (C0598l) r52;
        String r12 = r53.f8398a;
        if (kotlin.jvm.internal.l.c(this.f8398a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f8399b, r53.f8399b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f8400c, r53.f8400c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = AbstractC0028w.m(this.f8398a.hashCode() * 31, 31, this.f8399b);
        return this.f8400c.hashCode() + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("CircleMember(uid=");
        r02.append(this.f8398a);
        r02.append(", name=");
        r02.append(this.f8399b);
        r02.append(", role=");
        return S0.r.u(r02, this.f8400c, ")");
    }
}
