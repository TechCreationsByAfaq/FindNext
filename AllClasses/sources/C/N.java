package C;

import A.C0016j;
import B.C0035d;
import B.C0038g;
import B.C0045n;
import S.C0459a0;
import S.C0461b0;
import S.C0464d;
import S.C0467e0;
import S.X;
import a.AbstractC0552a;
import c0.AbstractC0782g;
import d4.AbstractC0984a;
import k0.C1243c;
import o5.C1514n;
import p5.AbstractC1545k;
import t5.EnumC1740a;
import u.AbstractC1751d;
import u.InterfaceC1759l;
import u.l0;
import u5.AbstractC1783c;
import u5.AbstractC1789i;
import v.f0;
import x.C1897p;
import x.EnumC1865P;
import x.InterfaceC1890l0;

/* loaded from: classes.dex */
public abstract class N implements InterfaceC1890l0 {

    /* renamed from: A, reason: collision with root package name */
    public final B.x f745A;

    /* renamed from: B, reason: collision with root package name */
    public final X f746B;

    /* renamed from: C, reason: collision with root package name */
    public final X f747C;

    /* renamed from: D, reason: collision with root package name */
    public final C0467e0 f748D;

    /* renamed from: E, reason: collision with root package name */
    public final C0467e0 f749E;

    /* renamed from: F, reason: collision with root package name */
    public final C0467e0 f750F;

    /* renamed from: G, reason: collision with root package name */
    public final C0467e0 f751G;

    /* renamed from: a, reason: collision with root package name */
    public final C0467e0 f752a;

    /* renamed from: b, reason: collision with root package name */
    public final y f753b;

    /* renamed from: c, reason: collision with root package name */
    public final G f754c;

    /* renamed from: d, reason: collision with root package name */
    public int f755d;

    /* renamed from: e, reason: collision with root package name */
    public int f756e;

    /* renamed from: f, reason: collision with root package name */
    public long f757f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public float f758h;

    /* renamed from: i, reason: collision with root package name */
    public float f759i;
    public final C1897p j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f760k;

    /* renamed from: l, reason: collision with root package name */
    public int f761l;

    /* renamed from: m, reason: collision with root package name */
    public B.y f762m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f763n;

    /* renamed from: o, reason: collision with root package name */
    public final C0467e0 f764o;

    /* renamed from: p, reason: collision with root package name */
    public Y0.b f765p;

    /* renamed from: q, reason: collision with root package name */
    public final z.j f766q;

    /* renamed from: r, reason: collision with root package name */
    public final C0461b0 f767r;

    /* renamed from: s, reason: collision with root package name */
    public final C0461b0 f768s;

    /* renamed from: t, reason: collision with root package name */
    public final S.C f769t;

    /* renamed from: u, reason: collision with root package name */
    public final B.z f770u;

    /* renamed from: v, reason: collision with root package name */
    public final L3.c f771v;

    /* renamed from: w, reason: collision with root package name */
    public final C0035d f772w;

    /* renamed from: x, reason: collision with root package name */
    public final C0467e0 f773x;

    /* renamed from: y, reason: collision with root package name */
    public final J f774y;

    /* renamed from: z, reason: collision with root package name */
    public long f775z;

    public N(int r52, float r6) {
        double r02 = r6;
        if ((-0.5d) > r02) goto L9;
        if (r02 > 0.5d) goto L9;
        C1243c r03 = new C1243c(0);
        S.Q r12 = S.Q.f6396f;
        this.f752a = C0464d.M(r03, r12);
        this.f753b = new y(this, 0);
        this.f754c = new G(r52, r6, this);
        this.f755d = r52;
        this.f757f = Long.MAX_VALUE;
        this.j = new C1897p(new C0045n(this, 3));
        this.f760k = true;
        this.f761l = -1;
        E r04 = S.f784b;
        S.Q r22 = S.Q.f6393c;
        this.f764o = C0464d.M(r04, r22);
        this.f765p = S.f785c;
        this.f766q = new z.j();
        this.f767r = C0464d.L(-1);
        this.f768s = C0464d.L(r52);
        this.f769t = C0464d.F(new M(this, 0), r12);
        C0464d.F(new M(this, 1), r12);
        this.f770u = new B.z();
        this.f771v = new L3.c(1);
        this.f772w = new C0035d();
        this.f773x = C0464d.M(null, r12);
        this.f774y = new J(this);
        this.f775z = AbstractC0552a.l(0, 0, 15);
        this.f745A = new B.x();
        C1514n r53 = C1514n.f14137a;
        this.f746B = C0464d.M(r53, r22);
        this.f747C = C0464d.M(r53, r22);
        Boolean r54 = Boolean.FALSE;
        this.f748D = C0464d.M(r54, r12);
        this.f749E = C0464d.M(r54, r12);
        this.f750F = C0464d.M(r54, r12);
        this.f751G = C0464d.M(r54, r12);
        return;
    L9:
        throw new IllegalArgumentException(("currentPageOffsetFraction " + r6 + " is not within the range -0.5 to 0.5").toString());
    }

