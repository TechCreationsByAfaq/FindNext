package e0;

/* renamed from: e0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0998i implements InterfaceC0993d {

    /* renamed from: a, reason: collision with root package name */
    public final float f11160a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11161b;

    public C0998i(float r12, float r22) {
        this.f11160a = r12;
        this.f11161b = r22;
    }

    @Override // e0.InterfaceC0993d
    public final long a(long r52, long r7, Y0.k r9) {
        float r02 = (((int) (r7 >> 32)) - ((int) (r52 >> 32))) / 2.0f;
        float r53 = (((int) (r7 & 4294967295L)) - ((int) (r52 & 4294967295L))) / 2.0f;
        Y0.k r6 = Y0.k.f7360a;
        float r72 = this.f11160a;
        if (r9 == r6) goto L6;
        r72 = r72 * (-1);
    L6:
        float r62 = 1;
        return D5.b.a(Math.round((r72 + r62) * r02), Math.round((r62 + this.f11161b) * r53));
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0998i) == true) goto L8;
        return false;
    L8:
        C0998i r53 = (C0998i) r52;
        float r12 = r53.f11160a;
        if (Float.compare(this.f11160a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f11161b, r53.f11161b) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f11160a) * 31;
        return Float.floatToIntBits(this.f11161b) + r02;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("BiasAlignment(horizontalBias=");
        r02.append(this.f11160a);
        r02.append(", verticalBias=");
        return f5.f.t(r02, this.f11161b, ')');
    }
}
