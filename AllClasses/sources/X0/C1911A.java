package x0;

import D0.AbstractC0124f;
import D0.o0;
import L5.C0309n;
import L5.D;
import L5.D0;
import L5.E;
import L5.F;
import e0.AbstractC1005p;
import i0.C1180c;
import java.util.ArrayList;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.C1698l;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* renamed from: x0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1911A extends AbstractC1005p implements Y0.b, o0 {

    /* renamed from: A, reason: collision with root package name */
    public long f16705A;

    /* renamed from: s, reason: collision with root package name */
    public Object f16706s;

    /* renamed from: t, reason: collision with root package name */
    public Object f16707t;

    /* renamed from: u, reason: collision with root package name */
    public B5.e f16708u;

    /* renamed from: v, reason: collision with root package name */
    public D0 f16709v;

    /* renamed from: w, reason: collision with root package name */
    public C1918g f16710w;

    /* renamed from: x, reason: collision with root package name */
    public final U.d f16711x;

    /* renamed from: y, reason: collision with root package name */
    public final U.d f16712y;

    /* renamed from: z, reason: collision with root package name */
    public C1918g f16713z;

    public C1911A(Object r12, Object r22, B5.e r32) {
        this.f16706s = r12;
        this.f16707t = r22;
        this.f16708u = r32;
        this.f16710w = v.f16778a;
        this.f16711x = new U.d(new y[16]);
        this.f16712y = new U.d(new y[16]);
        this.f16705A = 0;
    }

    @Override // Y0.b
    public final /* synthetic */ int G(float r12) {
        return S0.r.c(r12, this);
    }

    @Override // D0.o0
    public final /* synthetic */ boolean N() {
        return false;
    }

    @Override // Y0.b
    public final /* synthetic */ long O(long r12) {
        return S0.r.h(r12, this);
    }

    @Override // D0.o0
    public final void P() {
        w0();
    }

    @Override // Y0.b
    public final /* synthetic */ float Q(long r12) {
        return S0.r.g(r12, this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // D0.o0
    public final void S() {
        C1918g r12 = this.f16713z;
        if (r12 != null) goto L5;
        return;
    L5:
        ?? r13 = r12.f16734a;
        int r22 = r13.size();
        int r32 = 0;
        int r42 = 0;
    L6:
        if (r42 >= r22) goto L15;
        if (((C1927p) r13.get(r42)).f16751d == true) goto L9;
        r42 = r42 + 1;
        goto L6
    L9:
        ArrayList r23 = new ArrayList(r13.size());
        int r43 = r13.size();
    L10:
        if (r32 >= r43) goto L12;
        C1927p r52 = (C1927p) r13.get(r32);
        long r7 = r52.f16748a;
        boolean r9 = r52.f16751d;
        long r92 = r52.f16749b;
        long r132 = r52.f16750c;
        r23.add(new C1927p(r7, r92, r132, false, r52.f16752e, r92, r132, r9, r9, 1, 0));
        r32 = r32 + 1;
        goto L10
    L12:
        C1918g r14 = new C1918g(r23, null);
        this.f16710w = r14;
        v0(r14, EnumC1919h.f16738a);
        v0(r14, EnumC1919h.f16739b);
        v0(r14, EnumC1919h.f16740c);
        this.f16713z = null;
        return;
    }

    @Override // Y0.b
    public final long W(float r32) {
        return S0.r.i(f0(r32), this);
    }

    @Override // Y0.b
    public final float b() {
        return AbstractC0124f.v(this).f1079w.b();
    }

    @Override // D0.o0
    public final /* synthetic */ void b0() {
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return r22 / b();
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / b();
    }

    @Override // D0.o0
    public final void k() {
        w0();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.List] */
    @Override // D0.o0
    public final void m(C1918g r42, EnumC1919h r52, long r6) {
        this.f16705A = r6;
        if (r52 != EnumC1919h.f16738a) goto L6;
        this.f16710w = r42;
    L6:
        if (this.f16709v != null) goto L8;
        D r62 = i0();
        E r12 = E.f3536a;
        this.f16709v = F.x(r62, null, new z(this, null), 1);
    L8:
        v0(r42, r52);
        ?? r53 = r42.f16734a;
        int r63 = r53.size();
        int r13 = 0;
    L9:
        if (r13 >= r63) goto L14;
        if (AbstractC1925n.c((C1927p) r53.get(r13)) == false) goto L15;
        r13 = r13 + 1;
    L15:
        this.f16713z = r42;
        return;
    L14:
        r42 = null;
        goto L15
    }

    @Override // Y0.b
    public final float n() {
        return AbstractC0124f.v(this).f1079w.n();
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        w0();
    }

    @Override // Y0.b
    public final /* synthetic */ long s(long r12) {
        return S0.r.f(r12, this);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return b() * r22;
    }

    public final Object u0(B5.e r52, InterfaceC1690d r6) {
        C0309n r02 = new C0309n(1, AbstractC1693g.H(r6));
        r02.s();
        y r62 = new y(this, r02);
        U.d r12 = this.f16711x;
        monitor-enter(r12);
        this.f16711x.b(r62);     // Catch: Throwable -> L8
        new C1698l(AbstractC1693g.H(AbstractC1693g.u(r52, r62, r62)), EnumC1740a.f15587a).resumeWith(C1514n.f14137a);     // Catch: Throwable -> L8
        monitor-exit(r12);
        r02.u(new C1180c(r62, 14));
        return r02.r();
    L8:
        th = move-exception;
        throw th;
    }

    public final void v0(C1918g r7, EnumC1919h r8) {
        U.d r02 = this.f16711x;
        monitor-enter(r02);
        U.d r12 = this.f16712y;     // Catch: Throwable -> L40
        r12.c(r12.f6956c, this.f16711x);     // Catch: Throwable -> L40
        monitor-exit(r02);
        int r03 = r8.ordinal();     // Catch: Throwable -> L24
        if (r03 != 0) goto L9;
    L26:
        U.d r04 = this.f16712y;     // Catch: Throwable -> L24
        int r22 = r04.f6956c;     // Catch: Throwable -> L24
        if (r22 <= 0) goto L36;
        Object[] r05 = r04.f6954a;     // Catch: Throwable -> L24
        int r32 = 0;
    L29:
        y r42 = (y) r05[r32];     // Catch: Throwable -> L24
        if (r8 != r42.f16789d) goto L34;
        C0309n r52 = r42.f16788c;     // Catch: Throwable -> L24
        if (r52 == null) goto L34;
        r42.f16788c = null;     // Catch: Throwable -> L24
        r52.resumeWith(r7);     // Catch: Throwable -> L24
    L34:
        r32 = r32 + 1;
        if (r32 < r22) goto L29;
    L36:
        this.f16712y.h();
        return;
    L9:
        if (r03 != 1) goto L11;
        U.d r06 = this.f16712y;     // Catch: Throwable -> L24
        int r33 = r06.f6956c;     // Catch: Throwable -> L24
        if (r33 <= 0) goto L36;
        int r34 = r33 - 1;     // Catch: Throwable -> L24
        Object[] r07 = r06.f6954a;     // Catch: Throwable -> L24
    L16:
        y r23 = (y) r07[r34];     // Catch: Throwable -> L24
        if (r8 != r23.f16789d) goto L21;
        C0309n r43 = r23.f16788c;     // Catch: Throwable -> L24
        if (r43 == null) goto L21;
        r23.f16788c = null;     // Catch: Throwable -> L24
        r43.resumeWith(r7);     // Catch: Throwable -> L24
    L21:
        r34 = r34 - 1;
        if (r34 >= 0) goto L16;
    L11:
        if (r03 == 2) goto L26;
    L24:
        th = move-exception;
        this.f16712y.h();
        throw th;
    L40:
        th = move-exception;
        throw th;
    }

    public final void w0() {
        D0 r02 = this.f16709v;
        if (r02 == null) goto L6;
        r02.r(new P5.o("Pointer input was reset", 5));
        this.f16709v = null;
        return;
    }

    @Override // Y0.b
    public final /* synthetic */ float z(long r12) {
        return S0.r.e(r12, this);
    }
}
