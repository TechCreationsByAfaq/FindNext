package androidx.compose.material3;

import D0.AbstractC0124f;
import D0.V;
import P.v1;
import e0.AbstractC1005p;
import kotlin.jvm.internal.l;
import u.AbstractC1751d;
import z.j;

/* loaded from: classes.dex */
final class ThumbElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final j f9037a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9038b;

    public ThumbElement(j r12, boolean r22) {
        this.f9037a = r12;
        this.f9038b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof ThumbElement) == true) goto L8;
        return false;
    L8:
        ThumbElement r53 = (ThumbElement) r52;
        j r12 = r53.f9037a;
        if (l.c(this.f9037a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f9038b == r53.f9038b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f9037a.hashCode() * 31;
        if (this.f9038b == false) goto L5;
        int r12 = 1231;
    L7:
        return r02 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        v1 r02 = new v1();
        r02.f5465s = this.f9037a;
        r02.f5466t = this.f9038b;
        r02.f5470x = Float.NaN;
        r02.f5471y = Float.NaN;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r32) {
        v1 r33 = (v1) r32;
        r33.f5465s = this.f9037a;
        boolean r02 = r33.f5466t;
        boolean r12 = this.f9038b;
        if (r02 == r12) goto L5;
        AbstractC0124f.o(r33);
    L5:
        r33.f5466t = r12;
        if (r33.f5469w != null) goto L11;
        if (Float.isNaN(r33.f5471y) == true) goto L11;
        r33.f5469w = AbstractC1751d.a(r33.f5471y);
    L11:
        if (r33.f5468v == null) goto L13;
        return;
    L13:
        if (Float.isNaN(r33.f5470x) == true) goto L17;
        r33.f5468v = AbstractC1751d.a(r33.f5470x);
        return;
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f9037a + ", checked=" + this.f9038b + ')';
    }
}
