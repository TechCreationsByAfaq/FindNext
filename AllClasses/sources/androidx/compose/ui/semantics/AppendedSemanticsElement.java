package androidx.compose.ui.semantics;

import B5.c;
import D0.V;
import e0.AbstractC1005p;
import e0.InterfaceC1004o;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AppendedSemanticsElement extends V implements InterfaceC1004o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9097a;

    /* renamed from: b, reason: collision with root package name */
    public final c f9098b;

    public AppendedSemanticsElement(c r12, boolean r22) {
        this.f9097a = r22;
        this.f9098b = r12;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof AppendedSemanticsElement) == true) goto L8;
        return false;
    L8:
        AppendedSemanticsElement r53 = (AppendedSemanticsElement) r52;
        boolean r12 = r53.f9097a;
        if (this.f9097a == r12) goto L12;
        return false;
    L12:
        if (l.c(this.f9098b, r53.f9098b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        if (this.f9097a == false) goto L5;
        int r02 = 1231;
    L6:
        int r12 = this.f9098b.hashCode();
        return r12 + (r02 * 31);
    L5:
        r02 = 1237;
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        K0.c r02 = new K0.c();
        r02.f3334s = this.f9097a;
        r02.f3335t = this.f9098b;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        K0.c r23 = (K0.c) r22;
        r23.f3334s = this.f9097a;
        r23.f3335t = this.f9098b;
    }

    public final String toString() {
        return "AppendedSemanticsElement(mergeDescendants=" + this.f9097a + ", properties=" + this.f9098b + ')';
    }
}
