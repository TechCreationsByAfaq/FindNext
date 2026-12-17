package androidx.compose.foundation.lazy.layout;

import B.E;
import C.C0111m;
import D0.AbstractC0124f;
import D0.V;
import I5.g;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import x.EnumC1865P;

/* loaded from: classes.dex */
final class LazyLayoutSemanticsModifier extends V {

    /* renamed from: a, reason: collision with root package name */
    public final g f8996a;

    /* renamed from: b, reason: collision with root package name */
    public final C0111m f8997b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8998c;

    public LazyLayoutSemanticsModifier(g r12, C0111m r22, boolean r32) {
        this.f8996a = r12;
        this.f8997b = r22;
        this.f8998c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof LazyLayoutSemanticsModifier) == true) goto L8;
        return false;
    L8:
        LazyLayoutSemanticsModifier r53 = (LazyLayoutSemanticsModifier) r52;
        g r12 = r53.f8996a;
        if (this.f8996a == r12) goto L12;
        return false;
    L12:
        if (l.c(this.f8997b, r53.f8997b) == true) goto L15;
        return false;
    L15:
        if (this.f8998c == r53.f8998c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = (EnumC1865P.f16472b.hashCode() + ((this.f8997b.hashCode() + (this.f8996a.hashCode() * 31)) * 31)) * 31;
        if (this.f8998c == false) goto L5;
        int r12 = 1231;
    L7:
        return ((r02 + r12) * 31) + 1237;
    L5:
        r12 = 1237;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        g r12 = this.f8996a;
        boolean r22 = this.f8998c;
        return new E(r12, this.f8997b, r22);
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        E r33 = (E) r32;
        r33.f274s = this.f8996a;
        r33.f275t = this.f8997b;
        boolean r02 = r33.f276u;
        boolean r12 = this.f8998c;
        if (r02 == r12) goto L7;
        r33.f276u = r12;
        r33.u0();
        AbstractC0124f.p(r33);
        return;
    }
}
