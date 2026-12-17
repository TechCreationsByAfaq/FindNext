package z3;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f17137a;

    /* renamed from: b, reason: collision with root package name */
    public final h f17138b;

    public d(int r12, h r22) {
        this.f17137a = r12;
        this.f17138b = r22;
    }

    public final boolean equals(Object r52) {
        if (r52 != this) goto L6;
        return true;
    L6:
        if ((r52 instanceof d) == false) goto L14;
        d r53 = (d) r52;
        int r12 = r53.f17137a;
        if (this.f17137a != r12) goto L13;
        if (this.f17138b.equals(r53.f17138b) == false) goto L13;
        return true;
    L13:
        return false;
    L14:
        return false;
    }

    public final int hashCode() {
        return ((this.f17137a ^ 1000003) * 1000003) ^ this.f17138b.hashCode();
    }

    public final String toString() {
        return "Overlay{largestBatchId=" + this.f17137a + ", mutation=" + this.f17138b + "}";
    }
}
