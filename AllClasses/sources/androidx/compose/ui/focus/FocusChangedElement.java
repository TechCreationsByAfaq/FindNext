package androidx.compose.ui.focus;

import B5.c;
import D0.V;
import e0.AbstractC1005p;
import j0.C1212a;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class FocusChangedElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9057a;

    public FocusChangedElement(c r12) {
        this.f9057a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof FocusChangedElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9057a, ((FocusChangedElement) r42).f9057a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9057a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C1212a r02 = new C1212a();
        r02.f12623s = this.f9057a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        c r02 = this.f9057a;
        ((C1212a) r22).f12623s = r02;
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f9057a + ')';
    }
}
