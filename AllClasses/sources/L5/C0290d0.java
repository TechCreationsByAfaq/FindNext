package L5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import s5.InterfaceC1696j;

/* renamed from: L5.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0290d0 extends AbstractC0288c0 implements K {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f3590a;

    public C0290d0(Executor r22) {
        this.f3590a = r22;
        if ((r22 instanceof ScheduledThreadPoolExecutor) == false) goto L6;
        ((ScheduledThreadPoolExecutor) r22).setRemoveOnCancelPolicy(true);
        return;
    }

    @Override // L5.K
    public final void c(long r52, C0309n r7) {
        Executor r02 = this.f3590a;
        ScheduledFuture<?> r22 = null;
        if ((r02 instanceof ScheduledExecutorService) == false) goto L5;
        ScheduledExecutorService r03 = (ScheduledExecutorService) r02;
    L6:
        if (r03 != null) goto L19;
    L14:
        if (r22 == null) goto L17;
        r7.v(new C0301j(r22, 0));
        return;
    L17:
        G.f3549m.c(r52, r7);
        return;
    L19:
        r22 = r03.schedule(new C0(0, this, r7), r52, TimeUnit.MILLISECONDS);     // Catch: RejectedExecutionException -> L10
    L10:
        e = move-exception;
        CancellationException r12 = new CancellationException("The task was rejected");
        r12.initCause(e);
        InterfaceC0302j0 r04 = (InterfaceC0302j0) r7.f3620e.get(A.f3530b);
        if (r04 == null) goto L14;
        r04.cancel(r12);
        goto L14
    L5:
        r03 = null;
        goto L6
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor r02 = this.f3590a;
        if ((r02 instanceof ExecutorService) == false) goto L5;
        ExecutorService r03 = (ExecutorService) r02;
    L6:
        if (r03 == null) goto L9;
        r03.shutdown();
        return;
    L9:
        return;
    L5:
        r03 = null;
        goto L6
    }

    @Override // L5.K
    public final S d(long r52, I0 r7, InterfaceC1696j r8) {
        Executor r02 = this.f3590a;
        ScheduledFuture<?> r22 = null;
        if ((r02 instanceof ScheduledExecutorService) == false) goto L5;
        ScheduledExecutorService r03 = (ScheduledExecutorService) r02;
    L6:
        if (r03 != null) goto L17;
    L13:
        if (r22 == null) goto L16;
        return new Q(r22);
    L16:
        return G.f3549m.d(r52, r7, r8);
    L17:
        r22 = r03.schedule(r7, r52, TimeUnit.MILLISECONDS);     // Catch: RejectedExecutionException -> L9
    L9:
        e = move-exception;
        CancellationException r12 = new CancellationException("The task was rejected");
        r12.initCause(e);
        InterfaceC0302j0 r04 = (InterfaceC0302j0) r8.get(A.f3530b);
        if (r04 == null) goto L13;
        r04.cancel(r12);
        goto L13
    L5:
        r03 = null;
        goto L6
    }

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r42, Runnable r52) {
        this.f3590a.execute(r52);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        CancellationException r12 = new CancellationException("The task was rejected");
        r12.initCause(e);
        InterfaceC0302j0 r02 = (InterfaceC0302j0) r42.get(A.f3530b);
        if (r02 == null) goto L8;
        r02.cancel(r12);
    L8:
        S5.e r03 = P.f3565a;
        S5.d.f6792a.dispatch(r42, r52);
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof C0290d0) == true) goto L5;
    L7:
        return false;
    L5:
        if (((C0290d0) r22).f3590a != this.f3590a) goto L7;
        return true;
    }

    @Override // L5.AbstractC0288c0
    public final Executor getExecutor() {
        return this.f3590a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f3590a);
    }

    @Override // L5.AbstractC0321z
    public final String toString() {
        return this.f3590a.toString();
    }
}
