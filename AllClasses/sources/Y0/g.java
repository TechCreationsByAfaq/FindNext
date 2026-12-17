package Y0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f7352a;

    public /* synthetic */ g(long r12) {
        this.f7352a = r12;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof g) == false) goto L10;
        long r22 = ((g) r7).f7352a;
        if (this.f7352a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f7352a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        long r02 = this.f7352a;
        if (r02 != 9205357640488583168L) goto L7;
        return "DpSize.Unspecified";
    L7:
        return e.b(Float.intBitsToFloat((int) (r02 >> 32))) + " x " + e.b(Float.intBitsToFloat((int) (r02 & 4294967295L)));
    }
}
