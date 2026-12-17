package r0;

/* loaded from: classes.dex */
public final class y extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15262c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15263d;

    public y(float r22, float r32) {
        super(1);
        this.f15262c = r22;
        this.f15263d = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof y) == true) goto L8;
        return false;
    L8:
        y r53 = (y) r52;
        float r12 = r53.f15262c;
        if (Float.compare(this.f15262c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15263d, r53.f15263d) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15262c) * 31;
        return Float.floatToIntBits(this.f15263d) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("RelativeReflectiveQuadTo(dx=");
        r02.append(this.f15262c);
        r02.append(", dy=");
        return f5.f.t(r02, this.f15263d, ')');
    }
}
