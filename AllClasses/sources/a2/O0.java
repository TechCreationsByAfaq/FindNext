package a2;

import A.AbstractC0014h;
import A.AbstractC0025t;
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

/* loaded from: classes.dex */
public final class O0 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7925a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7926b;

    public /* synthetic */ O0(Object r12, int r22) {
        this.f7925a = r22;
        this.f7926b = r12;
    }

    @Override // B5.e
    public final Object invoke(Object r24, Object r25) {
        switch(this.f7925a) {
            case 0: goto L22;
            case 1: goto L13;
            default: goto L4;
        };
    L4:
        C0488p r19 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L7;
    L10:
        P.r1.b(S0.r.u(new StringBuilder("Remove "), ((C0598l) this.f7926b).f8399b, "?"), null, 0, 0, null, 0, null, 0, 0, false, 0, 0, null, r19, 0, 0, 131070);
    L12:
        return C1514n.f14137a;
    L7:
        if (r19.z() == false) goto L10;
        r19.N();
        goto L12
    L13:
        C0488p r192 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L16;
    L19:
        P.r1.b(f5.f.s("+", ((O1) this.f7926b).f7929c, "    "), null, X0.f8099a, 0, null, 0, null, 0, 0, false, 0, 0, null, r192, 384, 0, 131066);
    L21:
        return C1514n.f14137a;
    L16:
        if (r192.z() == false) goto L19;
        r192.N();
        goto L21
    L22:
        C0488p r12 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L25;
    L28:
        InterfaceC1006q r22 = androidx.compose.foundation.layout.b.h(C1003n.f11167a, 14);
        C0027v r32 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11152r, r12, 0);
        int r42 = r12.f6496P;
        InterfaceC0473h0 r52 = r12.m();
        InterfaceC1006q r23 = AbstractC0990a.d(r12, r22);
        InterfaceC0129k.g.getClass();
        C0127i r6 = C0128j.f1283b;
        r12.W();
        if (r12.f6495O == false) goto L31;
        r12.l(r6);
    L32:
        C0464d.T(C0128j.f1287f, r12, r32);
        C0464d.T(C0128j.f1286e, r12, r52);
        C0126h r33 = C0128j.g;
        if (r12.f6495O == false) goto L35;
    L36:
        f5.f.w(r42, r12, r42, r33);
    L37:
        C0464d.T(C0128j.f1285d, r12, r23);
        ((a0.a) this.f7926b).invoke(C0029x.f217a, r12, 6);
        r12.p(true);
    L39:
        return C1514n.f14137a;
    L35:
        if (kotlin.jvm.internal.l.c(r12.I(), Integer.valueOf(r42)) == true) goto L37;
    L31:
        r12.f0();
        goto L32
    L25:
        if (r12.z() == false) goto L28;
        r12.N();
        goto L39
    }
}
