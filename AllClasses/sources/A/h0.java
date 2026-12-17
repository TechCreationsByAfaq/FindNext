package A;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f136a;

    /* renamed from: b, reason: collision with root package name */
    public final float f137b;

    /* renamed from: c, reason: collision with root package name */
    public final float f138c;

    /* renamed from: d, reason: collision with root package name */
    public final float f139d;

    public h0(float r22, float r32, float r42, float r52) {
        this.f136a = r22;
        this.f137b = r32;
        this.f138c = r42;
        this.f139d = r52;
        if (r22 < 0.0f) goto L18;
        if (r32 < 0.0f) goto L16;
        if (r42 < 0.0f) goto L14;
        if (r52 < 0.0f) goto L12;
        return;
    L12:
        throw new IllegalArgumentException("Bottom padding must be non-negative");
    L14:
        throw new IllegalArgumentException("End padding must be non-negative");
    L16:
        throw new IllegalArgumentException("Top padding must be non-negative");
    L18:
        throw new IllegalArgumentException("Start padding must be non-negative");
    }

    public final float a(Y0.k r22) {
        if (r22 != Y0.k.f7360a) goto L6;
        return this.f136a;
    L6:
        return this.f138c;
    }

    public final float b(Y0.k r22) {
        if (r22 != Y0.k.f7360a) goto L6;
        return this.f138c;
    L6:
        return this.f136a;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof h0) == true) goto L5;
        return false;
    L5:
        h0 r43 = (h0) r42;
        float r02 = r43.f136a;
        if (Y0.e.a(this.f136a, r02) == true) goto L8;
        return false;
    L8:
        if (Y0.e.a(this.f137b, r43.f137b) == true) goto L10;
        return false;
    L10:
        if (Y0.e.a(this.f138c, r43.f138c) == true) goto L12;
        return false;
    L12:
        if (Y0.e.a(this.f139d, r43.f139d) == false) goto L18;
        return true;
    L18:
        return false;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f136a) * 31;
        int r03 = f5.f.o(this.f137b, r02, 31);
        int r04 = f5.f.o(this.f138c, r03, 31);
        return Float.floatToIntBits(this.f139d) + r04;
    }

    public final String toString() {
        return "PaddingValues(start=" + Y0.e.b(this.f136a) + ", top=" + Y0.e.b(this.f137b) + ", end=" + Y0.e.b(this.f138c) + ", bottom=" + Y0.e.b(this.f139d) + ')';
    }
}
