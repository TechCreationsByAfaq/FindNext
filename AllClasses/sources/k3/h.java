package k3;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final r f12939a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12940b;

    public h(r r12, boolean r22) {
        this.f12939a = r12;
        this.f12940b = r22;
    }

    public final boolean equals(Object r42) {
        if ((r42 instanceof h) == false) goto L10;
        h r43 = (h) r42;
        if (r43.f12939a.equals(this.f12939a) == true) goto L7;
        return false;
    L7:
        if (r43.f12940b != this.f12940b) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return ((this.f12939a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f12940b).hashCode();
    }
}
