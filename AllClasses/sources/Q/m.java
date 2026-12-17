package Q;

import A.AbstractC0019m;
import B0.F;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import M0.J;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.InterfaceC1006q;
import o5.C1514n;
import u.c0;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.m implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f5697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f5698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f5699c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.e f5700d;

    public m(c0 r12, long r22, J r42, B5.e r52) {
        this.f5697a = r12;
        this.f5698b = r22;
        this.f5699c = r42;
        this.f5700d = r52;
        super(3);
    }

    @Override // B5.f
    public final Object invoke(Object r7, Object r8, Object r9) {
        InterfaceC1006q r72 = (InterfaceC1006q) r7;
        C0488p r82 = (C0488p) r8;
        int r92 = ((Number) r9).intValue();
        if ((r92 & 6) != 0) goto L10;
        if (r82.f(r72) == false) goto L7;
        int r02 = 4;
    L8:
        r92 = r92 | r02;
        goto L10
    L7:
        r02 = 2;
    L10:
        if ((r92 & 19) == 18) goto L12;
    L15:
        c0 r93 = this.f5697a;
        boolean r03 = r82.f(r93);
        Object r12 = r82.I();
        if (r03 == false) goto L18;
    L19:
        r12 = new l(r93, 0);
        r82.c0(r12);
    L20:
        InterfaceC1006q r73 = androidx.compose.ui.graphics.a.a(r72, (B5.c) r12);
        F r94 = AbstractC0019m.e(C0991b.f11140a, false);
        int r04 = r82.f6496P;
        InterfaceC0473h0 r13 = r82.m();
        InterfaceC1006q r74 = AbstractC0990a.d(r82, r73);
        InterfaceC0129k.g.getClass();
        C0127i r22 = C0128j.f1283b;
        r82.W();
        if (r82.f6495O == false) goto L23;
        r82.l(r22);
    L24:
        C0464d.T(C0128j.f1287f, r82, r94);
        C0464d.T(C0128j.f1286e, r82, r13);
        C0126h r95 = C0128j.g;
        if (r82.f6495O == false) goto L27;
    L28:
        f5.f.w(r04, r82, r04, r95);
    L29:
        C0464d.T(C0128j.f1285d, r82, r74);
        J r23 = this.f5699c;
        B5.e r32 = this.f5700d;
        t.b(this.f5698b, r23, r32, r82, 0);
        r82.p(true);
    L31:
        return C1514n.f14137a;
    L27:
        if (kotlin.jvm.internal.l.c(r82.I(), Integer.valueOf(r04)) == true) goto L29;
    L23:
        r82.f0();
        goto L24
    L18:
        if (r12 != C0480l.f6456a) goto L20;
    L12:
        if (r82.z() == false) goto L15;
        r82.N();
        goto L31
    }
}
