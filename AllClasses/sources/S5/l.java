package S5;

import L5.AbstractC0321z;
import Q5.n;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class l extends AbstractC0321z {

    /* renamed from: a, reason: collision with root package name */
    public static final l f6806a = null;

    static {
        f6806a = new l();
    }

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r32, Runnable r42) {
        e.f6794b.f6796a.c(r42, true, false);
    }

    @Override // L5.AbstractC0321z
    public final void dispatchYield(InterfaceC1696j r22, Runnable r32) {
        e.f6794b.f6796a.c(r32, true, true);
    }

    @Override // L5.AbstractC0321z
    public final AbstractC0321z limitedParallelism(int r22, String r32) {
        Q5.a.a(r22);
        if (r22 < k.f6803d) goto L9;
        if (r32 == null) goto L7;
        return new n(this, r32);
    L7:
        return this;
    L9:
        return super.limitedParallelism(r22, r32);
    }

    @Override // L5.AbstractC0321z
    public final String toString() {
        return "Dispatchers.IO";
    }
}
