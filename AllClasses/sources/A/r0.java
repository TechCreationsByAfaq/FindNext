package A;

/* loaded from: classes.dex */
public final class r0 implements v0 {

    /* renamed from: a, reason: collision with root package name */
    public final v0 f197a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f198b;

    public r0(v0 r12, v0 r22) {
        this.f197a = r12;
        this.f198b = r22;
    }

    @Override // A.v0
    public final int a(Y0.b r32) {
        return Math.max(this.f197a.a(r32), this.f198b.a(r32));
    }

    @Override // A.v0
    public final int b(Y0.b r32, Y0.k r42) {
        return Math.max(this.f197a.b(r32, r42), this.f198b.b(r32, r42));
    }

    @Override // A.v0
    public final int c(Y0.b r32, Y0.k r42) {
        return Math.max(this.f197a.c(r32, r42), this.f198b.c(r32, r42));
    }

    @Override // A.v0
    public final int d(Y0.b r32) {
        return Math.max(this.f197a.d(r32), this.f198b.d(r32));
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof r0) == true) goto L8;
        return false;
    L8:
        r0 r53 = (r0) r52;
        if (kotlin.jvm.internal.l.c(r53.f197a, this.f197a) == false) goto L14;
        if (kotlin.jvm.internal.l.c(r53.f198b, this.f198b) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f197a.hashCode();
        return (this.f198b.hashCode() * 31) + r02;
    }

    public final String toString() {
        return "(" + this.f197a + " ∪ " + this.f198b + ')';
    }
}
