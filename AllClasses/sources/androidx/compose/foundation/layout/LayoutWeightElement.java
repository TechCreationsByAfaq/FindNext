package androidx.compose.foundation.layout;

import A.C0008c0;
import D0.V;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
public final class LayoutWeightElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final float f8969a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8970b;

    public LayoutWeightElement(float r12, boolean r22) {
        this.f8969a = r12;
        this.f8970b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof LayoutWeightElement) == false) goto L8;
        LayoutWeightElement r53 = (LayoutWeightElement) r52;
    L10:
        if (r53 != null) goto L13;
        return false;
    L13:
        if (this.f8969a != r53.f8969a) goto L18;
        if (this.f8970b != r53.f8970b) goto L18;
        return true;
    L18:
        return false;
    L8:
        r53 = null;
        goto L10
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f8969a) * 31;
        if (this.f8970b == false) goto L5;
        int r12 = 1231;
    L7:
        return r02 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C0008c0 r02 = new C0008c0();
        r02.f111s = this.f8969a;
        r02.f112t = this.f8970b;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C0008c0 r23 = (C0008c0) r22;
        r23.f111s = this.f8969a;
        r23.f112t = this.f8970b;
    }
}
