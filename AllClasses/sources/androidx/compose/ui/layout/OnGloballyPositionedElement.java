package androidx.compose.ui.layout;

import B0.K;
import B5.c;
import D0.V;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
final class OnGloballyPositionedElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9088a;

    public OnGloballyPositionedElement(c r12) {
        this.f9088a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof OnGloballyPositionedElement) == true) goto L8;
        return false;
    L8:
        c r43 = ((OnGloballyPositionedElement) r42).f9088a;
        if (this.f9088a != r43) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return this.f9088a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        K r02 = new K();
        r02.f418s = this.f9088a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        c r02 = this.f9088a;
        ((K) r22).f418s = r02;
    }
}
