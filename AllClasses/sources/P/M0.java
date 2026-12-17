package P;

/* loaded from: classes.dex */
public final class M0 {

    /* renamed from: a, reason: collision with root package name */
    public final F.d f4923a;

    /* renamed from: b, reason: collision with root package name */
    public final F.d f4924b;

    /* renamed from: c, reason: collision with root package name */
    public final F.d f4925c;

    /* renamed from: d, reason: collision with root package name */
    public final F.d f4926d;

    /* renamed from: e, reason: collision with root package name */
    public final F.d f4927e;

    public M0() {
        F.d r02 = L0.f4917a;
        F.d r12 = L0.f4918b;
        F.d r22 = L0.f4919c;
        F.d r32 = L0.f4920d;
        F.d r42 = L0.f4921e;
        this.f4923a = r02;
        this.f4924b = r12;
        this.f4925c = r22;
        this.f4926d = r32;
        this.f4927e = r42;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof M0) == true) goto L8;
        return false;
    L8:
        M0 r53 = (M0) r52;
        F.d r12 = r53.f4923a;
        if (kotlin.jvm.internal.l.c(this.f4923a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f4924b, r53.f4924b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f4925c, r53.f4925c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f4926d, r53.f4926d) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f4927e, r53.f4927e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f4923a.hashCode() * 31;
        int r12 = (this.f4924b.hashCode() + r02) * 31;
        int r03 = (this.f4925c.hashCode() + r12) * 31;
        int r13 = (this.f4926d.hashCode() + r03) * 31;
        return this.f4927e.hashCode() + r13;
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f4923a + ", small=" + this.f4924b + ", medium=" + this.f4925c + ", large=" + this.f4926d + ", extraLarge=" + this.f4927e + ')';
    }
}
