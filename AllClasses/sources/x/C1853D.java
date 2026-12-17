package x;

import D0.AbstractC0124f;
import o5.C1514n;
import u.C1770x;

/* renamed from: x.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1853D extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16394a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1888k0 f16395b;

    public /* synthetic */ C1853D(C1888k0 r12, int r22) {
        this.f16394a = r22;
        this.f16395b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f16394a) {
            case 0: goto L16;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        S.R0 r02 = E0.A0.f1706f;
        C1888k0 r12 = this.f16395b;
        r12.f16584G.f10032b = new C1770x(new C2.f((Y0.b) AbstractC0124f.i(r12, r02)));
        return C1514n.f14137a;
    L6:
        C1903s0 r03 = this.f16395b.f16585H;
        if (r03.f16642a.b() == true) goto L13;
        v.m0 r04 = r03.f16643b;
        boolean r13 = false;
        if (r04 == null) goto L11;
        boolean r05 = r04.b();
    L12:
        if (r05 == true) goto L13;
    L15:
        return Boolean.valueOf(!r13);
    L11:
        r05 = false;
    L13:
        r13 = true;
        goto L15
    L16:
        N5.c r06 = this.f16395b.f16593y;
        if (r06 == null) goto L20;
        r06.g(C1899q.f16631a);
    L20:
        return C1514n.f14137a;
    }
}
