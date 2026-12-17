package r0;

/* renamed from: r0.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1636n extends AbstractC1614B {

    /* renamed from: c, reason: collision with root package name */
    public final float f15226c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15227d;

    public C1636n(float r22, float r32) {
        super(3);
        this.f15226c = r22;
        this.f15227d = r32;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1636n) == true) goto L8;
        return false;
    L8:
        C1636n r53 = (C1636n) r52;
        float r12 = r53.f15226c;
        if (Float.compare(this.f15226c, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15227d, r53.f15227d) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15226c) * 31;
        return Float.floatToIntBits(this.f15227d) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("MoveTo(x=");
        r02.append(this.f15226c);
        r02.append(", y=");
        return f5.f.t(r02, this.f15227d, ')');
    }
}
