package r0;

/* renamed from: r0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1613A extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15095c;

    public C1613A(float r22) {
        super(3);
        this.f15095c = r22;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C1613A) == true) goto L9;
        return false;
    L9:
        if (Float.compare(this.f15095c, ((C1613A) r42).f15095c) == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f15095c);
    }

    public final String toString() {
        return f5.f.t(new StringBuilder("VerticalTo(y="), this.f15095c, ')');
    }
}
