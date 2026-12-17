package C3;

import B3.RunnableC0081f;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public final class s implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f955a;

    /* renamed from: b, reason: collision with root package name */
    public final Semaphore f956b;

    public s(Executor r32) {
        this.f956b = new Semaphore(4);
        this.f955a = r32;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r42) {
        if (this.f956b.tryAcquire() == true) goto L9;
        r42.run();
        return;
    L9:
        this.f955a.execute(new RunnableC0081f(6, this, r42));     // Catch: RejectedExecutionException -> L6
        return;
    L6:
        r42.run();
    }
}
