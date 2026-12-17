package androidx.compose.ui.input.pointer;

import D0.V;
import G.T;
import e0.AbstractC1005p;
import x0.C1912a;
import x0.C1921j;

/* loaded from: classes.dex */
public final class PointerHoverIconModifierElement extends V {
    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof PointerHoverIconModifierElement) == true) goto L8;
        return false;
    L8:
        ((PointerHoverIconModifierElement) r42).getClass();
        C1912a r43 = T.f2375b;
        if (r43.equals(r43) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return (1008 * 31) + 1237;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        return new C1921j();
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C1921j r23 = (C1921j) r22;
        r23.getClass();
        C1912a r02 = T.f2375b;
        if (r02.equals(r02) == false) goto L5;
        return;
    L5:
        if (r23.f16742s == false) goto L9;
        r23.v0();
        return;
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + T.f2375b + ", overrideDescendants=false)";
    }
}
