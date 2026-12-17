package L5;

import java.util.concurrent.Executor;
import s5.C1697k;

/* loaded from: classes.dex */
public final class O implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0321z f3564a;

    public O(AbstractC0321z r12) {
        this.f3564a = r12;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r42) {
        C1697k r02 = C1697k.f15469a;
        AbstractC0321z r12 = this.f3564a;
        if (Q5.a.j(r12, r02) == false) goto L5;
        Q5.a.i(r12, r02, r42);
        return;
    L5:
        r42.run();
    }

    public final String toString() {
        return this.f3564a.toString();
    }
}
