package k3;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Class f12956a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f12957b;

    public r(Class r12, Class r22) {
        this.f12956a = r12;
        this.f12957b = r22;
    }

    public static r a(Class r22) {
        return new r(q.class, r22);
    }

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L8;
    L15:
        return false;
    L8:
        if (r.class != r42.getClass()) goto L15;
        r r43 = (r) r42;
        if (this.f12957b.equals(r43.f12957b) == true) goto L14;
        return false;
    L14:
        return this.f12956a.equals(r43.f12956a);
    }

    public final int hashCode() {
        int r02 = this.f12957b.hashCode() * 31;
        return this.f12956a.hashCode() + r02;
    }

    public final String toString() {
        Class r12 = this.f12957b;
        Class r22 = this.f12956a;
        if (r22 != q.class) goto L7;
        return r12.getName();
    L7:
        return "@" + r22.getName() + " " + r12.getName();
    }
}
