package e5;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: e5.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1092x0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11836a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1098z0 f11837b;

    public /* synthetic */ RunnableC1092x0(C1098z0 r12, int r22) {
        this.f11836a = r22;
        this.f11837b = r12;
    }

    private final void a() {
        C1098z0 r02 = this.f11837b;
        monitor-enter(r02);
        C1098z0 r12 = this.f11837b;     // Catch: Throwable -> L12
        if (r12.f11858d == 6) goto L7;
        r12.f11858d = 6;     // Catch: Throwable -> L12
        boolean r22 = true;
    L8:
        monitor-exit(r02);     // Catch: Throwable -> L12
        if (r22 == false) goto L17;
        C2.f r03 = r12.f11857c;
        r03.getClass();
        c5.j0 r13 = c5.j0.f9992n.g("Keepalive failed. The connection is likely gone");
        ((f5.n) r03.f898b).a(r13);
        return;
    L17:
        return;
    L7:
        r22 = false;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch(this.f11836a) {
            case 0: goto L21;
            default: goto L4;
        };
    L4:
        C1098z0 r02 = this.f11837b;
        monitor-enter(r02);
        C1098z0 r12 = this.f11837b;     // Catch: Throwable -> L9
        r12.f11860f = null;     // Catch: Throwable -> L9
        int r22 = r12.f11858d;     // Catch: Throwable -> L9
        if (r22 != 2) goto L12;
        r12.f11858d = 4;     // Catch: Throwable -> L9
        r12.f11859e = r12.f11855a.schedule(r12.g, r12.j, TimeUnit.NANOSECONDS);     // Catch: Throwable -> L9
        boolean r13 = true;
    L15:
        monitor-exit(r02);     // Catch: Throwable -> L9
        if (r13 == false) goto L25;
        C2.f r03 = this.f11837b.f11857c;
        r03.getClass();
        C1095y0 r14 = new C1095y0(r03);
        ((f5.n) r03.f898b).r(r14);
        return;
    L25:
        return;
    L12:
        if (r22 != 3) goto L14;
        ScheduledExecutorService r23 = r12.f11855a;     // Catch: Throwable -> L9
        A0 r42 = r12.f11861h;     // Catch: Throwable -> L9
        long r52 = r12.f11862i;     // Catch: Throwable -> L9
        X2.f r7 = r12.f11856b;     // Catch: Throwable -> L9
        TimeUnit r8 = TimeUnit.NANOSECONDS;     // Catch: Throwable -> L9
        r12.f11860f = r23.schedule(r42, r52 - r7.a(r8), r8);     // Catch: Throwable -> L9
        this.f11837b.f11858d = 2;     // Catch: Throwable -> L9
    L14:
        r13 = false;
    L9:
        th = move-exception;
        throw th;
    L21:
        a();
    }
}
