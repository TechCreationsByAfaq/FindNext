package X0;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: c, reason: collision with root package name */
    public static final o f7281c = null;

    /* renamed from: a, reason: collision with root package name */
    public final float f7282a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7283b;

    static {
        f7281c = new o(1.0f, 0.0f);
    }

    public o(float r12, float r22) {
        this.f7282a = r12;
        this.f7283b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof o) == true) goto L8;
        return false;
    L8:
        o r53 = (o) r52;
        float r12 = r53.f7282a;
        if (this.f7282a == r12) goto L11;
    L13:
        return false;
    L11:
        if (this.f7283b != r53.f7283b) goto L13;
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f7282a) * 31;
        return Float.floatToIntBits(this.f7283b) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("TextGeometricTransform(scaleX=");
        r02.append(this.f7282a);
        r02.append(", skewX=");
        return f5.f.t(r02, this.f7283b, ')');
    }
}
