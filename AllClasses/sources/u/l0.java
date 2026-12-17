package u;

import Q2.C0457l;

/* loaded from: classes.dex */
public final class l0 implements InterfaceC1771y {

    /* renamed from: a, reason: collision with root package name */
    public final int f15786a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15787b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1772z f15788c;

    public l0(int r12, InterfaceC1772z r22, int r32) {
        if ((r32 & 4) == 0) goto L5;
        r22 = AbstractC1742A.f15597a;
    L5:
        this(r12, 0, r22);
    }

    @Override // u.InterfaceC1759l
    public final o0 a(m0 r42) {
        return new C0457l(this.f15786a, this.f15787b, this.f15788c);
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof l0) == false) goto L12;
        l0 r43 = (l0) r42;
        if (r43.f15786a == this.f15786a) goto L7;
        return false;
    L7:
        if (r43.f15787b == this.f15787b) goto L9;
        return false;
    L9:
        if (kotlin.jvm.internal.l.c(r43.f15788c, this.f15788c) == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f15786a * 31;
        return ((this.f15788c.hashCode() + r02) * 31) + this.f15787b;
    }

    @Override // u.InterfaceC1771y, u.InterfaceC1759l
    public final p0 a(m0 r42) {
        return new C0457l(this.f15786a, this.f15787b, this.f15788c);
    }

    public l0(int r12, int r22, InterfaceC1772z r32) {
        this.f15786a = r12;
        this.f15787b = r22;
        this.f15788c = r32;
    }
}
