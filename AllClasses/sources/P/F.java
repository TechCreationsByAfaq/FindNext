package P;

import S.C0464d;
import S.C0479k0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0501x;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import p5.AbstractC1545k;
import u.C1750c;
import u.C1760m;
import v.AbstractC1816w;
import v.C1815v;
import z.C1982b;

/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4820a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final A.h0 f4821b = null;

    static {
        float r02 = 8;
        f4820a = r02;
        androidx.compose.foundation.layout.b.a(2, r02);
        f4821b = androidx.compose.foundation.layout.b.a(2, r02);
        androidx.compose.foundation.layout.b.a(2, r02);
    }

    public static final void a(boolean r43, B5.a r44, a0.a r45, C1003n r46, boolean r47, l0.S r48, H0 r49, K0 r50, C1815v r51, C0488p r52, int r53) {
        r52.U(-1711985619);
        if (r52.g(r43) == false) goto L5;
        int r12 = 4;
    L6:
        int r13 = r53 | r12;
        if (r52.h(r44) == false) goto L9;
        int r22 = 32;
    L10:
        int r14 = (r13 | r22) | 307981312;
        if ((306783379 & r14) == 306783378) goto L13;
    L16:
        r52.P();
        if ((r53 & 1) != 0) goto L19;
    L22:
        C1003n r23 = C1003n.f11167a;
        float r42 = T.f4958a;
        float r410 = R.g.f6065a;
        l0.S r411 = N0.a(11, r52);
        G r54 = (G) r52.k(I.f4895a);
        H0 r6 = r54.f4837O;
        if (r6 != null) goto L25;
        long r25 = C1292u.f13070f;
        long r19 = I.c(r54, R.g.f6080r);
        int r7 = R.g.f6083u;
        long r21 = I.c(r54, r7);
        long r232 = I.c(r54, r7);
        long r27 = C1292u.b(0.38f, I.c(r54, 18));
        int r72 = R.g.f6081s;
        long r8 = I.c(r54, r72);
        float r10 = R.g.f6073k;
        long r29 = C1292u.b(r10, r8);
        long r31 = C1292u.b(r10, I.c(r54, r72));
        long r33 = I.c(r54, R.g.f6076n);
        long r35 = C1292u.b(R.g.f6068d, I.c(r54, R.g.f6074l));
        long r37 = I.c(r54, R.g.f6079q);
        int r73 = R.g.f6082t;
        r6 = new H0(r25, r19, r21, r232, r25, r27, r29, r31, r33, r35, r37, I.c(r54, r73), I.c(r54, r73));
        r54.f4837O = r6;
    L25:
        float r222 = R.g.f6067c;
        K0 r55 = new K0(r222, R.g.f6072i, R.g.f6070f, R.g.g, R.g.f6066b, r222);
        int r15 = r14 & (-2143289345);
        long r74 = I.d(R.g.f6077o, r52);
        long r9 = C1292u.f13070f;
        C1292u.b(R.g.f6069e, I.d(R.g.f6075m, r52));
        float r32 = R.g.j;
        float r11 = R.g.f6071h;
        if (r43 == false) goto L28;
        r74 = r9;
    L28:
        if (r43 == false) goto L30;
        r32 = r11;
    L30:
        boolean r17 = true;
        int r02 = r15;
        C1003n r16 = r23;
        C1815v r212 = AbstractC1816w.a(r32, r74);
        l0.S r18 = r411;
        K0 r20 = r55;
        H0 r192 = r6;
    L31:
        r52.q();
        int r223 = (((r02 << 3) & 896) | ((r02 & 14) | 12582960)) | 102263808;
        b(r43, r16, r44, r17, r45, x1.a(R.g.f6078p, r52), r18, r192, r20, r212, T.f4958a, f4821b, r52, r223, 224256);
        C1003n r412 = r16;
        boolean r56 = r17;
        l0.S r62 = r18;
        H0 r75 = r192;
        K0 r82 = r20;
        C1815v r92 = r212;
    L32:
        C0481l0 r112 = r52.s();
        if (r112 == null) goto L36;
        r112.f6460d = new C(r43, r44, r45, r412, r56, r62, r75, r82, r92, r53);
        return;
    L36:
        return;
    L19:
        if (r52.x() == true) goto L22;
        r52.N();
        r02 = r14 & (-2143289345);
        r16 = r46;
        r17 = r47;
        r18 = r48;
        r192 = r49;
        r20 = r50;
        r212 = r51;
        goto L31
    L13:
        if (r52.z() == false) goto L16;
        r52.N();
        r412 = r46;
        r56 = r47;
        r62 = r48;
        r75 = r49;
        r82 = r50;
        r92 = r51;
        goto L32
    L9:
        r22 = 16;
        goto L10
    L5:
        r12 = 2;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void b(boolean r31, C1003n r32, B5.a r33, boolean r34, a0.a r35, M0.J r36, l0.S r37, H0 r38, K0 r39, C1815v r40, float r41, A.h0 r42, C0488p r43, int r44, int r45) {
        r43.U(402951308);
        if ((r44 & 6) == 0) goto L5;
        int r02 = r44;
    L11:
        if ((r44 & 48) == 0) goto L13;
    L17:
        int r17 = 256;
        if ((r44 & 384) != 0) goto L25;
        if (r43.h(r33) == false) goto L22;
        int r18 = 256;
    L23:
        r02 = r02 | r18;
        goto L25
    L22:
        r18 = 128;
    L25:
        int r19 = 1024;
        if ((r44 & 3072) == 0) goto L28;
    L32:
        int r21 = 8192;
        if ((r44 & 24576) != 0) goto L40;
        if (r43.h(r35) == false) goto L37;
        int r23 = 16384;
    L38:
        r02 = r02 | r23;
        goto L40
    L37:
        r23 = 8192;
    L40:
        int r25 = 65536;
        if ((r44 & 196608) != 0) goto L48;
        if (r43.f(r36) == false) goto L45;
        int r27 = 131072;
    L46:
        r02 = r02 | r27;
        goto L48
    L45:
        r27 = 65536;
    L48:
        if ((r44 & 1572864) != 0) goto L55;
        if (r43.h(null) == false) goto L52;
        int r272 = 1048576;
    L53:
        r02 = r02 | r272;
        goto L55
    L52:
        r272 = 524288;
    L55:
        if ((r44 & 12582912) != 0) goto L62;
        if (r43.h(null) == false) goto L59;
        int r273 = 8388608;
    L60:
        r02 = r02 | r273;
        goto L62
    L59:
        r273 = 4194304;
    L62:
        if ((r44 & 100663296) != 0) goto L69;
        if (r43.h(null) == false) goto L66;
        int r274 = 67108864;
    L67:
        r02 = r02 | r274;
        goto L69
    L66:
        r274 = 33554432;
    L69:
        if ((r44 & 805306368) != 0) goto L76;
        if (r43.f(r37) == false) goto L73;
        int r275 = 536870912;
    L74:
        r02 = r02 | r275;
        goto L76
    L73:
        r275 = 268435456;
    L76:
        if ((r45 & 6) == 0) goto L78;
        int r276 = r45;
    L84:
        if ((r45 & 48) != 0) goto L91;
        if (r43.f(r39) == false) goto L88;
        int r182 = 32;
    L89:
        r276 = r276 | r182;
        goto L91
    L88:
        r182 = 16;
    L91:
        if ((r45 & 384) != 0) goto L99;
        if (r43.f(r40) == true) goto L96;
        r17 = 128;
    L96:
        r276 = r276 | r17;
    L99:
        if ((r45 & 3072) != 0) goto L106;
        if (r43.c(r41) == false) goto L103;
        r19 = 2048;
    L103:
        r276 = r276 | r19;
    L106:
        if ((r45 & 24576) != 0) goto L113;
        if (r43.f(r42) == false) goto L110;
        r21 = 16384;
    L110:
        r276 = r276 | r21;
    L113:
        if ((r45 & 196608) != 0) goto L119;
        if (r43.f(null) == false) goto L117;
        r25 = 131072;
    L117:
        r276 = r276 | r25;
    L119:
        if ((r02 & 306783379) == 306783378) goto L121;
    L126:
        r43.T(2072749057);
        Object r12 = C0480l.f6456a;
        Object r46 = r43.I();
        if (r46 != r12) goto L129;
        r46 = new z.j();
        r43.c0(r46);
    L129:
        z.j r47 = (z.j) r46;
        r43.p(false);
        InterfaceC1006q r192 = K0.k.a(r32, false, C0432t.f5421c);
        if (r34 == true) goto L135;
        if (r31 == false) goto L134;
        long r22 = r38.j;
    L133:
        long r212 = r22;
        r43.T(2072762384);
        if (r39 != null) goto L141;
        z.j r20 = r47;
        long r11 = r212;
        C1760m r48 = null;
        ?? r7 = 0;
        int r13 = 2;
    L186:
        r43.p(r7);
        if (r48 == null) goto L190;
        float r03 = ((Y0.e) r48.f15790b.getValue()).f7350a;
    L189:
        float r172 = r03;
        int r9 = r7;
        a0.a r183 = a0.f.b(-577614814, new D(r38, r34, r31, r35, r36, r41, r42), r43);
        C0501x r04 = j1.f5210a;
        long r05 = I.b(r11, r43);
        C0501x r310 = j1.f5210a;
        float r52 = ((Y0.e) r43.k(r310)).f7350a + r9;
        C0479k0 r06 = M.f4922a.a(new C1292u(r05));
        C0479k0 r14 = r310.a(new Y0.e(r52));
        C0479k0[] r132 = new C0479k0[r13];
        r132[r9] = r06;
        r132[1] = r14;
        C0464d.b(r132, a0.f.b(-1164547968, new i1(r192, r37, r11, r52, r40, r31, r20, r34, r33, r172, r183), r43), r43, 56);
    L192:
        C0481l0 r15 = r43.s();
        if (r15 == null) goto L196;
        r15.f6460d = new E(r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r44, r45);
        return;
    L196:
        return;
    L190:
        r03 = (float) r7;
        goto L189
    L141:
        int r07 = ((r02 >> 9) & 14) | ((r276 << 3) & 896);
        Object r24 = r43.I();
        if (r24 != r12) goto L144;
        r24 = new c0.q();
        r43.c0(r24);
    L144:
        c0.q r26 = (c0.q) r24;
        Object r311 = r43.I();
        if (r311 != r12) goto L147;
        r311 = C0464d.M(null, S.Q.f6396f);
        r43.c0(r311);
    L147:
        S.X r53 = (S.X) r311;
        boolean r312 = r43.f(r47);
        Object r6 = r43.I();
        if (r312 == true) goto L150;
        if (r6 == r12) goto L150;
    L151:
        C0464d.f((B5.e) r6, r43, r47);
        z.i r62 = (z.i) AbstractC1545k.B0(r26);
        if (r34 == true) goto L155;
        float r28 = r39.f4915f;
    L167:
        Object r313 = r43.I();
        if (r313 != r12) goto L170;
        z.j r232 = r47;
        r313 = new C1750c(new Y0.e(r28), u.n0.f15800c, null, 12);
        r43.c0(r313);
    L171:
        C1750c r72 = (C1750c) r313;
        Y0.e r8 = new Y0.e(r28);
        boolean r314 = r43.h(r72) | r43.c(r28);
        if (((r07 & 14) ^ 6) <= 4) goto L176;
        if (r43.g(r34) == false) goto L176;
    L177:
        boolean r08 = true;
    L179:
        boolean r09 = (r08 | r314) | r43.h(r62);
        Object r315 = r43.I();
        if (r09 == true) goto L184;
        if (r315 == r12) goto L184;
        r11 = r212;
        r20 = r232;
        r13 = 2;
    L185:
        C0464d.f((B5.e) r315, r43, r8);
        r48 = r72.f15698c;
        r7 = 0;
    L184:
        r11 = r212;
        r20 = r232;
        r13 = 2;
        J0 r92 = new J0(r72, r28, r34, r62, r53, null);
        r43.c0(r92);
        r315 = r92;
    L176:
        if ((r07 & 6) == 4) goto L177;
        r08 = false;
        goto L179
    L170:
        r232 = r47;
        goto L171
    L155:
        if ((r62 instanceof z.l) == false) goto L158;
        r28 = r39.f4911b;
        goto L167
    L158:
        if ((r62 instanceof z.g) == false) goto L161;
        r28 = r39.f4913d;
        goto L167
    L161:
        if ((r62 instanceof z.d) == false) goto L164;
        r28 = r39.f4912c;
        goto L167
    L164:
        if ((r62 instanceof C1982b) == false) goto L166;
        r28 = r39.f4914e;
        goto L167
    L166:
        r28 = r39.f4910a;
    L150:
        r6 = new I0(r47, r26, null);
        r43.c0(r6);
        goto L151
    L134:
        r22 = r38.f4888e;
        goto L133
    L135:
        if (r31 == true) goto L137;
        r22 = r38.f4884a;
        goto L133
    L137:
        r22 = r38.f4891i;
        goto L133
    L121:
        if ((r276 & 74899) != 74898) goto L126;
        if (r43.z() == false) goto L126;
        r43.N();
        goto L192
    L78:
        if (r43.f(r38) == false) goto L80;
        int r277 = 4;
    L81:
        r276 = r45 | r277;
        goto L84
    L80:
        r277 = 2;
        goto L81
    L28:
        if (r43.g(r34) == false) goto L30;
        int r316 = 2048;
    L31:
        r02 = r02 | r316;
        goto L32
    L30:
        r316 = 1024;
        goto L31
    L13:
        if (r43.f(r32) == false) goto L15;
        int r29 = 32;
    L16:
        r02 = r02 | r29;
        goto L17
    L15:
        r29 = 16;
        goto L16
    L5:
        if (r43.g(r31) == false) goto L7;
        int r010 = 4;
    L8:
        r02 = r010 | r44;
        goto L11
    L7:
        r010 = 2;
        goto L8
    }

    public static final void c(a0.a r20, M0.J r21, long r22, long r24, long r26, float r28, A.h0 r29, C0488p r30, int r31) {
        r30.U(-782878228);
        if ((r31 & 6) == 0) goto L5;
        int r6 = r31;
    L11:
        if ((r31 & 48) != 0) goto L18;
        if (r30.f(r21) == false) goto L15;
        int r7 = 32;
    L16:
        r6 = r6 | r7;
        goto L18
    L15:
        r7 = 16;
    L18:
        if ((r31 & 384) != 0) goto L25;
        if (r30.e(r22) == false) goto L22;
        int r72 = 256;
    L23:
        r6 = r6 | r72;
        goto L25
    L22:
        r72 = 128;
    L25:
        if ((r31 & 3072) != 0) goto L32;
        if (r30.h(null) == false) goto L29;
        int r73 = 2048;
    L30:
        r6 = r6 | r73;
        goto L32
    L29:
        r73 = 1024;
    L32:
        if ((r31 & 24576) != 0) goto L39;
        if (r30.h(null) == false) goto L36;
        int r74 = 16384;
    L37:
        r6 = r6 | r74;
        goto L39
    L36:
        r74 = 8192;
    L39:
        if ((196608 & r31) != 0) goto L46;
        if (r30.h(null) == false) goto L43;
        int r75 = 131072;
    L44:
        r6 = r6 | r75;
        goto L46
    L43:
        r75 = 65536;
    L46:
        if ((1572864 & r31) != 0) goto L54;
        if (r30.e(r24) == false) goto L50;
        int r9 = 1048576;
    L51:
        r6 = r6 | r9;
        goto L54
    L50:
        r9 = 524288;
    L54:
        if ((12582912 & r31) != 0) goto L62;
        if (r30.e(r26) == false) goto L58;
        int r12 = 8388608;
    L59:
        r6 = r6 | r12;
        goto L62
    L58:
        r12 = 4194304;
    L62:
        if ((100663296 & r31) != 0) goto L69;
        if (r30.c(r28) == false) goto L66;
        int r122 = 67108864;
    L67:
        r6 = r6 | r122;
        goto L69
    L66:
        r122 = 33554432;
    L69:
        if ((805306368 & r31) != 0) goto L76;
        if (r30.f(r29) == false) goto L73;
        int r123 = 536870912;
    L74:
        r6 = r6 | r123;
        goto L76
    L73:
        r123 = 268435456;
    L76:
        if ((r6 & 306783379) == 306783378) goto L78;
    L81:
        C0464d.b(new C0479k0[]{M.f4922a.a(new C1292u(r22)), r1.f5398a.a(r21)}, a0.f.b(1748799148, new A(r28, r29, r24, r20, r26), r30), r30, 56);
    L82:
        C0481l0 r124 = r30.s();
        if (r124 == null) goto L86;
        r124.f6460d = new B(r20, r21, r22, r24, r26, r28, r29, r31);
        return;
    L86:
        return;
    L78:
        if (r30.z() == false) goto L81;
        r30.N();
        goto L82
    L5:
        if (r30.h(r20) == false) goto L7;
        int r62 = 4;
    L8:
        r6 = r62 | r31;
        goto L11
    L7:
        r62 = 2;
        goto L8
    }
}
