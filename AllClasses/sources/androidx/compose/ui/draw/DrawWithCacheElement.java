package androidx.compose.ui.draw;

import B5.c;
import D0.V;
import e0.AbstractC1005p;
import i0.C1179b;
import i0.C1181d;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class DrawWithCacheElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9046a;

    public DrawWithCacheElement(c r12) {
        this.f9046a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof DrawWithCacheElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9046a, ((DrawWithCacheElement) r42).f9046a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9046a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        return new C1179b(new C1181d(), this.f9046a);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C1179b r23 = (C1179b) r22;
        r23.f12476u = this.f9046a;
        r23.u0();
    }

    public final String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.f9046a + ')';
    }
}
