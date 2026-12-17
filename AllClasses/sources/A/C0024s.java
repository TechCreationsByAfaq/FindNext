package A;

/* renamed from: A.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0024s {

    /* renamed from: a, reason: collision with root package name */
    public final B0.a0 f199a;

    /* renamed from: b, reason: collision with root package name */
    public final long f200b;

    public C0024s(B0.a0 r12, long r22) {
        this.f199a = r12;
        this.f200b = r22;
    }

    public final float a() {
        long r02 = this.f200b;
        if (Y0.a.c(r02) == false) goto L5;
        int r03 = Y0.a.g(r02);
        return this.f199a.c0(r03);
    L5:
        return Float.POSITIVE_INFINITY;
    }

    public final float b() {
        long r02 = this.f200b;
        if (Y0.a.d(r02) == false) goto L5;
        int r03 = Y0.a.h(r02);
        return this.f199a.c0(r03);
    L5:
        return Float.POSITIVE_INFINITY;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0024s) == true) goto L8;
        return false;
    L8:
        C0024s r82 = (C0024s) r8;
        B0.a0 r12 = r82.f199a;
        if (kotlin.jvm.internal.l.c(this.f199a, r12) == true) goto L12;
        return false;
    L12:
        if (Y0.a.b(this.f200b, r82.f200b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f199a.hashCode() * 31;
        long r22 = this.f200b;
        return ((int) (r22 ^ (r22 >>> 32))) + r02;
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f199a + ", constraints=" + Y0.a.k(this.f200b) + ')';
    }
}
