package Y0;

/* loaded from: classes.dex */
public final class e implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final float f7350a;

    public /* synthetic */ e(float r12) {
        this.f7350a = r12;
    }

    public static final boolean a(float r02, float r12) {
        if (Float.compare(r02, r12) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static String b(float r12) {
        if (Float.isNaN(r12) == false) goto L6;
        return "Dp.Unspecified";
    L6:
        return r12 + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object r22) {
        float r23 = ((e) r22).f7350a;
        return Float.compare(this.f7350a, r23);
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof e) == false) goto L10;
        float r33 = ((e) r32).f7350a;
        if (Float.compare(this.f7350a, r33) != 0) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f7350a);
    }

    public final String toString() {
        return b(this.f7350a);
    }
}
