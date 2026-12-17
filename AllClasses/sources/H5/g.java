package H5;

/* loaded from: classes.dex */
public final class g extends e {

    /* renamed from: d, reason: collision with root package name */
    public static final g f2838d = null;

    static {
        f2838d = new g(1, 0, 1);
    }

    @Override // H5.e
    public final boolean equals(Object r32) {
        if ((r32 instanceof g) == true) goto L5;
    L13:
        return false;
    L5:
        if (isEmpty() == true) goto L7;
    L8:
        g r33 = (g) r32;
        int r02 = r33.f2831a;
        if (this.f2831a != r02) goto L13;
        int r34 = r33.f2832b;
        if (this.f2832b != r34) goto L13;
    L12:
        return true;
    L7:
        if (((g) r32).isEmpty() == true) goto L12;
        goto L8
    }

    @Override // H5.e
    public final int hashCode() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return (this.f2831a * 31) + this.f2832b;
    }

    @Override // H5.e
    public final boolean isEmpty() {
        if (this.f2831a <= this.f2832b) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // H5.e
    public final String toString() {
        return this.f2831a + ".." + this.f2832b;
    }
}
