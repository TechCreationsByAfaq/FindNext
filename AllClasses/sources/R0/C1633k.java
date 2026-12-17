package r0;

/* renamed from: r0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1633k extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15218c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15219d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15220e;

    /* renamed from: f, reason: collision with root package name */
    public final float f15221f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public final float f15222h;

    public C1633k(float r22, float r32, float r42, float r52, float r6, float r7) {
        super(2);
        this.f15218c = r22;
        this.f15219d = r32;
        this.f15220e = r42;
        this.f15221f = r52;
        this.g = r6;
        this.f15222h = r7;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1633k) == true) goto L8;
        return false;
    L8:
        C1633k r53 = (C1633k) r52;
        float r12 = r53.f15218c;
        if (Float.compare(this.f15218c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15219d, r53.f15219d) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f15220e, r53.f15220e) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(this.f15221f, r53.f15221f) == 0) goto L21;
        return false;
    L21:
        if (Float.compare(this.g, r53.g) == 0) goto L24;
        return false;
    L24:
        if (Float.compare(this.f15222h, r53.f15222h) == 0) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15218c) * 31;
        int r03 = f5.f.o(this.f15219d, r02, 31);
        int r04 = f5.f.o(this.f15220e, r03, 31);
        int r05 = f5.f.o(this.f15221f, r04, 31);
        int r06 = f5.f.o(this.g, r05, 31);
        return Float.floatToIntBits(this.f15222h) + r06;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("CurveTo(x1=");
        r02.append(this.f15218c);
        r02.append(", y1=");
        r02.append(this.f15219d);
        r02.append(", x2=");
        r02.append(this.f15220e);
        r02.append(", y2=");
        r02.append(this.f15221f);
        r02.append(", x3=");
        r02.append(this.g);
        r02.append(", y3=");
        return f5.f.t(r02, this.f15222h, ')');
    }
}
