package c0;

/* loaded from: classes.dex */
public final class p extends AbstractC0771A {

    /* renamed from: c, reason: collision with root package name */
    public W.c f9699c;

    /* renamed from: d, reason: collision with root package name */
    public int f9700d;

    /* renamed from: e, reason: collision with root package name */
    public int f9701e;

    public p(W.c r12) {
        this.f9699c = r12;
    }

    @Override // c0.AbstractC0771A
    public final void a(AbstractC0771A r32) {
        Object r02 = r.f9703a;
        monitor-enter(r02);
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");     // Catch: Throwable -> L7
        this.f9699c = ((p) r32).f9699c;     // Catch: Throwable -> L7
        this.f9700d = ((p) r32).f9700d;     // Catch: Throwable -> L7
        this.f9701e = ((p) r32).f9701e;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // c0.AbstractC0771A
    public final AbstractC0771A b() {
        return new p(this.f9699c);
    }
}
