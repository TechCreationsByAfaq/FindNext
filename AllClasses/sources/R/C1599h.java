package r;

/* renamed from: r.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1599h {

    /* renamed from: a, reason: collision with root package name */
    public final long f15029a;

    public /* synthetic */ C1599h(long r12) {
        this.f15029a = r12;
    }

    public static long a(int r42, int r52) {
        return (r52 & 4294967295L) | (r42 << 32);
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1599h) == false) goto L10;
        long r22 = ((C1599h) r7).f15029a;
        if (this.f15029a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f15029a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("(");
        long r22 = this.f15029a;
        r02.append((int) (r22 >> 32));
        r02.append(", ");
        return S0.r.t(r02, (int) (r22 & 4294967295L), ')');
    }
}
