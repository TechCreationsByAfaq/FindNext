package P;

/* loaded from: classes.dex */
public final class K0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f4910a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4911b;

    /* renamed from: c, reason: collision with root package name */
    public final float f4912c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4913d;

    /* renamed from: e, reason: collision with root package name */
    public final float f4914e;

    /* renamed from: f, reason: collision with root package name */
    public final float f4915f;

    public K0(float r12, float r22, float r32, float r42, float r52, float r6) {
        this.f4910a = r12;
        this.f4911b = r22;
        this.f4912c = r32;
        this.f4913d = r42;
        this.f4914e = r52;
        this.f4915f = r6;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if ((r52 instanceof K0) == false) goto L26;
        K0 r53 = (K0) r52;
        float r22 = r53.f4910a;
        if (Y0.e.a(this.f4910a, r22) == true) goto L14;
        return false;
    L14:
        if (Y0.e.a(this.f4911b, r53.f4911b) == true) goto L17;
        return false;
    L17:
        if (Y0.e.a(this.f4912c, r53.f4912c) == true) goto L20;
        return false;
    L20:
        if (Y0.e.a(this.f4913d, r53.f4913d) == true) goto L23;
        return false;
    L23:
        if (Y0.e.a(this.f4915f, r53.f4915f) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f4910a) * 31;
        int r03 = f5.f.o(this.f4911b, r02, 31);
        int r04 = f5.f.o(this.f4912c, r03, 31);
        int r05 = f5.f.o(this.f4913d, r04, 31);
        return Float.floatToIntBits(this.f4915f) + r05;
    }
}
