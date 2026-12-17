package d1;

import d4.AbstractC0984a;

/* renamed from: d1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0974f extends AbstractC0984a {
    @Override // d4.AbstractC0984a
    public final void N(C0975g r12, C0975g r22) {
        r12.f11038b = r22;
    }

    @Override // d4.AbstractC0984a
    public final void O(C0975g r12, Thread r22) {
        r12.f11037a = r22;
    }

    @Override // d4.AbstractC0984a
    public final boolean i(AbstractFutureC0976h r32, C0972d r42) {
        C0972d r02 = C0972d.f11030b;
        monitor-enter(r32);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r32.f11044b != r42) goto L12;
        r32.f11044b = r02;     // Catch: Throwable -> L10
        monitor-exit(r32);     // Catch: Throwable -> L10
        return true;
    L12:
        monitor-exit(r32);     // Catch: Throwable -> L10
        return false;
    }

    @Override // d4.AbstractC0984a
    public final boolean j(AbstractFutureC0976h r22, Object r32, Object r42) {
        monitor-enter(r22);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r22.f11043a != r32) goto L11;
        r22.f11043a = r42;     // Catch: Throwable -> L9
        monitor-exit(r22);     // Catch: Throwable -> L9
        return true;
    L11:
        monitor-exit(r22);     // Catch: Throwable -> L9
        return false;
    }

    @Override // d4.AbstractC0984a
    public final boolean k(AbstractFutureC0976h r22, C0975g r32, C0975g r42) {
        monitor-enter(r22);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r22.f11045c != r32) goto L11;
        r22.f11045c = r42;     // Catch: Throwable -> L9
        monitor-exit(r22);     // Catch: Throwable -> L9
        return true;
    L11:
        monitor-exit(r22);     // Catch: Throwable -> L9
        return false;
    }
}
