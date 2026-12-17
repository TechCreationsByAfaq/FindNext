package androidx.compose.ui.draw;

import B5.c;
import D0.V;
import e0.AbstractC1005p;
import i0.C1182e;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class DrawBehindElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9045a;

    public DrawBehindElement(c r12) {
        this.f9045a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof DrawBehindElement) == true) goto L9;
        return false;
    L9:
        if (l.c(this.f9045a, ((DrawBehindElement) r42).f9045a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return this.f9045a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        C1182e r02 = new C1182e();
        r02.f12481s = this.f9045a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        c r02 = this.f9045a;
        ((C1182e) r22).f12481s = r02;
    }

    public final String toString() {
        return "DrawBehindElement(onDraw=" + this.f9045a + ')';
    }
}
