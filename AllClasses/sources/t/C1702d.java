package t;

/* renamed from: t.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1702d {

    /* renamed from: a, reason: collision with root package name */
    public final float f15476a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15477b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15478c;

    public C1702d(float r12, float r22, long r32) {
        this.f15476a = r12;
        this.f15477b = r22;
        this.f15478c = r32;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1702d) == true) goto L8;
        return false;
    L8:
        C1702d r82 = (C1702d) r8;
        float r12 = r82.f15476a;
        if (Float.compare(this.f15476a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f15477b, r82.f15477b) == 0) goto L15;
        return false;
    L15:
        if (this.f15478c == r82.f15478c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15476a) * 31;
        int r03 = f5.f.o(this.f15477b, r02, 31);
        long r22 = this.f15478c;
        return r03 + ((int) (r22 ^ (r22 >>> 32)));
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f15476a + ", distance=" + this.f15477b + ", duration=" + this.f15478c + ')';
    }
}
