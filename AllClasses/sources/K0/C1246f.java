package k0;

/* renamed from: k0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1246f {

    /* renamed from: a, reason: collision with root package name */
    public final long f12886a;

    public /* synthetic */ C1246f(long r12) {
        this.f12886a = r12;
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final float b(long r22) {
        if (r22 == 9205357640488583168L) goto L7;
        return Float.intBitsToFloat((int) (r22 & 4294967295L));
    L7:
        throw new IllegalStateException("Size is unspecified");
    }

    public static final float c(long r42) {
        if (r42 == 9205357640488583168L) goto L7;
        return Math.min(Float.intBitsToFloat((int) ((r42 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (r42 & 2147483647L)));
    L7:
        throw new IllegalStateException("Size is unspecified");
    }

    public static final float d(long r22) {
        if (r22 == 9205357640488583168L) goto L7;
        return Float.intBitsToFloat((int) (r22 >> 32));
    L7:
        throw new IllegalStateException("Size is unspecified");
    }

    public static final boolean e(long r42) {
        if (r42 == 9205357640488583168L) goto L10;
        long r43 = r42 & (~((((-9223372034707292160L) & r42) >>> 31) * (-1)));
        if (((r43 & 4294967295L) & (r43 >>> 32)) != 0) goto L7;
        return true;
    L7:
        return false;
    L10:
        throw new IllegalStateException("Size is unspecified");
    }

    public static String f(long r22) {
        if (r22 != 9205357640488583168L) goto L7;
        return "Size.Unspecified";
    L7:
        return "Size(" + D5.b.R(d(r22)) + ", " + D5.b.R(b(r22)) + ')';
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1246f) == false) goto L10;
        long r22 = ((C1246f) r7).f12886a;
        if (this.f12886a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f12886a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return f(this.f12886a);
    }
}
