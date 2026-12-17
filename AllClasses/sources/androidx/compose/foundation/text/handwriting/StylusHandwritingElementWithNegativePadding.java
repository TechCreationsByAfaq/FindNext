package androidx.compose.foundation.text.handwriting;

import D0.V;
import H.c;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class StylusHandwritingElementWithNegativePadding extends V {

    /* renamed from: a, reason: collision with root package name */
    public final B5.a f9024a;

    public StylusHandwritingElementWithNegativePadding(B5.a r12) {
        this.f9024a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof StylusHandwritingElementWithNegativePadding) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9024a, ((StylusHandwritingElementWithNegativePadding) r42).f9024a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9024a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        return new c(this.f9024a);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        B5.a r02 = this.f9024a;
        ((c) r22).f2756u = r02;
    }

    public final String toString() {
        return "StylusHandwritingElementWithNegativePadding(onHandwritingSlopExceeded=" + this.f9024a + ')';
    }
}
