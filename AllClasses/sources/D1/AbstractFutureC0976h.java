package d1;

import S0.r;
import d4.AbstractC0984a;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: d1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractFutureC0976h implements Future {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f11039d = false;

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f11040e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0984a f11041f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final Object f11042l = null;

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f11043a;

    /* renamed from: b, reason: collision with root package name */
    public volatile C0972d f11044b;

    /* renamed from: c, reason: collision with root package name */
    public volatile C0975g f11045c;

    static {
        f11039d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        f11040e = Logger.getLogger(AbstractFutureC0976h.class.getName());
        AbstractC0984a r42 = new C0973e(AtomicReferenceFieldUpdater.newUpdater(C0975g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C0975g.class, C0975g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0976h.class, C0975g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0976h.class, C0972d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFutureC0976h.class, Object.class, "a"));     // Catch: Throwable -> L5
        th = null;
    L7:
        f11041f = r42;
        if (th == null) goto L10;
        f11040e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
    L10:
        f11042l = new Object();
        return;
    L5:
        th = th;
        r42 = new C0974f();
        goto L7
    }

    public static void c(AbstractFutureC0976h r52) {
    L2:
        C0975g r02 = r52.f11045c;
        if (f11041f.k(r52, r02, C0975g.f11036c) == false) goto L2;
    L5:
        if (r02 == null) goto L10;
        Thread r22 = r02.f11037a;
        if (r22 == null) goto L9;
        r02.f11037a = null;
        LockSupport.unpark(r22);
    L9:
        r02 = r02.f11038b;
        goto L5
    L10:
        r52.b();
    L11:
        C0972d r03 = r52.f11044b;
        if (f11041f.i(r52, r03) == false) goto L11;
        C0972d r53 = null;
    L14:
        if (r03 == null) goto L16;
        C0972d r23 = r03.f11031a;
        r03.f11031a = r53;
        r53 = r03;
        r03 = r23;
    L16:
        if (r53 == null) goto L17;
        r53 = r53.f11031a;
        throw null;     // Catch: RuntimeException -> L20
    L20:
        e = move-exception;
        f11040e.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", e);
        goto L16
    }

    public static Object d(Object r22) {
        if ((r22 instanceof C0969a) == false) goto L5;
        CancellationException r23 = ((C0969a) r22).f11028b;
        CancellationException r02 = new CancellationException("Task was cancelled.");
        r02.initCause(r23);
        throw r02;
    L5:
        if ((r22 instanceof C0971c) == true) goto L11;
        if (r22 != f11042l) goto L14;
        return null;
    L14:
        return r22;
    L11:
        throw new ExecutionException(((C0971c) r22).f11029a);
    }

    public static Object e(AbstractFutureC0976h r12) {
        boolean r02 = false;
    L12:
        Object r13 = r12.get();     // Catch: Throwable -> L7 InterruptedException -> L11
    L4:
        if (r02 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r13;
    L11:
        r02 = true;
    L7:
        th = move-exception;
        if (r02 == false) goto L10;
        Thread.currentThread().interrupt();
    L10:
        throw th;
    }

    public final void a(StringBuilder r42) {
        Object r12 = e(this);     // Catch: RuntimeException -> L9 ExecutionException -> L11 CancellationException -> L14
        r42.append("SUCCESS, result=[");     // Catch: RuntimeException -> L9 ExecutionException -> L11 CancellationException -> L14
        if (r12 != this) goto L6;
        String r13 = "this future";
    L7:
        r42.append(r13);     // Catch: RuntimeException -> L9 ExecutionException -> L11 CancellationException -> L14
        r42.append("]");     // Catch: RuntimeException -> L9 ExecutionException -> L11 CancellationException -> L14
    L21:
        return;
    L6:
        r13 = String.valueOf(r12);     // Catch: RuntimeException -> L9 ExecutionException -> L11 CancellationException -> L14
    L14:
        r42.append("CANCELLED");
        return;
    L9:
        e = move-exception;
        r42.append("UNKNOWN, cause=[");
        r42.append(e.getClass());
        r42.append(" thrown from get()]");
        return;
    L11:
        e = move-exception;
        r42.append("FAILURE, cause=[");
        r42.append(e.getCause());
        r42.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean r6) {
        Object r02 = this.f11043a;
        if (r02 == null) goto L5;
        return false;
    L5:
        if (f11039d == false) goto L7;
        C0969a r22 = new C0969a(r6, new CancellationException("Future.cancel() was called."));
    L11:
        if (f11041f.j(this, r02, r22) == false) goto L15;
        c(this);
        return true;
    L15:
        return false;
    L7:
        if (r6 == false) goto L9;
        r22 = C0969a.f11025c;
        goto L11
    L9:
        r22 = C0969a.f11026d;
        goto L11
    }

    public final void f(C0975g r52) {
        r52.f11037a = null;
    L3:
        C0975g r53 = this.f11045c;
        if (r53 == C0975g.f11036c) goto L5;
        C0975g r12 = null;
    L7:
        if (r53 == null) goto L19;
        C0975g r22 = r53.f11038b;
        if (r53.f11037a == null) goto L11;
        r12 = r53;
    L18:
        r53 = r22;
        goto L7
    L11:
        if (r12 == null) goto L16;
        r12.f11038b = r22;
        if (r12.f11037a != null) goto L18;
    L16:
        if (f11041f.k(this, r53, r22) == true) goto L18;
    L19:
        return;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long r13, TimeUnit r15) {
        long r02 = r15.toNanos(r13);
        if (Thread.interrupted() == true) goto L69;
        Object r22 = this.f11043a;
        if (r22 == null) goto L9;
        return d(r22);
    L9:
        if (r02 <= 0) goto L11;
        long r42 = System.nanoTime() + r02;
    L13:
        if (r02 < 1000) goto L35;
        C0975g r8 = this.f11045c;
        C0975g r9 = C0975g.f11036c;
        if (r8 == r9) goto L33;
        C0975g r10 = new C0975g();
    L17:
        AbstractC0984a r11 = f11041f;
        r11.N(r10, r8);
        if (r11.k(this, r8, r10) == true) goto L19;
        r8 = this.f11045c;
        if (r8 != r9) goto L17;
    L19:
        LockSupport.parkNanos(this, r02);
        if (Thread.interrupted() == true) goto L28;
        Object r03 = this.f11043a;
        if (r03 != null) goto L24;
        r02 = r42 - System.nanoTime();
        if (r02 >= 1000) goto L19;
        f(r10);
        goto L35
    L24:
        return d(r03);
    L28:
        f(r10);
        throw new InterruptedException();
    L33:
        return d(this.f11043a);
    L35:
        if (r02 <= 0) goto L45;
        Object r04 = this.f11043a;
        if (r04 != null) goto L39;
        if (Thread.interrupted() == true) goto L44;
        r02 = r42 - System.nanoTime();
        goto L35
    L44:
        throw new InterruptedException();
    L39:
        return d(r04);
    L45:
        String r43 = toString();
        String r52 = r15.toString();
        Locale r82 = Locale.ROOT;
        String r53 = r52.toLowerCase(r82);
        String r14 = "Waited " + r13 + " " + r15.toString().toLowerCase(r82);
        if ((r02 + 1000) >= 0) goto L63;
        String r142 = r.q(r14, " (plus ");
        long r05 = -r02;
        long r83 = r15.convert(r05, TimeUnit.NANOSECONDS);
        long r06 = r05 - r15.toNanos(r83);
        if (r83 != 0) goto L50;
    L53:
        boolean r23 = true;
    L54:
        if (r83 <= 0) goto L59;
        String r143 = r142 + r83 + " " + r53;
        if (r23 == false) goto L58;
        r143 = r.q(r143, ",");
    L58:
        r142 = r.q(r143, " ");
    L59:
        if (r23 == false) goto L61;
        r142 = r142 + r06 + " nanoseconds ";
    L61:
        r14 = r.q(r142, "delay)");
        goto L63
    L50:
        if (r06 > 1000) goto L53;
        r23 = false;
    L63:
        if (isDone() == false) goto L67;
        throw new TimeoutException(r.q(r14, " but future completed as timeout expired"));
    L67:
        throw new TimeoutException(r.r(r14, " for ", r43));
    L11:
        r42 = 0;
        goto L13
    L69:
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f11043a instanceof C0969a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.f11043a == null) goto L5;
        return true;
    L5:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(super.toString());
        r02.append("[status=");
        if ((this.f11043a instanceof C0969a) == false) goto L6;
        r02.append("CANCELLED");
    L23:
        r02.append("]");
        return r02.toString();
    L6:
        if (isDone() == false) goto L25;
        a(r02);
        goto L23
    L25:
    L13:
        e = move-exception;
        String r12 = "Exception thrown from implementation: " + e.getClass();
    L15:
        if (r12 == null) goto L20;
        if (r12.isEmpty() == true) goto L20;
        r02.append("PENDING, info=[");
        r02.append(r12);
        r02.append("]");
    L20:
        if (isDone() == false) goto L22;
        a(r02);
        goto L23
    L22:
        r02.append("PENDING");
        goto L23
    L9:
        if ((this instanceof ScheduledFuture) == false) goto L12;
        r12 = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";     // Catch: RuntimeException -> L13
        goto L15
    L12:
        r12 = null;
        goto L15
    }

    public void b() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        if (Thread.interrupted() == true) goto L26;
        Object r02 = this.f11043a;
        if (r02 != null) goto L7;
        C0975g r03 = this.f11045c;
        C0975g r12 = C0975g.f11036c;
        if (r03 == r12) goto L24;
        C0975g r22 = new C0975g();
    L11:
        AbstractC0984a r32 = f11041f;
        r32.N(r22, r03);
        if (r32.k(this, r03, r22) == true) goto L13;
        r03 = this.f11045c;
        if (r03 != r12) goto L11;
    L13:
        LockSupport.park(this);
        if (Thread.interrupted() == true) goto L19;
        Object r04 = this.f11043a;
        if (r04 == null) goto L13;
        return d(r04);
    L19:
        f(r22);
        throw new InterruptedException();
    L24:
        return d(this.f11043a);
    L7:
        return d(r02);
    L26:
        throw new InterruptedException();
    }
}
