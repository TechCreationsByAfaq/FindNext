package o0;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import i0.C1180c;
import k0.C1243c;
import l0.AbstractC1273a;
import l0.AbstractC1276d;
import l0.C1275c;
import l0.C1278f;
import l0.C1290s;
import l0.C1292u;
import l0.M;
import l0.r;
import n0.C1387b;
import r1.i0;

/* loaded from: classes.dex */
public final class g implements InterfaceC1487d {

    /* renamed from: b, reason: collision with root package name */
    public final C1290s f14033b;

    /* renamed from: c, reason: collision with root package name */
    public final C1387b f14034c;

    /* renamed from: d, reason: collision with root package name */
    public final RenderNode f14035d;

    /* renamed from: e, reason: collision with root package name */
    public long f14036e;

    /* renamed from: f, reason: collision with root package name */
    public Matrix f14037f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public float f14038h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14039i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public float f14040k;

    /* renamed from: l, reason: collision with root package name */
    public float f14041l;

    /* renamed from: m, reason: collision with root package name */
    public long f14042m;

    /* renamed from: n, reason: collision with root package name */
    public long f14043n;

    /* renamed from: o, reason: collision with root package name */
    public float f14044o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f14045p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f14046q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f14047r;

    /* renamed from: s, reason: collision with root package name */
    public int f14048s;

    public g() {
        C1290s r02 = new C1290s();
        C1387b r12 = new C1387b();
        this.f14033b = r02;
        this.f14034c = r12;
        RenderNode r03 = f.a();
        this.f14035d = r03;
        this.f14036e = 0;
        f.z(r03);
        M(r03, 0);
        this.f14038h = 1.0f;
        this.f14039i = 3;
        this.j = 1.0f;
        this.f14040k = 1.0f;
        long r22 = C1292u.f13066b;
        this.f14042m = r22;
        this.f14043n = r22;
        this.f14044o = 8.0f;
        this.f14048s = 0;
    }

    public static void M(RenderNode r12, int r22) {
        if (v0.c.F(r22, 1) == false) goto L6;
        AbstractC1273a.s(r12);
        f.e(r12);
        return;
    L6:
        if (v0.c.F(r22, 2) == false) goto L8;
        f.n(r12);
        f.r(r12);
        return;
    L8:
        f.n(r12);
        f.e(r12);
    }

    @Override // o0.InterfaceC1487d
    public final float A() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void B(int r32) {
        this.f14048s = r32;
        if (v0.c.F(r32, 1) == false) goto L5;
    L7:
        M(this.f14035d, 1);
        return;
    L5:
        if (M.p(this.f14039i, 3) == false) goto L7;
        M(this.f14035d, this.f14048s);
    }

    @Override // o0.InterfaceC1487d
    public final void C(long r22) {
        this.f14043n = r22;
        f.p(this.f14035d, M.D(r22));
    }

    @Override // o0.InterfaceC1487d
    public final Matrix D() {
        Matrix r02 = this.f14037f;
        if (r02 != null) goto L5;
        r02 = new Matrix();
        this.f14037f = r02;
    L5:
        f.i(this.f14035d, r02);
        return r02;
    }

    @Override // o0.InterfaceC1487d
    public final float E() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final float F() {
        return this.f14041l;
    }

    @Override // o0.InterfaceC1487d
    public final float G() {
        return this.f14040k;
    }

    @Override // o0.InterfaceC1487d
    public final float H() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final int I() {
        return this.f14039i;
    }

    @Override // o0.InterfaceC1487d
    public final void J(long r32) {
        if (I2.b.J(r32) == false) goto L5;
        f.x(this.f14035d);
        return;
    L5:
        f.o(this.f14035d, C1243c.d(r32));
        f.s(this.f14035d, C1243c.e(r32));
    }

    @Override // o0.InterfaceC1487d
    public final long K() {
        return this.f14042m;
    }

    public final void L() {
        boolean r02 = this.f14045p;
        boolean r12 = false;
        if (r02 == true) goto L5;
    L7:
        boolean r32 = false;
    L8:
        if (r02 == false) goto L13;
        if (this.g == false) goto L13;
        r12 = true;
    L13:
        if (r32 == this.f14046q) goto L16;
        this.f14046q = r32;
        f.j(this.f14035d, r32);
    L16:
        if (r12 == this.f14047r) goto L19;
        this.f14047r = r12;
        AbstractC1273a.n(this.f14035d, r12);
        return;
    L19:
        return;
    L5:
        if (this.g == true) goto L7;
        r32 = true;
        goto L8
    }

    @Override // o0.InterfaceC1487d
    public final float a() {
        return this.f14038h;
    }

