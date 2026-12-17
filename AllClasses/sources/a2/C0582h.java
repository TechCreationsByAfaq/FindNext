package a2;

import A.AbstractC0014h;
import A.AbstractC0028w;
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

/* renamed from: a2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0582h implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c3 f8314a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8315b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B5.c f8316c;

    public C0582h(c3 r12, boolean r22, B5.c r32) {
        this.f8314a = r12;
        this.f8315b = r22;
        this.f8316c = r32;
    }

    @Override // B5.e
    public final Object invoke(Object r9, Object r10) {
        C0488p r92 = (C0488p) r9;
        if ((((Number) r10).intValue() & 3) == 2) goto L5;
    L8:
        InterfaceC1006q r102 = androidx.compose.foundation.layout.b.h(K0.k.a(C1003n.f11167a, false, E.a.f1696a), 5);
        A.n0 r02 = A.l0.b(AbstractC0014h.f131a, C0991b.f11150p, r92, 48);
        int r12 = r92.f6496P;
        InterfaceC0473h0 r22 = r92.m();
        InterfaceC1006q r103 = AbstractC0990a.d(r92, r102);
        InterfaceC0129k.g.getClass();
        C0127i r32 = C0128j.f1283b;
        r92.W();
        if (r92.f6495O == false) goto L11;
        r92.l(r32);
    L12:
        C0464d.T(C0128j.f1287f, r92, r02);
        C0464d.T(C0128j.f1286e, r92, r22);
        C0126h r03 = C0128j.g;
        if (r92.f6495O == false) goto L15;
    L16:
        f5.f.w(r12, r92, r12, r03);
    L17:
        C0464d.T(C0128j.f1285d, r92, r103);
        r92.T(-562095984);
        Iterator r104 = AbstractC0590j.f8351a.iterator();
    L18:
        boolean r13 = true;
        if (r104.hasNext() == false) goto L31;
        c3 r04 = (c3) r104.next();
        if (this.f8314a == r04) goto L24;
        r13 = false;
    L24:
        boolean r23 = this.f8315b;
        if (r23 == false) goto L27;
    L29:
        float r33 = 1.0f;
    L30:
        AbstractC0590j.c(r04, r13, r23, AbstractC0028w.x(r33), this.f8316c, r92, 0);
        goto L18
    L27:
        if (r04 != c3.f8219f) goto L29;
        r33 = 1.22f;
        goto L30
    L31:
        r92.p(false);
        r92.p(true);
    L33:
        return C1514n.f14137a;
    L15:
        if (kotlin.jvm.internal.l.c(r92.I(), Integer.valueOf(r12)) == true) goto L17;
    L11:
        r92.f0();
        goto L12
    L5:
        if (r92.z() == false) goto L8;
        r92.N();
        goto L33
    }
}
