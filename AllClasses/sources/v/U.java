package v;

import B0.C0059i;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0481l0;
import S.C0488p;
import S.InterfaceC0473h0;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0998i;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l0.C1279g;
import q0.AbstractC1568b;
import q0.C1567a;
import w4.C1848a;
import y3.AbstractC1966e;
import y3.C1974m;
import y4.C1978b;

/* loaded from: classes.dex */
public abstract class U {
    public static final void a(AbstractC1568b r16, String r17, InterfaceC1006q r18, C0998i r19, B0.J r20, float r21, C0488p r22, int r23, int r24) {
        r22.U(1142754848);
        if (r22.h(r16) == false) goto L5;
        int r42 = 4;
    L6:
        int r43 = r42 | r23;
        if ((r23 & 384) == 0) goto L9;
    L13:
        int r52 = r24 & 8;
        if (r52 == 0) goto L18;
        r43 = r43 | 3072;
    L16:
        C0998i r6 = r19;
    L24:
        int r8 = r24 & 16;
        if (r8 == 0) goto L29;
        r43 = r43 | 24576;
    L27:
        B0.J r9 = r20;
    L35:
        int r10 = r24 & 32;
        if (r10 == 0) goto L38;
        int r44 = r43 | 196608;
        float r11 = r21;
    L44:
        if ((r24 & 64) == 0) goto L48;
        int r12 = 1572864;
    L52:
        if (((r44 | r12) & 599187) == 599186) goto L54;
    L57:
        InterfaceC1006q r45 = C1003n.f11167a;
        if (r52 == 0) goto L60;
        C0998i r53 = C0991b.f11144e;
    L61:
        if (r8 == 0) goto L63;
        B0.J r62 = C0059i.f462b;
    L64:
        if (r10 == 0) goto L66;
        float r15 = 1.0f;
    L68:
        if (r17 == null) goto L73;
        r22.T(1040258775);
        Object r92 = r22.I();
        if (r92 != C0480l.f6456a) goto L72;
        r92 = new K0.l(r17, 3);
        r22.c0(r92);
    L72:
        r45 = K0.k.a(r45, false, (B5.c) r92);
        r22.p(false);
    L74:
        InterfaceC1006q r46 = androidx.compose.ui.draw.a.d(AbstractC0984a.o(r18.e(r45)), r16, r53, r62, r15, null, 2);
        S r82 = S.f15946a;
        int r93 = r22.f6496P;
        InterfaceC1006q r47 = AbstractC0990a.d(r22, r46);
        InterfaceC0473h0 r102 = r22.m();
        InterfaceC0129k.g.getClass();
        C0127i r112 = C0128j.f1283b;
        r22.W();
        if (r22.f6495O == false) goto L77;
        r22.l(r112);
    L78:
        C0464d.T(C0128j.f1287f, r22, r82);
        C0464d.T(C0128j.f1286e, r22, r102);
        C0464d.T(C0128j.f1285d, r22, r47);
        C0126h r48 = C0128j.g;
        if (r22.f6495O == false) goto L81;
    L82:
        f5.f.w(r93, r22, r93, r48);
    L83:
        r22.p(true);
        C0998i r49 = r53;
        B0.J r54 = r62;
        float r63 = r15;
    L84:
        C0481l0 r94 = r22.s();
        if (r94 == null) goto L88;
        r94.f6460d = new T(r16, r17, r18, r49, r54, r63, r23, r24);
        return;
    L88:
        return;
    L81:
        if (kotlin.jvm.internal.l.c(r22.I(), Integer.valueOf(r93)) == true) goto L83;
    L77:
        r22.f0();
        goto L78
    L73:
        r22.T(1040398089);
        r22.p(false);
        goto L74
    L66:
        r15 = r11;
        goto L68
    L63:
        r62 = r9;
        goto L64
    L60:
        r53 = r6;
        goto L61
    L54:
        if (r22.z() == false) goto L57;
        r22.N();
        r49 = r6;
        r54 = r9;
        r63 = r11;
        goto L84
    L48:
        if (r22.f(null) == false) goto L50;
        r12 = 1048576;
        goto L52
    L50:
        r12 = 524288;
        goto L52
    L38:
        r11 = r21;
        if (r22.c(r11) == false) goto L41;
        int r122 = 131072;
    L42:
        r44 = r43 | r122;
        goto L44
    L41:
        r122 = 65536;
        goto L42
    L29:
        if ((r23 & 24576) != 0) goto L27;
        r9 = r20;
        if (r22.f(r9) == false) goto L33;
        int r103 = 16384;
    L34:
        r43 = r43 | r103;
        goto L35
    L33:
        r103 = 8192;
        goto L34
    L18:
        if ((r23 & 3072) != 0) goto L16;
        r6 = r19;
        if (r22.f(r6) == false) goto L22;
        int r83 = 2048;
    L23:
        r43 = r43 | r83;
        goto L24
    L22:
        r83 = 1024;
        goto L23
    L9:
        if (r22.f(r18) == false) goto L11;
        int r55 = 256;
    L12:
        r43 = r43 | r55;
        goto L13
    L11:
        r55 = 128;
        goto L12
    L5:
        r42 = 2;
        goto L6
    }

