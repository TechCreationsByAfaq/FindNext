package androidx.compose.ui.layout;

import B0.C0067q;
import D0.V;
import e0.AbstractC1005p;

/* loaded from: classes.dex */
final class LayoutIdElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final String f9087a;

    public LayoutIdElement(String r12) {
        this.f9087a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof LayoutIdElement) == true) goto L9;
        return false;
    L9:
        if (this.f9087a.equals(((LayoutIdElement) r42).f9087a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9087a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C0067q r02 = new C0067q();
        r02.f474s = this.f9087a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        String r02 = this.f9087a;
        ((C0067q) r22).f474s = r02;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f9087a + ')';
    }
}
