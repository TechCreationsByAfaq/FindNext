package c5;

import java.lang.Thread;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class q0 implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f10036a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f10037b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference f10038c;

    public q0(Thread.UncaughtExceptionHandler r22) {
        this.f10037b = new ConcurrentLinkedQueue();
        this.f10038c = new AtomicReference();
        this.f10036a = r22;
    }

    public final void a() {
    L2:
        AtomicReference r02 = this.f10038c;
        Thread r12 = Thread.currentThread();
    L4:
        if (r02.compareAndSet(null, r12) == true) goto L5;
        if (r02.get() == null) goto L4;
        return;
    L5:
        ConcurrentLinkedQueue r13 = this.f10037b;
        Runnable r32 = (Runnable) r13.poll();     // Catch: Throwable -> L13
        if (r32 == null) goto L15;
        r32.run();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        this.f10036a.uncaughtException(Thread.currentThread(), th);     // Catch: Throwable -> L13
        goto L5
    L15:
        r02.set(null);
        if (r13.isEmpty() == false) goto L2;
        return;
    L13:
        th = move-exception;
        r02.set(null);
        throw th;
    }

    public final void b(Runnable r32) {
        ConcurrentLinkedQueue r02 = this.f10037b;
        v0.c.t(r32, "runnable is null");
        r02.add(r32);
    }

    public final p0 c(Runnable r42, long r52, TimeUnit r7, ScheduledExecutorService r8) {
        o0 r02 = new o0(r42);
        return new p0(r02, r8.schedule(new m0(this, r02, r42, 0), r52, r7));
    }

    public final void d() {
        if (Thread.currentThread() != this.f10038c.get()) goto L5;
        boolean r02 = true;
    L6:
        v0.c.z("Not called from the SynchronizationContext", r02);
        return;
    L5:
        r02 = false;
        goto L6
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r12) {
        b(r12);
        a();
    }
}
