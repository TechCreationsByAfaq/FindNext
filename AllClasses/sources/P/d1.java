package P;

import A.AbstractC0019m;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0479k0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0998i;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;

/* loaded from: classes.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f5076a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final float f5077b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public static final float f5078c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f5079d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public static final float f5080e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public static final float f5081f = 0.0f;

    static {
        f5076a = 600;
        f5077b = 30;
        f5078c = 16;
        float r02 = 8;
        f5079d = r02;
        f5080e = 6;
        f5081f = r02;
    }

    public static final void a(InterfaceC1006q r20, a0.a r21, a0.a r22, l0.S r23, long r24, long r26, long r28, long r30, a0.a r32, C0488p r33, int r34) {
        r33.U(-1235788955);
        if ((r34 & 6) == 0) goto L5;
        int r02 = r34;
    L11:
        if ((r34 & 48) != 0) goto L18;
        if (r33.h(r21) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r34 & 384) != 0) goto L25;
        if (r33.h(r22) == false) goto L22;
        int r13 = 256;
    L23:
        r02 = r02 | r13;
        goto L25
    L22:
        r13 = 128;
    L25:
        if ((r34 & 3072) != 0) goto L32;
        if (r33.g(false) == false) goto L29;
        int r14 = 2048;
    L30:
        r02 = r02 | r14;
        goto L32
    L29:
        r14 = 1024;
    L32:
        if ((r34 & 24576) != 0) goto L39;
        if (r33.f(r23) == false) goto L36;
        int r15 = 16384;
    L37:
        r02 = r02 | r15;
        goto L39
    L36:
        r15 = 8192;
    L39:
        if ((196608 & r34) != 0) goto L46;
        if (r33.e(r24) == false) goto L43;
        int r16 = 131072;
    L44:
        r02 = r02 | r16;
        goto L46
    L43:
        r16 = 65536;
    L46:
        if ((1572864 & r34) != 0) goto L53;
        if (r33.e(r26) == false) goto L50;
        int r17 = 1048576;
    L51:
        r02 = r02 | r17;
        goto L53
    L50:
        r17 = 524288;
    L53:
        if ((12582912 & r34) != 0) goto L60;
        if (r33.e(r28) == false) goto L57;
        int r18 = 8388608;
    L58:
        r02 = r02 | r18;
        goto L60
    L57:
        r18 = 4194304;
    L60:
        if ((100663296 & r34) != 0) goto L68;
        if (r33.e(r30) == false) goto L64;
        int r35 = 67108864;
    L65:
        r02 = r02 | r35;
        goto L68
    L64:
        r35 = 33554432;
    L68:
        if ((805306368 & r34) != 0) goto L76;
        if (r33.h(r32) == false) goto L72;
        int r162 = 536870912;
    L73:
        r02 = r02 | r162;
        goto L76
    L72:
        r162 = 268435456;
    L76:
        if ((r02 & 306783379) == 306783378) goto L78;
    L81:
        r33.P();
        if ((r34 & 1) != 0) goto L84;
    L87:
        r33.q();
        float r163 = R.p.f6136a;
        a0.a r9 = a0.f.b(-1829663446, new a1(r21, r32, r22, r28, r30), r33);
        int r19 = (r02 & 14) | 12779520;
        int r03 = r02 >> 9;
        j1.a(r20, r23, r24, r26, 0.0f, r163, null, r9, r33, ((r19 | (r03 & 112)) | (r03 & 896)) | (r03 & 7168), 80);
    L88:
        C0481l0 r132 = r33.s();
        if (r132 == null) goto L92;
        r132.f6460d = new b1(r20, r21, r22, r23, r24, r26, r28, r30, r32, r34);
        return;
    L92:
        return;
    L84:
        if (r33.x() == true) goto L87;
        r33.N();
        goto L87
    L78:
        if (r33.z() == false) goto L81;
        r33.N();
        goto L88
    L5:
        if (r33.f(r20) == false) goto L7;
        int r04 = 4;
    L8:
        r02 = r04 | r34;
        goto L11
    L7:
        r04 = 2;
        goto L8
    }

    public static final void b(T0 r31, InterfaceC1006q r32, l0.S r33, long r34, long r36, long r38, long r40, long r42, C0488p r44, int r45) {
        r44.U(274621471);
        if ((r45 & 6) == 0) goto L5;
        int r22 = r45;
    L10:
        int r35 = r22 | 432;
        if ((r45 & 3072) != 0) goto L14;
        r35 = r22 | 1456;
    L14:
        if ((r45 & 24576) != 0) goto L17;
        r35 = r35 | 8192;
    L17:
        if ((196608 & r45) != 0) goto L20;
        r35 = r35 | 65536;
    L20:
        if ((1572864 & r45) != 0) goto L23;
        r35 = r35 | 524288;
    L23:
        if ((12582912 & r45) != 0) goto L26;
        r35 = r35 | 4194304;
    L26:
        if ((100663296 & r45) != 0) goto L29;
        r35 = r35 | 33554432;
    L29:
        if ((38347923 & r35) == 38347922) goto L31;
    L34:
        r44.P();
        if ((r45 & 1) != 0) goto L37;
    L40:
        C1003n r23 = C1003n.f11167a;
        l0.S r52 = N0.a(R.p.f6137b, r44);
        long r6 = I.d(6, r44);
        long r8 = I.d(R.p.f6139d, r44);
        long r11 = I.d(5, r44);
        long r18 = r6;
        long r20 = r8;
        long r222 = r11;
        long r24 = I.d(5, r44);
        long r26 = I.d(R.p.f6138c, r44);
        InterfaceC1006q r14 = r23;
        int r25 = r35 & (-268434433);
        l0.S r17 = r52;
    L41:
        r44.q();
        r31.f4959a.getClass();
        r44.T(1561344786);
        r44.p(false);
        r44.T(1561358724);
        r31.f4959a.getClass();
        r44.p(false);
        a(androidx.compose.foundation.layout.b.h(r14, 12), null, null, r17, r18, r20, r24, r26, a0.f.b(-1266389126, new P0(r31, 1), r44), r44, ((r25 << 3) & 7168) | 805306368);
        l0.S r37 = r17;
        long r43 = r18;
        long r62 = r20;
        long r82 = r222;
        long r10 = r24;
        long r12 = r26;
        InterfaceC1006q r27 = r14;
    L42:
        C0481l0 r15 = r44.s();
        if (r15 == null) goto L46;
        r15.f6460d = new c1(r31, r27, r37, r43, r62, r82, r10, r12, r45);
        return;
    L46:
        return;
    L37:
        if (r44.x() == true) goto L40;
        r44.N();
        r25 = r35 & (-268434433);
        r14 = r32;
        r17 = r33;
        r18 = r34;
        r20 = r36;
        r222 = r38;
        r24 = r40;
        r26 = r42;
        goto L41
    L31:
        if (r44.z() == false) goto L34;
        r44.N();
        r27 = r32;
        r37 = r33;
        r43 = r34;
        r62 = r36;
        r82 = r38;
        r10 = r40;
        r12 = r42;
        goto L42
    L5:
        if (r44.f(r31) == false) goto L7;
        int r28 = 4;
    L8:
        r22 = r28 | r45;
        goto L10
    L7:
        r28 = 2;
        goto L8
    }

    public static final void c(a0.a r21, a0.a r22, a0.a r23, M0.J r24, long r25, long r27, C0488p r29, int r30) {
        int r12 = 2;
        r29.U(-903235475);
        if ((r30 & 6) == 0) goto L5;
        int r13 = r30;
    L11:
        if ((r30 & 48) != 0) goto L18;
        if (r29.h(r22) == false) goto L15;
        int r14 = 32;
    L16:
        r13 = r13 | r14;
        goto L18
    L15:
        r14 = 16;
    L18:
        if ((r30 & 384) != 0) goto L25;
        if (r29.h(r23) == false) goto L22;
        int r142 = 256;
    L23:
        r13 = r13 | r142;
        goto L25
    L22:
        r142 = 128;
    L25:
        if ((r30 & 3072) != 0) goto L32;
        if (r29.f(r24) == false) goto L29;
        int r143 = 2048;
    L30:
        r13 = r13 | r143;
        goto L32
    L29:
        r143 = 1024;
    L32:
        if ((r30 & 24576) != 0) goto L39;
        if (r29.e(r25) == false) goto L36;
        int r144 = 16384;
    L37:
        r13 = r13 | r144;
        goto L39
    L36:
        r144 = 8192;
    L39:
        if ((196608 & r30) != 0) goto L46;
        if (r29.e(r27) == false) goto L43;
        int r145 = 131072;
    L44:
        r13 = r13 | r145;
        goto L46
    L43:
        r145 = 65536;
    L46:
        if ((74899 & r13) == 74898) goto L48;
    L51:
        C1003n r146 = C1003n.f11167a;
        if (r23 != null) goto L55;
        float r15 = f5079d;
    L56:
        InterfaceC1006q r152 = androidx.compose.foundation.layout.b.k(r146, f5078c, 0.0f, r15, 0.0f, 10);
        Object r11 = r29.I();
        if (r11 != C0480l.f6456a) goto L59;
        r11 = new C0444z(r12);
        r29.c0(r11);
    L59:
        B0.F r112 = (B0.F) r11;
        int r10 = r29.f6496P;
        InterfaceC0473h0 r122 = r29.m();
        InterfaceC1006q r153 = AbstractC0990a.d(r29, r152);
        InterfaceC0129k.g.getClass();
        C0127i r9 = C0128j.f1283b;
        r29.W();
        if (r29.f6495O == false) goto L62;
        r29.l(r9);
    L63:
        C0126h r7 = C0128j.f1287f;
        C0464d.T(r7, r29, r112);
        C0126h r8 = C0128j.f1286e;
        C0464d.T(r8, r29, r122);
        C0126h r113 = C0128j.g;
        if (r29.f6495O == false) goto L66;
    L67:
        f5.f.w(r10, r29, r10, r113);
    L68:
        C0126h r32 = C0128j.f1285d;
        C0464d.T(r32, r29, r153);
        InterfaceC1006q r102 = androidx.compose.foundation.layout.b.j(androidx.compose.ui.layout.a.c(r146, "text"), 0.0f, f5080e, 1);
        C0998i r42 = C0991b.f11140a;
        B0.F r154 = AbstractC0019m.e(r42, false);
        int r123 = r29.f6496P;
        InterfaceC0473h0 r52 = r29.m();
        InterfaceC1006q r6 = AbstractC0990a.d(r29, r102);
        r29.W();
        if (r29.f6495O == false) goto L71;
        r29.l(r9);
    L72:
        C0464d.T(r7, r29, r154);
        C0464d.T(r8, r29, r52);
        if (r29.f6495O == false) goto L75;
    L76:
        f5.f.w(r123, r29, r123, r113);
    L77:
        C0464d.T(r32, r29, r6);
        r21.invoke(r29, Integer.valueOf(r13 & 14));
        r29.p(true);
        r29.T(-904778058);
        if (r22 == null) goto L89;
        InterfaceC1006q r62 = androidx.compose.ui.layout.a.c(r146, "action");
        B0.F r124 = AbstractC0019m.e(r42, false);
        int r103 = r29.f6496P;
        InterfaceC0473h0 r155 = r29.m();
        InterfaceC1006q r63 = AbstractC0990a.d(r29, r62);
        r29.W();
        if (r29.f6495O == false) goto L82;
        r29.l(r9);
    L83:
        C0464d.T(r7, r29, r124);
        C0464d.T(r8, r29, r155);
        if (r29.f6495O == false) goto L86;
    L87:
        f5.f.w(r103, r29, r103, r113);
    L88:
        C0464d.T(r32, r29, r63);
        C0126h r125 = r113;
        boolean r104 = false;
        C0464d.b(new C0479k0[]{M.f4922a.a(new C1292u(r25)), r1.f5398a.a(r24)}, r22, r29, (r13 & 112) | 8);
        r29.p(true);
    L90:
        r29.p(r104);
        r29.T(-904766579);
        if (r23 == null) goto L102;
        InterfaceC1006q r16 = androidx.compose.ui.layout.a.c(r146, "dismissAction");
        B0.F r43 = AbstractC0019m.e(r42, r104);
        int r64 = r29.f6496P;
        InterfaceC0473h0 r105 = r29.m();
        InterfaceC1006q r17 = AbstractC0990a.d(r29, r16);
        r29.W();
        if (r29.f6495O == false) goto L95;
        r29.l(r9);
    L96:
        C0464d.T(r7, r29, r43);
        C0464d.T(r8, r29, r105);
        if (r29.f6495O == false) goto L99;
    L100:
        f5.f.w(r64, r29, r64, r125);
    L101:
        C0464d.T(r32, r29, r17);
        C0464d.a(M.f4922a.a(new C1292u(r27)), r23, r29, ((r13 >> 3) & 112) | 8);
        boolean r18 = true;
        r29.p(true);
        boolean r33 = false;
    L103:
        r29.p(r33);
        r29.p(r18);
    L104:
        C0481l0 r106 = r29.s();
        if (r106 == null) goto L108;
        r106.f6460d = new Y0(r21, r22, r23, r24, r25, r27, r30);
        return;
    L108:
        return;
    L99:
        if (kotlin.jvm.internal.l.c(r29.I(), Integer.valueOf(r64)) == true) goto L101;
    L95:
        r29.f0();
        goto L96
    L102:
        r18 = true;
        r33 = r104;
        goto L103
    L86:
        if (kotlin.jvm.internal.l.c(r29.I(), Integer.valueOf(r103)) == true) goto L88;
    L82:
        r29.f0();
        goto L83
    L89:
        r125 = r113;
        r104 = false;
        goto L90
    L75:
        if (kotlin.jvm.internal.l.c(r29.I(), Integer.valueOf(r123)) == true) goto L77;
    L71:
        r29.f0();
        goto L72
    L66:
        if (kotlin.jvm.internal.l.c(r29.I(), Integer.valueOf(r10)) == true) goto L68;
    L62:
        r29.f0();
        goto L63
    L55:
        r15 = 0;
        goto L56
    L48:
        if (r29.z() == false) goto L51;
        r29.N();
        goto L104
    L5:
        if (r29.h(r21) == false) goto L7;
        int r132 = 4;
    L8:
        r13 = r132 | r30;
        goto L11
    L7:
        r132 = 2;
        goto L8
    }
}
