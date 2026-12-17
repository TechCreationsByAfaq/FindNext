package v;

import B0.InterfaceC0066p;
import D0.AbstractC0124f;
import e0.AbstractC1005p;
import i0.C1180c;

/* loaded from: classes.dex */
public final class P extends AbstractC1005p implements D0.t0 {

    /* renamed from: t, reason: collision with root package name */
    public static final j0 f15942t = null;

    /* renamed from: s, reason: collision with root package name */
    public C1180c f15943s;

    static {
        f15942t = new j0(6);
    }

    @Override // D0.t0
    public final Object o() {
        return f15942t;
    }

    public final void u0(InterfaceC0066p r22) {
        this.f15943s.invoke(r22);
        P r02 = (P) AbstractC0124f.k(this);
        if (r02 == null) goto L6;
        r02.u0(r22);
        return;
    }
}
