package androidx.compose.foundation;

import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import v.M;
import z.j;

/* loaded from: classes.dex */
final class FocusableElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final j f8936a;

    public FocusableElement(j r12) {
        this.f8936a = r12;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof FocusableElement) == true) goto L8;
        return false;
    L8:
        j r43 = ((FocusableElement) r42).f8936a;
        if (l.c(this.f8936a, r43) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        j r02 = this.f8936a;
        if (r02 != null) goto L7;
        return 0;
    L7:
        return r02.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        return new M(this.f8936a);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        ((M) r22).x0(this.f8936a);
    }
}
