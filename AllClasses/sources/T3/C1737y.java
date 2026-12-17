package t3;

/* renamed from: t3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1737y {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15585a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15586b;

    public C1737y(boolean r12, boolean r22) {
        this.f15585a = r12;
        this.f15586b = r22;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1737y) == true) goto L8;
        return false;
    L8:
        C1737y r53 = (C1737y) r52;
        boolean r12 = r53.f15585a;
        if (this.f15585a != r12) goto L14;
        if (this.f15586b != r53.f15586b) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        return ((this.f15585a ? 1 : 0) * 31) + (this.f15586b ? 1 : 0);
    }

    public final String toString() {
        return "SnapshotMetadata{hasPendingWrites=" + this.f15585a + ", isFromCache=" + this.f15586b + '}';
    }
}
