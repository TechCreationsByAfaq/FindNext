package a2;

import A.AbstractC0005b;
import A.AbstractC0014h;
import A.AbstractC0028w;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.foundation.layout.FillElement;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C0997h;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import m5.C1380c;
import o5.C1514n;
import p5.AbstractC1546l;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;

/* loaded from: classes.dex */
public final class R2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f8004a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0.a f8005b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8006c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f8008e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f8009f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f8010l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ A.Z f8011m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f8012n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f8013o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ B5.a f8014p;

    public R2(boolean r12, a0.a r22, String r32, String r42, float r52, float r6, long r7, A.Z r9, int r10, boolean r11, B5.a r122) {
        this.f8004a = r12;
        this.f8005b = r22;
        this.f8006c = r32;
        this.f8007d = r42;
        this.f8008e = r52;
        this.f8009f = r6;
        this.f8010l = r7;
        this.f8011m = r9;
        this.f8012n = r10;
        this.f8013o = r11;
        this.f8014p = r122;
    }

    @Override // B5.f
    public final Object invoke(Object r41, Object r42, Object r43) {
        C0029x r7 = (C0029x) r41;
        C0488p r14 = (C0488p) r42;
        int r8 = ((Number) r43).intValue();
        kotlin.jvm.internal.l.g(r7, "<this>");
        if ((r8 & 6) != 0) goto L10;
        if (r14.f(r7) == false) goto L7;
        int r9 = 4;
    L8:
        r8 = r8 | r9;
        goto L10
    L7:
        r9 = 2;
    L10:
        if ((r8 & 19) == 18) goto L12;
    L15:
        r14.T(55271418);
        boolean r13 = this.f8004a;
        if (r13 == true) goto L18;
        this.f8005b.invoke(r14, 6);
    L18:
        r14.p(false);
        C1003n r6 = C1003n.f11167a;
        float r10 = 12;
        AbstractC0005b.b(r14, androidx.compose.foundation.layout.c.d(r6, r10));
        AbstractC0005b.b(r14, AbstractC0028w.y(r7, r6, 0.32f));
        float r92 = 16;
        InterfaceC1006q r17 = androidx.compose.foundation.layout.b.j(r6, r92, 0.0f, 2);
        long r18 = l0.M.d(4279380298L);
        R0.k r29 = R0.k.f6248f;
        P.r1.b(this.f8006c, r17, r18, K2.h.B(28), r29, 0, new X0.i(3), K2.h.B(34), 0, false, 0, 0, null, r14, 200112, 6, 129488);
        AbstractC0005b.b(r14, androidx.compose.foundation.layout.c.d(r6, 7));
        float r132 = this.f8008e;
        if (r13 == false) goto L21;
    L24:
        String r82 = " ";
    L25:
        String r83 = K5.m.g0(this.f8007d, "\n", r82);
        float r44 = 20;
        InterfaceC1006q r93 = androidx.compose.foundation.layout.b.j(r6, r44, 0.0f, 2);
        long r172 = K2.h.B(16);
        float r15 = 720;
        float r142 = this.f8009f;
        if (Float.compare(r142, r15) >= 0) goto L29;
        long r19 = K2.h.B(23);
    L30:
        P.r1.b(r83, r93, this.f8010l, r172, null, 0, new X0.i(3), r19, 0, false, 0, 0, null, r14, 3504, 0, 129520);
        AbstractC0005b.b(r14, androidx.compose.foundation.layout.c.d(r6, r44));
        AbstractC0005b.b(r14, AbstractC0028w.y(r7, r6, 0.68f));
        FillElement r45 = androidx.compose.foundation.layout.c.f8990a;
        if (r13 == false) goto L33;
    L37:
        float r102 = r10;
    L38:
        InterfaceC1006q r152 = androidx.compose.foundation.layout.b.j(r45, r102, 0.0f, 2);
        if (Float.compare(r142, r15) >= 0) goto L41;
        float r94 = r92;
    L42:
        Y0.e r12 = new Y0.e(r94);
        A.Z r22 = this.f8011m;
        A.r0 r32 = r22.f91a;
        Y0.b r23 = r22.f92b;
        Y0.e r33 = new Y0.e(r23.c0(r32.d(r23)) + 8);
        if (r12.compareTo(r33) >= 0) goto L46;
        r12 = r33;
    L46:
        InterfaceC1006q r16 = androidx.compose.foundation.layout.b.k(r152, 0.0f, 0.0f, 0.0f, r12.f7350a, 7);
        C0997h r24 = C0991b.f11150p;
        A.n0 r34 = A.l0.b(AbstractC0014h.f135e, r24, r14, 54);
        int r72 = r14.f6496P;
        InterfaceC0473h0 r84 = r14.m();
        InterfaceC1006q r110 = AbstractC0990a.d(r14, r16);
        InterfaceC0129k.g.getClass();
        C0127i r95 = C0128j.f1283b;
        r14.W();
        if (r14.f6495O == false) goto L49;
        r14.l(r95);
    L50:
        C0126h r103 = C0128j.f1287f;
        C0464d.T(r103, r14, r34);
        C0126h r35 = C0128j.f1286e;
        C0464d.T(r35, r14, r84);
        C0126h r85 = C0128j.g;
        if (r14.f6495O == false) goto L53;
    L54:
        f5.f.w(r72, r14, r72, r85);
    L55:
        C0126h r73 = C0128j.f1285d;
        C0464d.T(r73, r14, r110);
        int r111 = this.f8012n;
        W2.a(r111, r14, 48);
        final boolean r122 = this.f8013o;
        if (r122 == false) goto L58;
        F.d r11 = F.e.a(11);
    L59:
        long r46 = l0.M.d(4280316121L);
        if (r111 != 0) goto L62;
        long r153 = l0.M.d(4282092021L);
    L64:
        long r38 = r153;
    L67:
        InterfaceC1006q r112 = androidx.compose.foundation.layout.c.e(androidx.compose.foundation.layout.c.o(androidx.compose.foundation.layout.b.k(r6, r10, 0.0f, 0.0f, 0.0f, 14), 128, 0.0f, 2), 54, Float.NaN);
        r14.T(199589265);
        boolean r62 = r14.g(r122);
        Object r154 = r14.I();
        if (r62 == false) goto L70;
    L71:
        r154 = new Q2(r122);
        r14.c0(r154);
    L72:
        r14.p(false);
        InterfaceC1006q r113 = androidx.compose.foundation.layout.b.j(androidx.compose.foundation.a.d(androidx.compose.foundation.a.a(AbstractC0984a.n(androidx.compose.ui.draw.a.a(r112, (B5.c) r154), r11), C1380c.j(AbstractC1546l.e0(new C1292u[]{new C1292u(r38), new C1292u(r46), new C1292u(r46)}), 0.0f, 14)), false, null, new K0.g(0), this.f8014p, 3), r10, 0.0f, 2);
        A.n0 r25 = A.l0.b(AbstractC0014h.f134d, r24, r14, 54);
        int r52 = r14.f6496P;
        InterfaceC0473h0 r114 = r14.m();
        InterfaceC1006q r115 = AbstractC0990a.d(r14, r113);
        r14.W();
        if (r14.f6495O == false) goto L75;
        r14.l(r95);
    L76:
        C0464d.T(r103, r14, r25);
        C0464d.T(r35, r14, r114);
        if (r14.f6495O == false) goto L79;
    L80:
        f5.f.w(r52, r14, r52, r85);
    L81:
        C0464d.T(r73, r14, r115);
        if (r122 == false) goto L85;
        String r116 = "Get Started";
    L84:
        String r86 = r116;
        long r117 = C1292u.f13067c;
        P.r1.b(r86, null, r117, K2.h.B(16), r29, 0, null, 0, 0, false, 0, 0, null, r14, 200064, 0, 131026);
        r14.T(-2087208851);
        if (r122 == true) goto L97;
        AbstractC0005b.b(r14, androidx.compose.foundation.layout.c.m(r6, r10));
        C1628f r47 = I2.b.f2997c;
        if (r47 == null) goto L91;
    L90:
        C1628f r87 = r47;
        if (r111 != 0) goto L95;
        int r48 = 18;
    L96:
        P.Z.a(r87, null, androidx.compose.foundation.layout.c.i(r6, r48), r117, r14, 3120, 0);
        goto L97
    L95:
        r48 = 23;
        goto L96
    L91:
        C1627e r49 = new C1627e("AutoMirrored.Rounded.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, true, 96);
        int r63 = AbstractC1619G.f15121a;
        l0.U r64 = new l0.U(C1292u.f13066b);
        S.P0 r74 = new S.P0(4);
        r74.j(5.0f, 13.0f);
        r74.g(11.17f);
        r74.i(-4.88f, 4.88f);
        r74.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
        r74.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r74.i(6.59f, -6.59f);
        r74.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r74.i(-6.58f, -6.6f);
        r74.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r74.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r74.h(16.17f, 11.0f);
        r74.f(5.0f);
        r74.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r74.l(0.45f, 1.0f, 1.0f, 1.0f);
        r74.c();
        C1627e.a(r49, r74.f6391b, r64);
        r47 = r49.b();
        I2.b.f2997c = r47;
    L97:
        r14.p(false);
        r14.p(true);
        r14.p(true);
    L99:
        return C1514n.f14137a;
    L85:
        r116 = "Next";
        goto L84
    L79:
        if (kotlin.jvm.internal.l.c(r14.I(), Integer.valueOf(r52)) == true) goto L81;
    L75:
        r14.f0();
        goto L76
    L70:
        if (r154 != C0480l.f6456a) goto L72;
    L62:
        if (r111 == 1) goto L65;
        r153 = l0.M.d(4284521447L);
        goto L64
    L65:
        r38 = r46;
        goto L67
    L58:
        r11 = F.e.f2236a;
        goto L59
    L53:
        if (kotlin.jvm.internal.l.c(r14.I(), Integer.valueOf(r72)) == true) goto L55;
    L49:
        r14.f0();
        goto L50
    L41:
        r94 = 47;
        goto L42
    L33:
        if (Float.compare(r132, 350) < 0) goto L37;
        r102 = 28;
        goto L38
    L29:
        r19 = K2.h.B(31);
        goto L30
    L21:
        if (Float.compare(r132, 360) < 0) goto L24;
        r82 = "\n";
        goto L25
    L12:
        if (r14.z() == false) goto L15;
        r14.N();
        goto L99
    }
}
