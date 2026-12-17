package P;

import A.C0023q;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C1003n;
import e0.InterfaceC1006q;

/* renamed from: P.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0409h {

    /* renamed from: a, reason: collision with root package name */
    public static final float f5132a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final float f5133b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public static final float f5134c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f5135d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public static final A.h0 f5136e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final A.h0 f5137f = null;
    public static final A.h0 g = null;

    static {
        f5132a = 280;
        f5133b = 560;
        f5134c = 8;
        f5135d = 12;
        float r02 = 24;
        f5136e = new A.h0(r02, r02, r02, r02);
        float r12 = 16;
        androidx.compose.foundation.layout.b.c(r12);
        f5137f = androidx.compose.foundation.layout.b.c(r12);
        g = androidx.compose.foundation.layout.b.c(r02);
    }

    public static final void a(a0.a r20, C1003n r21, a0.a r22, a0.a r23, l0.S r24, long r25, float r27, long r28, long r30, long r32, long r34, C0488p r36, int r37) {
        r36.U(1522575799);
        int r02 = r37 | 48;
        if (r36.h(null) == false) goto L5;
        int r12 = 256;
    L6:
        int r03 = r02 | r12;
        if (r36.h(r22) == false) goto L9;
        int r13 = 2048;
    L10:
        int r04 = r03 | r13;
        if (r36.h(r23) == false) goto L13;
        int r14 = 16384;
    L14:
        int r05 = r04 | r14;
        if (r36.f(r24) == false) goto L17;
        int r15 = 131072;
    L18:
        int r06 = r05 | r15;
        if (r36.e(r25) == false) goto L21;
        int r16 = 1048576;
    L22:
        int r07 = r06 | r16;
        if (r36.c(r27) == false) goto L25;
        int r17 = 8388608;
    L26:
        int r08 = r07 | r17;
        if (r36.e(r28) == false) goto L29;
        int r18 = 67108864;
    L30:
        int r09 = r08 | r18;
        if (r36.e(r30) == false) goto L33;
        int r19 = 536870912;
    L34:
        int r010 = r09 | r19;
        if (r36.e(r32) == false) goto L38;
        char r110 = 4;
    L40:
        if (r36.e(r34) == false) goto L42;
        char r9 = ' ';
    L43:
        int r111 = r110 | r9;
        if ((306783379 & r010) == 306783378) goto L46;
    L51:
        C1003n r162 = C1003n.f11167a;
        int r112 = r010 >> 12;
        int r26 = (r112 & 112) | 12582918;
        j1.a(r162, r24, r25, 0, r27, 0.0f, null, a0.f.b(-2126308228, new C0397b(r22, r23, r30, r32, r34, r28, r20), r36), r36, ((r112 & 896) | r26) | ((r010 >> 9) & 57344), 104);
        C1003n r33 = r162;
    L52:
        C0481l0 r011 = r36.s();
        if (r011 == null) goto L56;
        r011.f6460d = new C0399c(r20, r33, r22, r23, r24, r25, r27, r28, r30, r32, r34, r37);
        return;
    L56:
        return;
    L46:
        if ((r111 & 19) != 18) goto L51;
        if (r36.z() == false) goto L51;
        r36.N();
        r33 = r21;
        goto L52
    L42:
        r9 = 16;
        goto L43
    L38:
        r110 = 2;
        goto L40
    L33:
        r19 = 268435456;
        goto L34
    L29:
        r18 = 33554432;
        goto L30
    L25:
        r17 = 4194304;
        goto L26
    L21:
        r16 = 524288;
        goto L22
    L17:
        r15 = 65536;
        goto L18
    L13:
        r14 = 8192;
        goto L14
    L9:
        r13 = 1024;
        goto L10
    L5:
        r12 = 128;
        goto L6
    }

    public static final void b(a0.a r6, C0488p r7, int r8) {
        r7.U(586821353);
        if ((r8 & 147) == 146) goto L5;
    L8:
        Object r02 = r7.I();
        if (r02 != C0480l.f6456a) goto L11;
        r02 = new C0444z(1);
        r7.c0(r02);
    L11:
        B0.F r03 = (B0.F) r02;
        C1003n r12 = C1003n.f11167a;
        int r22 = r7.f6496P;
        InterfaceC0473h0 r32 = r7.m();
        InterfaceC1006q r13 = AbstractC0990a.d(r7, r12);
        InterfaceC0129k.g.getClass();
        C0127i r42 = C0128j.f1283b;
        r7.W();
        if (r7.f6495O == false) goto L14;
        r7.l(r42);
    L15:
        C0464d.T(C0128j.f1287f, r7, r03);
        C0464d.T(C0128j.f1286e, r7, r32);
        C0126h r04 = C0128j.g;
        if (r7.f6495O == false) goto L18;
    L19:
        f5.f.w(r22, r7, r22, r04);
    L20:
        C0464d.T(C0128j.f1285d, r7, r13);
        r6.invoke(r7, 6);
        r7.p(true);
    L21:
        C0481l0 r72 = r7.s();
        if (r72 == null) goto L25;
        r72.f6460d = new A.I(r6, r8, 4);
        return;
    L25:
        return;
    L18:
        if (kotlin.jvm.internal.l.c(r7.I(), Integer.valueOf(r22)) == true) goto L20;
    L14:
        r7.f0();
        goto L15
    L5:
        if (r7.z() == false) goto L8;
        r7.N();
        goto L21
    }

    public static final void c(B5.a r33, a0.a r34, C1003n r35, a0.a r36, a0.a r37, a0.a r38, l0.S r39, long r40, long r42, long r44, long r46, float r48, c1.p r49, C0488p r50, int r51, int r52) {
        r50.U(-919826268);
        if ((r51 & 6) == 0) goto L5;
        int r02 = r51;
    L10:
        int r43 = 16;
        if ((r51 & 48) != 0) goto L18;
        if (r50.h(r34) == false) goto L15;
        int r32 = 32;
    L16:
        r02 = r02 | r32;
        goto L18
    L15:
        r32 = 16;
    L18:
        if ((r51 & 384) != 0) goto L25;
        if (r50.f(r35) == false) goto L22;
        int r310 = 256;
    L23:
        r02 = r02 | r310;
        goto L25
    L22:
        r310 = 128;
    L25:
        if ((r51 & 3072) != 0) goto L33;
        if (r50.h(r36) == false) goto L29;
        int r16 = 2048;
    L30:
        r02 = r02 | r16;
        goto L33
    L29:
        r16 = 1024;
    L33:
        if ((r51 & 24576) != 0) goto L40;
        if (r50.h(null) == false) goto L37;
        int r12 = 16384;
    L38:
        r02 = r02 | r12;
        goto L40
    L37:
        r12 = 8192;
    L40:
        if ((196608 & r51) != 0) goto L48;
        if (r50.h(r37) == false) goto L44;
        int r17 = 131072;
    L45:
        r02 = r02 | r17;
        goto L48
    L44:
        r17 = 65536;
    L48:
        if ((r51 & 1572864) != 0) goto L55;
        if (r50.h(r38) == false) goto L52;
        int r18 = 1048576;
    L53:
        r02 = r02 | r18;
        goto L55
    L52:
        r18 = 524288;
    L55:
        if ((r51 & 12582912) != 0) goto L62;
        if (r50.f(r39) == false) goto L59;
        int r19 = 8388608;
    L60:
        r02 = r02 | r19;
        goto L62
    L59:
        r19 = 4194304;
    L62:
        if ((r51 & 100663296) != 0) goto L69;
        if (r50.e(r40) == false) goto L66;
        int r21 = 67108864;
    L67:
        r02 = r02 | r21;
        goto L69
    L66:
        r21 = 33554432;
    L69:
        if ((r51 & 805306368) != 0) goto L76;
        if (r50.e(r42) == false) goto L73;
        int r212 = 536870912;
    L74:
        r02 = r02 | r212;
        goto L76
    L73:
        r212 = 268435456;
    L76:
        if ((r52 & 6) == 0) goto L78;
        int r22 = r52;
    L84:
        if ((r52 & 48) != 0) goto L90;
        if (r50.e(r46) == false) goto L88;
        r43 = 32;
    L88:
        r22 = r22 | r43;
    L90:
        if ((r52 & 384) != 0) goto L97;
        if (r50.c(r48) == false) goto L94;
        int r172 = 256;
    L95:
        r22 = r22 | r172;
        goto L97
    L94:
        r172 = 128;
    L97:
        if ((r52 & 3072) != 0) goto L105;
        if (r50.f(r49) == false) goto L101;
        int r192 = 2048;
    L102:
        r22 = r22 | r192;
        goto L105
    L101:
        r192 = 1024;
    L105:
        if ((r02 & 306783379) == 306783378) goto L107;
    L112:
        d(r33, r35, r49, a0.f.b(-1852840226, new C0403e(r37, r38, r39, r40, r48, r42, r44, r46, r36, r34), r50), r50, (((r02 >> 3) & 112) | ((r02 & 14) | 3072)) | ((r22 >> 3) & 896));
    L113:
        C0481l0 r6 = r50.s();
        if (r6 == null) goto L117;
        r6.f6460d = new C0405f(r33, r34, r35, r36, r37, r38, r39, r40, r42, r44, r46, r48, r49, r51, r52, 0);
        return;
    L117:
        return;
    L107:
        if ((r22 & 1171) != 1170) goto L112;
        if (r50.z() == false) goto L112;
        r50.N();
        goto L113
    L78:
        if (r50.e(r44) == false) goto L80;
        int r162 = 4;
    L81:
        r22 = r52 | r162;
        goto L84
    L80:
        r162 = 2;
        goto L81
    L5:
        if (r50.h(r33) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r51;
        goto L10
    L7:
        r03 = 2;
        goto L8
    }

    public static final void d(B5.a r9, C1003n r10, c1.p r11, a0.a r12, C0488p r13, int r14) {
        r13.U(-1922902937);
        if ((r14 & 6) == 0) goto L5;
        int r02 = r14;
    L11:
        if ((r14 & 48) != 0) goto L18;
        if (r13.f(r10) == false) goto L15;
        int r15 = 32;
    L16:
        r02 = r02 | r15;
        goto L18
    L15:
        r15 = 16;
    L18:
        if ((r14 & 384) != 0) goto L25;
        if (r13.f(r11) == false) goto L22;
        int r16 = 256;
    L23:
        r02 = r02 | r16;
        goto L25
    L22:
        r16 = 128;
    L25:
        if ((r14 & 3072) != 0) goto L32;
        if (r13.h(r12) == false) goto L29;
        int r17 = 2048;
    L30:
        r02 = r02 | r17;
        goto L32
    L29:
        r17 = 1024;
    L32:
        if ((r02 & 1171) == 1170) goto L34;
    L37:
        v0.c.b(r9, r11, a0.f.b(905289008, new C0023q(r10, r12, 9), r13), r13, ((r02 & 14) | 384) | ((r02 >> 3) & 112), 0);
    L38:
        C0481l0 r132 = r13.s();
        if (r132 == null) goto L42;
        r132.f6460d = new C0407g(r9, r10, r11, r12, r14, 0);
        return;
    L42:
        return;
    L34:
        if (r13.z() == false) goto L37;
        r13.N();
        goto L38
    L5:
        if (r13.h(r9) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r14;
        goto L11
    L7:
        r03 = 2;
        goto L8
    }
}
