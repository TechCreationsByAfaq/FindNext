package m0;

/* renamed from: m0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1352s {

    /* renamed from: a, reason: collision with root package name */
    public final float f13392a;

    /* renamed from: b, reason: collision with root package name */
    public final float f13393b;

    public C1352s(float r12, float r22) {
        this.f13392a = r12;
        this.f13393b = r22;
    }

    public final float[] a() {
        float r02 = this.f13392a;
        float r12 = this.f13393b;
        return new float[]{r02 / r12, 1.0f, ((1.0f - r02) - r12) / r12};
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1352s) == true) goto L8;
        return false;
    L8:
        C1352s r53 = (C1352s) r52;
        float r12 = r53.f13392a;
        if (Float.compare(this.f13392a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f13393b, r53.f13393b) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f13392a) * 31;
        return Float.floatToIntBits(this.f13393b) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("WhitePoint(x=");
        r02.append(this.f13392a);
        r02.append(", y=");
        return f5.f.t(r02, this.f13393b, ')');
    }
}
