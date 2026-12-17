package A;

/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a, reason: collision with root package name */
    public final r0 f91a;

    /* renamed from: b, reason: collision with root package name */
    public final Y0.b f92b;

    public Z(r0 r12, Y0.b r22) {
        this.f91a = r12;
        this.f92b = r22;
    }

    public final float a() {
        r0 r02 = this.f91a;
        Y0.b r12 = this.f92b;
        return r12.c0(r02.a(r12));
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof Z) == true) goto L8;
        return false;
    L8:
        Z r53 = (Z) r52;
        r0 r12 = r53.f91a;
        if (kotlin.jvm.internal.l.c(this.f91a, r12) == false) goto L14;
        if (kotlin.jvm.internal.l.c(this.f92b, r53.f92b) == false) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r02 = this.f91a.hashCode() * 31;
        return this.f92b.hashCode() + r02;
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f91a + ", density=" + this.f92b + ')';
    }
}
