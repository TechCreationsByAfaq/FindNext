package S1;

import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import x2.C1932d;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    public static final ThreadPoolExecutor f6713m = null;

    /* renamed from: n, reason: collision with root package name */
    public static f f6714n;

    /* renamed from: o, reason: collision with root package name */
    public static volatile ThreadPoolExecutor f6715o;

    /* renamed from: a, reason: collision with root package name */
    public final c f6716a;

    /* renamed from: b, reason: collision with root package name */
    public final d f6717b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f6718c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f6719d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f6720e;

    /* renamed from: f, reason: collision with root package name */
    public final CountDownLatch f6721f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1932d f6722l;

    static {
        b r7 = new b(0);
        LinkedBlockingQueue r6 = new LinkedBlockingQueue(10);
        ThreadPoolExecutor r8 = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, r6, r7);
        f6713m = r8;
        f6715o = r8;
    }

    public a(C1932d r32) {
        this.f6722l = r32;
        this.f6718c = 1;
        this.f6719d = new AtomicBoolean();
        this.f6720e = new AtomicBoolean();
        c r02 = new c(this);
        this.f6716a = r02;
        this.f6717b = new d(this, r02);
        this.f6721f = new CountDownLatch(1);
    }

    public final void a(Object r6) {
        monitor-enter(a.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f6714n != null) goto L9;
        f6714n = new f(Looper.getMainLooper());     // Catch: Throwable -> L7
    L9:
        f r22 = f6714n;     // Catch: Throwable -> L7
        monitor-exit(a.class);     // Catch: Throwable -> L7
        r22.obtainMessage(1, new e(this, new Object[]{r6})).sendToTarget();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6722l.c();
    }
}
