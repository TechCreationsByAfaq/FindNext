package C3;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes.dex */
public final class c extends ScheduledThreadPoolExecutor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f908a;

    public c(e r12, d r22) {
        this.f908a = r12;
        super(1, r22);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable r22, Throwable r32) {
        super.afterExecute(r22, r32);
        if (r32 == null) goto L5;
    L15:
        if (r32 == null) goto L21;
        this.f908a.f914c.c(r32);
        return;
    L21:
        return;
    L5:
        if ((r22 instanceof Future) == false) goto L15;
        Future r23 = (Future) r22;
    L13:
        Thread.currentThread().interrupt();
    L11:
        e = move-exception;
        r32 = e.getCause();
        goto L15
    L8:
        if (r23.isDone() == false) goto L15;
        r23.get();     // Catch: ExecutionException -> L11 InterruptedException -> L13 CancellationException -> L18
        goto L15
    }
}
