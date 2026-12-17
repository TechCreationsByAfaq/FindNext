package a2;

import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.C0024s;
import A.C0027v;
import A.C0029x;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import android.text.format.DateUtils;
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
import v.AbstractC1816w;

/* renamed from: a2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0586i implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8334a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8335b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8336c;

    public /* synthetic */ C0586i(int r12, Object r22, Object r32) {
        this.f8334a = r12;
        this.f8335b = r22;
        this.f8336c = r32;
    }

    @Override // B5.f
    public final Object invoke(Object r37, Object r38, Object r39) {
        C1003n r22 = C1003n.f11167a;
        int r8 = 4;
        C1514n r10 = C1514n.f14137a;
        Object r11 = this.f8336c;
        Object r12 = this.f8335b;
        switch(this.f8334a) {
            case 0: goto L101;
            case 1: goto L93;
            case 2: goto L73;
            case 3: goto L40;
            default: goto L4;
        };
    L4:
        B5.e r13 = (B5.e) r37;
        C0488p r42 = (C0488p) r38;
        int r52 = ((Number) r39).intValue();
        kotlin.jvm.internal.l.g(r13, "input");
        if ((r52 & 6) != 0) goto L12;
        if (r42.h(r13) == true) goto L10;
        r8 = 2;
    L10:
        r52 = r52 | r8;
    L12:
        if ((r52 & 19) == 18) goto L14;
    L17:
        C0027v r32 = AbstractC0025t.a(AbstractC0014h.f134d, C0991b.f11152r, r42, 6);
        int r6 = r42.f6496P;
        InterfaceC0473h0 r82 = r42.m();
        InterfaceC1006q r9 = AbstractC0990a.d(r42, r22);
        InterfaceC0129k.g.getClass();
        B5.a r14 = C0128j.f1283b;
        r42.W();
        if (r42.f6495O == false) goto L20;
        r42.l(r14);
    L21:
        C0126h r15 = C0128j.f1287f;
        C0464d.T(r15, r42, r32);
        C0126h r33 = C0128j.f1286e;
        C0464d.T(r33, r42, r82);
        C0126h r83 = C0128j.g;
        if (r42.f6495O == false) goto L24;
    L25:
        f5.f.w(r6, r42, r6, r83);
    L26:
        C0126h r62 = C0128j.f1285d;
        C0464d.T(r62, r42, r9);
        B0.F r7 = AbstractC0019m.e(C0991b.f11140a, false);
        int r92 = r42.f6496P;
        InterfaceC0473h0 r132 = r42.m();
        InterfaceC1006q r23 = AbstractC0990a.d(r42, r22);
        r42.W();
        if (r42.f6495O == false) goto L29;
        r42.l(r14);
    L30:
        C0464d.T(r15, r42, r7);
        C0464d.T(r33, r42, r132);
        if (r42.f6495O == false) goto L33;
    L34:
        f5.f.w(r92, r42, r92, r83);
    L35:
        C0464d.T(r62, r42, r23);
        r42.T(-1062062512);
        if (((N1) r12).f7916a.length() != 0) goto L38;
        P.r1.b("Enter name", null, 0, 0, null, 0, null, 0, 0, false, 0, 0, (M0.J) r11, r42, 6, 1572864, 65534);
    L38:
        r42.p(false);
        r13.invoke(r42, Integer.valueOf(r52 & 14));
        r42.p(true);
        P.r1.b("Your name", null, X0.f8101c, K2.h.B(13), null, 0, null, 0, 0, false, 0, 0, null, r42, 3462, 0, 131058);
        r42.p(true);
    L39:
        return r10;
    L33:
        if (kotlin.jvm.internal.l.c(r42.I(), Integer.valueOf(r92)) == true) goto L35;
    L29:
        r42.f0();
        goto L30
    L24:
        if (kotlin.jvm.internal.l.c(r42.I(), Integer.valueOf(r6)) == true) goto L26;
    L20:
        r42.f0();
        goto L21
    L14:
        if (r42.z() == false) goto L17;
        r42.N();
        goto L39
    L40:
        C0488p r34 = (C0488p) r38;
        int r72 = ((Number) r39).intValue();
        kotlin.jvm.internal.l.g((C0029x) r37, "$this$CardBox");
        if ((r72 & 17) == 16) goto L43;
    L46:
        A.n0 r02 = A.l0.b(AbstractC0014h.g(12), C0991b.f11150p, r34, 54);
        int r16 = r34.f6496P;
        InterfaceC0473h0 r53 = r34.m();
        InterfaceC1006q r63 = AbstractC0990a.d(r34, r22);
        InterfaceC0129k.g.getClass();
        C0127i r73 = C0128j.f1283b;
        r34.W();
        if (r34.f6495O == false) goto L49;
        r34.l(r73);
    L50:
        C0126h r84 = C0128j.f1287f;
        C0464d.T(r84, r34, r02);
        C0126h r03 = C0128j.f1286e;
        C0464d.T(r03, r34, r53);
        C0126h r54 = C0128j.g;
        if (r34.f6495O == false) goto L53;
    L54:
        f5.f.w(r16, r34, r16, r54);
    L55:
        C0126h r17 = C0128j.f1285d;
        C0464d.T(r17, r34, r63);
        P.Z.a(T3.A.B(), null, null, X0.f8099a, r34, 3120, 4);
        C0027v r64 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11152r, r34, 0);
        int r93 = r34.f6496P;
        InterfaceC0473h0 r133 = r34.m();
        InterfaceC1006q r24 = AbstractC0990a.d(r34, r22);
        r34.W();
        if (r34.f6495O == false) goto L58;
        r34.l(r73);
    L59:
        C0464d.T(r84, r34, r64);
        C0464d.T(r03, r34, r133);
        if (r34.f6495O == false) goto L62;
    L63:
        f5.f.w(r93, r34, r93, r54);
    L64:
        C0464d.T(r17, r34, r24);
        C0598l r122 = (C0598l) r12;
        C0571e0 r112 = (C0571e0) r11;
        if (r122 == null) goto L70;
        String r04 = r122.f8399b;
        if (r04 == null) goto L70;
    L71:
        P.r1.b(r04, null, X0.f8100b, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r34, 196992, 0, 131034);
        X0.a(S0.r.r(r112.f8251b, " · Updated ", DateUtils.getRelativeTimeSpanString(r112.f8253d, System.currentTimeMillis(), 60000).toString()), null, r34, 0, 2);
        r34.p(true);
        r34.p(true);
    L72:
        return r10;
    L70:
        r04 = r112.f8251b;
        goto L71
    L62:
        if (kotlin.jvm.internal.l.c(r34.I(), Integer.valueOf(r93)) == true) goto L64;
    L58:
        r34.f0();
        goto L59
    L53:
        if (kotlin.jvm.internal.l.c(r34.I(), Integer.valueOf(r16)) == true) goto L55;
    L49:
        r34.f0();
        goto L50
    L43:
        if (r34.z() == false) goto L46;
        r34.N();
        goto L72
    L73:
        C0488p r18 = (C0488p) r38;
        int r25 = ((Number) r39).intValue();
        kotlin.jvm.internal.l.g((C0029x) r37, "$this$CardBox");
        if ((r25 & 17) == 16) goto L76;
    L79:
        C1628f r05 = AbstractC1693g.f15468e;
        if (r05 != null) goto L83;
        C1627e r06 = new C1627e("Rounded.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, false, 96);
        int r26 = AbstractC1619G.f15121a;
        l0.U r27 = new l0.U(C1292u.f13066b);
        S.P0 r35 = new S.P0(4);
        r35.j(11.3f, 2.26f);
        r35.i(-6.0f, 2.25f);
        r35.d(4.52f, 4.81f, 4.0f, 5.55f, 4.0f, 6.39f);
        r35.n(4.7f);
        r35.e(0.0f, 4.83f, 3.13f, 9.37f, 7.43f, 10.75f);
        r35.e(0.37f, 0.12f, 0.77f, 0.12f, 1.14f, 0.0f);
        r35.e(4.3f, -1.38f, 7.43f, -5.91f, 7.43f, -10.75f);
        r35.n(-4.7f);
        r35.e(0.0f, -0.83f, -0.52f, -1.58f, -1.3f, -1.87f);
        r35.i(-6.0f, -2.25f);
        r35.d(12.25f, 2.09f, 11.75f, 2.09f, 11.3f, 2.26f);
        r35.c();
        C1627e.a(r06, r35.f6391b, r27);
        r05 = r06.b();
        AbstractC1693g.f15468e = r05;
    L83:
        P.Z.a(r05, null, null, X0.f8099a, r18, 3120, 4);
        P.r1.b("Find My Phone", null, X0.f8100b, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r18, 196998, 0, 131034);
        if (((C0575f0) r12).f8281b == false) goto L88;
        String r07 = "Shared locations are unavailable.";
    L91:
        X0.a(r07, null, r18, 0, 2);
    L92:
        return r10;
    L88:
        if (((String) r11) != null) goto L90;
        r07 = "Connect with your family to see locations they choose to share.";
        goto L91
    L90:
        r07 = "No other family devices have shared a location yet.";
        goto L91
    L76:
        if (r18.z() == false) goto L79;
        r18.N();
        goto L92
    L93:
        C0488p r19 = (C0488p) r38;
        int r28 = ((Number) r39).intValue();
        kotlin.jvm.internal.l.g((C0029x) r37, "$this$CardBox");
        if ((r28 & 17) == 16) goto L96;
    L99:
        P.r1.b((String) r12, null, X0.f8100b, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r19, 196992, 0, 131034);
        X0.a((String) r11, null, r19, 0, 2);
    L100:
        return r10;
    L96:
        if (r19.z() == false) goto L99;
        r19.N();
        goto L100
    L101:
        C0024s r08 = (C0024s) r37;
        C0488p r29 = (C0488p) r38;
        int r43 = ((Number) r39).intValue();
        kotlin.jvm.internal.l.g(r08, "$this$BoxWithConstraints");
        if ((r43 & 6) != 0) goto L109;
        if (r29.f(r08) == true) goto L107;
        r8 = 2;
    L107:
        r43 = r43 | r8;
    L109:
        if ((r43 & 19) == 18) goto L111;
    L114:
        r29.T(41565797);
        if (Float.compare(r08.b(), 340) >= 0) goto L117;
    L121:
        boolean r09 = true;
    L122:
        r29.p(false);
        if (r09 == false) goto L126;
        float r110 = 6;
    L125:
        float r74 = r110;
        P.j1.a(androidx.compose.foundation.layout.b.k(androidx.compose.foundation.layout.b.j(androidx.compose.foundation.layout.c.f8990a, r74, 0.0f, 2), 0.0f, 0.0f, 0.0f, r74, 7), F.e.f2236a, C1292u.f13067c, 0, 0.0f, 2, AbstractC1816w.a(1, G2.f7774d), a0.f.b(-2117107610, new C0582h((c3) r12, r09, (B5.c) r11), r29), r29, 14352768, 24);
    L128:
        return r10;
    L126:
        r110 = 12;
        goto L125
    L117:
        if (((Y0.b) r29.k(E0.A0.f1706f)).n() > 1.35f) goto L121;
        r09 = false;
        goto L122
    L111:
        if (r29.z() == false) goto L114;
        r29.N();
        goto L128
    }
}
