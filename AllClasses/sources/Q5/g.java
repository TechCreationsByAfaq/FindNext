package Q5;

import L5.AbstractC0321z;
import L5.C0;
import L5.C0309n;
import L5.H;
import L5.I0;
import L5.K;
import L5.S;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class g extends AbstractC0321z implements K {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5971l = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K f5972a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0321z f5973b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5974c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5975d;

    /* renamed from: e, reason: collision with root package name */
    public final j f5976e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f5977f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    static {
        f5971l = AtomicIntegerFieldUpdater.newUpdater(g.class, "runningWorkers$volatile");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(AbstractC0321z r22, int r32, String r42) {
        if ((r22 instanceof K) == false) goto L5;
        K r02 = (K) r22;
    L6:
        if (r02 != null) goto L8;
        r02 = H.f3552a;
    L8:
        this.f5972a = r02;
        this.f5973b = r22;
        this.f5974c = r32;
        this.f5975d = r42;
        this.f5976e = new j();
        this.f5977f = new Object();
        return;
    L5:
        r02 = null;
        goto L6
    }

    @Override // L5.K
    public final void c(long r22, C0309n r42) {
        this.f5972a.c(r22, r42);
    }

    @Override // L5.K
    public final S d(long r22, I0 r42, InterfaceC1696j r52) {
        return this.f5972a.d(r22, r42, r52);
    }

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r32, Runnable r42) {
        this.f5976e.a(r42);
        if (f5971l.get(this) < this.f5974c) goto L5;
        return;
    L5:
        if (f() == false) goto L12;
        Runnable r33 = e();
        if (r33 == null) goto L13;
        C0 r43 = new C0(1, this, r33, false);
        a.i(this.f5973b, this, r43);
        return;
    L13:
        return;
    }

    @Override // L5.AbstractC0321z
    public final void dispatchYield(InterfaceC1696j r32, Runnable r42) {
        this.f5976e.a(r42);
        if (f5971l.get(this) < this.f5974c) goto L5;
        return;
    L5:
        if (f() == false) goto L12;
        Runnable r33 = e();
        if (r33 == null) goto L13;
        C0 r43 = new C0(1, this, r33, false);
        this.f5973b.dispatchYield(this, r43);
        return;
    L13:
        return;
    }

    public final Runnable e() {
    L2:
        Runnable r02 = (Runnable) this.f5976e.d();
        if (r02 != null) goto L17;
        Object r03 = this.f5977f;
        monitor-enter(r03);
        AtomicIntegerFieldUpdater r12 = f5971l;     // Catch: Throwable -> L14
        r12.decrementAndGet(this);     // Catch: Throwable -> L14
        if (this.f5976e.c() == 0) goto L8;
        r12.incrementAndGet(this);     // Catch: Throwable -> L14
        monitor-exit(r03);
        goto L2
    L8:
        monitor-exit(r03);
        return null;
    L14:
        th = move-exception;
        throw th;
    L17:
        return r02;
    }

    public final boolean f() {
        Object r02 = this.f5977f;
        monitor-enter(r02);
        AtomicIntegerFieldUpdater r12 = f5971l;     // Catch: Throwable -> L13
        if (r12.get(this) < this.f5974c) goto L9;
        monitor-exit(r02);
        return false;
    L9:
        r12.incrementAndGet(this);     // Catch: Throwable -> L13
        monitor-exit(r02);
        return true;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // L5.AbstractC0321z
    public final AbstractC0321z limitedParallelism(int r22, String r32) {
        a.a(r22);
        if (r22 < this.f5974c) goto L9;
        if (r32 == null) goto L7;
        return new n(this, r32);
    L7:
        return this;
    L9:
        return super.limitedParallelism(r22, r32);
    }

    @Override // L5.AbstractC0321z
    public final String toString() {
        String r02 = this.f5975d;
        if (r02 != null) goto L6;
        StringBuilder r03 = new StringBuilder();
        r03.append(this.f5973b);
        r03.append(".limitedParallelism(");
        return S0.r.t(r03, this.f5974c, ')');
    L6:
        return r02;
    }
}
