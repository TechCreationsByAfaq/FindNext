package k0;

/* renamed from: k0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1244d {

    /* renamed from: e, reason: collision with root package name */
    public static final C1244d f12874e = null;

    /* renamed from: a, reason: collision with root package name */
    public final float f12875a;

    /* renamed from: b, reason: collision with root package name */
    public final float f12876b;

    /* renamed from: c, reason: collision with root package name */
    public final float f12877c;

    /* renamed from: d, reason: collision with root package name */
    public final float f12878d;

    static {
        f12874e = new C1244d(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public C1244d(float r12, float r22, float r32, float r42) {
        this.f12875a = r12;
        this.f12876b = r22;
        this.f12877c = r32;
        this.f12878d = r42;
    }

    public final long a() {
        return I2.b.j((c() / 2.0f) + this.f12875a, (b() / 2.0f) + this.f12876b);
    }

    public final float b() {
        return this.f12878d - this.f12876b;
    }

    public final float c() {
        return this.f12877c - this.f12875a;
    }

    public final C1244d d(C1244d r6) {
        float r12 = r6.f12875a;
        return new C1244d(Math.max(this.f12875a, r12), Math.max(this.f12876b, r6.f12876b), Math.min(this.f12877c, r6.f12877c), Math.min(this.f12878d, r6.f12878d));
    }

    public final boolean e() {
        if (this.f12875a < this.f12877c) goto L5;
    L8:
        return true;
    L5:
        if (this.f12876b >= this.f12878d) goto L8;
        return false;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1244d) == true) goto L8;
        return false;
    L8:
        C1244d r53 = (C1244d) r52;
        float r12 = r53.f12875a;
        if (Float.compare(this.f12875a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f12876b, r53.f12876b) == 0) goto L15;
        return false;
    L15:
        if (Float.compare(this.f12877c, r53.f12877c) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(this.f12878d, r53.f12878d) == 0) goto L20;
        return false;
    L20:
        return true;
    }

    public final boolean f(C1244d r42) {
        float r02 = r42.f12875a;
        if (this.f12877c > r02) goto L5;
    L14:
        return false;
    L5:
        if (r42.f12877c <= this.f12875a) goto L14;
        if (this.f12878d <= r42.f12876b) goto L14;
        if (r42.f12878d <= this.f12876b) goto L14;
        return true;
    }

    public final C1244d g(float r52, float r6) {
        return new C1244d(this.f12875a + r52, this.f12876b + r6, this.f12877c + r52, this.f12878d + r6);
    }

    public final C1244d h(long r6) {
        float r12 = this.f12875a;
        float r22 = C1243c.d(r6) + r12;
        float r13 = this.f12876b;
        float r32 = C1243c.e(r6) + r13;
        float r14 = this.f12877c;
        float r42 = C1243c.d(r6) + r14;
        float r15 = this.f12878d;
        return new C1244d(r22, r32, r42, C1243c.e(r6) + r15);
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f12875a) * 31;
        int r03 = f5.f.o(this.f12876b, r02, 31);
        int r04 = f5.f.o(this.f12877c, r03, 31);
        return Float.floatToIntBits(this.f12878d) + r04;
    }

    public final String toString() {
        return "Rect.fromLTRB(" + D5.b.R(this.f12875a) + ", " + D5.b.R(this.f12876b) + ", " + D5.b.R(this.f12877c) + ", " + D5.b.R(this.f12878d) + ')';
    }
}
