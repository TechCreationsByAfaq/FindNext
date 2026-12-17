package androidx.compose.material3;

import A.AbstractC0019m;
import B0.F;
import B5.c;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import K0.g;
import P.AbstractC0396a0;
import P.F0;
import P.G;
import P.I;
import P.N0;
import P.k1;
import P.l1;
import P.m1;
import R.q;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import S.R0;
import androidx.compose.foundation.e;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import f5.f;
import kotlin.jvm.internal.l;
import l0.C1292u;
import l0.M;
import u.S;
import u.l0;
import v.AbstractC1812s;
import z.j;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final float f9039a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final float f9040b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public static final float f9041c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public static final float f9042d = 0.0f;

    /* renamed from: e, reason: collision with root package name */
    public static final float f9043e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    public static final S f9044f = null;
    public static final l0 g = null;

    static {
        float r02 = q.f6143b;
        f9039a = r02;
        f9040b = q.g;
        f9041c = q.f6147f;
        float r12 = q.f6145d;
        f9042d = r12;
        f9043e = (r12 - r02) / 2;
        f9044f = new S();
        g = new l0(100, null, 6);
    }

    public static final void a(boolean r50, c r51, InterfaceC1006q r52, boolean r53, k1 r54, C0488p r55, int r56) {
        r55.U(1580463220);
        if (r55.g(r50) == false) goto L5;
        int r12 = 4;
    L6:
        int r13 = r56 | r12;
        if (r55.h(r51) == false) goto L9;
        int r32 = 32;
    L10:
        int r14 = (r13 | r32) | 1666432;
        if ((599187 & r14) == 599186) goto L13;
    L16:
        r55.P();
        int r33 = r56 & 1;
        InterfaceC1006q r42 = C1003n.f11167a;
        if (r33 != 0) goto L19;
    L23:
        G r34 = (G) r55.k(I.f4895a);
        k1 r7 = r34.f4842T;
        if (r7 != null) goto L26;
        float r8 = q.f6142a;
        long r17 = I.c(r34, 10);
        long r19 = I.c(r34, 26);
        long r37 = C1292u.f13070f;
        long r23 = I.c(r34, 11);
        long r25 = I.c(r34, 24);
        long r27 = I.c(r34, 39);
        long r29 = I.c(r34, 24);
        long r31 = I.c(r34, 39);
        long r10 = C1292u.b(1.0f, I.c(r34, 35));
        long r122 = r34.f4857p;
        r7 = new k1(r17, r19, r37, r23, r25, r27, r29, r31, M.l(r10, r122), M.l(C1292u.b(0.12f, I.c(r34, 18)), r122), r37, M.l(C1292u.b(0.38f, I.c(r34, 18)), r122), M.l(C1292u.b(0.38f, I.c(r34, 18)), r122), M.l(C1292u.b(0.12f, I.c(r34, 39)), r122), M.l(C1292u.b(0.12f, I.c(r34, 18)), r122), M.l(C1292u.b(0.38f, I.c(r34, 39)), r122));
        r34.f4842T = r7;
    L26:
        int r02 = r14 & (-458753);
        InterfaceC1006q r132 = r42;
        k1 r16 = r7;
        boolean r49 = true;
    L22:
        int r72 = r02;
        r55.q();
        r55.T(783532531);
        Object r03 = r55.I();
        if (r03 != C0480l.f6456a) goto L30;
        r03 = new j();
        r55.c0(r03);
    L30:
        j r11 = (j) r03;
        r55.p(false);
        if (r51 == null) goto L33;
        R0 r04 = AbstractC0396a0.f5022a;
        boolean r35 = r49;
        r42 = androidx.compose.foundation.selection.c.c(MinimumInteractiveModifier.f9036a, r50, r11, r35, new g(2), r51);
    L33:
        InterfaceC1006q r05 = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.q(r132.e(r42)), f9041c, f9042d);
        float r15 = q.f6142a;
        boolean r9 = r49;
        k1 r102 = r16;
        b(r05, r50, r9, r102, r11, N0.a(5, r55), r55, ((r72 << 3) & 112) | 24960);
        InterfaceC1006q r36 = r132;
        k1 r57 = r16;
        boolean r43 = r49;
    L34:
        C0481l0 r73 = r55.s();
        if (r73 == null) goto L38;
        r73.f6460d = new l1(r50, r51, r36, r43, r57, r56);
        return;
    L38:
        return;
    L19:
        if (r55.x() == true) goto L23;
        r55.N();
        r02 = r14 & (-458753);
        r132 = r52;
        r49 = r53;
        r16 = r54;
        goto L22
    L13:
        if (r55.z() == false) goto L16;
        r55.N();
        r36 = r52;
        r43 = r53;
        r57 = r54;
        goto L34
    L9:
        r32 = 16;
        goto L10
    L5:
        r12 = 2;
        goto L6
    }

    public static final void b(InterfaceC1006q r16, boolean r17, boolean r18, k1 r19, j r20, l0.S r21, C0488p r22, int r23) {
        r22.U(-1594099146);
        if ((r23 & 6) == 0) goto L5;
        int r8 = r23;
    L11:
        if ((r23 & 48) != 0) goto L18;
        if (r22.g(r17) == false) goto L15;
        int r11 = 32;
    L16:
        r8 = r8 | r11;
        goto L18
    L15:
        r11 = 16;
    L18:
        if ((r23 & 384) != 0) goto L25;
        if (r22.g(r18) == false) goto L22;
        int r112 = 256;
    L23:
        r8 = r8 | r112;
        goto L25
    L22:
        r112 = 128;
    L25:
        if ((r23 & 3072) != 0) goto L32;
        if (r22.f(r19) == false) goto L29;
        int r113 = 2048;
    L30:
        r8 = r8 | r113;
        goto L32
    L29:
        r113 = 1024;
    L32:
        if ((r23 & 24576) != 0) goto L39;
        if (r22.h(null) == false) goto L36;
        int r114 = 16384;
    L37:
        r8 = r8 | r114;
        goto L39
    L36:
        r114 = 8192;
    L39:
        if ((196608 & r23) != 0) goto L46;
        if (r22.f(r20) == false) goto L43;
        int r115 = 131072;
    L44:
        r8 = r8 | r115;
        goto L46
    L43:
        r115 = 65536;
    L46:
        if ((1572864 & r23) != 0) goto L53;
        if (r22.f(r21) == false) goto L50;
        int r116 = 1048576;
    L51:
        r8 = r8 | r116;
        goto L53
    L50:
        r116 = 524288;
    L53:
        if ((r8 & 599187) == 599186) goto L55;
    L58:
        if (r18 == false) goto L62;
        if (r17 == false) goto L61;
        long r117 = r19.f5218b;
    L65:
        if (r18 == false) goto L69;
        if (r17 == false) goto L68;
        long r13 = r19.f5217a;
    L72:
        float r82 = q.f6142a;
        l0.S r83 = N0.a(5, r22);
        float r15 = q.f6146e;
        if (r18 == false) goto L77;
        if (r17 == false) goto L76;
        long r9 = r19.f5219c;
    L80:
        InterfaceC1006q r84 = androidx.compose.foundation.a.b(AbstractC1812s.b(r16, r15, r9, r83), r117, r83);
        F r92 = AbstractC0019m.e(C0991b.f11140a, false);
        int r118 = r22.f6496P;
        InterfaceC0473h0 r12 = r22.m();
        InterfaceC1006q r85 = AbstractC0990a.d(r22, r84);
        InterfaceC0129k.g.getClass();
        C0127i r152 = C0128j.f1283b;
        r22.W();
        if (r22.f6495O == false) goto L83;
        r22.l(r152);
    L84:
        C0126h r10 = C0128j.f1287f;
        C0464d.T(r10, r22, r92);
        C0126h r93 = C0128j.f1286e;
        C0464d.T(r93, r22, r12);
        C0126h r122 = C0128j.g;
        if (r22.f6495O == false) goto L87;
    L88:
        f.w(r118, r22, r118, r122);
    L89:
        C0126h r14 = C0128j.f1285d;
        C0464d.T(r14, r22, r85);
        InterfaceC1006q r24 = androidx.compose.foundation.a.b(e.a(androidx.compose.foundation.layout.a.f8989a.a(C1003n.f11167a, C0991b.f11143d).e(new ThumbElement(r20, r17)), r20, F0.a(false, q.f6144c / 2, r22, 54, 4)), r13, r21);
        F r32 = AbstractC0019m.e(C0991b.f11144e, false);
        int r42 = r22.f6496P;
        InterfaceC0473h0 r86 = r22.m();
        InterfaceC1006q r25 = AbstractC0990a.d(r22, r24);
        r22.W();
        if (r22.f6495O == false) goto L92;
        r22.l(r152);
    L93:
        C0464d.T(r10, r22, r32);
        C0464d.T(r93, r22, r86);
        if (r22.f6495O == false) goto L96;
    L97:
        f.w(r42, r22, r42, r122);
    L98:
        C0464d.T(r14, r22, r25);
        r22.T(1163457794);
        r22.p(false);
        r22.p(true);
        r22.p(true);
    L99:
        C0481l0 r87 = r22.s();
        if (r87 == null) goto L103;
        r87.f6460d = new m1(r16, r17, r18, r19, r20, r21, r23);
        return;
    L103:
        return;
    L96:
        if (l.c(r22.I(), Integer.valueOf(r42)) == true) goto L98;
    L92:
        r22.f0();
        goto L93
    L87:
        if (l.c(r22.I(), Integer.valueOf(r118)) == true) goto L89;
    L83:
        r22.f0();
        goto L84
    L76:
        r9 = r19.g;
        goto L80
    L77:
        if (r17 == false) goto L79;
        r9 = r19.f5225k;
        goto L80
    L79:
        r9 = r19.f5229o;
        goto L80
    L68:
        r13 = r19.f5221e;
        goto L72
    L69:
        if (r17 == false) goto L71;
        r13 = r19.f5224i;
        goto L72
    L71:
        r13 = r19.f5227m;
        goto L72
    L61:
        r117 = r19.f5222f;
        goto L65
    L62:
        if (r17 == false) goto L64;
        r117 = r19.j;
        goto L65
    L64:
        r117 = r19.f5228n;
        goto L65
    L55:
        if (r22.z() == false) goto L58;
        r22.N();
        goto L99
    L5:
        if (r22.f(r16) == false) goto L7;
        int r88 = 4;
    L8:
        r8 = r88 | r23;
        goto L11
    L7:
        r88 = 2;
        goto L8
    }
}
