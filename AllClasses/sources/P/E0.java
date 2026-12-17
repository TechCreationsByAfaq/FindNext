package P;

import A.AbstractC0019m;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import E0.C0173b0;
import E0.InterfaceC0184f;
import G.C0229b;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import a2.AbstractC0614p;
import androidx.compose.material3.MinimumInteractiveModifier;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import l0.C1292u;
import p5.AbstractC1545k;
import u.C1750c;
import u.C1760m;
import v.AbstractC1816w;
import v.C1815v;

/* loaded from: classes.dex */
public abstract class E0 {

    /* renamed from: a, reason: collision with root package name */
    public static final O.h f4819a = null;

    static {
        f4819a = new O.h(0.16f, 0.1f, 0.08f, 0.1f);
    }

    public static final void a(B5.a r35, a0.a r36, C1003n r37, a0.a r38, a0.a r39, a0.a r40, l0.S r41, long r42, long r44, long r46, long r48, float r50, c1.p r51, C0488p r52, int r53, int r54) {
        r52.U(-2081346864);
        if (r52.h(r35) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r53;
        int r12 = r03 | 384;
        int r22 = r54 & 8;
        if (r22 == 0) goto L11;
        r12 = r03 | 3456;
    L9:
        a0.a r04 = r38;
    L17:
        int r13 = r12 | 306208768;
        if ((306783379 & r13) == 306783378) goto L20;
    L23:
        r52.P();
        if ((r53 & 1) != 0) goto L26;
    L29:
        C1003n r32 = C1003n.f11167a;
        if (r22 == 0) goto L32;
        r04 = null;
    L32:
        float r23 = AbstractC0395a.f5021a;
        l0.S r24 = N0.a(R.b.f6037a, r52);
        long r55 = I.d(38, r52);
        long r7 = I.d(R.b.f6042f, r52);
        int r14 = r13 & (-2143289345);
        long r9 = I.d(R.b.f6038b, r52);
        long r11 = I.d(R.b.f6040d, r52);
        float r43 = AbstractC0395a.f5021a;
        a0.a r21 = r04;
        l0.S r222 = r24;
        C1003n r20 = r32;
        float r31 = r43;
        long r232 = r55;
        long r25 = r7;
        long r27 = r9;
        long r29 = r11;
        c1.p r322 = new c1.p();
    L33:
        r52.q();
        C1003n r26 = r20;
        a0.a r33 = r21;
        l0.S r6 = r222;
        long r72 = r232;
        long r92 = r25;
        long r112 = r27;
        long r132 = r29;
        float r15 = r31;
        c1.p r16 = r322;
        AbstractC0409h.c(r35, r36, r26, r33, r39, r40, r6, r72, r92, r112, r132, r15, r16, r52, r14 & 2147483646, 3456);
        C1003n r34 = r20;
        a0.a r45 = r21;
        l0.S r73 = r222;
        long r8 = r232;
        long r10 = r25;
        long r122 = r27;
        long r142 = r29;
        float r162 = r31;
        c1.p r17 = r322;
    L34:
        C0481l0 r62 = r52.s();
        if (r62 == null) goto L38;
        r62.f6460d = new C0405f(r35, r36, r34, r45, r39, r40, r73, r8, r10, r122, r142, r162, r17, r53, r54, 1);
        return;
    L38:
        return;
    L26:
        if (r52.x() == true) goto L29;
        r52.N();
        r14 = r13 & (-2143289345);
        r20 = r37;
        r222 = r41;
        r232 = r42;
        r25 = r44;
        r27 = r46;
        r29 = r48;
        r31 = r50;
        r322 = r51;
        r21 = r04;
        goto L33
    L20:
        if (r52.z() == false) goto L23;
        r52.N();
        r34 = r37;
        r73 = r41;
        r8 = r42;
        r10 = r44;
        r122 = r46;
        r142 = r48;
        r162 = r50;
        r17 = r51;
        r45 = r04;
        goto L34
    L11:
        if ((r53 & 3072) != 0) goto L9;
        r04 = r38;
        if (r52.h(r04) == false) goto L15;
        int r310 = 2048;
    L16:
        r12 = r12 | r310;
        goto L17
    L15:
        r310 = 1024;
        goto L16
    L5:
        r02 = 2;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    public static final void b(B5.a r26, InterfaceC1006q r27, boolean r28, l0.S r29, C0421n r30, C0430s r31, C1815v r32, A.h0 r33, a0.a r34, C0488p r35, int r36, int r37) {
        r35.U(650121315);
        if ((r36 & 6) == 0) goto L5;
        int r8 = r36;
    L11:
        if ((r36 & 48) != 0) goto L18;
        if (r35.f(r27) == false) goto L15;
        int r10 = 32;
    L16:
        r8 = r8 | r10;
        goto L18
    L15:
        r10 = 16;
    L18:
        if ((r36 & 384) != 0) goto L25;
        if (r35.g(r28) == false) goto L22;
        int r102 = 256;
    L23:
        r8 = r8 | r102;
        goto L25
    L22:
        r102 = 128;
    L25:
        if ((r36 & 3072) == 0) goto L27;
        l0.S r103 = r29;
    L36:
        if ((r36 & 24576) == 0) goto L38;
        C0421n r11 = r30;
    L47:
        if ((r36 & 196608) != 0) goto L55;
        C0430s r9 = r31;
        if ((r37 & 32) == 0) goto L51;
    L53:
        int r17 = 65536;
    L54:
        r8 = r8 | r17;
    L56:
        int r172 = r37 & 64;
        if (r172 == 0) goto L59;
        r8 = r8 | 1572864;
        C1815v r7 = r32;
    L66:
        int r42 = 128 & r37;
        if (r42 == 0) goto L69;
        r8 = r8 | 12582912;
        A.h0 r6 = r33;
    L77:
        if ((r37 & 256) == 0) goto L80;
        r8 = r8 | 100663296;
    L87:
        if ((805306368 & r36) != 0) goto L94;
        if (r35.h(r34) == false) goto L91;
        int r38 = 536870912;
    L92:
        r8 = r8 | r38;
        goto L94
    L91:
        r38 = 268435456;
    L94:
        if ((306783379 & r8) == 306783378) goto L96;
    L99:
        r35.P();
        if ((r36 & 1) == 0) goto L115;
        if (r35.x() == true) goto L115;
        r35.N();
        if ((r37 & 8) == 0) goto L108;
        r8 = r8 & (-7169);
    L108:
        if ((16 & r37) == 0) goto L111;
        r8 = r8 & (-57345);
    L111:
        if ((32 & r37) == 0) goto L113;
        r8 = r8 & (-458753);
    L113:
        C1815v r19 = r7;
        l0.S r18 = r103;
        C0430s r104 = r9;
        A.h0 r92 = r6;
    L133:
        r35.q();
        r35.T(-239156623);
        Object r43 = C0480l.f6456a;
        Object r52 = r35.I();
        if (r52 != r43) goto L136;
        r52 = new z.j();
        r35.c0(r52);
    L136:
        z.j r72 = (z.j) r52;
        r35.p(false);
        if (r28 == false) goto L139;
        long r23 = r11.f5280a;
    L140:
        if (r28 == false) goto L143;
        long r53 = r11.f5281b;
    L142:
        long r62 = r53;
        r35.T(-239150048);
        if (r104 != null) goto L147;
        z.j r173 = r72;
        long r13 = r62;
        int r20 = r8;
        C0430s r292 = r104;
        C0421n r25 = r11;
        ?? r12 = 0;
        C1760m r54 = null;
        A.h0 r105 = r92;
    L194:
        r35.p(r12);
        if (r54 == null) goto L198;
        float r39 = ((Y0.e) r54.f15790b.getValue()).f7350a;
    L197:
        float r112 = r39;
        int r82 = r20;
        j1.b(r26, K0.k.a(r27, r12, C0432t.f5420b), r28, r18, r23, r13, r112, r19, r173, a0.f.b(956488494, new C0229b(r13, r105, r34), r35), r35, (r82 & 8078) | (234881024 & (r82 << 6)), 64);
        l0.S r44 = r18;
        r7 = r19;
        C0430s r63 = r292;
        A.h0 r83 = r105;
        C0421n r55 = r25;
    L200:
        C0481l0 r122 = r35.s();
        if (r122 == null) goto L204;
        r122.f6460d = new C0434u(r26, r27, r28, r44, r55, r63, r7, r83, r34, r36, r37);
        return;
    L204:
        return;
    L198:
        r39 = (float) r12;
        goto L197
    L147:
        int r310 = ((r8 >> 9) & 896) | ((r8 >> 6) & 14);
        Object r56 = r35.I();
        if (r56 != r43) goto L150;
        r56 = new c0.q();
        r35.c0(r56);
    L150:
        c0.q r57 = (c0.q) r56;
        boolean r64 = r35.f(r72);
        int r293 = r8;
        Object r84 = r35.I();
        if (r64 == true) goto L153;
        if (r84 == r43) goto L153;
    L154:
        C0464d.f((B5.e) r84, r35, r72);
        z.i r85 = (z.i) AbstractC1545k.B0(r57);
        if (r28 == true) goto L158;
        float r58 = r104.f5403e;
    L167:
        Object r65 = r35.I();
        if (r65 != r43) goto L170;
        r173 = r72;
        A.h0 r332 = r92;
        r25 = r11;
        r65 = new C1750c(new Y0.e(r58), u.n0.f15800c, null, 12);
        r35.c0(r65);
    L171:
        C1750c r113 = (C1750c) r65;
        Y0.e r123 = new Y0.e(r58);
        boolean r66 = r35.h(r113) | r35.c(r58);
        if (((r310 & 14) ^ 6) <= 4) goto L176;
        if (r35.g(r28) == false) goto L176;
    L177:
        boolean r73 = true;
    L179:
        boolean r67 = r66 | r73;
        if (((r310 & 896) ^ 384) <= 256) goto L184;
        if (r35.f(r104) == false) goto L184;
    L185:
        boolean r311 = true;
    L187:
        boolean r312 = (r311 | r67) | r35.h(r85);
        Object r68 = r35.I();
        if (r312 == true) goto L192;
        if (r68 == r43) goto L192;
        r20 = r293;
        r13 = r62;
        r292 = r104;
        r105 = r332;
    L193:
        C0464d.f((B5.e) r68, r35, r123);
        r54 = r113.f15698c;
        r12 = 0;
    L192:
        r13 = r62;
        C0430s r74 = r104;
        r20 = r293;
        r292 = r104;
        r105 = r332;
        r r93 = new r(r113, r58, r28, r74, r85, null);
        r35.c0(r93);
        r68 = r93;
    L184:
        if ((r310 & 384) == 256) goto L185;
        r311 = false;
    L176:
        if ((r310 & 6) == 4) goto L177;
        r73 = false;
        goto L179
    L170:
        r173 = r72;
        r332 = r92;
        r25 = r11;
        goto L171
    L158:
        if ((r85 instanceof z.l) == false) goto L161;
        r58 = r104.f5400b;
        goto L167
    L161:
        if ((r85 instanceof z.g) == false) goto L164;
        r58 = r104.f5402d;
        goto L167
    L164:
        if ((r85 instanceof z.d) == false) goto L166;
        r58 = r104.f5401c;
        goto L167
    L166:
        r58 = r104.f5399a;
    L153:
        r84 = new C0427q(r72, r57, null);
        r35.c0(r84);
        goto L154
    L143:
        r53 = r11.f5283d;
        goto L142
    L139:
        r23 = r11.f5282c;
    L115:
        if ((r37 & 8) == 0) goto L118;
        A.h0 r59 = AbstractC0423o.f5343a;
        l0.S r510 = N0.a(R.d.f6049b, r35);
        r8 = r8 & (-7169);
    L120:
        if ((16 & r37) == 0) goto L123;
        A.h0 r106 = AbstractC0423o.f5343a;
        C0421n r107 = AbstractC0423o.c((G) r35.k(I.f4895a));
        r8 = r8 & (-57345);
    L125:
        if ((32 & r37) == 0) goto L127;
        r9 = AbstractC0423o.b(31, 0.0f);
        r8 = r8 & (-458753);
    L127:
        if (r172 == 0) goto L129;
        r7 = null;
    L129:
        if (r42 == 0) goto L131;
        A.h0 r45 = AbstractC0423o.f5343a;
    L132:
        r18 = r510;
        r19 = r7;
        r11 = r107;
        r104 = r9;
        r92 = r45;
        goto L133
    L131:
        r45 = r6;
        goto L132
    L123:
        r107 = r11;
        goto L125
    L118:
        r510 = r103;
        goto L120
    L96:
        if (r35.z() == false) goto L99;
        r35.N();
        r83 = r6;
        r63 = r9;
        r44 = r103;
        r55 = r11;
        goto L200
    L80:
        if ((r36 & 100663296) != 0) goto L87;
        if (r35.f(null) == false) goto L84;
        int r313 = 67108864;
    L85:
        r8 = r8 | r313;
        goto L87
    L84:
        r313 = 33554432;
        goto L85
    L69:
        r6 = r33;
        if ((r36 & 12582912) != 0) goto L77;
        if (r35.f(r6) == false) goto L74;
        int r202 = 8388608;
    L75:
        r8 = r8 | r202;
        goto L77
    L74:
        r202 = 4194304;
        goto L75
    L59:
        r7 = r32;
        if ((r36 & 1572864) != 0) goto L66;
        if (r35.f(r7) == false) goto L64;
        int r192 = 1048576;
    L65:
        r8 = r8 | r192;
        goto L66
    L64:
        r192 = 524288;
        goto L65
    L51:
        if (r35.f(r9) == false) goto L53;
        r17 = 131072;
        goto L54
    L55:
        r9 = r31;
        goto L56
    L38:
        if ((r37 & 16) != 0) goto L42;
        r11 = r30;
        if (r35.f(r11) == false) goto L43;
        int r16 = 16384;
    L44:
        r8 = r8 | r16;
    L43:
        r16 = 8192;
        goto L44
    L42:
        r11 = r30;
        goto L43
    L27:
        if ((r37 & 8) != 0) goto L31;
        r103 = r29;
        if (r35.f(r103) == false) goto L32;
        int r114 = 2048;
    L33:
        r8 = r8 | r114;
    L32:
        r114 = 1024;
        goto L33
    L31:
        r103 = r29;
        goto L32
    L5:
        if (r35.h(r26) == false) goto L7;
        int r86 = 4;
    L8:
        r8 = r86 | r36;
        goto L11
    L7:
        r86 = 2;
        goto L8
    }

    public static final void c(T0 r20, InterfaceC1006q r21, C0488p r22, int r23) {
        Object r02 = L.f4916a;
        r22.U(-1316639904);
        if ((r23 & 6) == 0) goto L5;
        int r12 = r23;
    L11:
        if ((r23 & 48) != 0) goto L18;
        if (r22.f(r21) == false) goto L15;
        int r24 = 32;
    L16:
        r12 = r12 | r24;
        goto L18
    L15:
        r24 = 16;
    L18:
        if ((r23 & 384) != 0) goto L25;
        if (r22.h(r02) == false) goto L22;
        int r03 = 256;
    L23:
        r12 = r12 | r03;
        goto L25
    L22:
        r03 = 128;
    L25:
        if ((r12 & 147) == 146) goto L27;
    L30:
        Object r04 = r22.I();
        Object r05 = r04;
        if (r04 != C0480l.f6456a) goto L33;
        S r06 = new S();
        r06.f4951a = new Object();
        r06.f4952b = new ArrayList();
        r22.c0(r06);
        r05 = r06;
    L33:
        S r10 = (S) r05;
        r22.T(-1256811491);
        boolean r07 = kotlin.jvm.internal.l.c(r20, r10.f4951a);
        ArrayList r11 = r10.f4952b;
        if (r07 == true) goto L50;
        r10.f4951a = r20;
        ArrayList r08 = new ArrayList(r11.size());
        int r13 = r11.size();
        int r25 = 0;
    L36:
        if (r25 >= r13) goto L38;
        r08.add(((Q) r11.get(r25)).f4941a);
        r25 = r25 + 1;
        goto L36
    L38:
        ArrayList r132 = AbstractC1545k.L0(r08);
        if (r132.contains(r20) == true) goto L41;
        r132.add(r20);
    L41:
        r11.clear();
        ArrayList r14 = new ArrayList(r132.size());
        int r09 = r132.size();
        int r15 = 0;
    L42:
        if (r15 >= r09) goto L47;
        Object r26 = r132.get(r15);
        if (r26 == null) goto L46;
        r14.add(r26);
    L46:
        r15 = r15 + 1;
        goto L42
    L47:
        int r152 = r14.size();
        int r52 = 0;
    L48:
        if (r52 >= r152) goto L50;
        T0 r42 = (T0) r14.get(r52);
        r11.add(new Q(r42, a0.f.b(-1654683077, new G.i0(r42, r20, r132, r10, 1), r22)));
        r52 = r52 + 1;
        r132 = r132;
    L50:
        r22.p(false);
        B0.F r16 = AbstractC0019m.e(C0991b.f11140a, false);
        int r010 = r22.f6496P;
        InterfaceC0473h0 r27 = r22.m();
        InterfaceC1006q r32 = AbstractC0990a.d(r22, r21);
        InterfaceC0129k.g.getClass();
        B5.a r43 = C0128j.f1283b;
        r22.W();
        if (r22.f6495O == false) goto L53;
        r22.l(r43);
    L54:
        C0464d.T(C0128j.f1287f, r22, r16);
        C0464d.T(C0128j.f1286e, r22, r27);
        C0126h r17 = C0128j.g;
        if (r22.f6495O == false) goto L57;
    L58:
        f5.f.w(r010, r22, r010, r17);
    L59:
        C0464d.T(C0128j.f1285d, r22, r32);
        C0481l0 r011 = r22.w();
        if (r011 == null) goto L70;
        r011.f6457a |= 1;
        r10.f4953c = r011;
        r22.T(1748085441);
        int r012 = r11.size();
        int r18 = 0;
    L62:
        if (r18 >= r012) goto L64;
        Q r33 = (Q) r11.get(r18);
        T0 r44 = r33.f4941a;
        r22.R(1201076541, r44);
        r33.f4942b.invoke(a0.f.b(-1135367807, new P0(r44, 0), r22), r22, 6);
        r22.p(false);
        r18 = r18 + 1;
        goto L62
    L64:
        r22.p(false);
        r22.p(true);
    L65:
        C0481l0 r013 = r22.s();
        if (r013 == null) goto L77;
        r013.f6460d = new B0.V(r20, r21, r23);
        return;
    L77:
        return;
    L70:
        throw new IllegalStateException("no recompose scope found");
    L57:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r010)) == true) goto L59;
    L53:
        r22.f0();
        goto L54
    L27:
        if (r22.z() == false) goto L30;
        r22.N();
        goto L65
    L5:
        if (r22.f(r20) == false) goto L7;
        int r19 = 4;
    L8:
        r12 = r19 | r23;
        goto L11
    L7:
        r19 = 2;
        goto L8
    }

    public static final void d(B5.a r24, C1003n r25, boolean r26, l0.S r27, U r28, a0.a r29, C0488p r30, int r31) {
        byte r12 = 0;
        int r22 = 5;
        r30.U(1594730011);
        if ((r31 & 6) == 0) goto L5;
        int r7 = r31;
    L10:
        int r8 = r7 | 432;
        if ((r31 & 3072) != 0) goto L14;
        r8 = r7 | 1456;
    L14:
        if ((r31 & 24576) == 0) goto L16;
    L20:
        int r72 = 196608 | r8;
        if ((1572864 & r31) != 0) goto L28;
        if (r30.h(r29) == false) goto L25;
        int r82 = 1048576;
    L26:
        r72 = r72 | r82;
        goto L28
    L25:
        r82 = 524288;
    L28:
        if ((599187 & r72) == 599186) goto L30;
    L33:
        r30.P();
        if ((r31 & 1) != 0) goto L36;
    L39:
        C1003n r83 = C1003n.f11167a;
        float r9 = R.e.f6056a;
        int r73 = r72 & (-7169);
        boolean r222 = true;
        C1003n r32 = r83;
        l0.S r23 = N0.a(5, r30);
    L40:
        r30.q();
        InterfaceC1006q r84 = K0.k.a(r32, false, C0432t.f5422d);
        if (r222 == false) goto L44;
        long r92 = r28.f4961a;
    L43:
        long r11 = r92;
        if (r222 == false) goto L48;
        long r93 = r28.f4962b;
    L47:
        long r13 = r93;
        j1.b(r24, r84, r222, r23, r11, r13, 0.0f, null, null, a0.f.b(-1560623888, new A.I(r29, r22, r12), r30), r30, (r73 & 8078) | ((r73 << 12) & 1879048192), 448);
        C1003n r210 = r32;
        boolean r33 = r222;
    L50:
        C0481l0 r85 = r30.s();
        if (r85 == null) goto L54;
        r85.f6460d = new V(r24, r210, r33, r23, r28, r29, r31);
        return;
    L54:
        return;
    L48:
        r93 = r28.f4964d;
        goto L47
    L44:
        r92 = r28.f4963c;
        goto L43
    L36:
        if (r30.x() == true) goto L39;
        r30.N();
        r222 = r26;
        r23 = r27;
        r73 = r72 & (-7169);
        r32 = r25;
        goto L40
    L30:
        if (r30.z() == false) goto L33;
        r30.N();
        r210 = r25;
        r33 = r26;
        r23 = r27;
        goto L50
    L16:
        if (r30.f(r28) == false) goto L18;
        int r74 = 16384;
    L19:
        r8 = r8 | r74;
        goto L20
    L18:
        r74 = 8192;
        goto L19
    L5:
        if (r30.h(r24) == false) goto L7;
        int r75 = 4;
    L8:
        r7 = r75 | r31;
        goto L10
    L7:
        r75 = 2;
        goto L8
    }

    public static final void e(B5.a r24, InterfaceC1006q r25, boolean r26, l0.S r27, C0421n r28, C0430s r29, A.h0 r30, C0488p r31, int r32) {
        a0.a r8 = AbstractC0614p.f8494a;
        r31.U(-1717924381);
        if (r31.h(r24) == false) goto L5;
        int r12 = 4;
    L6:
        int r13 = r32 | r12;
        if (r31.f(r25) == false) goto L9;
        int r22 = 32;
    L10:
        int r14 = (r13 | r22) | 114894208;
        if ((306783379 & r14) == 306783378) goto L13;
    L16:
        r31.P();
        if ((r32 & 1) != 0) goto L19;
    L22:
        A.h0 r23 = AbstractC0423o.f5343a;
        l0.S r210 = N0.a(R.f.f6059b, r31);
        G r52 = (G) r31.k(I.f4895a);
        C0421n r6 = r52.L;
        if (r6 != null) goto L25;
        r6 = new C0421n(I.c(r52, 32), I.c(r52, R.f.g), C1292u.b(0.12f, I.c(r52, R.f.f6060c)), C1292u.b(0.38f, I.c(r52, R.f.f6061d)));
        r52.L = r6;
    L25:
        C0430s r53 = new C0430s(R.f.f6058a, R.f.f6064h, R.f.f6062e, R.f.f6063f, 0);
        boolean r15 = true;
        int r02 = r14 & (-523265);
        l0.S r16 = r210;
        A.h0 r19 = AbstractC0423o.f5343a;
        C0430s r18 = r53;
        C0421n r17 = r6;
    L26:
        r31.q();
        b(r24, r25, r15, r16, r17, r18, null, r19, r8, r31, r02 & 2147483646, 0);
    L27:
        C0481l0 r03 = r31.s();
        if (r03 == null) goto L31;
        r03.f6460d = new C0436v(r24, r25, r15, r16, r17, r18, r19, r32);
        return;
    L31:
        return;
    L19:
        if (r31.x() == true) goto L22;
        r31.N();
        r02 = r14 & (-523265);
        r15 = r26;
        r16 = r27;
        r17 = r28;
        r18 = r29;
        r19 = r30;
        goto L26
    L13:
        if (r31.z() == false) goto L16;
        r31.N();
        r15 = r26;
        r16 = r27;
        r17 = r28;
        r18 = r29;
        r19 = r30;
        goto L27
    L9:
        r22 = 16;
        goto L10
    L5:
        r12 = 2;
        goto L6
    }

    public static final void f(B5.a r21, InterfaceC1006q r22, boolean r23, U r24, a0.a r25, C0488p r26, int r27, int r28) {
        r26.U(-1142896114);
        if (r26.h(r21) == false) goto L5;
        int r42 = 4;
    L6:
        int r43 = r27 | r42;
        int r6 = r28 & 2;
        if (r6 == 0) goto L11;
        r43 = r43 | 48;
    L9:
        InterfaceC1006q r7 = r22;
    L18:
        if (((r43 | 25984) & 74899) == 74898) goto L20;
    L23:
        r26.P();
        if ((r27 & 1) != 0) goto L26;
    L29:
        if (r6 == 0) goto L31;
        InterfaceC1006q r44 = C1003n.f11167a;
    L32:
        r26.T(-1519621781);
        long r62 = ((C1292u) r26.k(M.f4922a)).f13072a;
        G r8 = (G) r26.k(I.f4895a);
        U r9 = r8.f4838P;
        if (r9 != null) goto L35;
        long r17 = C1292u.f13070f;
        r9 = new U(r17, r62, r17, C1292u.b(0.38f, r62));
        r8.f4838P = r9;
    L35:
        U r12 = r9;
        if (C1292u.c(r12.f4962b, r62) == false) goto L38;
        r26.p(false);
    L39:
        boolean r13 = true;
        U r14 = r12;
        InterfaceC1006q r122 = r44;
    L40:
        r26.q();
        S.R0 r45 = AbstractC0396a0.f5022a;
        InterfaceC1006q r46 = r122.e(MinimumInteractiveModifier.f9036a);
        float r63 = R.h.f6085b;
        InterfaceC1006q r47 = AbstractC0984a.n(androidx.compose.foundation.layout.c.i(r46, r63), N0.a(5, r26));
        if (r13 == false) goto L43;
        long r72 = r14.f4961a;
    L44:
        InterfaceC1006q r29 = androidx.compose.foundation.a.c(androidx.compose.foundation.a.b(r47, r72, l0.M.f12997a), null, F0.a(false, r63 / 2, r26, 54, 4), r13, new K0.g(0), r21, 8);
        B0.F r48 = AbstractC0019m.e(C0991b.f11144e, false);
        int r52 = r26.f6496P;
        InterfaceC0473h0 r64 = r26.m();
        InterfaceC1006q r210 = AbstractC0990a.d(r26, r29);
        InterfaceC0129k.g.getClass();
        C0127i r73 = C0128j.f1283b;
        r26.W();
        if (r26.f6495O == false) goto L47;
        r26.l(r73);
    L48:
        C0464d.T(C0128j.f1287f, r26, r48);
        C0464d.T(C0128j.f1286e, r26, r64);
        C0126h r49 = C0128j.g;
        if (r26.f6495O == false) goto L51;
    L52:
        f5.f.w(r52, r26, r52, r49);
    L53:
        C0464d.T(C0128j.f1285d, r26, r210);
        if (r13 == false) goto L56;
        long r410 = r14.f4962b;
    L57:
        C0464d.a(M.f4922a.a(new C1292u(r410)), r25, r26, 56);
        r26.p(true);
        InterfaceC1006q r65 = r122;
        boolean r74 = r13;
        U r82 = r14;
    L58:
        C0481l0 r02 = r26.s();
        if (r02 == null) goto L62;
        r02.f6460d = new W(r21, r65, r74, r82, r25, r27, r28);
        return;
    L62:
        return;
    L56:
        r410 = r14.f4964d;
        goto L57
    L51:
        if (kotlin.jvm.internal.l.c(r26.I(), Integer.valueOf(r52)) == true) goto L53;
    L47:
        r26.f0();
        goto L48
    L43:
        r72 = r14.f4963c;
        goto L44
    L38:
        U r66 = r12.a(r12.f4961a, r62, r12.f4963c, C1292u.b(0.38f, r62));
        r26.p(false);
        r12 = r66;
        goto L39
    L31:
        r44 = r7;
        goto L32
    L26:
        if (r26.x() == true) goto L29;
        r26.N();
        r13 = r23;
        r14 = r24;
        r122 = r7;
        goto L40
    L20:
        if (r26.z() == false) goto L23;
        r26.N();
        r82 = r24;
        r65 = r7;
        r74 = r23;
        goto L58
    L11:
        if ((r27 & 48) != 0) goto L9;
        r7 = r22;
        if (r26.f(r7) == false) goto L15;
        int r83 = 32;
    L16:
        r43 = r43 | r83;
        goto L18
    L15:
        r83 = 16;
        goto L16
    L5:
        r42 = 2;
        goto L6
    }

    public static final void g(B5.a r24, InterfaceC1006q r25, boolean r26, l0.S r27, C0421n r28, C1815v r29, A.h0 r30, a0.a r31, C0488p r32, int r33, int r34) {
        boolean r02 = true;
        r32.U(-1694808287);
        if (r32.h(r24) == false) goto L5;
        int r22 = 4;
    L6:
        int r23 = r33 | r22;
        if ((r33 & 48) == 0) goto L9;
    L13:
        int r12 = r34 & 4;
        if (r12 == 0) goto L16;
        int r210 = r23 | 384;
        boolean r35 = r26;
    L21:
        int r211 = r210 | 113976320;
        if ((306783379 & r211) == 306783378) goto L24;
    L27:
        r32.P();
        if ((r33 & 1) != 0) goto L30;
    L33:
        if (r12 != 0) goto L36;
        r02 = r35;
    L36:
        A.h0 r13 = AbstractC0423o.f5343a;
        float r14 = R.k.f6096a;
        l0.S r15 = N0.a(5, r32);
        G r36 = (G) r32.k(I.f4895a);
        C0421n r42 = r36.M;
        if (r42 != null) goto L39;
        long r20 = C1292u.f13070f;
        r42 = new C0421n(r20, I.c(r36, 26), r20, C1292u.b(0.38f, I.c(r36, 18)));
        r36.M = r42;
    L39:
        float r37 = R.k.f6096a;
        if (r02 == false) goto L42;
        r32.T(-855870548);
        long r8 = I.d(24, r32);
        r32.p(false);
    L43:
        boolean r152 = r02;
        l0.S r16 = r15;
        int r03 = r211 & (-3734529);
        C1815v r18 = AbstractC1816w.a(r37, r8);
        C0421n r17 = r42;
        A.h0 r19 = AbstractC0423o.f5343a;
    L44:
        r32.q();
        b(r24, r25, r152, r16, r17, null, r18, r19, r31, r32, r03 & 2147483646, 0);
        boolean r6 = r152;
        l0.S r7 = r16;
        C0421n r82 = r17;
        C1815v r9 = r18;
        A.h0 r10 = r19;
    L45:
        C0481l0 r04 = r32.s();
        if (r04 == null) goto L49;
        r04.f6460d = new C0438w(r24, r25, r6, r7, r82, r9, r10, r31, r33, r34);
        return;
    L49:
        return;
    L42:
        r32.T(-855783004);
        r8 = C1292u.b(0.12f, I.d(24, r32));
        r32.p(false);
        goto L43
    L30:
        if (r32.x() == true) goto L33;
        r32.N();
        r03 = r211 & (-3734529);
        r16 = r27;
        r17 = r28;
        r18 = r29;
        r19 = r30;
        r152 = r35;
        goto L44
    L24:
        if (r32.z() == false) goto L27;
        r32.N();
        r7 = r27;
        r82 = r28;
        r9 = r29;
        r10 = r30;
        r6 = r35;
        goto L45
    L16:
        r35 = r26;
        if (r32.g(r35) == false) goto L19;
        int r43 = 256;
    L20:
        r210 = r23 | r43;
        goto L21
    L19:
        r43 = 128;
        goto L20
    L9:
        if (r32.f(r25) == false) goto L11;
        int r38 = 32;
    L12:
        r23 = r23 | r38;
        goto L13
    L11:
        r38 = 16;
        goto L12
    L5:
        r22 = 2;
        goto L6
    }

    public static final void h(W0 r8, InterfaceC1006q r9, a0.a r10, C0488p r11, int r12) {
        r11.U(464178177);
        if (r11.f(r9) == false) goto L5;
        int r02 = 32;
    L6:
        int r03 = (r02 | r12) | 384;
        if ((r03 & 147) == 146) goto L9;
    L13:
        r10 = L.f4916a;
        T0 r13 = (T0) r8.f4987b.getValue();
        InterfaceC0184f r22 = (InterfaceC0184f) r11.k(E0.A0.f1701a);
        boolean r32 = r11.f(r13) | r11.h(r22);
        Object r42 = r11.I();
        if (r32 == false) goto L16;
    L17:
        r42 = new Q0(r13, r22, null);
        r11.c0(r42);
    L18:
        C0464d.f((B5.e) r42, r11, r13);
        c((T0) r8.f4987b.getValue(), r9, r11, r03 & 1008);
    L12:
        a0.a r52 = r10;
        C0481l0 r102 = r11.s();
        if (r102 == null) goto L23;
        r102.f6460d = new C0173b0(r8, r9, r52, r12, 5);
        return;
    L23:
        return;
    L16:
        if (r42 != C0480l.f6456a) goto L18;
    L9:
        if (r11.z() == false) goto L13;
        r11.N();
        goto L12
    L5:
        r02 = 16;
        goto L6
    }

    public static final void i(B5.a r23, InterfaceC1006q r24, boolean r25, l0.S r26, C0421n r27, A.h0 r28, a0.a r29, C0488p r30, int r31, int r32) {
        r30.U(-2106428362);
        if ((r31 & 6) == 0) goto L5;
        int r42 = r31;
    L10:
        int r12 = r32 & 2;
        if (r12 == 0) goto L13;
        int r43 = r42 | 48;
        InterfaceC1006q r52 = r24;
    L18:
        int r22 = r32 & 4;
        if (r22 == 0) goto L21;
        int r44 = r43 | 384;
        boolean r6 = r25;
    L26:
        int r45 = r44 | 1024;
        if ((r32 & 16) != 0) goto L31;
        C0421n r7 = r27;
        if (r30.f(r7) == false) goto L32;
        int r8 = 16384;
    L33:
        int r46 = (r45 | r8) | 115015680;
        if ((306783379 & r46) == 306783378) goto L36;
    L39:
        r30.P();
        if ((r31 & 1) != 0) goto L42;
    L49:
        if (r12 == 0) goto L51;
        InterfaceC1006q r13 = C1003n.f11167a;
    L52:
        if (r22 == 0) goto L54;
        r6 = true;
    L54:
        A.h0 r02 = AbstractC0423o.f5343a;
        l0.S r03 = N0.a(5, r30);
        int r210 = r46 & (-7169);
        if ((r32 & 16) == 0) goto L60;
        G r211 = (G) r30.k(I.f4895a);
        C0421n r33 = r211.N;
        if (r33 != null) goto L59;
        long r19 = C1292u.f13070f;
        r33 = new C0421n(r19, I.c(r211, 26), r19, C1292u.b(0.38f, I.c(r211, 18)));
        r211.N = r33;
    L59:
        r210 = r46 & (-64513);
        r7 = r33;
    L60:
        l0.S r16 = r03;
        InterfaceC1006q r14 = r13;
        int r04 = r210;
        A.h0 r18 = AbstractC0423o.f5344b;
    L48:
        boolean r15 = r6;
        C0421n r17 = r7;
        r30.q();
        b(r23, r14, r15, r16, r17, null, null, r18, r29, r30, r04 & 2147483646, 0);
        InterfaceC1006q r72 = r14;
        boolean r82 = r15;
        l0.S r9 = r16;
        C0421n r10 = r17;
        A.h0 r11 = r18;
    L62:
        C0481l0 r05 = r30.s();
        if (r05 == null) goto L66;
        r05.f6460d = new C0440x(r23, r72, r82, r9, r10, r11, r29, r31, r32);
        return;
    L66:
        return;
    L51:
        r13 = r52;
        goto L52
    L42:
        if (r30.x() == true) goto L49;
        r30.N();
        r04 = r46 & (-7169);
        if ((r32 & 16) == 0) goto L47;
        r04 = r46 & (-64513);
    L47:
        r16 = r26;
        r18 = r28;
        r14 = r52;
        goto L48
    L36:
        if (r30.z() == false) goto L39;
        r30.N();
        r9 = r26;
        r11 = r28;
        r82 = r6;
        r10 = r7;
        r72 = r52;
    L32:
        r8 = 8192;
        goto L33
    L31:
        r7 = r27;
        goto L32
    L21:
        r6 = r25;
        if (r30.g(r6) == false) goto L24;
        int r73 = 256;
    L25:
        r44 = r43 | r73;
        goto L26
    L24:
        r73 = 128;
        goto L25
    L13:
        r52 = r24;
        if (r30.f(r52) == false) goto L16;
        int r62 = 32;
    L17:
        r43 = r42 | r62;
        goto L18
    L16:
        r62 = 16;
        goto L17
    L5:
        if (r30.h(r23) == false) goto L7;
        int r47 = 4;
    L8:
        r42 = r31 | r47;
        goto L10
    L7:
        r47 = 2;
        goto L8
    }
}
