package L5;

import java.util.concurrent.ScheduledFuture;

/* loaded from: classes.dex */
public final class Q implements S {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f3566a;

    public Q(ScheduledFuture r12) {
        this.f3566a = r12;
    }

    @Override // L5.S
    public final void a() {
        this.f3566a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f3566a + ']';
    }
}
