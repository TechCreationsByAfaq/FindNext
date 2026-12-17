package L5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import o5.InterfaceC1501a;
import s5.AbstractC1687a;
import s5.AbstractC1688b;
import s5.C1691e;
import s5.C1697k;
import s5.InterfaceC1690d;
import s5.InterfaceC1692f;
import s5.InterfaceC1694h;
import s5.InterfaceC1695i;
import s5.InterfaceC1696j;

/* renamed from: L5.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0321z extends AbstractC1687a implements InterfaceC1692f {
    public static final C0320y Key = null;

    static {
        Key = new C0320y(C1691e.f15463a, new J5.o(2));
    }

    public AbstractC0321z() {
        super(C1691e.f15463a);
    }

    public static /* synthetic */ AbstractC0321z limitedParallelism$default(AbstractC0321z r02, int r12, String r22, int r32, Object r42) {
        if (r42 != null) goto L9;
        if ((r32 & 2) == 0) goto L7;
        r22 = null;
    L7:
        return r02.limitedParallelism(r12, r22);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
    }

    public abstract void dispatch(InterfaceC1696j r12, Runnable r22);

    public void dispatchYield(InterfaceC1696j r12, Runnable r22) {
        Q5.a.i(this, r12, r22);
    }

    @Override // s5.AbstractC1687a, s5.InterfaceC1696j
    public <E extends InterfaceC1694h> E get(InterfaceC1695i r42) {
        kotlin.jvm.internal.l.g(r42, "key");
        if ((r42 instanceof AbstractC1688b) == false) goto L12;
        AbstractC1688b r43 = (AbstractC1688b) r42;
        InterfaceC1695i r12 = getKey();
        kotlin.jvm.internal.l.g(r12, "key");
        if (r12 != r43) goto L7;
    L8:
        E r44 = (E) r43.f15459a.invoke(this);
        if ((r44 instanceof InterfaceC1694h) == true) goto L17;
        return null;
    L17:
        return r44;
    L7:
        if (r43.f15460b == r12) goto L8;
        return null;
    L12:
        if (C1691e.f15463a == r42) goto L14;
        return null;
    L14:
        return this;
    }

    @Override // s5.InterfaceC1692f
    public final <T> InterfaceC1690d interceptContinuation(InterfaceC1690d r22) {
        return new Q5.f(this, r22);
    }

    public boolean isDispatchNeeded(InterfaceC1696j r12) {
        return true;
    }

    public AbstractC0321z limitedParallelism(int r22, String r32) {
        Q5.a.a(r22);
        return new Q5.g(this, r22, r32);
    }

    @Override // s5.AbstractC1687a, s5.InterfaceC1696j
    public InterfaceC1696j minusKey(InterfaceC1695i r42) {
        kotlin.jvm.internal.l.g(r42, "key");
        boolean r12 = r42 instanceof AbstractC1688b;
        C1697k r22 = C1697k.f15469a;
        if (r12 == false) goto L13;
        AbstractC1688b r43 = (AbstractC1688b) r42;
        InterfaceC1695i r13 = getKey();
        kotlin.jvm.internal.l.g(r13, "key");
        if (r13 == r43) goto L9;
        if (r43.f15460b == r13) goto L9;
    L14:
        return this;
    L9:
        if (((InterfaceC1694h) r43.f15459a.invoke(this)) == null) goto L14;
        return r22;
    L13:
        if (C1691e.f15463a != r42) goto L14;
        return r22;
    }

    @Override // s5.InterfaceC1692f
    public final void releaseInterceptedContinuation(InterfaceC1690d r42) {
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        Q5.f r43 = (Q5.f) r42;
    L3:
        AtomicReferenceFieldUpdater r02 = Q5.f.f5966m;
        if (r02.get(r43) == Q5.a.f5957c) goto L3;
        Object r44 = r02.get(r43);
        if ((r44 instanceof C0309n) == false) goto L8;
        C0309n r45 = (C0309n) r44;
    L9:
        if (r45 == null) goto L14;
        r45.n();
        return;
    L14:
        return;
    L8:
        r45 = null;
        goto L9
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + F.n(this);
    }

    @InterfaceC1501a
    public /* synthetic */ AbstractC0321z limitedParallelism(int r22) {
        return limitedParallelism(r22, null);
    }

    @InterfaceC1501a
    public final AbstractC0321z plus(AbstractC0321z r12) {
        return r12;
    }
}
