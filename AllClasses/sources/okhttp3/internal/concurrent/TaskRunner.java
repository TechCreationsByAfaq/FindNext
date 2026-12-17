package okhttp3.internal.concurrent;

import W5.a;
import com.google.android.gms.common.api.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;

/* loaded from: classes.dex */
public final class TaskRunner {

    /* renamed from: h, reason: collision with root package name */
    public static final Companion f14405h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final TaskRunner f14406i = null;
    public static final Logger j = null;

    /* renamed from: a, reason: collision with root package name */
    public final RealBackend f14407a;

    /* renamed from: b, reason: collision with root package name */
    public int f14408b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14409c;

    /* renamed from: d, reason: collision with root package name */
    public long f14410d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f14411e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f14412f;
    public final TaskRunner$runnable$1 g;

    public interface Backend {
    }

    public static final class Companion {
        public /* synthetic */ Companion(int r12) {
            this();
        }

        private Companion() {
        }
    }

    public static final class RealBackend implements Backend {

        /* renamed from: a, reason: collision with root package name */
        public final ThreadPoolExecutor f14413a;

        public RealBackend(a r10) {
            this.f14413a = new ThreadPoolExecutor(0, f.API_PRIORITY_OTHER, 60, TimeUnit.SECONDS, new SynchronousQueue(), r10);
        }

        public final void a(TaskRunner$runnable$1 r22) {
            l.g(r22, "runnable");
            this.f14413a.execute(r22);
        }
    }

