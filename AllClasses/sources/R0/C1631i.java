package r0;

/* renamed from: r0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1631i extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15211c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15212d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15213e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15214f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final float f15215h;

    /* renamed from: i, reason: collision with root package name */
    public final float f15216i;

    public C1631i(float r22, float r32, float r42, boolean r52, boolean r6, float r7, float r8) {
        super(3);
        this.f15211c = r22;
        this.f15212d = r32;
        this.f15213e = r42;
        this.f15214f = r52;
        this.g = r6;
        this.f15215h = r7;
        this.f15216i = r8;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1631i) == true) goto L8;
        return false;
    L8:
        C1631i r53 = (C1631i) r52;
        float r12 = r53.f15211c;
        if (Float.compare(this.f15211c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15212d, r53.f15212d) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f15213e, r53.f15213e) == 0) goto L18;
        return false;
    L18:
        if (this.f15214f == r53.f15214f) goto L21;
        return false;
    L21:
        if (this.g == r53.g) goto L24;
        return false;
    L24:
        if (Float.compare(this.f15215h, r53.f15215h) == 0) goto L27;
        return false;
    L27:
        if (Float.compare(this.f15216i, r53.f15216i) == 0) goto L29;
        return false;
    L29:
        return true;
    }

    public final int hashCode() {
        int r02 = f5.f.o(this.f15213e, f5.f.o(this.f15212d, Float.floatToIntBits(this.f15211c) * 31, 31), 31);
        int r22 = 1237;
        if (this.f15214f == false) goto L5;
        int r42 = 1231;
    L6:
        int r03 = (r02 + r42) * 31;
        if (this.g == false) goto L10;
        r22 = 1231;
    L10:
        return Float.floatToIntBits(this.f15216i) + f5.f.o(this.f15215h, (r03 + r22) * 31, 31);
    L5:
        r42 = 1237;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("ArcTo(horizontalEllipseRadius=");
        r02.append(this.f15211c);
        r02.append(", verticalEllipseRadius=");
        r02.append(this.f15212d);
        r02.append(", theta=");
        r02.append(this.f15213e);
        r02.append(", isMoreThanHalf=");
        r02.append(this.f15214f);
        r02.append(", isPositiveArc=");
        r02.append(this.g);
        r02.append(", arcStartX=");
        r02.append(this.f15215h);
        r02.append(", arcStartY=");
        return f5.f.t(r02, this.f15216i, ')');
    }
}
