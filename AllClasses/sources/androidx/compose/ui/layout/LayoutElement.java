package androidx.compose.ui.layout;

import B0.C0068s;
import B5.f;
import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class LayoutElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final f f9086a;

    public LayoutElement(f r12) {
        this.f9086a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof LayoutElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9086a, ((LayoutElement) r42).f9086a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9086a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C0068s r02 = new C0068s();
        r02.f475s = this.f9086a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        f r02 = this.f9086a;
        ((C0068s) r22).f475s = r02;
    }

    public final String toString() {
        return "LayoutElement(measure=" + this.f9086a + ')';
    }
}
