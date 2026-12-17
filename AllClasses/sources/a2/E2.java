package a2;

import A.AbstractC0014h;
import A.AbstractC0025t;
import A.AbstractC0028w;
import A.C0024s;
import A.C0027v;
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

/* loaded from: classes.dex */
public final class E2 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f7742a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B5.a f7743b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.a f7744c;

    public E2(boolean r12, B5.a r22, B5.a r32) {
        this.f7742a = r12;
        this.f7743b = r22;
        this.f7744c = r32;
    }

    @Override // B5.f
    public final Object invoke(Object r12, Object r13, Object r14) {
        C0024s r122 = (C0024s) r12;
        C0488p r132 = (C0488p) r13;
        int r142 = ((Number) r14).intValue();
        kotlin.jvm.internal.l.g(r122, "$this$BoxWithConstraints");
        if ((r142 & 6) != 0) goto L10;
        if (r132.f(r122) == false) goto L7;
        int r02 = 4;
    L8:
        r142 = r142 | r02;
        goto L10
    L7:
        r02 = 2;
    L10:
        if ((r142 & 19) != 18) goto L16;
        if (r132.z() == false) goto L16;
        r132.N();
    L42:
        return C1514n.f14137a;
    L16:
        if (this.f7742a == false) goto L18;
        String r143 = "Sharing";
    L19:
        float r123 = r122.b();
        float r03 = ((Y0.b) r132.k(E0.A0.f1706f)).n() * 310.0f;
        C1003n r04 = C1003n.f11167a;
        if (r123 >= r03) goto L31;
        r132.T(-1886240879);
        C0027v r124 = AbstractC0025t.a(AbstractC0014h.g(8), C0991b.f11152r, r132, 6);
        int r15 = r132.f6496P;
        InterfaceC0473h0 r22 = r132.m();
        InterfaceC1006q r05 = AbstractC0990a.d(r132, r04);
        InterfaceC0129k.g.getClass();
        C0127i r32 = C0128j.f1283b;
        r132.W();
        if (r132.f6495O == false) goto L24;
        r132.l(r32);
    L25:
        C0464d.T(C0128j.f1287f, r132, r124);
        C0464d.T(C0128j.f1286e, r132, r22);
        C0126h r125 = C0128j.g;
        if (r132.f6495O == false) goto L28;
    L29:
        f5.f.w(r15, r132, r15, r125);
    L30:
        C0464d.T(C0128j.f1285d, r132, r05);
        G2.a("Invite Members", null, false, false, D5.b.A(), this.f7743b, r132, 6, 14);
        G2.a(r143, null, true, false, null, this.f7744c, r132, 384, 26);
        r132.p(true);
        r132.p(false);
        goto L42
    L28:
        if (kotlin.jvm.internal.l.c(r132.I(), Integer.valueOf(r15)) == true) goto L30;
    L24:
        r132.f0();
        goto L25
    L31:
        r132.T(-1885984850);
        A.n0 r126 = A.l0.b(AbstractC0014h.g(10), C0991b.f11149o, r132, 6);
        int r16 = r132.f6496P;
        InterfaceC0473h0 r23 = r132.m();
        InterfaceC1006q r06 = AbstractC0990a.d(r132, r04);
        InterfaceC0129k.g.getClass();
        C0127i r33 = C0128j.f1283b;
        r132.W();
        if (r132.f6495O == false) goto L34;
        r132.l(r33);
    L35:
        C0464d.T(C0128j.f1287f, r132, r126);
        C0464d.T(C0128j.f1286e, r132, r23);
        C0126h r127 = C0128j.g;
        if (r132.f6495O == false) goto L38;
    L39:
        f5.f.w(r16, r132, r16, r127);
    L40:
        C0464d.T(C0128j.f1285d, r132, r06);
        G2.a("Invite Members", AbstractC0028w.x(1.12f), false, false, D5.b.A(), this.f7743b, r132, 6, 12);
        G2.a(r143, AbstractC0028w.x(1.0f), true, false, null, this.f7744c, r132, 384, 24);
        r132.p(true);
        r132.p(false);
        goto L42
    L38:
        if (kotlin.jvm.internal.l.c(r132.I(), Integer.valueOf(r16)) == true) goto L40;
    L34:
        r132.f0();
        goto L35
    L18:
        r143 = "Join Family";
        goto L19
    }
}
