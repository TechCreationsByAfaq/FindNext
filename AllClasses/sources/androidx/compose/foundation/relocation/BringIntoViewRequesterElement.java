package androidx.compose.foundation.relocation;

import D.c;
import D.d;
import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
final class BringIntoViewRequesterElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final c f9004a;

    public BringIntoViewRequesterElement(c r12) {
        this.f9004a = r12;
    }

    public final boolean equals(Object r22) {
        if (this != r22) goto L4;
    L9:
        return true;
    L4:
        if ((r22 instanceof BringIntoViewRequesterElement) == false) goto L8;
        c r23 = ((BringIntoViewRequesterElement) r22).f9004a;
        if (l.c(this.f9004a, r23) == true) goto L9;
    L8:
        return false;
    }

    public final int hashCode() {
        return this.f9004a.hashCode();
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        d r02 = new d();
        r02.f1023s = this.f9004a;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        d r33 = (d) r32;
        c r02 = r33.f1023s;
        if ((r02 instanceof c) == false) goto L5;
        l.e(r02, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
        r02.f1022a.n(r33);
    L5:
        c r03 = this.f9004a;
        if ((r03 instanceof c) == false) goto L8;
        r03.f1022a.b(r33);
    L8:
        r33.f1023s = r03;
    }
}
