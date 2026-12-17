package i0;

import A.B;
import B0.E;
import B0.G;
import B0.J;
import B0.O;
import B0.W;
import C.y;
import D0.H;
import D0.InterfaceC0133o;
import D0.InterfaceC0142y;
import D0.Q;
import a.AbstractC0552a;
import e0.AbstractC1005p;
import e0.InterfaceC0993d;
import k0.C1246f;
import l0.C1284l;
import n0.C1387b;
import p5.C1554t;
import q0.AbstractC1568b;

/* loaded from: classes.dex */
public final class i extends AbstractC1005p implements InterfaceC0142y, InterfaceC0133o {

    /* renamed from: s, reason: collision with root package name */
    public AbstractC1568b f12485s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12486t;

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC0993d f12487u;

    /* renamed from: v, reason: collision with root package name */
    public J f12488v;

    /* renamed from: w, reason: collision with root package name */
    public float f12489w;

    /* renamed from: x, reason: collision with root package name */
    public C1284l f12490x;

    public static boolean v0(long r22) {
        if (C1246f.a(r22, 9205357640488583168L) == true) goto L9;
        float r23 = C1246f.b(r22);
        if (Float.isInfinite(r23) == true) goto L9;
        if (Float.isNaN(r23) == true) goto L9;
        return true;
    L9:
        return false;
    }

