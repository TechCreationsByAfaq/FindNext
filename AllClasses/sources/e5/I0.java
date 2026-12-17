package e5;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class I0 implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final C2.f f11298a;

    /* renamed from: b, reason: collision with root package name */
    public Executor f11299b;

    public I0(C2.f r22) {
        v0.c.t(r22, "executorPool");
        this.f11298a = r22;
    }

    public final synchronized void a() {
        monitor-enter(this);
        Executor r02 = this.f11299b;     // Catch: Throwable -> L7
        if (r02 == null) goto L9;
        b2.b((a2) this.f11298a.f898b, r02);     // Catch: Throwable -> L7
        this.f11299b = null;     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r52) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f11299b != null) goto L12;
        Executor r02 = (Executor) b2.a((a2) this.f11298a.f898b);     // Catch: Throwable -> L8
        Executor r22 = this.f11299b;     // Catch: Throwable -> L8
        if (r02 == null) goto L11;
        this.f11299b = r02;     // Catch: Throwable -> L8
        goto L12
    L11:
        throw new NullPointerException(D5.b.F("%s.getObject()", new Object[]{r22}));     // Catch: Throwable -> L8
    L12:
        Executor r03 = this.f11299b;     // Catch: Throwable -> L8
        monitor-exit(this);
        r03.execute(r52);
    }
}
