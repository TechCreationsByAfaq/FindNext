package A;

import C.C0110l;
import G.C0228a0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.Q0;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.InterfaceC1006q;
import k0.C1243c;
import o5.C1514n;
import p5.C1554t;
import u.C1762o;
import x0.C1927p;

/* loaded from: classes.dex */
public final class A0 extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3b;

    public /* synthetic */ A0(Object r12, int r22) {
        this.f2a = r22;
        this.f3b = r12;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r12, Object r13, Object r14) {
        int r15 = 1;
        S.Q r22 = C0480l.f6456a;
        Object r32 = this.f3b;
        switch(this.f2a) {
            case 0: goto L60;
            case 1: goto L58;
            case 2: goto L19;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        C1927p r122 = (C1927p) r12;
        long r02 = ((C1243c) r14).f12873a;
        ((C0228a0) r32).f2417b.b(((C1927p) r13).f16750c);
        return C1514n.f14137a;
    L6:
        InterfaceC1006q r123 = (InterfaceC1006q) r12;
        C0488p r132 = (C0488p) r13;
        ((Number) r14).intValue();
        r132.T(1980580247);
        Y0.b r142 = (Y0.b) r132.k(E0.A0.f1706f);
        Object r42 = r132.I();
        if (r42 != r22) goto L9;
        r42 = C0464d.M(new Y0.j(0), S.Q.f6396f);
        r132.c0(r42);
    L9:
        S.X r43 = (S.X) r42;
        K.O r33 = (K.O) r32;
        boolean r52 = r132.h(r33);
        Object r6 = r132.I();
        if (r52 == true) goto L12;
        if (r6 == r22) goto L12;
    L13:
        B5.a r62 = (B5.a) r6;
        boolean r34 = r132.f(r142);
        Object r53 = r132.I();
        if (r34 == true) goto L16;
        if (r53 == r22) goto L16;
    L17:
        C1762o r143 = K.G.f3176a;
        InterfaceC1006q r124 = AbstractC0990a.b(r123, new C.r(2, r62, (B5.c) r53));
        r132.p(false);
        return r124;
    L16:
        r53 = new K.U(r142, r43, r15);
        r132.c0(r53);
    L12:
        r6 = new C0110l(14, r33, r43);
        r132.c0(r6);
        goto L13
    L19:
        InterfaceC1006q r125 = (InterfaceC1006q) r12;
        C0488p r133 = (C0488p) r13;
        ((Number) r14).intValue();
        r133.T(1582736677);
        Y0.b r126 = (Y0.b) r133.k(E0.A0.f1706f);
        R0.d r144 = (R0.d) r133.k(E0.A0.f1708i);
        Y0.k r44 = (Y0.k) r133.k(E0.A0.f1710l);
        M0.J r35 = (M0.J) r32;
        boolean r54 = r133.f(r35) | r133.f(r44);
        Object r63 = r133.I();
        if (r54 == true) goto L22;
        if (r63 == r22) goto L22;
    L23:
        M0.J r64 = (M0.J) r63;
        boolean r55 = r133.f(r144) | r133.f(r64);
        Object r7 = r133.I();
        if (r55 == true) goto L26;
        if (r7 == r22) goto L26;
    L38:
        Q0 r72 = (Q0) r7;
        Object r56 = r133.I();
        Object r57 = r56;
        if (r56 != r22) goto L41;
        Object r8 = r72.getValue();
        G.x0 r58 = new G.x0();
        r58.f2673a = r44;
        r58.f2674b = r126;
        r58.f2675c = r144;
        r58.f2676d = r35;
        r58.f2677e = r8;
        r58.f2678f = G.k0.b(r35, r126, r144);
        r133.c0(r58);
        r57 = r58;
    L41:
        G.x0 r59 = (G.x0) r57;
        Object r36 = r72.getValue();
        if (r44 == r59.f2673a) goto L44;
    L51:
        r59.f2673a = r44;
        r59.f2674b = r126;
        r59.f2675c = r144;
        r59.f2676d = r64;
        r59.f2677e = r36;
        r59.f2678f = G.k0.b(r64, r126, r144);
    L52:
        boolean r127 = r133.h(r59);
        Object r145 = r133.I();
        if (r127 == true) goto L55;
        if (r145 == r22) goto L55;
    L56:
        InterfaceC1006q r128 = androidx.compose.ui.layout.a.b((B5.f) r145);
        r133.p(false);
        return r128;
    L55:
        r145 = new A0(r59, r15);
        r133.c0(r145);
        goto L56
    L44:
        if (kotlin.jvm.internal.l.c(r126, r59.f2674b) == false) goto L51;
        if (kotlin.jvm.internal.l.c(r144, r59.f2675c) == false) goto L51;
        if (kotlin.jvm.internal.l.c(r64, r59.f2676d) == false) goto L51;
        if (kotlin.jvm.internal.l.c(r36, r59.f2677e) == true) goto L52;
    L26:
        M0.B r510 = r64.f3716a;
        R0.o r73 = r510.f3678f;
        R0.k r82 = r510.f3675c;
        if (r82 != null) goto L29;
        r82 = R0.k.f6245c;
    L29:
        R0.i r9 = r510.f3676d;
        if (r9 == null) goto L32;
        int r92 = r9.f6242a;
    L33:
        R0.j r511 = r510.f3677e;
        if (r511 == null) goto L36;
        int r512 = r511.f6243a;
    L37:
        r7 = ((R0.e) r144).b(r73, r82, r92, r512);
        r133.c0(r7);
        goto L38
    L36:
        r512 = 1;
        goto L37
    L32:
        r92 = 0;
    L22:
        r63 = K2.h.N(r35, r44);
        r133.c0(r63);
        goto L23
    L58:
        long r45 = ((Y0.a) r14).f7344a;
        long r03 = ((G.x0) r32).f2678f;
        B0.O r134 = ((B0.E) r13).a(Y0.a.a(r45, AbstractC0984a.w((int) (r03 >> 32), Y0.a.j(r45), Y0.a.h(r45)), 0, AbstractC0984a.w((int) (r03 & 4294967295L), Y0.a.i(r45), Y0.a.g(r45)), 0, 10));
        return ((B0.H) r12).i(r134.f423a, r134.f424b, C1554t.f14915a, new B(r134, 5));
    L60:
        InterfaceC1006q r129 = (InterfaceC1006q) r12;
        C0488p r135 = (C0488p) r13;
        ((Number) r14).intValue();
        r135.T(-1415685722);
        C0010d0 r37 = (C0010d0) r32;
        boolean r1210 = r135.f(r37);
        Object r146 = r135.I();
        if (r1210 == true) goto L63;
        if (r146 == r22) goto L63;
    L64:
        Y r147 = (Y) r146;
        r135.p(false);
        return r147;
    L63:
        r146 = new Y(r37);
        r135.c0(r146);
        goto L64
    }
}
