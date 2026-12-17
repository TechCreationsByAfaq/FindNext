package L5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: L5.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0300i0 extends AbstractC0308m0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3607f = null;
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e, reason: collision with root package name */
    public final B5.c f3608e;

    static {
        f3607f = AtomicIntegerFieldUpdater.newUpdater(C0300i0.class, "_invoked$volatile");
    }

    public C0300i0(B5.c r12) {
        this.f3608e = r12;
    }

    @Override // L5.AbstractC0308m0
    public final boolean j() {
        return true;
    }

    @Override // L5.AbstractC0308m0
    public final void k(Throwable r42) {
        if (f3607f.compareAndSet(this, 0, 1) == false) goto L6;
        this.f3608e.invoke(r42);
        return;
    }
}
