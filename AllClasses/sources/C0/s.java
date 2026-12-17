package c0;

/* loaded from: classes.dex */
public final class s extends AbstractC0771A {

    /* renamed from: c, reason: collision with root package name */
    public V.d f9705c;

    /* renamed from: d, reason: collision with root package name */
    public int f9706d;

    public s(V.d r12) {
        this.f9705c = r12;
    }

    @Override // c0.AbstractC0771A
    public final void a(AbstractC0771A r32) {
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
        s r33 = (s) r32;
        Object r02 = r.f9704b;
        monitor-enter(r02);
        this.f9705c = r33.f9705c;     // Catch: Throwable -> L7
        this.f9706d = r33.f9706d;     // Catch: Throwable -> L7
        monitor-exit(r02);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // c0.AbstractC0771A
    public final AbstractC0771A b() {
        return new s(this.f9705c);
    }
}
