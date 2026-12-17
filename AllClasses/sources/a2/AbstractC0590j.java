package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0025t;
import A.C0027v;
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
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.List;
import java.util.WeakHashMap;
import l0.C1292u;
import p5.AbstractC1546l;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;

/* renamed from: a2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0590j {

    /* renamed from: a, reason: collision with root package name */
    public static final List f8351a = null;

    static {
        f8351a = AbstractC1546l.e0(new c3[]{c3.f8215b, c3.f8216c, c3.f8219f, c3.f8218e});
    }

    public static final void a(c3 r10, B5.c r11, a0.a r12, C0488p r13, int r14) {
        int r02 = 3;
        kotlin.jvm.internal.l.g(r11, "choose");
        r13.U(-1890523159);
        if (r13.f(r10) == false) goto L5;
        int r15 = 4;
    L6:
        int r16 = r15 | r14;
        if ((r14 & 48) != 0) goto L14;
        if (r13.h(r11) == false) goto L11;
        int r22 = 32;
    L12:
        r16 = r16 | r22;
        goto L14
    L11:
        r22 = 16;
    L14:
        if ((r16 & 147) == 146) goto L16;
    L19:
        WeakHashMap r17 = A.y0.f222v;
        A.y0 r18 = A.T.f(r13);
        Y0.b r23 = (Y0.b) r13.k(E0.A0.f1706f);
        if (r18.f225c.e().f12671d <= 0) goto L22;
        boolean r19 = true;
    L23:
        AbstractC0005b.a(AbstractC0990a.b(AbstractC0005b.j(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f8992c, l0.M.d(4294047741L), l0.M.f12997a)), new A.Q(r02, r02)), null, a0.f.b(-1422603309, new C0578g(r10, r19, r11, r12), r13), r13, 3072, 6);
    L24:
        C0481l0 r132 = r13.s();
        if (r132 == null) goto L28;
        r132.f6460d = new C0558b(r10, r11, r12, r14, 0);
        return;
    L28:
        return;
    L22:
        r19 = false;
        goto L23
    L16:
        if (r13.z() == false) goto L19;
        r13.N();
        goto L24
    L5:
        r15 = 2;
        goto L6
    }

    public static final void b(c3 r8, B5.c r9, C0488p r10, int r11) {
        r10.U(1892151029);
        if (r10.f(r8) == false) goto L5;
        int r02 = 4;
    L6:
        int r03 = r02 | r11;
        if (r10.h(r9) == false) goto L9;
        int r12 = 32;
    L11:
        if (((r03 | r12) & 19) == 18) goto L13;
    L16:
        AbstractC0005b.a(androidx.compose.foundation.layout.c.o(C1003n.f11167a, 0.0f, 580, 1).e(androidx.compose.foundation.layout.c.f8990a), null, a0.f.b(1984827211, new C0586i(0, r8, r9), r10), r10, 3078, 6);
    L17:
        C0481l0 r102 = r10.s();
        if (r102 == null) goto L21;
        r102.f6460d = new C0562c(r8, r11, 0, r9);
        return;
    L21:
        return;
    L13:
        if (r10.z() == false) goto L16;
        r10.N();
        goto L17
    L9:
        r12 = 16;
        goto L11
    L5:
        r02 = 2;
        goto L6
    }

    public static final void c(final c3 r39, final boolean r40, final boolean r41, final InterfaceC1006q r42, final B5.c r43, C0488p r44, final int r45) {
        r44.U(680192931);
        if (r44.f(r39) == false) goto L5;
        int r6 = 4;
    L6:
        int r62 = r6 | r45;
        if (r44.g(r40) == false) goto L9;
        int r7 = 32;
    L10:
        int r63 = r62 | r7;
        if ((r45 & 384) != 0) goto L18;
        if (r44.g(r41) == false) goto L15;
        int r72 = 256;
    L16:
        r63 = r63 | r72;
        goto L18
    L15:
        r72 = 128;
    L18:
        if ((r45 & 3072) != 0) goto L25;
        if (r44.f(r42) == false) goto L22;
        int r73 = 2048;
    L23:
        r63 = r63 | r73;
        goto L25
    L22:
        r73 = 1024;
    L25:
        if (r44.h(r43) == false) goto L27;
        int r74 = 16384;
    L28:
        int r64 = r63 | r74;
        if ((r64 & 9363) == 9362) goto L31;
    L34:
        if (r40 == false) goto L37;
        long r9 = l0.M.d(4280315122L);
    L36:
        long r16 = r9;
        if (r41 == false) goto L41;
        int r75 = 48;
    L42:
        InterfaceC1006q r76 = AbstractC0984a.n(androidx.compose.foundation.layout.c.e(r42, r75, Float.NaN), F.e.f2236a);
        if (r40 == false) goto L45;
        long r92 = G2.f7772b;
    L46:
        InterfaceC1006q r77 = androidx.compose.foundation.a.b(r76, r92, l0.M.f12997a);
        K0.g r93 = new K0.g(4);
        r44.T(-736706044);
        if ((57344 & r64) != 16384) goto L49;
        boolean r8 = true;
    L51:
        if ((r64 & 14) != 4) goto L53;
        boolean r65 = true;
    L54:
        boolean r66 = r65 | r8;
        Object r82 = r44.I();
        if (r66 == false) goto L57;
    L58:
        r82 = new C0566d(r43, r39, 0);
        r44.c0(r82);
    L59:
        r44.p(false);
        InterfaceC1006q r67 = androidx.compose.foundation.selection.c.b(r77, r40, r93, (B5.a) r82);
        C0027v r78 = AbstractC0025t.a(AbstractC0014h.f134d, C0991b.f11153s, r44, 54);
        int r83 = r44.f6496P;
        InterfaceC0473h0 r94 = r44.m();
        InterfaceC1006q r68 = AbstractC0990a.d(r44, r67);
        InterfaceC0129k.g.getClass();
        C0127i r10 = C0128j.f1283b;
        r44.W();
        if (r44.f6495O == false) goto L62;
        r44.l(r10);
    L63:
        C0464d.T(C0128j.f1287f, r44, r78);
        C0464d.T(C0128j.f1286e, r44, r94);
        C0126h r79 = C0128j.g;
        if (r44.f6495O == false) goto L66;
    L67:
        f5.f.w(r83, r44, r83, r79);
    L68:
        C0464d.T(C0128j.f1285d, r44, r68);
        int r69 = r39.ordinal();
        if (r69 == 0) goto L78;
        if (r69 == 1) goto L77;
        if (r69 == 4) goto L76;
        C1628f r610 = K2.h.f3468d;
        if (r610 != null) goto L82;
        C1627e r611 = new C1627e("Outlined.Explore", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r84 = AbstractC1619G.f15121a;
        l0.U r85 = new l0.U(C1292u.f13066b);
        S.P0 r95 = new S.P0(4);
        r95.j(12.0f, 2.0f);
        r95.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r95.l(4.48f, 10.0f, 10.0f, 10.0f);
        r95.l(10.0f, -4.48f, 10.0f, -10.0f);
        r95.k(17.52f, 2.0f, 12.0f, 2.0f);
        r95.c();
        r95.j(12.0f, 20.0f);
        r95.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        r95.l(3.59f, -8.0f, 8.0f, -8.0f);
        r95.l(8.0f, 3.59f, 8.0f, 8.0f);
        r95.l(-3.59f, 8.0f, -8.0f, 8.0f);
        r95.c();
        r95.j(6.5f, 17.5f);
        r95.i(7.51f, -3.49f);
        r95.h(17.5f, 6.5f);
        r95.h(9.99f, 9.99f);
        r95.h(6.5f, 17.5f);
        r95.c();
        r95.j(12.0f, 10.9f);
        r95.e(0.61f, 0.0f, 1.1f, 0.49f, 1.1f, 1.1f);
        r95.l(-0.49f, 1.1f, -1.1f, 1.1f);
        r95.l(-1.1f, -0.49f, -1.1f, -1.1f);
        r95.l(0.49f, -1.1f, 1.1f, -1.1f);
        r95.c();
        C1627e.a(r611, r95.f6391b, r85);
        r610 = r611.b();
        K2.h.f3468d = r610;
    L82:
        String r14 = r39.f8221a;
        if (r41 == false) goto L85;
        String r710 = r14;
    L86:
        C1003n r13 = C1003n.f11167a;
        P.Z.a(r610, r710, androidx.compose.foundation.layout.c.i(r13, 24), r16, r44, 384, 0);
        r44.T(847261459);
        if (r41 == true) goto L89;
        AbstractC0005b.b(r44, androidx.compose.foundation.layout.c.d(r13, 4));
        P.r1.b(r14, null, r16, K2.h.B(11), R0.k.f6248f, 0, new X0.i(3), K2.h.B(14), 0, false, 0, 0, null, r44, 199680, 6, 129490);
    L89:
        r44.p(false);
        r44.p(true);
    L90:
        C0481l0 r711 = r44.s();
        if (r711 == null) goto L94;
        r711.f6460d = new C0570e(r39, r40, r41, r42, r43, r45);
        return;
    L94:
        return;
    L85:
        r710 = null;
        goto L86
    L76:
        r610 = I2.b.E();
        goto L82
    L77:
        r610 = v0.c.P();
        goto L82
    L78:
        r610 = AbstractC0984a.f11119b;
        if (r610 != null) goto L82;
        C1627e r612 = new C1627e("Outlined.Map", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r86 = AbstractC1619G.f15121a;
        l0.U r87 = new l0.U(C1292u.f13066b);
        S.P0 r96 = new S.P0(4);
        r96.j(20.5f, 3.0f);
        r96.i(-0.16f, 0.03f);
        r96.h(15.0f, 5.1f);
        r96.h(9.0f, 3.0f);
        r96.h(3.36f, 4.9f);
        r96.e(-0.21f, 0.07f, -0.36f, 0.25f, -0.36f, 0.48f);
        r96.h(3.0f, 20.5f);
        r96.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        r96.i(0.16f, -0.03f);
        r96.h(9.0f, 18.9f);
        r96.i(6.0f, 2.1f);
        r96.i(5.64f, -1.9f);
        r96.e(0.21f, -0.07f, 0.36f, -0.25f, 0.36f, -0.48f);
        r96.h(21.0f, 3.5f);
        r96.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        r96.c();
        r96.j(10.0f, 5.47f);
        r96.i(4.0f, 1.4f);
        r96.n(11.66f);
        r96.i(-4.0f, -1.4f);
        r96.h(10.0f, 5.47f);
        r96.c();
        r96.j(5.0f, 6.46f);
        r96.i(3.0f, -1.01f);
        r96.n(11.7f);
        r96.i(-3.0f, 1.16f);
        r96.h(5.0f, 6.46f);
        r96.c();
        r96.j(19.0f, 17.54f);
        r96.i(-3.0f, 1.01f);
        r96.h(16.0f, 6.86f);
        r96.i(3.0f, -1.16f);
        r96.n(11.84f);
        r96.c();
        C1627e.a(r612, r96.f6391b, r87);
        r610 = r612.b();
        AbstractC0984a.f11119b = r610;
        goto L82
    L66:
        if (kotlin.jvm.internal.l.c(r44.I(), Integer.valueOf(r83)) == true) goto L68;
    L62:
        r44.f0();
        goto L63
    L57:
        if (r82 != C0480l.f6456a) goto L59;
    L53:
        r65 = false;
        goto L54
    L49:
        r8 = false;
        goto L51
    L45:
        r92 = C1292u.f13070f;
        goto L46
    L41:
        r75 = 58;
        goto L42
    L37:
        r9 = X0.f8101c;
        goto L36
    L31:
        if (r44.z() == false) goto L34;
        r44.N();
        goto L90
    L27:
        r74 = 8192;
        goto L28
    L9:
        r7 = 16;
        goto L10
    L5:
        r6 = 2;
        goto L6
    }

    public static final float d(float r12) {
        if (Float.compare(r12, 350) >= 0) goto L7;
        int r13 = 12;
    L10:
        return r13;
    L7:
        if (Float.compare(r12, 600) >= 0) goto L9;
        r13 = 20;
        goto L10
    L9:
        r13 = 28;
        goto L10
    }
}
