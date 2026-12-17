package androidx.compose.ui.focus;

import D0.V;
import e0.AbstractC1005p;
import j0.C1219h;
import j0.C1222k;
import j0.m;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class FocusPropertiesElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final C1222k f9059a;

    public FocusPropertiesElement(C1222k r12) {
        this.f9059a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof FocusPropertiesElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9059a, ((FocusPropertiesElement) r42).f9059a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return C1219h.f12636b.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        m r02 = new m();
        r02.f12651s = this.f9059a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        C1222k r02 = this.f9059a;
        ((m) r22).f12651s = r02;
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f9059a + ')';
    }
}
