package r1;

import android.view.View;
import android.view.WindowInsets;
import j1.C1226c;

/* loaded from: classes.dex */
public final class q0 extends p0 {

    /* renamed from: q, reason: collision with root package name */
    public static final u0 f15346q = null;

    static {
        f15346q = u0.c(null, N0.h.f());
    }

    public q0(u0 r12, WindowInsets r22) {
        super(r12, r22);
    }

    @Override // r1.m0, r1.r0
    public C1226c f(int r22) {
        return C1226c.c(N0.h.d(this.f15338c, t0.a(r22)));
    }

    @Override // r1.m0, r1.r0
    public C1226c g(int r22) {
        return C1226c.c(N0.h.y(this.f15338c, t0.a(r22)));
    }

    @Override // r1.m0, r1.r0
    public boolean p(int r22) {
        return N0.h.v(this.f15338c, t0.a(r22));
    }

    @Override // r1.m0, r1.r0
    public final void d(View r12) {
    }
}
