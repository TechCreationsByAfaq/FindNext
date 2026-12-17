package E0;

import A.C0016j;
import B.C0045n;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import k0.C1242b;
import k0.C1243c;
import l0.AbstractC1276d;
import l0.C1290s;
import o0.C1485b;

/* loaded from: classes.dex */
public final class X0 implements D0.i0 {

    /* renamed from: a, reason: collision with root package name */
    public final B f1950a;

    /* renamed from: b, reason: collision with root package name */
    public C0016j f1951b;

    /* renamed from: c, reason: collision with root package name */
    public B.J f1952c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1953d;

    /* renamed from: e, reason: collision with root package name */
    public final Q0 f1954e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1955f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f1956l;

    /* renamed from: m, reason: collision with root package name */
    public O5.K f1957m;

    /* renamed from: n, reason: collision with root package name */
    public final N0 f1958n;

    /* renamed from: o, reason: collision with root package name */
    public final C1290s f1959o;

    /* renamed from: p, reason: collision with root package name */
    public long f1960p;

    /* renamed from: q, reason: collision with root package name */
    public final C0 f1961q;

    /* renamed from: r, reason: collision with root package name */
    public int f1962r;

    public X0(B r12, C0016j r22, B.J r32) {
        this.f1950a = r12;
        this.f1951b = r22;
        this.f1952c = r32;
        this.f1954e = new Q0();
        this.f1958n = new N0(N.f1875d);
        this.f1959o = new C1290s();
        this.f1960p = l0.W.f13035b;
        if (Build.VERSION.SDK_INT < 29) goto L5;
        C0 r13 = new V0();
    L6:
        r13.J();
        r13.y(false);
        this.f1961q = r13;
        return;
    L5:
        r13 = new U0(r12);
        goto L6
    }

    @Override // D0.i0
    public final long a(long r32, boolean r52) {
        C0 r02 = this.f1961q;
        N0 r12 = this.f1958n;
        if (r52 == false) goto L9;
        float[] r53 = r12.a(r02);
        if (r53 != null) goto L10;
        return 9187343241974906880L;
    L10:
        return l0.G.b(r32, r53);
    L9:
        return l0.G.b(r32, r12.b(r02));
    }

    @Override // D0.i0
    public final void b(long r52) {
        int r02 = (int) (r52 >> 32);
        int r53 = (int) (r52 & 4294967295L);
        float r6 = l0.W.a(this.f1960p) * r02;
        C0 r12 = this.f1961q;
        r12.x(r6);
        r12.C(l0.W.b(this.f1960p) * r53);
        if (r12.z(r12.e(), r12.v(), r12.e() + r02, r12.v() + r53) == false) goto L11;
        r12.H(this.f1954e.b());
        if (this.f1953d == false) goto L7;
    L9:
        this.f1958n.c();
        return;
    L7:
        if (this.f1955f == true) goto L9;
        this.f1950a.invalidate();
        m(true);
        goto L9
    }

