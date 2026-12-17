package androidx.compose.ui.focus;

import D0.V;
import e0.AbstractC1005p;
import j0.n;
import j0.p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class FocusRequesterElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final n f9060a;

    public FocusRequesterElement(n r12) {
        this.f9060a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof FocusRequesterElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9060a, ((FocusRequesterElement) r42).f9060a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9060a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        p r02 = new p();
        r02.f12655s = this.f9060a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        p r23 = (p) r22;
        r23.f12655s.f12654a.n(r23);
        n r02 = this.f9060a;
        r23.f12655s = r02;
        r02.f12654a.b(r23);
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f9060a + ')';
    }
}
