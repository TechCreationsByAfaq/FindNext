package P;

import A.AbstractC0019m;
import B3.C0098x;
import C.C0108j;
import S.C0464d;
import S.C0481l0;
import S.C0488p;
import androidx.compose.foundation.BorderModifierNodeElement;
import e0.C1003n;
import l0.C1292u;
import t.AbstractC1705g;
import u.AbstractC1751d;
import u.AbstractC1754g;
import v.AbstractC1816w;
import v.C1815v;

/* renamed from: P.j0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0414j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final C0414j0 f5205a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final float f5206b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public static final float f5207c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f5208d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public static final float f5209e = 0.0f;

    static {
        f5205a = new C0414j0();
        f5206b = 56;
        f5207c = 280;
        f5208d = 1;
        f5209e = 2;
    }

    public final void a(boolean r25, z.j r26, C1003n r27, n1 r28, l0.S r29, float r30, float r31, C0488p r32, int r33, int r34) {
        r32.U(1035477640);
        if (r32.g(r25) == false) goto L5;
        int r42 = 4;
    L6:
        int r43 = r42 | r33;
        if (r32.g(false) == false) goto L9;
        int r8 = 32;
    L10:
        int r44 = r43 | r8;
        if (r32.f(r26) == false) goto L13;
        int r82 = 256;
    L14:
        int r45 = r44 | r82;
        int r83 = r34 & 8;
        if (r83 == 0) goto L19;
        r45 = r45 | 3072;
    L17:
        C1003n r11 = r27;
    L26:
        if (r32.f(r28) == false) goto L28;
        int r12 = 16384;
    L29:
        int r46 = r45 | r12;
        if (r32.f(r29) == false) goto L32;
        int r122 = 131072;
    L33:
        int r47 = r46 | r122;
        if ((1572864 & r33) == 0) goto L36;
        float r123 = r30;
    L45:
        if ((12582912 & r33) == 0) goto L47;
        float r13 = r31;
    L56:
        if ((38347923 & r47) == 38347922) goto L58;
    L62:
        r32.P();
        if ((r33 & 1) != 0) goto L65;
    L74:
        if (r83 == 0) goto L76;
        C1003n r84 = C1003n.f11167a;
    L78:
        if ((r34 & 64) == 0) goto L80;
        r47 = r47 & (-3670017);
        float r112 = f5209e;
    L82:
        if ((128 & r34) == 0) goto L84;
        r47 = r47 & (-29360129);
        r13 = f5208d;
    L84:
        r32.q();
        boolean r48 = ((Boolean) w3.b.a(r26, r32, (r47 >> 6) & 14).getValue()).booleanValue();
        float r124 = Q.t.f5728b;
        if (r25 == true) goto L87;
        long r14 = r28.f5330n;
    L91:
        if (r25 == false) goto L93;
        r32.T(1023053998);
        S.Q0 r35 = AbstractC1705g.a(r14, AbstractC1751d.o(150, 6, null), r32);
        r32.p(false);
    L94:
        if (r25 == false) goto L101;
        r32.T(1023269417);
        if (r48 == false) goto L99;
        float r142 = r112;
    L100:
        S.Q0 r15 = AbstractC1754g.a(r142, AbstractC1751d.o(150, 6, null), r32);
        r32.p(false);
    L102:
        S.X r16 = C0464d.P(AbstractC1816w.a(((Y0.e) r15.getValue()).f7350a, ((C1292u) r35.getValue()).f13072a), r32);
        if (r25 == true) goto L106;
        long r36 = r28.g;
    L109:
        S.Q0 r21 = AbstractC1705g.a(r36, AbstractC1751d.o(150, 6, null), r32);
        C1815v r17 = (C1815v) r16.getValue();
        BorderModifierNodeElement r49 = new BorderModifierNodeElement(r17.f16092a, r17.f16093b, r29);
        r84.getClass();
        AbstractC0019m.a(androidx.compose.ui.draw.a.b(r49, new A.x0(20, r29, new o1(new C0108j(0, 1, S.Q0.class, r21, "value", "getValue()Ljava/lang/Object;")))), r32, 0);
        C1003n r410 = r84;
        float r7 = r112;
    L61:
        float r85 = r13;
        C0481l0 r113 = r32.s();
        if (r113 == null) goto L114;
        r113.f6460d = new C0410h0(this, r25, r26, r410, r28, r29, r7, r85, r33, r34);
        return;
    L114:
        return;
    L106:
        if (r48 == false) goto L108;
        r36 = r28.f5323e;
        goto L109
    L108:
        r36 = r28.f5324f;
        goto L109
    L99:
        r142 = r13;
        goto L100
    L101:
        r32.T(1023478388);
        r15 = C0464d.P(new Y0.e(r13), r32);
        r32.p(false);
        goto L102
    L93:
        r32.T(1023165505);
        S.X r18 = C0464d.P(new C1292u(r14), r32);
        r32.p(false);
        r35 = r18;
        goto L94
    L87:
        if (r48 == false) goto L89;
        r14 = r28.f5328l;
        goto L91
    L89:
        r14 = r28.f5329m;
        goto L91
    L80:
        r112 = r123;
        goto L82
    L76:
        r84 = r11;
        goto L78
    L65:
        if (r32.x() == true) goto L74;
        r32.N();
        if ((r34 & 64) == 0) goto L71;
        r47 = r47 & (-3670017);
    L71:
        if ((128 & r34) == 0) goto L73;
        r47 = r47 & (-29360129);
    L73:
        r84 = r11;
        r112 = r123;
        goto L84
    L58:
        if (r32.z() == false) goto L62;
        r32.N();
        r410 = r11;
        r7 = r123;
        goto L61
    L47:
        if ((r34 & 128) != 0) goto L51;
        r13 = r31;
        if (r32.c(r13) == false) goto L52;
        int r143 = 8388608;
    L53:
        r47 = r47 | r143;
    L52:
        r143 = 4194304;
        goto L53
    L51:
        r13 = r31;
        goto L52
    L36:
        if ((r34 & 64) != 0) goto L40;
        r123 = r30;
        if (r32.c(r123) == false) goto L41;
        int r132 = 1048576;
    L42:
        r47 = r47 | r132;
    L41:
        r132 = 524288;
        goto L42
    L40:
        r123 = r30;
        goto L41
    L32:
        r122 = 65536;
        goto L33
    L28:
        r12 = 8192;
        goto L29
    L19:
        if ((r33 & 3072) != 0) goto L17;
        r11 = r27;
        if (r32.f(r11) == false) goto L23;
        int r125 = 2048;
    L24:
        r45 = r45 | r125;
        goto L26
    L23:
        r125 = 1024;
        goto L24
    L13:
        r82 = 128;
        goto L14
    L9:
        r8 = 16;
        goto L10
    L5:
        r42 = 2;
        goto L6
    }

    public final void b(String r26, B5.e r27, boolean r28, boolean r29, C0098x r30, z.j r31, a0.a r32, a0.a r33, a0.a r34, a0.a r35, n1 r36, A.h0 r37, a0.a r38, C0488p r39, int r40) {
        r39.U(-350442135);
        if ((r40 & 6) == 0) goto L5;
        int r02 = r40;
    L10:
        int r42 = 16;
        if ((r40 & 48) == 0) goto L13;
    L17:
        int r6 = 128;
        if ((r40 & 384) == 0) goto L20;
    L24:
        int r8 = 1024;
        if ((r40 & 3072) == 0) goto L27;
    L31:
        int r16 = 8192;
        if ((r40 & 24576) != 0) goto L40;
        if (r39.f(r30) == false) goto L36;
        int r18 = 16384;
    L37:
        r02 = r02 | r18;
        goto L40
    L36:
        r18 = 8192;
    L40:
        if ((r40 & 196608) != 0) goto L47;
        if (r39.f(r31) == false) goto L44;
        int r182 = 131072;
    L45:
        r02 = r02 | r182;
        goto L47
    L44:
        r182 = 65536;
    L47:
        if ((r40 & 1572864) != 0) goto L54;
        if (r39.g(false) == false) goto L51;
        int r12 = 1048576;
    L52:
        r02 = r02 | r12;
        goto L54
    L51:
        r12 = 524288;
    L54:
        if ((r40 & 12582912) != 0) goto L61;
        if (r39.h(r32) == false) goto L58;
        int r21 = 8388608;
    L59:
        r02 = r02 | r21;
        goto L61
    L58:
        r21 = 4194304;
    L61:
        if ((r40 & 100663296) != 0) goto L68;
        if (r39.h(r33) == false) goto L65;
        int r212 = 67108864;
    L66:
        r02 = r02 | r212;
        goto L68
    L65:
        r212 = 33554432;
    L68:
        if ((r40 & 805306368) != 0) goto L75;
        if (r39.h(r34) == false) goto L72;
        int r213 = 536870912;
    L73:
        r02 = r02 | r213;
        goto L75
    L72:
        r213 = 268435456;
    L75:
        if (r39.h(null) == false) goto L77;
        int r183 = 4;
    L78:
        int r184 = 14155776 | r183;
        if (r39.h(r35) == false) goto L81;
        r42 = 32;
    L81:
        int r43 = r184 | r42;
        if (r39.h(null) == false) goto L84;
        r6 = 256;
    L84:
        int r44 = r43 | r6;
        if (r39.h(null) == false) goto L87;
        r8 = 2048;
    L87:
        int r45 = r44 | r8;
        if (r39.f(r36) == false) goto L90;
        r16 = 16384;
    L90:
        int r46 = (r45 | r16) | 65536;
        if ((306783379 & r02) == 306783378) goto L93;
    L98:
        r39.P();
        if ((r40 & 1) != 0) goto L101;
    L104:
        float r52 = Q.t.f5728b;
        int r47 = r46 & (-458753);
        A.h0 r162 = new A.h0(r52, r52, r52, r52);
    L105:
        r39.q();
        int r53 = r02 << 3;
        int r54 = (r53 & 896) | ((r53 & 112) | 6);
        int r62 = r02 >> 3;
        int r7 = r02 >> 9;
        int r185 = r47 << 21;
        A.h0 r10 = r162;
        Q.t.a(r26, r27, r30, r32, r33, r34, r35, r29, r28, r31, r10, r36, r38, r39, ((((((r54 | (r62 & 7168)) | (r7 & 57344)) | (r7 & 458752)) | (r7 & 3670016)) | (r185 & 29360128)) | (r185 & 234881024)) | (r185 & 1879048192), (((((r02 & 896) | (((r47 >> 9) & 14) | ((r02 >> 6) & 112))) | (r7 & 7168)) | (r62 & 57344)) | ((r47 << 6) & 3670016)) | 12582912);
        A.h0 r13 = r162;
    L106:
        C0481l0 r15 = r39.s();
        if (r15 == null) goto L110;
        r15.f6460d = new C0412i0(this, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r13, r38, r40);
        return;
    L110:
        return;
    L101:
        if (r39.x() == true) goto L104;
        r39.N();
        r47 = r46 & (-458753);
        r162 = r37;
        goto L105
    L93:
        if ((4793491 & r46) != 4793490) goto L98;
        if (r39.z() == false) goto L98;
        r39.N();
        r13 = r37;
        goto L106
    L77:
        r183 = 2;
        goto L78
    L27:
        if (r39.g(r29) == false) goto L29;
        int r310 = 2048;
    L30:
        r02 = r02 | r310;
        goto L31
    L29:
        r310 = 1024;
        goto L30
    L20:
        if (r39.g(r28) == false) goto L22;
        int r311 = 256;
    L23:
        r02 = r02 | r311;
        goto L24
    L22:
        r311 = 128;
        goto L23
    L13:
        if (r39.h(r27) == false) goto L15;
        int r312 = 32;
    L16:
        r02 = r02 | r312;
        goto L17
    L15:
        r312 = 16;
        goto L16
    L5:
        if (r39.f(r26) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r40;
        goto L10
    L7:
        r03 = 2;
        goto L8
    }
}
