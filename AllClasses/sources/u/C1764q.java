package u;

/* renamed from: u.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1764q extends r {

    /* renamed from: a, reason: collision with root package name */
    public float f15811a;

    /* renamed from: b, reason: collision with root package name */
    public float f15812b;

    /* renamed from: c, reason: collision with root package name */
    public float f15813c;

    /* renamed from: d, reason: collision with root package name */
    public float f15814d;

    public C1764q(float r12, float r22, float r32, float r42) {
        this.f15811a = r12;
        this.f15812b = r22;
        this.f15813c = r32;
        this.f15814d = r42;
    }

    @Override // u.r
    public final float a(int r22) {
        if (r22 == 0) goto L14;
        if (r22 == 1) goto L18;
        if (r22 == 2) goto L17;
        if (r22 == 3) goto L16;
        return 0.0f;
    L16:
        return this.f15814d;
    L17:
        return this.f15813c;
    L18:
        return this.f15812b;
    L14:
        return this.f15811a;
    }

    @Override // u.r
    public final int b() {
        return 4;
    }

    @Override // u.r
    public final r c() {
        return new C1764q(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // u.r
    public final void d() {
        this.f15811a = 0.0f;
        this.f15812b = 0.0f;
        this.f15813c = 0.0f;
        this.f15814d = 0.0f;
    }

    @Override // u.r
    public final void e(int r22, float r32) {
        if (r22 != 0) goto L4;
        this.f15811a = r32;
        return;
    L4:
        if (r22 != 1) goto L6;
        this.f15812b = r32;
        return;
    L6:
        if (r22 != 2) goto L8;
        this.f15813c = r32;
        return;
    L8:
        if (r22 != 3) goto L18;
        this.f15814d = r32;
        return;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C1764q) == false) goto L13;
        C1764q r33 = (C1764q) r32;
        if (r33.f15811a != this.f15811a) goto L13;
        if (r33.f15812b != this.f15812b) goto L13;
        if (r33.f15813c != this.f15813c) goto L13;
        if (r33.f15814d != this.f15814d) goto L13;
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15811a) * 31;
        int r03 = f5.f.o(this.f15812b, r02, 31);
        int r04 = f5.f.o(this.f15813c, r03, 31);
        return Float.floatToIntBits(this.f15814d) + r04;
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f15811a + ", v2 = " + this.f15812b + ", v3 = " + this.f15813c + ", v4 = " + this.f15814d;
    }
}
