package G;

import A.AbstractC0019m;
import C.C0110l;
import D0.C0126h;
import D0.C0128j;
import D0.InterfaceC0129k;
import E0.p1;
import E0.q1;
import P.O0;
import P.R0;
import P.S0;
import P.T0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import o5.C1514n;
import u.AbstractC1742A;
import u.AbstractC1751d;
import u.C1750c;
import u.C1760m;

/* loaded from: classes.dex */
public final class i0 extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2510a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2511b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2512c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2513d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2514e;

    public /* synthetic */ i0(Object r12, Object r22, Object r32, Object r42, int r52) {
        this.f2510a = r52;
        this.f2511b = r12;
        this.f2512c = r22;
        this.f2513d = r32;
        this.f2514e = r42;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r20, Object r21, Object r22) {
        switch(this.f2510a) {
            case 0: goto L75;
            default: goto L4;
        };
    L4:
        B5.e r12 = (B5.e) r20;
        C0488p r23 = (C0488p) r21;
        int r32 = ((Number) r22).intValue();
        if ((r32 & 6) != 0) goto L12;
        if (r23.h(r12) == false) goto L9;
        int r42 = 4;
    L10:
        r32 = r32 | r42;
        goto L12
    L9:
        r42 = 2;
    L12:
        if ((r32 & 19) == 18) goto L14;
    L17:
        T0 r43 = (T0) this.f2512c;
        T0 r52 = (T0) this.f2511b;
        boolean r44 = kotlin.jvm.internal.l.c(r52, r43);
        if (r44 == false) goto L20;
        int r122 = 150;
    L22:
        if (r44 == false) goto L32;
        ArrayList r7 = (ArrayList) this.f2513d;
        ArrayList r8 = new ArrayList(r7.size());
        int r9 = r7.size();
        int r10 = 0;
    L24:
        if (r10 >= r9) goto L30;
        Object r11 = r7.get(r10);
        if (r11 == null) goto L28;
        r8.add(r11);
    L28:
        r10 = r10 + 1;
        goto L24
    L30:
        if (r8.size() == 1) goto L32;
        int r15 = 75;
    L33:
        u.l0 r92 = new u.l0(r122, r15, AbstractC1742A.f15599c);
        boolean r6 = r23.f(r52);
        Object r72 = (P.S) this.f2514e;
        boolean r62 = r6 | r23.h(r72);
        Object r82 = r23.I();
        Object r112 = C0480l.f6456a;
        if (r62 == true) goto L36;
        if (r82 == r112) goto L36;
    L37:
        B5.a r102 = (B5.a) r82;
        Object r63 = r23.I();
        float r16 = 1.0f;
        if (r63 != r112) goto L43;
        if (r44 == true) goto L41;
        float r64 = 1.0f;
    L42:
        r63 = AbstractC1751d.a(r64);
        r23.c0(r63);
        goto L43
    L41:
        r64 = 0.0f;
    L43:
        C1750c r83 = (C1750c) r63;
        Boolean r73 = Boolean.valueOf(r44);
        boolean r65 = ((r23.h(r83) | r23.g(r44)) | r23.h(r92)) | r23.f(r102);
        Object r13 = r23.I();
        if (r65 == true) goto L48;
        if (r13 == r112) goto L48;
        Boolean r14 = r73;
        C1750c r18 = r83;
        Object r02 = r112;
    L49:
        C0464d.f((B5.e) r13, r23, r14);
        C1760m r66 = r18.f15698c;
        u.l0 r84 = new u.l0(r122, r15, AbstractC1742A.f15597a);
        Object r74 = r23.I();
        if (r74 != r02) goto L55;
        if (r44 == false) goto L54;
        r16 = 0.8f;
    L54:
        r74 = AbstractC1751d.a(r16);
        r23.c0(r74);
    L55:
        C1750c r75 = (C1750c) r74;
        Boolean r93 = Boolean.valueOf(r44);
        boolean r103 = (r23.h(r75) | r23.g(r44)) | r23.h(r84);
        Object r113 = r23.I();
        if (r103 == true) goto L58;
        if (r113 == r02) goto L58;
    L59:
        C0464d.f((B5.e) r113, r23, r93);
        C1760m r45 = r75.f15698c;
        InterfaceC1006q r46 = androidx.compose.ui.graphics.a.b(C1003n.f11167a, ((Number) r45.f15790b.getValue()).floatValue(), ((Number) r45.f15790b.getValue()).floatValue(), ((Number) r66.f15790b.getValue()).floatValue(), 0.0f, null, false, 131064);
        boolean r67 = r23.f(r52);
        Object r76 = r23.I();
        if (r67 == true) goto L62;
        if (r76 == r02) goto L62;
    L63:
        InterfaceC1006q r47 = K0.k.a(r46, false, (B5.c) r76);
        B0.F r03 = AbstractC0019m.e(C0991b.f11140a, false);
        int r53 = r23.f6496P;
        InterfaceC0473h0 r68 = r23.m();
        InterfaceC1006q r48 = AbstractC0990a.d(r23, r47);
        InterfaceC0129k.g.getClass();
        B5.a r77 = C0128j.f1283b;
        r23.W();
        if (r23.f6495O == false) goto L66;
        r23.l(r77);
    L67:
        C0464d.T(C0128j.f1287f, r23, r03);
        C0464d.T(C0128j.f1286e, r23, r68);
        C0126h r04 = C0128j.g;
        if (r23.f6495O == false) goto L70;
    L71:
        f5.f.w(r53, r23, r53, r04);
    L72:
        C0464d.T(C0128j.f1285d, r23, r48);
        r12.invoke(r23, Integer.valueOf(r32 & 14));
        r23.p(true);
    L74:
        return C1514n.f14137a;
    L70:
        if (kotlin.jvm.internal.l.c(r23.I(), Integer.valueOf(r53)) == true) goto L72;
    L66:
        r23.f0();
    L62:
        r76 = new O0(r52, 0);
        r23.c0(r76);
    L58:
        r113 = new S0(r75, r44, r84, null);
        r23.c0(r113);
    L48:
        r14 = r73;
        r18 = r83;
        r02 = r112;
        r13 = new R0(r83, r44, r92, r102, null);
        r23.c0(r13);
    L36:
        r82 = new C0110l(15, r52, r72);
        r23.c0(r82);
    L32:
        r15 = 0;
        goto L33
    L20:
        r122 = 75;
        goto L22
    L14:
        if (r23.z() == false) goto L17;
        r23.N();
        goto L74
    L75:
        InterfaceC1006q r05 = (InterfaceC1006q) r20;
        C0488p r17 = (C0488p) r21;
        ((Number) r22).intValue();
        r17.T(-84507373);
        Object r24 = r17.I();
        Object r33 = C0480l.f6456a;
        if (r24 != r33) goto L78;
        r24 = new I.o();
        r17.c0(r24);
    L78:
        I.o r54 = (I.o) r24;
        l0.U r49 = (l0.U) this.f2511b;
        if ((r49 instanceof l0.U) == true) goto L81;
    L83:
        boolean r69 = true;
    L85:
        if (((q1) ((p1) r17.k(E0.A0.f1716r))).a() == false) goto L100;
        W r85 = (W) this.f2512c;
        if (r85.b() == false) goto L100;
        S0.B r78 = (S0.B) this.f2513d;
        long r94 = r78.f6626b;
        if (M0.I.b(r94) == false) goto L100;
        if (r69 == false) goto L100;
        r17.T(808320157);
        M0.I r610 = new M0.I(r94);
        boolean r95 = r17.h(r54);
        Object r104 = r17.I();
        if (r95 == true) goto L94;
        if (r104 == r33) goto L94;
    L95:
        C0464d.g(r78.f6625a, r610, (B5.e) r104, r17);
        boolean r611 = r17.h(r54);
        Object r96 = (S0.v) this.f2514e;
        boolean r410 = r17.f(r49) | (((r611 | r17.h(r96)) | r17.f(r78)) | r17.h(r85));
        Object r612 = r17.I();
        if (r410 == true) goto L98;
        if (r612 == r33) goto L98;
    L99:
        Object r06 = androidx.compose.ui.draw.a.c(r05, (B5.c) r612);
        r17.p(false);
    L101:
        r17.p(false);
        return r06;
    L98:
        Object r34 = new h0(r54, r96, r78, r85, (l0.U) this.f2511b, 0);
        r17.c0(r34);
        r612 = r34;
    L94:
        r104 = new g0(r54, null);
        r17.c0(r104);
    L100:
        r17.T(809534830);
        r17.p(false);
        r06 = C1003n.f11167a;
        goto L101
    L81:
        if (r49.f13033a != 16) goto L83;
        r69 = false;
        goto L85
    }
}
