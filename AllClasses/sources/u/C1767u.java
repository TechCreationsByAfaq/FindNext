package u;

/* renamed from: u.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1767u {

    /* renamed from: a, reason: collision with root package name */
    public double f15849a;

    /* renamed from: b, reason: collision with root package name */
    public double f15850b;

    public C1767u(double r12, double r32) {
        this.f15849a = r12;
        this.f15850b = r32;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1767u) == true) goto L8;
        return false;
    L8:
        C1767u r82 = (C1767u) r8;
        if (Double.compare(this.f15849a, r82.f15849a) == 0) goto L12;
        return false;
    L12:
        if (Double.compare(this.f15850b, r82.f15850b) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        long r02 = Double.doubleToLongBits(this.f15849a);
        int r03 = ((int) (r02 ^ (r02 >>> 32))) * 31;
        long r32 = Double.doubleToLongBits(this.f15850b);
        return r03 + ((int) ((r32 >>> 32) ^ r32));
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f15849a + ", _imaginary=" + this.f15850b + ')';
    }
}
