package a2;

import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.AbstractC0028w;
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
import d4.AbstractC0984a;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.WeakHashMap;
import o5.C1514n;

/* loaded from: classes.dex */
public final class S2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8033a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f8034b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f8035c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f8036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f8037e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f8038f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f8039l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ B5.a f8040m;

    public S2(int r12, B5.a r22, long r32, String r52, String r6, int r7, boolean r8, B5.a r9) {
        this.f8033a = r12;
        this.f8034b = r22;
        this.f8035c = r32;
        this.f8036d = r52;
        this.f8037e = r6;
        this.f8038f = r7;
        this.f8039l = r8;
        this.f8040m = r9;
    }

    @Override // B5.f
    public final Object invoke(Object r24, Object r25, Object r26) {
        C0024s r22 = (C0024s) r24;
        C0488p r32 = (C0488p) r25;
        int r42 = ((Number) r26).intValue();
        kotlin.jvm.internal.l.g(r22, "$this$BoxWithConstraints");
        if ((r42 & 6) != 0) goto L10;
        if (r32.f(r22) == false) goto L7;
        int r52 = 4;
    L8:
        r42 = r42 | r52;
        goto L10
    L7:
        r52 = 2;
    L10:
        if ((r42 & 19) == 18) goto L12;
    L15:
        WeakHashMap r43 = A.y0.f222v;
        A.y0 r44 = A.T.f(r32);
        A.Z r15 = new A.Z(r44.f231k, (Y0.b) r32.k(E0.A0.f1706f));
        if (Float.compare(r22.b(), 560) >= 0) goto L18;
    L20:
        boolean r45 = false;
    L21:
        if (r45 == false) goto L24;
        float r53 = r22.a();
    L25:
        a0.a r13 = a0.f.b(-2138444986, new P2(r53, this.f8033a, r15, this.f8034b, this.f8035c), r32);
        float r18 = r22.a();
        float r10 = r22.b();
        boolean r6 = r45;
        a0.a r12 = a0.f.b(-386022345, new R2(r6, r13, this.f8036d, this.f8037e, r10, r18, this.f8035c, r15, this.f8038f, this.f8039l, this.f8040m), r32);
        C1003n r23 = C1003n.f11167a;
        if (r45 == false) goto L29;
        int r54 = 1120;
    L30:
        InterfaceC1006q r27 = androidx.compose.foundation.layout.a.f8989a.a(androidx.compose.foundation.layout.c.o(r23, 0.0f, r54, 1).e(androidx.compose.foundation.layout.c.f8992c), C0991b.f11144e);
        A.n0 r55 = A.l0.b(AbstractC0014h.f131a, C0991b.f11149o, r32, 0);
        int r62 = r32.f6496P;
        InterfaceC0473h0 r8 = r32.m();
        InterfaceC1006q r28 = AbstractC0990a.d(r32, r27);
        InterfaceC0129k.g.getClass();
        C0127i r9 = C0128j.f1283b;
        r32.W();
        if (r32.f6495O == false) goto L33;
        r32.l(r9);
    L34:
        C0126h r102 = C0128j.f1287f;
        C0464d.T(r102, r32, r55);
        C0126h r56 = C0128j.f1286e;
        C0464d.T(r56, r32, r8);
        C0126h r82 = C0128j.g;
        if (r32.f6495O == false) goto L37;
    L38:
        f5.f.w(r62, r32, r62, r82);
    L39:
        C0126h r63 = C0128j.f1285d;
        C0464d.T(r63, r32, r28);
        r32.T(55364854);
        if (r45 == false) goto L51;
        InterfaceC1006q r11 = AbstractC0028w.x(1.0f);
        B0.F r122 = AbstractC0019m.e(C0991b.f11140a, false);
        int r132 = r32.f6496P;
        InterfaceC0473h0 r14 = r32.m();
        InterfaceC1006q r112 = AbstractC0990a.d(r32, r11);
        r32.W();
        if (r32.f6495O == false) goto L44;
        r32.l(r9);
    L45:
        C0464d.T(r102, r32, r122);
        C0464d.T(r56, r32, r14);
        if (r32.f6495O == false) goto L48;
    L49:
        f5.f.w(r132, r32, r132, r82);
    L50:
        C0464d.T(r63, r32, r112);
        r13.invoke(r32, 6);
        r32.p(true);
        goto L51
    L48:
        if (kotlin.jvm.internal.l.c(r32.I(), Integer.valueOf(r132)) == true) goto L50;
    L44:
        r32.f0();
    L51:
        r32.p(false);
        if (r45 == false) goto L54;
        float r46 = r15.a();
    L55:
        InterfaceC1006q r29 = androidx.compose.foundation.layout.c.e(w3.b.e(androidx.compose.foundation.layout.b.k(AbstractC0028w.x(1.0f), 0.0f, r46, 0.0f, 0.0f, 13), w3.b.d(r32)), ((Y0.e) AbstractC0984a.r(new Y0.e(r18 - r46), new Y0.e(0))).f7350a, Float.NaN);
        C0027v r47 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11153s, r32, 48);
        int r7 = r32.f6496P;
        InterfaceC0473h0 r113 = r32.m();
        InterfaceC1006q r210 = AbstractC0990a.d(r32, r29);
        r32.W();
        if (r32.f6495O == false) goto L58;
        r32.l(r9);
    L59:
        C0464d.T(r102, r32, r47);
        C0464d.T(r56, r32, r113);
        if (r32.f6495O == false) goto L62;
    L63:
        f5.f.w(r7, r32, r7, r82);
    L64:
        C0464d.T(r63, r32, r210);
        r12.invoke(C0029x.f217a, r32, 54);
        r32.p(true);
        r32.p(true);
    L66:
        return C1514n.f14137a;
    L62:
        if (kotlin.jvm.internal.l.c(r32.I(), Integer.valueOf(r7)) == true) goto L64;
    L58:
        r32.f0();
        goto L59
    L54:
        r46 = 0;
        goto L55
    L37:
        if (kotlin.jvm.internal.l.c(r32.I(), Integer.valueOf(r62)) == true) goto L39;
    L33:
        r32.f0();
        goto L34
    L29:
        r54 = 640;
        goto L30
    L24:
        r53 = ((Y0.e) K2.h.I(new Y0.e(r22.b() * 1.3333334f), K2.h.I(new Y0.e(r22.a() * 0.62f), AbstractC0984a.r(new Y0.e(r22.a() - 295), new Y0.e(190))))).f7350a;
        goto L25
    L18:
        if (Float.compare(r22.b(), r22.a()) <= 0) goto L20;
        r45 = true;
        goto L21
    L12:
        if (r32.z() == false) goto L15;
        r32.N();
        goto L66
    }
}
