package r0;

/* loaded from: classes.dex */
public final class x extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15258c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15259d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15260e;

    /* renamed from: f, reason: collision with root package name */
    public final float f15261f;

    public x(float r22, float r32, float r42, float r52) {
        super(2);
        this.f15258c = r22;
        this.f15259d = r32;
        this.f15260e = r42;
        this.f15261f = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof x) == true) goto L8;
        return false;
    L8:
        x r53 = (x) r52;
        float r12 = r53.f15258c;
        if (Float.compare(this.f15258c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15259d, r53.f15259d) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f15260e, r53.f15260e) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(this.f15261f, r53.f15261f) == 0) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15258c) * 31;
        int r03 = f5.f.o(this.f15259d, r02, 31);
        int r04 = f5.f.o(this.f15260e, r03, 31);
        return Float.floatToIntBits(this.f15261f) + r04;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
        r02.append(this.f15258c);
        r02.append(", dy1=");
        r02.append(this.f15259d);
        r02.append(", dx2=");
        r02.append(this.f15260e);
        r02.append(", dy2=");
        return f5.f.t(r02, this.f15261f, ')');
    }
}
