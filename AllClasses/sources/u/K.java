package u;

/* loaded from: classes.dex */
public final class K {

    /* renamed from: a, reason: collision with root package name */
    public final Float f15628a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC1772z f15629b;

    public K(Float r12, InterfaceC1772z r22) {
        this.f15628a = r12;
        this.f15629b = r22;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof K) == true) goto L8;
        return false;
    L8:
        K r53 = (K) r52;
        if (r53.f15628a.equals(this.f15628a) == false) goto L14;
        if (kotlin.jvm.internal.l.c(r53.f15629b, this.f15629b) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f15628a.hashCode() * 961;
        return this.f15629b.hashCode() + r02;
    }
}
