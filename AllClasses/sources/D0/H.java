package D0;

import e0.AbstractC1005p;
import k0.AbstractC1241a;
import k0.C1243c;
import k0.C1246f;
import l0.AbstractC1288p;
import l0.C1278f;
import l0.C1279g;
import l0.C1281i;
import l0.C1284l;
import n0.AbstractC1390e;
import n0.C1387b;
import n0.InterfaceC1389d;
import o0.C1485b;

/* loaded from: classes.dex */
public final class H implements InterfaceC1389d {

    /* renamed from: a, reason: collision with root package name */
    public final C1387b f1091a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0133o f1092b;

    public H() {
        this.f1091a = new C1387b();
    }

    @Override // n0.InterfaceC1389d
    public final void B(long r9, long r11, long r13, int r15) {
        this.f1091a.B(r9, r11, r13, r15);
    }

    @Override // n0.InterfaceC1389d
    public final void D(long r12, float r14, float r15, long r16, long r18, AbstractC1390e r20) {
        this.f1091a.D(r12, r14, r15, r16, r18, r20);
    }

    @Override // n0.InterfaceC1389d
    public final void F(C1279g r13, long r14, long r16, long r18, float r20, C1284l r21, int r22) {
        this.f1091a.F(r13, r14, r16, r18, r20, r21, r22);
    }

    @Override // Y0.b
    public final int G(float r22) {
        C1387b r02 = this.f1091a;
        r02.getClass();
        return S0.r.c(r22, r02);
    }

    @Override // n0.InterfaceC1389d
    public final void K(long r11, long r13, long r15, float r17, int r18) {
        this.f1091a.K(r11, r13, r15, r17, r18);
    }

    @Override // n0.InterfaceC1389d
    public final void L(l0.L r7, AbstractC1288p r8, float r9, AbstractC1390e r10, int r11) {
        this.f1091a.L(r7, r8, r9, r10, r11);
    }

    @Override // n0.InterfaceC1389d
    public final long M() {
        return this.f1091a.M();
    }

    @Override // Y0.b
    public final long O(long r22) {
        C1387b r02 = this.f1091a;
        r02.getClass();
        return S0.r.h(r22, r02);
    }

    @Override // Y0.b
    public final float Q(long r22) {
        C1387b r02 = this.f1091a;
        r02.getClass();
        return S0.r.g(r22, r02);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return this.f1091a.W(r32);
    }

    public final void a() {
        C1387b r02 = this.f1091a;
        l0.r r12 = r02.f13598b.o();
        InterfaceC0131m r22 = this.f1092b;
        kotlin.jvm.internal.l.d(r22);
        AbstractC1005p r32 = (AbstractC1005p) r22;
        AbstractC1005p r42 = r32.f11168a.f11173f;
        if (r42 != null) goto L6;
    L4:
        r42 = null;
    L16:
        if (r42 == null) goto L43;
        U.d r11 = null;
    L18:
        if (r42 == null) goto L63;
        if ((r42 instanceof InterfaceC0133o) == true) goto L21;
        if ((r42.f11170c & 4) == 0) goto L42;
        if ((r42 instanceof AbstractC0132n) == false) goto L42;
        AbstractC1005p r23 = ((AbstractC0132n) r42).f1296t;
        int r33 = 0;
    L28:
        if (r23 == null) goto L40;
        if ((r23.f11170c & 4) == 0) goto L39;
        r33 = r33 + 1;
        if (r33 != 1) goto L34;
        r42 = r23;
        goto L39
    L34:
        if (r11 != null) goto L36;
        r11 = new U.d(new AbstractC1005p[16]);
    L36:
        if (r42 == null) goto L38;
        r11.b(r42);
        r42 = null;
    L38:
        r11.b(r23);
    L39:
        r23 = r23.f11173f;
        goto L28
    L40:
        if (r33 == 1) goto L18;
    L42:
        r42 = AbstractC0124f.f(r11);
        goto L18
    L21:
        InterfaceC0133o r7 = (InterfaceC0133o) r42;
        C1485b r8 = (C1485b) r02.f13598b.f13046b;
        d0 r6 = AbstractC0124f.t(r7, 4);
        long r43 = I2.b.V(r6.f425c);
        F r24 = r6.f1242q;
        r24.getClass();
        ((E0.B) I.a(r24)).getSharedDrawScope().c(r12, r43, r6, r7, r8);
        goto L42
    L63:
        return;
    L43:
        d0 r25 = AbstractC0124f.t(r22, 4);
        if (r25.D0() != r32.f11168a) goto L46;
        r25 = r25.f1243r;
        kotlin.jvm.internal.l.d(r25);
    L46:
        r25.P0(r12, (C1485b) r02.f13598b.f13046b);
        return;
    L6:
        if ((r42.f11171d & 4) == 0) goto L4;
    L8:
        if (r42 == null) goto L4;
        int r52 = r42.f11170c;
        if ((r52 & 2) != 0) goto L4;
        if ((r52 & 4) != 0) goto L16;
        r42 = r42.f11173f;
        goto L8
    }

