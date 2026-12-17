package G;

import B0.InterfaceC0066p;
import D0.C0126h;
import D0.C0127i;
import D0.C0128j;
import D0.InterfaceC0129k;
import S.C0464d;
import S.C0488p;
import S.InterfaceC0473h0;
import e0.AbstractC0990a;
import e0.C1003n;
import e0.InterfaceC1006q;
import o5.C1514n;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K.O f2585a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f2586b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f2587c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.m f2588d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S0.B f2589e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S0.v f2590f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Y0.b f2591l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2592m;

    /* JADX WARN: Multi-variable type inference failed */
    public r(K.O r12, W r22, boolean r32, B5.c r42, S0.B r52, S0.v r6, Y0.b r7, int r8) {
        this.f2585a = r12;
        this.f2586b = r22;
        this.f2587c = r32;
        this.f2588d = (kotlin.jvm.internal.m) r42;
        this.f2589e = r52;
        this.f2590f = r6;
        this.f2591l = r7;
        this.f2592m = r8;
        super(2);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [B5.c, kotlin.jvm.internal.m] */
    @Override // B5.e
    public final Object invoke(Object r9, Object r10) {
        C0488p r92 = (C0488p) r9;
        if ((((Number) r10).intValue() & 3) == 2) goto L5;
    L8:
        S0.B r32 = this.f2589e;
        S0.v r42 = this.f2590f;
        W r7 = this.f2586b;
        C0245q r102 = new C0245q(r7, this.f2588d, r32, r42, this.f2591l, this.f2592m);
        C1003n r02 = C1003n.f11167a;
        int r12 = r92.f6496P;
        InterfaceC0473h0 r22 = r92.m();
        InterfaceC1006q r03 = AbstractC0990a.d(r92, r02);
        InterfaceC0129k.g.getClass();
        C0127i r33 = C0128j.f1283b;
        r92.W();
        if (r92.f6495O == false) goto L11;
        r92.l(r33);
    L12:
        C0464d.T(C0128j.f1287f, r92, r102);
        C0464d.T(C0128j.f1286e, r92, r22);
        C0126h r103 = C0128j.g;
        if (r92.f6495O == false) goto L15;
    L16:
        f5.f.w(r12, r92, r12, r103);
    L17:
        C0464d.T(C0128j.f1285d, r92, r03);
        boolean r104 = true;
        r92.p(true);
        M r04 = r7.a();
        M r13 = M.f2360a;
        boolean r23 = this.f2587c;
        if (r04 != r13) goto L20;
    L25:
        r104 = false;
    L26:
        K.O r05 = this.f2585a;
        T.f(r05, r104, r92, 0);
        if (r7.a() != M.f2362c) goto L30;
        if (r23 == false) goto L30;
        r92.T(-2032274);
        T.e(r05, r92, 0);
        r92.p(false);
    L32:
        return C1514n.f14137a;
    L30:
        r92.T(-1955394);
        r92.p(false);
        goto L32
    L20:
        if (r7.c() == null) goto L25;
        InterfaceC0066p r06 = r7.c();
        kotlin.jvm.internal.l.d(r06);
        if (r06.E() == false) goto L25;
        if (r23 == false) goto L25;
    L15:
        if (kotlin.jvm.internal.l.c(r92.I(), Integer.valueOf(r12)) == true) goto L17;
    L11:
        r92.f0();
        goto L12
    L5:
        if (r92.z() == false) goto L8;
        r92.N();
        goto L32
    }
}
