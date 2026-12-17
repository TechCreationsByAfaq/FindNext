package e5;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class V1 implements Executor, Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f11536d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Y1 f11537e = null;

    /* renamed from: a, reason: collision with root package name */
    public final Executor f11538a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f11539b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f11540c;

    static {
        f11536d = Logger.getLogger(V1.class.getName());
        Y1 r12 = new T1(AtomicIntegerFieldUpdater.newUpdater(V1.class, "c"));     // Catch: Throwable -> L5
    L7:
        f11537e = r12;
        return;
    L5:
        th = move-exception;
        Level r13 = Level.SEVERE;
        f11536d.log(r13, "FieldUpdaterAtomicHelper failed", th);
        r12 = new U1();
        goto L7
    }

    public V1(Executor r22) {
        this.f11539b = new ConcurrentLinkedQueue();
        this.f11540c = 0;
        v0.c.t(r22, "'executor' must not be null.");
        this.f11538a = r22;
    }

    public final void a(Runnable r42) {
        Y1 r02 = f11537e;
        if (r02.r(this) == true) goto L12;
        return;
    L12:
        this.f11538a.execute(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        if (r42 == null) goto L9;
        this.f11539b.remove(r42);
    L9:
        r02.s(this);
        throw th;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r32) {
        ConcurrentLinkedQueue r02 = this.f11539b;
        v0.c.t(r32, "'r' must not be null.");
        r02.add(r32);
        a(r32);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Y1 r02 = f11537e;
    L3:
        ConcurrentLinkedQueue r12 = this.f11539b;
        Runnable r22 = (Runnable) r12.poll();     // Catch: Throwable -> L8
        if (r22 == null) goto L13;
        r22.run();     // Catch: Throwable -> L8 RuntimeException -> L10
    L10:
        e = move-exception;
        f11536d.log(Level.SEVERE, "Exception while executing runnable " + r22, e);     // Catch: Throwable -> L8
        goto L3
    L13:
        r02.s(this);
        if (r12.isEmpty() == true) goto L27;
        a(null);
        return;
    L27:
        return;
    L8:
        th = move-exception;
        r02.s(this);
        throw th;
    }
}
