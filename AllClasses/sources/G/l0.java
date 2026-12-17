package G;

import M0.C0327f;
import S.C0481l0;
import S.C0495t;
import S.InterfaceC0490q;
import S0.C0504a;
import d4.AbstractC0984a;
import java.util.List;
import o5.C1514n;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class l0 extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2527a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2528b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2529c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2530d;

    public l0(int r22, m0 r32, kotlin.jvm.internal.t r42) {
        this.f2527a = 0;
        this.f2528b = r22;
        this.f2529c = r32;
        this.f2530d = r42;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r22) {
        int r12 = 11;
        int r23 = 3;
        C1514n r32 = C1514n.f14137a;
        Object r42 = this.f2530d;
        int r52 = 0;
        int r6 = this.f2528b;
        Object r7 = this.f2529c;
        int r8 = 1;
        switch(this.f2527a) {
            case 0: goto L55;
            case 1: goto L13;
            default: goto L4;
        };
    L4:
        B0.N r13 = (B0.N) r22;
        v.y0 r72 = (v.y0) r7;
        int r62 = -AbstractC0984a.w(r72.f16104s.f16097a.f(), 0, r6);
        boolean r73 = r72.f16105t;
        if (r73 == false) goto L7;
        int r9 = 0;
    L8:
        if (r73 == true) goto L11;
        r62 = 0;
    L11:
        A.X r74 = new A.X((B0.O) r42, r9, r62, r23);
        r13.f422a = true;
        r74.invoke(r13);
        r13.f422a = false;
        return r32;
    L7:
        r9 = r62;
        goto L8
    L13:
        InterfaceC0490q r14 = (InterfaceC0490q) r22;
        C0481l0 r75 = (C0481l0) r7;
        if (r75.f6461e != r6) goto L54;
        r.w r43 = (r.w) r42;
        if (kotlin.jvm.internal.l.c(r43, r75.f6462f) == false) goto L54;
        if ((r14 instanceof C0495t) == false) goto L54;
        long[] r92 = r43.f15077a;
        int r10 = r92.length - 2;
        if (r10 < 0) goto L54;
        int r11 = 0;
    L22:
        long r122 = r92[r11];
        if (((((~r122) << 7) & r122) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L51;
        int r15 = 8;
        int r142 = 8 - ((~(r11 - r10)) >>> 31);
    L25:
        if (r52 >= r142) goto L48;
        if ((r122 & 255) >= 128) goto L46;
        int r24 = (r11 << 3) + r52;
        Object r82 = r43.f15078b[r24];
        if (r43.f15079c[r24] == r6) goto L31;
        boolean r152 = true;
    L32:
        if (r152 == false) goto L42;
        C0495t r02 = (C0495t) r14;
        InterfaceC0490q r19 = r14;
        r02.f6575l.w(r82, r75);
        if ((r82 instanceof S.C) == false) goto L41;
        S.C r16 = (S.C) r82;
        long[] r20 = r92;
        if (((r.z) r02.f6575l.f877b).b(r16) == true) goto L38;
        r02.f6578o.x(r16);
    L38:
        r.z r03 = r75.g;
        if (r03 == null) goto L43;
        r03.g(r82);
    L43:
        if (r152 == false) goto L45;
        r43.e(r24);
    L45:
        int r04 = 8;
    L47:
        r122 = r122 >> r04;
        r52 = r52 + 1;
        r15 = r04;
        r8 = 1;
        r14 = r19;
        r92 = r20;
    L41:
        r20 = r92;
        goto L43
    L42:
        r19 = r14;
        goto L41
    L31:
        r152 = false;
        goto L32
    L46:
        r19 = r14;
        r20 = r92;
        r04 = r15;
        goto L47
    L48:
        InterfaceC0490q r192 = r14;
        int r17 = r8;
        long[] r202 = r92;
        if (r142 != r15) goto L54;
    L52:
        if (r11 == r10) goto L54;
        r11 = r11 + r17;
        r8 = r17;
        r14 = r192;
        r92 = r202;
        r52 = 0;
        goto L22
    L51:
        r192 = r14;
        r17 = r8;
        r202 = r92;
    L54:
        return r32;
    L55:
        K.L r05 = (K.L) r22;
        int r25 = AbstractC1756i.e(r6);
        S0.B r63 = null;
        m0 r76 = (m0) r7;
        switch(r25) {
            case 0: goto L273;
            case 1: goto L264;
            case 2: goto L250;
            case 3: goto L236;
            case 4: goto L235;
            case 5: goto L234;
            case 6: goto L233;
            case 7: goto L232;
            case 8: goto L226;
            case 9: goto L220;
            case 10: goto L216;
            case 11: goto L211;
            case 12: goto L206;
            case 13: goto L201;
            case 14: goto L197;
            case 15: goto L194;
            case 16: goto L193;
            case 17: goto L192;
            case 18: goto L191;
            case 19: goto L188;
            case 20: goto L185;
            case 21: goto L182;
            case 22: goto L179;
            case 23: goto L176;
            case 24: goto L173;
            case 25: goto L170;
            case 26: goto L169;
            case 27: goto L168;
            case 28: goto L163;
            case 29: goto L157;
            case 30: goto L151;
            case 31: goto L145;
            case 32: goto L140;
            case 33: goto L136;
            case 34: goto L121;
            case 35: goto L106;
            case 36: goto L105;
            case 37: goto L104;
            case 38: goto L103;
            case 39: goto L102;
            case 40: goto L95;
            case 41: goto L88;
            case 42: goto L85;
            case 43: goto L82;
            case 44: goto L78;
            case 45: goto L65;
            case 46: goto L58;
            default: goto L282;
        };
    L58:
        z0 r06 = r76.f2542h;
        if (r06 == null) goto L282;
        I.v r26 = r06.f2691b;
        if (r26 == null) goto L63;
        r06.f2691b = (I.v) r26.f2902b;
        S0.B r44 = (S0.B) r26.f2903c;
        r06.f2690a = new I.v(r12, r06.f2690a, r44);
        r06.f2692c = r44.f6625a.f3739a.length() + r06.f2692c;
        r63 = (S0.B) r26.f2903c;
    L63:
        if (r63 == null) goto L282;
        r76.f2544k.invoke(r63);
        goto L282
    L65:
        z0 r27 = r76.f2542h;
        if (r27 == null) goto L68;
        long r45 = r05.f3194f;
        r27.a(S0.B.a(r05.f3195h, r05.g, r45, 4));
    L68:
        z0 r07 = r76.f2542h;
        if (r07 == null) goto L282;
        I.v r28 = r07.f2690a;
        if (r28 == null) goto L75;
        I.v r46 = (I.v) r28.f2902b;
        if (r46 == null) goto L75;
        r07.f2690a = r46;
        r07.f2692c -= ((S0.B) r28.f2903c).f6625a.f3739a.length();
        r07.f2691b = new I.v(r12, r07.f2691b, (S0.B) r28.f2903c);
        r63 = (S0.B) r46.f2903c;
    L75:
        if (r63 == null) goto L282;
        r76.f2544k.invoke(r63);
        goto L282
    L85:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        long r18 = r05.f3194f;
        int r47 = M0.I.f3713c;
        int r110 = (int) (r18 & 4294967295L);
        r05.p(r110, r110);
        goto L282
    L88:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() > 0) goto L91;
    L94:
        r05.o();
        goto L282
    L91:
        if (r05.f() == false) goto L93;
        r05.m();
        goto L94
    L93:
        r05.n();
        goto L94
    L95:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() > 0) goto L98;
    L101:
        r05.o();
        goto L282
    L98:
        if (r05.f() == false) goto L100;
        r05.n();
        goto L101
    L100:
        r05.m();
        goto L101
    L102:
        r05.m();
        r05.o();
        goto L282
    L103:
        r05.n();
        r05.o();
        goto L282
    L104:
        r05.k();
        r05.o();
        goto L282
    L105:
        r05.j();
        r05.o();
        goto L282
    L106:
        K.V r111 = r05.f3193e;
        r111.f3232a = null;
        if (r05.g.f3739a.length() > 0) goto L109;
    L120:
        r05.o();
        goto L282
    L109:
        if (r05.f() == false) goto L115;
        r111.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L120;
        Integer r112 = r05.d();
        if (r112 == null) goto L120;
        int r113 = r112.intValue();
        r05.p(r113, r113);
        goto L120
    L115:
        r111.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L120;
        Integer r114 = r05.e();
        if (r114 == null) goto L120;
        int r115 = r114.intValue();
        r05.p(r115, r115);
        goto L120
    L121:
        K.V r116 = r05.f3193e;
        r116.f3232a = null;
        if (r05.g.f3739a.length() > 0) goto L124;
    L135:
        r05.o();
        goto L282
    L124:
        if (r05.f() == false) goto L130;
        r116.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L135;
        Integer r117 = r05.e();
        if (r117 == null) goto L135;
        int r118 = r117.intValue();
        r05.p(r118, r118);
        goto L135
    L130:
        r116.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L135;
        Integer r119 = r05.d();
        if (r119 == null) goto L135;
        int r120 = r119.intValue();
        r05.p(r120, r120);
        goto L135
    L136:
        r05.f3193e.f3232a = null;
        C0327f r121 = r05.g;
        if (r121.f3739a.length() <= 0) goto L139;
        int r123 = r121.f3739a.length();
        r05.p(r123, r123);
    L139:
        r05.o();
        goto L282
    L140:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L143;
        r05.p(0, 0);
    L143:
        r05.o();
        goto L282
    L168:
        r05.l();
        r05.o();
        goto L282
    L169:
        r05.i();
        r05.o();
        goto L282
    L170:
        r05.f3193e.f3232a = null;
        C0327f r124 = r05.g;
        if (r124.f3739a.length() <= 0) goto L282;
        r05.p(0, r124.f3739a.length());
        goto L282
    L173:
        List r08 = r05.a(C0236h.f2483q);
        if (r08 == null) goto L282;
        r76.a(r08);
        goto L282
    L176:
        List r09 = r05.a(C0236h.f2482p);
        if (r09 == null) goto L282;
        r76.a(r09);
        goto L282
    L179:
        List r010 = r05.a(C0236h.f2481o);
        if (r010 == null) goto L282;
        r76.a(r010);
        goto L282
    L182:
        List r011 = r05.a(C0236h.f2480n);
        if (r011 == null) goto L282;
        r76.a(r011);
        goto L282
    L185:
        List r012 = r05.a(C0236h.f2479m);
        if (r012 == null) goto L282;
        r76.a(r012);
        goto L282
    L188:
        List r013 = r05.a(C0236h.f2478l);
        if (r013 == null) goto L282;
        r76.a(r013);
        goto L282
    L191:
        r76.f2537b.d();
        goto L282
    L192:
        r76.f2537b.l();
        goto L282
    L193:
        r76.f2537b.b(false);
        goto L282
    L194:
        r05.f3193e.f3232a = null;
        C0327f r125 = r05.g;
        if (r125.f3739a.length() <= 0) goto L282;
        int r126 = r125.f3739a.length();
        r05.p(r126, r126);
        goto L282
    L197:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        r05.p(0, 0);
        goto L282
    L220:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        if (r05.f() == false) goto L225;
        r05.m();
        goto L282
    L225:
        r05.n();
        goto L282
    L226:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        if (r05.f() == false) goto L231;
        r05.n();
        goto L282
    L231:
        r05.m();
        goto L282
    L232:
        r05.m();
        goto L282
    L233:
        r05.n();
        goto L282
    L234:
        r05.k();
        goto L282
    L235:
        r05.j();
        goto L282
    L236:
        K.V r127 = r05.f3193e;
        r127.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        if (r05.f() == false) goto L245;
        r127.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        Integer r128 = r05.e();
        if (r128 == null) goto L282;
        int r129 = r128.intValue();
        r05.p(r129, r129);
        goto L282
    L245:
        r127.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        Integer r130 = r05.d();
        if (r130 == null) goto L282;
        int r131 = r130.intValue();
        r05.p(r131, r131);
        goto L282
    L250:
        K.V r132 = r05.f3193e;
        r132.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        if (r05.f() == false) goto L259;
        r132.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        Integer r133 = r05.d();
        if (r133 == null) goto L282;
        int r134 = r133.intValue();
        r05.p(r134, r134);
        goto L282
    L259:
        r132.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        Integer r135 = r05.e();
        if (r135 == null) goto L282;
        int r136 = r135.intValue();
        r05.p(r136, r136);
        goto L282
    L264:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        if (M0.I.b(r05.f3194f) == false) goto L270;
        r05.l();
        goto L282
    L270:
        if (r05.f() == false) goto L272;
        int r137 = M0.I.d(r05.f3194f);
        r05.p(r137, r137);
        goto L282
    L272:
        int r138 = M0.I.e(r05.f3194f);
        r05.p(r138, r138);
        goto L282
    L273:
        r05.f3193e.f3232a = null;
        if (r05.g.f3739a.length() <= 0) goto L282;
        if (M0.I.b(r05.f3194f) == false) goto L279;
        r05.i();
        goto L282
    L279:
        if (r05.f() == false) goto L281;
        int r139 = M0.I.e(r05.f3194f);
        r05.p(r139, r139);
        goto L282
    L281:
        int r140 = M0.I.d(r05.f3194f);
        r05.p(r140, r140);
    L282:
        return r32;
    L78:
        if (r76.f2540e == true) goto L80;
        r76.a(v0.c.W(new C0504a("\t", 1)));
        goto L282
    L80:
        ((kotlin.jvm.internal.t) r42).f12977a = false;
        goto L282
    L82:
        if (r76.f2540e == true) goto L84;
        r76.a(v0.c.W(new C0504a("\n", 1)));
        goto L282
    L84:
        r76.f2536a.f2399u.invoke(new S0.l(r76.f2545l));
        goto L282
    L145:
        if (r05.g.f3739a.length() <= 0) goto L149;
        y0 r141 = r05.f3196i;
        if (r141 == null) goto L149;
        int r143 = r05.h(r141, 1);
        r05.p(r143, r143);
    L149:
        r05.o();
        goto L282
    L151:
        if (r05.g.f3739a.length() <= 0) goto L155;
        y0 r144 = r05.f3196i;
        if (r144 == null) goto L155;
        int r145 = r05.h(r144, -1);
        r05.p(r145, r145);
    L155:
        r05.o();
        goto L282
    L157:
        if (r05.g.f3739a.length() <= 0) goto L161;
        M0.G r146 = r05.f3191c;
        if (r146 == null) goto L161;
        int r147 = r05.g(r146, 1);
        r05.p(r147, r147);
    L161:
        r05.o();
        goto L282
    L163:
        if (r05.g.f3739a.length() <= 0) goto L167;
        M0.G r148 = r05.f3191c;
        if (r148 == null) goto L167;
        int r149 = r05.g(r148, -1);
        r05.p(r149, r149);
    L167:
        r05.o();
        goto L282
    L201:
        if (r05.g.f3739a.length() <= 0) goto L282;
        y0 r150 = r05.f3196i;
        if (r150 == null) goto L282;
        int r151 = r05.h(r150, 1);
        r05.p(r151, r151);
        goto L282
    L206:
        if (r05.g.f3739a.length() <= 0) goto L282;
        y0 r153 = r05.f3196i;
        if (r153 == null) goto L282;
        int r154 = r05.h(r153, -1);
        r05.p(r154, r154);
        goto L282
    L211:
        if (r05.g.f3739a.length() <= 0) goto L282;
        M0.G r155 = r05.f3191c;
        if (r155 == null) goto L282;
        int r156 = r05.g(r155, 1);
        r05.p(r156, r156);
        goto L282
    L216:
        if (r05.g.f3739a.length() <= 0) goto L282;
        M0.G r157 = r05.f3191c;
        if (r157 == null) goto L282;
        int r158 = r05.g(r157, -1);
        r05.p(r158, r158);
        goto L282
    }

    public /* synthetic */ l0(Object r12, int r22, int r32, Object r42) {
        this.f2527a = r32;
        this.f2529c = r12;
        this.f2528b = r22;
        this.f2530d = r42;
        super(1);
    }
}
