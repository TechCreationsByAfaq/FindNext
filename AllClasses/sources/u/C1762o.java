package u;

/* renamed from: u.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1762o extends r {

    /* renamed from: a, reason: collision with root package name */
    public float f15806a;

    /* renamed from: b, reason: collision with root package name */
    public float f15807b;

    public C1762o(float r12, float r22) {
        this.f15806a = r12;
        this.f15807b = r22;
    }

    @Override // u.r
    public final float a(int r22) {
        if (r22 == 0) goto L8;
        if (r22 == 1) goto L10;
        return 0.0f;
    L10:
        return this.f15807b;
    L8:
        return this.f15806a;
    }

    @Override // u.r
    public final int b() {
        return 2;
    }

    @Override // u.r
    public final r c() {
        return new C1762o(0.0f, 0.0f);
    }

    @Override // u.r
    public final void d() {
        this.f15806a = 0.0f;
        this.f15807b = 0.0f;
    }

    @Override // u.r
    public final void e(int r22, float r32) {
        if (r22 != 0) goto L4;
        this.f15806a = r32;
        return;
    L4:
        if (r22 != 1) goto L10;
        this.f15807b = r32;
        return;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C1762o) == false) goto L9;
        C1762o r33 = (C1762o) r32;
        if (r33.f15806a != this.f15806a) goto L9;
        if (r33.f15807b != this.f15807b) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15806a) * 31;
        return Float.floatToIntBits(this.f15807b) + r02;
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f15806a + ", v2 = " + this.f15807b;
    }
}
