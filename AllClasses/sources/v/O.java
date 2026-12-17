package v;

import D0.AbstractC0124f;
import D0.InterfaceC0134p;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class O extends AbstractC1005p implements D0.t0, InterfaceC0134p {

    /* renamed from: u, reason: collision with root package name */
    public static final j0 f15939u = null;

    /* renamed from: s, reason: collision with root package name */
    public boolean f15940s;

    /* renamed from: t, reason: collision with root package name */
    public D0.d0 f15941t;

    static {
        f15939u = new j0(5);
    }

    @Override // D0.InterfaceC0134p
    public final void g0(D0.d0 r22) {
        this.f15941t = r22;
        if (this.f15940s == true) goto L6;
        return;
    L6:
        if (r22.D0().f11180r == false) goto L14;
        D0.d0 r23 = this.f15941t;
        if (r23 != null) goto L10;
        return;
    L10:
        if (r23.D0().f11180r == false) goto L19;
        P r24 = u0();
        if (r24 == null) goto L20;
        r24.u0(this.f15941t);
        return;
    L20:
        return;
    L19:
        return;
    L14:
        P r25 = u0();
        if (r25 == null) goto L22;
        r25.u0(null);
        return;
    }

    @Override // e0.AbstractC1005p
    public final boolean j0() {
        return false;
    }

    @Override // D0.t0
    public final Object o() {
        return f15939u;
    }

    public final P u0() {
        if (this.f11180r == false) goto L8;
        D0.t0 r02 = AbstractC0124f.j(this, P.f15942t);
        if ((r02 instanceof P) == true) goto L7;
        return null;
    L7:
        return (P) r02;
    L8:
        return null;
    }
}
