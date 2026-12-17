package G;

import A.AbstractC0019m;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C0991b;
import e0.InterfaceC1006q;
import o5.C1514n;

/* renamed from: G.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0227a extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2413a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f2414b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2415c;

    public /* synthetic */ C0227a(Object r12, int r22, long r32) {
        this.f2413a = r22;
        this.f2414b = r32;
        this.f2415c = r12;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r11, Object r12) {
        switch(this.f2413a) {
            case 0: goto L13;
            default: goto L4;
        };
    L4:
        C0488p r112 = (C0488p) r11;
        if ((((Number) r12).intValue() & 3) == 2) goto L7;
    L10:
        Q.t.c(this.f2414b, (B5.e) this.f2415c, r112, 0);
    L12:
        return C1514n.f14137a;
    L7:
        if (r112.z() == false) goto L10;
        r112.N();
        goto L12
    L13:
        C0488p r113 = (C0488p) r11;
        if ((((Number) r12).intValue() & 3) == 2) goto L16;
    L19:
        long r22 = this.f2414b;
        if (r22 == 9205357640488583168L) goto L31;
        r113.T(1828881000);
        float r52 = Float.intBitsToFloat((int) (r22 >> 32));
        float r6 = Float.intBitsToFloat((int) (r22 & 4294967295L));
        InterfaceC1006q r122 = androidx.compose.foundation.layout.c.h((InterfaceC1006q) this.f2415c, r52, r6, 0.0f, 0.0f, 12);
        B0.F r13 = AbstractC0019m.e(C0991b.f11141b, false);
        int r23 = r113.f6496P;
        InterfaceC0473h0 r32 = r113.m();
        InterfaceC1006q r123 = AbstractC0990a.d(r113, r122);
        InterfaceC0129k.g.getClass();
        C0127i r42 = C0128j.f1283b;
        r113.W();
        if (r113.f6495O == false) goto L24;
        r113.l(r42);
    L25:
        C0464d.T(C0128j.f1287f, r113, r13);
        C0464d.T(C0128j.f1286e, r113, r32);
        C0126h r14 = C0128j.g;
        if (r113.f6495O == false) goto L28;
    L29:
        f5.f.w(r23, r113, r23, r14);
    L30:
        C0464d.T(C0128j.f1285d, r113, r123);
        AbstractC0235g.b(null, r113, 0, 1);
        r113.p(true);
        r113.p(false);
    L33:
        return C1514n.f14137a;
    L28:
        if (kotlin.jvm.internal.l.c(r113.I(), Integer.valueOf(r23)) == true) goto L30;
    L24:
        r113.f0();
        goto L25
    L31:
        r113.T(1829217412);
        AbstractC0235g.b((InterfaceC1006q) this.f2415c, r113, 0, 0);
        r113.p(false);
        goto L33
    L16:
        if (r113.z() == false) goto L19;
        r113.N();
        goto L33
    }
}
