package A;

/* loaded from: classes.dex */
public final class A implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final v0 f0a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f1b;

    public A(v0 r12, v0 r22) {
        this.f0a = r12;
        this.f1b = r22;
    }

    @Override // A.v0
    public final int a(Y0.b r32) {
        int r02 = this.f0a.a(r32) - this.f1b.a(r32);
        if (r02 >= 0) goto L6;
        return 0;
    L6:
        return r02;
    }

    @Override // A.v0
    public final int b(Y0.b r32, Y0.k r42) {
        int r02 = this.f0a.b(r32, r42) - this.f1b.b(r32, r42);
        if (r02 >= 0) goto L6;
        return 0;
    L6:
        return r02;
    }

    @Override // A.v0
    public final int c(Y0.b r32, Y0.k r42) {
        int r02 = this.f0a.c(r32, r42) - this.f1b.c(r32, r42);
        if (r02 >= 0) goto L6;
        return 0;
    L6:
        return r02;
    }

    @Override // A.v0
    public final int d(Y0.b r32) {
        int r02 = this.f0a.d(r32) - this.f1b.d(r32);
        if (r02 >= 0) goto L6;
        return 0;
    L6:
        return r02;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof A) == true) goto L8;
        return false;
    L8:
        A r53 = (A) r52;
        if (kotlin.jvm.internal.l.c(r53.f0a, this.f0a) == false) goto L14;
        if (kotlin.jvm.internal.l.c(r53.f1b, this.f1b) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f0a.hashCode() * 31;
        return this.f1b.hashCode() + r02;
    }

    public final String toString() {
        return "(" + this.f0a + " - " + this.f1b + ')';
    }
}
