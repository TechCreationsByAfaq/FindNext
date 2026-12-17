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
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import a.AbstractC0552a;
import androidx.compose.foundation.layout.FillElement;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import l0.C1292u;
import o5.C1514n;
import p5.AbstractC1545k;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import s5.AbstractC1693g;
import v.AbstractC1812s;

/* renamed from: a2.f2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0577f2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8285a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8286b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8287c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8288d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B5.c f8289e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8290f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f8291l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f8292m;

    public C0577f2(String r22, C0602m r32, boolean r42, String r52, S.X r6, B5.c r7, S.X r8) {
        this.f8285a = 0;
        this.f8290f = r22;
        this.f8292m = r32;
        this.f8286b = r42;
        this.f8291l = r52;
        this.f8287c = r6;
        this.f8289e = r7;
        this.f8288d = r8;
    }

    @Override // B5.f
    public final Object invoke(Object r50, Object r51, Object r52) {
        C0577f2 r02 = this;
        B5.c r12 = r02.f8289e;
        boolean r42 = r02.f8286b;
        C1003n r53 = C1003n.f11167a;
        C1514n r11 = C1514n.f14137a;
        Object r122 = r02.f8288d;
        Object r13 = r02.f8287c;
        Object r14 = C0480l.f6456a;
        Object r15 = r02.f8291l;
        Object r10 = r02.f8290f;
        Object r32 = r02.f8292m;
        switch(r02.f8285a) {
            case 0: goto L173;
            case 1: goto L119;
            default: goto L4;
        };
    L4:
        C0024s r16 = (C0024s) r50;
        C0488p r22 = (C0488p) r51;
        int r7 = ((Number) r52).intValue();
        kotlin.jvm.internal.l.g(r16, "$this$BoxWithConstraints");
        if ((r7 & 6) != 0) goto L12;
        if (r22.f(r16) == false) goto L9;
        int r8 = 4;
    L10:
        r7 = r7 | r8;
        goto L12
    L9:
        r8 = 2;
    L12:
        if ((r7 & 19) == 18) goto L14;
    L17:
        float r72 = ((Y0.b) r22.k(E0.A0.f1706f)).n();
        int r17 = AbstractC0984a.w((int) (r16.b() / (AbstractC0984a.p(r72, 1.0f) * 74)), 1, 4);
        C0027v r6 = AbstractC0025t.a(AbstractC0014h.g(8), C0991b.f11152r, r22, 6);
        int r73 = r22.f6496P;
        InterfaceC0473h0 r82 = r22.m();
        InterfaceC1006q r9 = AbstractC0990a.d(r22, r53);
        InterfaceC0129k.g.getClass();
        C0127i r43 = C0128j.f1283b;
        r22.W();
        if (r22.f6495O == false) goto L20;
        r22.l(r43);
    L21:
        C0464d.T(C0128j.f1287f, r22, r6);
        C0464d.T(C0128j.f1286e, r22, r82);
        C0126h r44 = C0128j.g;
        if (r22.f6495O == false) goto L24;
    L25:
        f5.f.w(r73, r22, r73, r44);
    L26:
        C0464d.T(C0128j.f1285d, r22, r9);
        r22.T(-1792312824);
        Iterator r45 = AbstractC1545k.O0((ArrayList) r10, r17, r17).iterator();
    L28:
        if (r45.hasNext() == false) goto L117;
        List r62 = (List) r45.next();
        FillElement r74 = androidx.compose.foundation.layout.c.f8990a;
        A.n0 r83 = A.l0.b(AbstractC0014h.f131a, C0991b.f11149o, r22, 0);
        int r92 = r22.f6496P;
        InterfaceC0473h0 r102 = r22.m();
        InterfaceC1006q r75 = AbstractC0990a.d(r22, r74);
        InterfaceC0129k.g.getClass();
        C0127i r112 = C0128j.f1283b;
        r22.W();
        Iterator r502 = r45;
        if (r22.f6495O == false) goto L32;
        r22.l(r112);
    L33:
        C0464d.T(C0128j.f1287f, r22, r83);
        C0464d.T(C0128j.f1286e, r22, r102);
        C0126h r46 = C0128j.g;
        if (r22.f6495O == false) goto L36;
    L37:
        f5.f.w(r92, r22, r92, r46);
    L38:
        C0464d.T(C0128j.f1285d, r22, r75);
        r22.T(-734588124);
        Iterator r47 = r62.iterator();
    L40:
        if (r47.hasNext() == false) goto L113;
        final C0598l r76 = (C0598l) r47.next();
        if (r76 == null) goto L44;
        String r93 = r76.f8398a;
    L45:
        final boolean r94 = kotlin.jvm.internal.l.c(r93, "");
        InterfaceC1006q r103 = AbstractC0984a.n(AbstractC0028w.x(1.0f), X0.g);
        r22.T(-1643348493);
        final B5.a r84 = (B5.a) r15;
        Iterator r522 = r47;
        final B5.a r48 = (B5.a) r32;
        boolean r113 = ((r22.f(r76) | r22.f(r84)) | r22.g(r94)) | r22.f(r48);
        Object r432 = r15;
        final B5.c r152 = r02.f8289e;
        boolean r114 = r113 | r22.f(r152);
        Object r442 = r32;
        Object r33 = r22.I();
        if (r114 == true) goto L48;
        if (r33 == r14) goto L48;
    L49:
        r22.p(false);
        InterfaceC1006q r34 = androidx.compose.foundation.a.d(r103, false, null, null, (B5.a) r33, 7);
        C0027v r49 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11153s, r22, 48);
        int r85 = r22.f6496P;
        InterfaceC0473h0 r104 = r22.m();
        InterfaceC1006q r35 = AbstractC0990a.d(r22, r34);
        InterfaceC0129k.g.getClass();
        C0127i r115 = C0128j.f1283b;
        r22.W();
        if (r22.f6495O == false) goto L52;
        r22.l(r115);
    L53:
        C0126h r153 = C0128j.f1287f;
        C0464d.T(r153, r22, r49);
        C0126h r410 = C0128j.f1286e;
        C0464d.T(r410, r22, r104);
        C0126h r105 = C0128j.g;
        Object r452 = r14;
        if (r22.f6495O == false) goto L56;
    L57:
        f5.f.w(r85, r22, r85, r105);
    L58:
        C0126h r03 = C0128j.f1285d;
        C0464d.T(r03, r22, r35);
        InterfaceC1006q r36 = androidx.compose.foundation.layout.c.i(r53, 52);
        if (r76 != null) goto L62;
        long r20 = C1292u.f13067c;
    L61:
        int r462 = r17;
        C1003n r86 = r53;
        List r142 = r62;
        long r54 = r20;
        F.d r18 = F.e.f2236a;
        InterfaceC1006q r37 = androidx.compose.foundation.a.b(r36, r54, r18);
        float r63 = 1;
        if (r76 != null) goto L67;
        long r202 = X0.f8099a;
    L66:
        Object r55 = r122;
        Object r472 = r13;
        InterfaceC1006q r38 = AbstractC1812s.b(r37, r63, r202, r18);
        B0.F r64 = AbstractC0019m.e(C0991b.f11144e, false);
        int r123 = r22.f6496P;
        InterfaceC0473h0 r132 = r22.m();
        InterfaceC1006q r39 = AbstractC0990a.d(r22, r38);
        r22.W();
        if (r22.f6495O == false) goto L71;
        r22.l(r115);
    L72:
        C0464d.T(r153, r22, r64);
        C0464d.T(r410, r22, r132);
        if (r22.f6495O == false) goto L75;
    L76:
        f5.f.w(r123, r22, r123, r105);
    L77:
        C0464d.T(r03, r22, r39);
        androidx.compose.foundation.layout.a r04 = androidx.compose.foundation.layout.a.f8989a;
        if (r76 != null) goto L85;
        r22.T(931362331);
        C1628f r310 = AbstractC0552a.f7629d;
        if (r310 == null) goto L82;
        C1628f r203 = r310;
    L83:
        P.Z.a(r203, null, null, X0.f8099a, r22, 3120, 4);
        r22.p(false);
    L90:
        r22.T(931372648);
        if (r94 == false) goto L93;
        boolean r311 = r42;
    L98:
        if (r311 == false) goto L100;
        InterfaceC1006q r05 = AbstractC1812s.b(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.i(r04.a(r86, C0991b.f11148n), 15), G2.f7773c, r18), 2, C1292u.f13067c, r18);
        boolean r19 = false;
        AbstractC0019m.a(r05, r22, 0);
    L101:
        r22.p(r19);
        r22.p(true);
        if (r76 == null) goto L107;
        String r06 = r76.f8399b;
        if (r06 == null) goto L107;
    L106:
        String r204 = r06;
        if (r76 != null) goto L111;
        long r07 = X0.f8099a;
    L112:
        P.r1.b(r204, null, r07, K2.h.B(11), null, 0, null, 0, 2, false, 1, 0, null, r22, 3072, 3120, 120818);
        r22.p(true);
        r02 = this;
        r47 = r522;
        r122 = r55;
        r53 = r86;
        r15 = r432;
        r32 = r442;
        r14 = r452;
        r17 = r462;
        r13 = r472;
        r62 = r142;
        goto L40
    L111:
        r07 = X0.f8100b;
    L107:
        r06 = "Add member";
        goto L106
    L100:
        r19 = false;
        goto L101
    L93:
        Set r124 = (Set) r55;
        if (r76 == null) goto L96;
        String r312 = r76.f8398a;
    L97:
        r311 = AbstractC1545k.q0(r124, r312);
        goto L98
    L96:
        r312 = null;
        goto L97
    L82:
        C1627e r313 = new C1627e("Outlined.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r411 = AbstractC1619G.f15121a;
        l0.U r412 = new l0.U(C1292u.f13066b);
        S.P0 r65 = new S.P0(4);
        r65.j(19.0f, 13.0f);
        r65.g(-6.0f);
        r65.n(6.0f);
        r65.g(-2.0f);
        r65.n(-6.0f);
        r65.f(5.0f);
        r65.n(-2.0f);
        r65.g(6.0f);
        r65.m(5.0f);
        r65.g(2.0f);
        r65.n(6.0f);
        r65.g(6.0f);
        r65.n(2.0f);
        r65.c();
        C1627e.a(r313, r65.f6391b, r412);
        C1628f r314 = r313.b();
        AbstractC0552a.f7629d = r314;
        r203 = r314;
        goto L83
    L85:
        if (r94 == false) goto L89;
        N1 r133 = (N1) r472;
        if (r133.f7919d == null) goto L89;
        r22.T(931366060);
        I2.b.a(r133.b(), r133.a(), 50, r133.f7919d, r22, 384);
        r22.p(false);
    L89:
        r22.T(931369205);
        String r315 = K5.f.B0(1, r76.f8399b).toUpperCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(r315, "toUpperCase(...)");
        P.r1.b(r315, null, X0.f8099a, K2.h.B(19), null, 0, null, 0, 0, false, 0, 0, null, r22, 3456, 0, 131058);
        r22.p(false);
        goto L90
    L75:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r123)) == true) goto L77;
    L71:
        r22.f0();
        goto L72
    L67:
        r202 = G2.f7774d;
        goto L66
    L62:
        r20 = G2.f7772b;
        goto L61
    L56:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r85)) == true) goto L58;
    L52:
        r22.f0();
    L48:
        r33 = new F2(r76, r84, r94, r48, r152);
        r22.c0(r33);
        goto L49
    L44:
        r93 = null;
        goto L45
    L113:
        Object r443 = r32;
        C1003n r87 = r53;
        List r482 = r62;
        Object r56 = r122;
        Object r473 = r13;
        Object r453 = r14;
        Object r433 = r15;
        r22.p(false);
        r22.T(-734536252);
        r17 = r17;
        if (r482.size() >= r17) goto L116;
        AbstractC0005b.b(r22, AbstractC0028w.x(r17 - r482.size()));
    L116:
        r22.p(false);
        r22.p(true);
        r02 = this;
        r45 = r502;
        r122 = r56;
        r53 = r87;
        r15 = r433;
        r32 = r443;
        r14 = r453;
        r13 = r473;
        goto L28
    L36:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r92)) == true) goto L38;
    L32:
        r22.f0();
        goto L33
    L117:
        r22.p(false);
        r22.p(true);
        return r11;
    L24:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r73)) == true) goto L26;
    L20:
        r22.f0();
        goto L21
    L14:
        if (r22.z() == false) goto L17;
        r22.N();
        return r11;
    L119:
        int r316 = 2;
        C0029x r08 = (C0029x) r50;
        C0488p r413 = (C0488p) r51;
        int r77 = ((Number) r52).intValue();
        kotlin.jvm.internal.l.g(r08, "$this$PageFrame");
        if ((r77 & 6) != 0) goto L126;
        if (r413.f(r08) == false) goto L124;
        r316 = 4;
    L124:
        r77 = r77 | r316;
    L126:
        if ((19 & r77) == 18) goto L128;
    L131:
        if (r42 == false) goto L134;
        C1628f r23 = v0.c.P();
    L133:
        C1628f r21 = r23;
        if (r42 == false) goto L138;
        String r24 = "Waiting for acceptance";
    L137:
        String r222 = r24;
        if (r42 == false) goto L142;
        String r25 = "Your family member needs to accept the invitation and enable sharing.";
    L143:
        G2.e(r21, r222, r25, false, r413, 0, 8);
        final S.X r125 = (S.X) r122;
        O1 r106 = (O1) r10;
        String r212 = r106.b((String) r125.getValue());
        if (r42 == false) goto L147;
        String r26 = "No location shared yet";
    L148:
        G2.j(r212, r26, I2.b.E(), null, false, false, null, r413, 0, 120);
        if (r42 == true) goto L152;
        r413.T(1540669281);
        G2.d("What you can do", r413, 6);
        G2.f("Invite the person to your circle. Members must opt in to sharing their number and live location.", false, 0, r413, 6, 6);
        r413.p(false);
    L153:
        AbstractC0005b.b(r413, AbstractC0028w.y(r08, r53, 1.0f));
        boolean r27 = this.f8286b;
        if (r27 == false) goto L157;
        String r317 = "View Invite QR / Code";
    L156:
        String r213 = r317;
        r413.T(49714726);
        final S.X r318 = (S.X) r13;
        boolean r57 = r413.f(r318);
        Object r66 = r413.I();
        if (r57 == true) goto L161;
        if (r66 == r14) goto L161;
    L162:
        r413.p(false);
        G2.a(r213, null, r27, false, null, (B5.a) ((I5.e) r66), r413, 0, 26);
        if (r42 == false) goto L166;
        String r28 = "Back to Phone Tracker";
    L165:
        String r214 = r28;
        boolean r232 = !r42;
        r413.T(49718971);
        final P1 r134 = (P1) r15;
        boolean r110 = r413.f(r12) | ((r413.f(r125) | r413.f(r318)) | r413.f(r134));
        Object r29 = r413.I();
        if (r110 == true) goto L170;
        if (r29 == r14) goto L170;
    L171:
        r413.p(false);
        G2.a(r214, null, r232, false, null, (B5.a) r29, r413, 0, 26);
    L172:
        return r11;
    L170:
        final B5.c r143 = this.f8289e;
        final S.X r154 = (S.X) r32;
        r29 = new C0597k2(r125, r134, r143, r154, r318);
        r413.c0(r29);
        goto L171
    L166:
        r28 = "Try Another Number";
    L161:
        r66 = new C0569d2((S.X) r32, r318, 5);
        r413.c0(r66);
        goto L162
    L157:
        r317 = "Invite to Family";
        goto L156
    L152:
        r413.T(49706322);
        G2.f("Invitation delivery is not tracked. They choose whether to include a number.", false, 0, r413, 6, 6);
        r413.p(false);
        goto L153
    L147:
        r26 = f5.f.r("Number region: ", r106.a());
        goto L148
    L142:
        r25 = "This number has no location shared with you at the moment.";
        goto L143
    L138:
        r24 = "Location unavailable";
        goto L137
    L134:
        r23 = AbstractC1693g.G();
        goto L133
    L128:
        if (r413.z() == false) goto L131;
        r413.N();
        goto L172
    L173:
        C0488p r414 = (C0488p) r51;
        int r88 = ((Number) r52).intValue();
        kotlin.jvm.internal.l.g((C0029x) r50, "$this$PageFrame");
        if ((r88 & 17) == 16) goto L176;
    L179:
        G2.e(AbstractC0552a.J(), "Share with your family?", "Allow family members to see your location and find your phone when sharing is on.", false, r414, 432, 8);
        C0602m r319 = (C0602m) r32;
        r414.T(49471123);
        S.X r135 = (S.X) r13;
        boolean r210 = r414.f(r135);
        Object r89 = r414.I();
        S.X r126 = (S.X) r122;
        if (r210 == true) goto L182;
        if (r89 == r14) goto L182;
    L183:
        B5.a r223 = (B5.a) r89;
        r414.p(false);
        r414.T(49471862);
        boolean r211 = r414.f(r12);
        Object r58 = r414.I();
        if (r211 == true) goto L186;
        if (r58 == r14) goto L186;
    L187:
        r414.p(false);
        boolean r111 = r02.f8286b;
        AbstractC0552a.p((String) r10, r319.f8425c, r111, (String) r15, false, r223, (B5.a) r58, r414, 24576);
        r414.T(49474547);
        boolean r116 = r414.f(r135);
        Object r215 = r414.I();
        if (r116 == true) goto L190;
        if (r215 == r14) goto L190;
    L191:
        r414.p(false);
        G2.a("Not Now", null, true, false, null, (B5.a) r215, r414, 390, 26);
    L192:
        return r11;
    L190:
        r215 = new X1(r126, r135, 7);
        r414.c0(r215);
    L186:
        r58 = new G(r12, 11);
        r414.c0(r58);
    L182:
        r89 = new X1(r126, r135, 6);
        r414.c0(r89);
        goto L183
    L176:
        if (r414.z() == false) goto L179;
        r414.N();
        goto L192
    }

    public C0577f2(ArrayList r22, B5.a r32, B5.a r42, B5.c r52, N1 r6, boolean r7, Set r8) {
        this.f8285a = 2;
        this.f8290f = r22;
        this.f8291l = r32;
        this.f8292m = r42;
        this.f8289e = r52;
        this.f8287c = r6;
        this.f8286b = r7;
        this.f8288d = r8;
    }

    public C0577f2(boolean r22, O1 r32, S.X r42, S.X r52, P1 r6, B5.c r7, S.X r8) {
        this.f8285a = 1;
        this.f8286b = r22;
        this.f8290f = r32;
        this.f8287c = r42;
        this.f8288d = r52;
        this.f8291l = r6;
        this.f8289e = r7;
        this.f8292m = r8;
    }
}
