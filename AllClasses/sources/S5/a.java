package S5;

import C.y;
import Q5.p;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.x;

/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6766n = null;

    /* renamed from: a, reason: collision with root package name */
    public final m f6767a;

    /* renamed from: b, reason: collision with root package name */
    public final x f6768b;

    /* renamed from: c, reason: collision with root package name */
    public b f6769c;

    /* renamed from: d, reason: collision with root package name */
    public long f6770d;

    /* renamed from: e, reason: collision with root package name */
    public long f6771e;

    /* renamed from: f, reason: collision with root package name */
    public int f6772f;
    private volatile int indexInArray;

    /* renamed from: l, reason: collision with root package name */
    public boolean f6773l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f6774m;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    static {
        f6766n = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl$volatile");
    }

    public a(c r32, int r42) {
        this.f6774m = r32;
        setDaemon(true);
        setContextClassLoader(r32.getClass().getClassLoader());
        this.f6767a = new m();
        this.f6768b = new x();
        this.f6769c = b.f6778d;
        this.nextParkedWorker = c.f6784p;
        int r33 = (int) System.nanoTime();
        if (r33 != 0) goto L6;
        r33 = 42;
    L6:
        this.f6772f = r33;
        f(r42);
    }

    public final i a(boolean r13) {
        b r02 = this.f6769c;
        b r12 = b.f6775a;
        i r22 = null;
        m r32 = this.f6767a;
        boolean r42 = true;
        c r52 = this.f6774m;
        if (r02 == r12) goto L36;
        AtomicLongFieldUpdater r03 = c.f6782n;
    L6:
        c r7 = this.f6774m;
        long r8 = r03.get(r7);
        if (((int) ((9223367638808264704L & r8) >> 42)) == 0) goto L8;
        if (c.f6782n.compareAndSet(r7, r8, r8 - 4398046511104L) == false) goto L6;
        this.f6769c = b.f6775a;
        goto L36
    L8:
        r32.getClass();
    L9:
        AtomicReferenceFieldUpdater r132 = m.f6807b;
        i r04 = (i) r132.get(r32);
        if (r04 == null) goto L20;
        if (r04.f6798b != true) goto L20;
    L15:
        if (r132.compareAndSet(r32, r04, null) == true) goto L16;
        if (r132.get(r32) == r04) goto L15;
    L16:
        r22 = r04;
    L28:
        if (r22 != null) goto L71;
        i r23 = (i) r52.f6790f.d();
        if (r23 == null) goto L32;
        return r23;
    L32:
        return i(1);
    L71:
        return r22;
    L20:
        int r133 = m.f6809d.get(r32);
        int r05 = m.f6808c.get(r32);
    L21:
        if (r133 == r05) goto L28;
        if (m.f6810e.get(r32) == 0) goto L28;
        r05 = r05 - 1;
        i r14 = r32.c(r05, true);
        if (r14 == null) goto L21;
        r22 = r14;
    L36:
        if (r13 == true) goto L38;
        i r134 = e();
        if (r134 == null) goto L58;
        return r134;
    L58:
        return i(3);
    L38:
        if (d(r52.f6785a * 2) == 0) goto L41;
        r42 = false;
    L41:
        if (r42 == false) goto L45;
        i r135 = e();
        if (r135 == null) goto L45;
        return r135;
    L45:
        r32.getClass();
        i r136 = (i) m.f6807b.getAndSet(r32, null);
        if (r136 != null) goto L48;
        r136 = r32.b();
    L48:
        if (r136 != null) goto L74;
        if (r42 == true) goto L58;
        i r137 = e();
        if (r137 == null) goto L58;
        return r137;
    L74:
        return r136;
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int r42) {
        int r02 = this.f6772f;
        int r03 = r02 ^ (r02 << 13);
        int r04 = r03 ^ (r03 >> 17);
        int r05 = r04 ^ (r04 << 5);
        this.f6772f = r05;
        int r12 = r42 - 1;
        if ((r12 & r42) != 0) goto L7;
        return r05 & r12;
    L7:
        return (r05 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) % r42;
    }

    public final i e() {
        int r02 = d(2);
        c r12 = this.f6774m;
        if (r02 != 0) goto L9;
        i r03 = (i) r12.f6789e.d();
        if (r03 == null) goto L8;
        return r03;
    L8:
        return (i) r12.f6790f.d();
    L9:
        i r04 = (i) r12.f6790f.d();
        if (r04 == null) goto L13;
        return r04;
    L13:
        return (i) r12.f6789e.d();
    }

    public final void f(int r32) {
        StringBuilder r02 = new StringBuilder();
        r02.append(this.f6774m.f6788d);
        r02.append("-worker-");
        if (r32 != 0) goto L5;
        String r12 = "TERMINATED";
    L6:
        r02.append(r12);
        setName(r02.toString());
        this.indexInArray = r32;
        return;
    L5:
        r12 = String.valueOf(r32);
        goto L6
    }

    public final void g(Object r12) {
        this.nextParkedWorker = r12;
    }

    public final boolean h(b r7) {
        b r02 = this.f6769c;
        if (r02 != b.f6775a) goto L5;
        boolean r12 = true;
    L6:
        if (r12 == false) goto L8;
        c.f6782n.addAndGet(this.f6774m, 4398046511104L);
    L8:
        if (r02 == r7) goto L10;
        this.f6769c = r7;
    L10:
        return r12;
    L5:
        r12 = false;
        goto L6
    }

    public final i i(int r21) {
        AtomicLongFieldUpdater r22 = c.f6782n;
        c r32 = this.f6774m;
        int r23 = (int) (r22.get(r32) & 2097151);
        if (r23 >= 2) goto L5;
        return null;
    L5:
        int r6 = d(r23);
        int r10 = 0;
        long r11 = Long.MAX_VALUE;
    L6:
        if (r10 >= r23) goto L61;
        r6 = r6 + 1;
        if (r6 <= r23) goto L10;
        r6 = 1;
    L10:
        a r42 = (a) r32.f6791l.b(r6);
        if (r42 == null) goto L59;
        if (r42 == this) goto L59;
        m r43 = r42.f6767a;
        if (r21 != 3) goto L16;
        i r7 = r43.b();
    L28:
        x r15 = this.f6768b;
        if (r7 == null) goto L32;
        r15.f12981a = r7;
        long r8 = -1;
    L50:
        if (r8 == (-1)) goto L51;
        if (r8 <= 0) goto L59;
        r11 = Math.min(r11, r8);
        goto L59
    L51:
        i r12 = (i) r15.f12981a;
        r15.f12981a = null;
        return r12;
    L32:
        AtomicReferenceFieldUpdater r72 = m.f6807b;
        i r13 = (i) r72.get(r43);
        long r18 = -2;
        if (r13 == null) goto L48;
        if (r13.f6798b == false) goto L38;
        int r14 = 1;
    L40:
        if ((r14 & r21) == 0) goto L48;
        k.f6805f.getClass();
        long r182 = System.nanoTime() - r13.f6797a;
        long r82 = k.f6801b;
        if (r182 < r82) goto L44;
    L46:
        if (r72.compareAndSet(r43, r13, null) == true) goto L47;
        if (r72.get(r43) == r13) goto L46;
    L47:
        r15.f12981a = r13;
        r18 = -1;
        goto L48
    L44:
        r18 = r82 - r182;
        goto L48
    L38:
        r14 = 2;
    L48:
        r8 = r18;
        goto L50
    L16:
        r43.getClass();
        int r73 = m.f6809d.get(r43);
        int r83 = m.f6808c.get(r43);
        if (r21 != 1) goto L19;
        boolean r9 = true;
    L20:
        if (r73 == r83) goto L24;
        if (r9 == true) goto L23;
    L25:
        int r152 = r73 + 1;
        r7 = r43.c(r73, r9);
        if (r7 != null) goto L28;
        r73 = r152;
        goto L20
    L23:
        if (m.f6810e.get(r43) != 0) goto L25;
    L24:
        r7 = null;
        goto L28
    L19:
        r9 = false;
    L59:
        r10 = r10 + 1;
        goto L6
    L61:
        if (r11 != Long.MAX_VALUE) goto L64;
        r11 = 0;
    L64:
        this.f6771e = r11;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean r22 = false;
    L3:
        boolean r02 = r22;
    L4:
        c r32 = this.f6774m;
        r32.getClass();
        if (c.f6783o.get(r32) == 1) goto L103;
        b r33 = this.f6769c;
        b r52 = b.f6779e;
        if (r33 == r52) goto L103;
        i r34 = a(this.f6773l);
        if (r34 != null) goto L11;
        this.f6773l = r22;
        if (this.f6771e != 0) goto L40;
        Object r35 = this.nextParkedWorker;
        y r53 = c.f6784p;
        if (r35 == r53) goto L46;
        boolean r36 = true;
    L48:
        if (r36 == true) goto L55;
        c r37 = this.f6774m;
        r37.getClass();
        if (this.nextParkedWorker != r53) goto L102;
    L52:
        AtomicLongFieldUpdater r12 = c.f6781m;
        long r14 = r12.get(r37);
        int r54 = this.indexInArray;
        this.nextParkedWorker = r37.f6791l.b((int) (r14 & 2097151));
        if (r12.compareAndSet(r37, r14, ((2097152 + r14) & (-2097152)) | r54) == false) goto L52;
    L102:
        r22 = r22;
        goto L4
    L55:
        f6766n.set(this, -1);
    L57:
        if (this.nextParkedWorker == c.f6784p) goto L102;
        AtomicIntegerFieldUpdater r38 = f6766n;
        if (r38.get(this) != (-1)) goto L102;
        c r6 = this.f6774m;
        r6.getClass();
        AtomicIntegerFieldUpdater r7 = c.f6783o;
        if (r7.get(r6) == 1) goto L102;
        b r62 = this.f6769c;
        b r122 = b.f6779e;
        if (r62 == r122) goto L102;
        h(b.f6777c);
        Thread.interrupted();
        if (this.f6770d != 0) goto L69;
        AtomicIntegerFieldUpdater r16 = r38;
        this.f6770d = System.nanoTime() + this.f6774m.f6787c;
    L70:
        LockSupport.parkNanos(this.f6774m.f6787c);
        if ((System.nanoTime() - this.f6770d) < 0) goto L100;
        this.f6770d = 0;
        c r23 = this.f6774m;
        p r39 = r23.f6791l;
        monitor-enter(r39);
        if (r7.get(r23) != 1) goto L77;
        boolean r63 = true;
    L78:
        if (r63 == false) goto L81;
        monitor-exit(r39);
        goto L100
    L81:
        AtomicLongFieldUpdater r64 = c.f6782n;     // Catch: Throwable -> L93
        if (((int) (r64.get(r23) & 2097151)) > r23.f6785a) goto L87;
        monitor-exit(r39);
        goto L100
    L87:
        if (r16.compareAndSet(this, -1, 1) == true) goto L90;
        monitor-exit(r39);
        goto L100
    L90:
        int r72 = this.indexInArray;     // Catch: Throwable -> L93
        boolean r13 = false;
        f(0);     // Catch: Throwable -> L93
        r23.e(this, r72, 0);     // Catch: Throwable -> L93
        int r65 = (int) (r64.getAndDecrement(r23) & 2097151);     // Catch: Throwable -> L93
        if (r65 == r72) goto L95;
        Object r142 = r23.f6791l.b(r65);     // Catch: Throwable -> L93
        kotlin.jvm.internal.l.d(r142);     // Catch: Throwable -> L93
        a r143 = (a) r142;     // Catch: Throwable -> L93
        r23.f6791l.c(r72, r143);     // Catch: Throwable -> L93
        r143.f(r72);     // Catch: Throwable -> L93
        r23.e(r143, r65, r72);     // Catch: Throwable -> L93
    L95:
        r23.f6791l.c(r65, null);     // Catch: Throwable -> L93
        monitor-exit(r39);
        this.f6769c = r122;
    L101:
        r22 = r13;
        goto L57
    L77:
        r63 = false;
    L93:
        th = move-exception;
        throw th;
    L100:
        r13 = false;
        goto L101
    L69:
        r16 = r38;
        goto L70
    L46:
        r36 = r22;
        goto L48
    L40:
        if (r02 == true) goto L42;
        r02 = true;
        goto L4
    L42:
        h(b.f6777c);
        Thread.interrupted();
        LockSupport.parkNanos(this.f6771e);
        this.f6771e = 0;
        goto L3
    L11:
        this.f6771e = 0;
        this.f6770d = 0;
        if (this.f6769c != b.f6777c) goto L14;
        this.f6769c = b.f6776b;
    L14:
        boolean r03 = r34.f6798b;
        c r42 = this.f6774m;
        if (r03 == true) goto L17;
        r42.getClass();
        r34.run();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        Thread r04 = Thread.currentThread();
        r04.getUncaughtExceptionHandler().uncaughtException(r04, th);
        goto L3
    L17:
        if (h(b.f6776b) == true) goto L19;
    L25:
        r42.getClass();
        r34.run();     // Catch: Throwable -> L28
    L30:
        c.f6782n.addAndGet(r42, -2097152);
        if (this.f6769c == r52) goto L3;
        this.f6769c = b.f6778d;
    L28:
        th = move-exception;
        Thread r05 = Thread.currentThread();
        r05.getUncaughtExceptionHandler().uncaughtException(r05, th);
        goto L30
    L19:
        if (r42.h() == true) goto L25;
        if (r42.f(c.f6782n.get(r42)) == true) goto L25;
        r42.h();
    L103:
        h(b.f6779e);
    }
}
