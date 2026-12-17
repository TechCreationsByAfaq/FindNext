package v;

import l0.C1292u;

/* renamed from: v.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1815v {

    /* renamed from: a, reason: collision with root package name */
    public final float f16092a;

    /* renamed from: b, reason: collision with root package name */
    public final l0.U f16093b;

    public C1815v(float r12, l0.U r22) {
        this.f16092a = r12;
        this.f16093b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1815v) == true) goto L8;
        return false;
    L8:
        C1815v r53 = (C1815v) r52;
        float r12 = r53.f16092a;
        if (Y0.e.a(this.f16092a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f16093b.equals(r53.f16093b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f16092a) * 31;
        return C1292u.i(this.f16093b.f13033a) + r02;
    }

    public final String toString() {
        return "BorderStroke(width=" + Y0.e.b(this.f16092a) + ", brush=" + this.f16093b + ')';
    }
}