    @Override // D0.i0
    public final void c(l0.O r18) {
        int r22 = r18.f13001a | this.f1962r;
        int r32 = r22 & 4096;
        if (r32 == 0) goto L5;
        this.f1960p = r18.f13009n;
    L5:
        C0 r42 = this.f1961q;
        boolean r52 = r42.E();
        Q0 r7 = this.f1954e;
        boolean r8 = false;
        if (r52 == true) goto L8;
    L10:
        boolean r53 = false;
    L12:
        if ((r22 & 1) == 0) goto L15;
        r42.i(r18.f13002b);
    L15:
        if ((r22 & 2) == 0) goto L18;
        r42.m(r18.f13003c);
    L18:
        if ((r22 & 4) == 0) goto L21;
        r42.c(r18.f13004d);
    L21:
        if ((r22 & 8) == 0) goto L24;
        r42.k();
    L24:
        if ((r22 & 16) == 0) goto L27;
        r42.f();
    L27:
        if ((r22 & 32) == 0) goto L30;
        r42.D(r18.f13005e);
    L30:
        if ((r22 & 64) == 0) goto L33;
        r42.B(l0.M.D(r18.f13006f));
    L33:
        if ((r22 & 128) == 0) goto L36;
        r42.I(l0.M.D(r18.f13007l));
    L36:
        if ((r22 & 1024) == 0) goto L39;
        r42.l();
    L39:
        if ((r22 & 256) == 0) goto L42;
        r42.b();
    L42:
        if ((r22 & 512) == 0) goto L45;
        r42.h();
    L45:
        if ((r22 & 2048) == 0) goto L47;
        r42.p(r18.f13008m);
    L47:
        if (r32 == 0) goto L49;
        r42.x(l0.W.a(this.f1960p) * r42.o());
        r42.C(l0.W.b(this.f1960p) * r42.g());
    L49:
        boolean r33 = r18.f13011p;
        D3.f r9 = l0.M.f12997a;
        if (r33 == true) goto L52;
    L54:
        boolean r34 = false;
    L56:
        if ((r22 & 24576) == 0) goto L65;
        r42.G(r34);
        if (r18.f13011p == true) goto L60;
    L62:
        boolean r92 = false;
    L63:
        r42.y(r92);
        goto L65
    L60:
        if (r18.f13010o != r9) goto L62;
        r92 = true;
    L65:
        if ((131072 & r22) == 0) goto L68;
        r42.d();
    L68:
        if ((32768 & r22) == 0) goto L70;
        r42.A();
    L70:
        boolean r93 = this.f1954e.c(r18.f13015t, r18.f13004d, r34, r18.f13005e, r18.f13012q);
        if (r7.f1925f == false) goto L73;
        r42.H(r7.b());
    L73:
        if (r34 == true) goto L75;
    L77:
        B r35 = this.f1950a;
        if (r53 != r8) goto L87;
        if (r8 == false) goto L83;
        if (r93 == true) goto L87;
    L83:
        if (Build.VERSION.SDK_INT < 26) goto L85;
        F1.f1815a.a(r35);
    L92:
        if (this.f1956l == true) goto L99;
        if (r42.L() <= 0.0f) goto L99;
        B.J r36 = this.f1952c;
        if (r36 == null) goto L99;
        r36.invoke();
    L99:
        if ((r22 & 7963) == 0) goto L101;
        this.f1958n.c();
    L101:
        this.f1962r = r18.f13001a;
        return;
    L85:
        r35.invalidate();
    L87:
        if (this.f1953d == true) goto L92;
        if (this.f1955f == true) goto L92;
        r35.invalidate();
        m(true);
        goto L92
    L75:
        if (r7.g == false) goto L77;
        r8 = true;
        goto L77
    L52:
        if (r18.f13010o == r9) goto L54;
        r34 = true;
        goto L56
    L8:
        if (r7.g == false) goto L10;
        r53 = true;
        goto L12
    }

    @Override // D0.i0
    public final void d(C1242b r32, boolean r42) {
        C0 r02 = this.f1961q;
        N0 r12 = this.f1958n;
        if (r42 == false) goto L8;
        float[] r43 = r12.a(r02);
        if (r43 != null) goto L7;
        r32.f12869a = 0.0f;
        r32.f12870b = 0.0f;
        r32.f12871c = 0.0f;
        r32.f12872d = 0.0f;
        return;
    L7:
        l0.G.c(r43, r32);
        return;
    L8:
        l0.G.c(r12.b(r02), r32);
    }

    @Override // D0.i0
    public final void e(float[] r32) {
        l0.G.g(r32, this.f1958n.b(this.f1961q));
    }

    @Override // D0.i0
    public final void f(l0.r r10, C1485b r11) {
        Canvas r02 = AbstractC1276d.a(r10);
        boolean r112 = r02.isHardwareAccelerated();
        boolean r6 = false;
        C0 r7 = this.f1961q;
        if (r112 == false) goto L13;
        j();
        if (r7.L() <= 0.0f) goto L7;
        r6 = true;
    L7:
        this.f1956l = r6;
        if (r6 == false) goto L10;
        r10.u();
    L10:
        r7.u(r02);
        if (this.f1956l == false) goto L30;
        r10.q();
        return;
    L30:
        return;
    L13:
        float r113 = r7.e();
        float r8 = r7.v();
        float r32 = r7.n();
        float r42 = r7.s();
        if (r7.a() >= 1.0f) goto L19;
        O5.K r12 = this.f1957m;
        if (r12 != null) goto L18;
        r12 = l0.M.g();
        this.f1957m = r12;
    L18:
        r12.f(r7.a());
        r02.saveLayer(r113, r8, r32, r42, (Paint) r12.f4658b);
    L20:
        r10.i(r113, r8);
        r10.t(this.f1958n.b(r7));
        if (r7.E() == false) goto L23;
    L24:
        this.f1954e.a(r10);
    L25:
        C0016j r114 = this.f1951b;
        if (r114 == null) goto L28;
        r114.invoke(r10, null);
    L28:
        r10.m();
        m(false);
        return;
    L23:
        if (r7.t() == false) goto L25;
    L19:
        r10.p();
        goto L20
    }

