package L5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: L5.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0308m0 extends Q5.i implements S, InterfaceC0296g0 {

    /* renamed from: d, reason: collision with root package name */
    public v0 f3615d;

    @Override // L5.S
    public final void a() {
        v0 r02 = i();
    L3:
        AtomicReferenceFieldUpdater r12 = v0.f3647a;
        Object r22 = r12.get(r02);
        if ((r22 instanceof AbstractC0308m0) == false) goto L15;
        if (r22 != this) goto L48;
        U r32 = F.j;
    L9:
        if (r12.compareAndSet(r02, r22, r32) == true) goto L49;
        if (r12.get(r02) == r22) goto L9;
    L49:
        return;
    L48:
        return;
    L15:
        if ((r22 instanceof InterfaceC0296g0) == true) goto L17;
        return;
    L17:
        if (((InterfaceC0296g0) r22).c() == null) goto L44;
    L18:
        AtomicReferenceFieldUpdater r03 = Q5.i.f5979a;
        Object r13 = r03.get(this);
        if ((r13 instanceof Q5.o) == true) goto L20;
        if (r13 == this) goto L22;
        kotlin.jvm.internal.l.e(r13, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        Q5.i r23 = (Q5.i) r13;
        AtomicReferenceFieldUpdater r33 = Q5.i.f5981c;
        Q5.o r42 = (Q5.o) r33.get(r23);
        if (r42 != null) goto L27;
        r42 = new Q5.o(r23);
        r33.set(r23, r42);
    L27:
        if (r03.compareAndSet(this, r13, r42) == true) goto L28;
        if (r03.get(this) == r13) goto L27;
    L28:
        r23.e();
        return;
    L22:
        Q5.i r14 = (Q5.i) r13;
        return;
    L20:
        Q5.i r04 = ((Q5.o) r13).f5994a;
        return;
    }

    @Override // L5.InterfaceC0296g0
    public final x0 c() {
        return null;
    }

    public InterfaceC0302j0 getParent() {
        return i();
    }

    public final v0 i() {
        v0 r02 = this.f3615d;
        if (r02 == null) goto L5;
        return r02;
    L5:
        kotlin.jvm.internal.l.l("job");
        throw null;
    }

    @Override // L5.InterfaceC0296g0
    public final boolean isActive() {
        return true;
    }

    public abstract boolean j();

    public abstract void k(Throwable r12);

    @Override // Q5.i
    public final String toString() {
        return getClass().getSimpleName() + '@' + F.n(this) + "[job@" + F.n(i()) + ']';
    }
}
