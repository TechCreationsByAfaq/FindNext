package I1;

import B3.C0092q;
import T3.A;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final class l extends A {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ A f2954h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f2955i;

    public l(A r12, ThreadPoolExecutor r22) {
        this.f2954h = r12;
        this.f2955i = r22;
    }

    @Override // T3.A
    public final void E(Throwable r32) {
        ThreadPoolExecutor r02 = this.f2955i;
        this.f2954h.E(r32);     // Catch: Throwable -> L6
        r02.shutdown();
        return;
    L6:
        th = move-exception;
        r02.shutdown();
        throw th;
    }

    @Override // T3.A
    public final void F(C0092q r32) {
        ThreadPoolExecutor r02 = this.f2955i;
        this.f2954h.F(r32);     // Catch: Throwable -> L6
        r02.shutdown();
        return;
    L6:
        th = move-exception;
        r02.shutdown();
        throw th;
    }
}
