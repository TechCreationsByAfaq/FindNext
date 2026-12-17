package a2;

import A.AbstractC0014h;
import A.AbstractC0019m;
import A.AbstractC0025t;
import A.AbstractC0028w;
import A.C0027v;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import androidx.compose.foundation.layout.FillElement;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import l0.C1292u;
import o5.C1514n;
import r0.AbstractC1619G;
import r0.C1627e;
import r0.C1628f;

/* loaded from: classes.dex */
public final class P0 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7935a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f7936b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.a f7937c;

    public /* synthetic */ P0(B5.a r12, B5.a r22, int r32) {
        this.f7935a = r32;
        this.f7936b = r12;
        this.f7937c = r22;
    }

    @Override // B5.e
    public final Object invoke(Object r47, Object r48) {
        C1514n r6 = C1514n.f14137a;
        int r7 = 0;
        switch(this.f7935a) {
            case 0: goto L12;
            default: goto L4;
        };
    L4:
        C0488p r12 = (C0488p) r47;
        if ((((Number) r48).intValue() & 3) == 2) goto L7;
    L10:
        P.j1.a(null, F.e.a(26), C1292u.f13067c, 0, 0.0f, 0.0f, null, a0.f.b(-1399886048, new P0(this.f7936b, this.f7937c, r7), r12), r12, 12583296, 121);
    L11:
        return r6;
    L7:
        if (r12.z() == false) goto L10;
        r12.N();
        goto L11
    L12:
        C0488p r11 = (C0488p) r47;
        if ((((Number) r48).intValue() & 3) == 2) goto L15;
    L18:
        C1003n r8 = C1003n.f11167a;
        InterfaceC1006q r122 = androidx.compose.foundation.layout.b.h(r8, 20);
        C0027v r13 = AbstractC0025t.a(AbstractC0014h.g(12), C0991b.f11153s, r11, 54);
        int r14 = r11.f6496P;
        InterfaceC0473h0 r15 = r11.m();
        InterfaceC1006q r123 = AbstractC0990a.d(r11, r122);
        InterfaceC0129k.g.getClass();
        C0127i r9 = C0128j.f1283b;
        r11.W();
        if (r11.f6495O == false) goto L21;
        r11.l(r9);
    L22:
        C0126h r16 = C0128j.f1287f;
        C0464d.T(r16, r11, r13);
        C0126h r132 = C0128j.f1286e;
        C0464d.T(r132, r11, r15);
        C0126h r152 = C0128j.g;
        if (r11.f6495O == false) goto L25;
    L26:
        f5.f.w(r14, r11, r14, r152);
    L27:
        C0126h r22 = C0128j.f1285d;
        C0464d.T(r22, r11, r123);
        InterfaceC1006q r32 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.i(r8, 56), X0.f8103e, F.e.a(16));
        B0.F r42 = AbstractC0019m.e(C0991b.f11144e, false);
        int r52 = r11.f6496P;
        InterfaceC0473h0 r72 = r11.m();
        InterfaceC1006q r33 = AbstractC0990a.d(r11, r32);
        r11.W();
        if (r11.f6495O == false) goto L30;
        r11.l(r9);
    L31:
        C0464d.T(r16, r11, r42);
        C0464d.T(r132, r11, r72);
        if (r11.f6495O == false) goto L34;
    L35:
        f5.f.w(r52, r11, r52, r152);
    L36:
        C0464d.T(r22, r11, r33);
        C1628f r34 = K2.h.f3467c;
        if (r34 == null) goto L39;
        C1628f r25 = r34;
        C0126h r472 = r132;
    L40:
        P.Z.a(r25, null, null, X0.f8099a, r11, 3120, 4);
        r11.p(true);
        P.r1.b("Exit FindNext?", null, X0.f8100b, K2.h.B(24), R0.k.f6249l, 0, null, 0, 0, false, 0, 0, null, r11, 200070, 0, 131026);
        P.r1.b("Are you sure you want to close the app?", null, X0.f8101c, 0, null, 0, new X0.i(3), 0, 0, false, 0, 0, null, r11, 390, 0, 130554);
        FillElement r53 = androidx.compose.foundation.layout.c.f8990a;
        A.n0 r73 = A.l0.b(AbstractC0014h.g(8), C0991b.f11149o, r11, 6);
        int r82 = r11.f6496P;
        InterfaceC0473h0 r10 = r11.m();
        InterfaceC1006q r54 = AbstractC0990a.d(r11, r53);
        r11.W();
        if (r11.f6495O == false) goto L43;
        r11.l(r9);
    L44:
        C0464d.T(r16, r11, r73);
        C0464d.T(r472, r11, r10);
        if (r11.f6495O == false) goto L47;
    L48:
        f5.f.w(r82, r11, r82, r152);
    L49:
        C0464d.T(r22, r11, r54);
        X0.f("Stay", AbstractC0028w.x(1.0f), null, false, this.f7936b, r11, 6, 12);
        InterfaceC1006q r26 = androidx.compose.foundation.layout.c.e(AbstractC0028w.x(1.0f), 52, Float.NaN);
        a0.a r17 = AbstractC0614p.f8494a;
        P.E0.e(this.f7937c, r26, false, null, null, null, null, r11, 805306368);
        r11.p(true);
        r11.p(true);
    L50:
        return r6;
    L47:
        if (kotlin.jvm.internal.l.c(r11.I(), Integer.valueOf(r82)) == true) goto L49;
    L43:
        r11.f0();
        goto L44
    L39:
        C1627e r35 = new C1627e("AutoMirrored.Rounded.ExitToApp", 24.0f, 24.0f, 24.0f, 24.0f, 0, 0, true, 96);
        int r55 = AbstractC1619G.f15121a;
        r472 = r132;
        l0.U r56 = new l0.U(C1292u.f13066b);
        S.P0 r74 = new S.P0(4);
        r74.j(10.79f, 16.29f);
        r74.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        r74.i(3.59f, -3.59f);
        r74.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        r74.h(12.2f, 7.7f);
        r74.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        r74.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        r74.h(12.67f, 11.0f);
        r74.f(4.0f);
        r74.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        r74.l(0.45f, 1.0f, 1.0f, 1.0f);
        r74.g(8.67f);
        r74.i(-1.88f, 1.88f);
        r74.e(-0.39f, 0.39f, -0.38f, 1.03f, 0.0f, 1.41f);
        r74.c();
        r74.j(19.0f, 3.0f);
        r74.f(5.0f);
        r74.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        r74.n(3.0f);
        r74.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        r74.l(1.0f, -0.45f, 1.0f, -1.0f);
        r74.m(6.0f);
        r74.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        r74.g(12.0f);
        r74.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        r74.n(12.0f);
        r74.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        r74.f(6.0f);
        r74.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        r74.n(-2.0f);
        r74.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        r74.l(-1.0f, 0.45f, -1.0f, 1.0f);
        r74.n(3.0f);
        r74.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        r74.g(14.0f);
        r74.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        r74.m(5.0f);
        r74.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        r74.c();
        C1627e.a(r35, r74.f6391b, r56);
        C1628f r36 = r35.b();
        K2.h.f3467c = r36;
        r25 = r36;
        goto L40
    L34:
        if (kotlin.jvm.internal.l.c(r11.I(), Integer.valueOf(r52)) == true) goto L36;
    L30:
        r11.f0();
        goto L31
    L25:
        if (kotlin.jvm.internal.l.c(r11.I(), Integer.valueOf(r14)) == true) goto L27;
    L21:
        r11.f0();
        goto L22
    L15:
        if (r11.z() == false) goto L18;
        r11.N();
        goto L50
    }
}
