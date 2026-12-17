package L5;

import d4.AbstractC0984a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p5.C1543i;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public abstract class Z extends AbstractC0284a0 implements K {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3576e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3577f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3578l = null;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        f3576e = AtomicReferenceFieldUpdater.newUpdater(Z.class, Object.class, "_queue$volatile");
        f3577f = AtomicReferenceFieldUpdater.newUpdater(Z.class, Object.class, "_delayed$volatile");
        f3578l = AtomicIntegerFieldUpdater.newUpdater(Z.class, "_isCompleted$volatile");
    }

    @Override // L5.K
    public final void c(long r42, C0309n r6) {
        long r02 = 0;
        if (r42 <= 0) goto L10;
        if (r42 < 9223372036854L) goto L8;
        r02 = Long.MAX_VALUE;
        goto L10
    L8:
        r02 = 1000000 * r42;
    L10:
        if (r02 >= 4611686018427387903L) goto L13;
        long r43 = System.nanoTime();
        V r22 = new V(this, r02 + r43, r6);
        w(r43, r22);
        r6.v(new C0301j(r22, 2));
        return;
    }

    public S d(long r22, I0 r42, InterfaceC1696j r52) {
        return H.f3552a.d(r22, r42, r52);
    }

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r12, Runnable r22) {
        s(r22);
    }

    @Override // L5.AbstractC0284a0
    public final long p() {
        if (q() == false) goto L5;
        return 0;
    L5:
        t();
    L6:
        AtomicReferenceFieldUpdater r02 = f3576e;
        Object r32 = r02.get(this);
        C.y r42 = F.f3543c;
        X r52 = null;
        if (r32 == null) goto L8;
        if ((r32 instanceof Q5.l) == true) goto L11;
        if (r32 == r42) goto L8;
    L24:
        if (r02.compareAndSet(this, r32, null) == true) goto L25;
        if (r02.get(this) == r32) goto L24;
    L25:
        Runnable r7 = (Runnable) r32;
    L26:
        if (r7 == null) goto L29;
        r7.run();
        return 0;
    L29:
        C1543i r33 = this.f3583c;
        if (r33 != null) goto L33;
    L31:
        long r8 = Long.MAX_VALUE;
    L37:
        if (r8 == 0) goto L82;
        Object r03 = r02.get(this);
        if (r03 != null) goto L42;
    L48:
        Y r04 = (Y) f3577f.get(this);
        if (r04 == null) goto L80;
        monitor-enter(r04);
        X[] r34 = r04.f6001a;     // Catch: Throwable -> L58
        if (r34 == null) goto L54;
        r52 = r34[0];     // Catch: Throwable -> L58
    L54:
        monitor-exit(r04);
        if (r52 == null) goto L80;
        return AbstractC0984a.q(r52.f3573a - System.nanoTime(), 0);
    L58:
        th = move-exception;
        throw th;
    L80:
        return Long.MAX_VALUE;
    L42:
        if ((r03 instanceof Q5.l) == false) goto L46;
        long r35 = Q5.l.f5985f.get((Q5.l) r03);
        if (((int) (1073741823 & r35)) == ((int) ((r35 & 1152921503533105152L) >> 30))) goto L48;
        return 0;
    L46:
        if (r03 == r42) goto L80;
        return 0;
    L82:
        return 0;
    L33:
        if (r33.isEmpty() == true) goto L31;
        r8 = 0;
        goto L37
    L11:
        Q5.l r6 = (Q5.l) r32;
        Object r72 = r6.d();
        if (r72 != Q5.l.g) goto L13;
        Q5.l r62 = r6.c();
    L16:
        if (r02.compareAndSet(this, r32, r62) == true) goto L6;
        if (r02.get(this) == r32) goto L16;
    L13:
        r7 = (Runnable) r72;
    L8:
        r7 = null;
        goto L26
    }

    public void s(Runnable r22) {
        t();
        if (u(r22) == false) goto L7;
        Thread r23 = m();
        if (Thread.currentThread() == r23) goto L9;
        LockSupport.unpark(r23);
        return;
    L9:
        return;
    L7:
        G.f3549m.s(r22);
    }

    @Override // L5.AbstractC0284a0
    public void shutdown() {
        G0.f3551a.set(null);
        f3578l.set(this, 1);
    L3:
        AtomicReferenceFieldUpdater r02 = f3576e;
        Object r32 = r02.get(this);
        C.y r42 = F.f3543c;
        if (r32 == null) goto L6;
        if ((r32 instanceof Q5.l) == true) goto L13;
        if (r32 == r42) goto L20;
        Q5.l r43 = new Q5.l(8, true);
        r43.a((Runnable) r32);
    L18:
        if (r02.compareAndSet(this, r32, r43) == true) goto L20;
        if (r02.get(this) == r32) goto L18;
    L20:
        if (p() <= 0) goto L20;
        long r22 = System.nanoTime();
    L22:
        Y r03 = (Y) f3577f.get(this);
        if (r03 == null) goto L60;
        monitor-enter(r03);
        if (Q5.u.f6000b.get(r03) <= 0) goto L31;
        X r44 = r03.c(0);     // Catch: Throwable -> L29
    L32:
        monitor-exit(r03);
        if (r44 == null) goto L38;
        r(r22, r44);
        goto L22
    L38:
        return;
    L31:
        r44 = null;
    L29:
        th = move-exception;
        throw th;
    L60:
        return;
    L13:
        ((Q5.l) r32).b();
    L6:
        if (r02.compareAndSet(this, null, r42) == true) goto L20;
        if (r02.get(this) == null) goto L6;
        goto L3
    }

    public final void t() {
        Y r02 = (Y) f3577f.get(this);
        if (r02 != null) goto L5;
        return;
    L5:
        if (Q5.u.f6000b.get(r02) == 0) goto L37;
        long r12 = System.nanoTime();
    L8:
        monitor-enter(r02);
        X[] r32 = r02.f6001a;     // Catch: Throwable -> L20
        X r42 = null;
        if (r32 == null) goto L13;
        X r33 = r32[0];     // Catch: Throwable -> L20
    L14:
        if (r33 != null) goto L18;
        monitor-exit(r02);
    L26:
        if (r42 != null) goto L8;
        return;
    L18:
        if ((r12 - r33.f3573a) < 0) goto L22;
        boolean r34 = u(r33);     // Catch: Throwable -> L20
    L23:
        if (r34 == false) goto L25;
        r42 = r02.c(0);     // Catch: Throwable -> L20
    L25:
        monitor-exit(r02);
        goto L26
    L22:
        r34 = false;
        goto L23
    L13:
        r33 = null;
    L20:
        th = move-exception;
        throw th;
    }

    public final boolean u(Runnable r7) {
    L2:
        AtomicReferenceFieldUpdater r02 = f3576e;
        Object r12 = r02.get(this);
        if (f3578l.get(this) != 1) goto L5;
        boolean r22 = true;
    L6:
        if (r22 == true) goto L7;
        if (r12 == null) goto L10;
        if ((r12 instanceof Q5.l) == true) goto L17;
        if (r12 == F.f3543c) goto L34;
        Q5.l r23 = new Q5.l(8, true);
        r23.a((Runnable) r12);
        r23.a(r7);
    L37:
        if (r02.compareAndSet(this, r12, r23) == true) goto L38;
        if (r02.get(this) == r12) goto L37;
    L38:
        return true;
    L34:
        return false;
    L17:
        Q5.l r24 = (Q5.l) r12;
        int r52 = r24.a(r7);
        if (r52 == 0) goto L31;
        if (r52 != 1) goto L21;
        Q5.l r25 = r24.c();
    L26:
        if (r02.compareAndSet(this, r12, r25) == true) goto L2;
        if (r02.get(this) == r12) goto L26;
    L21:
        if (r52 != 2) goto L2;
        return false;
    L31:
        return true;
    L10:
        if (r02.compareAndSet(this, null, r7) == true) goto L11;
        if (r02.get(this) == null) goto L10;
    L11:
        return true;
    L7:
        return false;
    L5:
        r22 = false;
        goto L6
    }

    public final boolean v() {
        C1543i r02 = this.f3583c;
        if (r02 == null) goto L5;
        boolean r03 = r02.isEmpty();
    L7:
        if (r03 == true) goto L9;
        return false;
    L9:
        Y r04 = (Y) f3577f.get(this);
        if (r04 != null) goto L12;
    L15:
        Object r05 = f3576e.get(this);
        if (r05 != null) goto L19;
        return true;
    L19:
        if ((r05 instanceof Q5.l) == false) goto L24;
        long r32 = Q5.l.f5985f.get((Q5.l) r05);
        if (((int) (1073741823 & r32)) != ((int) ((r32 & 1152921503533105152L) >> 30))) goto L27;
        return true;
    L27:
        return false;
    L24:
        if (r05 != F.f3543c) goto L27;
        return true;
    L12:
        if (Q5.u.f6000b.get(r04) == 0) goto L15;
        return false;
    L5:
        r03 = true;
        goto L7
    }

    public final void w(long r7, X r9) {
        if (f3578l.get(this) != 1) goto L5;
        boolean r02 = true;
    L6:
        AtomicReferenceFieldUpdater r32 = f3577f;
        X r42 = null;
        if (r02 == false) goto L9;
        int r03 = 1;
    L19:
        if (r03 == 0) goto L27;
        if (r03 != 1) goto L22;
        r(r7, r9);
        return;
    L22:
        if (r03 != 2) goto L25;
        return;
    L25:
        throw new IllegalStateException("unexpected result");
    L27:
        Y r72 = (Y) r32.get(this);
        if (r72 == null) goto L38;
        monitor-enter(r72);
        X[] r8 = r72.f6001a;     // Catch: Throwable -> L35
        if (r8 == null) goto L33;
        r42 = r8[0];     // Catch: Throwable -> L35
    L33:
        monitor-exit(r72);
    L35:
        th = move-exception;
        throw th;
    L38:
        if (r42 != r9) goto L49;
        Thread r73 = m();
        if (Thread.currentThread() == r73) goto L50;
        LockSupport.unpark(r73);
        return;
    L50:
        return;
    L49:
        return;
    L9:
        Y r04 = (Y) r32.get(this);
        if (r04 != null) goto L18;
        Y r52 = new Y();
        r52.f3575c = r7;
    L13:
        if (r32.compareAndSet(this, null, r52) == true) goto L17;
        if (r32.get(this) == null) goto L13;
    L17:
        Object r05 = r32.get(this);
        kotlin.jvm.internal.l.d(r05);
        r04 = (Y) r05;
    L18:
        r03 = r9.d(r7, r04, this);
        goto L19
    L5:
        r02 = false;
        goto L6
    }
}
