package P;

import S.C0464d;
import S.C0481l0;
import S.C0488p;
import S.C0501x;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;

/* loaded from: classes.dex */
public abstract class r1 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0501x f5398a = null;

    static {
        f5398a = new C0501x(H.f4881q);
    }

    public static final void a(M0.J r32, a0.a r42, C0488p r52, int r6) {
        r52.U(-460300127);
        if (r52.f(r32) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r6;
        if ((r6 & 48) != 0) goto L14;
        if (r52.h(r42) == false) goto L11;
        int r12 = 32;
    L12:
        r03 = r03 | r12;
        goto L14
    L11:
        r12 = 16;
    L14:
        if ((r03 & 19) == 18) goto L16;
    L19:
        C0501x r13 = f5398a;
        C0464d.a(r13.a(((M0.J) r52.k(r13)).d(r32)), r42, r52, (r03 & 112) | 8);
    L20:
        C0481l0 r53 = r52.s();
        if (r53 == null) goto L24;
        r53.f6460d = new B0.V(r32, r6, 3, r42);
        return;
    L24:
        return;
    L16:
        if (r52.z() == false) goto L19;
        r52.N();
        goto L20
    L5:
        r02 = 2;
        goto L6
    }

    public static final void b(String r29, InterfaceC1006q r30, long r31, long r33, R0.k r35, long r36, X0.i r38, long r39, int r41, boolean r42, int r43, int r44, M0.J r45, C0488p r46, int r47, int r48, int r49) {
        r46.U(-2055108902);
        if ((r47 & 6) == 0) goto L5;
        int r410 = r47;
    L10:
        int r52 = r49 & 2;
        if (r52 == 0) goto L15;
        r410 = r410 | 48;
    L21:
        int r9 = r49 & 4;
        if (r9 == 0) goto L26;
        r410 = r410 | 384;
    L24:
        long r10 = r31;
    L32:
        int r12 = r49 & 8;
        int r16 = 2048;
        if (r12 == 0) goto L36;
        r410 = r410 | 3072;
    L42:
        int r22 = r410 | 24576;
        int r21 = r49 & 32;
        if (r21 == 0) goto L47;
        r22 = r410 | 221184;
    L53:
        int r25 = r22 | 114819072;
        int r32 = r49 & 512;
        if (r32 == 0) goto L58;
        r25 = r22 | 920125440;
    L64:
        int r13 = r49 & 1024;
        if (r13 == 0) goto L68;
        int r18 = r48 | 6;
    L75:
        int r23 = r49 & 2048;
        if (r23 == 0) goto L80;
        r18 = r18 | 48;
    L78:
        int r411 = r18;
        int r6 = r411 | 384;
        int r7 = r49 & 8192;
        if (r7 == 0) goto L91;
        r6 = r411 | 3456;
    L97:
        int r62 = r6 | 221184;
        if ((r48 & 1572864) != 0) goto L108;
        if ((r49 & 65536) == 0) goto L102;
    L104:
        int r162 = 524288;
    L105:
        r62 = r62 | r162;
        goto L108
    L102:
        if (r46.f(r45) == false) goto L104;
        r162 = 1048576;
    L108:
        if ((r25 & 306783379) == 306783378) goto L110;
    L115:
        r46.P();
        if ((r47 & 1) != 0) goto L118;
    L124:
        if (r52 == 0) goto L126;
        InterfaceC1006q r412 = C1003n.f11167a;
    L127:
        if (r9 == 0) goto L129;
        long r92 = C1292u.g;
    L130:
        if (r12 == 0) goto L132;
        long r11 = Y0.m.f7365c;
    L133:
        X0.i r53 = null;
        if (r21 == 0) goto L136;
        R0.k r163 = null;
    L137:
        long r17 = Y0.m.f7365c;
        if (r32 != 0) goto L141;
        r53 = r38;
    L141:
        if (r13 == 0) goto L143;
        long r19 = r17;
    L144:
        boolean r14 = true;
        if (r23 == 0) goto L147;
        int r24 = 1;
    L148:
        if (r7 == 0) goto L150;
        int r34 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L152:
        if ((r49 & 65536) == 0) goto L155;
        M0.J r72 = (M0.J) r46.k(f5398a);
        r62 = r62 & (-3670017);
    L154:
        int r8 = r62;
        int r63 = 1;
    L156:
        r46.q();
        r46.T(-1827892941);
        long r422 = r92;
        if (r92 == 16) goto L159;
        long r26 = r422;
        boolean r93 = false;
    L164:
        r46.p(r93);
        if (r53 == null) goto L167;
        int r94 = r53.f7272a;
    L168:
        int r82 = r8 << 9;
        InterfaceC1006q r312 = r412;
        int r332 = r24;
        boolean r342 = r14;
        int r352 = r34;
        int r362 = r63;
        G.T.a(r29, r312, M0.J.e(r72, r26, r11, r163, r17, r94, r19, 16609104), r332, r342, r352, r362, r46, ((r82 & 3670016) | ((((r25 & 126) | 3072) | (57344 & r82)) | 196608)) | 12582912, 256);
        int r132 = r24;
        InterfaceC1006q r27 = r412;
        X0.i r102 = r53;
        long r83 = r17;
        int r172 = r34;
        int r182 = r63;
        long r54 = r11;
        long r112 = r19;
        long r37 = r422;
        M0.J r192 = r72;
        R0.k r73 = r163;
        boolean r164 = r14;
    L169:
        C0481l0 r15 = r46.s();
        if (r15 == null) goto L173;
        r15.f6460d = new q1(r29, r27, r37, r54, r73, r83, r102, r112, r132, r164, r172, r182, r192, r47, r48, r49);
        return;
    L173:
        return;
    L167:
        r94 = Integer.MIN_VALUE;
        goto L168
    L159:
        r46.T(-1827892168);
        r26 = r72.b();
        if (r26 == 16) goto L162;
    L161:
        r93 = false;
        r46.p(false);
        goto L164
    L162:
        r26 = ((C1292u) r46.k(M.f4922a)).f13072a;
        goto L161
    L155:
        r72 = r45;
        goto L154
    L150:
        r34 = r43;
        goto L152
    L147:
        r24 = r41;
        goto L148
    L143:
        r19 = r39;
        goto L144
    L136:
        r163 = r35;
        goto L137
    L132:
        r11 = r33;
        goto L133
    L129:
        r92 = r10;
        goto L130
    L126:
        r412 = r30;
        goto L127
    L118:
        if (r46.x() == true) goto L124;
        r46.N();
        if ((r49 & 65536) == 0) goto L123;
        r62 = r62 & (-3670017);
    L123:
        r412 = r30;
        r163 = r35;
        r17 = r36;
        r53 = r38;
        r19 = r39;
        r24 = r41;
        r14 = r42;
        r34 = r43;
        r72 = r45;
        r8 = r62;
        r92 = r10;
        r11 = r33;
        r63 = r44;
        goto L156
    L110:
        if ((599187 & r62) != 599186) goto L115;
        if (r46.z() == false) goto L115;
        r46.N();
        r27 = r30;
        r54 = r33;
        r73 = r35;
        r83 = r36;
        r132 = r41;
        r164 = r42;
        r172 = r43;
        r182 = r44;
        r192 = r45;
        r37 = r10;
        r102 = r38;
        r112 = r39;
        goto L169
    L91:
        if ((r48 & 3072) != 0) goto L97;
        if (r46.d(r43) == true) goto L96;
        r16 = 1024;
    L96:
        r6 = r6 | r16;
        goto L97
    L80:
        if ((r48 & 48) != 0) goto L78;
        if (r46.d(r41) == false) goto L84;
        int r193 = 32;
    L85:
        r18 = r18 | r193;
        goto L78
    L84:
        r193 = 16;
        goto L85
    L68:
        if ((r48 & 6) == 0) goto L70;
        r18 = r48;
        goto L75
    L70:
        if (r46.e(r39) == false) goto L72;
        int r183 = 4;
    L73:
        r18 = r48 | r183;
        goto L75
    L72:
        r183 = 2;
        goto L73
    L58:
        if ((805306368 & r47) != 0) goto L64;
        if (r46.f(r38) == false) goto L62;
        int r272 = 536870912;
    L63:
        r25 = r25 | r272;
        goto L64
    L62:
        r272 = 268435456;
        goto L63
    L47:
        if ((r47 & 196608) != 0) goto L53;
        if (r46.f(r35) == false) goto L51;
        int r252 = 131072;
    L52:
        r22 = r22 | r252;
        goto L53
    L51:
        r252 = 65536;
        goto L52
    L36:
        if ((r47 & 3072) != 0) goto L42;
        if (r46.e(r33) == false) goto L40;
        int r20 = 2048;
    L41:
        r410 = r410 | r20;
        goto L42
    L40:
        r20 = 1024;
        goto L41
    L26:
        if ((r47 & 384) != 0) goto L24;
        r10 = r31;
        if (r46.e(r10) == false) goto L30;
        int r122 = 256;
    L31:
        r410 = r410 | r122;
        goto L32
    L30:
        r122 = 128;
        goto L31
    L15:
        if ((r47 & 48) != 0) goto L21;
        if (r46.f(r30) == false) goto L19;
        int r95 = 32;
    L20:
        r410 = r410 | r95;
        goto L21
    L19:
        r95 = 16;
        goto L20
    L5:
        if (r46.f(r29) == false) goto L7;
        int r413 = 4;
    L8:
        r410 = r413 | r47;
        goto L10
    L7:
        r413 = 2;
        goto L8
    }
}
