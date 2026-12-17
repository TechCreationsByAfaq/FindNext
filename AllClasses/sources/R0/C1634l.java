package r0;

/* renamed from: r0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1634l extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15223c;

    public C1634l(float r22) {
        super(3);
        this.f15223c = r22;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C1634l) == true) goto L9;
        return false;
    L9:
        if (Float.compare(this.f15223c, ((C1634l) r42).f15223c) == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f15223c);
    }

    public final String toString() {
        return f5.f.t(new StringBuilder("HorizontalTo(x="), this.f15223c, ')');
    }
}
