package G;

import B3.C0098x;
import C.C0110l;
import M0.C0327f;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import e0.InterfaceC1006q;
import l0.C1292u;
import s5.AbstractC1693g;

/* renamed from: G.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0238j {
    static {
        float r02 = 40;
        AbstractC1693g.e(r02, r02);
    }

    public static final void a(String r42, B5.c r43, InterfaceC1006q r44, boolean r45, M0.J r46, V r47, U r48, boolean r49, int r50, int r51, C0098x r52, C0236h r53, z.j r54, l0.U r55, a0.a r56, C0488p r57, int r58, int r59) {
        r57.U(945255183);
        if (r57.f(r42) == false) goto L5;
        int r32 = 4;
    L6:
        int r33 = r58 | r32;
        if (r57.h(r43) == false) goto L9;
        int r8 = 32;
    L10:
        int r34 = r33 | r8;
        if (r57.f(r44) == false) goto L13;
        int r82 = 256;
    L14:
        int r35 = r34 | r82;
        int r83 = r59 & 8;
        if (r83 == 0) goto L18;
        int r36 = r35 | 3072;
    L22:
        int r17 = 16384;
        if ((r59 & 16) == 0) goto L26;
        int r37 = r36 | 24576;
    L31:
        if ((r58 & 196608) != 0) goto L38;
        if (r57.f(r46) == false) goto L35;
        int r21 = 131072;
    L36:
        r37 = r37 | r21;
        goto L38
    L35:
        r21 = 65536;
    L38:
        if ((r58 & 1572864) == 0) goto L40;
    L44:
        int r7 = r59 & 128;
        if (r7 == 0) goto L48;
        int r38 = r37 | 12582912;
    L53:
        if ((r58 & 100663296) != 0) goto L60;
        if (r57.g(r49) == false) goto L57;
        int r23 = 67108864;
    L58:
        r38 = r38 | r23;
        goto L60
    L57:
        r23 = 33554432;
    L60:
        if ((r59 & 512) != 0) goto L65;
        if (r57.d(r50) == false) goto L65;
        int r24 = 536870912;
    L66:
        int r39 = r38 | r24;
        int r15 = r59 & 1024;
        if (r15 == 0) goto L70;
        int r212 = 196614;
    L74:
        int r410 = r59 & 2048;
        if (r410 == 0) goto L79;
        int r213 = r212 | 48;
    L77:
        int r9 = r213;
        int r10 = r9 | 384;
        int r11 = r59 & 8192;
        if (r11 == 0) goto L87;
        int r102 = r9 | 3456;
    L91:
        int r92 = r59 & 16384;
        if (r92 == 0) goto L96;
        int r103 = r102 | 24576;
    L94:
        int r172 = r103;
        if ((306783379 & r39) == 306783378) goto L103;
    L108:
        r57.P();
        boolean r18 = true;
        if ((r58 & 1) != 0) goto L111;
    L117:
        if (r83 == 0) goto L119;
        boolean r84 = true;
    L120:
        if (r7 == 0) goto L122;
        U r72 = U.f2377a;
    L124:
        if ((r59 & 512) == 0) goto L130;
        if (r49 == false) goto L128;
        int r104 = 1;
    L129:
        r39 = r39 & (-1879048193);
    L131:
        if (r15 == 0) goto L133;
        int r152 = 1;
    L134:
        if (r410 == 0) goto L136;
        C0098x r411 = S0.K.f6656a;
    L137:
        C0236h r16 = C0236h.f2473b;
        if (r11 == 0) goto L140;
        z.j r112 = null;
    L141:
        if (r92 == 0) goto L143;
        l0.U r93 = new l0.U(C1292u.f13066b);
    L144:
        C0098x r352 = r411;
        U r412 = r72;
        l0.U r382 = r93;
        int r332 = r104;
        z.j r372 = r112;
        int r342 = r152;
        C0236h r362 = r16;
        int r153 = r39;
        boolean r310 = r84;
    L145:
        r57.q();
        Object r73 = r57.I();
        Object r13 = C0480l.f6456a;
        S.Q r85 = S.Q.f6396f;
        if (r73 != r13) goto L148;
        r73 = C0464d.M(new S0.B(r42, 0, 6), r85);
        r57.c0(r73);
    L148:
        S.X r12 = (S.X) r73;
        S0.B r74 = (S0.B) r12.getValue();
        boolean r452 = r310;
        U r482 = r412;
        S0.l r413 = null;
        S0.B r510 = new S0.B(new C0327f(6, r42, null), r74.f6626b, r74.f6627c);
        boolean r311 = r57.f(r510);
        Object r75 = r57.I();
        if (r311 == true) goto L151;
        if (r75 == r13) goto L151;
    L152:
        C0464d.i((B5.a) r75, r57);
        if ((r153 & 14) != 4) goto L155;
        boolean r312 = true;
    L156:
        Object r76 = r57.I();
        if (r312 == true) goto L159;
        if (r76 == r13) goto L159;
    L160:
        Object r313 = (S.X) r76;
        r47.getClass();
        S0.n r77 = new S0.n();
        if (S0.n.a(-1, -1) == false) goto L164;
        r77 = null;
    L164:
        if (r77 == null) goto L166;
        int r94 = -1;
    L167:
        int r105 = r47.f2379a;
        S0.o r78 = new S0.o(r105);
        if (S0.o.a(r105, 0) == false) goto L171;
        r78 = null;
    L171:
        if (r78 == null) goto L173;
        int r162 = r78.f6698a;
    L174:
        int r106 = r47.f2380b;
        S0.l r79 = new S0.l(r106);
        if (S0.l.a(r106, -1) == true) goto L177;
        r413 = r79;
    L177:
        if (r413 == null) goto L179;
        int r414 = r413.f6691a;
    L180:
        S0.m r26 = new S0.m(r49, r94, true, r162, r414, T0.b.f6861c);
        boolean r232 = !r49;
        if (r49 == false) goto L183;
        int r25 = 1;
    L184:
        if (r49 == false) goto L186;
        int r242 = 1;
    L187:
        boolean r710 = r57.f(r313);
        if ((r153 & 112) == 32) goto L191;
        r18 = false;
    L191:
        boolean r711 = r710 | r18;
        Object r86 = r57.I();
        if (r711 == true) goto L194;
        if (r86 == r13) goto L194;
    L195:
        int r415 = r172 << 9;
        C0098x r19 = r352;
        C0236h r20 = r362;
        z.j r214 = r372;
        l0.U r22 = r382;
        T.c(r510, (B5.c) r86, r44, r46, r19, r20, r214, r22, r232, r242, r25, r26, r482, r452, r56, r57, (((((r153 & 896) | ((r153 >> 6) & 7168)) | (r415 & 57344)) | 196608) | (3670016 & r415)) | (r415 & 29360128), ((((r153 >> 15) & 896) | (r153 & 7168)) | (r153 & 57344)) | 196608);
        boolean r416 = r452;
        U r712 = r482;
        int r95 = r332;
        int r107 = r342;
        C0098x r113 = r352;
        C0236h r122 = r362;
        z.j r132 = r372;
    L196:
        C0481l0 r154 = r57.s();
        if (r154 == null) goto L200;
        r154.f6460d = new C0237i(r42, r43, r44, r416, r46, r47, r712, r49, r95, r107, r113, r122, r132, r382, r56, r58, r59);
        return;
    L200:
        return;
    L194:
        r86 = new A.e0(r43, r12, r313, 3);
        r57.c0(r86);
        goto L195
    L186:
        r242 = r332;
        goto L187
    L183:
        r25 = r342;
        goto L184
    L179:
        r414 = 1;
        goto L180
    L173:
        r162 = 1;
        goto L174
    L166:
        r94 = 0;
    L159:
        r76 = C0464d.M(r42, r85);
        r57.c0(r76);
        goto L160
    L155:
        r312 = false;
    L151:
        r75 = new C0110l(10, r510, r12);
        r57.c0(r75);
        goto L152
    L143:
        r93 = r55;
        goto L144
    L140:
        r112 = r54;
        goto L141
    L136:
        r411 = r52;
        goto L137
    L133:
        r152 = r51;
        goto L134
    L128:
        r104 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        goto L129
    L130:
        r104 = r50;
        goto L131
    L122:
        r72 = r48;
        goto L124
    L119:
        r84 = r45;
        goto L120
    L111:
        if (r57.x() == true) goto L117;
        r57.N();
        if ((r59 & 512) == 0) goto L116;
        r39 = r39 & (-1879048193);
    L116:
        r412 = r48;
        r332 = r50;
        r342 = r51;
        r352 = r52;
        r362 = r53;
        r372 = r54;
        r382 = r55;
        r153 = r39;
        r310 = r45;
        goto L145
    L103:
        if ((r172 & 74899) != 74898) goto L108;
        if (r57.z() == false) goto L108;
        r57.N();
        r416 = r45;
        r712 = r48;
        r95 = r50;
        r107 = r51;
        r113 = r52;
        r122 = r53;
        r132 = r54;
        r382 = r55;
        goto L196
    L96:
        if (r57.f(r55) == true) goto L99;
        r17 = 8192;
    L99:
        r103 = r102 | r17;
        goto L94
    L87:
        if (r57.f(r54) == false) goto L89;
        int r163 = 2048;
    L90:
        r102 = r10 | r163;
        goto L91
    L89:
        r163 = 1024;
        goto L90
    L79:
        if (r57.f(r52) == false) goto L81;
        int r222 = 32;
    L82:
        r213 = r212 | r222;
        goto L77
    L81:
        r222 = 16;
        goto L82
    L70:
        if (r57.d(r51) == false) goto L72;
        int r215 = 4;
    L73:
        r212 = 196608 | r215;
        goto L74
    L72:
        r215 = 2;
    L65:
        r24 = 268435456;
        goto L66
    L48:
        if (r57.f(r48) == false) goto L50;
        int r233 = 8388608;
    L51:
        r38 = r37 | r233;
        goto L53
    L50:
        r233 = 4194304;
        goto L51
    L40:
        if (r57.f(r47) == false) goto L42;
        int r216 = 1048576;
    L43:
        r37 = r37 | r216;
        goto L44
    L42:
        r216 = 524288;
        goto L43
    L26:
        if (r57.g(false) == false) goto L28;
        int r164 = 16384;
    L29:
        r37 = r36 | r164;
        goto L31
    L28:
        r164 = 8192;
        goto L29
    L18:
        if (r57.g(r45) == false) goto L20;
        int r165 = 2048;
    L21:
        r36 = r35 | r165;
        goto L22
    L20:
        r165 = 1024;
        goto L21
    L13:
        r82 = 128;
        goto L14
    L9:
        r8 = 16;
        goto L10
    L5:
        r32 = 2;
        goto L6
    }
}
