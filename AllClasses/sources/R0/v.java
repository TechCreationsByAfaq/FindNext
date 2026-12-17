package r0;

/* loaded from: classes.dex */
public final class v extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15252c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15253d;

    public v(float r22, float r32) {
        super(3);
        this.f15252c = r22;
        this.f15253d = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof v) == true) goto L8;
        return false;
    L8:
        v r53 = (v) r52;
        float r12 = r53.f15252c;
        if (Float.compare(this.f15252c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15253d, r53.f15253d) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15252c) * 31;
        return Float.floatToIntBits(this.f15253d) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("RelativeMoveTo(dx=");
        r02.append(this.f15252c);
        r02.append(", dy=");
        return f5.f.t(r02, this.f15253d, ')');
    }
}
