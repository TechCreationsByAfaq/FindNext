package Q;

import M0.B;
import M0.C0330i;
import M0.D;
import M0.J;
import S.C0488p;
import d4.AbstractC0984a;
import l0.AbstractC1288p;
import l0.C1292u;
import l0.M;
import l0.P;
import l0.Q;
import l0.U;
import n0.AbstractC1390e;
import o5.C1514n;
import u.c0;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f5688a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f5689b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f5690c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f5691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0.a f5692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f5693f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ c0 f5694l;

    public k(J r12, J r22, float r32, c0 r42, a0.a r52, boolean r6, c0 r7) {
        this.f5688a = r12;
        this.f5689b = r22;
        this.f5690c = r32;
        this.f5691d = r42;
        this.f5692e = r52;
        this.f5693f = r6;
        this.f5694l = r7;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r39, Object r40) {
        C0488p r52 = (C0488p) r39;
        if ((((Number) r40).intValue() & 3) == 2) goto L5;
    L8:
        J r12 = this.f5688a;
        J r22 = this.f5689b;
        X0.n r32 = D.f3691d;
        B r33 = r12.f3716a;
        X0.n r42 = r33.f3673a;
        B r7 = r22.f3716a;
        X0.n r8 = r7.f3673a;
        boolean r9 = r42 instanceof X0.b;
        X0.n r10 = X0.l.f7278a;
        float r11 = this.f5690c;
        if (r9 == false) goto L11;
    L16:
        if (r9 == true) goto L18;
    L32:
        r10 = (X0.n) D.b(r11, r42, r8);
    L15:
        X0.n r13 = r10;
        R0.o r19 = (R0.o) D.b(r11, r33.f3678f, r7.f3678f);
        long r14 = D.c(r33.f3674b, r7.f3674b, r11);
        R0.k r43 = r33.f3675c;
        if (r43 != null) goto L36;
        r43 = R0.k.f6245c;
    L36:
        R0.k r82 = r7.f3675c;
        if (r82 != null) goto L39;
        r82 = R0.k.f6245c;
    L39:
        R0.k r83 = new R0.k(AbstractC0984a.w(D5.b.H(r11, r43.f6251a, r82.f6251a), 1, 1000));
        R0.i r17 = (R0.i) D.b(r11, r33.f3676d, r7.f3676d);
        R0.j r18 = (R0.j) D.b(r11, r33.f3677e, r7.f3677e);
        String r20 = (String) D.b(r11, r33.g, r7.g);
        long r21 = D.c(r33.f3679h, r7.f3679h, r11);
        float r44 = 0.0f;
        X0.a r53 = r33.f3680i;
        if (r53 == null) goto L42;
        float r54 = r53.f7256a;
    L43:
        X0.a r92 = r7.f3680i;
        if (r92 == null) goto L46;
        r44 = r92.f7256a;
    L46:
        float r45 = D5.b.G(r54, r44, r11);
        X0.o r55 = X0.o.f7281c;
        X0.o r93 = r33.j;
        if (r93 != null) goto L49;
        r93 = r55;
    L49:
        X0.o r102 = r7.j;
        if (r102 == null) goto L53;
        r55 = r102;
    L53:
        X0.o r103 = new X0.o(D5.b.G(r93.f7282a, r55.f7282a, r11), D5.b.G(r93.f7283b, r55.f7283b, r11));
        T0.b r25 = (T0.b) D.b(r11, r33.f3681k, r7.f3681k);
        long r26 = M.v(r33.f3682l, r7.f3682l, r11);
        X0.j r28 = (X0.j) D.b(r11, r33.f3683m, r7.f3683m);
        Q r02 = r33.f3684n;
        if (r02 != null) goto L56;
        r02 = new Q();
    L56:
        Q r15 = r7.f3684n;
        if (r15 != null) goto L59;
        r15 = new Q();
    L59:
        long r30 = M.v(r02.f13019a, r15.f13019a, r11);
        long r94 = r02.f13020b;
        float r142 = Float.intBitsToFloat((int) (r94 >> 32));
        long r6 = r15.f13020b;
        float r23 = D5.b.G(r142, Float.intBitsToFloat((int) (r6 >> 32)), r11);
        float r34 = D5.b.G(Float.intBitsToFloat((int) (r94 & 4294967295L)), Float.intBitsToFloat((int) (r6 & 4294967295L)), r11);
        Q r56 = new Q(r30, (Float.floatToRawIntBits(r23) << 32) | (Float.floatToRawIntBits(r34) & 4294967295L), D5.b.G(r02.f13021c, r15.f13021c, r11));
        M0.v r24 = r33.f3685o;
        if (r24 == null) goto L62;
    L64:
        if (r24 != null) goto L66;
        r24 = M0.v.f3791a;
    L66:
        M0.v r302 = r24;
    L67:
        B r16 = new B(r13, r14, r83, r17, r18, r19, r20, r21, new X0.a(r45), r103, r25, r26, r28, r56, r302, (AbstractC1390e) D.b(r11, r33.f3686p, r7.f3686p));
        int r27 = M0.t.f3788b;
        M0.s r35 = r12.f3717b;
        X0.i r57 = new X0.i(r35.f3779a);
        M0.s r46 = r22.f3717b;
        int r132 = ((X0.i) D.b(r11, r57, new X0.i(r46.f3779a))).f7272a;
        int r143 = ((X0.k) D.b(r11, new X0.k(r35.f3780b), new X0.k(r46.f3780b))).f7277a;
        long r152 = D.c(r35.f3781c, r46.f3781c, r11);
        X0.p r58 = r35.f3782d;
        if (r58 != null) goto L70;
        r58 = X0.p.f7284c;
    L70:
        X0.p r62 = r46.f3782d;
        if (r62 != null) goto L73;
        r62 = X0.p.f7284c;
    L73:
        X0.p r72 = new X0.p(D.c(r58.f7285a, r62.f7285a, r11), D.c(r58.f7286b, r62.f7286b, r11));
        M0.u r03 = r35.f3783e;
        M0.u r110 = r46.f3783e;
        if (r03 != null) goto L77;
        if (r110 != null) goto L77;
        M0.u r182 = null;
    L87:
        J r04 = new J(r16, new M0.s(r132, r143, r152, r72, r182, (X0.g) D.b(r11, r35.f3784f, r46.f3784f), ((X0.e) D.b(r11, new X0.e(r35.g), new X0.e(r46.g))).f7262a, ((X0.d) D.b(r11, new X0.d(r35.f3785h), new X0.d(r46.f3785h))).f7260a, (X0.q) D.b(r11, r35.f3786i, r46.f3786i)));
        if (this.f5693f == false) goto L90;
        r04 = J.a(r04, ((C1292u) this.f5694l.f15711m.getValue()).f13072a, 0, null, null, 0, 0, null, 16777214);
    L90:
        t.b(((C1292u) this.f5691d.f15711m.getValue()).f13072a, r04, this.f5692e, r52, 0);
    L92:
        return C1514n.f14137a;
    L77:
        M0.u r59 = M0.u.f3789b;
        if (r03 != null) goto L80;
        r03 = r59;
    L80:
        if (r110 != null) goto L82;
        r110 = r59;
    L82:
        boolean r510 = r03.f3790a;
        boolean r111 = r110.f3790a;
        if (r510 == r111) goto L86;
        ((C0330i) D.b(r11, new C0330i(), new C0330i())).getClass();
        r03 = new M0.u(((Boolean) D.b(r11, Boolean.valueOf(r510), Boolean.valueOf(r111))).booleanValue());
    L86:
        r182 = r03;
        goto L87
    L62:
        if (r7.f3685o != null) goto L64;
        r302 = null;
        goto L67
    L42:
        r54 = 0.0f;
        goto L43
    L18:
        if ((r8 instanceof X0.b) == false) goto L32;
        AbstractC1288p r95 = (AbstractC1288p) D.b(r11, ((X0.b) r42).f7257a, ((X0.b) r8).f7257a);
        float r47 = D5.b.G(((X0.b) r42).f7258b, ((X0.b) r8).f7258b, r11);
        if (r95 == null) goto L15;
        if ((r95 instanceof U) == false) goto L28;
        long r84 = K2.h.J(r47, ((U) r95).f13033a);
        if (r84 == 16) goto L15;
        r10 = new X0.c(r84);
        goto L15
    L28:
        if ((r95 instanceof P) == false) goto L31;
        r10 = new X0.b((P) r95, r47);
        goto L15
    L31:
        throw new I0.f();
    L11:
        if ((r8 instanceof X0.b) == true) goto L16;
        long r85 = M.v(r42.b(), r8.b(), r11);
        if (r85 == 16) goto L15;
        r10 = new X0.c(r85);
        goto L15
    L5:
        if (r52.z() == false) goto L8;
        r52.N();
        goto L92
    }
}
