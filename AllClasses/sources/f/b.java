package F;

/* loaded from: classes.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final float f2230a;

    public b(float r12) {
        this.f2230a = r12;
    }

    @Override // F.a
    public final float a(long r12, Y0.b r32) {
        return r32.t(this.f2230a);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof b) == true) goto L9;
        return false;
    L9:
        if (Y0.e.a(this.f2230a, ((b) r42).f2230a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f2230a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f2230a + ".dp)";
    }
}
