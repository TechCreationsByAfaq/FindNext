package O;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final float f4396a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4397b;

    /* renamed from: c, reason: collision with root package name */
    public final float f4398c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4399d;

    public h(float r12, float r22, float r32, float r42) {
        this.f4396a = r12;
        this.f4397b = r22;
        this.f4398c = r32;
        this.f4399d = r42;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof h) == true) goto L8;
        return false;
    L8:
        h r53 = (h) r52;
        float r12 = r53.f4396a;
        if (this.f4396a == r12) goto L11;
    L17:
        return false;
    L11:
        if (this.f4397b != r53.f4397b) goto L17;
        if (this.f4398c != r53.f4398c) goto L17;
        if (this.f4399d != r53.f4399d) goto L17;
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f4396a) * 31;
        int r03 = f5.f.o(this.f4397b, r02, 31);
        int r04 = f5.f.o(this.f4398c, r03, 31);
        return Float.floatToIntBits(this.f4399d) + r04;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("RippleAlpha(draggedAlpha=");
        r02.append(this.f4396a);
        r02.append(", focusedAlpha=");
        r02.append(this.f4397b);
        r02.append(", hoveredAlpha=");
        r02.append(this.f4398c);
        r02.append(", pressedAlpha=");
        return f5.f.t(r02, this.f4399d, ')');
    }
}
