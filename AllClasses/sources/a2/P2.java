package a2;

import A.AbstractC0019m;
import B0.C0059i;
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
import m5.C1380c;
import o5.C1514n;
import p5.AbstractC1546l;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class P2 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f7957a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7958b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A.Z f7959c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.a f7960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f7961e;

    public P2(float r12, int r22, A.Z r32, B5.a r42, long r52) {
        this.f7957a = r12;
        this.f7958b = r22;
        this.f7959c = r32;
        this.f7960d = r42;
        this.f7961e = r52;
    }

    @Override // B5.e
    public final Object invoke(Object r31, Object r32) {
        C0488p r14 = (C0488p) r31;
        if ((((Number) r32).intValue() & 3) == 2) goto L5;
    L8:
        C1003n r13 = C1003n.f11167a;
        FillElement r42 = androidx.compose.foundation.layout.c.f8990a;
        float r52 = this.f7957a;
        InterfaceC1006q r43 = androidx.compose.foundation.layout.c.d(r42, r52);
        C1292u r8 = new C1292u(l0.M.d(4292340223L));
        long r11 = C1292u.f13067c;
        InterfaceC1006q r33 = androidx.compose.foundation.a.a(r43, C1380c.j(AbstractC1546l.e0(new C1292u[]{r8, new C1292u(r11)}), ((Y0.b) r14.k(E0.A0.f1706f)).t(r52) * 0.9f, 10));
        B0.F r44 = AbstractC0019m.e(C0991b.f11140a, false);
        int r53 = r14.f6496P;
        InterfaceC0473h0 r6 = r14.m();
        InterfaceC1006q r34 = AbstractC0990a.d(r14, r33);
        InterfaceC0129k.g.getClass();
        C0127i r15 = C0128j.f1283b;
        r14.W();
        if (r14.f6495O == false) goto L11;
        r14.l(r15);
    L12:
        C0126h r10 = C0128j.f1287f;
        C0464d.T(r10, r14, r44);
        C0126h r9 = C0128j.f1286e;
        C0464d.T(r9, r14, r6);
        C0126h r82 = C0128j.g;
        if (r14.f6495O == false) goto L15;
    L16:
        f5.f.w(r53, r14, r53, r82);
    L17:
        C0126h r7 = C0128j.f1285d;
        C0464d.T(r7, r14, r34);
        androidx.compose.foundation.layout.a r35 = androidx.compose.foundation.layout.a.f8989a;
        v.U.a(I2.b.N(this.f7958b, r14), null, androidx.compose.foundation.layout.c.f8992c, C0991b.f11141b, C0059i.f462b, 0.0f, r14, 28080, 96);
        InterfaceC1006q r54 = r35.a(r13, C0991b.f11142c);
        Y0.e r45 = new Y0.e(41);
        Y0.e r62 = new Y0.e(this.f7959c.a());
        if (r45.compareTo(r62) >= 0) goto L21;
        r45 = r62;
    L21:
        float r112 = 18;
        InterfaceC1006q r46 = androidx.compose.foundation.a.d(androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.b.k(r54, 0.0f, r45.f7350a, r112, 0.0f, 9), 64, 48, 0.0f, 12), false, null, new K0.g(0), this.f7960d, 3);
        B0.F r22 = AbstractC0019m.e(C0991b.f11144e, false);
        int r55 = r14.f6496P;
        InterfaceC0473h0 r63 = r14.m();
        InterfaceC1006q r47 = AbstractC0990a.d(r14, r46);
        r14.W();
        if (r14.f6495O == false) goto L25;
        r14.l(r15);
    L26:
        C0464d.T(r10, r14, r22);
        C0464d.T(r9, r14, r63);
        if (r14.f6495O == false) goto L29;
    L30:
        f5.f.w(r55, r14, r55, r82);
    L31:
        C0464d.T(r7, r14, r47);
        F.d r12 = F.e.f2236a;
        P.r1.b("Skip", androidx.compose.foundation.layout.b.i(AbstractC1812s.b(androidx.compose.foundation.a.b(r13, r11, r12), 1, l0.M.d(4293061879L), r12), r112, 8), this.f7961e, K2.h.B(13), R0.k.f6248f, 0, null, K2.h.B(18), 0, false, 0, 0, null, r14, 200070, 6, 130000);
        r14.p(true);
        r14.p(true);
    L33:
        return C1514n.f14137a;
    L29:
        if (kotlin.jvm.internal.l.c(r14.I(), Integer.valueOf(r55)) == true) goto L31;
    L25:
        r14.f0();
        goto L26
    L15:
        if (kotlin.jvm.internal.l.c(r14.I(), Integer.valueOf(r53)) == true) goto L17;
    L11:
        r14.f0();
        goto L12
    L5:
        if (r14.z() == false) goto L8;
        r14.N();
        goto L33
    }
}
