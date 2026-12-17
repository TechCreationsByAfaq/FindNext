package androidx.compose.foundation.selection;

import D0.AbstractC0124f;
import D0.V;
import K0.g;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import z.j;

/* loaded from: classes.dex */
final class ToggleableElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9011a;

    /* renamed from: b, reason: collision with root package name */
    public final j f9012b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9013c;

    /* renamed from: d, reason: collision with root package name */
    public final g f9014d;

    /* renamed from: e, reason: collision with root package name */
    public final B5.c f9015e;

    public ToggleableElement(boolean r12, j r22, boolean r32, g r42, B5.c r52) {
        this.f9011a = r12;
        this.f9012b = r22;
        this.f9013c = r32;
        this.f9014d = r42;
        this.f9015e = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L9;
        return false;
    L9:
        if (ToggleableElement.class == r52.getClass()) goto L11;
        return false;
    L11:
        ToggleableElement r53 = (ToggleableElement) r52;
        if (this.f9011a == r53.f9011a) goto L15;
        return false;
    L15:
        if (l.c(this.f9012b, r53.f9012b) == true) goto L18;
        return false;
    L18:
        if (l.c(null, null) == true) goto L21;
        return false;
    L21:
        if (this.f9013c == r53.f9013c) goto L24;
        return false;
    L24:
        if (this.f9014d.equals(r53.f9014d) == true) goto L27;
        return false;
    L27:
        if (this.f9015e == r53.f9015e) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        int r12 = 1237;
        if (this.f9011a == false) goto L5;
        int r02 = 1231;
    L6:
        int r03 = r02 * 31;
        j r32 = this.f9012b;
        if (r32 == null) goto L9;
        int r33 = r32.hashCode();
    L10:
        int r04 = (r03 + r33) * 961;
        if (this.f9013c == false) goto L14;
        r12 = 1231;
    L14:
        return this.f9015e.hashCode() + ((((r04 + r12) * 31) + this.f9014d.f3338a) * 31);
    L9:
        r33 = 0;
        goto L10
    L5:
        r02 = 1237;
        goto L6
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        g r42 = this.f9014d;
        j r22 = this.f9012b;
        B5.c r52 = this.f9015e;
        return new E.c(this.f9011a, r22, this.f9013c, r42, r52);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r8) {
        E.c r02 = (E.c) r8;
        boolean r82 = r02.M;
        boolean r12 = this.f9011a;
        if (r82 == r12) goto L5;
        r02.M = r12;
        AbstractC0124f.p(r02);
    L5:
        r02.N = this.f9015e;
        g r52 = this.f9014d;
        r02.A0(this.f9012b, null, this.f9013c, null, r52, r02.f1697O);
    }
}
