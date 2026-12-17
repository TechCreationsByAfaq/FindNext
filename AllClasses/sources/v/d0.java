package v;

import B.C0045n;
import D0.AbstractC0124f;
import D0.InterfaceC0133o;
import D0.InterfaceC0134p;
import S.C0464d;
import S.C0467e0;
import android.view.View;
import e0.AbstractC1005p;
import k0.C1243c;
import o5.C1514n;

/* loaded from: classes.dex */
public final class d0 extends AbstractC1005p implements InterfaceC0134p, InterfaceC0133o, D0.q0, D0.f0 {

    /* renamed from: A, reason: collision with root package name */
    public long f15982A;

    /* renamed from: B, reason: collision with root package name */
    public Y0.j f15983B;

    /* renamed from: C, reason: collision with root package name */
    public N5.c f15984C;

    /* renamed from: s, reason: collision with root package name */
    public C0045n f15985s;

    /* renamed from: t, reason: collision with root package name */
    public K.U f15986t;

    /* renamed from: u, reason: collision with root package name */
    public o0 f15987u;

    /* renamed from: v, reason: collision with root package name */
    public View f15988v;

    /* renamed from: w, reason: collision with root package name */
    public Y0.b f15989w;

    /* renamed from: x, reason: collision with root package name */
    public n0 f15990x;

    /* renamed from: y, reason: collision with root package name */
    public final C0467e0 f15991y;

    /* renamed from: z, reason: collision with root package name */
    public S.C f15992z;

    public d0(C0045n r12, K.U r22, o0 r32) {
        this.f15985s = r12;
        this.f15986t = r22;
        this.f15987u = r32;
        this.f15991y = C0464d.M(null, S.Q.f6393c);
        this.f15982A = 9205357640488583168L;
    }

    @Override // D0.f0
    public final void A() {
        AbstractC0124f.s(this, new b0(this, 2));
    }

    @Override // D0.q0
    public final /* synthetic */ boolean T() {
        return false;
    }

    @Override // D0.q0
    public final /* synthetic */ boolean V() {
        return false;
    }

    @Override // D0.q0
    public final void X(K0.j r42) {
        r42.k(e0.f15996a, new b0(this, 1));
    }

    @Override // D0.InterfaceC0133o
    public final /* synthetic */ void a0() {
    }

    @Override // D0.InterfaceC0133o
    public final void c(D0.H r22) {
        r22.a();
        N5.c r23 = this.f15984C;
        if (r23 == null) goto L6;
        r23.g(C1514n.f14137a);
        return;
    }

    @Override // D0.InterfaceC0134p
    public final void g0(D0.d0 r22) {
        this.f15991y.setValue(r22);
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        A();
        this.f15984C = I2.b.b(0, 7, null);
        L5.F.x(i0(), null, new c0(this, null), 3);
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        n0 r02 = this.f15990x;
        if (r02 == null) goto L5;
        ((p0) r02).b();
    L5:
        this.f15990x = null;
    }

    public final long u0() {
        if (this.f15992z != null) goto L5;
        this.f15992z = C0464d.E(new b0(this, 0));
    L5:
        S.C r02 = this.f15992z;
        if (r02 != null) goto L10;
        return 9205357640488583168L;
    L10:
        return ((C1243c) r02.getValue()).f12873a;
    }

    public final void v0() {
        n0 r02 = this.f15990x;
        if (r02 == null) goto L5;
        ((p0) r02).b();
    L5:
        View r03 = this.f15988v;
        if (r03 != null) goto L8;
        r03 = AbstractC0124f.x(this);
    L8:
        this.f15988v = r03;
        Y0.b r12 = this.f15989w;
        if (r12 != null) goto L11;
        r12 = AbstractC0124f.v(this).f1079w;
    L11:
        this.f15989w = r12;
        this.f15990x = this.f15987u.b(r03, r12);
        x0();
    }

    public final void w0() {
        Y0.b r02 = this.f15989w;
        if (r02 != null) goto L5;
        r02 = AbstractC0124f.v(this).f1079w;
        this.f15989w = r02;
    L5:
        long r03 = ((C1243c) this.f15985s.invoke(r02)).f12873a;
        if (I2.b.I(r03) == true) goto L8;
    L17:
        this.f15982A = 9205357640488583168L;
        n0 r04 = this.f15990x;
        if (r04 == null) goto L21;
        ((p0) r04).b();
        return;
    L21:
        return;
    L8:
        if (I2.b.I(u0()) == false) goto L17;
        this.f15982A = C1243c.i(u0(), r03);
        if (this.f15990x != null) goto L12;
        v0();
    L12:
        n0 r05 = this.f15990x;
        if (r05 == null) goto L15;
        r05.a(this.f15982A, 9205357640488583168L);
    L15:
        x0();
    }

    public final void x0() {
        n0 r02 = this.f15990x;
        if (r02 != null) goto L5;
        return;
    L5:
        Y0.b r12 = this.f15989w;
        if (r12 != null) goto L8;
        return;
    L8:
        p0 r03 = (p0) r02;
        long r22 = r03.c();
        Y0.j r42 = this.f15983B;
        if ((r42 instanceof Y0.j) == true) goto L12;
    L13:
        this.f15986t.invoke(new Y0.g(r12.s(I2.b.V(r03.c()))));
        this.f15983B = new Y0.j(r03.c());
        return;
    L12:
        if (r22 != r42.f7359a) goto L13;
    }
}
