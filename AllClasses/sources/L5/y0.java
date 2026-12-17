package L5;

import java.util.concurrent.CancellationException;
import s5.AbstractC1687a;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public final class y0 extends AbstractC1687a implements InterfaceC0302j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y0 f3653a = null;

    static {
        f3653a = new y0(A.f3530b);
    }

    @Override // L5.InterfaceC0302j0
    public final InterfaceC0313q attachChild(InterfaceC0314s r12) {
        return z0.f3654a;
    }

    @Override // L5.InterfaceC0302j0
    public final CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // L5.InterfaceC0302j0
    public final J5.i getChildren() {
        return J5.e.f3134a;
    }

    @Override // L5.InterfaceC0302j0
    public final S invokeOnCompletion(B5.c r12) {
        return z0.f3654a;
    }

    @Override // L5.InterfaceC0302j0
    public final boolean isActive() {
        return true;
    }

    @Override // L5.InterfaceC0302j0
    public final Object join(InterfaceC1690d r22) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // L5.InterfaceC0302j0
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // L5.InterfaceC0302j0
    public final S invokeOnCompletion(boolean r12, boolean r22, B5.c r32) {
        return z0.f3654a;
    }

    @Override // L5.InterfaceC0302j0
    public final void cancel(CancellationException r12) {
    }
}
