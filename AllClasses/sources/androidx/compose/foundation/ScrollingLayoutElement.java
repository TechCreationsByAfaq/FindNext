package androidx.compose.foundation;

import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import v.w0;
import v.y0;

/* loaded from: classes.dex */
public final class ScrollingLayoutElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f8943a;

    public ScrollingLayoutElement(w0 r12) {
        this.f8943a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof ScrollingLayoutElement) == true) goto L5;
        return false;
    L5:
        w0 r33 = ((ScrollingLayoutElement) r32).f8943a;
        return l.c(this.f8943a, r33);
    }

    public final int hashCode() {
        return (((this.f8943a.hashCode() * 31) + 1237) * 31) + 1231;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        y0 r02 = new y0();
        r02.f16104s = this.f8943a;
        r02.f16105t = true;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        y0 r23 = (y0) r22;
        r23.f16104s = this.f8943a;
        r23.f16105t = true;
    }
}
