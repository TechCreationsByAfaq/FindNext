package Y0;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final long f7368a;

    public /* synthetic */ o(long r12) {
        this.f7368a = r12;
    }

    public static long a(long r42, float r6, float r7, int r8) {
        if ((r8 & 1) == 0) goto L6;
        r6 = Float.intBitsToFloat((int) (r42 >> 32));
    L6:
        if ((r8 & 2) == 0) goto L9;
        r7 = Float.intBitsToFloat((int) (r42 & 4294967295L));
    L9:
        return (Float.floatToRawIntBits(r6) << 32) | (Float.floatToRawIntBits(r7) & 4294967295L);
    }

    public static final float b(long r12) {
        return Float.intBitsToFloat((int) (r12 >> 32));
    }

    public static final float c(long r22) {
        return Float.intBitsToFloat((int) (r22 & 4294967295L));
    }

    public static final long d(long r6, long r8) {
        float r12 = Float.intBitsToFloat((int) (r6 >> 32)) - Float.intBitsToFloat((int) (r8 >> 32));
        float r62 = Float.intBitsToFloat((int) (r6 & 4294967295L)) - Float.intBitsToFloat((int) (r8 & 4294967295L));
        return (Float.floatToRawIntBits(r12) << 32) | (Float.floatToRawIntBits(r62) & 4294967295L);
    }

    public static final long e(long r52, long r7) {
        float r22 = Float.intBitsToFloat((int) (r7 >> 32)) + Float.intBitsToFloat((int) (r52 >> 32));
        float r6 = Float.intBitsToFloat((int) (r7 & 4294967295L)) + Float.intBitsToFloat((int) (r52 & 4294967295L));
        return (Float.floatToRawIntBits(r6) & 4294967295L) | (Float.floatToRawIntBits(r22) << 32);
    }

    public static String f(long r22) {
        return "(" + b(r22) + ", " + c(r22) + ") px/sec";
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof o) == false) goto L10;
        long r22 = ((o) r7).f7368a;
        if (this.f7368a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f7368a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return f(this.f7368a);
    }
}
