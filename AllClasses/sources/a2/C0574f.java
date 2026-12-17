package a2;

import A.AbstractC0014h;
import A.AbstractC0025t;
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
import java.util.Iterator;
import o5.C1514n;
import r0.C1628f;

/* renamed from: a2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0574f implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8277a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8278b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8279c;

    public /* synthetic */ C0574f(int r12, Object r22, Object r32) {
        this.f8277a = r12;
        this.f8278b = r22;
        this.f8279c = r32;
    }

    @Override // B5.e
    public final Object invoke(Object r9, Object r10) {
        switch(this.f8277a) {
            case 0: goto L29;
            case 1: goto L20;
            default: goto L4;
        };
    L4:
        C0488p r92 = (C0488p) r9;
        if ((((Number) r10).intValue() & 3) != 2) goto L11;
        if (r92.z() == false) goto L11;
        r92.N();
    L19:
        return C1514n.f14137a;
    L11:
        if (((Boolean) ((S.X) this.f8278b).getValue()).booleanValue() == false) goto L14;
        String r102 = "Refreshing location…";
    L17:
        X0.a(r102, androidx.compose.foundation.layout.b.i(C1003n.f11167a, 10, 4), r92, 48, 0);
        goto L19
    L14:
        if (((Boolean) ((S.X) this.f8279c).getValue()).booleanValue() == false) goto L16;
        r102 = "Showing your last location";
        goto L17
    L16:
        r102 = "Approximate location";
        goto L17
    L20:
        C0488p r52 = (C0488p) r9;
        if ((((Number) r10).intValue() & 3) == 2) goto L23;
    L26:
        P.Z.a((C1628f) this.f8278b, (String) this.f8279c, null, 0, r52, 0, 12);
    L28:
        return C1514n.f14137a;
    L23:
        if (r52.z() == false) goto L26;
        r52.N();
        goto L28
    L29:
        C0488p r93 = (C0488p) r9;
        if ((((Number) r10).intValue() & 3) == 2) goto L32;
    L35:
        float r02 = 5;
        InterfaceC1006q r103 = androidx.compose.foundation.layout.b.h(K0.k.a(w3.b.e(C1003n.f11167a, w3.b.d(r93)), false, E.a.f1696a), r02);
        C0027v r03 = AbstractC0025t.a(AbstractC0014h.g(r02), C0991b.f11152r, r93, 6);
        int r12 = r93.f6496P;
        InterfaceC0473h0 r22 = r93.m();
        InterfaceC1006q r104 = AbstractC0990a.d(r93, r103);
        InterfaceC0129k.g.getClass();
        C0127i r32 = C0128j.f1283b;
        r93.W();
        if (r93.f6495O == false) goto L38;
        r93.l(r32);
    L39:
        C0464d.T(C0128j.f1287f, r93, r03);
        C0464d.T(C0128j.f1286e, r93, r22);
        C0126h r04 = C0128j.g;
        if (r93.f6495O == false) goto L42;
    L43:
        f5.f.w(r12, r93, r12, r04);
    L44:
        C0464d.T(C0128j.f1285d, r93, r104);
        r93.T(-1544067116);
        Iterator r105 = AbstractC0590j.f8351a.iterator();
    L45:
        boolean r13 = true;
        if (r105.hasNext() == false) goto L52;
        c3 r05 = (c3) r105.next();
        if (((c3) this.f8278b) == r05) goto L51;
        r13 = false;
    L51:
        AbstractC0590j.c(r05, r13, true, androidx.compose.foundation.layout.c.f8990a, (B5.c) this.f8279c, r93, 3456);
        goto L45
    L52:
        r93.p(false);
        r93.p(true);
    L54:
        return C1514n.f14137a;
    L42:
        if (kotlin.jvm.internal.l.c(r93.I(), Integer.valueOf(r12)) == true) goto L44;
    L38:
        r93.f0();
        goto L39
    L32:
        if (r93.z() == false) goto L35;
        r93.N();
        goto L54
    }
}
