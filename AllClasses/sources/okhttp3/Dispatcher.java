package okhttp3;

import W5.a;
import com.google.android.gms.common.api.f;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;

/* loaded from: classes.dex */
public final class Dispatcher {

    /* renamed from: a, reason: collision with root package name */
    public int f14217a;

    /* renamed from: b, reason: collision with root package name */
    public ThreadPoolExecutor f14218b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f14219c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f14220d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayDeque f14221e;

    public Dispatcher() {
        this.f14217a = 5;
        this.f14219c = new ArrayDeque();
        this.f14220d = new ArrayDeque();
        this.f14221e = new ArrayDeque();
    }

    public final synchronized ExecutorService a() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f14218b != null) goto L8;
        TimeUnit r6 = TimeUnit.SECONDS;     // Catch: Throwable -> L6
        SynchronousQueue r7 = new SynchronousQueue();     // Catch: Throwable -> L6
        String r12 = l.k(" Dispatcher", Util.f14384f);     // Catch: Throwable -> L6
        l.g(r12, "name");     // Catch: Throwable -> L6
        this.f14218b = new ThreadPoolExecutor(0, f.API_PRIORITY_OTHER, 60, r6, r7, new a(r12, false));     // Catch: Throwable -> L6
    L8:
        ThreadPoolExecutor r02 = this.f14218b;     // Catch: Throwable -> L6
        l.d(r02);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    }

    public final void b(RealCall.AsyncCall r22) {
        r22.f14464b.decrementAndGet();
        ArrayDeque r02 = this.f14220d;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r02.remove(r22) == false) goto L11;
        c();     // Catch: Throwable -> L12
        monitor-exit(this);
        f();
        return;
    L11:
        throw new AssertionError("Call wasn't in-flight!");     // Catch: Throwable -> L12
    }

    public final synchronized void c() {
        monitor-enter(this);
        monitor-exit(this);
    }

    public final synchronized int d() {
        monitor-enter(this);
        monitor-exit(this);
        return 64;
    }

    public final synchronized int e() {
        monitor-enter(this);
        int r02 = this.f14217a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r02;
    L6:
        th = move-exception;
        throw th;
    }

    public final void f() {
        byte[] r02 = Util.f14379a;
        ArrayList r03 = new ArrayList();
        monitor-enter(this);
        Iterator r12 = this.f14219c.iterator();     // Catch: Throwable -> L14
        l.f(r12, "readyAsyncCalls.iterator()");     // Catch: Throwable -> L14
    L6:
        if (r12.hasNext() == false) goto L16;
        RealCall.AsyncCall r22 = (RealCall.AsyncCall) r12.next();     // Catch: Throwable -> L14
        int r32 = this.f14220d.size();     // Catch: Throwable -> L14
        d();     // Catch: Throwable -> L14
        if (r32 >= 64) goto L16;
        if (r22.f14464b.get() >= e()) goto L6;
        r12.remove();     // Catch: Throwable -> L14
        r22.f14464b.incrementAndGet();     // Catch: Throwable -> L14
        r03.add(r22);     // Catch: Throwable -> L14
        this.f14220d.add(r22);     // Catch: Throwable -> L14
    L16:
        g();     // Catch: Throwable -> L14
        monitor-exit(this);
        int r13 = r03.size();
        int r23 = 0;
    L19:
        if (r23 >= r13) goto L30;
        int r33 = r23 + 1;
        RealCall.AsyncCall r24 = (RealCall.AsyncCall) r03.get(r23);
        ExecutorService r42 = a();
        r24.getClass();
        RealCall r52 = r24.f14465c;
        OkHttpClient r6 = r52.f14445a;
        byte[] r62 = Util.f14379a;
        ((ThreadPoolExecutor) r42).execute(r24);     // Catch: RejectedExecutionException -> L23 Throwable -> L27
    L26:
        r23 = r33;
    L27:
        th = move-exception;
        r52.f14445a.f14267a.b(r24);
        throw th;
    L23:
        e = move-exception;
        InterruptedIOException r63 = new InterruptedIOException("executor rejected");     // Catch: Throwable -> L27
        r63.initCause(e);     // Catch: Throwable -> L27
        r52.i(r63);     // Catch: Throwable -> L27
        r24.f14463a.onFailure(r52, r63);     // Catch: Throwable -> L27
        r52.f14445a.f14267a.b(r24);
        goto L26
    L30:
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public final synchronized int g() {
        monitor-enter(this);
        int r02 = this.f14220d.size() + this.f14221e.size();
        monitor-exit(this);
        return r02;
    L7:
        th = move-exception;
        throw th;
    }

    public final void h(int r22) {
        if (r22 < 1) goto L13;
        monitor-enter(this);
        this.f14217a = r22;     // Catch: Throwable -> L9
        monitor-exit(this);
        f();
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new IllegalArgumentException(l.k(Integer.valueOf(r22), "max < 1: ").toString());
    }
}
