package u;

/* renamed from: u.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1763p extends r {

    /* renamed from: a, reason: collision with root package name */
    public float f15808a;

    /* renamed from: b, reason: collision with root package name */
    public float f15809b;

    /* renamed from: c, reason: collision with root package name */
    public float f15810c;

    public C1763p(float r12, float r22, float r32) {
        this.f15808a = r12;
        this.f15809b = r22;
        this.f15810c = r32;
    }

    @Override // u.r
    public final float a(int r22) {
        if (r22 == 0) goto L11;
        if (r22 == 1) goto L14;
        if (r22 == 2) goto L13;
        return 0.0f;
    L13:
        return this.f15810c;
    L14:
        return this.f15809b;
    L11:
        return this.f15808a;
    }

    @Override // u.r
    public final int b() {
        return 3;
    }

    @Override // u.r
    public final r c() {
        return new C1763p(0.0f, 0.0f, 0.0f);
    }

    @Override // u.r
    public final void d() {
        this.f15808a = 0.0f;
        this.f15809b = 0.0f;
        this.f15810c = 0.0f;
    }

    @Override // u.r
    public final void e(int r22, float r32) {
        if (r22 != 0) goto L4;
        this.f15808a = r32;
        return;
    L4:
        if (r22 != 1) goto L6;
        this.f15809b = r32;
        return;
    L6:
        if (r22 != 2) goto L14;
        this.f15810c = r32;
        return;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof C1763p) == false) goto L11;
        C1763p r33 = (C1763p) r32;
        if (r33.f15808a != this.f15808a) goto L11;
        if (r33.f15809b != this.f15809b) goto L11;
        if (r33.f15810c != this.f15810c) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f15808a) * 31;
        int r03 = f5.f.o(this.f15809b, r02, 31);
        return Float.floatToIntBits(this.f15810c) + r03;
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f15808a + ", v2 = " + this.f15809b + ", v3 = " + this.f15810c;
    }
}
