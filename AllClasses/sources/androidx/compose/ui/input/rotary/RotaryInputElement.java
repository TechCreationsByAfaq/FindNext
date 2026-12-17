package androidx.compose.ui.input.rotary;

import D0.V;
import E0.C0204o;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import z0.C1983a;

/* loaded from: classes.dex */
final class RotaryInputElement extends V {
    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof RotaryInputElement) == true) goto L8;
        return false;
    L8:
        ((RotaryInputElement) r42).getClass();
        Object r43 = C0204o.f2104d;
        if (r43.equals(r43) == true) goto L12;
        return false;
    L12:
        if (l.c(null, null) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return C0204o.f2104d.hashCode() * 31;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C1983a r02 = new C1983a();
        r02.f17132s = C0204o.f2104d;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C0204o r02 = C0204o.f2104d;
        ((C1983a) r22).f17132s = r02;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + C0204o.f2104d + ", onPreRotaryScrollEvent=null)";
    }
}
