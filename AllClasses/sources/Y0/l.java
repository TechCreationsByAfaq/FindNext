package Y0;

/* loaded from: classes.dex */
public final class l implements Z0.a {

    /* renamed from: a, reason: collision with root package name */
    public final float f7363a;

    public l(float r12) {
        this.f7363a = r12;
    }

    @Override // Z0.a
    public final float a(float r22) {
        return r22 / this.f7363a;
    }

    @Override // Z0.a
    public final float b(float r22) {
        return r22 * this.f7363a;
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof l) == true) goto L9;
        return false;
    L9:
        if (Float.compare(this.f7363a, ((l) r42).f7363a) == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f7363a);
    }

    public final String toString() {
        return f5.f.t(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f7363a, ')');
    }
}
