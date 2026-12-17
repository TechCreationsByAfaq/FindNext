package Y0;

import S0.r;

/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final float f7345a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7346b;

    public c(float r12, float r22) {
        this.f7345a = r12;
        this.f7346b = r22;
    }

    @Override // Y0.b
    public final /* synthetic */ int G(float r12) {
        return r.c(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ long O(long r12) {
        return r.h(r12, this);
    }

    @Override // Y0.b
    public final /* synthetic */ float Q(long r12) {
        return r.g(r12, this);
    }

    @Override // Y0.b
    public final long W(float r32) {
        return r.i(f0(r32), this);
    }

    @Override // Y0.b
    public final float b() {
        return this.f7345a;
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return r22 / b();
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof c) == true) goto L8;
        return false;
    L8:
        c r53 = (c) r52;
        float r12 = r53.f7345a;
        if (Float.compare(this.f7345a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f7346b, r53.f7346b) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / b();
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f7345a) * 31;
        return Float.floatToIntBits(this.f7346b) + r02;
    }

    @Override // Y0.b
    public final float n() {
        return this.f7346b;
    }

    @Override // Y0.b
    public final /* synthetic */ long s(long r12) {
        return r.f(r12, this);
    }

    @Override // Y0.b
    public final float t(float r22) {
        return b() * r22;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("DensityImpl(density=");
        r02.append(this.f7345a);
        r02.append(", fontScale=");
        return f5.f.t(r02, this.f7346b, ')');
    }

    @Override // Y0.b
    public final /* synthetic */ float z(long r12) {
        return r.e(r12, this);
    }
}
