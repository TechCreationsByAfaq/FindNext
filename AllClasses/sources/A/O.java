package A;

import r.C1599h;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public B0.E f47a;

    /* renamed from: b, reason: collision with root package name */
    public B0.O f48b;

    /* renamed from: c, reason: collision with root package name */
    public B0.E f49c;

    /* renamed from: d, reason: collision with root package name */
    public B0.O f50d;

    /* renamed from: e, reason: collision with root package name */
    public C1599h f51e;

    /* renamed from: f, reason: collision with root package name */
    public C1599h f52f;

    public final C1599h a(int r52, int r6, boolean r7) {
        int r12 = AbstractC1756i.e(2);
        if (r12 != 0) goto L5;
        return null;
    L5:
        if (r12 == 1) goto L21;
        if (r12 != 2) goto L8;
        if (r7 == true) goto L19;
        return null;
    L19:
        return this.f51e;
    L8:
        if (r12 != 3) goto L16;
        if (r7 == false) goto L12;
        return this.f51e;
    L12:
        if ((r52 + 1) < 0) goto L23;
        if (r6 >= 0) goto L25;
        return null;
    L25:
        return this.f52f;
    L23:
        return null;
    L16:
        throw new I0.f();
    L21:
        return null;
    }

    public final void b(B0.E r52, B0.E r6, long r7) {
        long r72 = AbstractC0005b.d(1, r7);
        if (r52 == null) goto L9;
        int r12 = Y0.a.g(r72);
        C0031z r22 = M.f43a;
        int r13 = r52.R(r12);
        this.f51e = new C1599h(C1599h.a(r13, r52.U(r13)));
        if ((r52 instanceof B0.E) == false) goto L7;
        B0.E r53 = r52;
    L8:
        this.f47a = r53;
        this.f48b = null;
        goto L9
    L7:
        r53 = null;
    L9:
        if (r6 == null) goto L16;
        int r54 = Y0.a.g(r72);
        C0031z r73 = M.f43a;
        int r55 = r6.R(r54);
        this.f52f = new C1599h(C1599h.a(r55, r6.U(r55)));
        if ((r6 instanceof B0.E) == false) goto L13;
        B0.E r62 = r6;
    L14:
        this.f49c = r62;
        this.f50d = null;
        return;
    L13:
        r62 = null;
        goto L14
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L6;
        return true;
    L6:
        if ((r32 instanceof O) == true) goto L9;
        return false;
    L9:
        ((O) r32).getClass();
        return true;
    }

    public final int hashCode() {
        return AbstractC1756i.e(2) * 961;
    }

    public final String toString() {
        return f5.f.s("FlowLayoutOverflowState(type=", "Clip", ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)");
    }
}
