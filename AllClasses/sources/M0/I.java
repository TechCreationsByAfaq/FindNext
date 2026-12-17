package M0;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: b, reason: collision with root package name */
    public static final long f3712b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3713c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f3714a;

    static {
        f3712b = I2.b.p(0, 0);
    }

    public /* synthetic */ I(long r12) {
        this.f3714a = r12;
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final boolean b(long r32) {
        if (((int) (r32 >> 32)) != ((int) (r32 & 4294967295L))) goto L5;
        return true;
    L5:
        return false;
    }

    public static final int c(long r12) {
        return d(r12) - e(r12);
    }

    public static final int d(long r32) {
        int r02 = (int) (r32 >> 32);
        int r33 = (int) (r32 & 4294967295L);
        if (r02 <= r33) goto L6;
        return r02;
    L6:
        return r33;
    }

    public static final int e(long r32) {
        int r02 = (int) (r32 >> 32);
        int r33 = (int) (r32 & 4294967295L);
        if (r02 > r33) goto L5;
        return r02;
    L5:
        return r33;
    }

    public static final boolean f(long r32) {
        if (((int) (r32 >> 32)) <= ((int) (r32 & 4294967295L))) goto L5;
        return true;
    L5:
        return false;
    }

    public static String g(long r32) {
        StringBuilder r02 = new StringBuilder("TextRange(");
        r02.append((int) (r32 >> 32));
        r02.append(", ");
        return S0.r.t(r02, (int) (r32 & 4294967295L), ')');
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof I) == false) goto L10;
        long r22 = ((I) r7).f3714a;
        if (this.f3714a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f3714a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return g(this.f3714a);
    }
}
