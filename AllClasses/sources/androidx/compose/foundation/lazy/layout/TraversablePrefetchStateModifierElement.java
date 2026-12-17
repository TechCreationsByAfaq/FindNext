package androidx.compose.foundation.lazy.layout;

import B.T;
import B.z;
import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class TraversablePrefetchStateModifierElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final z f8999a;

    public TraversablePrefetchStateModifierElement(z r12) {
        this.f8999a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof TraversablePrefetchStateModifierElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f8999a, ((TraversablePrefetchStateModifierElement) r42).f8999a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f8999a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        T r02 = new T();
        r02.f324s = this.f8999a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        z r02 = this.f8999a;
        ((T) r22).f324s = r02;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f8999a + ')';
    }
}
