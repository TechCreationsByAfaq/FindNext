package androidx.compose.foundation.layout;

import A.g0;
import D0.V;
import Y0.e;
import e0.AbstractC1005p;
import f5.f;

/* loaded from: classes.dex */
final class PaddingElement extends V {

    /* renamed from: a, reason: collision with root package name */
    public final float f8974a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8975b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8976c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8977d;

    public PaddingElement(float r42, float r52, float r6, float r7) {
        this.f8974a = r42;
        this.f8975b = r52;
        this.f8976c = r6;
        this.f8977d = r7;
        if (r42 >= 0.0f) goto L7;
        if (e.a(r42, Float.NaN) == true) goto L7;
    L20:
        throw new IllegalArgumentException("Padding must be non-negative");
    L7:
        if (r52 >= 0.0f) goto L11;
        if (e.a(r52, Float.NaN) == false) goto L20;
    L11:
        if (r6 >= 0.0f) goto L15;
        if (e.a(r6, Float.NaN) == false) goto L20;
    L15:
        if (r7 < 0.0f) goto L17;
        return;
    L17:
        if (e.a(r7, Float.NaN) == false) goto L20;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof PaddingElement) == false) goto L5;
        PaddingElement r43 = (PaddingElement) r42;
    L7:
        if (r43 != null) goto L10;
        return false;
    L10:
        if (e.a(this.f8974a, r43.f8974a) == true) goto L12;
        return false;
    L12:
        if (e.a(this.f8975b, r43.f8975b) == true) goto L14;
        return false;
    L14:
        if (e.a(this.f8976c, r43.f8976c) == true) goto L16;
        return false;
    L16:
        if (e.a(this.f8977d, r43.f8977d) == false) goto L22;
        return true;
    L22:
        return false;
    L5:
        r43 = null;
        goto L7
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f8974a) * 31;
        int r03 = f.o(this.f8975b, r02, 31);
        int r04 = f.o(this.f8976c, r03, 31);
        return ((Float.floatToIntBits(this.f8977d) + r04) * 31) + 1231;
    }

    @Override // D0.V
    public final AbstractC1005p j() {
        g0 r02 = new g0();
        r02.f126s = this.f8974a;
        r02.f127t = this.f8975b;
        r02.f128u = this.f8976c;
        r02.f129v = this.f8977d;
        r02.f130w = true;
        return r02;
    }

    @Override // D0.V
    public final void k(AbstractC1005p r22) {
        g0 r23 = (g0) r22;
        r23.f126s = this.f8974a;
        r23.f127t = this.f8975b;
        r23.f128u = this.f8976c;
        r23.f129v = this.f8977d;
        r23.f130w = true;
    }
}
