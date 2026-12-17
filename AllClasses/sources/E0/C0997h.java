package e0;

/* renamed from: e0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0997h {

    /* renamed from: a, reason: collision with root package name */
    public final float f11159a;

    public C0997h(float r12) {
        this.f11159a = r12;
    }

    public final int a(int r22, int r32) {
        return Math.round((1 + this.f11159a) * ((r32 - r22) / 2.0f));
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0997h) == true) goto L9;
        return false;
    L9:
        if (Float.compare(this.f11159a, ((C0997h) r42).f11159a) == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f11159a);
    }

    public final String toString() {
        return f5.f.t(new StringBuilder("Vertical(bias="), this.f11159a, ')');
    }
}
