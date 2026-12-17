package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.AbstractC0028w;
import A.C0024s;
import A.C0027v;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import G.AbstractC0238j;
import P.AbstractC0419m;
import P.AbstractC0423o;
import P.C0421n;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.foundation.layout.FillElement;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0996g;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import java.util.List;
import l0.C1292u;
import o5.C1514n;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import r0.C1632j;
import r0.C1636n;
import s5.AbstractC1693g;

/* renamed from: a2.r2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0624r2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8537a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8538b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N1 f8539c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f8541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ B5.c f8542f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S.X f8543l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f8544m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f8545n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f8546o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f8547p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f8548q;

    public C0624r2(String r22, boolean r32, Q5.c r42, N1 r52, S.X r6, S.X r7, P1 r8, P1 r9, B5.c r10, S.X r11, S.X r12) {
        this.f8537a = 0;
        this.f8540d = r22;
        this.f8538b = r32;
        this.f8544m = r42;
        this.f8539c = r52;
        this.f8541e = r6;
        this.f8543l = r7;
        this.f8547p = r8;
        this.f8548q = r9;
        this.f8542f = r10;
        this.f8545n = r11;
        this.f8546o = r12;
    }

    @Override // B5.f
    public final Object invoke(Object r53, Object r54, Object r55) {
        C1514n r12 = C1514n.f14137a;
        Object r32 = this.f8548q;
        Object r42 = this.f8547p;
        B5.c r6 = this.f8542f;
        Object r7 = this.f8544m;
        Object r9 = C0480l.f6456a;
        S.X r10 = this.f8541e;
        boolean r11 = this.f8538b;
        C1003n r14 = C1003n.f11167a;
        Object r8 = this.f8546o;
        Object r52 = this.f8545n;
        switch(this.f8537a) {
            case 0: goto L93;
            default: goto L4;
        };
    L4:
        C0024s r122 = (C0024s) r53;
        C0488p r15 = (C0488p) r54;
        int r23 = ((Number) r55).intValue();
        kotlin.jvm.internal.l.g(r122, "$this$BoxWithConstraints");
        if ((r23 & 6) != 0) goto L12;
        if (r15.f(r122) == false) goto L9;
        int r22 = 4;
    L10:
        r23 = r23 | r22;
        goto L12
    L9:
        r22 = 2;
    L12:
        if ((r23 & 19) == 18) goto L14;
    L17:
        Y0.e r13 = new Y0.e(r122.a() * 0.27f);
        Y0.e r16 = new Y0.e(154);
        Y0.e r82 = new Y0.e(250);
        if (r16.compareTo(r82) > 0) goto L92;
        if (r13.compareTo(r16) >= 0) goto L23;
        r13 = r16;
    L25:
        InterfaceC1006q r17 = androidx.compose.foundation.layout.c.o(r14, 0.0f, 620, 1);
        FillElement r83 = androidx.compose.foundation.layout.c.f8990a;
        InterfaceC1006q r222 = androidx.compose.foundation.layout.c.e(w3.b.e(androidx.compose.foundation.layout.b.j(r17.e(r83), AbstractC0590j.d(r122.b()), 0.0f, 2), w3.b.d(r15)), r122.a(), Float.NaN);
        float r18 = 20;
        float r24 = 32;
        InterfaceC1006q r84 = androidx.compose.foundation.layout.b.k(r222, 0.0f, r18, 0.0f, r24, 5);
        A.T r123 = AbstractC0014h.f133c;
        C0996g r33 = C0991b.f11152r;
        C0027v r124 = AbstractC0025t.a(r123, r33, r15, 0);
        int r25 = r15.f6496P;
        InterfaceC0473h0 r43 = r15.m();
        InterfaceC1006q r85 = AbstractC0990a.d(r15, r84);
        InterfaceC0129k.g.getClass();
        C0127i r34 = C0128j.f1283b;
        r15.W();
        if (r15.f6495O == false) goto L28;
        r15.l(r34);
    L29:
        C0126h r56 = C0128j.f1287f;
        C0464d.T(r56, r15, r124);
        C0126h r125 = C0128j.f1286e;
        C0464d.T(r125, r15, r43);
        C0126h r44 = C0128j.g;
        if (r15.f6495O == true) goto L34;
        C0126h r48 = r56;
        if (kotlin.jvm.internal.l.c(r15.I(), Integer.valueOf(r25)) == false) goto L35;
    L36:
        C0126h r26 = C0128j.f1285d;
        C0464d.T(r26, r15, r85);
        C0029x r57 = C0029x.f217a;
        if (r11 == false) goto L40;
        String r86 = "Edit your profile";
    L39:
        String r223 = r86;
        P.r1.b(r223, null, X0.f8100b, K2.h.B(25), R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r15, 200064, 0, 131026);
        AbstractC0005b.b(r15, androidx.compose.foundation.layout.c.d(r14, 5));
        long r49 = X0.f8101c;
        P.r1.b("This is how your family sees you.", null, r49, K2.h.B(14), null, 0, null, 0, 0, false, 0, 0, null, r15, 3462, 0, 131058);
        AbstractC0005b.b(r15, androidx.compose.foundation.layout.c.d(r14, r18));
        r15.T(643371173);
        boolean r19 = r15.f(r10);
        Object r126 = r15.I();
        if (r19 == true) goto L44;
        if (r126 == r9) goto L44;
    L45:
        r15.p(false);
        N1 r110 = this.f8539c;
        W2.e(r110, this.f8540d, r13.f7350a, (B5.a) r126, r15, 0);
        AbstractC0005b.b(r15, androidx.compose.foundation.layout.c.d(r14, 19));
        float r102 = 16;
        InterfaceC1006q r72 = (InterfaceC1006q) r7;
        InterfaceC1006q r242 = androidx.compose.foundation.layout.b.i(r72, r102, 12);
        G.V r127 = new G.V(119);
        r15.T(643375860);
        boolean r132 = r15.f(r6);
        Object r87 = r15.I();
        if (r132 == true) goto L48;
        if (r87 == r9) goto L48;
    L49:
        B5.c r232 = (B5.c) r87;
        r15.p(false);
        M0.J r88 = (M0.J) r52;
        AbstractC0238j.a(r110.f7916a, r232, r242, false, r88, r127, null, true, 0, 0, null, null, null, null, a0.f.b(-546019924, new C0586i(4, r110, r88), r15), r15, 102432768, 32408);
        AbstractC0005b.b(r15, androidx.compose.foundation.layout.c.d(r14, 14));
        B0.F r62 = AbstractC0019m.e(C0991b.f11140a, false);
        int r128 = r15.f6496P;
        InterfaceC0473h0 r133 = r15.m();
        InterfaceC1006q r112 = AbstractC0990a.d(r15, r14);
        r15.W();
        if (r15.f6495O == false) goto L53;
        r15.l(r34);
    L52:
        C0126h r58 = r48;
        C0464d.T(r58, r15, r62);
        C0464d.T(r125, r15, r133);
        if (r15.f6495O == true) goto L59;
        C1003n r47 = r14;
        if (kotlin.jvm.internal.l.c(r15.I(), Integer.valueOf(r128)) == false) goto L60;
    L61:
        C0464d.T(r26, r15, r112);
        K0.g r113 = new K0.g(0);
        r15.T(707942439);
        S.X r129 = this.f8543l;
        boolean r134 = r15.f(r129);
        Object r142 = r15.I();
        if (r134 == true) goto L64;
        if (r142 == r9) goto L64;
    L65:
        r15.p(false);
        InterfaceC1006q r73 = androidx.compose.foundation.layout.b.h(androidx.compose.foundation.a.d(r72, false, null, r113, (B5.a) r142, 3), r102);
        C0027v r103 = AbstractC0025t.a(AbstractC0014h.f134d, r33, r15, 6);
        int r114 = r15.f6496P;
        InterfaceC0473h0 r135 = r15.m();
        InterfaceC1006q r74 = AbstractC0990a.d(r15, r73);
        r15.W();
        if (r15.f6495O == false) goto L68;
        r15.l(r34);
    L69:
        C0464d.T(r58, r15, r103);
        C0464d.T(r125, r15, r135);
        if (r15.f6495O == false) goto L72;
    L73:
        f5.f.w(r114, r15, r114, r44);
    L74:
        C0464d.T(r26, r15, r74);
        P.r1.b("Family role", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, r88, r15, 6, 1572864, 65534);
        String r27 = r110.f7917b;
        if (K5.f.t0(r27) == false) goto L78;
        String r224 = "Mom  •  Dad  •  Other";
    L79:
        P.r1.b(r224, null, r49, K2.h.B(13), null, 0, null, 0, 0, false, 0, 0, null, r15, 3456, 0, 131058);
        r15.p(true);
        boolean r225 = ((Boolean) r129.getValue()).booleanValue();
        r15.T(707954152);
        boolean r35 = r15.f(r129);
        Object r45 = r15.I();
        if (r35 == true) goto L82;
        if (r45 == r9) goto L82;
    L83:
        r15.p(false);
        AbstractC0419m.a(r225, (B5.a) r45, null, 0, null, null, null, 0, 0.0f, 0.0f, a0.f.b(56808346, new C0631t1((List) r42, (B5.c) r32, r129), r15), r15, 0);
        r15.p(true);
        C1003n r46 = r47;
        AbstractC0005b.b(r15, androidx.compose.foundation.layout.c.d(r46, r24));
        P.r1.b("You control when your location is shared.", null, r49, K2.h.B(14), null, 0, null, 0, 0, false, 0, 0, null, r15, 3462, 0, 131058);
        AbstractC0005b.b(r15, AbstractC0028w.y(r57, r46, 1.0f));
        AbstractC0005b.b(r15, androidx.compose.foundation.layout.c.d(r46, 24));
        InterfaceC1006q r36 = androidx.compose.foundation.layout.c.e(r83, 52, Float.NaN);
        A.h0 r410 = AbstractC0423o.f5343a;
        C0421n r262 = AbstractC0423o.a(l0.M.d(4280315866L), 0, r15, 14);
        if (K5.f.t0(r110.f7916a) == false) goto L86;
    L88:
        boolean r243 = false;
    L89:
        P.E0.b((B5.a) r8, r36, r243, null, r262, null, null, null, a0.f.b(1460632095, new U2(r11), r15), r15, 805306416, 488);
        r15.p(true);
        return r12;
    L86:
        if (K5.f.t0(r27) == true) goto L88;
        r243 = true;
    L82:
        r45 = new A0(r129, 13);
        r15.c0(r45);
        goto L83
    L78:
        r224 = r27;
        goto L79
    L72:
        if (kotlin.jvm.internal.l.c(r15.I(), Integer.valueOf(r114)) == true) goto L74;
    L68:
        r15.f0();
    L64:
        r142 = new A0(r129, 12);
        r15.c0(r142);
    L60:
        f5.f.w(r128, r15, r128, r44);
        goto L61
    L59:
        r47 = r14;
        goto L60
    L53:
        r15.f0();
    L48:
        r87 = new C0635u1(r6, 1);
        r15.c0(r87);
    L44:
        r126 = new A0(r10, 11);
        r15.c0(r126);
        goto L45
    L40:
        r86 = "Create your profile";
    L35:
        f5.f.w(r25, r15, r25, r44);
        goto L36
    L34:
        r48 = r56;
        goto L35
    L28:
        r15.f0();
        goto L29
    L23:
        if (r13.compareTo(r82) <= 0) goto L25;
        r13 = r82;
        goto L25
    L92:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r82 + " is less than minimum " + r16 + '.');
    L14:
        if (r15.z() == false) goto L17;
        r15.N();
        return r12;
    L93:
        int r37 = 2;
        C0029x r59 = (C0029x) r53;
        C0488p r89 = (C0488p) r54;
        int r115 = ((Number) r55).intValue();
        kotlin.jvm.internal.l.g(r59, "$this$PageFrame");
        if ((6 & r115) != 0) goto L100;
        if (r89.f(r59) == false) goto L98;
        r37 = 4;
    L98:
        r115 = r115 | r37;
    L100:
        if ((19 & r115) == 18) goto L102;
    L105:
        G2.e(v0.c.P(), "Family invitation", "Check this code with the person who invited you.", false, r89, 432, 8);
        String r244 = (String) r10.getValue();
        C1628f r38 = K2.h.f3469e;
        if (r38 == null) goto L108;
        C1628f r252 = r38;
        Object r21 = r6;
        Object r226 = r9;
    L109:
        G2.j("Invitation code", r244, r252, null, false, false, null, r89, 6, 120);
        G2.j("Your privacy matters", "Joining does not turn on location sharing without your permission.", AbstractC1693g.G(), null, true, false, null, r89, 24630, 104);
        AbstractC0005b.b(r89, AbstractC0028w.y(r59, r14, 1.0f));
        Object r111 = this.f8540d;
        if (r111 != null) goto L112;
    L115:
        boolean r263 = false;
    L116:
        r89.T(49445221);
        final Q5.c r28 = (Q5.c) r7;
        boolean r116 = r89.f(r111) | r89.h(r28);
        final N1 r136 = this.f8539c;
        boolean r117 = (r116 | r89.f(r136)) | r89.f(r10);
        final S.X r39 = this.f8543l;
        boolean r118 = r117 | r89.f(r39);
        Object r411 = r89.I();
        if (r118 == true) goto L121;
        Object r119 = r226;
        if (r411 == r119) goto L122;
    L123:
        r89.p(false);
        G2.a("Accept & Join", null, false, r263, null, (B5.a) r411, r89, 6, 22);
        r89.T(49457476);
        P1 r29 = (P1) r42;
        P1 r510 = (P1) r32;
        boolean r412 = ((r89.f(r29) | r89.f(r39)) | r89.f(r510)) | r89.f(r21);
        Object r63 = r89.I();
        if (r412 == true) goto L126;
        if (r63 == r119) goto L126;
    L127:
        r89.p(false);
        G2.a("Cancel", null, true, false, null, (B5.a) ((I5.e) r63), r89, 390, 26);
    L128:
        return r12;
    L126:
        r63 = new C0557a2(r29, (S.X) r52, (S.X) r8, r510, this.f8542f, r39, 15);
        r89.c0(r63);
    L122:
        final S.X r152 = (S.X) r8;
        final String r1210 = this.f8540d;
        final S.X r143 = this.f8541e;
        final S.X r182 = (S.X) r52;
        r411 = new C0617p2(r1210, r136, r143, r152, r39, r28, r182);
        r89.c0(r411);
        goto L123
    L121:
        r119 = r226;
        goto L122
    L112:
        if (T3.A.g((S.X) r52) == true) goto L115;
        if (r11 == true) goto L115;
        r263 = true;
        goto L116
    L108:
        C1627e r310 = new C1627e("Outlined.QrCode", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r1110 = AbstractC1619G.f15121a;
        long r1211 = C1292u.f13066b;
        l0.U r1111 = new l0.U(r1211);
        S.P0 r144 = new S.P0(4);
        r144.j(3.0f, 11.0f);
        r144.g(8.0f);
        r144.m(3.0f);
        r144.f(3.0f);
        r144.m(11.0f);
        r144.c();
        r144.j(5.0f, 5.0f);
        r144.g(4.0f);
        r144.n(4.0f);
        r144.f(5.0f);
        r144.m(5.0f);
        r144.c();
        C1627e.a(r310, r144.f6391b, r1111);
        l0.U r1112 = new l0.U(r1211);
        S.P0 r145 = new S.P0(4);
        r145.j(3.0f, 21.0f);
        r145.g(8.0f);
        r145.n(-8.0f);
        r145.f(3.0f);
        r145.m(21.0f);
        r145.c();
        r145.j(5.0f, 15.0f);
        r145.g(4.0f);
        r145.n(4.0f);
        r145.f(5.0f);
        r145.m(15.0f);
        r145.c();
        C1627e.a(r310, r145.f6391b, r1112);
        l0.U r120 = new l0.U(r1211);
        S.P0 r1113 = new S.P0(4);
        r1113.j(13.0f, 3.0f);
        r1113.n(8.0f);
        r1113.g(8.0f);
        r1113.m(3.0f);
        r1113.f(13.0f);
        r1113.c();
        r1113.j(19.0f, 9.0f);
        r1113.g(-4.0f);
        r1113.m(5.0f);
        r1113.g(4.0f);
        r1113.m(9.0f);
        r1113.c();
        C1627e.a(r310, r1113.f6391b, r120);
        l0.U r121 = new l0.U(r1211);
        ArrayList r1114 = new ArrayList(32);
        r1114.add(new C1636n(19.0f, 19.0f));
        r1114.add(new r0.t(2.0f));
        r1114.add(new r0.z(2.0f));
        r1114.add(new r0.t(-2.0f));
        C1632j r146 = C1632j.f15217c;
        r1114.add(r146);
        C1627e.a(r310, r1114, r121);
        l0.U r130 = new l0.U(r1211);
        ArrayList r1115 = new ArrayList(32);
        r21 = r6;
        r1115.add(new C1636n(13.0f, 13.0f));
        r1115.add(new r0.t(2.0f));
        r1115.add(new r0.z(2.0f));
        r1115.add(new r0.t(-2.0f));
        r1115.add(r146);
        C1627e.a(r310, r1115, r130);
        l0.U r131 = new l0.U(r1211);
        ArrayList r64 = new ArrayList(32);
        r64.add(new C1636n(15.0f, 15.0f));
        r64.add(new r0.t(2.0f));
        r64.add(new r0.z(2.0f));
        r64.add(new r0.t(-2.0f));
        r64.add(r146);
        C1627e.a(r310, r64, r131);
        l0.U r137 = new l0.U(r1211);
        ArrayList r65 = new ArrayList(32);
        r226 = r9;
        r65.add(new C1636n(13.0f, 17.0f));
        r65.add(new r0.t(2.0f));
        r65.add(new r0.z(2.0f));
        r65.add(new r0.t(-2.0f));
        r65.add(r146);
        C1627e.a(r310, r65, r137);
        l0.U r138 = new l0.U(r1211);
        ArrayList r66 = new ArrayList(32);
        r66.add(new C1636n(15.0f, 19.0f));
        r66.add(new r0.t(2.0f));
        r66.add(new r0.z(2.0f));
        r66.add(new r0.t(-2.0f));
        r66.add(r146);
        C1627e.a(r310, r66, r138);
        l0.U r139 = new l0.U(r1211);
        ArrayList r67 = new ArrayList(32);
        r67.add(new C1636n(17.0f, 17.0f));
        r67.add(new r0.t(2.0f));
        r67.add(new r0.z(2.0f));
        r67.add(new r0.t(-2.0f));
        r67.add(r146);
        C1627e.a(r310, r67, r139);
        l0.U r140 = new l0.U(r1211);
        ArrayList r68 = new ArrayList(32);
        r68.add(new C1636n(17.0f, 13.0f));
        r68.add(new r0.t(2.0f));
        r68.add(new r0.z(2.0f));
        r68.add(new r0.t(-2.0f));
        r68.add(r146);
        C1627e.a(r310, r68, r140);
        l0.U r141 = new l0.U(r1211);
        ArrayList r69 = new ArrayList(32);
        r69.add(new C1636n(19.0f, 15.0f));
        r69.add(new r0.t(2.0f));
        r69.add(new r0.z(2.0f));
        r69.add(new r0.t(-2.0f));
        r69.add(r146);
        C1627e.a(r310, r69, r141);
        C1628f r147 = r310.b();
        K2.h.f3469e = r147;
        r252 = r147;
        goto L109
    L102:
        if (r89.z() == false) goto L105;
        r89.N();
        goto L128
    }

    public C0624r2(boolean r22, N1 r32, String r42, S.X r52, InterfaceC1006q r6, B5.c r7, M0.J r8, B5.a r9, S.X r10, List r11, B5.c r12) {
        this.f8537a = 1;
        this.f8538b = r22;
        this.f8539c = r32;
        this.f8540d = r42;
        this.f8541e = r52;
        this.f8544m = r6;
        this.f8542f = r7;
        this.f8545n = r8;
        this.f8546o = r9;
        this.f8543l = r10;
        this.f8547p = r11;
        this.f8548q = r12;
    }
}
