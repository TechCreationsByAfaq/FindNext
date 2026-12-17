package S5;

import A.AbstractC0028w;
import C.y;
import L5.F;
import Q5.p;
import S0.r;
import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class c implements Executor, Closeable {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6781m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6782n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6783o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final y f6784p = null;
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f6785a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6786b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6787c;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final String f6788d;

    /* renamed from: e, reason: collision with root package name */
    public final f f6789e;

    /* renamed from: f, reason: collision with root package name */
    public final f f6790f;

    /* renamed from: l, reason: collision with root package name */
    public final p f6791l;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    static {
        f6781m = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");
        f6782n = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");
        f6783o = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");
        f6784p = new y("NOT_IN_STACK", 7);
    }

    public c(int r32, int r42, long r52, String r7) {
        this.f6785a = r32;
        this.f6786b = r42;
        this.f6787c = r52;
        this.f6788d = r7;
        if (r32 < 1) goto L19;
        if (r42 < r32) goto L17;
        if (r42 > 2097150) goto L15;
        if (r52 <= 0) goto L13;
        this.f6789e = new f();
        this.f6790f = new f();
        this.f6791l = new p((r32 + 1) * 2);
        this.controlState$volatile = r32 << 42;
        return;
    L13:
        throw new IllegalArgumentException(("Idle worker keep alive time " + r52 + " must be positive").toString());
    L15:
        throw new IllegalArgumentException(AbstractC0028w.o("Max pool size ", r42, " should not exceed maximal supported number of threads 2097150").toString());
    L17:
        throw new IllegalArgumentException(AbstractC0028w.n("Max pool size ", r42, r32, " should be greater than or equals to core pool size ").toString());
    L19:
        throw new IllegalArgumentException(AbstractC0028w.o("Core pool size ", r32, " should be at least 1").toString());
    }

    public static /* synthetic */ void d(c r12, Runnable r22, int r32) {
        if ((r32 & 4) == 0) goto L5;
        boolean r33 = false;
    L6:
        r12.c(r22, false, r33);
        return;
    L5:
        r33 = true;
        goto L6
    }

    public final int b() {
        p r02 = this.f6791l;
        monitor-enter(r02);
    L37:
        th = move-exception;
        throw th;
    L6:
        if (f6783o.get(this) != 1) goto L8;
        boolean r12 = true;
    L9:
        if (r12 == false) goto L13;
        monitor-exit(r02);
        return -1;
    L13:
        AtomicLongFieldUpdater r13 = f6782n;     // Catch: Throwable -> L37
        long r42 = r13.get(this);     // Catch: Throwable -> L37
        int r8 = (int) (r42 & 2097151);     // Catch: Throwable -> L37
        int r43 = r8 - ((int) ((r42 & 4398044413952L) >> 21));     // Catch: Throwable -> L37
        if (r43 >= 0) goto L17;
        r43 = 0;
    L17:
        if (r43 < this.f6785a) goto L21;
        monitor-exit(r02);
        return 0;
    L21:
        if (r8 < this.f6786b) goto L24;
        monitor-exit(r02);
        return 0;
    L24:
        int r22 = ((int) (r13.get(this) & 2097151)) + 1;     // Catch: Throwable -> L37
        if (r22 <= 0) goto L40;
        if (this.f6791l.b(r22) != null) goto L40;
        a r52 = new a(this, r22);     // Catch: Throwable -> L37
        this.f6791l.c(r22, r52);     // Catch: Throwable -> L37
        if (r22 != ((int) (2097151 & r13.incrementAndGet(this)))) goto L36;
        int r44 = r43 + 1;
        monitor-exit(r02);
        r52.start();
        return r44;
    L36:
        throw new IllegalArgumentException("Failed requirement.");     // Catch: Throwable -> L37
    L40:
        throw new IllegalArgumentException("Failed requirement.");     // Catch: Throwable -> L37
    L8:
        r12 = false;
        goto L9
    }

    public final void c(Runnable r8, boolean r9, boolean r10) {
        k.f6805f.getClass();
        long r02 = System.nanoTime();
        if ((r8 instanceof i) == false) goto L5;
        i r82 = (i) r8;
        r82.f6797a = r02;
        r82.f6798b = r9;
    L6:
        boolean r92 = r82.f6798b;
        AtomicLongFieldUpdater r03 = f6782n;
        if (r92 == false) goto L9;
        long r12 = r03.addAndGet(this, 2097152);
    L10:
        Thread r32 = Thread.currentThread();
        if ((r32 instanceof a) == false) goto L13;
        a r33 = (a) r32;
    L14:
        if (r33 != null) goto L16;
    L18:
        r33 = null;
    L19:
        if (r33 == null) goto L36;
        b r42 = r33.f6769c;
        if (r42 == b.f6779e) goto L36;
        if (r82.f6798b == false) goto L27;
    L29:
        r33.f6773l = true;
        m r34 = r33.f6767a;
        if (r10 == false) goto L32;
        r82 = r34.a(r82);
        goto L36
    L32:
        r34.getClass();
        i r83 = (i) m.f6807b.getAndSet(r34, r82);
        if (r83 != null) goto L35;
        r82 = null;
        goto L36
    L35:
        r82 = r34.a(r83);
        goto L36
    L27:
        if (r42 != b.f6776b) goto L29;
    L36:
        if (r82 != null) goto L38;
    L45:
        if (r92 == false) goto L54;
        if (h() == false) goto L50;
        return;
    L50:
        if (f(r12) == true) goto L63;
        h();
        return;
    L63:
        return;
    L54:
        if (h() == false) goto L57;
        return;
    L57:
        if (f(r03.get(this)) == true) goto L65;
        h();
        return;
    L65:
        return;
    L38:
        if (r82.f6798b == false) goto L40;
        boolean r84 = this.f6790f.a(r82);
    L41:
        if (r84 == true) goto L45;
        throw new RejectedExecutionException(r.u(new StringBuilder(), this.f6788d, " was terminated"));
    L40:
        r84 = this.f6789e.a(r82);
        goto L41
    L16:
        if (kotlin.jvm.internal.l.c(r33.f6774m, this) == false) goto L18;
    L13:
        r33 = null;
        goto L14
    L9:
        r12 = 0;
        goto L10
    L5:
        r82 = new j(r8, r02, r9);
        goto L6
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (f6783o.compareAndSet(this, 0, 1) == false) goto L66;
        Thread r02 = Thread.currentThread();
        if ((r02 instanceof a) == false) goto L8;
        a r03 = (a) r02;
    L9:
        if (r03 != null) goto L11;
    L13:
        r03 = null;
    L14:
        p r12 = this.f6791l;
        monitor-enter(r12);
        int r42 = (int) (f6782n.get(this) & 2097151);
        monitor-exit(r12);
        if (1 > r42) goto L35;
        int r13 = 1;
    L21:
        Object r52 = this.f6791l.b(r13);
        kotlin.jvm.internal.l.d(r52);
        a r53 = (a) r52;
        if (r53 != r03) goto L24;
    L33:
        if (r13 == r42) goto L35;
        r13 = r13 + 1;
    L24:
        if (r53.getState() == Thread.State.TERMINATED) goto L26;
        LockSupport.unpark(r53);
        r53.join(10000);
        goto L24
    L26:
        m r54 = r53.f6767a;
        f r6 = this.f6790f;
        r54.getClass();
        i r7 = (i) m.f6807b.getAndSet(r54, null);
        if (r7 == null) goto L29;
        r6.a(r7);
    L29:
        i r72 = r54.b();
        if (r72 == null) goto L33;
        r6.a(r72);
    L35:
        this.f6790f.b();
        this.f6789e.b();
    L36:
        if (r03 == null) goto L39;
        i r14 = r03.a(true);
        if (r14 == null) goto L39;
    L56:
        r14.run();     // Catch: Throwable -> L49
    L49:
        th = move-exception;
        Thread r32 = Thread.currentThread();
        r32.getUncaughtExceptionHandler().uncaughtException(r32, th);
    L39:
        r14 = (i) this.f6789e.d();
        if (r14 != null) goto L56;
        r14 = (i) this.f6790f.d();
        if (r14 != null) goto L56;
        if (r03 == null) goto L45;
        r03.h(b.f6779e);
    L45:
        f6781m.set(this, 0);
        f6782n.set(this, 0);
        return;
    L51:
        th = move-exception;
        throw th;
    L11:
        if (kotlin.jvm.internal.l.c(r03.f6774m, this) == false) goto L13;
    L8:
        r03 = null;
        goto L9
    }

    public final void e(a r8, int r9, int r10) {
    L2:
        long r32 = f6781m.get(this);
        int r02 = (int) (2097151 & r32);
        long r12 = (2097152 + r32) & (-2097152);
        if (r02 != r9) goto L16;
        if (r10 != 0) goto L15;
        Object r03 = r8.c();
    L7:
        if (r03 == f6784p) goto L8;
        if (r03 == null) goto L10;
        a r04 = (a) r03;
        int r52 = r04.b();
        if (r52 != 0) goto L13;
        r03 = r04.c();
        goto L7
    L13:
        r02 = r52;
        goto L16
    L10:
        r02 = 0;
        goto L16
    L8:
        r02 = -1;
        goto L16
    L15:
        r02 = r10;
    L16:
        if (r02 < 0) goto L2;
        if (f6781m.compareAndSet(this, r32, r02 | r12) == false) goto L2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r22) {
        d(this, r22, 6);
    }

    public final boolean f(long r42) {
        int r02 = ((int) (2097151 & r42)) - ((int) ((r42 & 4398044413952L) >> 21));
        if (r02 >= 0) goto L5;
        r02 = 0;
    L5:
        int r52 = this.f6785a;
        if (r02 >= r52) goto L13;
        int r03 = b();
        if (r03 != 1) goto L11;
        if (r52 <= 1) goto L11;
        b();
    L11:
        if (r03 <= 0) goto L13;
        return true;
    L13:
        return false;
    }

    public final boolean h() {
    L2:
        AtomicLongFieldUpdater r02 = f6781m;
        long r22 = r02.get(this);
        a r6 = (a) this.f6791l.b((int) (2097151 & r22));
        if (r6 == null) goto L4;
        long r42 = (2097152 + r22) & (-2097152);
        Object r12 = r6.c();
    L6:
        y r9 = f6784p;
        if (r12 == r9) goto L8;
        if (r12 == null) goto L10;
        a r13 = (a) r12;
        int r10 = r13.b();
        if (r10 != 0) goto L13;
        r12 = r13.c();
    L13:
        if (r10 < 0) goto L2;
        if (r02.compareAndSet(this, r22, r42 | r10) == false) goto L2;
        r6.g(r9);
    L17:
        if (r6 == null) goto L18;
        if (a.f6766n.compareAndSet(r6, -1, 0) == false) goto L2;
        LockSupport.unpark(r6);
        return true;
    L18:
        return false;
    L10:
        r10 = 0;
        goto L13
    L8:
        r10 = -1;
        goto L13
    L4:
        r6 = null;
        goto L17
    }

    public final String toString() {
        ArrayList r02 = new ArrayList();
        p r12 = this.f6791l;
        int r22 = r12.a();
        int r32 = 0;
        int r52 = 0;
        int r6 = 0;
        int r7 = 0;
        int r8 = 0;
        int r9 = 1;
    L3:
        if (r9 >= r22) goto L30;
        a r10 = (a) r12.b(r9);
        if (r10 == null) goto L29;
        m r11 = r10.f6767a;
        r11.getClass();
        if (m.f6807b.get(r11) == null) goto L10;
        int r122 = (m.f6808c.get(r11) - m.f6809d.get(r11)) + 1;
    L11:
        int r102 = r10.f6769c.ordinal();
        if (r102 == 0) goto L28;
        if (r102 != 1) goto L15;
        r52 = r52 + 1;
        StringBuilder r103 = new StringBuilder();
        r103.append(r122);
        r103.append('b');
        r02.add(r103.toString());
        goto L29
    L15:
        if (r102 != 2) goto L17;
        r6 = r6 + 1;
        goto L29
    L17:
        if (r102 != 3) goto L19;
        r7 = r7 + 1;
        if (r122 <= 0) goto L29;
        StringBuilder r104 = new StringBuilder();
        r104.append(r122);
        r104.append('d');
        r02.add(r104.toString());
        goto L29
    L19:
        if (r102 != 4) goto L22;
        r8 = r8 + 1;
        goto L29
    L22:
        throw new I0.f();
    L28:
        r32 = r32 + 1;
        StringBuilder r105 = new StringBuilder();
        r105.append(r122);
        r105.append('c');
        r02.add(r105.toString());
        goto L29
    L10:
        r122 = m.f6808c.get(r11) - m.f6809d.get(r11);
    L29:
        r9 = r9 + 1;
        goto L3
    L30:
        long r13 = f6782n.get(this);
        StringBuilder r42 = new StringBuilder();
        r42.append(this.f6788d);
        r42.append('@');
        r42.append(F.n(this));
        r42.append("[Pool Size {core = ");
        int r92 = this.f6785a;
        r42.append(r92);
        r42.append(", max = ");
        r42.append(this.f6786b);
        r42.append("}, Worker States {CPU = ");
        r42.append(r32);
        r42.append(", blocking = ");
        r42.append(r52);
        r42.append(", parked = ");
        r42.append(r6);
        r42.append(", dormant = ");
        r42.append(r7);
        r42.append(", terminated = ");
        r42.append(r8);
        r42.append("}, running workers queues = ");
        r42.append(r02);
        r42.append(", global CPU queue size = ");
        r42.append(this.f6789e.c());
        r42.append(", global blocking queue size = ");
        r42.append(this.f6790f.c());
        r42.append(", Control State {created workers= ");
        r42.append((int) (2097151 & r13));
        r42.append(", blocking tasks = ");
        r42.append((int) ((4398044413952L & r13) >> 21));
        r42.append(", CPUs acquired = ");
        r42.append(r92 - ((int) ((r13 & 9223367638808264704L) >> 42)));
        r42.append("}]");
        return r42.toString();
    }
}
