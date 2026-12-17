package S;

import c0.AbstractC0771A;

/* loaded from: classes.dex */
public final class B0 extends AbstractC0771A {

    /* renamed from: c, reason: collision with root package name */
    public float f6321c;

    public B0(float r12) {
        this.f6321c = r12;
    }

    @Override // c0.AbstractC0771A
    public final void a(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f6321c = ((B0) r22).f6321c;
    }

    @Override // c0.AbstractC0771A
    public final AbstractC0771A b() {
        return new B0(this.f6321c);
    }
}
