package P;

import A.AbstractC0014h;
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
public final class A extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f4766a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A.h0 f4767b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0.a f4768c;

    public A(float r12, A.h0 r22, long r32, a0.a r52, long r6) {
        this.f4766a = r12;
        this.f4767b = r22;
        this.f4768c = r52;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r13) {
        C0488p r122 = (C0488p) r12;
        if ((((Number) r13).intValue() & 3) == 2) goto L5;
    L8:
        C1003n r132 = C1003n.f11167a;
        InterfaceC1006q r02 = androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.c.b(0.0f, this.f4766a, 1), this.f4767b);
        C0444z r14 = C0444z.f5529b;
        int r32 = r122.f6496P;
        InterfaceC0473h0 r42 = r122.m();
        InterfaceC1006q r03 = AbstractC0990a.d(r122, r02);
        InterfaceC0129k.g.getClass();
        C0127i r52 = C0128j.f1283b;
        r122.W();
        if (r122.f6495O == false) goto L11;
        r122.l(r52);
    L12:
        C0126h r6 = C0128j.f1287f;
        C0464d.T(r6, r122, r14);
        C0126h r15 = C0128j.f1286e;
        C0464d.T(r15, r122, r42);
        C0126h r43 = C0128j.g;
        if (r122.f6495O == false) goto L15;
    L16:
        f5.f.w(r32, r122, r32, r43);
    L17:
        C0126h r33 = C0128j.f1285d;
        C0464d.T(r33, r122, r03);
        r122.T(-1293169671);
        r122.p(false);
        InterfaceC1006q r133 = androidx.compose.foundation.layout.b.i(androidx.compose.ui.layout.a.c(r132, "label"), F.f4820a, 0);
        A.n0 r7 = A.l0.b(AbstractC0014h.f131a, C0991b.f11150p, r122, 54);
        int r8 = r122.f6496P;
        InterfaceC0473h0 r9 = r122.m();
        InterfaceC1006q r134 = AbstractC0990a.d(r122, r133);
        r122.W();
        if (r122.f6495O == false) goto L20;
        r122.l(r52);
    L21:
        C0464d.T(r6, r122, r7);
        C0464d.T(r15, r122, r9);
        if (r122.f6495O == false) goto L24;
    L25:
        f5.f.w(r8, r122, r8, r43);
    L26:
        C0464d.T(r33, r122, r134);
        this.f4768c.invoke(r122, 0);
        r122.p(true);
        r122.T(-1293135324);
        r122.p(false);
        r122.p(true);
    L28:
        return C1514n.f14137a;
    L24:
        if (kotlin.jvm.internal.l.c(r122.I(), Integer.valueOf(r8)) == true) goto L26;
    L20:
        r122.f0();
        goto L21
    L15:
        if (kotlin.jvm.internal.l.c(r122.I(), Integer.valueOf(r32)) == true) goto L17;
    L11:
        r122.f0();
        goto L12
    L5:
        if (r122.z() == false) goto L8;
        r122.N();
        goto L28
    }
}
