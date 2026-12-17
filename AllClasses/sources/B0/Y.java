package B0;

import o5.C1514n;

/* loaded from: classes.dex */
public final class Y extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f443a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f444b;

    public /* synthetic */ Y(Z r12, int r22) {
        this.f443a = r22;
        this.f444b = r12;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        switch(this.f443a) {
            case 0: goto L14;
            case 1: goto L12;
            default: goto L4;
        };
    L4:
        D0.F r43 = (D0.F) r42;
        Z r53 = (Z) r52;
        B r54 = r43.f1054D;
        Z r02 = this.f444b;
        if (r54 != null) goto L7;
        r54 = new B(r43, r02.f445a);
        r43.f1054D = r54;
    L7:
        r02.f446b = r54;
        r02.a().b();
        B r44 = r02.a();
        c0 r55 = r44.f398c;
        c0 r03 = r02.f445a;
        if (r55 == r03) goto L11;
        r44.f398c = r03;
        r44.c(false);
        D0.F.T(r44.f396a, false, 7);
    L11:
        return C1514n.f14137a;
    L12:
        B r04 = this.f444b.a();
        ((D0.F) r42).Y(new C0074y(r04, (B5.e) r52, r04.f411u));
        return C1514n.f14137a;
    L14:
        D0.F r45 = (D0.F) r42;
        this.f444b.a().f397b = (S.r) r52;
        return C1514n.f14137a;
    }
}
