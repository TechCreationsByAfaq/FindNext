package A;

import B.C0045n;
import B.C0046o;
import B.C0047p;
import B0.C0069t;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0409h;
import P.AbstractC0423o;
import P.C0415k;
import P.r1;
import P.w1;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import T.C0515a;
import T.C0516b;
import a.AbstractC0552a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b0.C0719g;
import c1.C0784b;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import k0.C1243c;
import o5.C1514n;
import w.C1833a;
import w.C1839g;
import x.C1888k0;
import x0.C1927p;
import y0.C1955c;

/* renamed from: A.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0023q extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f183a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f184b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f185c;

    public /* synthetic */ C0023q(int r12, Object r22, Object r32) {
        this.f183a = r12;
        this.f184b = r22;
        this.f185c = r32;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r13) {
        switch(this.f183a) {
            case 0: goto L178;
            case 1: goto L176;
            case 2: goto L149;
            case 3: goto L147;
            case 4: goto L138;
            case 5: goto L109;
            case 6: goto L107;
            case 7: goto L105;
            case 8: goto L103;
            case 9: goto L80;
            case 10: goto L62;
            case 11: goto L53;
            case 12: goto L22;
            case 13: goto L20;
            case 14: goto L18;
            case 15: goto L9;
            default: goto L4;
        };
    L4:
        long r02 = ((C1243c) r13).f12873a;
        v.x0.a((C1955c) this.f184b, (C1927p) r12);
        N5.c r122 = ((C1888k0) this.f185c).f16593y;
        if (r122 == null) goto L8;
        r122.g(new x.r(r02));
    L8:
        return C1514n.f14137a;
    L9:
        C0488p r123 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L12;
    L15:
        x0 r03 = (x0) this.f185c;
        C1833a r14 = (C1833a) this.f184b;
        w.n.a(r14, a0.f.b(1156688164, new C.r(5, r03, r14), r123), r123, 384);
    L17:
        return C1514n.f14137a;
    L12:
        if (r123.z() == false) goto L15;
        r123.N();
        goto L17
    L18:
        ((Number) r13).intValue();
        int r132 = C0464d.W(385);
        a0.a r04 = (a0.a) this.f184b;
        w.n.a((C1833a) this.f185c, r04, (C0488p) r12, r132);
        return C1514n.f14137a;
    L20:
        ((Number) r13).intValue();
        int r133 = C0464d.W(1);
        ((C1839g) this.f184b).a((C1833a) this.f185c, (C0488p) r12, r133);
        return C1514n.f14137a;
    L22:
        C0488p r124 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L25;
    L28:
        InterfaceC1006q r134 = K0.k.a(C1003n.f11167a, false, C0784b.f9744e);
        c1.s r05 = (c1.s) this.f184b;
        boolean r15 = r124.h(r05);
        Object r22 = r124.I();
        if (r15 == false) goto L31;
    L32:
        r22 = new c1.h(r05, 1);
        r124.c0(r22);
    L33:
        InterfaceC1006q r32 = androidx.compose.ui.layout.a.e(r134, (B5.c) r22);
        if (r05.getCanCalculatePosition() == false) goto L36;
        float r6 = 1.0f;
    L38:
        if (r6 == 1.0f) goto L41;
        r32 = androidx.compose.ui.graphics.a.b(r32, 0.0f, 0.0f, r6, 0.0f, null, true, 126971);
    L41:
        a0.a r135 = a0.f.b(606497925, new C0415k((S.X) this.f185c, 3), r124);
        c1.d r06 = c1.d.f9753c;
        int r16 = r124.f6496P;
        InterfaceC0473h0 r23 = r124.m();
        InterfaceC1006q r33 = AbstractC0990a.d(r124, r32);
        InterfaceC0129k.g.getClass();
        C0127i r42 = C0128j.f1283b;
        r124.W();
        if (r124.f6495O == false) goto L44;
        r124.l(r42);
    L45:
        C0464d.T(C0128j.f1287f, r124, r06);
        C0464d.T(C0128j.f1286e, r124, r23);
        C0126h r07 = C0128j.g;
        if (r124.f6495O == false) goto L48;
    L49:
        f5.f.w(r16, r124, r16, r07);
    L50:
        C0464d.T(C0128j.f1285d, r124, r33);
        r135.invoke(r124, 6);
        r124.p(true);
    L52:
        return C1514n.f14137a;
    L48:
        if (kotlin.jvm.internal.l.c(r124.I(), Integer.valueOf(r16)) == true) goto L50;
    L44:
        r124.f0();
        goto L45
    L36:
        r6 = 0.0f;
        goto L38
    L31:
        if (r22 != C0480l.f6456a) goto L33;
    L25:
        if (r124.z() == false) goto L28;
        r124.N();
        goto L52
    L53:
        C0488p r125 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L56;
    L59:
        r1.a(((w1) this.f185c).j, (a0.a) this.f184b, r125, 0);
    L61:
        return C1514n.f14137a;
    L56:
        if (r125.z() == false) goto L59;
        r125.N();
        goto L61
    L62:
        C0488p r126 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L65;
    L68:
        InterfaceC1006q r136 = androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.c.a(C1003n.f11167a, AbstractC0423o.f5345c, AbstractC0423o.f5346d), (h0) this.f185c);
        n0 r08 = l0.b(AbstractC0014h.f134d, C0991b.f11150p, r126, 54);
        int r17 = r126.f6496P;
        InterfaceC0473h0 r24 = r126.m();
        InterfaceC1006q r137 = AbstractC0990a.d(r126, r136);
        InterfaceC0129k.g.getClass();
        C0127i r34 = C0128j.f1283b;
        r126.W();
        if (r126.f6495O == false) goto L71;
        r126.l(r34);
    L72:
        C0464d.T(C0128j.f1287f, r126, r08);
        C0464d.T(C0128j.f1286e, r126, r24);
        C0126h r09 = C0128j.g;
        if (r126.f6495O == false) goto L75;
    L76:
        f5.f.w(r17, r126, r17, r09);
    L77:
        C0464d.T(C0128j.f1285d, r126, r137);
        ((a0.a) this.f184b).invoke(p0.f182a, r126, 6);
        r126.p(true);
    L79:
        return C1514n.f14137a;
    L75:
        if (kotlin.jvm.internal.l.c(r126.I(), Integer.valueOf(r17)) == true) goto L77;
    L71:
        r126.f0();
        goto L72
    L65:
        if (r126.z() == false) goto L68;
        r126.N();
        goto L79
    L80:
        C0488p r127 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L83;
    L86:
        String r138 = Q.c.b(R.string.m3c_dialog, r127);
        InterfaceC1006q r010 = androidx.compose.foundation.layout.c.l((C1003n) this.f185c, AbstractC0409h.f5132a, 0.0f, AbstractC0409h.f5133b, 10);
        C1003n r18 = C1003n.f11167a;
        boolean r25 = r127.f(r138);
        Object r35 = r127.I();
        if (r25 == false) goto L89;
    L90:
        r35 = new K0.l(r138, 1);
        r127.c0(r35);
    L91:
        InterfaceC1006q r011 = r010.e(K0.k.a(r18, false, (B5.c) r35));
        B0.F r19 = AbstractC0019m.e(C0991b.f11140a, true);
        int r36 = r127.f6496P;
        InterfaceC0473h0 r43 = r127.m();
        InterfaceC1006q r012 = AbstractC0990a.d(r127, r011);
        InterfaceC0129k.g.getClass();
        C0127i r52 = C0128j.f1283b;
        r127.W();
        if (r127.f6495O == false) goto L94;
        r127.l(r52);
    L95:
        C0464d.T(C0128j.f1287f, r127, r19);
        C0464d.T(C0128j.f1286e, r127, r43);
        C0126h r110 = C0128j.g;
        if (r127.f6495O == false) goto L98;
    L99:
        f5.f.w(r36, r127, r36, r110);
    L100:
        C0464d.T(C0128j.f1285d, r127, r012);
        ((a0.a) this.f184b).invoke(r127, 0);
        r127.p(true);
    L102:
        return C1514n.f14137a;
    L98:
        if (kotlin.jvm.internal.l.c(r127.I(), Integer.valueOf(r36)) == true) goto L100;
    L94:
        r127.f0();
        goto L95
    L89:
        if (r35 != C0480l.f6456a) goto L91;
    L83:
        if (r127.z() == false) goto L86;
        r127.N();
        goto L102
    L103:
        ((Number) r13).intValue();
        int r139 = C0464d.W(49);
        a0.a r013 = (a0.a) this.f184b;
        I2.b.o((InterfaceC1006q) this.f185c, r013, (C0488p) r12, r139);
        return C1514n.f14137a;
    L105:
        ((Number) r13).intValue();
        int r1310 = C0464d.W(1);
        AndroidCompositionLocals_androidKt.a((E0.B) this.f185c, (a0.a) this.f184b, (C0488p) r12, r1310);
        return C1514n.f14137a;
    L107:
        float r128 = ((Number) r12).floatValue();
        ((Number) r13).floatValue();
        kotlin.jvm.internal.u r1311 = (kotlin.jvm.internal.u) this.f184b;
        r1311.f12978a += ((x.U) this.f185c).a(r128 - r1311.f12978a);
        return C1514n.f14137a;
    L109:
        C0488p r129 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L112;
    L115:
        Boolean r1312 = (Boolean) ((C0069t) this.f184b).f481f.getValue();
        boolean r014 = r1312.booleanValue();
        r129.V(r1312);
        boolean r1313 = r129.g(r014);
        r129.T(-869707859);
        if (r014 == false) goto L119;
        ((B5.e) this.f185c).invoke(r129, 0);
    L128:
        r129.p(false);
        if (r129.f6518x == true) goto L131;
    L133:
        r129.p(false);
    L135:
        return C1514n.f14137a;
    L131:
        if (r129.f6489F.f6605i != r129.f6519y) goto L133;
        r129.f6519y = -1;
        r129.f6518x = false;
        goto L133
    L119:
        if (r129.f6505k != 0) goto L121;
        boolean r015 = true;
    L122:
        if (r015 == true) goto L124;
        C0464d.x("No nodes can be emitted before calling dactivateToEndGroup");
        throw null;
    L124:
        if (r129.f6495O == true) goto L128;
        if (r1313 == true) goto L127;
        r129.M();
        goto L128
    L127:
        S.x0 r1314 = r129.f6489F;
        int r016 = r1314.g;
        int r1315 = r1314.f6604h;
        C0516b r26 = r129.L;
        r26.getClass();
        r26.d(false);
        C0515a r27 = r26.f6824b;
        r27.getClass();
        r27.j.g0(T.f.f6836c);
        C0464d.s(r016, r1315, r129.f6512r);
        r129.f6489F.m();
        goto L128
    L121:
        r015 = false;
        goto L122
    L112:
        if (r129.z() == false) goto L115;
        r129.N();
        goto L135
    L138:
        C0488p r1210 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L141;
    L144:
        C0719g r1316 = AbstractC0552a.T(r1210);
        B.I r017 = (B.I) this.f185c;
        r017.f289b.setValue(r1316);
        ((a0.a) this.f184b).invoke(r017, r1210, 0);
    L146:
        return C1514n.f14137a;
    L141:
        if (r1210.z() == false) goto L144;
        r1210.N();
        goto L146
    L147:
        long r018 = ((Y0.a) r13).f7344a;
        return (B0.G) ((B5.e) this.f185c).invoke(new B.u((C0047p) this.f184b, (B0.a0) r12), new Y0.a(r018));
    L149:
        C0488p r1211 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L152;
    L155:
        C0047p r1317 = (C0047p) this.f184b;
        C.A r019 = (C.A) r1317.f362b.invoke();
        C0046o r62 = (C0046o) this.f185c;
        int r111 = r62.f358b;
        int r28 = r019.c();
        Object r7 = r62.f357a;
        if (r111 < r28) goto L158;
    L161:
        r111 = r019.b(r7);
        if (r111 != (-1)) goto L163;
    L160:
        int r29 = r111;
        if (r29 == (-1)) goto L167;
        r1211.T(-660479623);
        AbstractC0984a.c(r019, r1317.f361a, r29, r7, r1211, 0);
        r1211.p(false);
    L168:
        boolean r1318 = r1211.h(r62);
        Object r020 = r1211.I();
        if (r1318 == false) goto L171;
    L172:
        r020 = new C0045n(r62, 0);
        r1211.c0(r020);
    L173:
        C0464d.c(r7, (B5.c) r020, r1211);
    L175:
        return C1514n.f14137a;
    L171:
        if (r020 != C0480l.f6456a) goto L173;
    L167:
        r1211.T(-660272047);
        r1211.p(false);
        goto L168
    L163:
        r62.f358b = r111;
        goto L160
    L158:
        if (r019.d(r111).equals(r7) == true) goto L160;
    L152:
        if (r1211.z() == false) goto L155;
        r1211.N();
        goto L175
    L176:
        B0.a0 r1212 = (B0.a0) r12;
        long r021 = ((Y0.a) r13).f7344a;
        int r53 = 0;
        return ((B0.F) this.f185c).i(r1212, r1212.H(C1514n.f14137a, new a0.a(-1945019079, new C0023q(r53, (a0.a) this.f184b, new C0024s(r1212, r021)), true)), r021);
    L178:
        C0488p r1213 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L181;
    L184:
        ((a0.a) this.f184b).invoke((C0024s) this.f185c, r1213, 0);
    L186:
        return C1514n.f14137a;
    L181:
        if (r1213.z() == false) goto L184;
        r1213.N();
        goto L186
    }

    public /* synthetic */ C0023q(Object r12, a0.a r22, int r32) {
        this.f183a = r32;
        this.f185c = r12;
        this.f184b = r22;
        super(2);
    }

    public /* synthetic */ C0023q(Object r12, a0.a r22, int r32, int r42) {
        this.f183a = r42;
        this.f185c = r12;
        this.f184b = r22;
        super(2);
    }

    public C0023q(C1839g r12, C1833a r22, int r32) {
        this.f183a = 13;
        this.f184b = r12;
        this.f185c = r22;
        super(2);
    }
}
