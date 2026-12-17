package e5;

import c5.EnumC0823k;
import java.lang.Thread;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class F0 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ R0 f11247a;

    public F0(R0 r12) {
        this.f11247a = r12;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread r52, Throwable r6) {
        Logger r53 = R0.f11398g0;
        Level r02 = Level.SEVERE;
        StringBuilder r12 = new StringBuilder("[");
        R0 r22 = this.f11247a;
        r12.append(r22.f11432d);
        r12.append("] Uncaught exception in the SynchronizationContext. Panic!");
        r53.log(r02, r12.toString(), r6);
        if (r22.f11408C == true) goto L7;
        r22.f11408C = true;
        r22.B(true);
        r22.F(false);
        E0 r54 = new E0(r6);
        r22.f11407B = r54;
        r22.f11413H.i(r54);
        r22.f11422T.v(null);
        r22.f11420R.m(4, "PANIC! Entering TRANSIENT_FAILURE");
        EnumC0823k r55 = EnumC0823k.f10000c;
        r22.f11450u.b(r55);
        return;
    }
}
