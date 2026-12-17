package B;

import C.C0102d;
import S.C0459a0;
import x.EnumC1865P;

/* loaded from: classes.dex */
public final class B extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E f268b;

    public /* synthetic */ B(E r12, int r22) {
        this.f267a = r22;
        this.f268b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f267a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        C0102d r02 = this.f268b.f275t.f832a;
        return Float.valueOf(C.S.a(r02.k(), r02.l()));
    L6:
        C0102d r03 = this.f268b.f275t.f832a;
        long r12 = r03.j() * r03.n();
        return Float.valueOf(D5.b.N(((C0459a0) r03.f754c.f725e).f() * r03.n()) + r12);
    L8:
        E r04 = this.f268b;
        C0102d r13 = r04.f275t.f832a;
        if (r13.k().f709e != EnumC1865P.f16471a) goto L12;
        long r14 = r13.k().a() & 4294967295L;
    L11:
        int r15 = (int) r14;
        C0102d r05 = r04.f275t.f832a;
        return Float.valueOf(r15 - ((-r05.k().f710f) + r05.k().f708d));
    L12:
        r14 = r13.k().a() >> 32;
        goto L11
    }
}
