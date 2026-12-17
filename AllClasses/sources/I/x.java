package I;

import D0.InterfaceC0130l;
import D0.InterfaceC0131m;
import D0.InterfaceC0134p;
import D0.d0;
import G.W;
import K.O;
import S.C0464d;
import S.C0467e0;
import S.Q;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class x extends AbstractC1005p implements InterfaceC0130l, InterfaceC0134p, InterfaceC0131m {

    /* renamed from: s, reason: collision with root package name */
    public C0259f f2907s;

    /* renamed from: t, reason: collision with root package name */
    public W f2908t;

    /* renamed from: u, reason: collision with root package name */
    public O f2909u;

    /* renamed from: v, reason: collision with root package name */
    public final C0467e0 f2910v;

    public x(C0259f r12, W r22, O r32) {
        this.f2907s = r12;
        this.f2908t = r22;
        this.f2909u = r32;
        this.f2910v = C0464d.M(null, Q.f6396f);
    }

    @Override // D0.InterfaceC0134p
    public final void g0(d0 r22) {
        this.f2910v.setValue(r22);
    }

    @Override // e0.AbstractC1005p
    public final void m0() {
        C0259f r02 = this.f2907s;
        if (r02.f2880a != null) goto L7;
        r02.f2880a = this;
        return;
    L7:
        throw new IllegalStateException("Expected textInputModifierNode to be null");
    }

    @Override // e0.AbstractC1005p
    public final void n0() {
        this.f2907s.k(this);
    }
}
