package A;

import B0.InterfaceC0063m;
import D0.InterfaceC0142y;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import p5.C1554t;

/* loaded from: classes.dex */
public final class q0 extends AbstractC1005p implements InterfaceC0142y {

    /* renamed from: s, reason: collision with root package name */
    public float f186s;

    /* renamed from: t, reason: collision with root package name */
    public float f187t;

    /* renamed from: u, reason: collision with root package name */
    public float f188u;

    /* renamed from: v, reason: collision with root package name */
    public float f189v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f190w;

    @Override // D0.InterfaceC0142y
    public final int a(D0.Q r32, B0.E r42, int r52) {
        long r02 = u0(r32);
        if (Y0.a.f(r02) == false) goto L6;
        return Y0.a.h(r02);
    L6:
        return AbstractC0552a.C(r42.R(r52), r02);
    }

    @Override // D0.InterfaceC0142y
    public final int d(D0.Q r32, B0.E r42, int r52) {
        long r02 = u0(r32);
        if (Y0.a.e(r02) == false) goto L6;
        return Y0.a.g(r02);
    L6:
        return AbstractC0552a.B(r42.U(r52), r02);
    }

    @Override // D0.InterfaceC0142y
    public final int f(D0.Q r32, B0.E r42, int r52) {
        long r02 = u0(r32);
        if (Y0.a.f(r02) == false) goto L6;
        return Y0.a.h(r02);
    L6:
        return AbstractC0552a.C(r42.T(r52), r02);
    }

    @Override // D0.InterfaceC0142y
    public final B0.G g(B0.H r8, B0.E r9, long r10) {
        long r02 = u0(r8);
        if (this.f190w == false) goto L6;
        long r102 = AbstractC0552a.A(r10, r02);
    L30:
        B0.O r92 = r9.a(r102);
        int r103 = r92.f423a;
        int r11 = r92.f424b;
        B r03 = new B(r92, 2);
        return r8.i(r103, r11, C1554t.f14915a, r03);
    L6:
        if (Y0.e.a(this.f186s, Float.NaN) == true) goto L8;
        int r22 = Y0.a.j(r02);
    L12:
        if (Y0.e.a(this.f188u, Float.NaN) == true) goto L14;
        int r42 = Y0.a.h(r02);
    L18:
        if (Y0.e.a(this.f187t, Float.NaN) == true) goto L20;
        int r52 = Y0.a.i(r02);
    L24:
        if (Y0.e.a(this.f189v, Float.NaN) == true) goto L26;
        int r104 = Y0.a.g(r02);
    L29:
        r102 = AbstractC0552a.k(r22, r42, r52, r104);
        goto L30
    L26:
        r104 = Y0.a.g(r10);
        int r112 = Y0.a.i(r02);
        if (r104 >= r112) goto L29;
        r104 = r112;
        goto L29
    L20:
        r52 = Y0.a.i(r10);
        int r6 = Y0.a.g(r02);
        if (r52 <= r6) goto L24;
        r52 = r6;
        goto L24
    L14:
        r42 = Y0.a.h(r10);
        int r53 = Y0.a.j(r02);
        if (r42 >= r53) goto L18;
        r42 = r53;
        goto L18
    L8:
        r22 = Y0.a.j(r10);
        int r43 = Y0.a.h(r02);
        if (r22 <= r43) goto L12;
        r22 = r43;
        goto L12
    }

    @Override // D0.InterfaceC0142y
    public final int h(D0.Q r32, B0.E r42, int r52) {
        long r02 = u0(r32);
        if (Y0.a.e(r02) == false) goto L6;
        return Y0.a.g(r02);
    L6:
        return AbstractC0552a.B(r42.c(r52), r02);
    }

    public final long u0(InterfaceC0063m r8) {
        int r32 = 0;
        if (Y0.e.a(this.f188u, Float.NaN) == true) goto L7;
        int r02 = r8.G(this.f188u);
        if (r02 >= 0) goto L9;
        r02 = 0;
    L9:
        if (Y0.e.a(this.f189v, Float.NaN) == true) goto L13;
        int r42 = r8.G(this.f189v);
        if (r42 >= 0) goto L15;
        r42 = 0;
    L15:
        if (Y0.e.a(this.f186s, Float.NaN) == true) goto L23;
        int r52 = r8.G(this.f186s);
        if (r52 <= r02) goto L19;
        r52 = r02;
    L19:
        if (r52 >= 0) goto L21;
        r52 = 0;
    L21:
        if (r52 == Integer.MAX_VALUE) goto L23;
    L25:
        if (Y0.e.a(this.f187t, Float.NaN) == true) goto L34;
        int r82 = r8.G(this.f187t);
        if (r82 <= r42) goto L29;
        r82 = r42;
    L29:
        if (r82 >= 0) goto L31;
        r82 = 0;
    L31:
        if (r82 == Integer.MAX_VALUE) goto L34;
        r32 = r82;
    L34:
        return AbstractC0552a.k(r52, r02, r32, r42);
    L23:
        r52 = 0;
        goto L25
    L13:
        r42 = Integer.MAX_VALUE;
        goto L15
    L7:
        r02 = Integer.MAX_VALUE;
        goto L9
    }
}
