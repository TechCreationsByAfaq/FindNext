package u;

import c4.C0804a;

/* renamed from: u.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1747F implements InterfaceC1759l {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1771y f15607a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15608b;

    public C1747F(InterfaceC1771y r12, long r22) {
        this.f15607a = r12;
        this.f15608b = r22;
    }

    @Override // u.InterfaceC1759l
    public final o0 a(m0 r42) {
        return new C0804a(this.f15607a.a(r42), this.f15608b);
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1747F) == false) goto L10;
        C1747F r72 = (C1747F) r7;
        if (r72.f15607a.equals(this.f15607a) == false) goto L11;
        long r22 = this.f15608b;
        if (r72.f15608b != r22) goto L12;
        return true;
    L12:
        return false;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f15607a.hashCode() * 31;
        int r12 = (AbstractC1756i.e(1) + r02) * 31;
        long r22 = this.f15608b;
        return r12 + ((int) (r22 ^ (r22 >>> 32)));
    }
}
