package D0;

/* loaded from: classes.dex */
public final class n0 implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final B0.G f1297a;

    /* renamed from: b, reason: collision with root package name */
    public final Q f1298b;

    public n0(B0.G r12, Q r22) {
        this.f1297a = r12;
        this.f1298b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof n0) == true) goto L8;
        return false;
    L8:
        n0 r53 = (n0) r52;
        B0.G r12 = r53.f1297a;
        if (kotlin.jvm.internal.l.c(this.f1297a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f1298b, r53.f1298b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f1297a.hashCode() * 31;
        return this.f1298b.hashCode() + r02;
    }

    public final String toString() {
        return "PlaceableResult(result=" + this.f1297a + ", placeable=" + this.f1298b + ')';
    }

    @Override // D0.k0
    public final boolean u() {
        return this.f1298b.j0().E();
    }
}
