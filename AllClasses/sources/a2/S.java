package a2;

import A.AbstractC0014h;
import A.AbstractC0025t;
import A.AbstractC0028w;
import A.C0027v;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0480l;
import S.C0488p;
import S.InterfaceC0473h0;
import d.C0966h;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.List;
import o5.C1514n;
import p5.AbstractC1546l;
import r0.C1628f;

/* loaded from: classes.dex */
public final class S implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8015a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8016b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8017c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8018d;

    public /* synthetic */ S(Object r12, Object r22, Object r32, int r42) {
        this.f8015a = r42;
        this.f8016b = r12;
        this.f8017c = r22;
        this.f8018d = r32;
    }

    @Override // B5.e
    public final Object invoke(Object r24, Object r25) {
        switch(this.f8015a) {
            case 0: goto L27;
            default: goto L4;
        };
    L4:
        C0488p r12 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L7;
    L10:
        C1003n r22 = C1003n.f11167a;
        C0027v r32 = AbstractC0025t.a(AbstractC0014h.f133c, C0991b.f11152r, r12, 0);
        int r42 = r12.f6496P;
        InterfaceC0473h0 r52 = r12.m();
        InterfaceC1006q r6 = AbstractC0990a.d(r12, r22);
        InterfaceC0129k.g.getClass();
        C0127i r7 = C0128j.f1283b;
        r12.W();
        if (r12.f6495O == false) goto L13;
        r12.l(r7);
    L14:
        C0464d.T(C0128j.f1287f, r12, r32);
        C0464d.T(C0128j.f1286e, r12, r52);
        C0126h r33 = C0128j.g;
        if (r12.f6495O == false) goto L17;
    L18:
        f5.f.w(r42, r12, r42, r33);
    L19:
        C0464d.T(C0128j.f1285d, r12, r6);
        List r34 = AbstractC1546l.e0(new String[]{"Blue", "Orange", "Purple", "Red", "Teal"});
        InterfaceC1006q r23 = K0.k.a(r22, false, E.a.f1696a);
        N1 r13 = (N1) this.f8017c;
        A.M.a(r23, null, null, 0, 0, null, a0.f.b(-1838175786, new C0631t1(r13, (B5.c) this.f8018d, r34, 2), r12), r12, 1572870, 62);
        r12.T(643478747);
        C0966h r26 = (C0966h) this.f8016b;
        boolean r35 = r12.h(r26);
        Object r43 = r12.I();
        if (r35 == false) goto L22;
    L23:
        r43 = new J5.n(r26, 2);
        r12.c0(r43);
    L24:
        r12.p(false);
        P.E0.i((B5.a) r43, null, false, null, null, null, a0.f.b(1638350334, new O(r13, 3), r12), r12, 805306368, 510);
        r12.p(true);
    L26:
        return C1514n.f14137a;
    L22:
        if (r43 != C0480l.f6456a) goto L24;
    L17:
        if (kotlin.jvm.internal.l.c(r12.I(), Integer.valueOf(r42)) == true) goto L19;
    L13:
        r12.f0();
        goto L14
    L7:
        if (r12.z() == false) goto L10;
        r12.N();
        goto L26
    L27:
        C0488p r14 = (C0488p) r24;
        if ((((Number) r25).intValue() & 3) == 2) goto L30;
    L33:
        InterfaceC1006q r27 = androidx.compose.foundation.layout.b.h(C1003n.f11167a, 16);
        A.n0 r36 = A.l0.b(AbstractC0014h.g(12), C0991b.f11150p, r14, 54);
        int r44 = r14.f6496P;
        InterfaceC0473h0 r53 = r14.m();
        InterfaceC1006q r28 = AbstractC0990a.d(r14, r27);
        InterfaceC0129k.g.getClass();
        C0127i r62 = C0128j.f1283b;
        r14.W();
        if (r14.f6495O == false) goto L36;
        r14.l(r62);
    L37:
        C0464d.T(C0128j.f1287f, r14, r36);
        C0464d.T(C0128j.f1286e, r14, r53);
        C0126h r37 = C0128j.g;
        if (r14.f6495O == false) goto L40;
    L41:
        f5.f.w(r44, r14, r44, r37);
    L42:
        C0464d.T(C0128j.f1285d, r14, r28);
        P.Z.a((C1628f) this.f8016b, null, null, X0.f8099a, r14, 3120, 4);
        P.r1.b((String) this.f8017c, AbstractC0028w.x(1.0f), X0.f8100b, 0, R0.k.f6248f, 0, null, 0, 0, false, 0, 0, null, r14, 196992, 0, 131032);
        r14.T(-1502556218);
        String r38 = (String) this.f8018d;
        if (r38 == null) goto L46;
        X0.a(r38, null, r14, 0, 2);
    L46:
        r14.p(false);
        r14.p(true);
    L48:
        return C1514n.f14137a;
    L40:
        if (kotlin.jvm.internal.l.c(r14.I(), Integer.valueOf(r44)) == true) goto L42;
    L36:
        r14.f0();
        goto L37
    L30:
        if (r14.z() == false) goto L33;
        r14.N();
        goto L48
    }
}
