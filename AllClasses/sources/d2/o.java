package d2;

/* loaded from: classes.dex */
public final class o extends w {

    /* renamed from: a, reason: collision with root package name */
    public final v f11105a;

    /* renamed from: b, reason: collision with root package name */
    public final u f11106b;

    public o(v r12, u r22) {
        this.f11105a = r12;
        this.f11106b = r22;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof w) == false) goto L24;
        w r53 = (w) r52;
        v r12 = this.f11105a;
        if (r12 != null) goto L13;
        if (((o) r53).f11105a != null) goto L23;
    L14:
        u r13 = this.f11106b;
        if (r13 != null) goto L20;
        if (((o) r53).f11106b != null) goto L23;
        return true;
    L20:
        if (r13.equals(((o) r53).f11106b) == false) goto L23;
        return true;
    L23:
        return false;
    L13:
        if (r12.equals(((o) r53).f11105a) == false) goto L23;
    L24:
        return false;
    }

    public final int hashCode() {
        int r02 = 0;
        v r12 = this.f11105a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = (r13 ^ 1000003) * 1000003;
        u r22 = this.f11106b;
        if (r22 == null) goto L11;
        r02 = r22.hashCode();
    L11:
        return r02 ^ r14;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f11105a + ", mobileSubtype=" + this.f11106b + "}";
    }
}
