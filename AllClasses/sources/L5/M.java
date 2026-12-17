package L5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class M extends Q5.q {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3561e = null;
    private volatile /* synthetic */ int _decision$volatile;

    static {
        f3561e = AtomicIntegerFieldUpdater.newUpdater(M.class, "_decision$volatile");
    }

    @Override // Q5.q, L5.v0
    public final void l(Object r12) {
        n(r12);
    }

    @Override // Q5.q, L5.v0
    public final void n(Object r42) {
    L2:
        AtomicIntegerFieldUpdater r02 = f3561e;
        int r12 = r02.get(this);
        if (r12 != 0) goto L5;
        if (r02.compareAndSet(this, 0, 2) == false) goto L2;
        return;
    L5:
        if (r12 != 1) goto L9;
        InterfaceC1690d r03 = AbstractC1693g.H(this.f5995d);
        Q5.a.h(F.z(r42), r03);
        return;
    L9:
        throw new IllegalStateException("Already resumed");
    }
}