    @Override // o0.InterfaceC1487d
    public final void b() {
        f.u(this.f14035d);
    }

    @Override // o0.InterfaceC1487d
    public final void c(float r22) {
        this.f14038h = r22;
        AbstractC1273a.t(this.f14035d, r22);
    }

    @Override // o0.InterfaceC1487d
    public final void d() {
        if (Build.VERSION.SDK_INT < 31) goto L6;
        o.f14073a.a(this.f14035d, null);
        return;
    }

    @Override // o0.InterfaceC1487d
    public final float e() {
        return this.j;
    }

    @Override // o0.InterfaceC1487d
    public final void f() {
        f.D(this.f14035d);
    }

    @Override // o0.InterfaceC1487d
    public final void g(float r22) {
        this.f14041l = r22;
        f.f(this.f14035d, r22);
    }

    @Override // o0.InterfaceC1487d
    public final void h() {
        f.B(this.f14035d);
    }

    @Override // o0.InterfaceC1487d
    public final void i(float r22) {
        this.j = r22;
        AbstractC1273a.w(this.f14035d, r22);
    }

    @Override // o0.InterfaceC1487d
    public final void j() {
        AbstractC1273a.k(this.f14035d);
    }

    @Override // o0.InterfaceC1487d
    public final void k() {
        f.A(this.f14035d);
    }

    @Override // o0.InterfaceC1487d
    public final void l() {
        f.C(this.f14035d);
    }

    @Override // o0.InterfaceC1487d
    public final void m(float r22) {
        this.f14040k = r22;
        AbstractC1273a.l(this.f14035d, r22);
    }

    @Override // o0.InterfaceC1487d
    public final float n() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void o(r r22) {
        i0.h(AbstractC1276d.a(r22), this.f14035d);
    }

    @Override // o0.InterfaceC1487d
    public final void p(float r22) {
        this.f14044o = r22;
        f.v(this.f14035d, r22);
    }

    @Override // o0.InterfaceC1487d
    public final boolean q() {
        return f.m(this.f14035d);
    }

    @Override // o0.InterfaceC1487d
    public final long r() {
        return this.f14043n;
    }

    @Override // o0.InterfaceC1487d
    public final void s(long r22) {
        this.f14042m = r22;
        f.g(this.f14035d, M.D(r22));
    }

    @Override // o0.InterfaceC1487d
    public final void t(Outline r12, long r22) {
        AbstractC1273a.m(this.f14035d, r12);
        if (r12 == null) goto L5;
        boolean r13 = true;
    L6:
        this.g = r13;
        L();
        return;
    L5:
        r13 = false;
        goto L6
    }

    @Override // o0.InterfaceC1487d
    public final void u(Y0.b r6, Y0.k r7, C1485b r8, C1180c r9) {
        C1387b r02 = this.f14034c;
        RecordingCanvas r12 = i0.c(this.f14035d);
        C1290s r22 = this.f14033b;     // Catch: Throwable -> L6
        C1275c r32 = r22.f13064a;     // Catch: Throwable -> L6
        Canvas r42 = r32.f13040a;     // Catch: Throwable -> L6
        r32.f13040a = r12;     // Catch: Throwable -> L6
        C1278f r13 = r02.f13598b;     // Catch: Throwable -> L6
        r13.K(r6);     // Catch: Throwable -> L6
        r13.M(r7);     // Catch: Throwable -> L6
        r13.f13046b = r8;     // Catch: Throwable -> L6
        r13.N(this.f14036e);     // Catch: Throwable -> L6
        r13.J(r32);     // Catch: Throwable -> L6
        r9.invoke(r02);     // Catch: Throwable -> L6
        r22.f13064a.f13040a = r42;     // Catch: Throwable -> L6
        i0.i(this.f14035d);
        return;
    L6:
        th = move-exception;
        i0.i(this.f14035d);
        throw th;
    }

    @Override // o0.InterfaceC1487d
    public final float v() {
        return this.f14044o;
    }

    @Override // o0.InterfaceC1487d
    public final void w(int r52, long r6, int r8) {
        f.h(this.f14035d, r52, r8, ((int) (r6 >> 32)) + r52, ((int) (4294967295L & r6)) + r8);
        this.f14036e = I2.b.V(r6);
    }

    @Override // o0.InterfaceC1487d
    public final float x() {
        return 0.0f;
    }

    @Override // o0.InterfaceC1487d
    public final void y(boolean r12) {
        this.f14045p = r12;
        L();
    }

    @Override // o0.InterfaceC1487d
    public final int z() {
        return this.f14048s;
    }
}