    public static final void b(C1279g r10, String r11, InterfaceC1006q r12, C0488p r13, int r14, int r15) {
        B0.J r02 = C0059i.f461a;
        C0998i r42 = C0991b.f11144e;
        if ((r15 & 16) == 0) goto L5;
        r02 = C0059i.f462b;
    L5:
        B0.J r52 = r02;
        boolean r152 = r13.f(r10);
        Object r03 = r13.I();
        if (r152 == false) goto L8;
    L9:
        C1567a r153 = new C1567a(r10, I2.b.g(r10.f13048a.getWidth(), r10.f13048a.getHeight()));
        r153.g = 1;
        r13.c0(r153);
        r03 = r153;
    L10:
        a((C1567a) r03, r11, r12, r42, r52, 1.0f, r13, r14 & 4194288, 0);
        return;
    L8:
        if (r03 != C0480l.f6456a) goto L10;
        goto L9
    }

    public static final int c(int r22, int r32, int r42, boolean r52) {
        if (r32 < r42) goto L7;
        if (r52 == false) goto L24;
        return 0;
    L24:
        return r42 - r32;
    L7:
        if (r52 == true) goto L11;
        if (r32 <= r22) goto L12;
    L16:
        if (r52 == false) goto L20;
        if (r32 <= r22) goto L21;
    L23:
        if (r52 == true) goto L24;
        return 0;
    L21:
        if (r52 == false) goto L25;
    L14:
        r22 = r22 - r32;
    L25:
        return r22;
    L20:
        if ((r42 - r32) <= r22) goto L23;
    L12:
        if (r52 == false) goto L14;
    L11:
        if ((r42 - r32) <= r22) goto L16;
        goto L12
    }

    public static C1974m d(String r14) {
        int r32 = r14.length();
        if (r32 < 2) goto L5;
        boolean r42 = true;
    L6:
        D5.b.B(r42, "Invalid path \"%s\"", new Object[]{r14});
        if (r32 == 2) goto L9;
        int r43 = r14.length() - 2;
        ArrayList r52 = new ArrayList();
        StringBuilder r6 = new StringBuilder();
        int r7 = 0;
    L16:
        if (r7 >= r32) goto L38;
        int r8 = r14.indexOf(1, r7);
        if (r8 < 0) goto L37;
        if (r8 > r43) goto L37;
        int r11 = r8 + 1;
        char r12 = r14.charAt(r11);
        if (r12 != 1) goto L23;
        String r72 = r14.substring(r7, r8);
        if (r6.length() == 0) goto L34;
        r6.append(r72);
        r72 = r6.toString();
        r6.setLength(0);
    L34:
        r52.add(r72);
    L35:
        r7 = r8 + 2;
        goto L16
    L23:
        if (r12 != 16) goto L25;
        r6.append(r14.substring(r7, r8));
        r6.append(0);
        goto L35
    L25:
        if (r12 != 17) goto L28;
        r6.append(r14.substring(r7, r11));
        goto L35
    L28:
        throw new IllegalArgumentException(f5.f.s("Invalid encoded resource path: \"", r14, "\""));
    L37:
        throw new IllegalArgumentException(f5.f.s("Invalid encoded resource path: \"", r14, "\""));
    L38:
        List r142 = r52;
    L39:
        C1974m r02 = C1974m.f17087b;
        if (r142.isEmpty() == false) goto L43;
        return C1974m.f17087b;
    L43:
        return new C1974m(r142);
    L9:
        if (r14.charAt(0) == 1) goto L11;
    L13:
        boolean r03 = false;
    L14:
        D5.b.B(r03, "Non-empty path \"%s\" had length 2", new Object[]{r14});
        r142 = Collections.emptyList();
        goto L39
    L11:
        if (r14.charAt(1) != 1) goto L13;
        r03 = true;
        goto L14
    L5:
        r42 = false;
        goto L6
    }

    public static String e(AbstractC1966e r9) {
        StringBuilder r02 = new StringBuilder();
        int r12 = r9.f17066a.size();
        int r32 = 0;
    L4:
        if (r32 >= r12) goto L18;
        if (r02.length() <= 0) goto L8;
        r02.append(1);
        r02.append(1);
    L8:
        String r52 = r9.g(r32);
        int r6 = r52.length();
        int r7 = 0;
    L9:
        if (r7 >= r6) goto L17;
        char r8 = r52.charAt(r7);
        if (r8 == 0) goto L15;
        if (r8 == 1) goto L14;
        r02.append(r8);
    L16:
        r7 = r7 + 1;
        goto L9
    L14:
        r02.append(1);
        r02.append(17);
        goto L16
    L15:
        r02.append(1);
        r02.append(16);
        goto L16
    L17:
        r32 = r32 + 1;
        goto L4
    L18:
        r02.append(1);
        r02.append(1);
        return r02.toString();
    }

    public static final y4.d f(String r22, B5.c r32) {
        kotlin.jvm.internal.l.g(r22, "id");
        C1978b r02 = new C1978b(r22);
        r32.invoke(r02);
        C1848a r23 = new C1848a("data", I2.b.Y(""));
        r02.f17110b.put("data", r23);
        return new y4.d(r02);
    }
}
