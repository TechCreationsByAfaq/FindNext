package l3;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class g implements ScheduledExecutorService {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f13104a;

    /* renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f13105b;

    public g(ExecutorService r12, ScheduledExecutorService r22) {
        this.f13104a = r12;
        this.f13105b = r22;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r22, TimeUnit r42) {
        return this.f13104a.awaitTermination(r22, r42);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r22) {
        this.f13104a.execute(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection r22) {
        return this.f13104a.invokeAll(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection r22) {
        return this.f13104a.invokeAny(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f13104a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f13104a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable r10, long r11, TimeUnit r13) {
        return new i(new C1300b(this, r10, r11, r13, 0));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable r12, long r13, long r15, TimeUnit r17) {
        return new i(new d(this, r12, r13, r15, r17, 0));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable r12, long r13, long r15, TimeUnit r17) {
        return new i(new d(this, r12, r13, r15, r17, 1));
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable r22) {
        return this.f13104a.submit(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection r22, long r32, TimeUnit r52) {
        return this.f13104a.invokeAll(r22, r32, r52);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection r22, long r32, TimeUnit r52) {
        return this.f13104a.invokeAny(r22, r32, r52);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable r10, long r11, TimeUnit r13) {
        return new i(new C1300b(this, r10, r11, r13, 1));
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable r22, Object r32) {
        return this.f13104a.submit(r22, r32);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable r22) {
        return this.f13104a.submit(r22);
    }
}
