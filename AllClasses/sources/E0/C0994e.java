package e0;

/* renamed from: e0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0994e implements InterfaceC0992c {

    /* renamed from: a, reason: collision with root package name */
    public final float f11156a;

    public C0994e(float r12) {
        this.f11156a = r12;
    }

    @Override // e0.InterfaceC0992c
    public final int a(int r12, int r22, Y0.k r32) {
        return Math.round((1 + this.f11156a) * ((r22 - r12) / 2.0f));
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if ((r42 instanceof C0994e) == true) goto L9;
        return false;
    L9:
        if (Float.compare(this.f11156a, ((C0994e) r42).f11156a) == 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f11156a);
    }

    public final String toString() {
        return f5.f.t(new StringBuilder("Horizontal(bias="), this.f11156a, ')');
    }
}
