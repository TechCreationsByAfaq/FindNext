package B0;

import D0.d0;
import k0.C1243c;
import k0.C1244d;

/* loaded from: classes.dex */
public final class D implements InterfaceC0066p {

    /* renamed from: a, reason: collision with root package name */
    public final D0.S f414a;

    public D(D0.S r12) {
        this.f414a = r12;
    }

    @Override // B0.InterfaceC0066p
    public final long A(long r32) {
        return C1243c.i(this.f414a.f1177q.A(r32), a());
    }

    @Override // B0.InterfaceC0066p
    public final boolean E() {
        return this.f414a.f1177q.D0().f11180r;
    }

    @Override // B0.InterfaceC0066p
    public final void I(float[] r22) {
        this.f414a.f1177q.I(r22);
    }

    @Override // B0.InterfaceC0066p
    public final long N() {
        D0.S r02 = this.f414a;
        return I2.b.g(r02.f423a, r02.f424b);
    }

    @Override // B0.InterfaceC0066p
    public final long P(long r42) {
        return this.f414a.f1177q.P(C1243c.i(r42, a()));
    }

    public final long a() {
        D0.S r02 = this.f414a;
        D0.S r12 = W.h(r02);
        long r52 = b(r12.f1180t, 0);
        d0 r13 = r12.f1177q;
        return C1243c.h(r52, r02.f1177q.L0(r13, 0));
    }

    public final long b(InterfaceC0066p r11, long r12) {
        boolean r02 = r11 instanceof D;
        D0.S r13 = this.f414a;
        if (r02 == false) goto L9;
        D0.S r112 = ((D) r11).f414a;
        r112.f1177q.M0();
        D0.S r03 = r13.f1177q.z0(r112.f1177q).B0();
        if (r03 == null) goto L7;
        long r113 = Y0.h.b(Y0.h.c(r112.u0(r03, false), D5.b.K(r12)), r13.u0(r03, false));
        return I2.b.j((int) (r113 >> 32), (int) (r113 & 4294967295L));
    L7:
        D0.S r04 = W.h(r112);
        long r114 = Y0.h.c(Y0.h.c(r112.u0(r04, false), r04.f1178r), D5.b.K(r12));
        D0.S r132 = W.h(r13);
        long r115 = Y0.h.b(r114, Y0.h.c(r13.u0(r132, false), r132.f1178r));
        long r116 = I2.b.j((int) (r115 >> 32), (int) (r115 & 4294967295L));
        d0 r133 = r132.f1177q.f1244s;
        kotlin.jvm.internal.l.d(r133);
        d0 r05 = r04.f1177q.f1244s;
        kotlin.jvm.internal.l.d(r05);
        return r133.L0(r05, r116);
    L9:
        D0.S r06 = W.h(r13);
        long r122 = b(r06.f1180t, r12);
        d0 r07 = r06.f1177q;
        r07.getClass();
        return C1243c.i(r122, r07.L0(r11, 0));
    }

    @Override // B0.InterfaceC0066p
    public final long d(InterfaceC0066p r12, long r22) {
        return b(r12, r22);
    }

    @Override // B0.InterfaceC0066p
    public final long f(long r32) {
        return C1243c.i(this.f414a.f1177q.f(r32), a());
    }

    @Override // B0.InterfaceC0066p
    public final void g(InterfaceC0066p r22, float[] r32) {
        this.f414a.f1177q.g(r22, r32);
    }

    @Override // B0.InterfaceC0066p
    public final long h(long r42) {
        return this.f414a.f1177q.h(C1243c.i(r42, a()));
    }

    @Override // B0.InterfaceC0066p
    public final InterfaceC0066p k() {
        if (E() == false) goto L10;
        d0 r02 = ((d0) this.f414a.f1177q.f1242q.f1052B.f1203d).f1244s;
        if (r02 == null) goto L12;
        D0.S r03 = r02.B0();
        if (r03 != null) goto L9;
        return null;
    L9:
        return r03.f1180t;
    L12:
        return null;
    L10:
        D5.b.P("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    @Override // B0.InterfaceC0066p
    public final C1244d m(InterfaceC0066p r22, boolean r32) {
        return this.f414a.f1177q.m(r22, r32);
    }
}
