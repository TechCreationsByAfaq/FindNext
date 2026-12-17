package n0;

import Y0.k;
import k0.C1246f;
import kotlin.jvm.internal.l;
import l0.r;

/* renamed from: n0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1386a {

    /* renamed from: a, reason: collision with root package name */
    public Y0.b f13593a;

    /* renamed from: b, reason: collision with root package name */
    public k f13594b;

    /* renamed from: c, reason: collision with root package name */
    public r f13595c;

    /* renamed from: d, reason: collision with root package name */
    public long f13596d;

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1386a) == true) goto L8;
        return false;
    L8:
        C1386a r82 = (C1386a) r8;
        if (l.c(this.f13593a, r82.f13593a) == true) goto L12;
        return false;
    L12:
        if (this.f13594b == r82.f13594b) goto L15;
        return false;
    L15:
        if (l.c(this.f13595c, r82.f13595c) == true) goto L18;
        return false;
    L18:
        if (C1246f.a(this.f13596d, r82.f13596d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f13593a.hashCode() * 31;
        int r12 = (this.f13594b.hashCode() + r02) * 31;
        int r03 = (this.f13595c.hashCode() + r12) * 31;
        long r13 = this.f13596d;
        return ((int) (r13 ^ (r13 >>> 32))) + r03;
    }

    public final String toString() {
        return "DrawParams(density=" + this.f13593a + ", layoutDirection=" + this.f13594b + ", canvas=" + this.f13595c + ", size=" + C1246f.f(this.f13596d) + ')';
    }
}
