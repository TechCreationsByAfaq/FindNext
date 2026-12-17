package r0;

/* loaded from: classes.dex */
public final class s extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15244c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15245d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15246e;

    /* renamed from: f, reason: collision with root package name */
    public final float f15247f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public final float f15248h;

    public s(float r22, float r32, float r42, float r52, float r6, float r7) {
        super(2);
        this.f15244c = r22;
        this.f15245d = r32;
        this.f15246e = r42;
        this.f15247f = r52;
        this.g = r6;
        this.f15248h = r7;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof s) == true) goto L8;
        return false;
    L8:
        s r53 = (s) r52;
        float r12 = r53.f15244c;
        if (Float.compare(this.f15244c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15245d, r53.f15245d) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f15246e, r53.f15246e) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(this.f15247f, r53.f15247f) == 0) goto L21;
        return false;
    L21:
        if (Float.compare(this.g, r53.g) == 0) goto L24;
        return false;
    L24:
        if (Float.compare(this.f15248h, r53.f15248h) == 0) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15244c) * 31;
        int r03 = f5.f.o(this.f15245d, r02, 31);
        int r04 = f5.f.o(this.f15246e, r03, 31);
        int r05 = f5.f.o(this.f15247f, r04, 31);
        int r06 = f5.f.o(this.g, r05, 31);
        return Float.floatToIntBits(this.f15248h) + r06;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("RelativeCurveTo(dx1=");
        r02.append(this.f15244c);
        r02.append(", dy1=");
        r02.append(this.f15245d);
        r02.append(", dx2=");
        r02.append(this.f15246e);
        r02.append(", dy2=");
        r02.append(this.f15247f);
        r02.append(", dx3=");
        r02.append(this.g);
        r02.append(", dy3=");
        return f5.f.t(r02, this.f15248h, ')');
    }
}
