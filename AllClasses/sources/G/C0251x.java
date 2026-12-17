package G;

import B.C0045n;
import B0.InterfaceC0066p;
import E0.p1;
import E0.q1;
import S.C0467e0;
import k0.C1244d;
import o5.C1514n;

/* renamed from: G.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0251x extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f2667a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2668b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p1 f2669c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K.O f2670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S0.B f2671e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S0.v f2672f;

    public C0251x(W r12, boolean r22, p1 r32, K.O r42, S0.B r52, S0.v r6) {
        this.f2667a = r12;
        this.f2668b = r22;
        this.f2669c = r32;
        this.f2670d = r42;
        this.f2671e = r52;
        this.f2672f = r6;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r10) {
        InterfaceC0066p r102 = (InterfaceC0066p) r10;
        W r02 = this.f2667a;
        r02.f2387h = r102;
        y0 r12 = r02.d();
        if (r12 == null) goto L7;
        r12.f2686b = r102;
    L7:
        if (this.f2668b == false) goto L37;
        M r103 = r02.a();
        M r13 = M.f2361b;
        S0.B r32 = this.f2671e;
        K.O r22 = this.f2670d;
        C0467e0 r42 = r02.f2393o;
        if (r103 != r13) goto L18;
        if (((Boolean) r02.f2390l.getValue()).booleanValue() == true) goto L13;
    L15:
        r22.k();
    L16:
        Boolean r104 = Boolean.valueOf(K2.h.F(r22, true));
        r02.f2391m.setValue(r104);
        Boolean r105 = Boolean.valueOf(K2.h.F(r22, false));
        r02.f2392n.setValue(r105);
        r42.setValue(Boolean.valueOf(M0.I.b(r32.f6626b)));
    L20:
        S0.v r43 = this.f2672f;
        T.q(r02, r32, r43);
        y0 r106 = r02.d();
        if (r106 == null) goto L37;
        S0.I r14 = r02.f2385e;
        if (r14 == null) goto L37;
        if (r02.b() == false) goto L37;
        InterfaceC0066p r03 = r106.f2686b;
        if (r03 == null) goto L37;
        if (r03.E() == false) goto L37;
        InterfaceC0066p r23 = r106.f2687c;
        if (r23 == null) goto L37;
        C0045n r6 = new C0045n(r03, 13);
        C1244d r7 = D5.b.T(r03);
        C1244d r8 = r03.m(r23, false);
        if (kotlin.jvm.internal.l.c((S0.I) r14.f6652a.f6629b.get(), r14) == false) goto L37;
        M0.G r52 = r106.f2685a;
        r14.f6653b.f(r32, r43, r52, r6, r7, r8);
        goto L37
    L13:
        if (((q1) this.f2669c).a() == false) goto L15;
        r22.o();
        goto L16
    L18:
        if (r02.a() != M.f2362c) goto L20;
        r42.setValue(Boolean.valueOf(K2.h.F(r22, true)));
    L37:
        return C1514n.f14137a;
    }
}
