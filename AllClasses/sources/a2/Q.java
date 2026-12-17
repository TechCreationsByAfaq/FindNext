package a2;

import A.AbstractC0014h;
import A.AbstractC0028w;
import A.C0029x;
import D0.C0126h;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import a.AbstractC0552a;
import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import o5.C1514n;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public final class Q implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7962a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7963b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f7964c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f7965d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S.X f7966e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7967f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f7968l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f7969m;

    public Q(C0622r0 r22, B5.a r32, B5.a r42, String r52, Context r6, String r7, S.X r8) {
        this.f7962a = 1;
        this.f7967f = r22;
        this.f7968l = r32;
        this.f7969m = r42;
        this.f7963b = r52;
        this.f7964c = r6;
        this.f7965d = r7;
        this.f7966e = r8;
    }

    @Override // B5.f
    public final Object invoke(Object r33, Object r34, Object r35) {
        Object r12 = this.f7969m;
        Object r42 = this.f7968l;
        Object r52 = this.f7967f;
        switch(this.f7962a) {
            case 0: goto L36;
            default: goto L4;
        };
    L4:
        C0488p r8 = (C0488p) r34;
        int r19 = ((Number) r35).intValue();
        kotlin.jvm.internal.l.g((C0029x) r33, "$this$ScreenColumn");
        if ((r19 & 17) == 16) goto L7;
    L10:
        C1628f r7 = AbstractC1693g.f15467d;
        if (r7 == null) goto L13;
        Object r20 = r42;
        C1628f r192 = r7;
    L14:
        I2.b.m("Language", r192, ((C0622r0) r52).f8533b, (B5.a) r20, r8, 6, 0);
        C1628f r22 = AbstractC0552a.f7632l;
        if (r22 != null) goto L18;
        C1627e r23 = new C1627e("Rounded.PrivacyTip", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r32 = AbstractC1619G.f15121a;
        l0.U r36 = new l0.U(C1292u.f13066b);
        S.P0 r43 = new S.P0(4);
        r43.j(4.19f, 4.47f);
        r43.d(3.47f, 4.79f, 3.0f, 5.51f, 3.0f, 6.3f);
        r43.m(11.0f);
        r43.e(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        r43.e(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        r43.m(6.3f);
        r43.e(0.0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f);
        r43.i(-7.0f, -3.11f);
        r43.e(-0.52f, -0.23f, -1.11f, -0.23f, -1.62f, 0.0f);
        r43.h(4.19f, 4.47f);
        r43.c();
        r43.j(12.0f, 7.0f);
        r43.h(12.0f, 7.0f);
        r43.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r43.n(0.0f);
        r43.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r43.g(0.0f);
        r43.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r43.n(0.0f);
        r43.d(11.0f, 7.45f, 11.45f, 7.0f, 12.0f, 7.0f);
        r43.c();
        r43.j(12.0f, 11.0f);
        r43.h(12.0f, 11.0f);
        r43.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r43.n(4.0f);
        r43.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r43.g(0.0f);
        r43.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r43.n(-4.0f);
        r43.d(11.0f, 11.45f, 11.45f, 11.0f, 12.0f, 11.0f);
        r43.c();
        C1627e.a(r23, r43.f6391b, r36);
        r22 = r23.b();
        AbstractC0552a.f7632l = r22;
    L18:
        I2.b.m("Privacy Policy", r22, null, (B5.a) r12, r8, 6, 4);
        C1628f r193 = AbstractC0984a.F();
        r8.T(637924171);
        String r53 = this.f7963b;
        boolean r13 = r8.f(r53);
        Context r44 = this.f7964c;
        boolean r14 = r13 | r8.h(r44);
        Object r24 = r8.I();
        Object r37 = C0480l.f6456a;
        S.X r9 = this.f7966e;
        if (r14 == true) goto L21;
        if (r24 == r37) goto L21;
    L22:
        r8.p(false);
        I2.b.m("Share App", r193, null, (B5.a) r24, r8, 6, 4);
        C1628f r15 = v0.c.f16126d;
        if (r15 == null) goto L25;
    L24:
        C1628f r194 = r15;
        r8.T(637939157);
        Object r16 = this.f7965d;
        boolean r25 = (r8.f(r16) | r8.h(r44)) | r8.f(r53);
        Object r6 = r8.I();
        if (r25 == true) goto L29;
        if (r6 == r37) goto L29;
    L30:
        r8.p(false);
        I2.b.m("Rate Us", r194, null, (B5.a) r6, r8, 6, 4);
        String r17 = (String) r9.getValue();
        if (r17 == null) goto L35;
        X0.a(r17, null, r8, 0, 2);
    L35:
        return C1514n.f14137a;
    L29:
        Object r10 = new M(r16, r44, r53, r9, 1);
        r8.c0(r10);
        r6 = r10;
        goto L30
    L25:
        C1627e r18 = new C1627e("Rounded.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r26 = AbstractC1619G.f15121a;
        l0.U r27 = new l0.U(C1292u.f13066b);
        S.P0 r62 = new S.P0(4);
        r62.j(12.0f, 17.27f);
        r62.i(4.15f, 2.51f);
        r62.e(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        r62.i(-1.1f, -4.72f);
        r62.i(3.67f, -3.18f);
        r62.e(0.67f, -0.58f, 0.31f, -1.68f, -0.57f, -1.75f);
        r62.i(-4.83f, -0.41f);
        r62.i(-1.89f, -4.46f);
        r62.e(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        r62.h(9.19f, 8.63f);
        r62.h(4.36f, 9.04f);
        r62.e(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        r62.i(3.67f, 3.18f);
        r62.i(-1.1f, 4.72f);
        r62.e(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        r62.h(12.0f, 17.27f);
        r62.c();
        C1627e.a(r18, r62.f6391b, r27);
        r15 = r18.b();
        v0.c.f16126d = r15;
    L21:
        r24 = new T(r53, r44, r9);
        r8.c0(r24);
        goto L22
    L13:
        C1627e r72 = new C1627e("Rounded.Language", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r195 = AbstractC1619G.f15121a;
        r20 = r42;
        l0.U r92 = new l0.U(C1292u.f13066b);
        S.P0 r38 = new S.P0(4);
        r38.j(11.99f, 2.0f);
        r38.d(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        r38.l(4.47f, 10.0f, 9.99f, 10.0f);
        r38.d(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        r38.k(17.52f, 2.0f, 11.99f, 2.0f);
        r38.c();
        r38.j(18.92f, 8.0f);
        r38.g(-2.95f);
        r38.e(-0.32f, -1.25f, -0.78f, -2.45f, -1.38f, -3.56f);
        r38.e(1.84f, 0.63f, 3.37f, 1.91f, 4.33f, 3.56f);
        r38.c();
        r38.j(12.0f, 4.04f);
        r38.e(0.83f, 1.2f, 1.48f, 2.53f, 1.91f, 3.96f);
        r38.g(-3.82f);
        r38.e(0.43f, -1.43f, 1.08f, -2.76f, 1.91f, -3.96f);
        r38.c();
        r38.j(4.26f, 14.0f);
        r38.d(4.1f, 13.36f, 4.0f, 12.69f, 4.0f, 12.0f);
        r38.l(0.1f, -1.36f, 0.26f, -2.0f);
        r38.g(3.38f);
        r38.e(-0.08f, 0.66f, -0.14f, 1.32f, -0.14f, 2.0f);
        r38.l(0.06f, 1.34f, 0.14f, 2.0f);
        r38.h(4.26f, 14.0f);
        r38.c();
        r38.j(5.08f, 16.0f);
        r38.g(2.95f);
        r38.e(0.32f, 1.25f, 0.78f, 2.45f, 1.38f, 3.56f);
        r38.e(-1.84f, -0.63f, -3.37f, -1.9f, -4.33f, -3.56f);
        r38.c();
        r38.j(8.03f, 8.0f);
        r38.h(5.08f, 8.0f);
        r38.e(0.96f, -1.66f, 2.49f, -2.93f, 4.33f, -3.56f);
        r38.d(8.81f, 5.55f, 8.35f, 6.75f, 8.03f, 8.0f);
        r38.c();
        r38.j(12.0f, 19.96f);
        r38.e(-0.83f, -1.2f, -1.48f, -2.53f, -1.91f, -3.96f);
        r38.g(3.82f);
        r38.e(-0.43f, 1.43f, -1.08f, 2.76f, -1.91f, 3.96f);
        r38.c();
        r38.j(14.34f, 14.0f);
        r38.h(9.66f, 14.0f);
        r38.e(-0.09f, -0.66f, -0.16f, -1.32f, -0.16f, -2.0f);
        r38.l(0.07f, -1.35f, 0.16f, -2.0f);
        r38.g(4.68f);
        r38.e(0.09f, 0.65f, 0.16f, 1.32f, 0.16f, 2.0f);
        r38.l(-0.07f, 1.34f, -0.16f, 2.0f);
        r38.c();
        r38.j(14.59f, 19.56f);
        r38.e(0.6f, -1.11f, 1.06f, -2.31f, 1.38f, -3.56f);
        r38.g(2.95f);
        r38.e(-0.96f, 1.65f, -2.49f, 2.93f, -4.33f, 3.56f);
        r38.c();
        r38.j(16.36f, 14.0f);
        r38.e(0.08f, -0.66f, 0.14f, -1.32f, 0.14f, -2.0f);
        r38.l(-0.06f, -1.34f, -0.14f, -2.0f);
        r38.g(3.38f);
        r38.e(0.16f, 0.64f, 0.26f, 1.31f, 0.26f, 2.0f);
        r38.l(-0.1f, 1.36f, -0.26f, 2.0f);
        r38.g(-3.38f);
        r38.c();
        C1627e.a(r72, r38.f6391b, r92);
        C1628f r28 = r72.b();
        AbstractC1693g.f15467d = r28;
        r192 = r28;
        goto L14
    L7:
        if (r8.z() == false) goto L10;
        r8.N();
        goto L35
    L36:
        C0488p r39 = (C0488p) r34;
        int r45 = ((Number) r35).intValue();
        kotlin.jvm.internal.l.g((C0029x) r33, "$this$ScreenColumn");
        if ((r45 & 17) == 16) goto L39;
    L42:
        C1003n r29 = C1003n.f11167a;
        FillElement r46 = androidx.compose.foundation.layout.c.f8990a;
        InterfaceC1006q r222 = androidx.compose.foundation.a.b(AbstractC0984a.n(androidx.compose.foundation.layout.c.d(r46, 280), X0.g), X0.f8103e, l0.M.f12997a);
        float r63 = 14;
        r39.T(-680056302);
        Object r73 = r39.I();
        Object r82 = C0480l.f6456a;
        if (r73 != r82) goto L45;
        boolean r102 = false;
        r73 = new L(this.f7966e, 0);
        r39.c0(r73);
    L46:
        r39.p(r102);
        AbstractC0623r1.h(this.f7963b, r222, r63, null, null, (B5.c) r73, r39, 197040, 24);
        X0.b(r46, 0, a0.f.b(1925308944, new O(this.f7965d, 0), r39), r39, 390, 2);
        A.n0 r47 = A.l0.b(AbstractC0014h.g(8), C0991b.f11149o, r39, 6);
        int r64 = r39.f6496P;
        InterfaceC0473h0 r74 = r39.m();
        InterfaceC1006q r210 = AbstractC0990a.d(r39, r29);
        InterfaceC0129k.g.getClass();
        B5.a r93 = C0128j.f1283b;
        r39.W();
        if (r39.f6495O == false) goto L49;
        r39.l(r93);
    L50:
        C0464d.T(C0128j.f1287f, r39, r47);
        C0464d.T(C0128j.f1286e, r39, r74);
        C0126h r48 = C0128j.g;
        if (r39.f6495O == false) goto L53;
    L54:
        f5.f.w(r64, r39, r64, r48);
    L55:
        C0464d.T(C0128j.f1285d, r39, r210);
        r39.T(-533798544);
        String r54 = (String) r52;
        boolean r211 = r39.f(r54);
        Context r49 = this.f7964c;
        Object r122 = (Q5.c) r42;
        boolean r212 = (r211 | r39.h(r49)) | r39.h(r122);
        Object r65 = r39.I();
        if (r212 == true) goto L58;
        if (r65 == r82) goto L58;
    L59:
        B5.a r21 = (B5.a) r65;
        r39.p(false);
        InterfaceC1006q r223 = androidx.compose.foundation.layout.c.e(AbstractC0028w.x(1.0f), 52, Float.NaN);
        if (r54 == null) goto L62;
        boolean r232 = true;
    L63:
        P.E0.g(r21, r223, r232, null, null, null, null, AbstractC0610o.f8475b, r39, 805306368, 504);
        InterfaceC1006q r224 = AbstractC0028w.x(1.4f);
        C1628f r233 = AbstractC0984a.F();
        if (r54 == null) goto L66;
        boolean r242 = true;
    L67:
        r39.T(-533777729);
        boolean r213 = r39.f(r54) | r39.h(r49);
        Object r66 = r39.I();
        if (r213 == true) goto L72;
        if (r66 == r82) goto L72;
        boolean r214 = false;
    L73:
        r39.p(r214);
        X0.f("Share location", r224, r233, r242, (B5.a) r66, r39, 6, 0);
        r39.p(true);
    L75:
        return C1514n.f14137a;
    L72:
        r214 = false;
        r66 = new N(r49, 0, r54);
        r39.c0(r66);
        goto L73
    L66:
        r242 = false;
        goto L67
    L62:
        r232 = false;
    L58:
        r65 = new M(r54, r49, r122, (P.W0) r12, 0);
        r39.c0(r65);
        goto L59
    L53:
        if (kotlin.jvm.internal.l.c(r39.I(), Integer.valueOf(r64)) == true) goto L55;
    L49:
        r39.f0();
        goto L50
    L45:
        r102 = false;
        goto L46
    L39:
        if (r39.z() == false) goto L42;
        r39.N();
        goto L75
    }

    public Q(String r22, S.X r32, String r42, String r52, Context r6, Q5.c r7, P.W0 r8) {
        this.f7962a = 0;
        this.f7963b = r22;
        this.f7966e = r32;
        this.f7965d = r42;
        this.f7967f = r52;
        this.f7964c = r6;
        this.f7968l = r7;
        this.f7969m = r8;
    }
}
