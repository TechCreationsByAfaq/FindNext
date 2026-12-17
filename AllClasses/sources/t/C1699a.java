package t;

/* renamed from: t.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1699a {

    /* renamed from: a, reason: collision with root package name */
    public final float f15472a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15473b;

    public C1699a(float r12, float r22) {
        this.f15472a = r12;
        this.f15473b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1699a) == true) goto L8;
        return false;
    L8:
        C1699a r53 = (C1699a) r52;
        float r12 = r53.f15472a;
        if (Float.compare(this.f15472a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15473b, r53.f15473b) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15472a) * 31;
        return Float.floatToIntBits(this.f15473b) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("FlingResult(distanceCoefficient=");
        r02.append(this.f15472a);
        r02.append(", velocityCoefficient=");
        return f5.f.t(r02, this.f15473b, ')');
    }
}
