package e0;

/* renamed from: e0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0995f implements InterfaceC0993d {

    /* renamed from: a, reason: collision with root package name */
    public final float f11157a;

    public C0995f(float r12) {
        this.f11157a = r12;
    }

    @Override // e0.InterfaceC0993d
    public final long a(long r42, long r6, Y0.k r8) {
        long r43 = I2.b.g(((int) (r6 >> 32)) - ((int) (r42 >> 32)), ((int) (r6 & 4294967295L)) - ((int) (r42 & 4294967295L)));
        float r52 = 1;
        return D5.b.a(Math.round((this.f11157a + r52) * (((int) (r43 >> 32)) / 2.0f)), Math.round((r52 - 1.0f) * (((int) (r43 & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0995f) == true) goto L8;
        return false;
    L8:
        float r43 = ((C0995f) r42).f11157a;
        if (Float.compare(this.f11157a, r43) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(-1.0f, -1.0f) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f11157a) * 31;
        return Float.floatToIntBits(-1.0f) + r02;
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f11157a + ", verticalBias=-1.0)";
    }
}
