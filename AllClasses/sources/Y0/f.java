package Y0;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final long f7351a;

    public /* synthetic */ f(long r12) {
        this.f7351a = r12;
    }

    public static String a(long r32) {
        if (r32 != 9205357640488583168L) goto L7;
        return "DpOffset.Unspecified";
    L7:
        return "(" + e.b(Float.intBitsToFloat((int) (r32 >> 32))) + ", " + e.b(Float.intBitsToFloat((int) (r32 & 4294967295L))) + ')';
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof f) == false) goto L10;
        long r22 = ((f) r7).f7351a;
        if (this.f7351a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f7351a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return a(this.f7351a);
    }
}
