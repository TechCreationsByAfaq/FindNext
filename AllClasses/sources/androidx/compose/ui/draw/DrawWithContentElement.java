package androidx.compose.ui.draw;

import B5.c;
import D0.V;
import e0.AbstractC1005p;
import i0.g;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class DrawWithContentElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9047a;

    public DrawWithContentElement(c r12) {
        this.f9047a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof DrawWithContentElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9047a, ((DrawWithContentElement) r42).f9047a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9047a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        g r02 = new g();
        r02.f12482s = this.f9047a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        c r02 = this.f9047a;
        ((g) r22).f12482s = r02;
    }

    public final String toString() {
        return "DrawWithContentElement(onDraw=" + this.f9047a + ')';
    }
}
