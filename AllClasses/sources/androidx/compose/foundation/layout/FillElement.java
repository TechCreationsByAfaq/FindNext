package androidx.compose.foundation.layout;

import A.C;
import D0.V;
import e0.AbstractC1005p;
import u.AbstractC1756i;

/* loaded from: classes.dex */
final class FillElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final int f8967a;

    public FillElement(int r12) {
        this.f8967a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof FillElement) == true) goto L8;
        return false;
    L8:
        int r43 = ((FillElement) r42).f8967a;
        if (this.f8967a == r43) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        int r02 = AbstractC1756i.e(this.f8967a) * 31;
        return Float.floatToIntBits(1.0f) + r02;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C r02 = new C();
        r02.f7s = this.f8967a;
        r02.f8t = 1.0f;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C r23 = (C) r22;
        r23.f7s = this.f8967a;
        r23.f8t = 1.0f;
    }
}
