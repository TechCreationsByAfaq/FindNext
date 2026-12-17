package A;

import p5.C1554t;

/* loaded from: classes.dex */
public final class S implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0009d f66a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0012f f67b;

    /* renamed from: c, reason: collision with root package name */
    public final float f68c;

    /* renamed from: d, reason: collision with root package name */
    public final C0031z f69d;

    /* renamed from: e, reason: collision with root package name */
    public final float f70e;

    /* renamed from: f, reason: collision with root package name */
    public final O f71f;
    public final kotlin.jvm.internal.m g;

    /* renamed from: h, reason: collision with root package name */
    public final kotlin.jvm.internal.m f72h;

    /* renamed from: i, reason: collision with root package name */
    public final kotlin.jvm.internal.m f73i;

    public S(InterfaceC0009d r12, InterfaceC0012f r22, float r32, C0031z r42, float r52, O r6) {
        this.f66a = r12;
        this.f67b = r22;
        this.f68c = r32;
        this.f69d = r42;
        this.f70e = r52;
        this.f71f = r6;
        this.g = Q.f62b;
        this.f72h = Q.f63c;
        this.f73i = Q.f64d;
    }

    @Override // A.j0
    public final B0.G a(B0.O[] r12, B0.H r13, int[] r14, int r15, int r16, int[] r17, int r18, int r19, int r20) {
        P r10 = new P(r17, r18, r19, r20, r12, this, r16, r13, r14);
        return r13.i(r15, r16, C1554t.f14915a, r10);
    }

    @Override // A.j0
    public final int b(B0.O r12) {
        return r12.Y();
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof S) == true) goto L8;
        return false;
    L8:
        S r53 = (S) r52;
        r53.getClass();
        if (this.f66a.equals(r53.f66a) == true) goto L12;
        return false;
    L12:
        if (this.f67b.equals(r53.f67b) == true) goto L15;
        return false;
    L15:
        if (Y0.e.a(this.f68c, r53.f68c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f69d, r53.f69d) == true) goto L21;
        return false;
    L21:
        if (Y0.e.a(this.f70e, r53.f70e) == true) goto L24;
        return false;
    L24:
        if (kotlin.jvm.internal.l.c(this.f71f, r53.f71f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Override // A.j0
    public final int f(B0.O r12) {
        return r12.X();
    }

    @Override // A.j0
    public final long g(int r12, int r22, int r32, boolean r42) {
        return l0.a(r12, r22, r32, r42);
    }

    @Override // A.j0
    public final void h(int r7, B0.H r8, int[] r9, int[] r10) {
        Y0.k r42 = r8.getLayoutDirection();
        this.f66a.b(r8, r7, r9, r42, r10);
    }

    public final int hashCode() {
        int r02 = (this.f66a.hashCode() + 38161) * 31;
        int r22 = (this.f67b.hashCode() + r02) * 31;
        int r03 = f5.f.o(this.f68c, r22, 31);
        int r23 = (this.f69d.hashCode() + r03) * 31;
        int r04 = (((((Float.floatToIntBits(this.f70e) + r23) * 31) + com.google.android.gms.common.api.f.API_PRIORITY_OTHER) * 31) + com.google.android.gms.common.api.f.API_PRIORITY_OTHER) * 31;
        return this.f71f.hashCode() + r04;
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f66a + ", verticalArrangement=" + this.f67b + ", mainAxisSpacing=" + Y0.e.b(this.f68c) + ", crossAxisAlignment=" + this.f69d + ", crossAxisArrangementSpacing=" + Y0.e.b(this.f70e) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f71f + ')';
    }
}
