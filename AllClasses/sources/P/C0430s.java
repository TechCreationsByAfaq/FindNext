package P;

/* renamed from: P.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0430s {

    /* renamed from: a, reason: collision with root package name */
    public final float f5399a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5400b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5401c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5402d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5403e;

    public C0430s(float r12, float r22, float r32, float r42, float r52) {
        this.f5399a = r12;
        this.f5400b = r22;
        this.f5401c = r32;
        this.f5402d = r42;
        this.f5403e = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L26:
        return false;
    L8:
        if ((r52 instanceof C0430s) == false) goto L26;
        C0430s r53 = (C0430s) r52;
        float r22 = r53.f5399a;
        if (Y0.e.a(this.f5399a, r22) == true) goto L14;
        return false;
    L14:
        if (Y0.e.a(this.f5400b, r53.f5400b) == true) goto L17;
        return false;
    L17:
        if (Y0.e.a(this.f5401c, r53.f5401c) == true) goto L20;
        return false;
    L20:
        if (Y0.e.a(this.f5402d, r53.f5402d) == true) goto L23;
        return false;
    L23:
        if (Y0.e.a(this.f5403e, r53.f5403e) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f5399a) * 31;
        int r03 = f5.f.o(this.f5400b, r02, 31);
        int r04 = f5.f.o(this.f5401c, r03, 31);
        int r05 = f5.f.o(this.f5402d, r04, 31);
        return Float.floatToIntBits(this.f5403e) + r05;
    }
}
