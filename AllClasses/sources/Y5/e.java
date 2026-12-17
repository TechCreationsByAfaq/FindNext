package Y5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class e extends B {

    /* renamed from: h, reason: collision with root package name */
    public static final ReentrantLock f7541h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final Condition f7542i = null;
    public static final long j = 0;

    /* renamed from: k, reason: collision with root package name */
    public static final long f7543k = 0;

    /* renamed from: l, reason: collision with root package name */
    public static e f7544l;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7545e;

    /* renamed from: f, reason: collision with root package name */
    public e f7546f;
    public long g;

    static {
        ReentrantLock r02 = new ReentrantLock();
        f7541h = r02;
        Condition r03 = r02.newCondition();
        kotlin.jvm.internal.l.f(r03, "lock.newCondition()");
        f7542i = r03;
        long r04 = TimeUnit.SECONDS.toMillis(60);
        j = r04;
        f7543k = TimeUnit.MILLISECONDS.toNanos(r04);
    }

    public final void i() {
        long r02 = this.f7532c;
        boolean r22 = this.f7530a;
        if (r02 != 0) goto L6;
        if (r22 == true) goto L6;
        return;
    L6:
        ReentrantLock r42 = f7541h;
        r42.lock();
    L12:
        th = move-exception;
        r42.unlock();
        throw th;
    L8:
        if (this.f7545e == true) goto L37;
        this.f7545e = true;     // Catch: Throwable -> L12
        if (f7544l != null) goto L14;
        f7544l = new e();     // Catch: Throwable -> L12
        K2.g r6 = new K2.g("Okio Watchdog");     // Catch: Throwable -> L12
        r6.setDaemon(true);     // Catch: Throwable -> L12
        r6.start();     // Catch: Throwable -> L12
    L14:
        long r52 = System.nanoTime();     // Catch: Throwable -> L12
        if (r02 == 0) goto L18;
        if (r22 == false) goto L18;
        this.g = Math.min(r02, c() - r52) + r52;     // Catch: Throwable -> L12
    L22:
        long r03 = this.g - r52;     // Catch: Throwable -> L12
        e r23 = f7544l;     // Catch: Throwable -> L12
        kotlin.jvm.internal.l.d(r23);     // Catch: Throwable -> L12
    L23:
        e r32 = r23.f7546f;     // Catch: Throwable -> L12
        if (r32 == null) goto L29;
        if (r03 < (r32.g - r52)) goto L29;
        r23 = r32;
    L29:
        this.f7546f = r32;     // Catch: Throwable -> L12
        r23.f7546f = this;     // Catch: Throwable -> L12
        if (r23 != f7544l) goto L32;
        f7542i.signal();     // Catch: Throwable -> L12
    L32:
        r42.unlock();
        return;
    L18:
        if (r02 == 0) goto L20;
        this.g = r02 + r52;     // Catch: Throwable -> L12
        goto L22
    L20:
        if (r22 == false) goto L35;
        this.g = c();     // Catch: Throwable -> L12
        goto L22
    L35:
        throw new AssertionError();     // Catch: Throwable -> L12
    L37:
        throw new IllegalStateException("Unbalanced enter/exit");     // Catch: Throwable -> L12
    }

    public final boolean j() {
        ReentrantLock r02 = f7541h;
        r02.lock();
    L13:
        th = move-exception;
        r02.unlock();
        throw th;
    L5:
        if (this.f7545e == true) goto L7;
        r02.unlock();
        return false;
    L7:
        this.f7545e = false;     // Catch: Throwable -> L13
        e r12 = f7544l;     // Catch: Throwable -> L13
    L8:
        if (r12 == null) goto L16;
        e r32 = r12.f7546f;     // Catch: Throwable -> L13
        if (r32 == this) goto L11;
        r12 = r32;
        goto L8
    L11:
        r12.f7546f = this.f7546f;     // Catch: Throwable -> L13
        this.f7546f = null;     // Catch: Throwable -> L13
        r02.unlock();
        return false;
    L16:
        r02.unlock();
        return true;
    }

    public void k() {
    }
}
