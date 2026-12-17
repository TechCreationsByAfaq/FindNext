package S5;

import L5.AbstractC0288c0;
import L5.AbstractC0321z;
import Q5.t;
import java.util.concurrent.Executor;
import s5.C1697k;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class d extends AbstractC0288c0 implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public static final d f6792a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final AbstractC0321z f6793b = null;

    static {
        f6792a = new d();
        l r02 = l.f6806a;
        int r12 = t.f5999a;
        if (64 < r12) goto L6;
        r12 = 64;
    L6:
        f6793b = AbstractC0321z.limitedParallelism$default(r02, Q5.a.l(r12, 12, "kotlinx.coroutines.io.parallelism"), null, 2, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r22, Runnable r32) {
        f6793b.dispatch(r22, r32);
    }

    @Override // L5.AbstractC0321z
    public final void dispatchYield(InterfaceC1696j r22, Runnable r32) {
        f6793b.dispatchYield(r22, r32);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r22) {
        dispatch(C1697k.f15469a, r22);
    }

    @Override // L5.AbstractC0321z
    public final AbstractC0321z limitedParallelism(int r22, String r32) {
        return l.f6806a.limitedParallelism(r22, r32);
    }

    @Override // L5.AbstractC0321z
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // L5.AbstractC0288c0
    public final Executor getExecutor() {
        return this;
    }
}
