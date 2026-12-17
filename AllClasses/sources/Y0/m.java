package Y0;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static final n[] f7364b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final long f7365c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f7366a;

    static {
        f7364b = new n[]{new n(0), new n(4294967296L), new n(8589934592L)};
        f7365c = K2.h.K(Float.NaN, 0);
    }

    public /* synthetic */ m(long r12) {
        this.f7366a = r12;
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final long b(long r32) {
        return f7364b[(int) ((r32 & 1095216660480L) >>> 32)].f7367a;
    }

    public static final float c(long r22) {
        return Float.intBitsToFloat((int) (r22 & 4294967295L));
    }

    public static int d(long r22) {
        return (int) (r22 ^ (r22 >>> 32));
    }

    public static String e(long r42) {
        long r02 = b(r42);
        if (n.a(r02, 0) == false) goto L6;
        return "Unspecified";
    L6:
        if (n.a(r02, 4294967296L) == false) goto L9;
        return c(r42) + ".sp";
    L9:
        if (n.a(r02, 8589934592L) == true) goto L15;
        return "Invalid";
    L15:
        return c(r42) + ".em";
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof m) == false) goto L10;
        long r22 = ((m) r7).f7366a;
        if (this.f7366a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return d(this.f7366a);
    }

    public final String toString() {
        return e(this.f7366a);
    }
}
