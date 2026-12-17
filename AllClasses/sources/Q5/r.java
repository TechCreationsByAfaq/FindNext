package Q5;

import L5.A0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public abstract class r extends b implements A0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5996d = null;

    /* renamed from: c, reason: collision with root package name */
    public final long f5997c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    static {
        f5996d = AtomicIntegerFieldUpdater.newUpdater(r.class, "cleanedAndPointers$volatile");
    }

    public r(long r12, r r32, int r42) {
        super(r32);
        this.f5997c = r12;
        this.cleanedAndPointers$volatile = r42 << 16;
    }

    @Override // Q5.b
    public final boolean d() {
        if (f5996d.get(this) == g()) goto L5;
    L8:
        return false;
    L5:
        if (c() == null) goto L8;
        return true;
    }

    public final boolean f() {
        if (f5996d.addAndGet(this, -65536) == g()) goto L5;
    L8:
        return false;
    L5:
        if (c() == null) goto L8;
        return true;
    }

    public abstract int g();

    public abstract void h(int r12, InterfaceC1696j r22);

    public final void i() {
        if (f5996d.incrementAndGet(this) != g()) goto L6;
        e();
        return;
    }

    public final boolean j() {
    L2:
        AtomicIntegerFieldUpdater r02 = f5996d;
        int r12 = r02.get(this);
        if (r12 != g()) goto L9;
        if (c() == null) goto L9;
        return false;
    L9:
        if (r02.compareAndSet(this, r12, 65536 + r12) == false) goto L2;
        return true;
    }
}
