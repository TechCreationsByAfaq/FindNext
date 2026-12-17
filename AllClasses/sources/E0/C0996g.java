package e0;

/* renamed from: e0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0996g implements InterfaceC0992c {

    /* renamed from: a, reason: collision with root package name */
    public final float f11158a;

    public C0996g(float r12) {
        this.f11158a = r12;
    }

    @Override // e0.InterfaceC0992c
    public final int a(int r22, int r32, Y0.k r42) {
        float r23 = (r32 - r22) / 2.0f;
        Y0.k r33 = Y0.k.f7360a;
        float r02 = this.f11158a;
        if (r42 == r33) goto L7;
        r02 = r02 * (-1);
    L7:
        return Math.round((1 + r02) * r23);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0996g) == true) goto L9;
        return false;
    L9:
        if (Float.compare(this.f11158a, ((C0996g) r42).f11158a) == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f11158a);
    }

    public final String toString() {
        return f5.f.t(new StringBuilder("Horizontal(bias="), this.f11158a, ')');
    }
}
