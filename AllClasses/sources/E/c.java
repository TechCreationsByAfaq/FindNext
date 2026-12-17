package E;

import B.J;
import D4.k;
import K0.g;
import K0.r;
import K0.t;
import K0.u;
import v.C1790A;
import z.j;

/* loaded from: classes.dex */
public final class c extends C1790A {
    public boolean M;
    public B5.c N;

    /* renamed from: O, reason: collision with root package name */
    public final J f1697O;

    public c(boolean r8, j r9, boolean r10, g r11, B5.c r12) {
        super(r9, null, r10, null, r11, new k(1, r12, r8));
        this.M = r8;
        this.N = r12;
        this.f1697O = new J(this, 13);
    }

    @Override // v.C1790A
    public final void x0(K0.j r52) {
        if (this.M == false) goto L5;
        L0.a r02 = L0.a.f3512a;
    L6:
        I5.j[] r12 = t.f3427a;
        u r13 = r.f3396B;
        I5.j r22 = t.f3427a[22];
        r13.a(r52, r02);
        return;
    L5:
        r02 = L0.a.f3513b;
        goto L6
    }
}
