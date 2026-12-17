package G;

import A.AbstractC0028w;
import e0.InterfaceC1006q;
import p5.C1554t;

/* loaded from: classes.dex */
public final class O implements B0.r {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f2367a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2368b;

    /* renamed from: c, reason: collision with root package name */
    public final S0.J f2369c;

    /* renamed from: d, reason: collision with root package name */
    public final B5.a f2370d;

    public O(w0 r12, int r22, S0.J r32, B5.a r42) {
        this.f2367a = r12;
        this.f2368b = r22;
        this.f2369c = r32;
        this.f2370d = r42;
    }

    @Override // B0.r
    public final /* synthetic */ int a(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.j(this, r12, r22, r32);
    }

    @Override // e0.InterfaceC1006q
    public final boolean b(B5.c r12) {
        return ((Boolean) r12.invoke(this)).booleanValue();
    }

    @Override // B0.r
    public final /* synthetic */ int d(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.g(this, r12, r22, r32);
    }

    @Override // e0.InterfaceC1006q
    public final /* synthetic */ InterfaceC1006q e(InterfaceC1006q r12) {
        return S0.r.d(this, r12);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof O) == true) goto L8;
        return false;
    L8:
        O r53 = (O) r52;
        w0 r12 = r53.f2367a;
        if (kotlin.jvm.internal.l.c(this.f2367a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f2368b == r53.f2368b) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f2369c, r53.f2369c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f2370d, r53.f2370d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Override // B0.r
    public final /* synthetic */ int f(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.d(this, r12, r22, r32);
    }

    @Override // B0.r
    public final B0.G g(B0.H r10, B0.E r11, long r12) {
        if (r11.T(Y0.a.g(r12)) >= Y0.a.h(r12)) goto L5;
        long r02 = r12;
    L6:
        B0.O r52 = r11.a(r02);
        int r112 = Math.min(r52.f423a, Y0.a.h(r12));
        int r122 = r52.f424b;
        A.m0 r13 = new A.m0(r10, this, r52, r112, 1);
        return r10.i(r112, r122, C1554t.f14915a, r13);
    L5:
        r02 = Y0.a.a(r12, 0, com.google.android.gms.common.api.f.API_PRIORITY_OTHER, 0, 0, 13);
        goto L6
    }

    @Override // B0.r
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.a(this, r12, r22, r32);
    }

    public final int hashCode() {
        int r02 = ((this.f2367a.hashCode() * 31) + this.f2368b) * 31;
        int r12 = (this.f2369c.hashCode() + r02) * 31;
        return this.f2370d.hashCode() + r12;
    }

    @Override // e0.InterfaceC1006q
    public final Object i(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f2367a + ", cursorOffset=" + this.f2368b + ", transformedText=" + this.f2369c + ", textLayoutResultProvider=" + this.f2370d + ')';
    }
}
