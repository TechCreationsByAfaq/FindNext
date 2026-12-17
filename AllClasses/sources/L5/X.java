package L5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public abstract class X implements Runnable, Comparable, S {
    private volatile Object _heap;

    /* renamed from: a, reason: collision with root package name */
    public long f3573a;

    /* renamed from: b, reason: collision with root package name */
    public int f3574b;

    public X(long r12) {
        this.f3573a = r12;
        this.f3574b = -1;
    }

    @Override // L5.S
    public final void a() {
        monitor-enter(this);
        Object r02 = this._heap;     // Catch: Throwable -> L10
        C.y r12 = F.f3542b;     // Catch: Throwable -> L10
        if (r02 != r12) goto L8;
        monitor-exit(this);
        return;
    L8:
        if ((r02 instanceof Y) == false) goto L12;
        Y r03 = (Y) r02;     // Catch: Throwable -> L10
    L13:
        if (r03 == null) goto L15;
        r03.b(this);     // Catch: Throwable -> L10
    L15:
        this._heap = r12;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L12:
        r03 = null;
    L10:
        th = move-exception;
        throw th;
    }

    public final Q5.u c() {
        Object r02 = this._heap;
        if ((r02 instanceof Q5.u) == true) goto L7;
        return null;
    L7:
        return (Q5.u) r02;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r52) {
        long r02 = this.f3573a - ((X) r52).f3573a;
        if (r02 <= 0) goto L5;
        return 1;
    L5:
        if (r02 >= 0) goto L7;
        return -1;
    L7:
        return 0;
    }

    public final int d(long r9, Y r11, Z r12) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this._heap != F.f3542b) goto L8;
        monitor-exit(this);
        return 2;
    L8:
        monitor-enter(r11);     // Catch: Throwable -> L22
        X[] r02 = r11.f6001a;     // Catch: Throwable -> L27
        if (r02 == null) goto L12;
        X r03 = r02[0];     // Catch: Throwable -> L27
    L13:
        AtomicReferenceFieldUpdater r22 = Z.f3576e;     // Catch: Throwable -> L27
        r12.getClass();     // Catch: Throwable -> L27
        if (Z.f3578l.get(r12) != 1) goto L17;
        boolean r122 = true;
    L18:
        if (r122 == false) goto L25;
        monitor-exit(r11);     // Catch: Throwable -> L22
        monitor-exit(this);
        return 1;
    L25:
        if (r03 != null) goto L29;
        r11.f3575c = r9;     // Catch: Throwable -> L27
    L36:
        long r92 = this.f3573a;     // Catch: Throwable -> L27
        long r42 = r11.f3575c;     // Catch: Throwable -> L27
        if ((r92 - r42) >= 0) goto L39;
        this.f3573a = r42;     // Catch: Throwable -> L27
    L39:
        r11.a(this);     // Catch: Throwable -> L27
        monitor-exit(r11);     // Catch: Throwable -> L22
        monitor-exit(this);
        return 0;
    L29:
        long r43 = r03.f3573a;     // Catch: Throwable -> L27
        if ((r43 - r9) >= 0) goto L34;
        r9 = r43;
    L34:
        if ((r9 - r11.f3575c) <= 0) goto L36;
        r11.f3575c = r9;     // Catch: Throwable -> L27
        goto L36
    L17:
        r122 = false;
        goto L18
    L12:
        r03 = null;
    L27:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    }

    public final void e(Y r32) {
        if (this._heap == F.f3542b) goto L7;
        this._heap = r32;
        return;
    L7:
        throw new IllegalArgumentException("Failed requirement.");
    }

    public String toString() {
        return "Delayed[nanos=" + this.f3573a + ']';
    }
}
