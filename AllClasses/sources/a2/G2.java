package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.AbstractC0028w;
import A.C0027v;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0423o;
import S.C0464d;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.foundation.layout.FillElement;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import l0.C1292u;
import o5.C1507g;
import p5.AbstractC1545k;
import p5.AbstractC1557w;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import r0.C1632j;
import r0.C1635m;
import r0.C1636n;
import v.AbstractC1812s;
import v.AbstractC1816w;
import v.C1815v;

/* loaded from: classes.dex */
public abstract class G2 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f7771a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final long f7772b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final long f7773c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final long f7774d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f7775e = 0;

    static {
        f7771a = l0.M.d(4281564371L);
        f7772b = l0.M.d(4293193727L);
        f7773c = l0.M.d(4278814565L);
        f7774d = l0.M.d(4292667897L);
    }

    public static final void a(final String r22, InterfaceC1006q r23, boolean r24, boolean r25, C1628f r26, final B5.a r27, C0488p r28, final int r29, final int r30) {
        kotlin.jvm.internal.l.g(r27, "click");
        r28.U(992412060);
        if ((r29 & 6) == 0) goto L5;
        int r6 = r29;
    L10:
        int r32 = r30 & 2;
        if (r32 == 0) goto L15;
        r6 = r6 | 48;
    L13:
        InterfaceC1006q r7 = r23;
    L21:
        int r42 = r30 & 4;
        if (r42 == 0) goto L26;
        r6 = r6 | 384;
    L24:
        boolean r9 = r24;
    L32:
        int r10 = r30 & 8;
        if (r10 == 0) goto L37;
        r6 = r6 | 3072;
    L35:
        boolean r11 = r25;
    L43:
        int r210 = r30 & 16;
        if (r210 == 0) goto L48;
        r6 = r6 | 24576;
    L46:
        C1628f r12 = r26;
    L55:
        if ((196608 & r29) == 0) goto L57;
    L61:
        int r13 = r6;
        if ((74899 & r13) == 74898) goto L64;
    L67:
        if (r32 == 0) goto L69;
        InterfaceC1006q r8 = C1003n.f11167a;
    L70:
        if (r42 == 0) goto L72;
        boolean r17 = false;
    L73:
        if (r10 == 0) goto L75;
        boolean r18 = true;
    L77:
        if (r210 == 0) goto L79;
        r12 = null;
    L79:
        InterfaceC1006q r92 = androidx.compose.foundation.layout.c.e(r8.e(androidx.compose.foundation.layout.c.f8990a), 52, Float.NaN);
        F.d r102 = F.e.a(17);
        float r211 = 6;
        float r43 = 9;
        A.h0 r112 = new A.h0(r211, r43, r211, r43);
        if (r17 == false) goto L82;
        C1815v r19 = AbstractC1816w.a(1, l0.M.d(4290238207L));
    L83:
        A.h0 r212 = AbstractC0423o.f5343a;
        if (r17 == false) goto L86;
        long r213 = C1292u.f13067c;
    L87:
        if (r17 == false) goto L89;
        long r44 = X0.f8099a;
    L90:
        InterfaceC1006q r21 = r8;
        P.E0.b(r27, r92, r18, r102, AbstractC0423o.a(r213, r44, r28, 12), null, r19, r112, a0.f.b(-1162121844, new W0(r12, r22, 1), r28), r28, (((r13 >> 15) & 14) | 817889280) | ((r13 >> 3) & 896), 288);
        final C1628f r52 = r12;
        final boolean r33 = r17;
        final boolean r45 = r18;
        final InterfaceC1006q r214 = r21;
    L91:
        C0481l0 r93 = r28.s();
        if (r93 == null) goto L95;
        r93.f6460d = new D2(r22, r214, r33, r45, r52, r27, r29, r30);
        return;
    L95:
        return;
    L89:
        r44 = C1292u.f13067c;
        goto L90
    L86:
        r213 = f7771a;
        goto L87
    L82:
        r19 = null;
        goto L83
    L75:
        r18 = r11;
        goto L77
    L72:
        r17 = r9;
        goto L73
    L69:
        r8 = r7;
        goto L70
    L64:
        if (r28.z() == false) goto L67;
        r28.N();
        r214 = r7;
        r33 = r9;
        r45 = r11;
        r52 = r12;
        goto L91
    L57:
        if (r28.h(r27) == false) goto L59;
        int r132 = 131072;
    L60:
        r6 = r6 | r132;
        goto L61
    L59:
        r132 = 65536;
        goto L60
    L48:
        if ((r29 & 24576) != 0) goto L46;
        r12 = r26;
        if (r28.f(r12) == false) goto L52;
        int r133 = 16384;
    L53:
        r6 = r6 | r133;
        goto L55
    L52:
        r133 = 8192;
        goto L53
    L37:
        if ((r29 & 3072) != 0) goto L35;
        r11 = r25;
        if (r28.g(r11) == false) goto L41;
        int r122 = 2048;
    L42:
        r6 = r6 | r122;
        goto L43
    L41:
        r122 = 1024;
        goto L42
    L26:
        if ((r29 & 384) != 0) goto L24;
        r9 = r24;
        if (r28.g(r9) == false) goto L30;
        int r103 = 256;
    L31:
        r6 = r6 | r103;
        goto L32
    L30:
        r103 = 128;
        goto L31
    L15:
        if ((r29 & 48) != 0) goto L13;
        r7 = r23;
        if (r28.f(r7) == false) goto L19;
        int r94 = 32;
    L20:
        r6 = r6 | r94;
        goto L21
    L19:
        r94 = 16;
        goto L20
    L5:
        if (r28.f(r22) == false) goto L7;
        int r62 = 4;
    L8:
        r6 = r62 | r29;
        goto L10
    L7:
        r62 = 2;
        goto L8
    }

    public static final void b(final boolean r7, final B5.a r8, final B5.a r9, C0488p r10, final int r11) {
        kotlin.jvm.internal.l.g(r8, "invite");
        kotlin.jvm.internal.l.g(r9, "secondary");
        r10.U(1978079485);
        if (r10.g(r7) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r11;
        if (r10.h(r8) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if (r10.h(r9) == false) goto L13;
        int r13 = 256;
    L15:
        if (((r04 | r13) & 147) == 146) goto L17;
    L20:
        AbstractC0005b.a(androidx.compose.foundation.layout.c.f8990a, null, a0.f.b(-1426422041, new E2(r7, r8, r9), r10), r10, 3078, 6);
    L21:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L25;
        r102.f6460d = new C0656z2(r7, r8, r9, r11);
        return;
    L25:
        return;
    L17:
        if (r10.z() == false) goto L20;
        r10.N();
        goto L21
    L13:
        r13 = 128;
        goto L15
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void c(String r18, N1 r19, boolean r20, List r21, Map r22, int r23, C0488p r24, int r25) {
        r24.U(-1772733557);
        if (r24.f(r18) == false) goto L5;
        int r7 = 4;
    L6:
        int r72 = r7 | r25;
        if (r24.f(r19) == false) goto L9;
        int r8 = 32;
    L10:
        int r73 = r72 | r8;
        if (r24.g(r20) == false) goto L13;
        int r82 = 256;
    L14:
        int r74 = r73 | r82;
        if ((r25 & 3072) != 0) goto L22;
        if (r24.h(r21) == false) goto L19;
        int r83 = 2048;
    L20:
        r74 = r74 | r83;
        goto L22
    L19:
        r83 = 1024;
    L22:
        if ((r25 & 24576) != 0) goto L29;
        if (r24.h(r22) == false) goto L26;
        int r84 = 16384;
    L27:
        r74 = r74 | r84;
        goto L29
    L26:
        r84 = 8192;
    L29:
        if (r24.d(r23) == false) goto L31;
        int r85 = 131072;
    L32:
        int r16 = r74 | r85;
        if ((r16 & 74899) == 74898) goto L35;
    L38:
        ArrayList r75 = new ArrayList();
        Iterator r86 = r21.iterator();
    L40:
        if (r86.hasNext() == false) goto L46;
        C0598l r9 = (C0598l) r86.next();
        C0571e0 r11 = (C0571e0) r22.get(r9.f8398a);
        C1507g r12 = null;
        if (r11 == null) goto L44;
        r12 = new C1507g(r11.f8252c, new N1(0, r9.f8399b, r9.f8400c, null));
    L44:
        if (r12 == null) goto L40;
        r75.add(r12);
        goto L40
    L46:
        Map r112 = AbstractC1557w.c0(r75);
        InterfaceC1006q r76 = androidx.compose.foundation.layout.c.d(androidx.compose.foundation.layout.c.f8990a, r23);
        kotlin.jvm.internal.l.g(r76, "<this>");
        InterfaceC1006q r77 = androidx.compose.foundation.a.b(AbstractC0984a.n(r76, X0.g), l0.M.d(4292799479L), l0.M.f12997a);
        B0.F r87 = AbstractC0019m.e(C0991b.f11140a, false);
        int r92 = r24.f6496P;
        InterfaceC0473h0 r10 = r24.m();
        InterfaceC1006q r78 = AbstractC0990a.d(r24, r77);
        InterfaceC0129k.g.getClass();
        C0127i r122 = C0128j.f1283b;
        r24.W();
        if (r24.f6495O == false) goto L49;
        r24.l(r122);
    L50:
        C0464d.T(C0128j.f1287f, r24, r87);
        C0464d.T(C0128j.f1286e, r24, r10);
        C0126h r88 = C0128j.g;
        if (r24.f6495O == false) goto L53;
    L54:
        f5.f.w(r92, r24, r92, r88);
    L55:
        C0464d.T(C0128j.f1285d, r24, r78);
        InterfaceC1006q r89 = androidx.compose.foundation.layout.a.f8989a.b();
        String r79 = r19.f7916a + " (You)";
        kotlin.jvm.internal.l.g(r79, "name");
        String r93 = r19.f7917b;
        kotlin.jvm.internal.l.g(r93, "role");
        AbstractC0623r1.h(r18, r89, 0.0f, new N1(r19.f7918c, r79, r93, r19.f7919d), r112, null, r24, r16 & 14, 36);
        i(r20, r24, (r16 >> 6) & 14);
        r24.p(true);
    L56:
        C0481l0 r810 = r24.s();
        if (r810 == null) goto L65;
        r810.f6460d = new J0(r18, r19, r20, r21, r22, r23, r25);
        return;
    L65:
        return;
    L53:
        if (kotlin.jvm.internal.l.c(r24.I(), Integer.valueOf(r92)) == true) goto L55;
    L49:
        r24.f0();
        goto L50
    L35:
        if (r24.z() == false) goto L38;
        r24.N();
        goto L56
    L31:
        r85 = 65536;
        goto L32
    L13:
        r82 = 128;
        goto L14
    L9:
        r8 = 16;
        goto L10
    L5:
        r7 = 2;
        goto L6
    }

    public static final void d(final String r23, C0488p r24, final int r25) {
        r24.U(-1728489733);
        if ((r25 & 6) == 0) goto L5;
        int r02 = r25;
    L11:
        if ((r02 & 3) == 2) goto L13;
    L16:
        P.r1.b(r23, null, X0.f8100b, K2.h.B(18), R0.k.f6247e, 0, null, 0, 0, false, 0, 0, null, r24, (r02 & 14) | 200064, 0, 131026);
    L17:
        C0481l0 r03 = r24.s();
        if (r03 == null) goto L21;
        r03.f6460d = new C0644w2(r23, r25);
        return;
    L21:
        return;
    L13:
        if (r24.z() == false) goto L16;
        r24.N();
        goto L17
    L5:
        if (r24.f(r23) == false) goto L7;
        int r04 = 4;
    L8:
        r02 = r25 | r04;
        goto L11
    L7:
        r04 = 2;
        goto L8
    }

    public static final void e(final C1628f r23, final String r24, final String r25, boolean r26, C0488p r27, final int r28, final int r29) {
        r27.U(-2142878202);
        if (r27.f(r23) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r28;
        if ((r28 & 48) != 0) goto L14;
        if (r27.f(r24) == false) goto L11;
        int r12 = 32;
    L12:
        r03 = r03 | r12;
        goto L14
    L11:
        r12 = 16;
    L14:
        if ((r28 & 384) == 0) goto L16;
    L20:
        int r13 = r29 & 8;
        if (r13 == 0) goto L26;
        r03 = r03 | 3072;
    L23:
        boolean r22 = r26;
    L24:
        int r11 = r03;
        if ((r11 & 1171) == 1170) goto L35;
    L38:
        if (r13 == 0) goto L40;
        boolean r21 = false;
    L41:
        C1003n r14 = C1003n.f11167a;
        InterfaceC1006q r210 = androidx.compose.foundation.layout.b.j(androidx.compose.foundation.layout.c.f8990a, 0.0f, 10, 1);
        C0027v r32 = AbstractC0025t.a(AbstractC0014h.g(12), C0991b.f11153s, r27, 54);
        int r42 = r27.f6496P;
        InterfaceC0473h0 r52 = r27.m();
        InterfaceC1006q r211 = AbstractC0990a.d(r27, r210);
        InterfaceC0129k.g.getClass();
        C0127i r6 = C0128j.f1283b;
        r27.W();
        if (r27.f6495O == false) goto L44;
        r27.l(r6);
    L45:
        C0126h r7 = C0128j.f1287f;
        C0464d.T(r7, r27, r32);
        C0126h r33 = C0128j.f1286e;
        C0464d.T(r33, r27, r52);
        C0126h r53 = C0128j.g;
        if (r27.f6495O == false) goto L48;
    L49:
        f5.f.w(r42, r27, r42, r53);
    L50:
        C0126h r43 = C0128j.f1285d;
        C0464d.T(r43, r27, r211);
        InterfaceC1006q r212 = androidx.compose.foundation.layout.c.i(r14, 100);
        if (r21 == false) goto L54;
        long r15 = l0.M.d(4292736234L);
    L53:
        long r04 = r15;
        if (r21 == false) goto L57;
        F.d r152 = F.e.f2236a;
    L58:
        InterfaceC1006q r05 = androidx.compose.foundation.a.b(r212, r04, r152);
        B0.F r16 = AbstractC0019m.e(C0991b.f11144e, false);
        int r213 = r27.f6496P;
        InterfaceC0473h0 r8 = r27.m();
        InterfaceC1006q r06 = AbstractC0990a.d(r27, r05);
        r27.W();
        if (r27.f6495O == false) goto L61;
        r27.l(r6);
    L62:
        C0464d.T(r7, r27, r16);
        C0464d.T(r33, r27, r8);
        if (r27.f6495O == false) goto L65;
    L66:
        f5.f.w(r213, r27, r213, r53);
    L67:
        C0464d.T(r43, r27, r06);
        InterfaceC1006q r214 = androidx.compose.foundation.layout.c.i(r14, 51);
        if (r21 == false) goto L71;
        long r07 = f7773c;
    L72:
        P.Z.a(r23, null, r214, r07, r27, (r11 & 14) | 432, 0);
        r27.p(true);
        P.r1.b(r24, null, X0.f8100b, K2.h.B(21), R0.k.f6248f, 0, new X0.i(3), 0, 0, false, 0, 0, null, r27, ((r11 >> 3) & 14) | 200064, 0, 130514);
        f(r25, true, 0, r27, ((r11 >> 6) & 14) | 48, 4);
        r27.p(true);
        final boolean r44 = r21;
    L73:
        C0481l0 r72 = r27.s();
        if (r72 == null) goto L77;
        r72.f6460d = new B2(r23, r24, r25, r44, r28, r29);
        return;
    L77:
        return;
    L71:
        r07 = X0.f8099a;
        goto L72
    L65:
        if (kotlin.jvm.internal.l.c(r27.I(), Integer.valueOf(r213)) == true) goto L67;
    L61:
        r27.f0();
        goto L62
    L57:
        r152 = F.e.a(31);
        goto L58
    L54:
        r15 = f7772b;
        goto L53
    L48:
        if (kotlin.jvm.internal.l.c(r27.I(), Integer.valueOf(r42)) == true) goto L50;
    L44:
        r27.f0();
        goto L45
    L40:
        r21 = r22;
        goto L41
    L35:
        if (r27.z() == false) goto L38;
        r27.N();
        r44 = r22;
        goto L73
    L26:
        if ((r28 & 3072) != 0) goto L23;
        r22 = r26;
        if (r27.g(r22) == false) goto L30;
        int r34 = 2048;
    L31:
        r03 = r03 | r34;
        goto L24
    L30:
        r34 = 1024;
        goto L31
    L16:
        if (r27.f(r25) == false) goto L18;
        int r17 = 256;
    L19:
        r03 = r03 | r17;
        goto L20
    L18:
        r17 = 128;
        goto L19
    L5:
        r02 = 2;
        goto L6
    }

    public static final void f(final String r26, boolean r27, long r28, C0488p r30, final int r31, final int r32) {
        kotlin.jvm.internal.l.g(r26, "value");
        r30.U(-1571018252);
        if ((r31 & 6) == 0) goto L5;
        int r02 = r31;
    L10:
        int r12 = r32 & 2;
        if (r12 == 0) goto L15;
        r02 = r02 | 48;
    L13:
        final boolean r22 = r27;
    L21:
        int r03 = r02 | 384;
        if ((r03 & 147) == 146) goto L24;
    L27:
        if (r12 == 0) goto L29;
        boolean r21 = false;
    L30:
        long r222 = X0.f8101c;
        FillElement r13 = androidx.compose.foundation.layout.c.f8990a;
        long r42 = K2.h.B(13);
        long r24 = K2.h.B(19);
        if (r21 == false) goto L33;
        int r23 = 3;
    L34:
        P.r1.b(r26, r13, r222, r42, null, 0, new X0.i(r23), r24, 0, false, 0, 0, null, r30, ((r03 & 14) | 3120) | (r03 & 896), 6, 129520);
        r22 = r21;
        final long r33 = r222;
    L35:
        C0481l0 r7 = r30.s();
        if (r7 == null) goto L39;
        r7.f6460d = new C0652y2(r26, r22, r33, r31, r32);
        return;
    L39:
        return;
    L33:
        r23 = 5;
        goto L34
    L29:
        r21 = r22;
        goto L30
    L24:
        if (r30.z() == false) goto L27;
        r30.N();
        r33 = r28;
        goto L35
    L15:
        if ((r31 & 48) != 0) goto L13;
        r22 = r27;
        if (r30.g(r22) == false) goto L19;
        int r34 = 32;
    L20:
        r02 = r02 | r34;
        goto L21
    L19:
        r34 = 16;
        goto L20
    L5:
        if (r30.f(r26) == false) goto L7;
        int r04 = 4;
    L8:
        r02 = r31 | r04;
        goto L10
    L7:
        r04 = 2;
        goto L8
    }

    public static final void g(String r12, String r13, B5.a r14, a0.a r15, C0488p r16, int r17, int r18) {
        kotlin.jvm.internal.l.g(r12, "title");
        r16.U(1077714880);
        if ((r17 & 6) == 0) goto L5;
        int r22 = r17;
    L10:
        int r32 = r18 & 2;
        if (r32 == 0) goto L15;
        r22 = r22 | 48;
    L13:
        String r52 = r13;
    L21:
        int r6 = r18 & 4;
        if (r6 == 0) goto L26;
        r22 = r22 | 384;
    L24:
        B5.a r7 = r14;
    L33:
        if ((r17 & 3072) != 0) goto L40;
        if (r16.h(r15) == false) goto L37;
        int r8 = 2048;
    L38:
        r22 = r22 | r8;
        goto L40
    L37:
        r8 = 1024;
    L40:
        if ((r22 & 1171) == 1170) goto L42;
    L45:
        if (r32 == 0) goto L47;
        String r23 = "";
    L48:
        if (r6 == 0) goto L50;
        B5.a r33 = null;
    L51:
        AbstractC0005b.a(androidx.compose.foundation.layout.c.f8992c, C0991b.f11141b, a0.f.b(1045986986, new K(r23, r15, r33, r12), r16), r16, 3126, 4);
    L52:
        C0481l0 r82 = r16.s();
        if (r82 == null) goto L56;
        r82.f6460d = new C(r12, r23, r33, r15, r17, r18, 1);
        return;
    L56:
        return;
    L50:
        r33 = r7;
        goto L51
    L47:
        r23 = r52;
        goto L48
    L42:
        if (r16.z() == false) goto L45;
        r16.N();
        r23 = r52;
        r33 = r7;
        goto L52
    L26:
        if ((r17 & 384) != 0) goto L24;
        r7 = r14;
        if (r16.h(r14) == false) goto L30;
        int r83 = 256;
    L31:
        r22 = r22 | r83;
        goto L33
    L30:
        r83 = 128;
        goto L31
    L15:
        if ((r17 & 48) != 0) goto L13;
        r52 = r13;
        if (r16.f(r13) == false) goto L19;
        int r62 = 32;
    L20:
        r22 = r22 | r62;
        goto L21
    L19:
        r62 = 16;
        goto L20
    L5:
        if (r16.f(r12) == false) goto L7;
        int r24 = 4;
    L8:
        r22 = r24 | r17;
        goto L10
    L7:
        r24 = 2;
        goto L8
    }

    public static final void h(final N1 r17, final ArrayList r18, final Set r19, final boolean r20, final B5.a r21, final B5.c r22, final B5.a r23, C0488p r24, final int r25) {
        kotlin.jvm.internal.l.g(r19, "active");
        kotlin.jvm.internal.l.g(r21, "self");
        kotlin.jvm.internal.l.g(r22, "member");
        kotlin.jvm.internal.l.g(r23, "invite");
        r24.U(34358915);
        if (r24.f(r17) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r25 | r02;
        if (r24.h(r18) == false) goto L9;
        int r12 = 32;
    L10:
        int r04 = r03 | r12;
        if (r24.h(r19) == false) goto L13;
        int r13 = 256;
    L14:
        int r05 = r04 | r13;
        if (r24.g(r20) == false) goto L17;
        int r14 = 2048;
    L18:
        int r06 = r05 | r14;
        if (r24.h(r21) == false) goto L21;
        int r15 = 16384;
    L22:
        int r07 = r06 | r15;
        if (r24.h(r22) == false) goto L25;
        int r16 = 131072;
    L26:
        int r08 = r07 | r16;
        if (r24.h(r23) == false) goto L29;
        int r110 = 1048576;
    L31:
        if (((r08 | r110) & 599187) == 599186) goto L33;
    L36:
        ArrayList r111 = AbstractC1545k.C0(AbstractC1545k.C0(v0.c.W(new C0598l("", S0.r.u(new StringBuilder(), r17.f7916a, " (You)"), r17.f7917b)), r18), v0.c.W(null));
        AbstractC0005b.a(androidx.compose.foundation.layout.c.f8990a, null, a0.f.b(1393497709, new C0577f2(r111, r23, r21, r22, r17, r20, r19), r24), r24, 3078, 6);
    L37:
        C0481l0 r142 = r24.s();
        if (r142 == null) goto L41;
        r142.f6460d = new C2(r17, r18, r19, r20, r21, r22, r23, r25);
        return;
    L41:
        return;
    L33:
        if (r24.z() == false) goto L36;
        r24.N();
        goto L37
    L29:
        r110 = 524288;
        goto L31
    L25:
        r16 = 65536;
        goto L26
    L21:
        r15 = 8192;
        goto L22
    L17:
        r14 = 1024;
        goto L18
    L13:
        r13 = 128;
        goto L14
    L9:
        r12 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void i(final boolean r24, C0488p r25, final int r26) {
        r25.U(2070266251);
        if ((r26 & 6) == 0) goto L5;
        int r12 = r26;
    L11:
        if ((r12 & 3) == 2) goto L13;
    L16:
        C1003n r13 = C1003n.f11167a;
        InterfaceC1006q r22 = androidx.compose.foundation.layout.b.h(r13, 12);
        long r52 = C1292u.f13067c;
        F.d r7 = F.e.f2236a;
        InterfaceC1006q r23 = androidx.compose.foundation.layout.b.i(androidx.compose.foundation.a.b(r22, r52, r7), 9, 4);
        A.n0 r42 = A.l0.b(AbstractC0014h.g(6), C0991b.f11150p, r25, 54);
        int r53 = r25.f6496P;
        InterfaceC0473h0 r6 = r25.m();
        InterfaceC1006q r27 = AbstractC0990a.d(r25, r23);
        InterfaceC0129k.g.getClass();
        C0127i r8 = C0128j.f1283b;
        r25.W();
        if (r25.f6495O == false) goto L19;
        r25.l(r8);
    L20:
        C0464d.T(C0128j.f1287f, r25, r42);
        C0464d.T(C0128j.f1286e, r25, r6);
        C0126h r43 = C0128j.g;
        if (r25.f6495O == false) goto L23;
    L24:
        f5.f.w(r53, r25, r53, r43);
    L25:
        C0464d.T(C0128j.f1285d, r25, r27);
        InterfaceC1006q r14 = androidx.compose.foundation.layout.c.i(r13, 8);
        if (r24 == false) goto L28;
        long r44 = f7773c;
    L29:
        AbstractC0019m.a(androidx.compose.foundation.a.b(r14, r44, r7), r25, 0);
        if (r24 == false) goto L32;
        String r15 = "Sharing on";
    L33:
        P.r1.b(r15, null, X0.f8100b, K2.h.B(11), null, 0, null, K2.h.B(16), 0, false, 0, 0, null, r25, 3456, 6, 130034);
        r25.p(true);
    L34:
        C0481l0 r16 = r25.s();
        if (r16 == null) goto L38;
        r16.f6460d = new C0648x2(r26, r24);
        return;
    L38:
        return;
    L32:
        r15 = "Sharing off";
        goto L33
    L28:
        r44 = X0.f8101c;
        goto L29
    L23:
        if (kotlin.jvm.internal.l.c(r25.I(), Integer.valueOf(r53)) == true) goto L25;
    L19:
        r25.f0();
        goto L20
    L13:
        if (r25.z() == false) goto L16;
        r25.N();
        goto L34
    L5:
        if (r25.g(r24) == false) goto L7;
        int r17 = 4;
    L8:
        r12 = r26 | r17;
        goto L11
    L7:
        r17 = 2;
        goto L8
    }

    public static final void j(final String r39, final String r40, C1628f r41, String r42, boolean r43, boolean r44, B5.a r45, C0488p r46, final int r47, final int r48) {
        kotlin.jvm.internal.l.g(r39, "title");
        kotlin.jvm.internal.l.g(r40, "detail");
        r46.U(-303324847);
        if ((r47 & 6) == 0) goto L5;
        int r7 = r47;
    L11:
        if ((r47 & 48) == 0) goto L13;
    L17:
        int r52 = r48 & 4;
        if (r52 == 0) goto L20;
        int r72 = r7 | 384;
        C1628f r8 = r41;
    L25:
        int r9 = r48 & 8;
        if (r9 == 0) goto L28;
        int r73 = r72 | 3072;
        String r10 = r42;
    L33:
        int r11 = r48 & 16;
        if (r11 == 0) goto L38;
        r73 = r73 | 24576;
    L36:
        boolean r12 = r43;
    L44:
        int r13 = r48 & 32;
        if (r13 == 0) goto L49;
        r73 = r73 | 196608;
    L47:
        boolean r14 = r44;
    L55:
        int r16 = r48 & 64;
        if (r16 == 0) goto L59;
        int r74 = r73 | 1572864;
        B5.a r49 = r45;
    L58:
        int r28 = r74;
        if ((r28 & 599187) != 599186) goto L71;
        if (r46.z() == false) goto L71;
        r46.N();
        final B5.a r75 = r49;
        final String r410 = r10;
        final boolean r53 = r12;
        final boolean r6 = r14;
        final C1628f r32 = r8;
    L162:
        C0481l0 r102 = r46.s();
        if (r102 == null) goto L166;
        r102.f6460d = new A2(r39, r40, r32, r410, r53, r6, r75, r47, r48);
        return;
    L166:
        return;
    L71:
        if (r52 == 0) goto L73;
        C1628f r29 = null;
    L74:
        if (r9 == 0) goto L76;
        String r30 = null;
    L78:
        if (r11 == 0) goto L80;
        boolean r31 = false;
    L81:
        if (r13 == 0) goto L83;
        boolean r322 = false;
    L84:
        if (r16 == 0) goto L86;
        B5.a r33 = null;
    L87:
        C1003n r15 = C1003n.f11167a;
        InterfaceC1006q r411 = androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.f8990a, 66, Float.NaN);
        F.d r76 = X0.g;
        InterfaceC1006q r412 = AbstractC0984a.n(r411, r76);
        long r132 = f7772b;
        if (r31 == false) goto L90;
        long r82 = r132;
    L91:
        InterfaceC1006q r413 = AbstractC1812s.b(androidx.compose.foundation.a.b(r412, r82, l0.M.f12997a), 1, f7774d, r76);
        if (r33 != null) goto L94;
        InterfaceC1006q r77 = r15;
    L95:
        InterfaceC1006q r414 = androidx.compose.foundation.layout.b.h(r413.e(r77), 13);
        A.n0 r78 = A.l0.b(AbstractC0014h.g(12), C0991b.f11150p, r46, 54);
        int r83 = r46.f6496P;
        InterfaceC0473h0 r92 = r46.m();
        InterfaceC1006q r415 = AbstractC0990a.d(r46, r414);
        InterfaceC0129k.g.getClass();
        C0127i r103 = C0128j.f1283b;
        r46.W();
        if (r46.f6495O == false) goto L98;
        r46.l(r103);
    L99:
        C0126h r112 = C0128j.f1287f;
        C0464d.T(r112, r46, r78);
        C0126h r79 = C0128j.f1286e;
        C0464d.T(r79, r46, r92);
        C0126h r93 = C0128j.g;
        if (r46.f6495O == false) goto L102;
    L103:
        f5.f.w(r83, r46, r83, r93);
    L104:
        C0126h r152 = C0128j.f1285d;
        C0464d.T(r152, r46, r415);
        r46.T(-116138137);
        if (r29 != null) goto L109;
        if (r30 != null) goto L109;
        C0126h r416 = r79;
        C0126h r34 = r93;
        C0127i r17 = r103;
        C0126h r35 = r112;
        C0126h r37 = r152;
        int r36 = 12;
    L137:
        r46.p(false);
        InterfaceC1006q r710 = AbstractC0028w.x(1.0f);
        C0027v r84 = AbstractC0025t.a(AbstractC0014h.g(3), C0991b.f11152r, r46, 6);
        int r94 = r46.f6496P;
        InterfaceC0473h0 r104 = r46.m();
        InterfaceC1006q r711 = AbstractC0990a.d(r46, r710);
        r46.W();
        if (r46.f6495O == false) goto L141;
        r46.l(r17);
    L142:
        C0464d.T(r35, r46, r84);
        C0464d.T(r416, r46, r104);
        if (r46.f6495O == true) goto L148;
        if (kotlin.jvm.internal.l.c(r46.I(), Integer.valueOf(r94)) == false) goto L148;
    L149:
        C0464d.T(r37, r46, r711);
        P.r1.b(r39, null, X0.f8100b, K2.h.B(16), R0.k.f6247e, 0, null, 0, 0, false, 0, 0, null, r46, (r28 & 14) | 200064, 0, 131026);
        if (r322 == false) goto L153;
        long r02 = f7773c;
    L154:
        P.r1.b(r40, null, r02, K2.h.B(r36), null, 0, null, K2.h.B(17), 0, false, 0, 0, null, r46, ((r28 >> 3) & 14) | 3072, 6, 130034);
        r46.p(true);
        r46.T(-116115786);
        if (r33 == null) goto L161;
        C1628f r03 = v0.c.f16123a;
        if (r03 != null) goto L160;
        C1627e r04 = new C1627e("Outlined.ChevronRight", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r18 = AbstractC1619G.f15121a;
        l0.U r19 = new l0.U(C1292u.f13066b);
        ArrayList r22 = new ArrayList(32);
        r22.add(new C1636n(10.0f, 6.0f));
        r22.add(new C1635m(8.59f, 7.41f));
        r22.add(new C1635m(13.17f, 12.0f));
        r22.add(new r0.u(-4.58f, 4.59f));
        r22.add(new C1635m(10.0f, 18.0f));
        r22.add(new r0.u(6.0f, -6.0f));
        r22.add(new r0.u(-6.0f, -6.0f));
        r22.add(C1632j.f15217c);
        C1627e.a(r04, r22, r19);
        r03 = r04.b();
        v0.c.f16123a = r03;
    L160:
        P.Z.a(r03, null, null, X0.f8099a, r46, 3120, 4);
    L161:
        r46.p(false);
        r46.p(true);
        r32 = r29;
        r410 = r30;
        r53 = r31;
        r6 = r322;
        r75 = r33;
        goto L162
    L153:
        r02 = X0.f8101c;
    L148:
        f5.f.w(r94, r46, r94, r34);
        goto L149
    L141:
        r46.f0();
    L109:
        InterfaceC1006q r417 = androidx.compose.foundation.layout.c.i(r15, 46);
        if (r30 != null) goto L112;
        F.d r85 = F.e.a(15);
    L113:
        InterfaceC1006q r418 = androidx.compose.foundation.a.b(r417, r132, r85);
        B0.F r86 = AbstractC0019m.e(C0991b.f11144e, false);
        int r122 = r46.f6496P;
        InterfaceC0473h0 r133 = r46.m();
        InterfaceC1006q r419 = AbstractC0990a.d(r46, r418);
        r46.W();
        if (r46.f6495O == false) goto L116;
        r46.l(r103);
    L117:
        C0464d.T(r112, r46, r86);
        C0464d.T(r79, r46, r133);
        if (r46.f6495O == false) goto L120;
    L121:
        f5.f.w(r122, r46, r122, r93);
    L122:
        C0464d.T(r152, r46, r419);
        if (r29 == null) goto L131;
        r46.T(-1429110920);
        if (r31 == false) goto L128;
        int r420 = 34;
    L129:
        r416 = r79;
        r34 = r93;
        r17 = r103;
        r35 = r112;
        r36 = 12;
        P.Z.a(r29, null, androidx.compose.foundation.layout.c.i(r15, r420), X0.f8099a, r46, ((r28 >> 6) & 14) | 3120, 0);
        r46.p(false);
        r37 = r152;
    L136:
        r46.p(true);
        goto L137
    L128:
        r420 = 27;
        goto L129
    L131:
        r416 = r79;
        r34 = r93;
        r17 = r103;
        r35 = r112;
        r36 = 12;
        r46.T(-1429107983);
        if (r30 != null) goto L134;
        String r712 = "";
    L135:
        r37 = r152;
        P.r1.b(r712, null, X0.f8099a, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r46, 196992, 0, 131034);
        r46.p(false);
        goto L136
    L134:
        r712 = r30;
        goto L135
    L120:
        if (kotlin.jvm.internal.l.c(r46.I(), Integer.valueOf(r122)) == true) goto L122;
    L116:
        r46.f0();
        goto L117
    L112:
        r85 = F.e.f2236a;
        goto L113
    L102:
        if (kotlin.jvm.internal.l.c(r46.I(), Integer.valueOf(r83)) == true) goto L104;
    L98:
        r46.f0();
        goto L99
    L94:
        r77 = androidx.compose.foundation.a.d(r15, false, null, null, r33, 7);
        goto L95
    L90:
        r82 = C1292u.f13067c;
        goto L91
    L86:
        r33 = r49;
        goto L87
    L83:
        r322 = r14;
        goto L84
    L80:
        r31 = r12;
        goto L81
    L76:
        r30 = r10;
        goto L78
    L73:
        r29 = r8;
        goto L74
    L59:
        r49 = r45;
        if (r46.h(r49) == false) goto L62;
        int r172 = 1048576;
    L63:
        r74 = r73 | r172;
        goto L58
    L62:
        r172 = 524288;
        goto L63
    L49:
        if ((196608 & r47) != 0) goto L47;
        r14 = r44;
        if (r46.g(r14) == false) goto L53;
        int r162 = 131072;
    L54:
        r73 = r73 | r162;
        goto L55
    L53:
        r162 = 65536;
        goto L54
    L38:
        if ((r47 & 24576) != 0) goto L36;
        r12 = r43;
        if (r46.g(r12) == false) goto L42;
        int r134 = 16384;
    L43:
        r73 = r73 | r134;
        goto L44
    L42:
        r134 = 8192;
        goto L43
    L28:
        r10 = r42;
        if (r46.f(r10) == false) goto L31;
        int r113 = 2048;
    L32:
        r73 = r72 | r113;
        goto L33
    L31:
        r113 = 1024;
        goto L32
    L20:
        r8 = r41;
        if (r46.f(r8) == false) goto L23;
        int r95 = 256;
    L24:
        r72 = r7 | r95;
        goto L25
    L23:
        r95 = 128;
        goto L24
    L13:
        if (r46.f(r40) == false) goto L15;
        int r87 = 32;
    L16:
        r7 = r7 | r87;
        goto L17
    L15:
        r87 = 16;
        goto L16
    L5:
        if (r46.f(r39) == false) goto L7;
        int r713 = 4;
    L8:
        r7 = r713 | r47;
        goto L11
    L7:
        r713 = 2;
        goto L8
    }
}
