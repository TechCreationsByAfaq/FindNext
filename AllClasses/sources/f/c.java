package F;

import k0.C1246f;

/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float f2231a;

    public c(float r22) {
        this.f2231a = r22;
        if (r22 < 0.0f) goto L8;
        if (r22 > 100.0f) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
    }

    @Override // F.a
    public final float a(long r12, Y0.b r32) {
        float r13 = C1246f.c(r12);
        return (this.f2231a / 100.0f) * r13;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof c) == true) goto L9;
        return false;
    L9:
        if (Float.compare(this.f2231a, ((c) r42).f2231a) == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f2231a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f2231a + "%)";
    }
}
