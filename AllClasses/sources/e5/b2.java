package e5;

import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class b2 {

    /* renamed from: d, reason: collision with root package name */
    public static final b2 f11607d = null;

    /* renamed from: a, reason: collision with root package name */
    public final IdentityHashMap f11608a;

    /* renamed from: b, reason: collision with root package name */
    public final e2 f11609b;

    /* renamed from: c, reason: collision with root package name */
    public ScheduledExecutorService f11610c;

    static {
        f11607d = new b2(new e2(17));
    }

    public b2(e2 r22) {
        this.f11608a = new IdentityHashMap();
        this.f11609b = r22;
    }

    public static Object a(a2 r32) {
        b2 r02 = f11607d;
        monitor-enter(r02);
        Z1 r12 = (Z1) r02.f11608a.get(r32);     // Catch: Throwable -> L7
        if (r12 != null) goto L9;
        r12 = new Z1(r32.c());     // Catch: Throwable -> L7
        r02.f11608a.put(r32, r12);     // Catch: Throwable -> L7
    L9:
        ScheduledFuture r33 = r12.f11564c;     // Catch: Throwable -> L7
        if (r33 == null) goto L12;
        r33.cancel(false);     // Catch: Throwable -> L7
        r12.f11564c = null;     // Catch: Throwable -> L7
    L12:
        r12.f11563b++;
        Object r34 = r12.f11562a;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return r34;
    L7:
        th = move-exception;
        throw th;
    }

    public static void b(a2 r11, Object r12) {
        b2 r6 = f11607d;
        monitor-enter(r6);
        Z1 r7 = (Z1) r6.f11608a.get(r11);     // Catch: Throwable -> L22
        if (r7 == null) goto L28;
        boolean r13 = false;
        if (r12 != r7.f11562a) goto L9;
        boolean r02 = true;
    L10:
        v0.c.p("Releasing the wrong instance", r02);     // Catch: Throwable -> L22
        if (r7.f11563b <= 0) goto L13;
        boolean r03 = true;
    L14:
        v0.c.z("Refcount has already reached zero", r03);     // Catch: Throwable -> L22
        int r04 = r7.f11563b - 1;     // Catch: Throwable -> L22
        r7.f11563b = r04;     // Catch: Throwable -> L22
        if (r04 == 0) goto L17;
    L25:
        monitor-exit(r6);
        return;
    L17:
        if (r7.f11564c != null) goto L19;
        r13 = true;
    L19:
        v0.c.z("Destroy task already scheduled", r13);     // Catch: Throwable -> L22
        if (r6.f11610c != null) goto L24;
        r6.f11609b.getClass();     // Catch: Throwable -> L22
        r6.f11610c = Executors.newSingleThreadScheduledExecutor(AbstractC1033d0.e("grpc-shared-destroyer-%d"));     // Catch: Throwable -> L22
    L24:
        r7.f11564c = r6.f11610c.schedule(new A0(new RunnableC1023a(r6, r7, r11, r12, 3)), 1, TimeUnit.SECONDS);     // Catch: Throwable -> L22
        goto L25
    L13:
        r03 = false;
        goto L14
    L9:
        r02 = false;
        goto L10
    L28:
        throw new IllegalArgumentException("No cached instance found for " + r11);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }
}
