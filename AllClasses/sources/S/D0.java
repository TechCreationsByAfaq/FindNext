package S;

import c0.AbstractC0771A;

/* loaded from: classes.dex */
public final class D0 extends AbstractC0771A {

    /* renamed from: c, reason: collision with root package name */
    public long f6328c;

    public D0(long r12) {
        this.f6328c = r12;
    }

    @Override // c0.AbstractC0771A
    public final void a(AbstractC0771A r32) {
        kotlin.jvm.internal.l.e(r32, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f6328c = ((D0) r32).f6328c;
    }

    @Override // c0.AbstractC0771A
    public final AbstractC0771A b() {
        return new D0(this.f6328c);
    }
}
