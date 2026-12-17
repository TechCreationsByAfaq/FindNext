package a2;

import A.AbstractC0014h;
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
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;
import o5.InterfaceC1503c;

/* loaded from: classes.dex */
public final class K implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7852a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f7853b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7854c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1503c f7855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7856e;

    public K(B5.a r22, B5.a r32, B5.a r42, B5.a r52) {
        this.f7852a = 0;
        this.f7853b = r22;
        this.f7854c = r32;
        this.f7855d = r42;
        this.f7856e = r52;
    }

    @Override // B5.f
    public final Object invoke(Object r31, Object r32, Object r33) {
        C1514n r12 = C1514n.f14137a;
        InterfaceC1503c r22 = this.f7855d;
        Object r34 = this.f7854c;
        Object r42 = this.f7856e;
        switch(this.f7852a) {
            case 0: goto L54;
            default: goto L4;
        };
    L4:
        C0024s r7 = (C0024s) r31;
        C0488p r15 = (C0488p) r32;
        int r8 = ((Number) r33).intValue();
        kotlin.jvm.internal.l.g(r7, "$this$BoxWithConstraints");
        if ((r8 & 6) != 0) goto L12;
        if (r15.f(r7) == false) goto L9;
        int r9 = 4;
    L10:
        r8 = r8 | r9;
        goto L12
    L9:
        r9 = 2;
    L12:
        if ((r8 & 19) == 18) goto L14;
    L17:
        float r82 = AbstractC0590j.d(r7.b());
        C1003n r92 = C1003n.f11167a;
        InterfaceC1006q r52 = androidx.compose.foundation.layout.b.k(androidx.compose.foundation.layout.c.e(w3.b.e(androidx.compose.foundation.layout.b.j(androidx.compose.foundation.layout.c.o(r92, 0.0f, 660, 1).e(androidx.compose.foundation.layout.c.f8990a), r82, 0.0f, 2), w3.b.d(r15)), r7.a(), Float.NaN), 0.0f, 16, 0.0f, 20, 5);
        A.T r83 = AbstractC0014h.f131a;
        if (Float.compare(r7.a(), 740) >= 0) goto L21;
        int r72 = 9;
    L22:
        C0027v r73 = AbstractC0025t.a(AbstractC0014h.g(r72), C0991b.f11152r, r15, 0);
        int r84 = r15.f6496P;
        InterfaceC0473h0 r10 = r15.m();
        InterfaceC1006q r53 = AbstractC0990a.d(r15, r52);
        InterfaceC0129k.g.getClass();
        C0127i r11 = C0128j.f1283b;
        r15.W();
        if (r15.f6495O == false) goto L25;
        r15.l(r11);
    L26:
        C0126h r122 = C0128j.f1287f;
        C0464d.T(r122, r15, r73);
        C0126h r74 = C0128j.f1286e;
        C0464d.T(r74, r15, r10);
        C0126h r102 = C0128j.g;
        if (r15.f6495O == false) goto L29;
    L30:
        f5.f.w(r84, r15, r84, r102);
    L31:
        C0126h r85 = C0128j.f1285d;
        C0464d.T(r85, r15, r53);
        C0029x r54 = C0029x.f217a;
        A.n0 r6 = A.l0.b(AbstractC0014h.f131a, C0991b.f11150p, r15, 48);
        int r13 = r15.f6496P;
        InterfaceC0473h0 r14 = r15.m();
        InterfaceC1006q r16 = AbstractC0990a.d(r15, r92);
        r15.W();
        if (r15.f6495O == false) goto L34;
        r15.l(r11);
    L35:
        C0464d.T(r122, r15, r6);
        C0464d.T(r74, r15, r14);
        if (r15.f6495O == false) goto L38;
    L39:
        f5.f.w(r13, r15, r13, r102);
    L40:
        C0464d.T(r85, r15, r16);
        r15.T(-1609367814);
        B5.a r17 = this.f7853b;
        if (r17 == null) goto L43;
        boolean r62 = false;
        C0488p r75 = r15;
        P.E0.f(r17, androidx.compose.foundation.layout.c.i(r92, 40), false, null, AbstractC0637v.f8632a, r15, 196656, 28);
    L44:
        r75.p(r62);
        long r103 = X0.f8100b;
        R0.k r142 = R0.k.f6248f;
        if (r17 != null) goto L48;
        int r18 = 28;
    L49:
        P.r1.b((String) r42, null, r103, K2.h.B(r18), r142, 0, null, K2.h.B(31), 0, false, 0, 0, null, r75, 196992, 6, 130002);
        r75.p(true);
        r75.T(-217599301);
        String r86 = (String) r34;
        if (r86.length() <= 0) goto L52;
        G2.f(r86, false, 0, r75, 0, 6);
    L52:
        r75.p(r62);
        ((a0.a) r22).invoke(r54, r75, 6);
        r75.p(true);
        return r12;
    L48:
        r18 = 24;
        goto L49
    L43:
        r75 = r15;
        r62 = false;
        goto L44
    L38:
        if (kotlin.jvm.internal.l.c(r15.I(), Integer.valueOf(r13)) == true) goto L40;
    L34:
        r15.f0();
        goto L35
    L29:
        if (kotlin.jvm.internal.l.c(r15.I(), Integer.valueOf(r84)) == true) goto L31;
    L25:
        r15.f0();
        goto L26
    L21:
        r72 = 13;
        goto L22
    L14:
        if (r15.z() == false) goto L17;
        r15.N();
        return r12;
    L54:
        C0488p r63 = (C0488p) r32;
        int r76 = ((Number) r33).intValue();
        kotlin.jvm.internal.l.g((C0029x) r31, "$this$ScreenColumn");
        if ((r76 & 17) == 16) goto L57;
    L60:
        I2.b.e("Family View", "See locations your family has shared.", this.f7853b, r63, 54);
        I2.b.e("My Location", "Map and coordinates", (B5.a) r34, r63, 54);
        I2.b.e("Places & Alerts", "Arrival and departure alerts", (B5.a) r22, r63, 54);
        I2.b.e("Settings", "Language and privacy", (B5.a) r42, r63, 54);
    L61:
        return r12;
    L57:
        if (r63.z() == false) goto L60;
        r63.N();
        goto L61
    }

    public K(String r22, a0.a r32, B5.a r42, String r52) {
        this.f7852a = 1;
        this.f7854c = r22;
        this.f7855d = r32;
        this.f7853b = r42;
        this.f7856e = r52;
    }
}
