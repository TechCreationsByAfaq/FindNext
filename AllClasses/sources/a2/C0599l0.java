package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0028w;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0428q0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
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
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import r0.C1632j;
import r0.C1635m;
import r0.C1636n;
import s5.AbstractC1693g;

/* renamed from: a2.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0599l0 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8401a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8402b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8403c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8405e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8406f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f8407l;

    public C0599l0(B5.a r22, String r32, B5.c r42, O1 r52, B5.a r6, B5.a r7) {
        this.f8401a = 2;
        this.f8404d = r22;
        this.f8402b = r32;
        this.f8403c = r42;
        this.f8405e = r52;
        this.f8406f = r6;
        this.f8407l = r7;
    }

    @Override // B5.f
    public final Object invoke(Object r59, Object r60, Object r61) {
        D3.f r12 = l0.M.f12997a;
        C1003n r32 = C1003n.f11167a;
        C1514n r14 = C1514n.f14137a;
        Object r15 = this.f8407l;
        Object r13 = C0480l.f6456a;
        Object r8 = this.f8405e;
        Object r122 = this.f8403c;
        Object r10 = this.f8406f;
        Object r11 = this.f8404d;
        Object r22 = this.f8402b;
        switch(this.f8401a) {
            case 0: goto L105;
            case 1: goto L72;
            case 2: goto L39;
            case 3: goto L27;
            default: goto L4;
        };
    L4:
        C0029x r16 = (C0029x) r59;
        C0488p r42 = (C0488p) r60;
        int r162 = ((Number) r61).intValue();
        kotlin.jvm.internal.l.g(r16, "$this$PageFrame");
        if ((r162 & 6) != 0) goto L12;
        if (r42.f(r16) == false) goto L9;
        int r18 = 4;
    L10:
        r162 = r162 | r18;
        goto L12
    L9:
        r18 = 2;
    L12:
        if ((r162 & 19) == 18) goto L14;
    L17:
        C1628f r7 = AbstractC0984a.f11118a;
        if (r7 == null) goto L20;
        C1628f r23 = r7;
        C1514n r33 = r14;
    L21:
        G2.e(r23, "Welcome to the family!", "You’ve joined your family circle. Your circle is ready to view.", true, r42, 3504, 0);
        G2.j((String) r22, (String) r11, v0.c.P(), null, true, false, null, r42, 24576, 104);
        AbstractC0005b.b(r42, AbstractC0028w.y(r16, r32, 1.0f));
        r42.T(49489327);
        S.X r02 = (S.X) r10;
        P1 r24 = (P1) r8;
        B5.c r34 = (B5.c) r122;
        boolean r17 = (r42.f(r02) | r42.f(r24)) | r42.f(r34);
        Object r52 = r42.I();
        if (r17 == true) goto L24;
        if (r52 == r13) goto L24;
    L25:
        r42.p(false);
        G2.a("Go to Family Map", null, false, false, null, (B5.a) r52, r42, 6, 30);
        return r33;
    L24:
        r52 = new M(r24, r34, (S.X) r15, r02, 4);
        r42.c0(r52);
        goto L25
    L20:
        C1627e r72 = new C1627e("Outlined.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r9 = AbstractC1619G.f15121a;
        l0.U r92 = new l0.U(C1292u.f13066b);
        ArrayList r53 = new ArrayList(32);
        r33 = r14;
        r53.add(new C1636n(9.0f, 16.17f));
        r53.add(new C1635m(4.83f, 12.0f));
        r53.add(new r0.u(-1.42f, 1.41f));
        r53.add(new C1635m(9.0f, 19.0f));
        r53.add(new C1635m(21.0f, 7.0f));
        r53.add(new r0.u(-1.41f, -1.41f));
        r53.add(new C1635m(9.0f, 16.17f));
        r53.add(C1632j.f15217c);
        C1627e.a(r72, r53, r92);
        C1628f r03 = r72.b();
        AbstractC0984a.f11118a = r03;
        r23 = r03;
        goto L21
    L14:
        if (r42.z() == false) goto L17;
        r42.N();
        return r14;
    L27:
        C0488p r19 = (C0488p) r60;
        int r35 = ((Number) r61).intValue();
        kotlin.jvm.internal.l.g((C0029x) r59, "$this$CardBox");
        if ((17 & r35) == 16) goto L30;
    L33:
        C0594k r04 = (C0594k) r11;
        P.r1.b(r04.f8377b, null, X0.f8100b, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r19, 196992, 0, 131034);
        X0.a(AbstractC0028w.p(new StringBuilder(), r04.f8379d, " m radius"), null, r19, 0, 2);
        boolean r242 = !K2.h.b((S.X) r10);
        r19.T(-2015359422);
        Q5.c r36 = (Q5.c) r8;
        boolean r05 = (r19.h(r04) | (r19.h(r36) | r19.h((Context) r22))) | r19.h((SharedPreferences) r122);
        Object r43 = r19.I();
        Object r44 = r43;
        if (r05 == true) goto L36;
        if (r43 == r13) goto L36;
    L37:
        r19.p(false);
        P.E0.i((B5.a) r44, null, r242, null, null, null, AbstractC0629t.f8599e, r19, 805306368, 506);
    L38:
        return r14;
    L36:
        Object r45 = new D0((Context) r22, (C0594k) r11, (SharedPreferences) r122, r36, (S.X) r10, (S.X) r15, 2);
        r19.c0(r45);
        r44 = r45;
        goto L37
    L30:
        if (r19.z() == false) goto L33;
        r19.N();
        goto L38
    L39:
        C0488p r46 = (C0488p) r60;
        int r54 = ((Number) r61).intValue();
        kotlin.jvm.internal.l.g((C0029x) r59, "$this$PageFrame");
        if ((r54 & 17) == 16) goto L42;
    L45:
        G2.e(I2.b.E(), "Find a connected phone", "Enter a family member’s phone number to check their shared location.", false, r46, 432, 8);
        G2.d("Country / region", r46, 6);
        FillElement r06 = androidx.compose.foundation.layout.c.f8990a;
        F.d r55 = X0.g;
        InterfaceC1006q r6 = AbstractC0984a.n(r06, r55);
        long r93 = C1292u.f13067c;
        InterfaceC1006q r110 = androidx.compose.foundation.layout.b.h(androidx.compose.foundation.a.d(androidx.compose.foundation.a.b(r6, r93, r12), false, null, null, (B5.a) r11, 7), 14);
        A.n0 r62 = A.l0.b(AbstractC0014h.f131a, C0991b.f11150p, r46, 48);
        int r73 = r46.f6496P;
        InterfaceC0473h0 r112 = r46.m();
        InterfaceC1006q r111 = AbstractC0990a.d(r46, r110);
        InterfaceC0129k.g.getClass();
        C0127i r152 = C0128j.f1283b;
        r46.W();
        if (r46.f6495O == false) goto L48;
        r46.l(r152);
    L49:
        C0464d.T(C0128j.f1287f, r46, r62);
        C0464d.T(C0128j.f1286e, r46, r112);
        C0126h r63 = C0128j.g;
        if (r46.f6495O == false) goto L52;
    L53:
        f5.f.w(r73, r46, r73, r63);
    L54:
        C0464d.T(C0128j.f1285d, r46, r111);
        O1 r82 = (O1) r8;
        String r113 = r82.f7927a;
        InterfaceC1006q r352 = androidx.compose.foundation.layout.b.h(androidx.compose.foundation.a.b(r32, G2.f7772b, F.e.a(10)), 8);
        long r28 = X0.f8099a;
        P.r1.b(r113, r352, r28, 0, null, 0, null, 0, 0, false, 0, 0, null, r46, 384, 0, 131064);
        P.r1.b(r82.a(), androidx.compose.foundation.layout.b.k(AbstractC0028w.x(1.0f), 12, 0.0f, 0.0f, 0.0f, 14), X0.f8100b, 0, R0.k.f6247e, 0, null, 0, 0, false, 0, 0, null, r46, 196992, 0, 131032);
        C1628f r114 = I2.b.f2998d;
        if (r114 != null) goto L58;
        C1627e r115 = new C1627e("Outlined.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r37 = AbstractC1619G.f15121a;
        l0.U r38 = new l0.U(C1292u.f13066b);
        ArrayList r64 = new ArrayList(32);
        r64.add(new C1636n(16.59f, 8.59f));
        r64.add(new C1635m(12.0f, 13.17f));
        r64.add(new C1635m(7.41f, 8.59f));
        r64.add(new C1635m(6.0f, 10.0f));
        r64.add(new r0.u(6.0f, 6.0f));
        r64.add(new r0.u(6.0f, -6.0f));
        r64.add(new r0.u(-1.41f, -1.41f));
        r64.add(C1632j.f15217c);
        C1627e.a(r115, r64, r38);
        r114 = r115.b();
        I2.b.f2998d = r114;
    L58:
        P.Z.a(r114, null, null, r28, r46, 3120, 4);
        r46.p(true);
        G2.d("Phone number", r46, 6);
        InterfaceC1006q r362 = androidx.compose.foundation.a.b(r06, r93, r55);
        G.V r07 = new G.V(123);
        r46.T(847772451);
        B5.c r123 = (B5.c) r122;
        boolean r116 = r46.f(r123);
        Object r39 = r46.I();
        if (r116 == true) goto L63;
        if (r39 == r13) goto L63;
        boolean r117 = false;
        Object r310 = r39;
    L64:
        r46.p(r117);
        AbstractC0428q0.a((String) r22, (B5.c) r310, r362, false, null, null, AbstractC0625s.f8549a, null, a0.f.b(1349525725, new O0(r82, 1), r46), null, r07, null, true, 0, 0, r55, null, r46, 12583296, 12779526, 48, 6126456);
        int r08 = r82.c((String) r22).length();
        if (9 <= r08) goto L67;
    L69:
        boolean r372 = false;
    L70:
        G2.a("Check Location", null, false, r372, null, (B5.a) r10, r46, 6, 22);
        G2.j("Location sharing required", "Members choose whether to include their number during live sharing. Numbers are self-reported.", AbstractC1693g.G(), null, true, false, null, r46, 24630, 104);
        G2.a("Share my number and location", null, true, false, null, (B5.a) r15, r46, 390, 26);
    L71:
        return r14;
    L67:
        if (r08 >= 17) goto L69;
        r372 = true;
    L63:
        r117 = false;
        Object r311 = new C0635u1(r123, 0);
        r46.c0(r311);
        r310 = r311;
        goto L64
    L52:
        if (kotlin.jvm.internal.l.c(r46.I(), Integer.valueOf(r73)) == true) goto L54;
    L48:
        r46.f0();
        goto L49
    L42:
        if (r46.z() == false) goto L45;
        r46.N();
        goto L71
    L72:
        C0488p r118 = (C0488p) r60;
        int r312 = ((Number) r61).intValue();
        kotlin.jvm.internal.l.g((C0029x) r59, "$this$ScreenColumn");
        if ((17 & r312) == 16) goto L75;
    L78:
        ArrayList r119 = (ArrayList) r11;
        if (r119.isEmpty() == false) goto L86;
        r118.T(50025887);
        FillElement r09 = androidx.compose.foundation.layout.c.f8990a;
        String r25 = (String) r22;
        X0.b(r09, X0.f8103e, a0.f.b(-1740451462, new C0586i(2, (C0575f0) r10, r25), r118), r118, 438, 0);
        if (r25 != null) goto L84;
        String r26 = "Open family circle";
    L85:
        X0.f(r26, r09, null, false, (B5.a) r8, r118, 48, 12);
        r118.p(false);
    L104:
        return r14;
    L84:
        r26 = "View family";
        goto L85
    L86:
        r118.T(50713250);
        Iterator r010 = r119.iterator();
    L88:
        if (r010.hasNext() == false) goto L103;
        C0571e0 r27 = (C0571e0) r010.next();
        Iterator r313 = ((List) r15).iterator();
    L91:
        if (r313.hasNext() == false) goto L95;
        Object r47 = r313.next();
        if (((C0598l) r47).f8398a.equals(r27.f8250a) == false) goto L91;
    L96:
        C0598l r48 = (C0598l) r47;
        InterfaceC1006q r65 = AbstractC0984a.n(androidx.compose.foundation.layout.c.f8990a, X0.g);
        r118.T(343475760);
        Object r314 = (B5.c) r122;
        boolean r56 = r118.f(r314) | r118.h(r27);
        Object r74 = r118.I();
        if (r56 == true) goto L101;
        if (r74 == r13) goto L101;
        boolean r57 = false;
    L102:
        r118.p(r57);
        X0.b(androidx.compose.foundation.a.d(r65, false, null, null, (B5.a) r74, 7), 0, a0.f.b(748594943, new C0586i(3, r48, r27), r118), r118, 384, 2);
    L101:
        r57 = false;
        r74 = new C0603m0(false ? 1 : 0, r314, r27);
        r118.c0(r74);
        goto L102
    L95:
        r47 = null;
        goto L96
    L103:
        r118.p(false);
        goto L104
    L75:
        if (r118.z() == false) goto L78;
        r118.N();
        goto L104
    L105:
        C0488p r315 = (C0488p) r60;
        int r49 = ((Number) r61).intValue();
        kotlin.jvm.internal.l.g((C0029x) r59, "$this$ScreenColumn");
        if ((17 & r49) == 16) goto L108;
    L111:
        C0571e0 r1110 = (C0571e0) r11;
        if (r1110 != null) goto L114;
        r315.T(1254536396);
        X0.a("This device no longer has a shared location.", null, r315, 6, 2);
        r315.p(false);
    L123:
        return r14;
    L114:
        r315.T(1254654847);
        FillElement r011 = androidx.compose.foundation.layout.c.f8990a;
        String r29 = (String) r22;
        AbstractC0623r1.g(r29, r1110.f8252c, androidx.compose.foundation.a.b(AbstractC0984a.n(androidx.compose.foundation.layout.c.d(r011, 280), X0.g), X0.f8103e, r12), r315, 384);
        X0.b(r011, 0, a0.f.b(1448573864, new O(r1110, 1), r315), r315, 390, 2);
        S.X r102 = (S.X) r10;
        boolean r252 = !((Boolean) r102.getValue()).booleanValue();
        r315.T(-2037719875);
        Q5.c r83 = (Q5.c) r8;
        B5.c r124 = (B5.c) r122;
        boolean r120 = r315.h(r83) | r315.h(r124);
        Object r210 = r315.I();
        S.X r153 = (S.X) r15;
        Object r211 = r210;
        if (r120 == true) goto L117;
        if (r210 == r13) goto L117;
    L118:
        r315.p(false);
        X0.f("Refresh location", r011, null, r252, (B5.a) r211, r315, 54, 4);
        String r012 = (String) r153.getValue();
        if (r012 == null) goto L122;
        X0.a(r012, null, r315, 0, 2);
    L122:
        r315.p(false);
    L117:
        Object r212 = new M(r83, r102, r153, r124);
        r315.c0(r212);
        r211 = r212;
        goto L118
    L108:
        if (r315.z() == false) goto L111;
        r315.N();
        goto L123
    }

    public C0599l0(C0594k r22, Q5.c r32, Context r42, SharedPreferences r52, S.X r6, S.X r7) {
        this.f8401a = 3;
        this.f8404d = r22;
        this.f8405e = r32;
        this.f8402b = r42;
        this.f8403c = r52;
        this.f8406f = r6;
        this.f8407l = r7;
    }

    public C0599l0(C0571e0 r22, String r32, Q5.c r42, B5.c r52, S.X r6, S.X r7) {
        this.f8401a = 0;
        this.f8404d = r22;
        this.f8402b = r32;
        this.f8405e = r42;
        this.f8403c = r52;
        this.f8406f = r6;
        this.f8407l = r7;
    }

    public C0599l0(String r22, String r32, S.X r42, P1 r52, B5.c r6, S.X r7) {
        this.f8401a = 4;
        this.f8402b = r22;
        this.f8404d = r32;
        this.f8406f = r42;
        this.f8405e = r52;
        this.f8403c = r6;
        this.f8407l = r7;
    }

    public C0599l0(ArrayList r22, String r32, B5.a r42, C0575f0 r52, List r6, B5.c r7) {
        this.f8401a = 1;
        this.f8404d = r22;
        this.f8402b = r32;
        this.f8405e = r42;
        this.f8406f = r52;
        this.f8407l = r6;
        this.f8403c = r7;
    }
}
