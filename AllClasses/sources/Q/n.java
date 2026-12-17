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
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;
import u.c0;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f5701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f5702b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f5703c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.e f5704d;

    public n(c0 r12, long r22, J r42, B5.e r52) {
        this.f5701a = r12;
        this.f5702b = r22;
        this.f5703c = r42;
        this.f5704d = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r7, Object r8) {
        C0488p r72 = (C0488p) r7;
        if ((((Number) r8).intValue() & 3) == 2) goto L5;
    L8:
        C1003n r82 = C1003n.f11167a;
        c0 r02 = this.f5701a;
        boolean r12 = r72.f(r02);
        Object r22 = r72.I();
        if (r12 == false) goto L11;
    L12:
        r22 = new l(r02, 1);
        r72.c0(r22);
    L13:
        InterfaceC1006q r83 = androidx.compose.ui.graphics.a.a(r82, (B5.c) r22);
        F r03 = AbstractC0019m.e(C0991b.f11140a, false);
        int r13 = r72.f6496P;
        InterfaceC0473h0 r23 = r72.m();
        InterfaceC1006q r84 = AbstractC0990a.d(r72, r83);
        InterfaceC0129k.g.getClass();
        C0127i r32 = C0128j.f1283b;
        r72.W();
        if (r72.f6495O == false) goto L16;
        r72.l(r32);
    L17:
        C0464d.T(C0128j.f1287f, r72, r03);
        C0464d.T(C0128j.f1286e, r72, r23);
        C0126h r04 = C0128j.g;
        if (r72.f6495O == false) goto L20;
    L21:
        f5.f.w(r13, r72, r13, r04);
    L22:
        C0464d.T(C0128j.f1285d, r72, r84);
        J r24 = this.f5703c;
        B5.e r33 = this.f5704d;
        t.b(this.f5702b, r24, r33, r72, 0);
        r72.p(true);
    L24:
        return C1514n.f14137a;
    L20:
        if (kotlin.jvm.internal.l.c(r72.I(), Integer.valueOf(r13)) == true) goto L22;
    L16:
        r72.f0();
        goto L17
    L11:
        if (r22 != C0480l.f6456a) goto L13;
    L5:
        if (r72.z() == false) goto L8;
        r72.N();
        goto L24
    }
}
