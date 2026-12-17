package u;

/* renamed from: u.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1761n extends r {

    /* renamed from: a, reason: collision with root package name */
    public float f15797a;

    public C1761n(float r12) {
        this.f15797a = r12;
    }

    @Override // u.r
    public final float a(int r12) {
        if (r12 == 0) goto L4;
        return 0.0f;
    L4:
        return this.f15797a;
    }

    @Override // u.r
    public final int b() {
        return 1;
    }

    @Override // u.r
    public final r c() {
        return new C1761n(0.0f);
    }

    @Override // u.r
    public final void d() {
        this.f15797a = 0.0f;
    }

    @Override // u.r
    public final void e(int r12, float r22) {
        if (r12 != 0) goto L5;
        this.f15797a = r22;
        return;
    }

    public final boolean equals(Object r22) {
        if ((r22 instanceof C1761n) == true) goto L5;
    L7:
        return false;
    L5:
        if (((C1761n) r22).f15797a != this.f15797a) goto L7;
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f15797a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f15797a;
    }
}
