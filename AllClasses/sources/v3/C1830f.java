package v3;

import y3.C1972k;

/* renamed from: v3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1830f {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC1829e f16190a;

    /* renamed from: b, reason: collision with root package name */
    public final C1972k f16191b;

    public C1830f(EnumC1829e r12, C1972k r22) {
        this.f16190a = r12;
        this.f16191b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C1830f) == true) goto L5;
        return false;
    L5:
        C1830f r43 = (C1830f) r42;
        EnumC1829e r02 = r43.f16190a;
        if (this.f16190a.equals(r02) == true) goto L8;
        return false;
    L8:
        if (this.f16191b.equals(r43.f16191b) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        int r02 = (this.f16190a.hashCode() + 1891) * 31;
        C1972k r12 = this.f16191b;
        int r22 = (r12.f17077a.f17072a.hashCode() + r02) * 31;
        return r12.f17081e.hashCode() + r22;
    }

    public final String toString() {
        return "DocumentViewChange(" + this.f16191b + "," + this.f16190a + ")";
    }
}
