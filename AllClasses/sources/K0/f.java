package K0;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final f f3336b = null;

    /* renamed from: a, reason: collision with root package name */
    public final H5.d f3337a;

    static {
        f3336b = new f(new H5.d(0.0f, 0.0f));
    }

    public f(H5.d r22) {
        this.f3337a = r22;
        if (Float.isNaN(0.0f) == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("current must not be NaN");
    }

    public final H5.d a() {
        return this.f3337a;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof f) == true) goto L8;
        return false;
    L8:
        f r43 = (f) r42;
        r43.getClass();
        if (this.f3337a.equals(r43.f3337a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(0.0f) * 31;
        return (this.f3337a.hashCode() + r02) * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=0.0, range=" + this.f3337a + ", steps=0)";
    }
}
