package androidx.compose.ui.semantics;

import D0.V;
import K0.d;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class EmptySemanticsElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final d f9099a;

    public EmptySemanticsElement(d r12) {
        this.f9099a = r12;
    }

    public final boolean equals(Object r12) {
        if (r12 != this) goto L4;
        return true;
    L4:
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        return this.f9099a;
    }

    @Override // D0.V
    public final /* bridge */ /* synthetic */ void k(AbstractC1005p r12) {
        d r13 = (d) r12;
    }
}