    static {
        f14405h = new Companion(0);
        String r22 = l.k(" TaskRunner", Util.f14384f);
        l.g(r22, "name");
        f14406i = new TaskRunner(new RealBackend(new a(r22, true)));
        Logger r02 = Logger.getLogger(TaskRunner.class.getName());
        l.f(r02, "getLogger(TaskRunner::class.java.name)");
        j = r02;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [okhttp3.internal.concurrent.TaskRunner$runnable$1] */
    public TaskRunner(RealBackend r12) {
        this.f14407a = r12;
        this.f14408b = 10000;
        this.f14411e = new ArrayList();
        this.f14412f = new ArrayList();
        this.g = new TaskRunner$runnable$1(this);
    }

    public static final void a(TaskRunner r52, Task r6) {
        r52.getClass();
        byte[] r02 = Util.f14379a;
        Thread r03 = Thread.currentThread();
        String r12 = r03.getName();
        r03.setName(r6.f14393a);
        long r22 = r6.a();     // Catch: Throwable -> L12
        monitor-enter(r52);
        r52.b(r6, r22);     // Catch: Throwable -> L9
        monitor-exit(r52);
        r03.setName(r12);
        return;
    L9:
        th = move-exception;
        throw th;
    L12:
        th = move-exception;
        monitor-enter(r52);
        r52.b(r6, -1);     // Catch: Throwable -> L19
        r03.setName(r12);
        throw th;
    L19:
        th = move-exception;
        throw th;
    }

    public final void b(Task r52, long r6) {
        byte[] r02 = Util.f14379a;
        TaskQueue r03 = r52.f14395c;
        l.d(r03);
        if (r03.f14400d != r52) goto L15;
        boolean r12 = r03.f14402f;
        r03.f14402f = false;
        r03.f14400d = null;
        this.f14411e.remove(r03);
        if (r6 == (-1)) goto L11;
        if (r12 == true) goto L11;
        if (r03.f14399c == true) goto L11;
        r03.e(r52, r6, true);
    L11:
        if (r03.f14401e.isEmpty() == true) goto L16;
        this.f14412f.add(r03);
        return;
    L16:
        return;
    L15:
        throw new IllegalStateException("Check failed.");
    }

    public final Task c() {
        byte[] r02 = Util.f14379a;
    L3:
        ArrayList r03 = this.f14412f;
        if (r03.isEmpty() == true) goto L5;
        RealBackend r22 = this.f14407a;
        long r42 = System.nanoTime();
        Iterator r6 = r03.iterator();
        long r7 = Long.MAX_VALUE;
        Task r9 = null;
    L8:
        if (r6.hasNext() == false) goto L15;
        Task r10 = (Task) ((TaskQueue) r6.next()).f14401e.get(0);
        long r14 = Math.max(0, r10.f14396d - r42);
        if (r14 > 0) goto L11;
        if (r9 != null) goto L13;
        r9 = r10;
        goto L8
    L13:
        boolean r62 = true;
    L16:
        ArrayList r102 = this.f14411e;
        if (r9 != null) goto L18;
        if (this.f14409c == true) goto L29;
        this.f14409c = true;
        this.f14410d = r42 + r7;
        long r43 = r7 / 1000000;     // Catch: InterruptedException -> L45 Throwable -> L59
        Long.signum(r43);
        long r23 = r7 - (1000000 * r43);
        if (r43 > 0) goto L41;
        if (r7 > 0) goto L41;
    L43:
        this.f14409c = false;
    L41:
        wait(r43, (int) r23);     // Catch: InterruptedException -> L45 Throwable -> L59
        goto L43
    L45:
        int r24 = r102.size() - 1;     // Catch: Throwable -> L59
        if (r24 < 0) goto L51;
    L47:
        int r32 = r24 - 1;
        ((TaskQueue) r102.get(r24)).b();     // Catch: Throwable -> L59
        if (r32 < 0) goto L51;
        r24 = r32;
    L51:
        int r25 = r03.size() - 1;     // Catch: Throwable -> L59
        if (r25 < 0) goto L43;
    L53:
        int r33 = r25 - 1;
        TaskQueue r44 = (TaskQueue) r03.get(r25);     // Catch: Throwable -> L59
        r44.b();     // Catch: Throwable -> L59
        if (r44.f14401e.isEmpty() == false) goto L56;
        r03.remove(r25);     // Catch: Throwable -> L59
    L56:
        if (r33 < 0) goto L43;
        r25 = r33;
    L59:
        th = move-exception;
        this.f14409c = false;
        throw th;
    L29:
        if (r7 >= (this.f14410d - r42)) goto L31;
        notify();
    L31:
        return null;
    L18:
        byte[] r34 = Util.f14379a;
        r9.f14396d = -1;
        TaskQueue r35 = r9.f14395c;
        l.d(r35);
        r35.f14401e.remove(r9);
        r03.remove(r35);
        r35.f14400d = r9;
        r102.add(r35);
        if (r62 == false) goto L21;
    L24:
        r22.a(this.g);
    L25:
        return r9;
    L21:
        if (this.f14409c == true) goto L25;
        if (r03.isEmpty() == true) goto L25;
    L11:
        r7 = Math.min(r14, r7);
        goto L8
    L15:
        r62 = false;
        goto L16
    L5:
        return null;
    }

    public final void d(TaskQueue r32) {
        l.g(r32, "taskQueue");
        byte[] r02 = Util.f14379a;
        if (r32.f14400d != null) goto L10;
        boolean r03 = r32.f14401e.isEmpty();
        ArrayList r12 = this.f14412f;
        if (r03 == true) goto L9;
        l.g(r12, "<this>");
        if (r12.contains(r32) == true) goto L10;
        r12.add(r32);
        goto L10
    L9:
        r12.remove(r32);
    L10:
        boolean r33 = this.f14409c;
        RealBackend r04 = this.f14407a;
        if (r33 == false) goto L13;
        notify();
        return;
    L13:
        r04.a(this.g);
    }

    public final TaskQueue e() {
        monitor-enter(this);
        int r02 = this.f14408b;     // Catch: Throwable -> L7
        this.f14408b = r02 + 1;     // Catch: Throwable -> L7
        monitor-exit(this);
        return new TaskQueue(this, l.k(Integer.valueOf(r02), "Q"));
    L7:
        th = move-exception;
        throw th;
    }
}
