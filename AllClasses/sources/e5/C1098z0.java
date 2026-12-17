package e5;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: e5.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1098z0 {

    /* renamed from: k, reason: collision with root package name */
    public static final long f11854k = 0;

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f11855a;

    /* renamed from: b, reason: collision with root package name */
    public final X2.f f11856b;

    /* renamed from: c, reason: collision with root package name */
    public final C2.f f11857c;

    /* renamed from: d, reason: collision with root package name */
    public int f11858d;

    /* renamed from: e, reason: collision with root package name */
    public ScheduledFuture f11859e;

    /* renamed from: f, reason: collision with root package name */
    public ScheduledFuture f11860f;
    public final A0 g;

    /* renamed from: h, reason: collision with root package name */
    public final A0 f11861h;

    /* renamed from: i, reason: collision with root package name */
    public final long f11862i;
    public final long j;

    static {
        f11854k = TimeUnit.SECONDS.toNanos(10);
        TimeUnit.MILLISECONDS.toNanos(10);
    }

    public C1098z0(C2.f r52, ScheduledExecutorService r6, long r7, long r9) {
        X2.f r02 = new X2.f(0);
        this.f11858d = 1;
        this.g = new A0(new RunnableC1092x0(this, 0));
        this.f11861h = new A0(new RunnableC1092x0(this, 1));
        this.f11857c = r52;
        v0.c.t(r6, "scheduler");
        this.f11855a = r6;
        this.f11856b = r02;
        this.f11862i = r7;
        this.j = r9;
        r02.f7297b = false;
        r02.b();
    }

    public final synchronized void a() {
        monitor-enter(this);
        X2.f r02 = this.f11856b;     // Catch: Throwable -> L6
        boolean r12 = false;
        r02.f7297b = false;     // Catch: Throwable -> L6
        r02.b();     // Catch: Throwable -> L6
        int r03 = this.f11858d;     // Catch: Throwable -> L6
        if (r03 != 2) goto L9;
        this.f11858d = 3;     // Catch: Throwable -> L6
    L23:
        monitor-exit(this);
        return;
    L9:
        if (r03 == 4) goto L11;
        if (r03 != 5) goto L23;
    L11:
        ScheduledFuture r04 = this.f11859e;     // Catch: Throwable -> L6
        if (r04 == null) goto L15;
        r04.cancel(false);     // Catch: Throwable -> L6
    L15:
        if (this.f11858d != 5) goto L19;
        this.f11858d = 1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L19:
        this.f11858d = 2;     // Catch: Throwable -> L6
        if (this.f11860f != null) goto L22;
        r12 = true;
    L22:
        v0.c.z("There should be no outstanding pingFuture", r12);     // Catch: Throwable -> L6
        this.f11860f = this.f11855a.schedule(this.f11861h, this.f11862i, TimeUnit.NANOSECONDS);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void b() {
        monitor-enter(this);
        int r02 = this.f11858d;     // Catch: Throwable -> L8
        if (r02 != 1) goto L11;
        this.f11858d = 2;     // Catch: Throwable -> L8
        if (this.f11860f != null) goto L13;
        ScheduledExecutorService r03 = this.f11855a;     // Catch: Throwable -> L8
        A0 r12 = this.f11861h;     // Catch: Throwable -> L8
        long r22 = this.f11862i;     // Catch: Throwable -> L8
        X2.f r42 = this.f11856b;     // Catch: Throwable -> L8
        TimeUnit r52 = TimeUnit.NANOSECONDS;     // Catch: Throwable -> L8
        this.f11860f = r03.schedule(r12, r22 - r42.a(r52), r52);     // Catch: Throwable -> L8
    L13:
        monitor-exit(this);
        return;
    L11:
        if (r02 != 5) goto L13;
        this.f11858d = 4;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized void c() {
        monitor-enter(this);
        monitor-exit(this);
    }
}
