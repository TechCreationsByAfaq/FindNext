package C3;

import B3.RunnableC0081f;
import L5.AbstractC0288c0;
import L5.AbstractC0321z;
import L5.O;
import L5.P;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final Executor f932b = null;

    /* renamed from: a, reason: collision with root package name */
    public j f933a;

    static {
        int r02 = Runtime.getRuntime().availableProcessors();
        if (r02 >= 2) goto L5;
        r02 = 2;
    L5:
        S5.e r12 = P.f3565a;
        S5.d.f6792a.getClass();
        AbstractC0321z r03 = S5.l.f6806a.limitedParallelism(r02, "firestore.BackgroundQueue");
        if ((r03 instanceof AbstractC0288c0) == false) goto L8;
        AbstractC0288c0 r13 = (AbstractC0288c0) r03;
    L9:
        if (r13 == null) goto L12;
        Executor r14 = r13.getExecutor();
        if (r14 == null) goto L12;
    L13:
        f932b = r14;
        return;
    L12:
        r14 = new O(r03);
        goto L13
    L8:
        r13 = null;
        goto L9
    }

    public k() {
        this.f933a = new i();
    }

    public final void a() {
        j r02 = this.f933a;
        if ((r02 instanceof i) == false) goto L7;
        this.f933a = h.f929a;
        i r03 = (i) r02;
        r03.f930a.acquire(r03.f931b);
        return;
    L7:
        throw new IllegalStateException("drain() may not be called more than once");
    }

    public final void b(Runnable r42) {
        j r02 = this.f933a;
        if ((r02 instanceof i) == false) goto L7;
        ((i) r02).f931b++;
        f932b.execute(new RunnableC0081f(4, r42, r02));
        return;
    L7:
        throw new IllegalStateException("submit() may not be called after drain()");
    }
}