    public static /* synthetic */ Object g(C0102d r02, int r12, l0 r22, AbstractC1789i r32, int r42) {
        InterfaceC1759l r23 = r22;
        if ((r42 & 4) == 0) goto L6;
        r23 = AbstractC1751d.n(7, null);
    L6:
        return r02.f(r12, r23, r32);
    }

    public static Object r(N r6, f0 r7, B5.e r8, AbstractC1783c r9) {
        if ((r9 instanceof K) == false) goto L7;
        K r02 = (K) r9;
        int r12 = r02.f739f;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f739f = r12 - Integer.MIN_VALUE;
    L8:
        Object r92 = r02.f737d;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f739f;
        C1514n r32 = C1514n.f14137a;
        if (r22 == 0) goto L16;
        if (r22 == 1) goto L15;
        if (r22 != 2) goto L14;
        r6 = r02.f734a;
        K2.h.R(r92);
    L28:
        r6.f767r.g(-1);
        return r32;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r8 = r02.f736c;
        r7 = r02.f735b;
        r6 = r02.f734a;
        K2.h.R(r92);
    L23:
        if (r6.j.b() == true) goto L25;
        int r93 = r6.j();
        r6.f768s.g(r93);
    L25:
        r02.f734a = r6;
        r02.f735b = null;
        r02.f736c = null;
        r02.f739f = 2;
        if (r6.j.e(r7, r8, r02) != r13) goto L28;
        return r13;
    L16:
        K2.h.R(r92);
        r02.f734a = r6;
        r02.f735b = r7;
        r02.f736c = r8;
        r02.f739f = 1;
        Object r94 = r6.f772w.j(r02);
        if (r94 == r13) goto L20;
        r94 = r32;
    L20:
        if (r94 != r13) goto L23;
        return r13;
    L7:
        r02 = new K(r6, r9);
        goto L8
    }

    @Override // x.InterfaceC1890l0
    public final boolean a() {
        return ((Boolean) this.f749E.getValue()).booleanValue();
    }

    @Override // x.InterfaceC1890l0
    public final boolean b() {
        return this.j.b();
    }

    @Override // x.InterfaceC1890l0
    public final boolean c() {
        return ((Boolean) this.f748D.getValue()).booleanValue();
    }

    @Override // x.InterfaceC1890l0
    public final float d(float r22) {
        return this.j.d(r22);
    }

    @Override // x.InterfaceC1890l0
    public final Object e(f0 r12, B5.e r22, AbstractC1783c r32) {
        return r(this, r12, r22, r32);
    }

