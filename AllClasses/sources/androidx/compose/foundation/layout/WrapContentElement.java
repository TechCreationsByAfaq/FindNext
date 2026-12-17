package androidx.compose.foundation.layout;

import A.D0;
import B5.e;
import D0.V;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import u.AbstractC1756i;

/* loaded from: classes.dex */
final class WrapContentElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final int f8986a;

    /* renamed from: b, reason: collision with root package name */
    public final m f8987b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8988c;

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(int r12, e r22, Object r32) {
        this.f8986a = r12;
        this.f8987b = (m) r22;
        this.f8988c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L9;
        return false;
    L9:
        if (WrapContentElement.class == r52.getClass()) goto L11;
        return false;
    L11:
        WrapContentElement r53 = (WrapContentElement) r52;
        if (this.f8986a == r53.f8986a) goto L15;
        return false;
    L15:
        if (l.c(this.f8988c, r53.f8988c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = ((AbstractC1756i.e(this.f8986a) * 31) + 1237) * 31;
        return this.f8988c.hashCode() + r02;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        D0 r02 = new D0();
        r02.f14s = this.f8986a;
        r02.f15t = this.f8987b;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        D0 r23 = (D0) r22;
        r23.f14s = this.f8986a;
        r23.f15t = this.f8987b;
    }
}
