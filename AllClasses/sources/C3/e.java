package C3;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class e implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final c f912a;

    /* renamed from: b, reason: collision with root package name */
    public final Thread f913b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f914c;

    public e(g r42) {
        this.f914c = r42;
        d r43 = new d(this);
        Thread r02 = Executors.defaultThreadFactory().newThread(r43);
        this.f913b = r02;
        r02.setName("FirestoreWorker");
        r02.setDaemon(true);
        r02.setUncaughtExceptionHandler(new b(this));
        c r03 = new c(this, r43);
        this.f912a = r03;
        r03.setKeepAliveTime(3, TimeUnit.SECONDS);
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable r22) {
        monitor-enter(this);
        this.f912a.execute(r22);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
