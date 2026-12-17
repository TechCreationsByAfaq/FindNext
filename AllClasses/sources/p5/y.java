package P5;

import O5.G;
import O5.P;

/* loaded from: classes.dex */
public final class y extends G implements P {
    @Override // O5.P
    public final Object getValue() {
        monitor-enter(this);
        Object[] r02 = this.f4643m;     // Catch: Throwable -> L6
        kotlin.jvm.internal.l.d(r02);     // Catch: Throwable -> L6
        Integer r03 = Integer.valueOf(((Number) r02[((int) ((this.f4644n + ((int) ((q() + this.f4646p) - this.f4644n))) - 1)) & (r02.length - 1)]).intValue());     // Catch: Throwable -> L6
        monitor-exit(this);
        return r03;
    L6:
        th = move-exception;
        throw th;
    }

    public final void x(int r8) {
        monitor-enter(this);
        Object[] r02 = this.f4643m;     // Catch: Throwable -> L6
        kotlin.jvm.internal.l.d(r02);     // Catch: Throwable -> L6
        n(Integer.valueOf(((Number) r02[((int) ((this.f4644n + ((int) ((q() + this.f4646p) - this.f4644n))) - 1)) & (r02.length - 1)]).intValue() + r8));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
