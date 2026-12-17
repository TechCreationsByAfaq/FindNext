package androidx.compose.foundation.layout;

import A.f0;
import D0.V;
import Y0.e;
import e0.AbstractC1005p;
import f5.f;

/* loaded from: classes.dex */
final class OffsetElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final float f8971a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8972b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8973c;

    public OffsetElement(float r12, float r22, boolean r32) {
        this.f8971a = r12;
        this.f8972b = r22;
        this.f8973c = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof OffsetElement) == false) goto L8;
        OffsetElement r53 = (OffsetElement) r52;
    L10:
        if (r53 != null) goto L13;
        return false;
    L13:
        if (e.a(this.f8971a, r53.f8971a) == false) goto L20;
        if (e.a(this.f8972b, r53.f8972b) == false) goto L20;
        if (this.f8973c != r53.f8973c) goto L20;
        return true;
    L20:
        return false;
    L8:
        r53 = null;
        goto L10
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f8971a) * 31;
        int r03 = f.o(this.f8972b, r02, 31);
        if (this.f8973c == false) goto L5;
        int r12 = 1231;
    L7:
        return r03 + r12;
    L5:
        r12 = 1237;
        goto L7
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        f0 r02 = new f0();
        r02.f122s = this.f8971a;
        r02.f123t = this.f8972b;
        r02.f124u = this.f8973c;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        f0 r23 = (f0) r22;
        r23.f122s = this.f8971a;
        r23.f123t = this.f8972b;
        r23.f124u = this.f8973c;
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + e.b(this.f8971a) + ", y=" + e.b(this.f8972b) + ", rtlAware=" + this.f8973c + ')';
    }
}
