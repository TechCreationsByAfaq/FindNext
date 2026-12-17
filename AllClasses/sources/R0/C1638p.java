package r0;

/* renamed from: r0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1638p extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15232c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15233d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15234e;

    /* renamed from: f, reason: collision with root package name */
    public final float f15235f;

    public C1638p(float r22, float r32, float r42, float r52) {
        super(2);
        this.f15232c = r22;
        this.f15233d = r32;
        this.f15234e = r42;
        this.f15235f = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1638p) == true) goto L8;
        return false;
    L8:
        C1638p r53 = (C1638p) r52;
        float r12 = r53.f15232c;
        if (Float.compare(this.f15232c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15233d, r53.f15233d) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f15234e, r53.f15234e) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(this.f15235f, r53.f15235f) == 0) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15232c) * 31;
        int r03 = f5.f.o(this.f15233d, r02, 31);
        int r04 = f5.f.o(this.f15234e, r03, 31);
        return Float.floatToIntBits(this.f15235f) + r04;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ReflectiveCurveTo(x1=");
        r02.append(this.f15232c);
        r02.append(", y1=");
        r02.append(this.f15233d);
        r02.append(", x2=");
        r02.append(this.f15234e);
        r02.append(", y2=");
        return f5.f.t(r02, this.f15235f, ')');
    }
}
