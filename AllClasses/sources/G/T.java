package G;

import A.AbstractC0019m;
import A.AbstractC0028w;
import A.C0016j;
import B0.InterfaceC0066p;
import B3.C0098x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import E0.C0173b0;
import E0.InterfaceC0183e1;
import E0.InterfaceC0186f1;
import E0.InterfaceC0222x0;
import E0.p1;
import E0.q1;
import I.C0259f;
import K.C0280v;
import K.InterfaceC0271l;
import M0.C0324c;
import M0.C0327f;
import S.C0464d;
import S.C0467e0;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.C0500w;
import S.InterfaceC0473h0;
import S0.C0513j;
import a.AbstractC0552a;
import android.text.Spanned;
import android.view.KeyEvent;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import c0.AbstractC0782g;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import j0.InterfaceC1218g;
import java.text.BreakIterator;
import java.util.concurrent.atomic.AtomicReference;
import k0.C1243c;
import k0.C1244d;
import o5.C1514n;
import p5.C1553s;
import t0.InterfaceC1707a;
import v.AbstractC1817x;
import x.EnumC1865P;
import x0.C1912a;
import x0.C1918g;

/* loaded from: classes.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    public static final P f2374a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final C1912a f2375b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final A0 f2376c = null;

    static {
        f2374a = new P(1);
        f2375b = new C1912a(1008);
        f2376c = new A0(0, 0);
    }

    public static final void a(String r23, InterfaceC1006q r24, M0.J r25, int r26, boolean r27, int r28, int r29, C0488p r30, int r31, int r32) {
        r30.U(-1186827822);
        if ((r31 & 6) == 0) goto L5;
        int r02 = r31;
    L11:
        if ((r31 & 48) != 0) goto L18;
        if (r30.f(r24) == false) goto L15;
        int r12 = 32;
    L16:
        r02 = r02 | r12;
        goto L18
    L15:
        r12 = 16;
    L18:
        if ((r31 & 384) != 0) goto L25;
        if (r30.f(r25) == false) goto L22;
        int r13 = 256;
    L23:
        r02 = r02 | r13;
        goto L25
    L22:
        r13 = 128;
    L25:
        if ((r32 & 8) == 0) goto L28;
        r02 = r02 | 3072;
    L34:
        int r14 = r32 & 16;
        if (r14 == 0) goto L39;
        r02 = r02 | 24576;
    L37:
        int r22 = r26;
    L45:
        int r33 = r32 & 32;
        if (r33 == 0) goto L50;
        r02 = r02 | 196608;
    L48:
        boolean r42 = r27;
    L57:
        if ((1572864 & r31) == 0) goto L59;
    L63:
        int r52 = r32 & 128;
        if (r52 == 0) goto L68;
        r02 = r02 | 12582912;
    L66:
        int r132 = r29;
    L75:
        if (((r02 | 100663296) & 38347923) != 38347922) goto L81;
        if (r30.z() == false) goto L81;
        r30.N();
        boolean r53 = r42;
        int r7 = r132;
        int r43 = r22;
    L104:
        C0481l0 r133 = r30.s();
        if (r133 == null) goto L110;
        r133.f6460d = new C0239k(r23, r24, r25, r43, r53, r28, r7, r31, r32);
        return;
    L110:
        return;
    L81:
        if (r14 == 0) goto L83;
        int r21 = 1;
    L84:
        if (r33 == 0) goto L86;
        boolean r222 = true;
    L87:
        if (r52 == 0) goto L89;
        int r54 = 1;
    L90:
        s(r54, r28);
        if (r30.k(K.I.f3183a) != null) goto L109;
        r30.T(-1588686502);
        r30.p(false);
        r30.T(-1587866335);
        int r17 = r54;
        InterfaceC1006q r03 = androidx.compose.ui.graphics.a.b(r24, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071).e(new TextStringSimpleElement(r23, r25, (R0.d) r30.k(E0.A0.f1708i), r21, r222, r28, r17));
        r30.p(false);
        K r15 = K.f2355a;
        int r210 = r30.f6496P;
        InterfaceC1006q r04 = AbstractC0990a.d(r30, r03);
        InterfaceC0473h0 r34 = r30.m();
        InterfaceC0129k.g.getClass();
        C0127i r44 = C0128j.f1283b;
        r30.W();
        if (r30.f6495O == false) goto L95;
        r30.l(r44);
    L96:
        C0464d.T(C0128j.f1287f, r30, r15);
        C0464d.T(C0128j.f1286e, r30, r34);
        C0464d.T(C0128j.f1285d, r30, r04);
        C0126h r05 = C0128j.g;
        if (r30.f6495O == false) goto L99;
    L102:
        f5.f.w(r210, r30, r210, r05);
    L103:
        r30.p(true);
        r7 = r17;
        r43 = r21;
        r53 = r222;
        goto L104
    L99:
        if (kotlin.jvm.internal.l.c(r30.I(), Integer.valueOf(r210)) == true) goto L103;
    L95:
        r30.f0();
        goto L96
    L109:
        throw new ClassCastException();
    L89:
        r54 = r132;
        goto L90
    L86:
        r222 = r42;
        goto L87
    L83:
        r21 = r22;
        goto L84
    L68:
        if ((12582912 & r31) != 0) goto L66;
        r132 = r29;
        if (r30.d(r132) == false) goto L72;
        int r142 = 8388608;
    L73:
        r02 = r02 | r142;
        goto L75
    L72:
        r142 = 4194304;
        goto L73
    L59:
        if (r30.d(r28) == false) goto L61;
        int r55 = 1048576;
    L62:
        r02 = r02 | r55;
        goto L63
    L61:
        r55 = 524288;
        goto L62
    L50:
        if ((196608 & r31) != 0) goto L48;
        r42 = r27;
        if (r30.g(r42) == false) goto L54;
        int r56 = 131072;
    L55:
        r02 = r02 | r56;
        goto L57
    L54:
        r56 = 65536;
        goto L55
    L39:
        if ((r31 & 24576) != 0) goto L37;
        r22 = r26;
        if (r30.d(r22) == false) goto L43;
        int r35 = 16384;
    L44:
        r02 = r02 | r35;
        goto L45
    L43:
        r35 = 8192;
        goto L44
    L28:
        if ((r31 & 3072) != 0) goto L34;
        if (r30.h(null) == false) goto L32;
        int r16 = 2048;
    L33:
        r02 = r02 | r16;
        goto L34
    L32:
        r16 = 1024;
        goto L33
    L5:
        if (r30.f(r23) == false) goto L7;
        int r06 = 4;
    L8:
        r02 = r06 | r31;
        goto L11
    L7:
        r06 = 2;
        goto L8
    }

    public static final void b(K.O r11, a0.a r12, C0488p r13, int r14) {
        r13.U(-1985516685);
        if ((r14 & 6) == 0) goto L5;
        int r02 = r14;
    L11:
        if ((r14 & 48) != 0) goto L18;
        if (r13.h(r12) == false) goto L15;
        int r15 = 32;
    L16:
        r02 = r02 | r15;
        goto L18
    L15:
        r15 = 16;
    L18:
        if ((r02 & 19) == 18) goto L20;
    L23:
        Object r16 = r13.I();
        S.Q r22 = C0480l.f6456a;
        if (r16 != r22) goto L26;
        r16 = new w.l();
        r13.c0(r16);
    L26:
        w.l r32 = (w.l) r16;
        Object r17 = r13.I();
        if (r17 != r22) goto L29;
        r17 = new B.J(r32, 16);
        r13.c0(r17);
    L29:
        AbstractC1817x.c(r32, (B5.a) r17, new A.x0(16, r11, r32), null, r11.h(), r12, r13, ((r02 << 12) & 458752) | 54);
    L30:
        C0481l0 r132 = r13.s();
        if (r132 == null) goto L34;
        r132.f6460d = new B0.V(r11, r14, 1, r12);
        return;
    L34:
        return;
    L20:
        if (r13.z() == false) goto L23;
        r13.N();
        goto L30
    L5:
        if (r13.h(r11) == false) goto L7;
        int r03 = 4;
    L8:
        r02 = r03 | r14;
        goto L11
    L7:
        r03 = 2;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v145, types: [e0.q] */
    /* JADX WARN: Type inference failed for: r0v157, types: [e0.q] */
    public static final void c(S0.B r80, B5.c r81, InterfaceC1006q r82, M0.J r83, C0098x r84, B5.c r85, z.j r86, l0.U r87, boolean r88, int r89, int r90, S0.m r91, U r92, boolean r93, a0.a r94, C0488p r95, int r96, int r97) {
        r95.U(-958708118);
        if ((r96 & 6) == 0) goto L5;
        int r16 = r96;
    L10:
        int r18 = 16;
        if ((r96 & 48) != 0) goto L18;
        if (r95.h(r81) == false) goto L15;
        int r17 = 32;
    L16:
        r16 = r16 | r17;
        goto L18
    L15:
        r17 = 16;
    L18:
        if ((r96 & 384) == 0) goto L20;
    L24:
        int r20 = 1024;
        if ((r96 & 3072) == 0) goto L27;
    L31:
        int r21 = 8192;
        if ((r96 & 24576) == 0) goto L34;
    L38:
        int r30 = 65536;
        if ((r96 & 196608) != 0) goto L46;
        if (r95.h(r85) == false) goto L43;
        int r32 = 131072;
    L44:
        r16 = r16 | r32;
        goto L46
    L43:
        r32 = 65536;
    L46:
        if ((r96 & 1572864) != 0) goto L53;
        if (r95.f(r86) == false) goto L50;
        int r322 = 1048576;
    L51:
        r16 = r16 | r322;
        goto L53
    L50:
        r322 = 524288;
    L53:
        if ((r96 & 12582912) != 0) goto L60;
        if (r95.f(r87) == false) goto L57;
        int r33 = 8388608;
    L58:
        r16 = r16 | r33;
        goto L60
    L57:
        r33 = 4194304;
    L60:
        if ((r96 & 100663296) != 0) goto L67;
        if (r95.g(r88) == false) goto L64;
        int r332 = 67108864;
    L65:
        r16 = r16 | r332;
        goto L67
    L64:
        r332 = 33554432;
    L67:
        if ((r96 & 805306368) == 0) goto L69;
    L73:
        int r24 = r16;
        if ((r97 & 6) == 0) goto L76;
        int r162 = r97;
    L82:
        if ((r97 & 48) != 0) goto L88;
        if (r95.f(r91) == false) goto L86;
        r18 = 32;
    L86:
        r162 = r162 | r18;
    L88:
        if ((r97 & 384) != 0) goto L95;
        if (r95.f(r92) == false) goto L92;
        int r172 = 256;
    L93:
        r162 = r162 | r172;
        goto L95
    L92:
        r172 = 128;
    L95:
        if ((r97 & 3072) != 0) goto L101;
        if (r95.g(r93) == false) goto L99;
        r20 = 2048;
    L99:
        r162 = r162 | r20;
    L101:
        if ((r97 & 24576) != 0) goto L107;
        if (r95.g(false) == false) goto L105;
        r21 = 16384;
    L105:
        r162 = r162 | r21;
    L107:
        if ((196608 & r97) != 0) goto L112;
        if (r95.h(r94) == false) goto L111;
        r30 = 131072;
    L111:
        r162 = r162 | r30;
    L112:
        int r6 = r162;
        if ((r24 & 306783379) == 306783378) goto L117;
    L122:
        r95.P();
        if ((r96 & 1) != 0) goto L125;
    L128:
        r95.q();
        Object r02 = r95.I();
        Object r12 = C0480l.f6456a;
        if (r02 != r12) goto L131;
        r02 = new j0.n();
        r95.c0(r02);
    L131:
        j0.n r03 = (j0.n) r02;
        Object r04 = r95.I();
        if (r04 != r12) goto L134;
        I.z r05 = I.A.f2839a;
        r04 = new C0259f();
        r95.c0(r04);
    L134:
        C0259f r06 = (C0259f) r04;
        Object r22 = r95.I();
        if (r22 != r12) goto L137;
        r22 = new S0.C(r06);
        r95.c0(r22);
    L137:
        S0.C r23 = (S0.C) r22;
        Y0.b r07 = (Y0.b) r95.k(E0.A0.f1706f);
        R0.d r08 = (R0.d) r95.k(E0.A0.f1708i);
        long r62 = ((K.W) r95.k(K.X.f3235a)).f3234b;
        InterfaceC1218g r09 = (InterfaceC1218g) r95.k(E0.A0.g);
        p1 r010 = (p1) r95.k(E0.A0.f1716r);
        InterfaceC0183e1 r011 = (InterfaceC0183e1) r95.k(E0.A0.f1712n);
        if (r89 != 1) goto L143;
        if (r88 == true) goto L143;
        long r39 = r62;
        if (r91.f6692a == false) goto L144;
        EnumC1865P r63 = EnumC1865P.f16472b;
    L145:
        Object[] r34 = {r63};
        I.v r173 = w0.f2661f;
        boolean r163 = r95.f(r63);
        Object r25 = r95.I();
        if (r163 == true) goto L148;
        if (r25 == r12) goto L148;
    L149:
        w0 r64 = (w0) T3.A.H(r34, r173, (B5.a) r25, r95, 0, 4);
        int r52 = r24 & 14;
        if (r52 != 4) goto L152;
        boolean r35 = true;
    L154:
        if ((r24 & 57344) != 16384) goto L156;
        boolean r26 = true;
    L157:
        boolean r27 = r26 | r35;
        Object r36 = r95.I();
        M0.I r53 = r80.f6627c;
        C0327f r65 = r80.f6625a;
        if (r27 == true) goto L162;
        if (r36 == r12) goto L162;
        M0.I r202 = r53;
        C0327f r212 = r65;
    L167:
        S0.J r10 = (S0.J) r36;
        C0327f r11 = r10.f6654a;
        C0481l0 r66 = r95.w();
        if (r66 == null) goto L434;
        r66.f6457a |= 1;
        boolean r28 = r95.f(r011);
        Object r54 = r95.I();
        if (r28 == true) goto L174;
        if (r54 == r12) goto L174;
        U r13 = r92;
        Object r662 = r12;
        C0488p r15 = r95;
        w0 r70 = r64;
        M0.I r8 = r202;
        j0.n r61 = r03;
        C0259f r622 = r06;
        int r69 = r6;
        InterfaceC1218g r632 = r09;
        p1 r642 = r010;
        S0.C r67 = r23;
        S0.J r182 = r10;
        C0327f r102 = r212;
    L175:
        W r7 = (W) r54;
        r7.f2397s = r81;
        r7.f2401w = r39;
        B.O r012 = r7.f2396r;
        r012.f319c = r13;
        InterfaceC1218g r68 = r632;
        r012.f320d = r68;
        r7.j = r102;
        e0 r013 = r7.f2381a;
        C1553s r14 = C1553s.f14914a;
        if (kotlin.jvm.internal.l.c(r013.f2459a, r11) == true) goto L178;
    L197:
        Y0.b r42 = r07;
        R0.d r37 = r08;
        boolean r55 = true;
    L198:
        Y0.b r213 = r42;
        boolean r122 = r55;
        InterfaceC1218g r112 = r68;
        r013 = new e0(r11, r83, r88, r42, r37, 0);
    L200:
        if (r7.f2381a == r013) goto L202;
        r7.f2394p = r122;
    L202:
        r7.f2381a = r013;
        S0.I r014 = r7.f2385e;
        I.v r19 = r7.f2384d;
        boolean r29 = kotlin.jvm.internal.l.c(r8, ((C0513j) r19.f2903c).c());
        boolean r38 = kotlin.jvm.internal.l.c(((S0.B) r19.f2902b).f6625a, r102);
        long r43 = r80.f6626b;
        if (r38 == true) goto L206;
        r19.f2903c = new C0513j(r102, r43);
        boolean r310 = false;
    L211:
        if (r8 != null) goto L213;
        C0513j r56 = (C0513j) r19.f2903c;
        r56.f6689d = -1;
        r56.f6690e = -1;
    L216:
        long r44 = 0;
        if (r122 == true) goto L222;
        if (r310 == true) goto L221;
        if (r29 == false) goto L222;
    L221:
        S0.B r210 = r80;
    L223:
        S0.B r311 = (S0.B) r19.f2902b;
        r19.f2902b = r210;
        if (r014 == null) goto L226;
        r014.a(r311, r210);
    L226:
        Object r015 = r95.I();
        Object r123 = r662;
        if (r015 != r123) goto L229;
        r015 = new z0();
        r15.c0(r015);
    L229:
        z0 r810 = (z0) r015;
        long r016 = System.currentTimeMillis();
        if (r810.f2694e == true) goto L236;
        Long r211 = r810.f2693d;
        if (r211 == null) goto L235;
        r44 = r211.longValue();
    L235:
        if (r016 > (r44 + 5000)) goto L236;
    L237:
        Object r017 = r95.I();
        if (r017 != r123) goto L240;
        r017 = new K.O(r810);
        r15.c0(r017);
    L240:
        K.O r57 = (K.O) r017;
        S0.J r45 = r182;
        S0.v r312 = r45.f6655b;
        r57.f3202b = r312;
        r57.f3203c = r7.f2398t;
        r57.f3204d = r7;
        r57.f3205e.setValue(r80);
        r57.f3206f = (InterfaceC0222x0) r15.k(E0.A0.f1704d);
        r57.g = (InterfaceC0186f1) r15.k(E0.A0.f1713o);
        r57.f3207h = (InterfaceC1707a) r15.k(E0.A0.j);
        j0.n r214 = r61;
        r57.f3208i = r214;
        r57.j.setValue(true);
        r57.f3209k.setValue(Boolean.valueOf(r93));
        Object r018 = r95.I();
        if (r018 != r123) goto L243;
        C0500w r110 = new C0500w(C0464d.A(r95));
        r15.c0(r110);
        r018 = r110;
    L243:
        Q5.c r111 = ((C0500w) r018).f6594a;
        Object r019 = r95.I();
        if (r019 != r123) goto L246;
        r019 = new D.c();
        r15.c0(r019);
    L246:
        D.c r020 = (D.c) r019;
        C1003n r103 = C1003n.f11167a;
        boolean r192 = r15.h(r7);
        int r132 = r69;
        int r142 = r132 & 7168;
        if (r142 != 2048) goto L249;
        boolean r215 = true;
    L250:
        boolean r216 = r192 | r215;
        InterfaceC1218g r633 = r112;
        int r113 = r132 & 57344;
        if (r113 != 16384) goto L253;
        boolean r46 = true;
    L254:
        boolean r217 = r216 | r46;
        S0.C r47 = r67;
        boolean r218 = r217 | r15.h(r47);
        if (r52 != 4) goto L257;
        boolean r222 = true;
    L258:
        boolean r219 = r218 | r222;
        int r143 = (r132 & 112) ^ 48;
        if (r143 <= 32) goto L264;
        S0.m r104 = r91;
        if (r15.f(r104) == false) goto L265;
        z0 r232 = r810;
    L267:
        boolean r610 = true;
    L269:
        boolean r220 = ((((r219 | r610) | r15.h(r312)) | r15.h(r111)) | r15.h(r020)) | r15.h(r57);
        Object r611 = r95.I();
        if (r220 == true) goto L274;
        if (r611 == r123) goto L274;
        D.c r242 = r020;
        S0.v r272 = r312;
        K.O r282 = r57;
        int r302 = r113;
        Object r663 = r123;
        int r692 = r132;
        j0.n r262 = r214;
        W r124 = r7;
        S0.m r114 = r104;
        S0.C r105 = r47;
    L275:
        InterfaceC1006q r72 = androidx.compose.foundation.d.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(r262), (B5.c) r611), r93, r86);
        S.X r612 = C0464d.P(Boolean.valueOf(r93), r15);
        C1514n r58 = C1514n.f14137a;
        K.O r48 = r282;
        boolean r021 = ((r15.f(r612) | r15.h(r124)) | r15.h(r105)) | r15.h(r48);
        if (r143 <= 32) goto L280;
        if (r15.f(r114) == false) goto L280;
    L281:
        boolean r115 = true;
    L283:
        boolean r022 = r021 | r115;
        Object r116 = r95.I();
        Object r313 = r663;
        if (r022 == true) goto L288;
        if (r116 == r313) goto L288;
        Object r71 = r313;
        K.O r283 = r48;
        S.X r31 = r612;
        InterfaceC1006q r252 = r72;
        S0.C r672 = r105;
        C1514n r106 = r58;
    L289:
        C0464d.f((B5.e) r116, r15, r106);
        boolean r023 = r15.h(r124);
        Object r117 = r95.I();
        Object r107 = r71;
        if (r023 == true) goto L292;
        if (r117 == r107) goto L292;
    L293:
        K.y r221 = new K.y((B5.c) r117, null);
        C1918g r118 = x0.v.f16778a;
        InterfaceC1006q r613 = new SuspendPointerInputElement(8675309, null, r221, 6);
        boolean r024 = r15.h(r124);
        int r73 = r302;
        if (r73 != 16384) goto L296;
        boolean r119 = true;
    L297:
        boolean r025 = r024 | r119;
        if (r142 != 2048) goto L300;
        boolean r120 = true;
    L301:
        S0.v r49 = r272;
        K.O r314 = r283;
        boolean r026 = ((r025 | r120) | r15.h(r49)) | r15.h(r314);
        Object r121 = r95.I();
        if (r026 == true) goto L306;
        if (r121 == r107) goto L306;
        K.O r284 = r314;
        S0.v r273 = r49;
        int r174 = r143;
        int r144 = r142;
    L307:
        B5.c r125 = (B5.c) r121;
        if (r93 == false) goto L310;
        r613 = AbstractC0990a.b(r613, new C.r(1, r125, r86));
    L310:
        K.O r1110 = r284;
        L3.c r126 = r1110.f3219u;
        K.M r223 = r1110.f3218t;
        InterfaceC1006q r614 = r613.e(new SuspendPointerInputElement(r126, r223, new C0280v(r126, r223, null), 4)).e(new PointerHoverIconModifierElement());
        boolean r027 = r15.h(r124);
        if (r52 != 4) goto L313;
        boolean r127 = true;
    L314:
        S0.v r59 = r273;
        boolean r028 = (r027 | r127) | r15.h(r59);
        Object r128 = r95.I();
        if (r028 == true) goto L319;
        if (r128 == r107) goto L319;
        S0.C r315 = r672;
    L320:
        InterfaceC1006q r193 = androidx.compose.ui.draw.a.a(r103, (B5.c) r128);
        boolean r029 = r15.h(r124);
        if (r144 != 2048) goto L323;
        boolean r129 = true;
    L324:
        boolean r030 = ((r029 | r129) | r15.f(r642)) | r15.h(r1110);
        if (r52 != 4) goto L327;
        boolean r130 = true;
    L328:
        boolean r031 = (r030 | r130) | r15.h(r59);
        Object r131 = r95.I();
        if (r031 == true) goto L333;
        if (r131 == r107) goto L333;
        C1003n r9 = r103;
        S0.C r722 = r315;
        S0.v r274 = r59;
        InterfaceC1006q r732 = r614;
        p1 r203 = r642;
    L334:
        InterfaceC1006q r133 = androidx.compose.ui.layout.a.d(r9, (B5.c) r131);
        boolean r032 = r15.h(r45);
        if (r52 != 4) goto L337;
        boolean r134 = true;
    L338:
        boolean r033 = r032 | r134;
        if (r144 != 2048) goto L341;
        boolean r135 = true;
    L342:
        boolean r034 = (r033 | r135) | r15.g(false);
        if (r73 != 16384) goto L345;
        boolean r136 = true;
    L346:
        S0.v r74 = r274;
        boolean r035 = (((r034 | r136) | r15.h(r124)) | r15.h(r74)) | r15.h(r1110);
        int r615 = r174;
        if (r615 <= 32) goto L351;
        if (r15.f(r91) == false) goto L351;
    L352:
        boolean r137 = true;
    L354:
        boolean r036 = r035 | r137;
        Object r138 = r95.I();
        if (r036 == true) goto L359;
        if (r138 == r107) goto L359;
        int r224 = r615;
        S0.v r175 = r74;
        InterfaceC1006q r164 = r133;
        InterfaceC1006q r742 = r252;
        int r139 = r52;
    L360:
        InterfaceC1006q r145 = K0.k.a(r9, true, (B5.c) r138);
        if (r93 == true) goto L363;
    L370:
        boolean r037 = false;
    L371:
        float r140 = j0.f2515a;
        if (r037 == false) goto L374;
        C1003n r253 = AbstractC0990a.b(r9, new i0(r87, r124, r80, r175, 0));
    L375:
        boolean r038 = r15.h(r1110);
        Object r141 = r95.I();
        if (r038 == true) goto L378;
        if (r141 == r107) goto L378;
    L379:
        C0464d.c(r1110, (B5.c) r141, r15);
        S0.C r225 = r722;
        boolean r039 = r15.h(r124) | r15.h(r225);
        if (r139 != 4) goto L382;
        boolean r146 = true;
    L383:
        boolean r040 = r039 | r146;
        int r316 = r224;
        if (r316 <= 32) goto L388;
        if (r15.f(r91) == false) goto L388;
    L389:
        boolean r147 = true;
    L391:
        boolean r041 = r040 | r147;
        Object r148 = r95.I();
        if (r041 == true) goto L394;
        if (r148 == r107) goto L394;
    L395:
        C0464d.c(r91, (B5.c) r148, r15);
        if (r89 != 1) goto L398;
        boolean r510 = true;
    L399:
        boolean r183 = true;
        C1003n r1111 = r9;
        InterfaceC1006q r616 = AbstractC0990a.b(r1111, new n0(r124, r1110, r80, true, r510, r175, r232, r124.f2398t, r91.f6696e));
        boolean r75 = ((Boolean) r31.getValue()).booleanValue();
        boolean r042 = r15.h(r124);
        if (r316 <= 32) goto L404;
        if (r15.f(r91) == false) goto L404;
    L405:
        boolean r149 = true;
    L407:
        C0259f r811 = r622;
        boolean r043 = (r042 | r149) | r15.h(r811);
        Object r150 = r95.I();
        if (r043 == true) goto L410;
        if (r150 == r107) goto L410;
    L411:
        InterfaceC1006q r044 = androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.foundation.text.input.internal.a.a(r82, r811, r124, r1110).e(androidx.compose.foundation.text.handwriting.a.a((B5.a) r150, r75)).e(r742), new A.x0(12, r633, r124)), new A.x0(11, r124, r1110)).e(r616);
        w0 r617 = r70;
        InterfaceC1006q r76 = androidx.compose.ui.layout.a.d(AbstractC0990a.b(r044, new u0(r617, r93, r86)).e(r732).e(r145), new C0248u(r124, 0));
        if (r93 == true) goto L414;
    L420:
        r183 = false;
    L421:
        if (r183 == true) goto L423;
        C1003n r204 = r1111;
    L428:
        d(r76, r1110, a0.f.b(-374338080, new C0247t(r94, r124, r83, r90, r89, r617, r80, r84, r253, r193, r164, r204, r242, r1110, r183, r85, r175, r213), r95), r95, 384);
    L429:
        C0481l0 r152 = r95.s();
        if (r152 == null) goto L435;
        r152.f6460d = new C0237i(r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r96, r97);
        return;
    L435:
        return;
    L423:
        if (v.e0.a() == true) goto L425;
        C1003n r045 = r1111;
    L426:
        r204 = r045;
        goto L428
    L425:
        r045 = AbstractC0990a.b(r1111, new A.A0(r1110, 3));
        goto L426
    L414:
        if (r124.b() == false) goto L420;
        if (((Boolean) r124.f2395q.getValue()).booleanValue() == false) goto L420;
        if (((q1) r203).a() == false) goto L420;
    L410:
        C r98 = new C(r124, r262, r91, r811, 0);
        r15.c0(r98);
        r150 = r98;
    L404:
        if ((r692 & 48) == 32) goto L405;
        r149 = false;
        goto L407
    L398:
        r510 = false;
    L394:
        B.r r618 = new B.r(r124, r225, r80, r91, 1);
        r15.c0(r618);
        r148 = r618;
    L388:
        if ((r692 & 48) == 32) goto L389;
        r147 = false;
        goto L391
    L382:
        r146 = false;
    L378:
        r141 = new C0243o(r1110, 0);
        r15.c0(r141);
        goto L379
    L374:
        r253 = r9;
        goto L375
    L363:
        if (((q1) r203).a() == false) goto L370;
        if (M0.I.b(((M0.I) r124.f2402x.getValue()).f3714a) == false) goto L370;
        if (M0.I.b(((M0.I) r124.f2403y.getValue()).f3714a) == false) goto L370;
        r037 = true;
    L359:
        r164 = r133;
        r175 = r74;
        r742 = r252;
        r224 = r615;
        r139 = r52;
        B r410 = new B(r45, r80, r93, r91, r124, r74, r1110, r262);
        r15.c0(r410);
        r138 = r410;
    L351:
        if ((r692 & 48) == 32) goto L352;
        r137 = false;
        goto L354
    L345:
        r136 = false;
        goto L346
    L341:
        r135 = false;
        goto L342
    L337:
        r134 = false;
    L333:
        r203 = r642;
        r9 = r103;
        r722 = r315;
        r274 = r59;
        r732 = r614;
        C0251x r151 = new C0251x(r124, r93, r203, r1110, r80, r274);
        r15.c0(r151);
        r131 = r151;
        goto L334
    L327:
        r130 = false;
        goto L328
    L323:
        r129 = false;
    L319:
        r315 = r672;
        r128 = new A.e0(r124, r80, r59, 4);
        r15.c0(r128);
        goto L320
    L313:
        r127 = false;
    L306:
        r284 = r314;
        r273 = r49;
        r174 = r143;
        r144 = r142;
        C0252y r226 = new C0252y(r124, r262, r93, r284, r273);
        r15.c0(r226);
        r121 = r226;
        goto L307
    L300:
        r120 = false;
        goto L301
    L296:
        r119 = false;
    L292:
        r117 = new C0248u(r124, 1);
        r15.c0(r117);
    L288:
        r252 = r72;
        r71 = r313;
        S0.C r317 = r105;
        r283 = r48;
        r672 = r105;
        r106 = r58;
        r31 = r612;
        C0242n r227 = new C0242n(r124, r612, r317, r48, r91, null);
        r15.c0(r227);
        r116 = r227;
    L280:
        if ((r692 & 48) == 32) goto L281;
        r115 = false;
    L274:
        r242 = r020;
        r262 = r214;
        r272 = r312;
        r282 = r57;
        r105 = r47;
        r302 = r113;
        r663 = r123;
        r114 = r91;
        r124 = r7;
        r692 = r132;
        C0250w r812 = new C0250w(r7, r93, r47, r80, r91, r272, r282, r111, r242);
        r15.c0(r812);
        r611 = r812;
    L265:
        r232 = r810;
        if ((r132 & 48) == 32) goto L267;
        r610 = false;
        goto L269
    L264:
        r104 = r91;
        goto L265
    L257:
        r222 = false;
        goto L258
    L253:
        r46 = false;
        goto L254
    L249:
        r215 = false;
    L236:
        r810.f2693d = Long.valueOf(r016);
        r810.a(r80);
    L222:
        C0513j r228 = (C0513j) r19.f2903c;
        r228.f6689d = -1;
        r228.f6690e = -1;
        r210 = S0.B.a(r80, null, 0, 3);
        goto L223
    L213:
        long r411 = r8.f3714a;
        if (M0.I.b(r411) == true) goto L216;
        ((C0513j) r19.f2903c).e(M0.I.e(r411), M0.I.d(r411));
        goto L216
    L206:
        if (M0.I.a(((S0.B) r19.f2902b).f6626b, r43) == true) goto L209;
        ((C0513j) r19.f2903c).f(M0.I.e(r43), M0.I.d(r43));
        r310 = true;
    L208:
        r122 = false;
        goto L211
    L209:
        r310 = false;
        goto L208
    L178:
        if (kotlin.jvm.internal.l.c(r013.f2460b, r83) == false) goto L197;
        if (r013.f2463e != r88) goto L197;
        r55 = true;
        if (T3.A.u(r013.f2464f, 1) == true) goto L184;
    L196:
        r42 = r07;
    L195:
        r37 = r08;
        goto L198
    L184:
        if (r013.f2461c != Integer.MAX_VALUE) goto L196;
        if (r013.f2462d != 1) goto L196;
        r42 = r07;
        if (kotlin.jvm.internal.l.c(r013.g, r42) == false) goto L195;
        if (kotlin.jvm.internal.l.c(r013.f2466i, r14) == false) goto L195;
        r37 = r08;
        if (r013.f2465h != r37) goto L198;
        r213 = r42;
        r122 = true;
        r112 = r68;
    L174:
        r61 = r03;
        r622 = r06;
        r632 = r09;
        r642 = r010;
        r662 = r12;
        r67 = r23;
        r8 = r202;
        r70 = r64;
        r69 = r6;
        r13 = r92;
        r182 = r10;
        r102 = r212;
        W r511 = new W(new e0(r11, r83, r88, r07, r08, 0), r66, r011);
        r15 = r95;
        r15.c0(r511);
        r54 = r511;
        goto L175
    L434:
        throw new IllegalStateException("no recompose scope found");
    L162:
        S0.J r229 = l(r84, r65);
        if (r53 == null) goto L165;
        S0.v r318 = r229.f6655b;
        int r194 = M0.I.f3713c;
        long r108 = r53.f3714a;
        r202 = r53;
        r212 = r65;
        int r512 = r318.b((int) (r108 >> 32));
        int r619 = r318.b((int) (r108 & 4294967295L));
        int r109 = Math.min(r512, r619);
        int r513 = Math.max(r512, r619);
        C0324c r620 = new C0324c(r229.f6654a);
        r620.a(new M0.B(0, 0, null, null, null, null, null, 0, null, null, null, 0, X0.j.f7274c, null, 61439), r109, r513);
        r36 = new S0.J(r620.c(), r318);
    L166:
        r95.c0(r36);
        goto L167
    L165:
        r202 = r53;
        r212 = r65;
        r36 = r229;
        goto L166
    L156:
        r26 = false;
        goto L157
    L152:
        r35 = false;
    L148:
        r25 = new B.J(r63, 18);
        r95.c0(r25);
    L144:
        r63 = EnumC1865P.f16471a;
    L143:
        r39 = r62;
        goto L144
    L125:
        if (r95.x() == true) goto L128;
        r95.N();
        goto L128
    L117:
        if ((74899 & r6) != 74898) goto L122;
        if (r95.z() == false) goto L122;
        r95.N();
        goto L429
    L76:
        if (r95.d(r90) == false) goto L78;
        int r176 = 4;
    L79:
        r162 = r97 | r176;
        goto L82
    L78:
        r176 = 2;
        goto L79
    L69:
        if (r95.d(r89) == false) goto L71;
        int r333 = 536870912;
    L72:
        r16 = r16 | r333;
        goto L73
    L71:
        r333 = 268435456;
        goto L72
    L34:
        if (r95.f(r84) == false) goto L36;
        int r046 = 16384;
    L37:
        r16 = r16 | r046;
        goto L38
    L36:
        r046 = 8192;
        goto L37
    L27:
        if (r95.f(r83) == false) goto L29;
        int r047 = 2048;
    L30:
        r16 = r16 | r047;
        goto L31
    L29:
        r047 = 1024;
        goto L30
    L20:
        if (r95.f(r82) == false) goto L22;
        int r048 = 256;
    L23:
        r16 = r16 | r048;
        goto L24
    L22:
        r048 = 128;
        goto L23
    L5:
        if (r95.f(r80) == false) goto L7;
        int r165 = 4;
    L8:
        r16 = r96 | r165;
        goto L10
    L7:
        r165 = 2;
        goto L8
    }

    public static final void d(InterfaceC1006q r8, K.O r9, a0.a r10, C0488p r11, int r12) {
        r11.U(-20551815);
        if (r11.f(r8) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r12;
        if (r11.h(r9) == false) goto L9;
        int r13 = 32;
    L10:
        int r04 = r03 | r13;
        if ((r04 & 147) == 146) goto L13;
    L16:
        B0.F r14 = AbstractC0019m.e(C0991b.f11140a, true);
        int r32 = r11.f6496P;
        InterfaceC0473h0 r42 = r11.m();
        InterfaceC1006q r52 = AbstractC0990a.d(r11, r8);
        InterfaceC0129k.g.getClass();
        C0127i r6 = C0128j.f1283b;
        r11.W();
        if (r11.f6495O == false) goto L19;
        r11.l(r6);
    L20:
        C0464d.T(C0128j.f1287f, r11, r14);
        C0464d.T(C0128j.f1286e, r11, r42);
        C0126h r15 = C0128j.g;
        if (r11.f6495O == false) goto L23;
    L24:
        f5.f.w(r32, r11, r32, r15);
    L25:
        C0464d.T(C0128j.f1285d, r11, r52);
        b(r9, r10, r11, (r04 >> 3) & 126);
        r11.p(true);
    L26:
        C0481l0 r112 = r11.s();
        if (r112 == null) goto L30;
        r112.f6460d = new C0173b0(r8, r9, r10, r12, 2);
        return;
    L30:
        return;
    L23:
        if (kotlin.jvm.internal.l.c(r11.I(), Integer.valueOf(r32)) == true) goto L25;
    L19:
        r11.f0();
        goto L20
    L13:
        if (r11.z() == false) goto L16;
        r11.N();
        goto L26
    L9:
        r13 = 16;
        goto L10
    L5:
        r02 = 2;
        goto L6
    }

    public static final void e(K.O r14, C0488p r15, int r16) {
        int r12 = 1;
        int r9 = 0;
        r15.U(-1436003720);
        if (r15.h(r14) == false) goto L5;
        int r22 = 4;
    L7:
        if (((r22 | r16) & 3) == 2) goto L9;
    L12:
        W r23 = r14.f3204d;
        if (r23 != null) goto L15;
    L44:
        r15.T(-284257090);
        r15.p(false);
    L45:
        C0481l0 r13 = r15.s();
        if (r13 == null) goto L49;
        r13.f6460d = new C0016j(r14, r16, 8);
        return;
    L49:
        return;
    L15:
        if (((Boolean) r23.f2393o.getValue()).booleanValue() != true) goto L44;
        W r24 = r14.f3204d;
        if (r24 == null) goto L19;
        C0327f r25 = r24.f2381a.f2459a;
    L20:
        if (r25 == null) goto L44;
        if (r25.f3739a.length() <= 0) goto L44;
        r15.T(-285446808);
        boolean r26 = r15.f(r14);
        Object r52 = r15.I();
        Object r6 = C0480l.f6456a;
        if (r26 == true) goto L26;
        if (r52 == r6) goto L26;
    L27:
        f0 r53 = (f0) r52;
        Y0.b r27 = (Y0.b) r15.k(E0.A0.f1706f);
        S0.v r10 = r14.f3202b;
        long r11 = r14.j().f6626b;
        int r132 = M0.I.f3713c;
        int r102 = r10.b((int) (r11 >> 32));
        W r112 = r14.f3204d;
        if (r112 == null) goto L30;
        y0 r113 = r112.d();
    L31:
        kotlin.jvm.internal.l.d(r113);
        M0.G r114 = r113.f2685a;
        C1244d r103 = r114.c(AbstractC0984a.w(r102, 0, r114.f3702a.f3694a.f3739a.length()));
        long r28 = I2.b.j((r27.t(j0.f2515a) / 2) + r103.f12875a, r103.f12878d);
        boolean r104 = r15.e(r28);
        Object r115 = r15.I();
        if (r104 == true) goto L34;
        if (r115 == r6) goto L34;
    L35:
        InterfaceC0271l r105 = (InterfaceC0271l) r115;
        boolean r116 = r15.h(r53) | r15.h(r14);
        Object r122 = r15.I();
        if (r116 == true) goto L38;
        if (r122 == r6) goto L38;
    L39:
        SuspendPointerInputElement r117 = new SuspendPointerInputElement(r53, null, (B5.e) r122, 6);
        boolean r42 = r15.e(r28);
        Object r54 = r15.I();
        if (r42 == true) goto L42;
        if (r54 == r6) goto L42;
    L43:
        AbstractC0235g.a(r105, K0.k.a(r117, false, (B5.c) r54), 0, r15, 0);
        r15.p(false);
    L42:
        r54 = new C0233e(r12, r28);
        r15.c0(r54);
    L38:
        r122 = new I(r53, r14, null);
        r15.c0(r122);
    L34:
        r115 = new E(r28);
        r15.c0(r115);
        goto L35
    L30:
        r113 = null;
    L26:
        r52 = new K.M(r14, r9);
        r15.c0(r52);
        goto L27
    L19:
        r25 = null;
        goto L20
    L9:
        if (r15.z() == false) goto L12;
        r15.N();
        goto L45
    L5:
        r22 = 2;
        goto L7
    }

    public static final void f(K.O r10, boolean r11, C0488p r12, int r13) {
        r12.U(626339208);
        if ((r13 & 6) == 0) goto L5;
        int r02 = r13;
    L11:
        if ((r13 & 48) != 0) goto L18;
        if (r12.g(r11) == false) goto L15;
        int r14 = 32;
    L16:
        r02 = r02 | r14;
        goto L18
    L15:
        r14 = 16;
    L18:
        if ((r02 & 19) != 18) goto L24;
        if (r12.z() == false) goto L24;
        r12.N();
    L67:
        C0481l0 r122 = r12.s();
        if (r122 == null) goto L71;
        r122.f6460d = new D(r10, r11, r13);
        return;
    L71:
        return;
    L24:
        if (r11 == false) goto L66;
        r12.T(-1286242594);
        W r32 = r10.f3204d;
        M0.G r42 = null;
        if (r32 == null) goto L35;
        y0 r33 = r32.d();
        if (r33 == null) goto L35;
        M0.G r34 = r33.f2685a;
        W r6 = r10.f3204d;
        if (r6 == null) goto L32;
        boolean r62 = r6.f2394p;
    L33:
        if (r62 == true) goto L35;
        r42 = r34;
        goto L35
    L32:
        r62 = true;
    L35:
        if (r42 != null) goto L38;
        r12.T(-1285984396);
    L37:
        r12.p(false);
        r12.p(false);
        goto L67
    L38:
        r12.T(-1285984395);
        if (M0.I.b(r10.j().f6626b) == true) goto L53;
        r12.T(-1680616096);
        int r22 = r10.f3202b.b((int) (r10.j().f6626b >> 32));
        int r35 = r10.f3202b.b((int) (r10.j().f6626b & 4294967295L));
        X0.h r23 = r42.a(r22);
        X0.h r36 = r42.a(Math.max(r35 - 1, 0));
        W r43 = r10.f3204d;
        if (r43 != null) goto L43;
    L45:
        r12.T(-1679975078);
        r12.p(false);
    L46:
        W r24 = r10.f3204d;
        if (r24 != null) goto L49;
    L51:
        r12.T(-1679655654);
        r12.p(false);
    L52:
        r12.p(false);
    L54:
        W r03 = r10.f3204d;
        if (r03 == null) goto L37;
        boolean r25 = kotlin.jvm.internal.l.c(r10.f3216r.f6625a.f3739a, r10.j().f6625a.f3739a);
        C0467e0 r37 = r03.f2390l;
        if (r25 == true) goto L60;
        r37.setValue(Boolean.FALSE);
    L60:
        if (r03.b() == false) goto L37;
        if (((Boolean) r37.getValue()).booleanValue() == false) goto L64;
        r10.o();
        goto L37
    L64:
        r10.k();
        goto L37
    L49:
        if (((Boolean) r24.f2392n.getValue()).booleanValue() != true) goto L51;
        r12.T(-1679895904);
        K2.h.e(false, r36, r10, r12, ((r02 << 6) & 896) | 6);
        r12.p(false);
        goto L52
    L43:
        if (((Boolean) r43.f2391m.getValue()).booleanValue() != true) goto L45;
        r12.T(-1680216289);
        K2.h.e(true, r23, r10, r12, ((r02 << 6) & 896) | 6);
        r12.p(false);
        goto L46
    L53:
        r12.T(-1679637798);
        r12.p(false);
        goto L54
    L66:
        r12.T(651305535);
        r12.p(false);
        r10.k();
        goto L67
    L5:
        if (r12.h(r10) == false) goto L7;
        int r04 = 4;
    L8:
        r02 = r04 | r13;
        goto L11
    L7:
        r04 = 2;
        goto L8
    }

    public static final void g(W r6) {
        S0.I r02 = r6.f2385e;
        if (r02 == null) goto L10;
        S0.B r22 = S0.B.a((S0.B) r6.f2384d.f2902b, null, 0, 3);
        r6.f2398t.invoke(r22);
        S0.C r23 = r02.f6652a;
        AtomicReference r32 = r23.f6629b;
    L6:
        if (r32.compareAndSet(r02, null) == true) goto L7;
        if (r32.get() == r02) goto L6;
    L7:
        r23.f6628a.h();
    L10:
        r6.f2385e = null;
    }

    public static final C1244d h(Y0.b r12, int r22, S0.J r32, M0.G r42, boolean r52, int r6) {
        if (r42 == null) goto L4;
        C1244d r23 = r42.c(r32.f6655b.b(r22));
    L5:
        int r13 = r12.G(j0.f2515a);
        float r33 = r23.f12875a;
        if (r52 == false) goto L8;
        float r43 = (r6 - r33) - r13;
    L9:
        if (r52 == false) goto L11;
        float r14 = r6 - r33;
    L13:
        return new C1244d(r43, r23.f12876b, r14, r23.f12878d);
    L11:
        r14 = r13 + r33;
        goto L13
    L8:
        r43 = r33;
        goto L9
    L4:
        r23 = C1244d.f12874e;
        goto L5
    }

    public static final boolean i(int r22, KeyEvent r32) {
        if (((int) (v0.c.O(r32) >> 32)) != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final void j(S0.C r52, W r6, S0.B r7, S0.m r8, S0.v r9) {
        kotlin.jvm.internal.x r02 = new kotlin.jvm.internal.x();
        A.e0 r12 = new A.e0(r6.f2384d, r6.f2398t, r02, 5);
        S0.w r22 = r52.f6628a;
        r22.a(r7, r8, r12, r6.f2399u);
        S0.I r82 = new S0.I(r52, r22);
        r52.f6629b.set(r82);
        r02.f12981a = r82;
        r6.f2385e = r82;
        q(r6, r7, r9);
    }

    public static final int k(float r22) {
        return Math.round((float) Math.ceil(r22));
    }

    public static final S0.J l(C0098x r52, C0327f r6) {
        r52.getClass();
        int r53 = r6.f3739a.length();
        int r02 = r6.f3739a.length();
        int r22 = Math.min(r53, 100);
        int r32 = 0;
        int r42 = 0;
    L3:
        if (r42 >= r22) goto L5;
        t(r42, r02, r42);
        r42 = r42 + 1;
        goto L3
    L5:
        t(r53, r02, r53);
        int r12 = Math.min(r02, 100);
    L6:
        if (r32 >= r12) goto L8;
        u(r32, r53, r32);
        r32 = r32 + 1;
        goto L6
    L8:
        u(r02, r53, r02);
        return new S0.J(r6, new A0(r6.f3739a.length(), r6.f3739a.length()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int m(int r9, String r10) {
        Integer r12 = null;
        if (I1.j.c() == false) goto L7;
        I1.j r02 = I1.j.a();
        if (r02.b() != 1) goto L7;
    L8:
        if (r02 == null) goto L25;
        B.O r22 = r02.f2949e.f2939b;
        r22.getClass();
        if (r9 >= 0) goto L12;
    L20:
        int r23 = -1;
    L21:
        Integer r32 = Integer.valueOf(r23);
        if (r23 == (-1)) goto L25;
        r12 = r32;
        goto L25
    L12:
        if (r9 >= r10.length()) goto L20;
        if ((r10 instanceof Spanned) == false) goto L19;
        Spanned r33 = (Spanned) r10;
        I1.x[] r52 = (I1.x[]) r33.getSpans(r9, r9 + 1, I1.x.class);
        if (r52.length <= 0) goto L19;
        r23 = r33.getSpanEnd(r52[0]);
    L19:
        r23 = ((I1.p) r22.I(r10, Math.max(0, r9 - 16), Math.min(r10.length(), r9 + 16), com.google.android.gms.common.api.f.API_PRIORITY_OTHER, true, new I1.p(r9))).f2959c;
    L25:
        if (r12 != null) goto L27;
        BreakIterator r03 = BreakIterator.getCharacterInstance();
        r03.setText(r10);
        return r03.following(r9);
    L27:
        return r12.intValue();
    L7:
        r02 = null;
        goto L8
    }

    public static final int n(CharSequence r32, int r42) {
        int r02 = r32.length();
    L3:
        if (r42 >= r02) goto L9;
        if (r32.charAt(r42) == '\n') goto L6;
        r42 = r42 + 1;
        goto L3
    L6:
        return r42;
    L9:
        return r32.length();
    }

    public static final int o(CharSequence r22, int r32) {
    L2:
        if (r32 <= 0) goto L7;
        if (r22.charAt(r32 - 1) == '\n') goto L5;
        r32 = r32 - 1;
        goto L2
    L5:
        return r32;
    L7:
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int p(int r11, String r12) {
        Integer r13 = null;
        if (I1.j.c() == false) goto L7;
        I1.j r02 = I1.j.a();
        if (r02.b() != 1) goto L7;
    L8:
        if (r02 == null) goto L25;
        int r22 = Math.max(0, r11 - 1);
        B.O r42 = r02.f2949e.f2939b;
        r42.getClass();
        if (r22 >= 0) goto L12;
    L20:
        int r23 = -1;
    L21:
        Integer r32 = Integer.valueOf(r23);
        if (r23 == (-1)) goto L25;
        r13 = r32;
        goto L25
    L12:
        if (r22 >= r12.length()) goto L20;
        if ((r12 instanceof Spanned) == false) goto L19;
        Spanned r52 = (Spanned) r12;
        I1.x[] r6 = (I1.x[]) r52.getSpans(r22, r22 + 1, I1.x.class);
        if (r6.length <= 0) goto L19;
        r23 = r52.getSpanStart(r6[0]);
    L19:
        r23 = ((I1.p) r42.I(r12, Math.max(0, r22 - 16), Math.min(r12.length(), r22 + 16), com.google.android.gms.common.api.f.API_PRIORITY_OTHER, true, new I1.p(r22))).f2958b;
    L25:
        if (r13 != null) goto L27;
        BreakIterator r03 = BreakIterator.getCharacterInstance();
        r03.setText(r12);
        return r03.preceding(r11);
    L27:
        return r13.intValue();
    L7:
        r02 = null;
        goto L8
    }

    public static final void q(W r11, S0.B r12, S0.v r13) {
        AbstractC0782g r02 = c0.r.c();
        if (r02 == null) goto L5;
        B5.c r14 = r02.f();
    L6:
        AbstractC0782g r22 = c0.r.d(r02);
        y0 r32 = r11.d();     // Catch: Throwable -> L22
        if (r32 != null) goto L11;
        c0.r.g(r02, r22, r14);
        return;
    L11:
        S0.I r8 = r11.f2385e;     // Catch: Throwable -> L22
        if (r8 != null) goto L15;
        c0.r.g(r02, r22, r14);
        return;
    L15:
        InterfaceC0066p r7 = r11.c();     // Catch: Throwable -> L22
        if (r7 != null) goto L19;
        c0.r.g(r02, r22, r14);
        return;
    L19:
        r(r12, r11.f2381a, r32.f2685a, r7, r8, r11.b(), r13);     // Catch: Throwable -> L22
        c0.r.g(r02, r22, r14);
        return;
    L22:
        th = move-exception;
        c0.r.g(r02, r22, r14);
        throw th;
    L5:
        r14 = null;
        goto L6
    }

    public static void r(S0.B r22, e0 r32, M0.G r42, InterfaceC0066p r52, S0.I r6, boolean r7, S0.v r8) {
        if (r7 == true) goto L4;
        return;
    L4:
        int r23 = r8.b(M0.I.d(r22.f6626b));
        if (r23 >= r42.f3702a.f3694a.f3739a.length()) goto L7;
        C1244d r24 = r42.b(r23);
    L10:
        long r33 = r52.P(I2.b.j(r24.f12875a, r24.f12876b));
        C1244d r25 = K2.h.c(I2.b.j(C1243c.d(r33), C1243c.e(r33)), AbstractC0552a.r(r24.c(), r24.b()));
        if (kotlin.jvm.internal.l.c((S0.I) r6.f6652a.f6629b.get(), r6) == false) goto L14;
        r6.f6653b.e(r25);
        return;
    L14:
        return;
    L7:
        if (r23 == 0) goto L9;
        r24 = r42.b(r23 - 1);
        goto L10
    L9:
        Y0.b r26 = r32.g;
        R0.d r43 = r32.f2465h;
        r24 = new C1244d(0.0f, 0.0f, 1.0f, (int) (k0.b(r32.f2460b, r26, r43) & 4294967295L));
        goto L10
    }

    public static final void s(int r22, int r32) {
        if (r22 <= 0) goto L9;
        if (r32 <= 0) goto L9;
        if (r22 > r32) goto L7;
        return;
    L7:
        throw new IllegalArgumentException(AbstractC0028w.n("minLines ", r22, r32, " must be less than or equal to maxLines ").toString());
    L9:
        throw new IllegalArgumentException(("both minLines " + r22 + " and maxLines " + r32 + " must be greater than zero").toString());
    }

    public static final void t(int r22, int r32, int r42) {
        if (r22 < 0) goto L5;
        if (r22 > r32) goto L5;
        return;
    L5:
        StringBuilder r02 = new StringBuilder("OffsetMapping.originalToTransformed returned invalid mapping: ");
        r02.append(r42);
        r02.append(" -> ");
        r02.append(r22);
        r02.append(" is not in range of transformed text [0, ");
        throw new IllegalStateException(S0.r.t(r02, r32, ']').toString());
    }

    public static final void u(int r22, int r32, int r42) {
        if (r22 < 0) goto L5;
        if (r22 > r32) goto L5;
        return;
    L5:
        StringBuilder r02 = new StringBuilder("OffsetMapping.transformedToOriginal returned invalid mapping: ");
        r02.append(r42);
        r02.append(" -> ");
        r02.append(r22);
        r02.append(" is not in range of original text [0, ");
        throw new IllegalStateException(S0.r.t(r02, r32, ']').toString());
    }
}
