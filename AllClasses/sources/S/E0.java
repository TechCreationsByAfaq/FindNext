package S;

import c0.AbstractC0771A;

/* loaded from: classes.dex */
public final class E0 extends AbstractC0771A {

    /* renamed from: c, reason: collision with root package name */
    public Object f6329c;

    public E0(Object r12) {
        this.f6329c = r12;
    }

    @Override // c0.AbstractC0771A
    public final void a(AbstractC0771A r22) {
        kotlin.jvm.internal.l.e(r22, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f6329c = ((E0) r22).f6329c;
    }

    @Override // c0.AbstractC0771A
    public final AbstractC0771A b() {
        return new E0(this.f6329c);
    }
}
