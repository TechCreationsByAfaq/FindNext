package androidx.compose.foundation.layout;

import D0.V;
import e0.AbstractC1005p;
import e0.C0996g;

/* loaded from: classes.dex */
public final class HorizontalAlignElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final C0996g f8968a;

    public HorizontalAlignElement(C0996g r12) {
        this.f8968a = r12;
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L6;
        return true;
    L6:
        if ((r22 instanceof HorizontalAlignElement) == false) goto L8;
        HorizontalAlignElement r23 = (HorizontalAlignElement) r22;
    L9:
        if (r23 != null) goto L13;
        return false;
    L13:
        return this.f8968a.equals(r23.f8968a);
    L8:
        r23 = null;
        goto L9
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f8968a.f11158a);
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        A.V r02 = new A.V();
        r02.f77s = this.f8968a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C0996g r02 = this.f8968a;
        ((A.V) r22).f77s = r02;
    }
}
