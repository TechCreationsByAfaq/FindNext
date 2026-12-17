package U5;

import C.y;
import L5.C0309n;
import L5.F;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1514n;
import s5.AbstractC1693g;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class d extends h implements a {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = null;
    private volatile /* synthetic */ Object owner$volatile;

    static {
        g = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner$volatile");
    }

    public d() {
        this.owner$volatile = e.f7062a;
    }

    public final Object c(AbstractC1783c r32) {
        boolean r02 = d();
        C1514n r12 = C1514n.f14137a;
        if (r02 == true) goto L20;
        C0309n r33 = F.p(AbstractC1693g.H(r32));
        a(new c(this, r33));     // Catch: Throwable -> L14
        Object r34 = r33.r();
        EnumC1740a r03 = EnumC1740a.f15587a;
        if (r34 == r03) goto L11;
        r34 = r12;
    L11:
        if (r34 == r03) goto L13;
        return r12;
    L13:
        return r34;
    L14:
        th = move-exception;
        r33.A();
        throw th;
    L20:
        return r12;
    }

    public final boolean d() {
    L2:
        AtomicIntegerFieldUpdater r02 = h.f7069f;
        int r12 = r02.get(this);
        if (r12 > 1) goto L4;
        if (r12 <= 0) goto L11;
        if (r02.compareAndSet(this, r12, r12 - 1) == false) goto L2;
        g.set(this, null);
        char r03 = 0;
    L15:
        if (r03 == 0) goto L34;
        if (r03 == 1) goto L24;
        if (r03 == 2) goto L22;
        throw new IllegalStateException("unexpected");
    L22:
        throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
    L24:
        return false;
    L34:
        return true;
    L11:
        r03 = 1;
    L4:
        int r13 = r02.get(this);
        if (r13 <= 1) goto L2;
        if (r02.compareAndSet(this, r13, 1) == false) goto L4;
        goto L2
    }

    public final void e(Object r52) {
    L3:
        if (Math.max(h.f7069f.get(this), 0) != 0) goto L19;
        AtomicReferenceFieldUpdater r02 = g;
        Object r12 = r02.get(this);
        y r22 = e.f7062a;
        if (r12 == r22) goto L3;
        if (r12 == r52) goto L12;
        if (r52 == null) goto L12;
        throw new IllegalStateException(("This mutex is locked by " + r12 + ", but " + r52 + " is expected").toString());
    L12:
        if (r02.compareAndSet(this, r12, r22) == true) goto L13;
        if (r02.get(this) == r12) goto L12;
    L13:
        b();
        return;
    L19:
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Mutex@");
        r02.append(F.n(this));
        r02.append("[isLocked=");
        boolean r22 = false;
        if (Math.max(h.f7069f.get(this), 0) != 0) goto L5;
        r22 = true;
    L5:
        r02.append(r22);
        r02.append(",owner=");
        r02.append(g.get(this));
        r02.append(']');
        return r02.toString();
    }
}
