package G;

import C.C0110l;
import C.C0118u;
import o5.C1514n;

/* loaded from: classes.dex */
public final class B extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ S0.J f2319a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S0.B f2320b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f2321c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S0.m f2322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W f2323e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S0.v f2324f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ K.O f2325l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j0.n f2326m;

    public B(S0.J r12, S0.B r22, boolean r32, S0.m r42, W r52, S0.v r6, K.O r7, j0.n r8) {
        this.f2319a = r12;
        this.f2320b = r22;
        this.f2321c = r32;
        this.f2322d = r42;
        this.f2323e = r52;
        this.f2324f = r6;
        this.f2325l = r7;
        this.f2326m = r8;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r17) {
        int r12 = 2;
        K0.j r22 = (K0.j) r17;
        S0.J r32 = this.f2319a;
        I5.j[] r42 = K0.t.f3427a;
        K0.u r43 = K0.r.f3423x;
        I5.j[] r52 = K0.t.f3427a;
        I5.j r6 = r52[16];
        r43.a(r22, r32.f6654a);
        S0.B r9 = this.f2320b;
        K0.u r33 = K0.r.f3424y;
        I5.j r44 = r52[17];
        long r122 = r9.f6626b;
        r33.a(r22, new M0.I(r122));
        C1514n r34 = C1514n.f14137a;
        boolean r45 = this.f2321c;
        if (r45 == true) goto L5;
        r22.k(K0.r.f3409i, r34);
    L5:
        K0.u r62 = K0.r.f3400F;
        I5.j r53 = r52[23];
        r62.a(r22, Boolean.valueOf(r45));
        W r14 = this.f2323e;
        K0.t.c(r22, new C0248u(r14, r12));
        if (r45 == false) goto L8;
        C0248u r63 = new C0248u(r14, r22);
        r22.k(K0.i.f3349i, new K0.a(null, r63));
        C0118u r64 = new C0118u(r45, r14, r22, r9);
        r22.k(K0.i.f3352m, new K0.a(null, r64));
    L8:
        S0.v r7 = this.f2324f;
        K.O r11 = this.f2325l;
        A r15 = new A(r7, this.f2321c, r9, r11, r14);
        r22.k(K0.i.f3348h, new K0.a(null, r15));
        S0.m r65 = this.f2322d;
        int r72 = r65.f6696e;
        C0110l r8 = new C0110l(11, r14, r65);
        r22.k(K0.r.f3425z, new S0.l(r72));
        r22.k(K0.i.f3353n, new K0.a(null, r8));
        C0110l r66 = new C0110l(12, r14, this.f2326m);
        r22.k(K0.i.f3343b, new K0.a(null, r66));
        C0253z r67 = new C0253z(r11, 1);
        r22.k(K0.i.f3344c, new K0.a(null, r67));
        if (M0.I.b(r122) == true) goto L13;
        C0253z r68 = new C0253z(r11, 2);
        r22.k(K0.i.f3354o, new K0.a(null, r68));
        if (r45 == false) goto L13;
        C0253z r69 = new C0253z(r11, 3);
        r22.k(K0.i.f3355p, new K0.a(null, r69));
    L13:
        if (r45 == false) goto L15;
        C0253z r46 = new C0253z(r11, 0);
        r22.k(K0.i.f3356q, new K0.a(null, r46));
    L15:
        return r34;
    }
}