    @Override // Y0.b
    public final float b() {
        return this.f1091a.b();
    }

    public final void c(l0.r r10, long r11, d0 r13, InterfaceC0133o r14, C1485b r15) {
        InterfaceC0133o r02 = this.f1092b;
        this.f1092b = r14;
        Y0.k r12 = r13.f1242q.f1080x;
        C1387b r22 = this.f1091a;
        Y0.b r32 = r22.f13598b.q();
        C1278f r23 = r22.f13598b;
        Y0.k r42 = r23.x();
        l0.r r52 = r23.o();
        long r6 = r23.z();
        C1485b r8 = (C1485b) r23.f13046b;
        r23.K(r13);
        r23.M(r12);
        r23.J(r10);
        r23.N(r11);
        r23.f13046b = r15;
        r10.p();
        r14.c(this);     // Catch: Throwable -> L6
        r10.m();
        r23.K(r32);
        r23.M(r42);
        r23.J(r52);
        r23.N(r6);
        r23.f13046b = r8;
        this.f1092b = r02;
        return;
    L6:
        th = move-exception;
        r10.m();
        r23.K(r32);
        r23.M(r42);
        r23.J(r52);
        r23.N(r6);
        r23.f13046b = r8;
        throw th;
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return this.f1091a.c0(r22);
    }

    public final void d(AbstractC1288p r14, long r15, long r17, float r19, AbstractC1390e r20) {
        C1387b r12 = this.f1091a;
        l0.r r8 = r12.f13597a.f13595c;
        float r9 = C1243c.d(r15);
        float r10 = C1243c.e(r15);
        float r22 = C1243c.d(r15);
        float r11 = C1246f.d(r17) + r22;
        float r23 = C1243c.e(r15);
        r8.a(r9, r10, r11, C1246f.b(r17) + r23, r12.c(r14, r20, r19, null, 3, 1));
    }

    @Override // n0.InterfaceC1389d
    public final long e() {
        return this.f1091a.f13598b.z();
    }

    public final void f(AbstractC1288p r16, long r17, long r19, long r21, float r23, AbstractC1390e r24) {
        C1387b r12 = this.f1091a;
        l0.r r8 = r12.f13597a.f13595c;
        float r9 = C1243c.d(r17);
        float r10 = C1243c.e(r17);
        float r22 = C1243c.d(r17);
        float r11 = C1246f.d(r19) + r22;
        float r25 = C1243c.e(r17);
        r8.f(r9, r10, r11, C1246f.b(r19) + r25, AbstractC1241a.b(r21), AbstractC1241a.c(r21), r12.c(r16, r24, r23, null, 3, 1));
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / this.f1091a.b();
    }

    @Override // n0.InterfaceC1389d
    public final Y0.k getLayoutDirection() {
        return this.f1091a.f13597a.f13594b;
    }

    @Override // n0.InterfaceC1389d
    public final void h0(C1281i r22, long r32, AbstractC1390e r52) {
        this.f1091a.h0(r22, r32, r52);
    }

    @Override // Y0.b
    public final float n() {
        return this.f1091a.n();
    }

    @Override // n0.InterfaceC1389d
    public final void r(long r11, long r13, long r15, long r17) {
        this.f1091a.r(r11, r13, r15, r17);
    }

    @Override // Y0.b
    public final long s(long r22) {
        C1387b r02 = this.f1091a;
        r02.getClass();
        return S0.r.f(r22, r02);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return this.f1091a.b() * r22;
    }

    @Override // n0.InterfaceC1389d
    public final C1278f w() {
        return this.f1091a.f13598b;
    }

    @Override // n0.InterfaceC1389d
    public final void x(long r8, float r10, long r11, AbstractC1390e r13) {
        this.f1091a.x(r8, r10, r11, r13);
    }

    @Override // Y0.b
    public final float z(long r22) {
        C1387b r02 = this.f1091a;
        r02.getClass();
        return S0.r.e(r22, r02);
    }
}
