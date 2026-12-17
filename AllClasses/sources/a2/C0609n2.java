package a2;

import A.AbstractC0005b;
import A.AbstractC0019m;
import A.AbstractC0028w;
import A.C0029x;
import D0.C0126h;
import D0.C0128j;
import D0.InterfaceC0129k;
import P.AbstractC0428q0;
import P.AbstractC0445z0;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.List;
import l0.C1292u;
import o5.C1514n;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;

/* renamed from: a2.n2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0609n2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0602m f8457a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8458b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.a f8459c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f8461e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q5.c f8462f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ N1 f8463l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f8464m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Context f8465n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ S.X f8466o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ P1 f8467p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ P1 f8468q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ B5.c f8469r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ boolean f8470s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ S.X f8471t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ S.X f8472u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ S.X f8473v;

    public C0609n2(C0602m r32, String r42, B5.a r52, String r6, boolean r7, Q5.c r8, N1 r9, SharedPreferences r10, Context r11, S.X r12, P1 r13, P1 r14, B5.c r15, boolean r16, S.X r17, S.X r18, S.X r19) {
        this.f8457a = r32;
        this.f8458b = r42;
        this.f8459c = r52;
        this.f8460d = r6;
        this.f8461e = r7;
        this.f8462f = r8;
        this.f8463l = r9;
        this.f8464m = r10;
        this.f8465n = r11;
        this.f8466o = r12;
        this.f8467p = r13;
        this.f8468q = r14;
        this.f8469r = r15;
        this.f8470s = r16;
        this.f8471t = r17;
        this.f8472u = r18;
        this.f8473v = r19;
    }

    @Override // B5.f
    public final Object invoke(Object r34, Object r35, Object r36) {
        C0029x r10 = (C0029x) r34;
        C0488p r15 = (C0488p) r35;
        int r11 = ((Number) r36).intValue();
        kotlin.jvm.internal.l.g(r10, "$this$PageFrame");
        if ((r11 & 6) != 0) goto L10;
        if (r15.f(r10) == false) goto L7;
        int r12 = 4;
    L8:
        r11 = r11 | r12;
        goto L10
    L7:
        r12 = 2;
    L10:
        if ((r11 & 19) == 18) goto L12;
    L15:
        C0602m r112 = this.f8457a;
        if (this.f8458b == null) goto L19;
        r15.T(1527250683);
        G2.f(this.f8458b, false, 0, r15, 0, 6);
        G2.a("Try again", null, false, false, null, this.f8459c, r15, 6, 30);
        r15.p(false);
    L104:
        return C1514n.f14137a;
    L19:
        if (r112.f8427e == null) goto L21;
        r15.T(49273232);
        G2.f(r112.f8427e, false, 0, r15, 0, 6);
        r15.p(false);
        goto L104
    L21:
        C1003n r13 = C1003n.f11167a;
        Object r122 = this.f8460d;
        if (r122 == null) goto L102;
        if (r112.f8423a == false) goto L102;
        Object r14 = C0480l.f6456a;
        String r113 = r112.f8425c;
        boolean r42 = this.f8461e;
        if (r42 == false) goto L34;
        if (r113 != null) goto L34;
        r15.T(1527679878);
        G2.e(v0.c.P(), "Create your circle", "Create a private circle to generate your invite code.", false, r15, 432, 8);
        boolean r142 = !T3.A.g(this.f8472u);
        r15.T(49286844);
        Q5.c r102 = this.f8462f;
        boolean r32 = r15.h(r102) | r15.f(r122);
        Object r8 = this.f8463l;
        boolean r33 = (r32 | r15.f(r8)) | r15.h(this.f8464m);
        Object r43 = r15.I();
        if (r33 == true) goto L32;
        if (r43 == r14) goto L32;
    L33:
        r15.p(false);
        G2.a("Create circle", null, false, r142, null, (B5.a) r43, r15, 6, 22);
        r15.p(false);
    L32:
        r43 = new D0(this.f8460d, r8, this.f8464m, r102, this.f8472u, this.f8473v, 5);
        r15.c0(r43);
    L34:
        S.X r82 = this.f8466o;
        S.X r7 = this.f8473v;
        if (r42 == false) goto L77;
        if (r113 == null) goto L77;
        r15.T(1528442633);
        InterfaceC1006q r16 = androidx.compose.foundation.a.b(AbstractC0984a.n(androidx.compose.foundation.layout.c.m(new HorizontalAlignElement(C0991b.f11153s), 208), X0.g), C1292u.f13067c, l0.M.f12997a);
        B0.F r22 = AbstractC0019m.e(C0991b.f11140a, false);
        int r44 = r15.f6496P;
        InterfaceC0473h0 r9 = r15.m();
        InterfaceC1006q r17 = AbstractC0990a.d(r15, r16);
        InterfaceC0129k.g.getClass();
        B5.a r52 = C0128j.f1283b;
        r15.W();
        if (r15.f6495O == false) goto L40;
        r15.l(r52);
    L41:
        C0464d.T(C0128j.f1287f, r15, r22);
        C0464d.T(C0128j.f1286e, r15, r9);
        C0126h r23 = C0128j.g;
        if (r15.f6495O == false) goto L44;
    L45:
        f5.f.w(r44, r15, r44, r23);
    L46:
        C0464d.T(C0128j.f1285d, r15, r17);
        AbstractC0567d0.a(r113, r15, 0);
        r15.p(true);
        G2.f("Invite code", true, 0, r15, 54, 4);
        P.r1.b(r113, androidx.compose.foundation.layout.c.f8990a, X0.f8099a, K2.h.B(20), R0.k.f6248f, 0, new X0.i(3), 0, 0, false, 0, 0, null, r15, 200112, 0, 130512);
        C1628f r53 = D5.b.f1690b;
        if (r53 == null) goto L49;
        C1628f r152 = r53;
    L50:
        r15.T(49321590);
        Context r24 = this.f8465n;
        boolean r37 = r15.h(r24) | r15.f(r113);
        Object r54 = r15.I();
        if (r37 == true) goto L53;
        if (r54 == r14) goto L53;
    L54:
        r15.p(false);
        G2.a("Copy Invite Code", null, true, false, r152, (B5.a) r54, r15, 390, 10);
        C1628f r114 = AbstractC0984a.f11120c;
        if (r114 == null) goto L57;
        C1003n r55 = r13;
        C1628f r153 = r114;
    L58:
        r15.T(49334670);
        boolean r38 = r15.f(r113) | r15.h(r24);
        Object r72 = r15.I();
        if (r38 == true) goto L61;
        if (r72 == r14) goto L61;
    L62:
        r15.p(false);
        G2.a("Share Invite Code", null, false, false, r153, (B5.a) r72, r15, 6, 14);
        G2.f("Ask your family member to scan this QR or enter the code on their own phone.", true, 0, r15, 54, 4);
        AbstractC0005b.b(r15, AbstractC0028w.y(r10, r55, 1.0f));
        r15.T(49354580);
        if (((List) r82.getValue()).contains(P1.f7954v) == true) goto L65;
    L71:
        r15.p(false);
        r15.T(49363652);
        P1 r25 = this.f8467p;
        boolean r39 = r15.f(r25) | r15.f(r82);
        P1 r56 = this.f8468q;
        boolean r310 = (r39 | r15.f(r56)) | r15.f(this.f8469r);
        Object r6 = r15.I();
        if (r310 == true) goto L74;
        if (r6 == r14) goto L74;
    L75:
        r15.p(false);
        G2.a("Done", null, true, false, null, (B5.a) ((I5.e) r6), r15, 390, 26);
        r15.p(false);
    L74:
        r6 = new C0557a2(r25, this.f8472u, this.f8473v, r56, this.f8469r, r82, 11);
        r15.c0(r6);
        goto L75
    L65:
        if (((List) r82.getValue()).contains(P1.f7955w) == true) goto L71;
        r15.T(49358541);
        boolean r26 = r15.f(r82);
        Object r311 = r15.I();
        if (r26 == true) goto L69;
        if (r311 == r14) goto L69;
    L70:
        r15.p(false);
        G2.a("I sent the invitation", null, false, false, null, (B5.a) r311, r15, 6, 30);
    L69:
        r311 = new A0(r82, 9);
        r15.c0(r311);
    L61:
        r72 = new N(r24, 1, r113);
        r15.c0(r72);
        goto L62
    L57:
        C1627e r115 = new C1627e("Outlined.Share", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r123 = AbstractC1619G.f15121a;
        l0.U r124 = new l0.U(C1292u.f13066b);
        S.P0 r132 = new S.P0(4);
        r132.j(18.0f, 16.08f);
        r132.e(-0.76f, 0.0f, -1.44f, 0.3f, -1.96f, 0.77f);
        r132.h(8.91f, 12.7f);
        r132.e(0.05f, -0.23f, 0.09f, -0.46f, 0.09f, -0.7f);
        r132.l(-0.04f, -0.47f, -0.09f, -0.7f);
        r132.i(7.05f, -4.11f);
        r132.e(0.54f, 0.5f, 1.25f, 0.81f, 2.04f, 0.81f);
        r132.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        r132.l(-1.34f, -3.0f, -3.0f, -3.0f);
        r132.l(-3.0f, 1.34f, -3.0f, 3.0f);
        r55 = r13;
        r132.e(0.0f, 0.24f, 0.04f, 0.47f, 0.09f, 0.7f);
        r132.h(8.04f, 9.81f);
        r132.d(7.5f, 9.31f, 6.79f, 9.0f, 6.0f, 9.0f);
        r132.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        r132.l(1.34f, 3.0f, 3.0f, 3.0f);
        r132.e(0.79f, 0.0f, 1.5f, -0.31f, 2.04f, -0.81f);
        r132.i(7.12f, 4.16f);
        r132.e(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
        r132.e(0.0f, 1.61f, 1.31f, 2.92f, 2.92f, 2.92f);
        r132.l(2.92f, -1.31f, 2.92f, -2.92f);
        r132.e(0.0f, -1.61f, -1.31f, -2.92f, -2.92f, -2.92f);
        r132.c();
        r132.j(18.0f, 4.0f);
        r132.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r132.l(-0.45f, 1.0f, -1.0f, 1.0f);
        r132.l(-1.0f, -0.45f, -1.0f, -1.0f);
        r132.l(0.45f, -1.0f, 1.0f, -1.0f);
        r132.c();
        r132.j(6.0f, 13.0f);
        r132.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r132.l(0.45f, -1.0f, 1.0f, -1.0f);
        r132.l(1.0f, 0.45f, 1.0f, 1.0f);
        r132.l(-0.45f, 1.0f, -1.0f, 1.0f);
        r132.c();
        r132.j(18.0f, 20.02f);
        r132.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r132.l(0.45f, -1.0f, 1.0f, -1.0f);
        r132.l(1.0f, 0.45f, 1.0f, 1.0f);
        r132.l(-0.45f, 1.0f, -1.0f, 1.0f);
        r132.c();
        C1627e.a(r115, r132.f6391b, r124);
        C1628f r312 = r115.b();
        AbstractC0984a.f11120c = r312;
        r153 = r312;
    L53:
        r54 = new T(r24, r113, r7);
        r15.c0(r54);
        goto L54
    L49:
        C1627e r57 = new C1627e("Outlined.ContentCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r116 = AbstractC1619G.f15121a;
        l0.U r117 = new l0.U(C1292u.f13066b);
        S.P0 r27 = new S.P0(4);
        r27.j(16.0f, 1.0f);
        r27.h(4.0f, 1.0f);
        r27.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r27.n(14.0f);
        r27.g(2.0f);
        r27.h(4.0f, 3.0f);
        r27.g(12.0f);
        r27.h(16.0f, 1.0f);
        r27.c();
        r27.j(19.0f, 5.0f);
        r27.h(8.0f, 5.0f);
        r27.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r27.n(14.0f);
        r27.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r27.g(11.0f);
        r27.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r27.h(21.0f, 7.0f);
        r27.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r27.c();
        r27.j(19.0f, 21.0f);
        r27.h(8.0f, 21.0f);
        r27.h(8.0f, 7.0f);
        r27.g(11.0f);
        r27.n(14.0f);
        r27.c();
        C1627e.a(r57, r27.f6391b, r117);
        C1628f r28 = r57.b();
        D5.b.f1690b = r28;
        r152 = r28;
        goto L50
    L44:
        if (kotlin.jvm.internal.l.c(r15.I(), Integer.valueOf(r44)) == true) goto L46;
    L40:
        r15.f0();
    L77:
        if (this.f8470s == false) goto L79;
        r15.T(49366469);
        G2.f("You already belong to a circle.", false, 0, r15, 6, 6);
        r15.p(false);
        goto L104
    L79:
        r15.T(1530470343);
        G2.e(v0.c.P(), "Connect with your family", "Enter the invitation code or scan the QR from the person who invited you.", false, r15, 432, 8);
        G2.d("Invitation code", r15, 6);
        S.X r29 = this.f8471t;
        String r118 = (String) r29.getValue();
        F.d r58 = X0.g;
        InterfaceC1006q r133 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f8990a, C1292u.f13067c, r58);
        r15.T(49378418);
        boolean r62 = r15.f(r29);
        Object r92 = r15.I();
        if (r62 == true) goto L82;
        if (r92 == r14) goto L82;
    L83:
        r15.p(false);
        AbstractC0428q0.a(r118, (B5.c) r92, r133, false, null, null, AbstractC0633u.f8615d, null, null, null, null, null, true, 0, 0, r58, null, r15, 12583296, 12582912, 48, 6160248);
        String r210 = (String) r29.getValue();
        K5.e r59 = AbstractC0567d0.f8225a;
        String r510 = null;
        if (r210 == null) goto L90;
        String r211 = K5.f.C0(r210).toString();
        if (r211 == null) goto L90;
        if (AbstractC0567d0.f8225a.a(r211) == false) goto L90;
        r510 = r211;
    L90:
        if (r510 == null) goto L92;
        boolean r143 = true;
    L93:
        r15.T(49389843);
        boolean r212 = r15.f(r82);
        Object r313 = r15.I();
        if (r212 == true) goto L96;
        if (r313 == r14) goto L96;
    L97:
        r15.p(false);
        G2.a("Continue", null, false, r143, null, (B5.a) r313, r15, 6, 22);
        G2.f("or", true, 0, r15, 54, 4);
        C1628f r154 = T3.A.C();
        r15.T(49395824);
        boolean r213 = r15.f(r82);
        Object r314 = r15.I();
        if (r213 == true) goto L100;
        if (r314 == r14) goto L100;
    L101:
        r15.p(false);
        G2.a("Scan QR Code", null, true, false, r154, (B5.a) r314, r15, 390, 10);
        G2.f("You decide whether to share your location after accepting the family invitation.", true, 0, r15, 54, 4);
        r15.p(false);
    L100:
        r314 = new X1(r7, r82, 13);
        r15.c0(r314);
    L96:
        r313 = new X1(r7, r82, 12);
        r15.c0(r313);
        goto L97
    L92:
        r143 = false;
    L82:
        r92 = new L(r29, 10);
        r15.c0(r92);
    L102:
        r15.T(49275950);
        AbstractC0445z0.b(0.0f, 0, 6, 0, 0, r15, androidx.compose.foundation.layout.c.f8990a);
        r15.p(false);
        goto L104
    L12:
        if (r15.z() == false) goto L15;
        r15.N();
        goto L104
    }
}
