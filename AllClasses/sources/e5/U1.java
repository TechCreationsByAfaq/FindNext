package e5;

/* loaded from: classes.dex */
public final class U1 extends Y1 {
    @Override // e5.Y1
    public final boolean r(V1 r22) {
        monitor-enter(r22);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (r22.f11540c != 0) goto L11;
        r22.f11540c = -1;     // Catch: Throwable -> L9
        monitor-exit(r22);     // Catch: Throwable -> L9
        return true;
    L11:
        monitor-exit(r22);     // Catch: Throwable -> L9
        return false;
    }

    @Override // e5.Y1
    public final void s(V1 r22) {
        monitor-enter(r22);
        r22.f11540c = 0;     // Catch: Throwable -> L7
        monitor-exit(r22);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
