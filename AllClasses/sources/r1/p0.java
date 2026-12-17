package r1;

import android.view.WindowInsets;
import j1.C1226c;

/* loaded from: classes.dex */
public class p0 extends o0 {

    /* renamed from: n, reason: collision with root package name */
    public C1226c f15343n;

    /* renamed from: o, reason: collision with root package name */
    public C1226c f15344o;

    /* renamed from: p, reason: collision with root package name */
    public C1226c f15345p;

    public p0(u0 r12, WindowInsets r22) {
        super(r12, r22);
        this.f15343n = null;
        this.f15344o = null;
        this.f15345p = null;
    }

    @Override // r1.r0
    public C1226c h() {
        if (this.f15344o != null) goto L6;
        this.f15344o = C1226c.c(i0.l(this.f15338c));
    L6:
        return this.f15344o;
    }

    @Override // r1.r0
    public C1226c j() {
        if (this.f15343n != null) goto L6;
        this.f15343n = C1226c.c(i0.n(this.f15338c));
    L6:
        return this.f15343n;
    }

    @Override // r1.r0
    public C1226c l() {
        if (this.f15345p != null) goto L6;
        this.f15345p = C1226c.c(i0.b(this.f15338c));
    L6:
        return this.f15345p;
    }

    @Override // r1.m0, r1.r0
    public u0 m(int r22, int r32, int r42, int r52) {
        return u0.c(null, i0.f(this.f15338c, r22, r32, r42, r52));
    }

    @Override // r1.n0, r1.r0
    public void s(C1226c r12) {
    }
}