    public final Object f(int r17, InterfaceC1759l r18, AbstractC1783c r19) {
        int r12 = r17;
        if ((r19 instanceof I) == false) goto L7;
        I r32 = (I) r19;
        int r42 = r32.f732f;
        if ((r42 & Integer.MIN_VALUE) == 0) goto L7;
        r32.f732f = r42 - Integer.MIN_VALUE;
    L8:
        Object r22 = r32.f730d;
        EnumC1740a r43 = EnumC1740a.f15587a;
        int r52 = r32.f732f;
        C1514n r6 = C1514n.f14137a;
        if (r52 == 0) goto L16;
        if (r52 == 1) goto L15;
        if (r52 != 2) goto L14;
        K2.h.R(r22);
    L44:
        return r6;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r12 = r32.f729c;
        InterfaceC1759l r53 = r32.f728b;
        N r9 = r32.f727a;
        K2.h.R(r22);
        InterfaceC1759l r14 = r53;
    L31:
        double r10 = 0.0f;
        if ((-0.5d) > r10) goto L46;
        if (r10 > 0.5d) goto L46;
        C0016j r102 = new C0016j(r9, 4);
        r32.f727a = null;
        r32.f728b = null;
        r32.f732f = 2;
        float r13 = S.f783a;
        y r23 = r9.f753b;
        Object r15 = ((N) r23.f877b).e(f0.f16000a, new Q(r102, r9.i(r12), r23, 0.0f * r9.n(), r14, null), r32);
        if (r15 == r43) goto L39;
        r15 = r6;
    L39:
        if (r15 == r43) goto L42;
        r15 = r6;
    L42:
        if (r15 != r43) goto L44;
        return r43;
    L46:
        throw new IllegalArgumentException(("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5").toString());
    L16:
        K2.h.R(r22);
        if (r12 != j()) goto L22;
        if (((C0459a0) this.f754c.f725e).f() != 0.0f) goto L22;
    L23:
        return r6;
    L22:
        if (l() == 0) goto L23;
        r32.f727a = this;
        r32.f728b = r18;
        r32.f729c = r12;
        r32.f732f = 1;
        Object r54 = this.f772w.j(r32);
        if (r54 == r43) goto L28;
        r54 = r6;
    L28:
        if (r54 != r43) goto L30;
        return r43;
    L30:
        r9 = this;
        r14 = r18;
    L7:
        r32 = new I(this, r19);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final void h(E r9, boolean r10) {
        G r02 = this.f754c;
        boolean r22 = true;
        B5.c r32 = null;
        if (r10 == false) goto L5;
        ((C0459a0) r02.f725e).g(r9.j);
    L35:
        this.f764o.setValue(r9);
        this.f748D.setValue(Boolean.valueOf(r9.f714l));
        C0112n r102 = r9.f711h;
        if (r102 == null) goto L38;
        int r03 = r102.f834a;
    L39:
        if (r03 == 0) goto L41;
    L44:
        this.f749E.setValue(Boolean.valueOf(r22));
        if (r102 == null) goto L47;
        this.f755d = r102.f834a;
    L47:
        this.f756e = r9.f713k;
        AbstractC0782g r103 = c0.r.c();
        if (r103 == null) goto L50;
        r32 = r103.f();
    L50:
        AbstractC0782g r04 = c0.r.d(r103);
    L59:
        th = move-exception;
        c0.r.g(r103, r04, r32);
        throw th;
    L52:
        if (Math.abs(this.f759i) > 0.5f) goto L54;
    L61:
        c0.r.g(r103, r04, r32);
        this.f757f = S.a(r9, l());
        l();
        EnumC1865P r104 = EnumC1865P.f16472b;
        EnumC1865P r05 = r9.f709e;
        long r23 = r9.a();
        if (r05 != r104) goto L65;
        long r24 = r23 >> 32;
    L64:
        int r105 = (int) r24;
        r9.f715m.getClass();
        this.g = AbstractC0984a.w(0, 0, r105);
        return;
    L65:
        r24 = r23 & 4294967295L;
        goto L64
    L54:
        if (this.f760k == false) goto L61;
        if (p(this.f759i) == false) goto L61;
        q(this.f759i, r9);     // Catch: Throwable -> L59
        goto L61
    L41:
        if (r9.f713k != 0) goto L44;
        r22 = false;
        goto L44
    L38:
        r03 = 0;
        goto L39
    L5:
        r02.getClass();
        C0112n r106 = r9.f712i;
        if (r106 == null) goto L8;
        Object r42 = r106.f837d;
    L9:
        r02.f726f = r42;
        boolean r43 = r02.f722b;
        ?? r52 = r9.f705a;
        if (r43 == false) goto L12;
    L13:
        r02.f722b = true;
        if (r106 == null) goto L16;
        int r107 = r106.f834a;
    L17:
        float r44 = r9.j;
        ((C0461b0) r02.f724d).g(r107);
        B.v r6 = (B.v) r02.g;
        if (r107 == r6.f384b) goto L20;
        r6.f384b = r107;
        int r108 = (r107 / 30) * 30;
        r6.f383a.setValue(AbstractC0984a.X(Math.max(r108 - 100, 0), r108 + 130));
    L20:
        ((C0459a0) r02.f725e).g(r44);
    L22:
        if (this.f761l == (-1)) goto L35;
        if (r52.isEmpty() == true) goto L35;
        if (this.f763n == false) goto L28;
        int r109 = ((C0112n) AbstractC1545k.A0(r52)).f834a + 1;
    L30:
        if (this.f761l == r109) goto L35;
        this.f761l = -1;
        B.y r1010 = this.f762m;
        if (r1010 == null) goto L34;
        r1010.cancel();
    L34:
        this.f762m = null;
        goto L35
    L28:
        r109 = ((C0112n) AbstractC1545k.u0(r52)).f834a - 1;
        goto L30
    L16:
        r107 = 0;
        goto L17
    L12:
        if (r52.isEmpty() == true) goto L22;
    L8:
        r42 = null;
        goto L9
    }

    public final int i(int r32) {
        if (l() > 0) goto L5;
        return 0;
    L5:
        return AbstractC0984a.w(r32, 0, l() - 1);
    }

    public final int j() {
        return ((C0461b0) this.f754c.f724d).f();
    }

    public final E k() {
        return (E) this.f764o.getValue();
    }

    public abstract int l();

    public final int m() {
        return ((E) this.f764o.getValue()).f706b;
    }

    public final int n() {
        int r02 = m();
        return ((E) this.f764o.getValue()).f707c + r02;
    }

    public final long o() {
        return ((C1243c) this.f752a.getValue()).f12873a;
    }

    public final boolean p(float r32) {
        if (k().f709e != EnumC1865P.f16471a) goto L8;
        if (Math.signum(r32) != Math.signum(-C1243c.e(o()))) goto L11;
    L14:
        return true;
    L11:
        if (((int) C1243c.d(o())) == 0) goto L13;
    L15:
        return false;
    L13:
        if (((int) C1243c.e(o())) != 0) goto L15;
    L8:
        if (Math.signum(r32) != Math.signum(-C1243c.d(o()))) goto L11;
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final void q(float r12, E r13) {
        if (this.f760k == true) goto L5;
        return;
    L5:
        ?? r02 = r13.f705a;
        if (r02.isEmpty() == false) goto L8;
        return;
    L8:
        if (r12 <= 0.0f) goto L10;
        boolean r14 = true;
    L11:
        if (r14 == false) goto L14;
        int r32 = ((C0112n) AbstractC1545k.A0(r02)).f834a + 1;
    L13:
        int r6 = r32;
        if (r6 >= 0) goto L17;
        return;
    L17:
        if (r6 < l()) goto L19;
        return;
    L19:
        if (r6 != this.f761l) goto L21;
    L30:
        if (r14 == false) goto L36;
        C0112n r03 = (C0112n) AbstractC1545k.A0(r02);
        int r15 = r13.f706b + r13.f707c;
        if (((r03.f843l + r15) - r13.g) >= r12) goto L45;
        B.y r122 = this.f762m;
        if (r122 == null) goto L46;
        r122.a();
        return;
    L46:
        return;
    L45:
        return;
    L36:
        int r04 = ((C0112n) AbstractC1545k.u0(r02)).f843l;
        if ((r13.f710f - r04) >= (-r12)) goto L48;
        B.y r123 = this.f762m;
        if (r123 == null) goto L49;
        r123.a();
        return;
    L49:
        return;
    L48:
        return;
    L21:
        if (this.f763n == r14) goto L25;
        B.y r22 = this.f762m;
        if (r22 == null) goto L25;
        r22.cancel();
    L25:
        this.f763n = r14;
        this.f761l = r6;
        long r7 = this.f775z;
        B.z r23 = this.f770u;
        B.O r33 = r23.f393b;
        if (r33 == null) goto L28;
        B.N r10 = new B.N(r33, r6, r7, r23.f392a);
        ((B.Q) r33.f320d).d(r10);
        C0038g r102 = r10;
    L29:
        this.f762m = r102;
        goto L30
    L28:
        r102 = C0038g.f340a;
        goto L29
    L14:
        r32 = ((C0112n) AbstractC1545k.u0(r02)).f834a - 1;
        goto L13
    L10:
        r14 = false;
        goto L11
    }
}
