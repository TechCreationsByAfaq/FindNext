package S5;

import L5.AbstractC0288c0;
import java.util.concurrent.Executor;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public abstract class h extends AbstractC0288c0 {

    /* renamed from: a, reason: collision with root package name */
    public c f6796a;

    @Override // L5.AbstractC0321z
    public final void dispatch(InterfaceC1696j r22, Runnable r32) {
        c.d(this.f6796a, r32, 6);
    }

    @Override // L5.AbstractC0321z
    public final void dispatchYield(InterfaceC1696j r22, Runnable r32) {
        c.d(this.f6796a, r32, 2);
    }

    @Override // L5.AbstractC0288c0
    public final Executor getExecutor() {
        return this.f6796a;
    }
}
