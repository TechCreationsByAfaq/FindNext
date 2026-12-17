package X0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f7256a;

    public /* synthetic */ a(float r12) {
        this.f7256a = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof a) == false) goto L10;
        float r33 = ((a) r32).f7256a;
        if (Float.compare(this.f7256a, r33) != 0) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f7256a);
    }

    public final String toString() {
        return "BaselineShift(multiplier=" + this.f7256a + ')';
    }
}
