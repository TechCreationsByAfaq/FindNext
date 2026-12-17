package androidx.compose.foundation;

import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import v.t0;
import v.w0;

/* loaded from: classes.dex */
final class ScrollSemanticsElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f8942a;

    public ScrollSemanticsElement(w0 r12) {
        this.f8942a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof ScrollSemanticsElement) == true) goto L8;
        return false;
    L8:
        w0 r43 = ((ScrollSemanticsElement) r42).f8942a;
        if (l.c(this.f8942a, r43) == true) goto L12;
        return false;
    L12:
        if (l.c(null, null) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (((((this.f8942a.hashCode() * 31) + 1237) * 961) + 1231) * 31) + 1231;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        t0 r02 = new t0();
        r02.f16084s = this.f8942a;
        r02.f16085t = true;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        t0 r23 = (t0) r22;
        r23.f16084s = this.f8942a;
        r23.f16085t = true;
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.f8942a + ", reverseScrolling=false, flingBehavior=null, isScrollable=true, isVertical=true)";
    }
}
