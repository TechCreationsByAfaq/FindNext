package Y0;

import S0.r;

/* loaded from: classes.dex */
public final class d implements b {

    /* renamed from: a, reason: collision with root package name */
    public final float f7347a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7348b;

    /* renamed from: c, reason: collision with root package name */
    public final Z0.a f7349c;

    public d(float r12, float r22, Z0.a r32) {
        this.f7347a = r12;
        this.f7348b = r22;
        this.f7349c = r32;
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
        float r33 = f0(r32);
        return K2.h.K(this.f7349c.a(r33), 4294967296L);
    }

    @Override // Y0.b
    public final float b() {
        return this.f7347a;
    }

    @Override // Y0.b
    public final float c0(int r22) {
        return r22 / b();
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof d) == true) goto L8;
        return false;
    L8:
        d r53 = (d) r52;
        float r12 = r53.f7347a;
        if (Float.compare(this.f7347a, r12) == 0) goto L12;
        return false;
    L12:
        if (Float.compare(this.f7348b, r53.f7348b) == 0) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f7349c, r53.f7349c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @Override // Y0.b
    public final float f0(float r22) {
        return r22 / b();
    }

    public final int hashCode() {
        int r02 = Float.floatToIntBits(this.f7347a) * 31;
        int r03 = f5.f.o(this.f7348b, r02, 31);
        return this.f7349c.hashCode() + r03;
    }

    @Override // Y0.b
    public final float n() {
        return this.f7348b;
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
        return "DensityWithConverter(density=" + this.f7347a + ", fontScale=" + this.f7348b + ", converter=" + this.f7349c + ')';
    }

    @Override // Y0.b
    public final float z(long r52) {
        if (n.a(m.b(r52), 4294967296L) == false) goto L7;
        return this.f7349c.b(m.c(r52));
    L7:
        throw new IllegalStateException("Only Sp can convert to Px");
    }
}
