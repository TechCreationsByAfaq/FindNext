package r0;

/* loaded from: classes.dex */
public final class t extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15249c;

    public t(float r22) {
        super(3);
        this.f15249c = r22;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof t) == true) goto L9;
        return false;
    L9:
        if (Float.compare(this.f15249c, ((t) r42).f15249c) == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f15249c);
    }

    public final String toString() {
        return f5.f.t(new StringBuilder("RelativeHorizontalTo(dx="), this.f15249c, ')');
    }
}
