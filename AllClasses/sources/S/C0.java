package S;

import c0.AbstractC0771A;

/* loaded from: classes.dex */
public final class C0 extends AbstractC0771A {

    /* renamed from: c, reason: collision with root package name */
    public int f6325c;

    public C0(int r12) {
        this.f6325c = r12;
    }

    @Override // c0.AbstractC0771A
    public final void a(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f6325c = ((C0) r22).f6325c;
    }

    @Override // c0.AbstractC0771A
    public final AbstractC0771A b() {
        return new C0(this.f6325c);
    }
}
