package r0;

/* loaded from: classes.dex */
public final class r extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15238c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15239d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15240e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15241f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final float f15242h;

    /* renamed from: i, reason: collision with root package name */
    public final float f15243i;

    public r(float r22, float r32, float r42, boolean r52, boolean r6, float r7, float r8) {
        super(3);
        this.f15238c = r22;
        this.f15239d = r32;
        this.f15240e = r42;
        this.f15241f = r52;
        this.g = r6;
        this.f15242h = r7;
        this.f15243i = r8;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof r) == true) goto L8;
        return false;
    L8:
        r r53 = (r) r52;
        float r12 = r53.f15238c;
        if (Float.compare(this.f15238c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15239d, r53.f15239d) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f15240e, r53.f15240e) == 0) goto L18;
        return false;
    L18:
        if (this.f15241f == r53.f15241f) goto L21;
        return false;
    L21:
        if (this.g == r53.g) goto L24;
        return false;
    L24:
        if (Float.compare(this.f15242h, r53.f15242h) == 0) goto L27;
        return false;
    L27:
        if (Float.compare(this.f15243i, r53.f15243i) == 0) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.o(this.f15240e, f5.f.o(this.f15239d, Float.floatToIntBits(this.f15238c) * 31, 31), 31);
        int r22 = 1237;
        if (this.f15241f == false) goto L5;
        int r42 = 1231;
    L6:
        int r03 = (r02 + r42) * 31;
        if (this.g == false) goto L10;
        r22 = 1231;
    L10:
        return Float.floatToIntBits(this.f15243i) + f5.f.o(this.f15242h, (r03 + r22) * 31, 31);
    L5:
        r42 = 1237;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        r02.append(this.f15238c);
        r02.append(", verticalEllipseRadius=");
        r02.append(this.f15239d);
        r02.append(", theta=");
        r02.append(this.f15240e);
        r02.append(", isMoreThanHalf=");
        r02.append(this.f15241f);
        r02.append(", isPositiveArc=");
        r02.append(this.g);
        r02.append(", arcStartDx=");
        r02.append(this.f15242h);
        r02.append(", arcStartDy=");
        return f5.f.t(r02, this.f15243i, ')');
    }
}
