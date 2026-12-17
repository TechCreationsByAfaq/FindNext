package B;

/* renamed from: B.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0040i {

    /* renamed from: a, reason: collision with root package name */
    public final int f344a;

    /* renamed from: b, reason: collision with root package name */
    public final int f345b;

    public C0040i(int r12, int r22) {
        this.f344a = r12;
        this.f345b = r22;
        if (r12 < 0) goto L9;
        if (r22 < r12) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("end index greater than start");
    L9:
        throw new IllegalArgumentException("negative start index");
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0040i) == true) goto L8;
        return false;
    L8:
        C0040i r53 = (C0040i) r52;
        int r12 = r53.f344a;
        if (this.f344a == r12) goto L12;
        return false;
    L12:
        if (this.f345b == r53.f345b) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        return (this.f344a * 31) + this.f345b;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("Interval(start=");
        r02.append(this.f344a);
        r02.append(", end=");
        return S0.r.t(r02, this.f345b, ')');
    }
}
