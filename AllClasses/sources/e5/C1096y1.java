package e5;

import java.lang.Thread;

/* renamed from: e5.y1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1096y1 implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread r12, Throwable r22) {
        throw new c5.l0(c5.j0.d(r22).g("Uncaught exception in the SynchronizationContext. Re-thrown."));
    }
}
