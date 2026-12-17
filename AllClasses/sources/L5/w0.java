package L5;

import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class w0 extends D0 {

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1690d f3651d;

    public w0(InterfaceC1696j r22, B5.e r32) {
        super(r22, false);
        this.f3651d = AbstractC1693g.u(r32, this, this);
    }

    @Override // L5.v0
    public final void P() {
        InterfaceC1690d r02 = AbstractC1693g.H(this.f3651d);     // Catch: Throwable -> L5
        Q5.a.h(C1514n.f14137a, r02);     // Catch: Throwable -> L5
        return;
    L5:
        th = th;
        if ((th instanceof L) == false) goto L9;
        th = ((L) th).f3559a;
    L9:
        resumeWith(K2.h.s(th));
        throw th;
    }
}
