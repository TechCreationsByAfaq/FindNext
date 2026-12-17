package r1;

import android.view.WindowInsets;
import j1.C1226c;

/* loaded from: classes.dex */
public class j0 extends l0 {

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f15330c;

    public j0() {
        this.f15330c = o0.f.b();
    }

    @Override // r1.l0
    public u0 b() {
        a();
        u0 r02 = u0.c(null, o0.f.c(this.f15330c));
        C1226c[] r12 = this.f15333b;
        r02.f15355a.q(r12);
        return r02;
    }

    @Override // r1.l0
    public void d(C1226c r22) {
        o0.f.w(this.f15330c, r22.d());
    }

    @Override // r1.l0
    public void e(C1226c r22) {
        o0.f.q(this.f15330c, r22.d());
    }

    @Override // r1.l0
    public void f(C1226c r22) {
        o0.f.t(this.f15330c, r22.d());
    }

    @Override // r1.l0
    public void g(C1226c r22) {
        o0.f.k(this.f15330c, r22.d());
    }

    @Override // r1.l0
    public void h(C1226c r22) {
        o0.f.y(this.f15330c, r22.d());
    }

    public j0(u0 r12) {
        super(r12);
        WindowInsets r13 = r12.b();
        if (r13 == null) goto L5;
        WindowInsets.Builder r14 = i0.e(r13);
    L6:
        this.f15330c = r14;
        return;
    L5:
        r14 = o0.f.b();
        goto L6
    }
}
