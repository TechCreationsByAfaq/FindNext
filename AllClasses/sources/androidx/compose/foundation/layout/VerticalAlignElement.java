package androidx.compose.foundation.layout;

import A.u0;
import D0.V;
import e0.AbstractC1005p;
import e0.C0991b;
import e0.C0997h;

/* loaded from: classes.dex */
public final class VerticalAlignElement extends V {
    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof VerticalAlignElement) == false) goto L8;
        VerticalAlignElement r23 = (VerticalAlignElement) r22;
    L9:
        if (r23 != null) goto L12;
        return false;
    L12:
        C0997h r24 = C0991b.f11150p;
        return r24.equals(r24);
    L8:
        r23 = null;
        goto L9
    }

    public final int hashCode() {
        return Float.floatToIntBits(0.0f);
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        u0 r02 = new u0();
        r02.f211s = C0991b.f11150p;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C0997h r02 = C0991b.f11150p;
        ((u0) r22).f211s = r02;
    }
}
