package d1;

import d4.AbstractC0984a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: d1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0973e extends AbstractC0984a {
    public final AtomicReferenceFieldUpdater j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11032k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11033l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11034m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f11035n;

    public C0973e(AtomicReferenceFieldUpdater r12, AtomicReferenceFieldUpdater r22, AtomicReferenceFieldUpdater r32, AtomicReferenceFieldUpdater r42, AtomicReferenceFieldUpdater r52) {
        this.j = r12;
        this.f11032k = r22;
        this.f11033l = r32;
        this.f11034m = r42;
        this.f11035n = r52;
    }

    @Override // d4.AbstractC0984a
    public final void N(C0975g r22, C0975g r32) {
        this.f11032k.lazySet(r22, r32);
    }

    @Override // d4.AbstractC0984a
    public final void O(C0975g r22, Thread r32) {
        this.j.lazySet(r22, r32);
    }

    @Override // d4.AbstractC0984a
    public final boolean i(AbstractFutureC0976h r42, C0972d r52) {
        C0972d r02 = C0972d.f11030b;
    L3:
        AtomicReferenceFieldUpdater r12 = this.f11034m;
        if (r12.compareAndSet(r42, r52, r02) == true) goto L5;
        if (r12.get(r42) == r52) goto L3;
        return false;
    L5:
        return true;
    }

    @Override // d4.AbstractC0984a
    public final boolean j(AbstractFutureC0976h r32, Object r42, Object r52) {
    L2:
        AtomicReferenceFieldUpdater r02 = this.f11035n;
        if (r02.compareAndSet(r32, r42, r52) == true) goto L4;
        if (r02.get(r32) == r42) goto L2;
        return false;
    L4:
        return true;
    }

    @Override // d4.AbstractC0984a
    public final boolean k(AbstractFutureC0976h r32, C0975g r42, C0975g r52) {
    L2:
        AtomicReferenceFieldUpdater r02 = this.f11033l;
        if (r02.compareAndSet(r32, r42, r52) == true) goto L4;
        if (r02.get(r32) == r42) goto L2;
        return false;
    L4:
        return true;
    }
}