    public static boolean w0(long r22) {
        if (C1246f.a(r22, 9205357640488583168L) == true) goto L9;
        float r23 = C1246f.d(r22);
        if (Float.isInfinite(r23) == true) goto L9;
        if (Float.isNaN(r23) == true) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // D0.InterfaceC0142y
    public final int a(Q r32, E r42, int r52) {
        if (u0() == false) goto L6;
        long r02 = x0(AbstractC0552a.l(0, r52, 7));
        int r33 = r42.R(r52);
        return Math.max(Y0.a.j(r02), r33);
    L6:
        return r42.R(r52);
    }

    @Override // D0.InterfaceC0133o
    public final /* synthetic */ void a0() {
    }

    @Override // D0.InterfaceC0133o
    public final void c(H r15) {
        long r02 = this.f12485s.d();
        boolean r22 = w0(r02);
        C1387b r32 = r15.f1091a;
        if (r22 == false) goto L5;
        float r23 = C1246f.d(r02);
    L7:
        if (v0(r02) == false) goto L9;
        float r03 = C1246f.b(r02);
    L10:
        long r04 = AbstractC0552a.r(r23, r03);
        if (C1246f.d(r32.f13598b.z()) != 0.0f) goto L14;
    L15:
        long r05 = 0;
    L16:
        long r6 = r05;
        long r06 = this.f12487u.a(I2.b.g(Math.round(C1246f.d(r6)), Math.round(C1246f.b(r6))), I2.b.g(Math.round(C1246f.d(r32.f13598b.z())), Math.round(C1246f.b(r32.f13598b.z()))), r15.getLayoutDirection());
        float r24 = (int) (r06 >> 32);
        float r07 = (int) (r06 & 4294967295L);
        ((y) r32.f13598b.f13045a).A(r24, r07);
        this.f12485s.c(r15, r6, this.f12489w, this.f12490x);     // Catch: Throwable -> L22
        ((y) r32.f13598b.f13045a).A(-r24, -r07);
        r15.a();
        return;
    L22:
        th = move-exception;
        ((y) r32.f13598b.f13045a).A(-r24, -r07);
        throw th;
    L14:
        if (C1246f.b(r32.f13598b.z()) == 0.0f) goto L15;
        r05 = W.i(r04, this.f12488v.a(r04, r32.f13598b.z()));
        goto L16
    L9:
        r03 = C1246f.b(r32.f13598b.z());
        goto L10
    L5:
        r23 = C1246f.d(r32.f13598b.z());
        goto L7
    }

    @Override // D0.InterfaceC0142y
    public final int d(Q r32, E r42, int r52) {
        if (u0() == false) goto L6;
        long r02 = x0(AbstractC0552a.l(r52, 0, 13));
        int r33 = r42.U(r52);
        return Math.max(Y0.a.i(r02), r33);
    L6:
        return r42.U(r52);
    }

    @Override // D0.InterfaceC0142y
    public final int f(Q r32, E r42, int r52) {
        if (u0() == false) goto L6;
        long r02 = x0(AbstractC0552a.l(0, r52, 7));
        int r33 = r42.T(r52);
        return Math.max(Y0.a.j(r02), r33);
    L6:
        return r42.T(r52);
    }

    @Override // D0.InterfaceC0142y
    public final G g(B0.H r32, E r42, long r52) {
        O r43 = r42.a(x0(r52));
        int r53 = r43.f423a;
        int r6 = r43.f424b;
        B r02 = new B(r43, 8);
        return r32.i(r53, r6, C1554t.f14915a, r02);
    }

    @Override // D0.InterfaceC0142y
    public final int h(Q r32, E r42, int r52) {
        if (u0() == false) goto L6;
        long r02 = x0(AbstractC0552a.l(r52, 0, 13));
        int r33 = r42.c(r52);
        return Math.max(Y0.a.i(r02), r33);
    L6:
        return r42.c(r52);
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.f12485s + ", sizeToIntrinsics=" + this.f12486t + ", alignment=" + this.f12487u + ", alpha=" + this.f12489w + ", colorFilter=" + this.f12490x + ')';
    }

    public final boolean u0() {
        if (this.f12486t == true) goto L5;
    L7:
        return false;
    L5:
        if (this.f12485s.d() == 9205357640488583168L) goto L7;
        return true;
    }

    public final long x0(long r11) {
        boolean r12 = false;
        if (Y0.a.d(r11) == true) goto L5;
    L7:
        boolean r02 = false;
    L9:
        if (Y0.a.f(r11) == false) goto L14;
        if (Y0.a.e(r11) == false) goto L14;
        r12 = true;
    L14:
        if (u0() == true) goto L16;
        if (r02 == false) goto L16;
    L18:
        return Y0.a.a(r11, Y0.a.h(r11), 0, Y0.a.g(r11), 0, 10);
    L16:
        if (r12 == true) goto L18;
        long r03 = this.f12485s.d();
        if (w0(r03) == false) goto L22;
        int r22 = Math.round(C1246f.d(r03));
    L24:
        if (v0(r03) == false) goto L26;
        int r04 = Math.round(C1246f.b(r03));
    L27:
        long r05 = AbstractC0552a.r(AbstractC0552a.C(r22, r11), AbstractC0552a.B(r04, r11));
        if (u0() == false) goto L46;
        if (w0(this.f12485s.d()) == true) goto L33;
        float r23 = C1246f.d(r05);
    L35:
        if (v0(this.f12485s.d()) == true) goto L37;
        float r32 = C1246f.b(r05);
    L38:
        long r24 = AbstractC0552a.r(r23, r32);
        if (C1246f.d(r05) != 0.0f) goto L42;
    L43:
        r05 = 0;
        goto L46
    L42:
        if (C1246f.b(r05) == 0.0f) goto L43;
        r05 = W.i(r24, this.f12488v.a(r24, r05));
        goto L46
    L37:
        r32 = C1246f.b(this.f12485s.d());
        goto L38
    L33:
        r23 = C1246f.d(this.f12485s.d());
    L46:
        return Y0.a.a(r11, AbstractC0552a.C(Math.round(C1246f.d(r05)), r11), 0, AbstractC0552a.B(Math.round(C1246f.b(r05)), r11), 0, 10);
    L26:
        r04 = Y0.a.i(r11);
        goto L27
    L22:
        r22 = Y0.a.j(r11);
        goto L24
    L5:
        if (Y0.a.c(r11) == false) goto L7;
        r02 = true;
        goto L9
    }
}
