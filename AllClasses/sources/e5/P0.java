package e5;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class P0 implements ScheduledExecutorService {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f11382a;

    public P0(ScheduledExecutorService r22) {
        v0.c.t(r22, "delegate");
        this.f11382a = r22;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long r22, TimeUnit r42) {
        return this.f11382a.awaitTermination(r22, r42);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r22) {
        this.f11382a.execute(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection r22) {
        return this.f11382a.invokeAll(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection r22) {
        return this.f11382a.invokeAny(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f11382a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f11382a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable r22, long r32, TimeUnit r52) {
        return this.f11382a.schedule(r22, r32, r52);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable r8, long r9, long r11, TimeUnit r13) {
        return this.f11382a.scheduleAtFixedRate(r8, r9, r11, r13);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable r8, long r9, long r11, TimeUnit r13) {
        return this.f11382a.scheduleWithFixedDelay(r8, r9, r11, r13);
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable r22) {
        return this.f11382a.submit(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection r22, long r32, TimeUnit r52) {
        return this.f11382a.invokeAll(r22, r32, r52);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection r22, long r32, TimeUnit r52) {
        return this.f11382a.invokeAny(r22, r32, r52);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable r22, long r32, TimeUnit r52) {
        return this.f11382a.schedule(r22, r32, r52);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable r22) {
        return this.f11382a.submit(r22);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable r22, Object r32) {
        return this.f11382a.submit(r22, r32);
    }
}
