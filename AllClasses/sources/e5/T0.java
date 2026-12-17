package e5;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class T0 extends WeakReference {

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f11514f = false;
    public static final RuntimeException g = null;

    /* renamed from: a, reason: collision with root package name */
    public final ReferenceQueue f11515a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f11516b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11517c;

    /* renamed from: d, reason: collision with root package name */
    public final SoftReference f11518d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f11519e;

    static {
        f11514f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));
        RuntimeException r02 = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        r02.setStackTrace(new StackTraceElement[0]);
        g = r02;
    }

    public T0(U0 r32, R0 r42, ReferenceQueue r52, ConcurrentHashMap r6) {
        super(r32, r52);
        this.f11519e = new AtomicBoolean();
        if (f11514f == false) goto L5;
        RuntimeException r02 = new RuntimeException("ManagedChannel allocation site");
    L6:
        this.f11518d = new SoftReference(r02);
        this.f11517c = r42.toString();
        this.f11515a = r52;
        this.f11516b = r6;
        r6.put(this, this);
        a(r52);
        return;
    L5:
        r02 = g;
        goto L6
    }

    public static void a(ReferenceQueue r6) {
    L2:
        T0 r02 = (T0) r6.poll();
        if (r02 == null) goto L9;
        SoftReference r12 = r02.f11518d;
        RuntimeException r22 = (RuntimeException) r12.get();
        super.clear();
        r02.f11516b.remove(r02);
        r12.clear();
        if (r02.f11519e.get() == true) goto L2;
        Level r13 = Level.SEVERE;
        Logger r32 = U0.f11523h;
        if (r32.isLoggable(r13) == false) goto L2;
        LogRecord r52 = new LogRecord(r13, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
        r52.setLoggerName(r32.getName());
        r52.setParameters(new Object[]{r02.f11517c});
        r52.setThrown(r22);
        r32.log(r52);
        goto L2
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        super.clear();
        this.f11516b.remove(this);
        this.f11518d.clear();
        a(this.f11515a);
    }
}