    @Override // D0.i0
    public final void g(float[] r32) {
        float[] r02 = this.f1958n.a(this.f1961q);
        if (r02 == null) goto L6;
        l0.G.g(r32, r02);
        return;
    }

    @Override // D0.i0
    public final void h() {
        C0 r02 = this.f1961q;
        if (r02.q() == false) goto L5;
        r02.j();
    L5:
        this.f1951b = null;
        this.f1952c = null;
        this.f1955f = true;
        m(false);
        B r12 = this.f1950a;
        r12.f1728E = true;
        r12.G(this);
    }

    @Override // D0.i0
    public final void i(long r7) {
        C0 r02 = this.f1961q;
        int r12 = r02.e();
        int r22 = r02.v();
        int r32 = (int) (r7 >> 32);
        int r72 = (int) (r7 & 4294967295L);
        if (r12 != r32) goto L5;
        if (r22 != r72) goto L5;
        return;
    L5:
        if (r12 == r32) goto L7;
        r02.r(r32 - r12);
    L7:
        if (r22 == r72) goto L9;
        r02.F(r72 - r22);
    L9:
        int r73 = Build.VERSION.SDK_INT;
        B r03 = this.f1950a;
        if (r73 < 26) goto L12;
        F1.f1815a.a(r03);
    L13:
        this.f1958n.c();
        return;
    L12:
        r03.invalidate();
        goto L13
    }

    @Override // D0.i0
    public final void invalidate() {
        if (this.f1953d == false) goto L5;
        return;
    L5:
        if (this.f1955f == true) goto L9;
        this.f1950a.invalidate();
        m(true);
        return;
    }

    @Override // D0.i0
    public final void j() {
        boolean r02 = this.f1953d;
        C0 r12 = this.f1961q;
        if (r02 == true) goto L7;
        if (r12.q() == false) goto L7;
        return;
    L7:
        if (r12.E() == false) goto L11;
        Q0 r03 = this.f1954e;
        if (r03.g == false) goto L11;
        r03.d();
        l0.L r04 = r03.f1924e;
    L12:
        C0016j r22 = this.f1951b;
        if (r22 == null) goto L15;
        C0045n r32 = new C0045n(r22, 11);
        r12.w(this.f1959o, r04, r32);
    L15:
        m(false);
        return;
    L11:
        r04 = null;
        goto L12
    }

    @Override // D0.i0
    public final void k(C0016j r32, B.J r42) {
        m(false);
        this.f1955f = false;
        this.f1956l = false;
        this.f1960p = l0.W.f13035b;
        this.f1951b = r32;
        this.f1952c = r42;
    }

    @Override // D0.i0
    public final boolean l(long r6) {
        float r02 = C1243c.d(r6);
        float r12 = C1243c.e(r6);
        C0 r22 = this.f1961q;
        if (r22.t() == false) goto L16;
        if (0.0f <= r02) goto L7;
    L13:
        return false;
    L7:
        if (r02 >= r22.o()) goto L13;
        if (0.0f > r12) goto L13;
        if (r12 >= r22.g()) goto L13;
        return true;
    L16:
        if (r22.E() == false) goto L26;
        Q0 r03 = this.f1954e;
        if (r03.f1930m == false) goto L27;
        l0.K r04 = r03.f1922c;
        if (r04 != null) goto L24;
        return true;
    L24:
        return Y.t(r04, C1243c.d(r6), C1243c.e(r6));
    L27:
        return true;
    L26:
        return true;
    }

    public final void m(boolean r22) {
        if (r22 == this.f1953d) goto L6;
        this.f1953d = r22;
        this.f1950a.y(this, r22);
        return;
    }
}
