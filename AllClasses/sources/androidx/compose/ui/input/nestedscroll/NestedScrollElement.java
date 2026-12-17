package androidx.compose.ui.input.nestedscroll;

import D0.V;
import S0.E;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import w0.InterfaceC1843a;
import w0.d;
import w0.g;

/* loaded from: classes.dex */
final class NestedScrollElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1843a f9081a;

    /* renamed from: b, reason: collision with root package name */
    public final d f9082b;

    public NestedScrollElement(InterfaceC1843a r12, d r22) {
        this.f9081a = r12;
        this.f9082b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof NestedScrollElement) == true) goto L5;
        return false;
    L5:
        NestedScrollElement r43 = (NestedScrollElement) r42;
        if (l.c(r43.f9081a, this.f9081a) == true) goto L9;
        return false;
    L9:
        if (l.c(r43.f9082b, this.f9082b) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f9081a.hashCode() * 31;
        d r12 = this.f9082b;
        if (r12 == null) goto L5;
        int r13 = r12.hashCode();
    L7:
        return r02 + r13;
    L5:
        r13 = 0;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        return new g(this.f9081a, this.f9082b);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r42) {
        g r43 = (g) r42;
        r43.f16335s = this.f9081a;
        d r02 = r43.f16336t;
        if (r02.f16321a != r43) goto L5;
        r02.f16321a = null;
    L5:
        d r12 = this.f9082b;
        if (r12 != null) goto L9;
        r43.f16336t = new d();
    L12:
        if (r43.f11180r == false) goto L15;
        d r03 = r43.f16336t;
        r03.f16321a = r43;
        r03.f16322b = new E(r43, 12);
        r03.f16323c = r43.i0();
        return;
    L15:
        return;
    L9:
        if (r12.equals(r02) == true) goto L12;
        r43.f16336t = r12;
        goto L12
    }
}
