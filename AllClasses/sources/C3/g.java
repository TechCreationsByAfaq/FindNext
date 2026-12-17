package C3;

import B.O;
import B3.B;
import B3.RunnableC0079d;
import B3.RunnableC0081f;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final e f926a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f927b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f928c;

    public g() {
        this.f928c = new ArrayList();
        this.f927b = new ArrayList();
        this.f926a = new e(this);
    }

    public final O a(f r42, long r52, Runnable r7) {
        if (this.f928c.contains(r42) == false) goto L5;
        r52 = 0;
    L5:
        System.currentTimeMillis();
        O r43 = new O(1, this, r7);
        e r72 = this.f926a;
        RunnableC0079d r02 = new RunnableC0079d(r43, 3);
        TimeUnit r12 = TimeUnit.MILLISECONDS;
        monitor-enter(r72);
        ScheduledFuture<?> r53 = r72.f912a.schedule(r02, r52, r12);     // Catch: Throwable -> L11
        monitor-exit(r72);
        r43.f319c = r53;
        this.f927b.add(r43);
        return r43;
    L11:
        th = move-exception;
        throw th;
    }

    public final void b(Runnable r52) {
        B r02 = new B(r52, 1);
        e r53 = this.f926a;
        r53.getClass();
        TaskCompletionSource r12 = new TaskCompletionSource();
        r53.execute(new RunnableC0081f(3, r12, r02));     // Catch: RejectedExecutionException -> L5
    L6:
        r12.getTask();
        return;
    L5:
        I2.b.z(2, g.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
        goto L6
    }

    public final void c(Throwable r42) {
        this.f926a.f912a.shutdownNow();
        new Handler(Looper.getMainLooper()).post(new RunnableC0079d(r42, 2));
    }

    public final void d() {
        Thread r02 = Thread.currentThread();
        e r12 = this.f926a;
        Thread r22 = r12.f913b;
        if (r22 != r02) goto L5;
        return;
    L5:
        D5.b.r("We are running on the wrong thread. Expected to be on the AsyncQueue thread %s/%d but was %s/%d", new Object[]{r22.getName(), Long.valueOf(r12.f913b.getId()), r02.getName(), Long.valueOf(r02.getId())});
        throw null;
    }
}
