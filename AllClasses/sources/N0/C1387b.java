package n0;

import O5.K;
import Y0.k;
import a.AbstractC0552a;
import android.graphics.Paint;
import android.graphics.Shader;
import k0.AbstractC1241a;
import k0.C1243c;
import k0.C1246f;
import kotlin.jvm.internal.l;
import l0.AbstractC1288p;
import l0.C1278f;
import l0.C1279g;
import l0.C1281i;
import l0.C1284l;
import l0.C1292u;
import l0.L;
import l0.M;
import l0.r;

/* renamed from: n0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1387b implements InterfaceC1389d {

    /* renamed from: a, reason: collision with root package name */
    public final C1386a f13597a;

    /* renamed from: b, reason: collision with root package name */
    public final C1278f f13598b;

    /* renamed from: c, reason: collision with root package name */
    public K f13599c;

    /* renamed from: d, reason: collision with root package name */
    public K f13600d;

    public C1387b() {
        Y0.c r12 = AbstractC1388c.f13601a;
        k r22 = k.f7360a;
        C1391f r32 = new C1391f();
        C1386a r02 = new C1386a();
        r02.f13593a = r12;
        r02.f13594b = r22;
        r02.f13595c = r32;
        r02.f13596d = 0;
        this.f13597a = r02;
        this.f13598b = new C1278f(this);
    }

    public static K a(C1387b r22, long r32, AbstractC1390e r52, int r6) {
        K r23 = r22.g(r52);
        if (C1292u.c(M.c(((Paint) r23.f4658b).getColor()), r32) == true) goto L6;
        r23.h(r32);
    L6:
        if (((Shader) r23.f4659c) == null) goto L9;
        r23.k(null);
    L9:
        if (l.c((C1284l) r23.f4660d, null) == true) goto L12;
        r23.i(null);
    L12:
        if (M.p(r23.f4657a, r6) == true) goto L15;
        r23.g(r6);
    L15:
        if (M.q(((Paint) r23.f4658b).isFilterBitmap() ? 1 : 0, 1) == true) goto L17;
        r23.j(1);
    L17:
        return r23;
    }

    @Override // n0.InterfaceC1389d
    public final void B(long r7, long r9, long r11, int r13) {
        C1392g r02 = C1392g.f13602a;
        r r12 = this.f13597a.f13595c;
        float r22 = C1243c.d(r9);
        float r32 = C1243c.e(r9);
        float r42 = C1243c.d(r9) + C1246f.d(r11);
        float r92 = C1243c.e(r9);
        r12.a(r22, r32, r42, C1246f.b(r11) + r92, a(this, r7, r02, r13));
    }

    @Override // n0.InterfaceC1389d
    public final void D(long r11, float r13, float r14, long r15, long r17, AbstractC1390e r19) {
        r r22 = this.f13597a.f13595c;
        float r32 = C1243c.d(r15);
        float r42 = C1243c.e(r15);
        float r12 = C1243c.d(r15);
        float r52 = C1246f.d(r17) + r12;
        float r16 = C1243c.e(r15);
        r22.n(r32, r42, r52, C1246f.b(r17) + r16, r13, r14, a(this, r11, r19, 3));
    }

    @Override // n0.InterfaceC1389d
    public final void F(C1279g r18, long r19, long r21, long r23, float r25, C1284l r26, int r27) {
        C1392g r22 = C1392g.f13602a;
        this.f13597a.f13595c.l(r18, r19, r21, r23, c(null, r22, r25, r26, 3, r27));
    }

    @Override // Y0.b
    public final /* synthetic */ int G(float r12) {
        return S0.r.c(r12, this);
    }

    @Override // n0.InterfaceC1389d
    public final void K(long r8, long r10, long r12, float r14, int r15) {
        r r13 = this.f13597a.f13595c;
        K r6 = f();
        if (C1292u.c(M.c(((Paint) r6.f4658b).getColor()), r8) == true) goto L6;
        r6.h(r8);
    L6:
        if (((Shader) r6.f4659c) == null) goto L9;
        r6.k(null);
    L9:
        if (l.c((C1284l) r6.f4660d, null) == true) goto L12;
        r6.i(null);
    L12:
        if (M.p(r6.f4657a, 3) == true) goto L14;
        r6.g(3);
    L14:
        Paint r82 = (Paint) r6.f4658b;
        if (r82.getStrokeWidth() == r14) goto L19;
        r6.n(r14);
    L19:
        if (r82.getStrokeMiter() == 4.0f) goto L23;
        ((Paint) r6.f4658b).setStrokeMiter(4.0f);
    L23:
        if (M.r(r6.b(), r15) == true) goto L26;
        r6.l(r15);
    L26:
        if (M.s(r6.c(), 0) == true) goto L29;
        r6.m(0);
    L29:
        if (l.c(null, null) == true) goto L32;
        ((Paint) r6.f4658b).setPathEffect(null);
    L32:
        if (M.q(r82.isFilterBitmap() ? 1 : 0, 1) == true) goto L34;
        r6.j(1);
    L34:
        r13.g(r10, r12, r6);
    }

    @Override // n0.InterfaceC1389d
    public final void L(L r9, AbstractC1288p r10, float r11, AbstractC1390e r12, int r13) {
        this.f13597a.f13595c.d(r9, c(r10, r12, r11, null, r13, 1));
    }

    @Override // n0.InterfaceC1389d
    public final long M() {
        return AbstractC0552a.H(this.f13598b.z());
    }

    @Override // Y0.b
    public final /* synthetic */ long O(long r12) {
        return S0.r.h(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ float Q(long r12) {
        return S0.r.g(r12, this);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return S0.r.i(f0(r32), this);
    }

    @Override // Y0.b
    public final float b() {
        return this.f13597a.f13593a.b();
    }

    public final K c(AbstractC1288p r52, AbstractC1390e r6, float r7, C1284l r8, int r9, int r10) {
        K r62 = g(r6);
        if (r52 == null) goto L6;
        r52.a(r7, this.f13598b.z(), r62);
    L16:
        if (l.c((C1284l) r62.f4660d, r8) == true) goto L19;
        r62.i(r8);
    L19:
        if (M.p(r62.f4657a, r9) == true) goto L22;
        r62.g(r9);
    L22:
        if (M.q(((Paint) r62.f4658b).isFilterBitmap() ? 1 : 0, r10) == true) goto L24;
        r62.j(r10);
    L24:
        return r62;
    L6:
        if (((Shader) r62.f4659c) == null) goto L8;
        r62.k(null);
    L8:
        long r02 = M.c(((Paint) r62.f4658b).getColor());
        long r22 = C1292u.f13066b;
        if (C1292u.c(r02, r22) == true) goto L12;
        r62.h(r22);
    L12:
        if ((((Paint) r62.f4658b).getAlpha() / 255.0f) == r7) goto L16;
        r62.f(r7);
        goto L16
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return r22 / b();
    }

    public final void d(C1279g r9, C1284l r10) {
        C1392g r22 = C1392g.f13602a;
        this.f13597a.f13595c.r(r9, c(null, r22, 1.0f, r10, 3, 1));
    }

    @Override // n0.InterfaceC1389d
    public final long e() {
        return this.f13598b.z();
    }

    public final K f() {
        K r02 = this.f13600d;
        if (r02 != null) goto L6;
        K r03 = M.g();
        r03.o(1);
        this.f13600d = r03;
        return r03;
    L6:
        return r02;
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / b();
    }

    public final K g(AbstractC1390e r52) {
        if (l.c(r52, C1392g.f13602a) == false) goto L8;
        K r53 = this.f13599c;
        if (r53 != null) goto L30;
        K r54 = M.g();
        r54.o(0);
        this.f13599c = r54;
        return r54;
    L30:
        return r53;
    L8:
        if ((r52 instanceof C1393h) == false) goto L29;
        K r02 = f();
        Paint r12 = (Paint) r02.f4658b;
        float r22 = r12.getStrokeWidth();
        C1393h r55 = (C1393h) r52;
        float r32 = r55.f13603a;
        if (r22 == r32) goto L13;
        r02.n(r32);
    L13:
        int r23 = r02.b();
        int r33 = r55.f13605c;
        if (M.r(r23, r33) == true) goto L16;
        r02.l(r33);
    L16:
        float r13 = r12.getStrokeMiter();
        float r24 = r55.f13604b;
        if (r13 == r24) goto L20;
        ((Paint) r02.f4658b).setStrokeMiter(r24);
    L20:
        int r14 = r02.c();
        int r56 = r55.f13606d;
        if (M.s(r14, r56) == true) goto L24;
        r02.m(r56);
    L24:
        if (l.c(null, null) == true) goto L27;
        ((Paint) r02.f4658b).setPathEffect(null);
    L27:
        return r02;
    L29:
        throw new I0.f();
    }

    @Override // n0.InterfaceC1389d
    public final k getLayoutDirection() {
        return this.f13597a.f13594b;
    }

    @Override // n0.InterfaceC1389d
    public final void h0(C1281i r32, long r42, AbstractC1390e r6) {
        this.f13597a.f13595c.d(r32, a(this, r42, r6, 3));
    }

    @Override // Y0.b
    public final float n() {
        return this.f13597a.f13593a.n();
    }

    @Override // n0.InterfaceC1389d
    public final void r(long r7, long r9, long r11, long r13) {
        C1392g r02 = C1392g.f13602a;
        r r12 = this.f13597a.f13595c;
        float r22 = C1243c.d(r9);
        float r32 = C1243c.e(r9);
        float r42 = C1243c.d(r9) + C1246f.d(r11);
        float r92 = C1243c.e(r9);
        r12.f(r22, r32, r42, C1246f.b(r11) + r92, AbstractC1241a.b(r13), AbstractC1241a.c(r13), a(this, r7, r02, 3));
    }

    @Override // Y0.b
    public final /* synthetic */ long s(long r12) {
        return S0.r.f(r12, this);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return b() * r22;
    }

    @Override // n0.InterfaceC1389d
    public final C1278f w() {
        return this.f13598b;
    }

    @Override // n0.InterfaceC1389d
    public final void x(long r32, float r52, long r6, AbstractC1390e r8) {
        this.f13597a.f13595c.o(r52, r6, a(this, r32, r8, 3));
    }

    @Override // Y0.b
    public final /* synthetic */ float z(long r12) {
        return S0.r.e(r12, this);
    }
}
