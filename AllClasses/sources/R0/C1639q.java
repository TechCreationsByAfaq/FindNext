package r0;

/* renamed from: r0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1639q extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15236c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15237d;

    public C1639q(float r22, float r32) {
        super(1);
        this.f15236c = r22;
        this.f15237d = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1639q) == true) goto L8;
        return false;
    L8:
        C1639q r53 = (C1639q) r52;
        float r12 = r53.f15236c;
        if (Float.compare(this.f15236c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15237d, r53.f15237d) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15236c) * 31;
        return Float.floatToIntBits(this.f15237d) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ReflectiveQuadTo(x=");
        r02.append(this.f15236c);
        r02.append(", y=");
        return f5.f.t(r02, this.f15237d, ')');
    }
}
