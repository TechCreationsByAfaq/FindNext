package v;

import C.C0110l;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.InterfaceC0134p;
import j0.InterfaceC1214c;

/* loaded from: classes.dex */
public final class M extends AbstractC0132n implements InterfaceC1214c, D0.q0, InterfaceC0134p, j0.o {

    /* renamed from: u, reason: collision with root package name */
    public j0.q f15933u;

    /* renamed from: v, reason: collision with root package name */
    public final K f15934v;

    /* renamed from: w, reason: collision with root package name */
    public final N f15935w;

    /* renamed from: x, reason: collision with root package name */
    public final O f15936x;

    public M(z.j r22) {
        K r02 = new K();
        r02.f15929s = r22;
        u0(r02);
        this.f15934v = r02;
        N r23 = new N();
        u0(r23);
        this.f15935w = r23;
        O r24 = new O();
        u0(r24);
        this.f15936x = r24;
        u0(new j0.r());
    }

    @Override // j0.InterfaceC1214c
    public final void E(j0.q r7) {
        if (kotlin.jvm.internal.l.c(this.f15933u, r7) == true) goto L47;
        boolean r02 = r7.a();
        B.w r12 = null;
        if (r02 == false) goto L8;
        L5.F.x(i0(), null, new L(this, null), 3);
    L8:
        if (this.f11180r == false) goto L10;
        AbstractC0124f.p(this);
    L10:
        K r22 = this.f15934v;
        z.j r32 = r22.f15929s;
        if (r32 == null) goto L20;
        if (r02 == false) goto L17;
        z.d r42 = r22.f15930t;
        if (r42 == null) goto L16;
        r22.u0(r32, new z.e(r42));
        r22.f15930t = null;
    L16:
        z.d r43 = new z.d();
        r22.u0(r32, r43);
        r22.f15930t = r43;
        goto L20
    L17:
        z.d r44 = r22.f15930t;
        if (r44 == null) goto L20;
        r22.u0(r32, new z.e(r44));
        r22.f15930t = null;
    L20:
        O r23 = this.f15936x;
        if (r02 == r23.f15940s) goto L35;
        if (r02 == true) goto L27;
        P r33 = r23.u0();
        if (r33 == null) goto L34;
        r33.u0(null);
    L34:
        r23.f15940s = r02;
        goto L35
    L27:
        D0.d0 r34 = r23.f15941t;
        if (r34 == null) goto L34;
        if (r34.D0().f11180r == false) goto L34;
        P r35 = r23.u0();
        if (r35 == null) goto L34;
        r35.u0(r23.f15941t);
    L35:
        N r24 = this.f15935w;
        if (r02 == false) goto L41;
        r24.getClass();
        kotlin.jvm.internal.x r36 = new kotlin.jvm.internal.x();
        AbstractC0124f.s(r24, new C0110l(23, r36, r24));
        B.w r37 = (B.w) r36.f12981a;
        if (r37 == null) goto L40;
        r37.a();
        r12 = r37;
    L40:
        r24.f15937s = r12;
    L45:
        r24.f15938t = r02;
        this.f15933u = r7;
        return;
    L41:
        B.w r38 = r24.f15937s;
        if (r38 == null) goto L44;
        r38.b();
    L44:
        r24.f15937s = null;
        goto L45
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
    public final void X(K0.j r52) {
        j0.q r02 = this.f15933u;
        boolean r12 = false;
        if (r02 != null) goto L5;
    L7:
        I5.j[] r03 = K0.t.f3427a;
        K0.u r04 = K0.r.f3410k;
        I5.j r22 = K0.t.f3427a[4];
        r04.a(r52, Boolean.valueOf(r12));
        r52.k(K0.i.f3360u, new K0.a(null, new S0.E(this, 10)));
        return;
    L5:
        if (r02.a() != true) goto L7;
        r12 = true;
        goto L7
    }

    @Override // D0.InterfaceC0134p
    public final void g0(D0.d0 r22) {
        this.f15936x.g0(r22);
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    public final void x0(z.j r52) {
        K r02 = this.f15934v;
        if (kotlin.jvm.internal.l.c(r02.f15929s, r52) == true) goto L11;
        z.j r12 = r02.f15929s;
        if (r12 == null) goto L9;
        z.d r22 = r02.f15930t;
        if (r22 == null) goto L9;
        r12.b(new z.e(r22));
    L9:
        r02.f15930t = null;
        r02.f15929s = r52;
        return;
    }
}
