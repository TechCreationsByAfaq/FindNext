package androidx.compose.ui.layout;

import B0.L;
import B5.c;
import D0.V;
import I2.b;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
final class OnSizeChangedModifier extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9089a;

    public OnSizeChangedModifier(c r12) {
        this.f9089a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof OnSizeChangedModifier) == true) goto L8;
        return false;
    L8:
        c r43 = ((OnSizeChangedModifier) r42).f9089a;
        if (this.f9089a != r43) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return this.f9089a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        L r02 = new L();
        r02.f419s = this.f9089a;
        r02.f420t = b.g(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        L r33 = (L) r32;
        r33.f419s = this.f9089a;
        r33.f420t = b.g(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
