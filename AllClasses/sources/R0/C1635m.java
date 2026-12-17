package r0;

/* renamed from: r0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1635m extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15224c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15225d;

    public C1635m(float r22, float r32) {
        super(3);
        this.f15224c = r22;
        this.f15225d = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1635m) == true) goto L8;
        return false;
    L8:
        C1635m r53 = (C1635m) r52;
        float r12 = r53.f15224c;
        if (Float.compare(this.f15224c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15225d, r53.f15225d) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15224c) * 31;
        return Float.floatToIntBits(this.f15225d) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("LineTo(x=");
        r02.append(this.f15224c);
        r02.append(", y=");
        return f5.f.t(r02, this.f15225d, ')');
    }
}
