package L5;

import o5.C1507g;
import s5.C1691e;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class L0 extends Q5.q {

    /* renamed from: e, reason: collision with root package name */
    public final ThreadLocal f3560e;
    private volatile boolean threadLocalIsSet;

    public L0(InterfaceC1690d r32, InterfaceC1696j r42) {
        M0 r02 = M0.f3562a;
        if (r42.get(r02) != null) goto L5;
        InterfaceC1696j r03 = r42.plus(r02);
    L6:
        super(r32, r03);
        this.f3560e = new ThreadLocal();
        if ((r32.getContext().get(C1691e.f15463a) instanceof AbstractC0321z) == true) goto L10;
        Object r33 = Q5.a.n(r42, null);
        Q5.a.g(r42, r33);
        d0(r42, r33);
        return;
    L10:
        return;
    L5:
        r03 = r42;
        goto L6
    }

    @Override // Q5.q
    public final void a0() {
        c0();
    }

    public final boolean b0() {
        if (this.threadLocalIsSet == true) goto L5;
    L7:
        boolean r02 = false;
    L8:
        this.f3560e.remove();
        return !r02;
    L5:
        if (this.f3560e.get() != null) goto L7;
        r02 = true;
        goto L8
    }

    public final void c0() {
        if (this.threadLocalIsSet == false) goto L9;
        C1507g r02 = (C1507g) this.f3560e.get();
        if (r02 == null) goto L7;
        Q5.a.g((InterfaceC1696j) r02.f14126a, r02.f14127b);
    L7:
        this.f3560e.remove();
        return;
    }

    public final void d0(InterfaceC1696j r32, Object r42) {
        this.threadLocalIsSet = true;
        this.f3560e.set(new C1507g(r32, r42));
    }

    @Override // Q5.q, L5.v0
    public final void n(Object r6) {
        c0();
        Object r62 = F.z(r6);
        InterfaceC1690d r02 = this.f5995d;
        InterfaceC1696j r12 = r02.getContext();
        L0 r22 = null;
        Object r32 = Q5.a.n(r12, null);
        if (r32 == Q5.a.f5958d) goto L17;
        r22 = F.F(r02, r12, r32);
    L17:
        r02.resumeWith(r62);     // Catch: Throwable -> L11
        if (r22 != null) goto L8;
    L9:
        Q5.a.g(r12, r32);
        return;
    L8:
        if (r22.b0() == true) goto L9;
        return;
    L11:
        th = move-exception;
        if (r22 != null) goto L14;
    L15:
        Q5.a.g(r12, r32);
    L16:
        throw th;
    L14:
        if (r22.b0() == false) goto L16;
        goto L15
    }
}
