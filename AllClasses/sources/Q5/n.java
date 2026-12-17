package Q5;

import L5.AbstractC0321z;
import L5.C0309n;
import L5.H;
import L5.I0;
import L5.K;
import L5.S;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public final class n extends AbstractC0321z implements K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K f5991a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0321z f5992b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5993c;

    /* JADX WARN: Multi-variable type inference failed */
    public n(AbstractC0321z r22, String r32) {
        if ((r22 instanceof K) == false) goto L5;
        K r02 = (K) r22;
    L6:
        if (r02 != null) goto L8;
        r02 = H.f3552a;
    L8:
        this.f5991a = r02;
        this.f5992b = r22;
        this.f5993c = r32;
        return;
    L5:
        r02 = null;
        goto L6
    }

    @Override // L5.K
    public final void c(long r22, C0309n r42) {
        this.f5991a.c(r22, r42);
    }

    @Override // L5.K
    public final S d(long r22, I0 r42, InterfaceC1696j r52) {
        return this.f5991a.d(r22, r42, r52);
    }

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r22, Runnable r32) {
        this.f5992b.dispatch(r22, r32);
    }

    @Override // L5.AbstractC0321z
    public final void dispatchYield(InterfaceC1696j r22, Runnable r32) {
        this.f5992b.dispatchYield(r22, r32);
    }

    @Override // L5.AbstractC0321z
    public final boolean isDispatchNeeded(InterfaceC1696j r22) {
        return this.f5992b.isDispatchNeeded(r22);
    }

    @Override // L5.AbstractC0321z
    public final String toString() {
        return this.f5993c;
    }
}
