package a2;

import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0028w;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0419m;
import P.AbstractC0428q0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l0.C1292u;
import o5.C1514n;
import p5.AbstractC1546l;
import v.AbstractC1812s;

/* renamed from: a2.t1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0631t1 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8604a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.c f8605b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8606c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8607d;

    public /* synthetic */ C0631t1(Object r12, B5.c r22, Object r32, int r42) {
        this.f8604a = r42;
        this.f8606c = r12;
        this.f8605b = r22;
        this.f8607d = r32;
    }

    @Override // B5.f
    public final Object invoke(Object r30, Object r31, Object r32) {
        switch(this.f8604a) {
            case 0: goto L62;
            case 1: goto L45;
            default: goto L4;
        };
    L4:
        C0488p r22 = (C0488p) r31;
        int r33 = ((Number) r32).intValue();
        kotlin.jvm.internal.l.g((A.U) r30, "$this$FlowRow");
        if ((r33 & 17) == 16) goto L7;
    L10:
        Iterator r12 = X0.f8104f.iterator();
        final int r42 = 0;
    L12:
        if (r12.hasNext() == false) goto L44;
        Object r52 = r12.next();
        int r6 = r42 + 1;
        if (r42 < 0) goto L41;
        long r7 = ((C1292u) r52).f13072a;
        C1003n r53 = C1003n.f11167a;
        InterfaceC1006q r9 = androidx.compose.foundation.layout.c.i(r53, 48);
        r22.T(-229359431);
        boolean r10 = r22.d(r42);
        Object r11 = r22.I();
        S.Q r122 = C0480l.f6456a;
        if (r10 == true) goto L18;
        if (r11 == r122) goto L18;
    L19:
        r22.p(false);
        InterfaceC1006q r92 = K0.k.a(r9, false, (B5.c) r11);
        int r102 = ((N1) this.f8606c).f7918c;
        if (r102 != r42) goto L22;
        boolean r13 = true;
    L23:
        K0.g r14 = new K0.g(3);
        r22.T(-229353471);
        B5.c r15 = this.f8605b;
        boolean r16 = r22.f(r15) | r22.d(r42);
        Object r112 = r22.I();
        if (r16 == true) goto L26;
        if (r112 == r122) goto L26;
    L27:
        r22.p(false);
        InterfaceC1006q r93 = androidx.compose.foundation.selection.c.b(r92, r13, r14, (B5.a) r112);
        B0.F r113 = AbstractC0019m.e(C0991b.f11144e, false);
        int r123 = r22.f6496P;
        InterfaceC0473h0 r132 = r22.m();
        InterfaceC1006q r94 = AbstractC0990a.d(r22, r93);
        InterfaceC0129k.g.getClass();
        C0127i r142 = C0128j.f1283b;
        r22.W();
        if (r22.f6495O == false) goto L30;
        r22.l(r142);
    L31:
        C0464d.T(C0128j.f1287f, r22, r113);
        C0464d.T(C0128j.f1286e, r22, r132);
        C0126h r114 = C0128j.g;
        if (r22.f6495O == false) goto L34;
    L35:
        f5.f.w(r123, r22, r123, r114);
    L36:
        C0464d.T(C0128j.f1285d, r22, r94);
        InterfaceC1006q r54 = androidx.compose.foundation.layout.c.i(r53, 32);
        float r95 = 2;
        if (r42 != r102) goto L39;
        long r103 = X0.f8100b;
    L40:
        F.d r43 = F.e.f2236a;
        AbstractC0019m.a(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.b.h(AbstractC1812s.b(r54, r95, r103, r43), 4), r7, r43), r22, 0);
        r22.p(true);
        r42 = r6;
        goto L12
    L39:
        r103 = C1292u.f13070f;
        goto L40
    L34:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r123)) == true) goto L36;
    L30:
        r22.f0();
    L26:
        r112 = new C1(r15, r42);
        r22.c0(r112);
        goto L27
    L22:
        r13 = false;
    L18:
        final List r104 = (List) this.f8607d;
        r11 = new V2(r42, r104);
        r22.c0(r11);
        goto L19
    L41:
        AbstractC1546l.h0();
        throw null;
    L44:
        return C1514n.f14137a;
    L7:
        if (r22.z() == false) goto L10;
        r22.N();
        goto L44
    L45:
        C0488p r105 = (C0488p) r31;
        int r23 = ((Number) r32).intValue();
        kotlin.jvm.internal.l.g((C0029x) r30, "$this$DropdownMenu");
        if ((r23 & 17) == 16) goto L48;
    L51:
        Iterator r17 = ((List) this.f8607d).iterator();
    L53:
        if (r17.hasNext() == false) goto L61;
        String r24 = (String) r17.next();
        a0.a r34 = a0.f.b(-16007910, new T2(r24, 0), r105);
        r105.T(-1062033917);
        B5.c r44 = this.f8605b;
        boolean r55 = r105.f(r44) | r105.f(r24);
        S.X r62 = (S.X) this.f8606c;
        boolean r56 = r55 | r105.f(r62);
        Object r72 = r105.I();
        if (r56 == false) goto L57;
    L58:
        r72 = new E0(r44, r24, r62);
        r105.c0(r72);
    L59:
        r105.p(false);
        AbstractC0419m.b(r34, (B5.a) r72, null, false, null, null, r105, 6);
        goto L53
    L57:
        if (r72 != C0480l.f6456a) goto L59;
    L61:
        return C1514n.f14137a;
    L48:
        if (r105.z() == false) goto L51;
        r105.N();
        goto L61
    L62:
        C0488p r45 = (C0488p) r31;
        int r25 = ((Number) r32).intValue();
        kotlin.jvm.internal.l.g((C0029x) r30, "$this$PageFrame");
        if ((r25 & 17) == 16) goto L65;
    L68:
        S.X r18 = (S.X) this.f8606c;
        String r26 = (String) r18.getValue();
        F.d r35 = X0.g;
        C1003n r152 = C1003n.f11167a;
        InterfaceC1006q r172 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f8990a, C1292u.f13067c, r35);
        r45.T(-237173201);
        boolean r57 = r45.f(r18);
        Object r63 = r45.I();
        Object r143 = C0480l.f6456a;
        if (r57 == true) goto L71;
        if (r63 == r143) goto L71;
    L72:
        r45.p(false);
        Object r252 = r143;
        C1003n r262 = r152;
        AbstractC0428q0.a(r26, (B5.c) r63, r172, false, null, null, AbstractC0625s.f8550b, AbstractC0625s.f8551c, null, null, null, null, true, 0, 0, r35, null, r45, 113246592, 12582912, 48, 6159992);
        List r27 = AbstractC0639v1.f8639a;
        ArrayList r96 = new ArrayList();
        Iterator r28 = r27.iterator();
    L73:
        boolean r153 = true;
        if (r28.hasNext() == false) goto L78;
        Object r36 = r28.next();
        O1 r46 = (O1) r36;
        if (K5.f.l0(S0.r.r(r46.f7927a, " ", r46.a()), K5.f.C0((String) r18.getValue()).toString(), true) == false) goto L73;
        r96.add(r36);
        goto L73
    L78:
        C0488p r144 = r45;
        r144.T(-237161770);
        if (r96.isEmpty() == false) goto L81;
        G2.f("No matching countries.", false, 0, r144, 6, 6);
    L81:
        boolean r19 = false;
        r144.p(false);
        r144.T(-237158966);
        Iterator r232 = r96.iterator();
    L82:
        boolean r29 = r232.hasNext();
        S.X r37 = (S.X) this.f8607d;
        if (r29 == false) goto L102;
        O1 r8 = (O1) r232.next();
        float r58 = 14;
        InterfaceC1006q r210 = AbstractC0984a.n(androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.f8990a, 48, Float.NaN), F.e.a(r58));
        if (kotlin.jvm.internal.l.c((String) r37.getValue(), r8.f7927a) == false) goto L87;
        long r64 = G2.f7772b;
    L88:
        InterfaceC1006q r162 = androidx.compose.foundation.a.b(r210, r64, l0.M.f12997a);
        r144.T(1275727671);
        boolean r211 = r144.f(r37) | r144.f(r8);
        Object r65 = r144.I();
        Object r124 = r252;
        if (r211 == true) goto L91;
        if (r65 == r124) goto L91;
    L92:
        r144.p(r19);
        InterfaceC1006q r212 = androidx.compose.foundation.layout.b.j(androidx.compose.foundation.a.d(r162, false, null, null, (B5.a) r65, 7), r58, 0.0f, 2);
        A.n0 r38 = A.l0.b(AbstractC0014h.f131a, C0991b.f11150p, r144, 48);
        int r47 = r144.f6496P;
        InterfaceC0473h0 r59 = r144.m();
        InterfaceC1006q r213 = AbstractC0990a.d(r144, r212);
        InterfaceC0129k.g.getClass();
        C0127i r66 = C0128j.f1283b;
        r144.W();
        if (r144.f6495O == false) goto L95;
        r144.l(r66);
    L96:
        C0464d.T(C0128j.f1287f, r144, r38);
        C0464d.T(C0128j.f1286e, r144, r59);
        C0126h r39 = C0128j.g;
        if (r144.f6495O == false) goto L99;
    L100:
        f5.f.w(r47, r144, r47, r39);
    L101:
        C0464d.T(C0128j.f1285d, r144, r213);
        C1003n r48 = r262;
        InterfaceC1006q r310 = androidx.compose.foundation.layout.c.m(r48, 46);
        long r242 = X0.f8099a;
        C0488p r302 = r144;
        P.r1.b(r8.f7927a, r310, r242, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r302, 197040, 0, 131032);
        P.r1.b(r8.f7928b, AbstractC0028w.x(1.0f), X0.f8100b, 0, R0.k.f6247e, 0, null, 0, 0, false, 0, 0, null, r302, 196992, 0, 131032);
        P.r1.b("+".concat(r8.f7929c), null, r242, 0, null, 0, null, 0, 0, false, 0, 0, null, r302, 384, 0, 131066);
        r302.p(true);
        r144 = r302;
        r153 = true;
        r262 = r48;
        r252 = r124;
        r19 = false;
        goto L82
    L99:
        if (kotlin.jvm.internal.l.c(r144.I(), Integer.valueOf(r47)) == true) goto L101;
    L95:
        r144.f0();
    L91:
        r65 = new C0603m0(3, r8, r37);
        r144.c0(r65);
        goto L92
    L87:
        r64 = C1292u.f13067c;
        goto L88
    L102:
        boolean r49 = r19;
        C0488p r110 = r144;
        Object r282 = r252;
        r110.p(r49);
        r110.T(-237139053);
        B5.c r214 = this.f8605b;
        boolean r410 = r110.f(r214) | r110.f(r37);
        Object r510 = r110.I();
        if (r410 == false) goto L105;
    L106:
        r510 = new C0603m0(4, r214, r37);
        r110.c0(r510);
    L107:
        r110.p(false);
        G2.a("Done", null, false, false, null, (B5.a) r510, r110, 6, 30);
    L109:
        return C1514n.f14137a;
    L105:
        if (r510 != r282) goto L107;
    L71:
        r63 = new L(r18, 6);
        r45.c0(r63);
        goto L72
    L65:
        if (r45.z() == false) goto L68;
        r45.N();
        goto L109
    }

    public C0631t1(List r22, B5.c r32, S.X r42) {
        this.f8604a = 1;
        this.f8607d = r22;
        this.f8605b = r32;
        this.f8606c = r42;
    }
}
