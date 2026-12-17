package H5;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final float f2829a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2830b;

    public d(float r12, float r22) {
        this.f2829a = r12;
        this.f2830b = r22;
    }

    public static boolean b(Float r02, Float r12) {
        if (r02.floatValue() > r12.floatValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean a() {
        if (this.f2829a <= this.f2830b) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof d) == true) goto L5;
    L13:
        return false;
    L5:
        if (a() == true) goto L7;
    L8:
        d r33 = (d) r32;
        float r02 = r33.f2829a;
        if (this.f2829a != r02) goto L13;
        if (this.f2830b != r33.f2830b) goto L13;
    L12:
        return true;
    L7:
        if (((d) r32).a() == true) goto L12;
        goto L8
    }

    public final int hashCode() {
        if (a() == false) goto L6;
        return -1;
    L6:
        return (Float.floatToIntBits(this.f2829a) * 31) + Float.floatToIntBits(this.f2830b);
    }

    public final String toString() {
        return this.f2829a + ".." + this.f2830b;
    }
}
