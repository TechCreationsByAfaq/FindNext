package r1;

import android.view.WindowInsets;
import j1.C1226c;

/* loaded from: classes.dex */
public class n0 extends m0 {

    /* renamed from: m, reason: collision with root package name */
    public C1226c f15342m;

    public n0(u0 r12, WindowInsets r22) {
        super(r12, r22);
        this.f15342m = null;
    }

    @Override // r1.r0
    public u0 b() {
        return u0.c(null, this.f15338c.consumeStableInsets());
    }

    @Override // r1.r0
    public u0 c() {
        return u0.c(null, this.f15338c.consumeSystemWindowInsets());
    }

    @Override // r1.r0
    public final C1226c i() {
        if (this.f15342m != null) goto L6;
        WindowInsets r02 = this.f15338c;
        this.f15342m = C1226c.b(r02.getStableInsetLeft(), r02.getStableInsetTop(), r02.getStableInsetRight(), r02.getStableInsetBottom());
    L6:
        return this.f15342m;
    }

    @Override // r1.r0
    public boolean n() {
        return this.f15338c.isConsumed();
    }

    @Override // r1.r0
    public void s(C1226c r12) {
        this.f15342m = r12;
    }
}
