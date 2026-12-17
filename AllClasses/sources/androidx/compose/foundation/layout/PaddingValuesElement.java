package androidx.compose.foundation.layout;

import A.h0;
import A.i0;
import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class PaddingValuesElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final h0 f8978a;

    public PaddingValuesElement(h0 r12) {
        this.f8978a = r12;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof PaddingValuesElement) == false) goto L5;
        PaddingValuesElement r23 = (PaddingValuesElement) r22;
    L6:
        if (r23 != null) goto L10;
        return false;
    L10:
        return l.c(this.f8978a, r23.f8978a);
    L5:
        r23 = null;
        goto L6
    }

    public final int hashCode() {
        return this.f8978a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        i0 r02 = new i0();
        r02.f142s = this.f8978a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        h0 r02 = this.f8978a;
        ((i0) r22).f142s = r02;
    }
}
