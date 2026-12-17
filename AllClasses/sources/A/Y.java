package A;

import S.C0464d;
import S.C0467e0;
import a.AbstractC0552a;
import e0.InterfaceC1004o;
import e0.InterfaceC1006q;
import p5.C1554t;

/* loaded from: classes.dex */
public final class Y implements B0.r, C0.e, InterfaceC1004o {

    /* renamed from: a, reason: collision with root package name */
    public final v0 f88a;

    /* renamed from: b, reason: collision with root package name */
    public final C0467e0 f89b;

    /* renamed from: c, reason: collision with root package name */
    public final C0467e0 f90c;

    public Y(v0 r32) {
        this.f88a = r32;
        S.Q r02 = S.Q.f6396f;
        this.f89b = C0464d.M(r32, r02);
        this.f90c = C0464d.M(r32, r02);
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

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof Y) == true) goto L10;
        return false;
    L10:
        return kotlin.jvm.internal.l.c(((Y) r22).f88a, this.f88a);
    }

    @Override // B0.r
    public final /* synthetic */ int f(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.d(this, r12, r22, r32);
    }

    @Override // B0.r
    public final B0.G g(B0.H r7, B0.E r8, long r9) {
        C0467e0 r02 = this.f89b;
        int r12 = ((v0) r02.getValue()).b(r7, r7.getLayoutDirection());
        int r22 = ((v0) r02.getValue()).a(r7);
        int r32 = ((v0) r02.getValue()).c(r7, r7.getLayoutDirection());
        int r33 = r32 + r12;
        int r03 = ((v0) r02.getValue()).d(r7) + r22;
        B0.O r82 = r8.a(AbstractC0552a.O(-r33, r9, -r03));
        int r34 = AbstractC0552a.C(r82.f423a + r33, r9);
        int r92 = AbstractC0552a.B(r82.f424b + r03, r9);
        X r10 = new X(r82, r12, r22, 0);
        return r7.i(r34, r92, C1554t.f14915a, r10);
    }

    @Override // C0.e
    public final C0.g getKey() {
        return B0.f6a;
    }

    @Override // C0.e
    public final Object getValue() {
        return (v0) this.f90c.getValue();
    }

    @Override // B0.r
    public final /* synthetic */ int h(D0.Q r12, B0.E r22, int r32) {
        return AbstractC0028w.a(this, r12, r22, r32);
    }

    public final int hashCode() {
        return this.f88a.hashCode();
    }

    @Override // e0.InterfaceC1006q
    public final Object i(Object r12, B5.e r22) {
        return r22.invoke(r12, this);
    }

    public final void j(C0.f r42) {
        v0 r43 = (v0) r42.I(B0.f6a);
        v0 r12 = this.f88a;
        A r02 = new A(r12, r43);
        this.f89b.setValue(r02);
        r0 r03 = new r0(r43, r12);
        this.f90c.setValue(r03);
    }
}
