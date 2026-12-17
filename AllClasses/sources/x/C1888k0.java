package x;

import A.C0016j;
import D0.AbstractC0124f;
import D0.AbstractC0132n;
import D0.InterfaceC0130l;
import android.view.KeyEvent;
import i0.C1180c;
import j0.InterfaceC1220i;
import j0.InterfaceC1223l;
import k0.C1243c;
import o5.C1514n;
import t5.EnumC1740a;
import u.C1770x;
import u5.AbstractC1783c;
import v.AbstractC1812s;
import v0.C1820a;
import x0.AbstractC1925n;
import x0.C1911A;
import x0.C1918g;
import x0.C1927p;
import x0.EnumC1919h;
import z.C1981a;
import z.C1982b;

/* renamed from: x.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1888k0 extends AbstractC0132n implements D0.f0, InterfaceC1223l, v0.d, D0.q0, D0.o0, InterfaceC0130l {

    /* renamed from: A, reason: collision with root package name */
    public boolean f16578A;

    /* renamed from: B, reason: collision with root package name */
    public C1911A f16579B;

    /* renamed from: C, reason: collision with root package name */
    public v.m0 f16580C;

    /* renamed from: D, reason: collision with root package name */
    public C.U f16581D;

    /* renamed from: E, reason: collision with root package name */
    public final w0.d f16582E;

    /* renamed from: F, reason: collision with root package name */
    public final V f16583F;

    /* renamed from: G, reason: collision with root package name */
    public final c5.p0 f16584G;

    /* renamed from: H, reason: collision with root package name */
    public final C1903s0 f16585H;

    /* renamed from: I, reason: collision with root package name */
    public final R1.b f16586I;

    /* renamed from: J, reason: collision with root package name */
    public final C1887k f16587J;

    /* renamed from: K, reason: collision with root package name */
    public C1867a f16588K;
    public C0016j L;
    public C1886j0 M;

    /* renamed from: u, reason: collision with root package name */
    public EnumC1865P f16589u;

    /* renamed from: v, reason: collision with root package name */
    public C1875e f16590v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f16591w;

    /* renamed from: x, reason: collision with root package name */
    public z.j f16592x;

    /* renamed from: y, reason: collision with root package name */
    public N5.c f16593y;

    /* renamed from: z, reason: collision with root package name */
    public C1982b f16594z;

    public C1888k0(C.U r13, v.m0 r14, InterfaceC1873d r15, EnumC1865P r16, InterfaceC1890l0 r17, z.j r18, boolean r19, boolean r20) {
        C1875e r12 = C1875e.f16532c;
        this.f16589u = r16;
        this.f16590v = r12;
        this.f16591w = r19;
        this.f16592x = r18;
        this.f16580C = r14;
        this.f16581D = r13;
        w0.d r10 = new w0.d();
        this.f16582E = r10;
        V r110 = new V();
        r110.f16505s = r19;
        u0(r110);
        this.f16583F = r110;
        c5.p0 r111 = new c5.p0(new C1770x(new C2.f(androidx.compose.foundation.gestures.a.f8964c)));
        this.f16584G = r111;
        v.m0 r32 = this.f16580C;
        InterfaceC1862M r22 = this.f16581D;
        if (r22 != null) goto L5;
        InterfaceC1862M r42 = r111;
    L6:
        C1903s0 r11 = new C1903s0(r17, r32, r42, r16, r20, r10);
        this.f16585H = r11;
        R1.b r112 = new R1.b(r11, r19);
        this.f16586I = r112;
        C1887k r23 = new C1887k(r16, r11, r20, r15);
        u0(r23);
        this.f16587J = r23;
        u0(new w0.g(r112, r10));
        u0(new j0.r());
        D.i r113 = new D.i();
        r113.f1040s = r23;
        u0(r113);
        C1180c r24 = new C1180c(this, 12);
        v.P r114 = new v.P();
        r114.f15943s = r24;
        u0(r114);
        return;
    L5:
        r42 = r22;
        goto L6
    }

    public static final Object x0(C1888k0 r6, AbstractC1783c r7) {
        r6.getClass();
        if ((r7 instanceof C1855F) == false) goto L7;
        C1855F r02 = (C1855F) r7;
        int r12 = r02.f16408d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16408d = r12 - Integer.MIN_VALUE;
    L8:
        Object r72 = r02.f16406b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16408d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r6 = r02.f16405a;
        K2.h.R(r72);
    L21:
        r6.f16594z = null;
    L22:
        L5.F.x(r6.f16582E.c(), null, new C1874d0(r6, 0, null), 3);
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r72);
        C1982b r73 = r6.f16594z;
        if (r73 == null) goto L22;
        z.j r23 = r6.f16592x;
        if (r23 == null) goto L21;
        C1981a r52 = new C1981a(r73);
        r02.f16405a = r6;
        r02.f16408d = 1;
        if (r23.a(r52, r02) != r13) goto L21;
        return r13;
    L7:
        r02 = new C1855F(r6, r7);
        goto L8
    }

    public static final Object y0(C1888k0 r6, C1902s r7, AbstractC1783c r8) {
        r6.getClass();
        if ((r8 instanceof C1856G) == false) goto L7;
        C1856G r02 = (C1856G) r8;
        int r12 = r02.f16415f;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16415f = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f16413d;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16415f;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        C1982b r62 = r02.f16412c;
        r7 = r02.f16411b;
        C1888k0 r03 = r02.f16410a;
        K2.h.R(r82);
    L29:
        C1982b r83 = r62;
        r6 = r03;
    L30:
        r6.f16594z = r83;
        long r63 = r7.f16641a;
        return C1514n.f14137a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r7 = r02.f16411b;
        r6 = r02.f16410a;
        K2.h.R(r82);
    L23:
        r83 = new C1982b();
        z.j r23 = r6.f16592x;
        if (r23 == null) goto L30;
        r02.f16410a = r6;
        r02.f16411b = r7;
        r02.f16412c = r83;
        r02.f16415f = 2;
        if (r23.a(r83, r02) == r13) goto L33;
        r03 = r6;
        r62 = r83;
        goto L29
    L33:
        return r13;
    L16:
        K2.h.R(r82);
        C1982b r84 = r6.f16594z;
        if (r84 == null) goto L23;
        z.j r24 = r6.f16592x;
        if (r24 == null) goto L23;
        C1981a r52 = new C1981a(r84);
        r02.f16410a = r6;
        r02.f16411b = r7;
        r02.f16415f = 1;
        if (r24.a(r52, r02) != r13) goto L23;
        return r13;
    L7:
        r02 = new C1856G(r6, r8);
        goto L8
    }

    public static final Object z0(C1888k0 r6, C1904t r7, AbstractC1783c r8) {
        r6.getClass();
        if ((r8 instanceof C1857H) == false) goto L7;
        C1857H r02 = (C1857H) r8;
        int r12 = r02.f16421e;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16421e = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f16419c;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16421e;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r7 = r02.f16418b;
        r6 = r02.f16417a;
        K2.h.R(r82);
    L21:
        r6.f16594z = null;
    L22:
        long r72 = r7.f16650a;
        L5.F.x(r6.f16582E.c(), null, new C1874d0(r6, r72, null), 3);
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r82);
        C1982b r83 = r6.f16594z;
        if (r83 == null) goto L22;
        z.j r23 = r6.f16592x;
        if (r23 == null) goto L21;
        z.c r52 = new z.c(r83);
        r02.f16417a = r6;
        r02.f16418b = r7;
        r02.f16421e = 1;
        if (r23.a(r52, r02) != r13) goto L21;
        return r13;
    L7:
        r02 = new C1857H(r6, r8);
        goto L8
    }

    @Override // D0.f0
    public final void A() {
        AbstractC0124f.s(this, new C1853D(this, 2));
    }

    public final void A0() {
        C1982b r02 = this.f16594z;
        if (r02 == null) goto L9;
        z.j r12 = this.f16592x;
        if (r12 == null) goto L7;
        r12.b(new C1981a(r02));
    L7:
        this.f16594z = null;
        return;
    }

    @Override // v0.d
    public final boolean J(KeyEvent r9) {
        boolean r12 = false;
        if (this.f16591w == true) goto L5;
        return false;
    L5:
        if (C1820a.a(v0.c.O(r9), C1820a.f16118l) == true) goto L9;
        if (C1820a.a(AbstractC1812s.a(r9.getKeyCode()), C1820a.f16117k) == true) goto L9;
        return false;
    L9:
        if (u4.c.o(v0.c.U(r9), 2) == true) goto L11;
        return false;
    L11:
        if (r9.isCtrlPressed() == false) goto L13;
        return false;
    L13:
        if (this.f16585H.f16645d != EnumC1865P.f16471a) goto L15;
        r12 = true;
    L15:
        C1887k r22 = this.f16587J;
        if (r12 == false) goto L22;
        int r13 = (int) (r22.f16568A & 4294967295L);
        if (C1820a.a(AbstractC1812s.a(r9.getKeyCode()), C1820a.f16117k) == false) goto L20;
        float r92 = r13;
    L21:
        long r02 = I2.b.j(0.0f, r92);
    L27:
        L5.F.x(i0(), null, new C1878f0(this, r02, null), 3);
        return true;
    L20:
        r92 = -r13;
        goto L21
    L22:
        int r14 = (int) (r22.f16568A >> 32);
        if (C1820a.a(AbstractC1812s.a(r9.getKeyCode()), C1820a.f16117k) == false) goto L25;
        float r93 = r14;
    L26:
        r02 = I2.b.j(r93, 0.0f);
        goto L27
    L25:
        r93 = -r14;
        goto L26
    }

    @Override // D0.o0
    public final /* synthetic */ boolean N() {
        return false;
    }

    @Override // D0.o0
    public final void P() {
        S();
    }

    @Override // j0.InterfaceC1223l
    public final void R(InterfaceC1220i r22) {
        r22.c(false);
    }

    @Override // D0.o0
    public final void S() {
        C1911A r02 = this.f16579B;
        if (r02 == null) goto L6;
        r02.S();
        return;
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
        if (this.f16591w == true) goto L5;
    L9:
        C0016j r02 = this.L;
        if (r02 == null) goto L12;
        I5.j[] r22 = K0.t.f3427a;
        r52.k(K0.i.f3345d, new K0.a(null, r02));
    L12:
        C1886j0 r03 = this.M;
        if (r03 == null) goto L16;
        I5.j[] r12 = K0.t.f3427a;
        r52.k(K0.i.f3346e, r03);
        return;
    L16:
        return;
    L5:
        if (this.L != null) goto L7;
    L8:
        this.L = new C0016j(this, 19);
        this.M = new C1886j0(this, null);
        goto L9
    L7:
        if (this.M != null) goto L9;
        goto L8
    }

    @Override // D0.o0
    public final /* synthetic */ void b0() {
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // D0.o0
    public final void k() {
        S();
    }

    @Override // v0.d
    public final boolean l(KeyEvent r12) {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, java.util.List] */
    @Override // D0.o0
    public final void m(C1918g r10, EnumC1919h r11, long r12) {
        ?? r02 = r10.f16734a;
        int r13 = r02.size();
        int r22 = 0;
        int r32 = 0;
    L4:
        if (r32 >= r13) goto L17;
        if (((Boolean) this.f16590v.invoke((C1927p) r02.get(r32))).booleanValue() == true) goto L8;
        r32 = r32 + 1;
        goto L4
    L8:
        if (this.f16591w == true) goto L10;
    L12:
        C1911A r03 = this.f16579B;
        if (r03 == null) goto L17;
        r03.m(r10, r11, r12);
        goto L17
    L10:
        if (this.f16579B != null) goto L12;
        C1854E r04 = new C1854E(this, null);
        C1918g r14 = x0.v.f16778a;
        C1911A r15 = new C1911A(null, null, r04);
        u0(r15);
        this.f16579B = r15;
    L17:
        if (r11 == EnumC1919h.f16739b) goto L19;
        return;
    L19:
        if (AbstractC1925n.d(r10.f16737d, 6) == false) goto L40;
        ?? r102 = r10.f16734a;
        int r112 = r102.size();
        int r122 = 0;
    L21:
        if (r122 >= r112) goto L26;
        if (((C1927p) r102.get(r122)).b() == true) goto L41;
        r122 = r122 + 1;
        goto L21
    L41:
        return;
    L26:
        kotlin.jvm.internal.l.d(this.f16588K);
        Y0.b r113 = AbstractC0124f.v(this).f1079w;
        C1243c r123 = new C1243c(0);
        int r132 = r102.size();
        int r05 = 0;
    L27:
        long r52 = r123.f12873a;
        if (r05 >= r132) goto L30;
        r123 = new C1243c(C1243c.i(r52, ((C1927p) r102.get(r05)).j));
        r05 = r05 + 1;
        goto L27
    L30:
        L5.F.x(i0(), null, new C1882h0(this, C1243c.j(-r113.t(64), r52), null), 3);
        int r114 = r102.size();
    L31:
        if (r22 >= r114) goto L42;
        ((C1927p) r102.get(r22)).a();
        r22 = r22 + 1;
        goto L31
    L42:
        return;
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        AbstractC0124f.s(this, new C1853D(this, 2));
        this.f16588K = C1867a.f16510a;
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        this.f16578A = false;
        A0();
    }
}
