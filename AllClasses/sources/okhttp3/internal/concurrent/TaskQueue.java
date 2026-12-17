package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskRunner;

/* loaded from: classes.dex */
public final class TaskQueue {

    /* renamed from: a, reason: collision with root package name */
    public final TaskRunner f14397a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14398b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14399c;

    /* renamed from: d, reason: collision with root package name */
    public Task f14400d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f14401e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14402f;

    public static final class AwaitIdleTask extends Task {

        /* renamed from: e, reason: collision with root package name */
        public final CountDownLatch f14403e;

        public AwaitIdleTask() {
            super(l.k(" awaitIdle", Util.f14384f), false);
            this.f14403e = new CountDownLatch(1);
        }

        @Override // okhttp3.internal.concurrent.Task
        public final long a() {
            this.f14403e.countDown();
            return -1;
        }
    }

    public TaskQueue(TaskRunner r22, String r32) {
        l.g(r22, "taskRunner");
        l.g(r32, "name");
        this.f14397a = r22;
        this.f14398b = r32;
        this.f14401e = new ArrayList();
    }

    public static /* synthetic */ void d(TaskQueue r22, Task r32) {
        r22.c(r32, 0);
    }

    public final void a() {
        byte[] r02 = Util.f14379a;
        TaskRunner r03 = this.f14397a;
        monitor-enter(r03);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (b() == false) goto L10;
        this.f14397a.d(this);     // Catch: Throwable -> L8
    L10:
        monitor-exit(r03);
    }

    public final boolean b() {
        Task r02 = this.f14400d;
        if (r02 != null) goto L5;
    L7:
        ArrayList r03 = this.f14401e;
        int r22 = r03.size() - 1;
        boolean r32 = false;
        if (r22 < 0) goto L18;
    L9:
        int r42 = r22 - 1;
        if (((Task) r03.get(r22)).f14394b == false) goto L15;
        Task r33 = (Task) r03.get(r22);
        TaskRunner.f14405h.getClass();
        if (TaskRunner.j.isLoggable(Level.FINE) == false) goto L14;
        TaskLoggerKt.a(r33, this, "canceled");
    L14:
        r03.remove(r22);
        r32 = true;
    L15:
        if (r42 < 0) goto L18;
        r22 = r42;
    L18:
        return r32;
    L5:
        if (r02.f14394b == false) goto L7;
        this.f14402f = true;
        goto L7
    }

    public final void c(Task r32, long r42) {
        l.g(r32, "task");
        TaskRunner r02 = this.f14397a;
        monitor-enter(r02);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.f14399c == false) goto L22;
        if (r32.f14394b == false) goto L16;
        TaskRunner.f14405h.getClass();     // Catch: Throwable -> L12
        if (TaskRunner.j.isLoggable(Level.FINE) == false) goto L14;
        TaskLoggerKt.a(r32, this, "schedule canceled (queue is shutdown)");     // Catch: Throwable -> L12
    L14:
        monitor-exit(r02);
        return;
    L16:
        TaskRunner.f14405h.getClass();     // Catch: Throwable -> L12
        if (TaskRunner.j.isLoggable(Level.FINE) == false) goto L20;
        TaskLoggerKt.a(r32, this, "schedule failed (queue is shutdown)");     // Catch: Throwable -> L12
    L20:
        throw new RejectedExecutionException();     // Catch: Throwable -> L12
    L22:
        if (e(r32, r42, false) == false) goto L24;
        this.f14397a.d(this);     // Catch: Throwable -> L12
    L24:
        monitor-exit(r02);
    }

    public final boolean e(Task r11, long r12, boolean r14) {
        l.g(r11, "task");
        TaskQueue r02 = r11.f14395c;
        if (r02 == this) goto L7;
        if (r02 != null) goto L37;
        r11.f14395c = this;
        goto L7
    L37:
        throw new IllegalStateException("task is in multiple queues");
    L7:
        TaskRunner.RealBackend r03 = this.f14397a.f14407a;
        long r04 = System.nanoTime();
        long r22 = r04 + r12;
        ArrayList r42 = this.f14401e;
        int r52 = r42.indexOf(r11);
        if (r52 != (-1)) goto L10;
    L16:
        r11.f14396d = r22;
        TaskRunner.f14405h.getClass();
        if (TaskRunner.j.isLoggable(Level.FINE) == false) goto L22;
        if (r14 == false) goto L20;
        String r142 = l.k(TaskLoggerKt.b(r22 - r04), "run again after ");
    L21:
        TaskLoggerKt.a(r11, this, r142);
        goto L22
    L20:
        r142 = l.k(TaskLoggerKt.b(r22 - r04), "scheduled after ");
    L22:
        Iterator r143 = r42.iterator();
        int r23 = 0;
    L24:
        if (r143.hasNext() == false) goto L29;
        if ((((Task) r143.next()).f14396d - r04) > r12) goto L30;
        r23 = r23 + 1;
    L30:
        if (r23 != (-1)) goto L32;
        r23 = r42.size();
    L32:
        r42.add(r23, r11);
        if (r23 != 0) goto L40;
        return true;
    L40:
        return false;
    L29:
        r23 = -1;
        goto L30
    L10:
        if (r11.f14396d > r22) goto L15;
        TaskRunner.f14405h.getClass();
        if (TaskRunner.j.isLoggable(Level.FINE) == false) goto L14;
        TaskLoggerKt.a(r11, this, "already scheduled");
    L14:
        return false;
    L15:
        r42.remove(r52);
        goto L16
    }

    public final void f() {
        byte[] r02 = Util.f14379a;
        TaskRunner r03 = this.f14397a;
        monitor-enter(r03);
        this.f14399c = true;     // Catch: Throwable -> L9
        if (b() == false) goto L11;
        this.f14397a.d(this);     // Catch: Throwable -> L9
    L11:
        monitor-exit(r03);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final String toString() {
        return this.f14398b;
    }
}
