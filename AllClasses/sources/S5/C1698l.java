package s5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.C1509i;
import t5.EnumC1740a;
import u5.InterfaceC1784d;

/* renamed from: s5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1698l implements InterfaceC1690d, InterfaceC1784d {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f15470b = null;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1690d f15471a;
    private volatile Object result;

    static {
        f15470b = AtomicReferenceFieldUpdater.newUpdater(C1698l.class, Object.class, "result");
    }

    public C1698l(InterfaceC1690d r12, EnumC1740a r22) {
        this.f15471a = r12;
        this.result = r22;
    }

    public final Object a() {
        Object r02 = this.result;
        EnumC1740a r12 = EnumC1740a.f15588b;
        if (r02 != r12) goto L13;
        AtomicReferenceFieldUpdater r22 = f15470b;
        EnumC1740a r32 = EnumC1740a.f15587a;
    L6:
        if (r22.compareAndSet(this, r12, r32) == true) goto L8;
        if (r22.get(this) == r12) goto L6;
        r02 = this.result;
        goto L13
    L8:
        return EnumC1740a.f15587a;
    L13:
        if (r02 != EnumC1740a.f15589c) goto L16;
        return EnumC1740a.f15587a;
    L16:
        if ((r02 instanceof C1509i) == true) goto L19;
        return r02;
    L19:
        throw ((C1509i) r02).f14128a;
    }

    @Override // u5.InterfaceC1784d
    public final InterfaceC1784d getCallerFrame() {
        InterfaceC1690d r02 = this.f15471a;
        if ((r02 instanceof InterfaceC1784d) == true) goto L7;
        return null;
    L7:
        return (InterfaceC1784d) r02;
    }

    @Override // s5.InterfaceC1690d
    public final InterfaceC1696j getContext() {
        return this.f15471a.getContext();
    }

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r52) {
    L2:
        Object r02 = this.result;
        EnumC1740a r12 = EnumC1740a.f15588b;
        if (r02 == r12) goto L4;
        EnumC1740a r13 = EnumC1740a.f15587a;
        if (r02 != r13) goto L22;
        AtomicReferenceFieldUpdater r03 = f15470b;
        EnumC1740a r22 = EnumC1740a.f15589c;
    L15:
        if (r03.compareAndSet(this, r13, r22) == true) goto L16;
        if (r03.get(this) == r13) goto L15;
    L16:
        this.f15471a.resumeWith(r52);
        return;
    L22:
        throw new IllegalStateException("Already resumed");
    L4:
        AtomicReferenceFieldUpdater r23 = f15470b;
    L6:
        if (r23.compareAndSet(this, r12, r52) == true) goto L7;
        if (r23.get(this) == r12) goto L6;
    }

    public final String toString() {
        return "SafeContinuation for " + this.f15471a;
    }

    public C1698l(InterfaceC1690d r22) {
        EnumC1740a r02 = EnumC1740a.f15588b;
        this.f15471a = r22;
        this.result = r02;
    }
}
