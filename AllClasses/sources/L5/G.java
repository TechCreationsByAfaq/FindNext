package L5;

import d4.AbstractC0984a;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class G extends Z implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: m, reason: collision with root package name */
    public static final G f3549m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final long f3550n = 0;

    static {
        G r02 = new G();
        f3549m = r02;
        r02.n(false);
        TimeUnit r03 = TimeUnit.MILLISECONDS;
        Long r12 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000);     // Catch: SecurityException -> L5
    L6:
        f3550n = r03.toNanos(r12.longValue());
        return;
    L5:
        r12 = 1000L;
        goto L6
    }

    @Override // L5.Z, L5.K
    public final S d(long r32, I0 r52, InterfaceC1696j r6) {
        long r02 = 0;
        if (r32 <= 0) goto L10;
        if (r32 < 9223372036854L) goto L8;
        r02 = Long.MAX_VALUE;
        goto L10
    L8:
        r02 = 1000000 * r32;
    L10:
        if (r02 >= 4611686018427387903L) goto L13;
        long r33 = System.nanoTime();
        W r62 = new W(r02 + r33, r52);
        w(r33, r62);
        return r62;
    L13:
        return z0.f3654a;
    }

    @Override // L5.AbstractC0284a0
    public final Thread m() {
        Thread r02 = _thread;
        if (r02 != null) goto L15;
        monitor-enter(this);
        r02 = _thread;     // Catch: Throwable -> L9
        if (r02 != null) goto L11;
        r02 = new Thread(this, "kotlinx.coroutines.DefaultExecutor");     // Catch: Throwable -> L9
        _thread = r02;     // Catch: Throwable -> L9
        r02.setContextClassLoader(f3549m.getClass().getClassLoader());     // Catch: Throwable -> L9
        r02.setDaemon(true);     // Catch: Throwable -> L9
        r02.start();     // Catch: Throwable -> L9
    L11:
        monitor-exit(this);
    L9:
        th = move-exception;
        throw th;
    L15:
        return r02;
    }

    @Override // L5.AbstractC0284a0
    public final void r(long r12, X r32) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public final void run() {
        G0.f3551a.set(this);
        monitor-enter(this);     // Catch: Throwable -> L26
        int r02 = debugStatus;     // Catch: Throwable -> L51
        if (r02 == 2) goto L10;
        if (r02 == 3) goto L10;
        boolean r03 = false;
    L11:
        if (r03 == false) goto L17;
        monitor-exit(this);     // Catch: Throwable -> L26
        _thread = null;
        x();
        if (v() == true) goto L65;
        m();
        return;
    L65:
        return;
    L17:
        debugStatus = 1;     // Catch: Throwable -> L51
        notifyAll();     // Catch: Throwable -> L51
        monitor-exit(this);     // Catch: Throwable -> L26
        long r7 = Long.MAX_VALUE;
        long r9 = Long.MAX_VALUE;
    L20:
        Thread.interrupted();     // Catch: Throwable -> L26
        long r11 = p();     // Catch: Throwable -> L26
        if (r11 != r7) goto L35;
        long r15 = System.nanoTime();     // Catch: Throwable -> L26
        if (r9 == r7) goto L25;
    L28:
        long r6 = r9 - r15;
        if (r6 <= 0) goto L30;
        r11 = AbstractC0984a.t(r11, r6);     // Catch: Throwable -> L26
    L37:
        if (r11 <= 0) goto L50;
        int r62 = debugStatus;     // Catch: Throwable -> L26
        if (r62 == 2) goto L43;
        if (r62 == 3) goto L43;
        boolean r63 = false;
    L44:
        if (r63 == true) goto L45;
        LockSupport.parkNanos(this, r11);     // Catch: Throwable -> L26
        goto L50
    L45:
        _thread = null;
        x();
        if (v() == true) goto L67;
        m();
        return;
    L67:
        return;
    L43:
        r63 = true;
    L50:
        r7 = Long.MAX_VALUE;
        goto L20
    L30:
        _thread = null;
        x();
        if (v() == true) goto L66;
        m();
        return;
    L66:
        return;
    L25:
        r9 = f3550n + r15;
        goto L28
    L35:
        r9 = Long.MAX_VALUE;
        goto L37
    L10:
        r03 = true;
    L51:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        _thread = null;
        x();
        if (v() == true) goto L57;
        m();
    L57:
        throw th;
    }

    @Override // L5.Z
    public final void s(Runnable r32) {
        if (debugStatus == 4) goto L7;
        super.s(r32);
        return;
    L7:
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // L5.Z, L5.AbstractC0284a0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // L5.AbstractC0321z
    public final String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void x() {
        monitor-enter(this);
        int r02 = debugStatus;     // Catch: Throwable -> L16
        if (r02 == 2) goto L9;
        if (r02 == 3) goto L9;
        boolean r03 = false;
    L10:
        if (r03 == true) goto L13;
        monitor-exit(this);
        return;
    L13:
        debugStatus = 3;     // Catch: Throwable -> L16
        Z.f3576e.set(this, null);     // Catch: Throwable -> L16
        Z.f3577f.set(this, null);     // Catch: Throwable -> L16
        notifyAll();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L9:
        r03 = true;
    L16:
        th = move-exception;
        throw th;
    }
}
