package e5;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes.dex */
public final class T1 extends Y1 {

    /* renamed from: c, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f11520c;

    public T1(AtomicIntegerFieldUpdater r12) {
        this.f11520c = r12;
    }

    @Override // e5.Y1
    public final boolean r(V1 r42) {
        return this.f11520c.compareAndSet(r42, 0, -1);
    }

    @Override // e5.Y1
    public final void s(V1 r32) {
        this.f11520c.set(r32, 0);
    }
}
