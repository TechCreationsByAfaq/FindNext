package androidx.compose.foundation.layout;

import A.C0006b0;
import D0.V;
import e0.AbstractC1005p;
import u.AbstractC1756i;

/* loaded from: classes.dex */
final class IntrinsicWidthElement extends V {
    public final boolean equals(Object r32) {
        if (this != r32) goto L6;
        return true;
    L6:
        if ((r32 instanceof IntrinsicWidthElement) == false) goto L8;
        IntrinsicWidthElement r33 = (IntrinsicWidthElement) r32;
    L9:
        if (r33 != null) goto L12;
        return false;
    L12:
        return true;
    L8:
        r33 = null;
        goto L9
    }

    public final int hashCode() {
        return (AbstractC1756i.e(2) * 31) + 1231;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C0006b0 r02 = new C0006b0();
        r02.f107s = 2;
        r02.f108t = true;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C0006b0 r23 = (C0006b0) r22;
        r23.f107s = 2;
        r23.f108t = true;
    }
}
