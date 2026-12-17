package c5;

/* renamed from: c5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0824l {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0823k f10006a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f10007b;

    public C0824l(EnumC0823k r12, j0 r22) {
        this.f10006a = r12;
        v0.c.t(r22, "status is null");
        this.f10007b = r22;
    }

    public static C0824l a(EnumC0823k r22) {
        if (r22 == EnumC0823k.f10000c) goto L5;
        boolean r02 = true;
    L6:
        v0.c.p("state is TRANSIENT_ERROR. Use forError() instead", r02);
        return new C0824l(r22, j0.f9985e);
    L5:
        r02 = false;
        goto L6
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof C0824l) == true) goto L5;
        return false;
    L5:
        C0824l r43 = (C0824l) r42;
        EnumC0823k r02 = r43.f10006a;
        if (this.f10006a.equals(r02) == true) goto L8;
        return false;
    L8:
        if (this.f10007b.equals(r43.f10007b) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return this.f10006a.hashCode() ^ this.f10007b.hashCode();
    }

    public final String toString() {
        j0 r02 = this.f10007b;
        boolean r12 = r02.e();
        EnumC0823k r22 = this.f10006a;
        if (r12 == false) goto L7;
        return r22.toString();
    L7:
        return r22 + "(" + r02 + ")";
    }
}
