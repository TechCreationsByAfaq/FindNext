package k0;

/* renamed from: k0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1243c {

    /* renamed from: a, reason: collision with root package name */
    public final long f12873a;

    public /* synthetic */ C1243c(long r12) {
        this.f12873a = r12;
    }

    public static long a(long r42, float r6, int r7) {
        if ((r7 & 1) == 0) goto L5;
        float r02 = Float.intBitsToFloat((int) (r42 >> 32));
    L7:
        if ((r7 & 2) == 0) goto L10;
        r6 = Float.intBitsToFloat((int) (r42 & 4294967295L));
    L10:
        return (Float.floatToRawIntBits(r02) << 32) | (Float.floatToRawIntBits(r6) & 4294967295L);
    L5:
        r02 = 0.0f;
        goto L7
    }

    public static final boolean b(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final float c(long r32) {
        float r02 = Float.intBitsToFloat((int) (r32 >> 32));
        float r33 = Float.intBitsToFloat((int) (r32 & 4294967295L));
        float r34 = r33 * r33;
        return (float) Math.sqrt(r34 + (r02 * r02));
    }

    public static final float d(long r12) {
        return Float.intBitsToFloat((int) (r12 >> 32));
    }

    public static final float e(long r22) {
        return Float.intBitsToFloat((int) (r22 & 4294967295L));
    }

    public static int f(long r22) {
        return (int) (r22 ^ (r22 >>> 32));
    }

    public static final boolean g(long r22) {
        long r23 = r22 & 9223372034707292159L;
        long r02 = r23 - 9187343246269874177L;
        if ((((~r23) & r02) & (-9223372034707292160L)) != (-9223372034707292160L)) goto L5;
        return true;
    L5:
        return false;
    }

    public static final long h(long r6, long r8) {
        float r12 = Float.intBitsToFloat((int) (r6 >> 32)) - Float.intBitsToFloat((int) (r8 >> 32));
        float r62 = Float.intBitsToFloat((int) (r6 & 4294967295L)) - Float.intBitsToFloat((int) (r8 & 4294967295L));
        return (Float.floatToRawIntBits(r12) << 32) | (Float.floatToRawIntBits(r62) & 4294967295L);
    }

    public static final long i(long r52, long r7) {
        float r22 = Float.intBitsToFloat((int) (r7 >> 32)) + Float.intBitsToFloat((int) (r52 >> 32));
        float r6 = Float.intBitsToFloat((int) (r7 & 4294967295L)) + Float.intBitsToFloat((int) (r52 & 4294967295L));
        return (Float.floatToRawIntBits(r6) & 4294967295L) | (Float.floatToRawIntBits(r22) << 32);
    }

    public static final long j(float r6, long r7) {
        float r12 = Float.intBitsToFloat((int) (r7 >> 32)) * r6;
        float r72 = Float.intBitsToFloat((int) (r7 & 4294967295L)) * r6;
        return (Float.floatToRawIntBits(r72) & 4294967295L) | (Float.floatToRawIntBits(r12) << 32);
    }

    public static String k(long r22) {
        if (I2.b.I(r22) == true) goto L7;
        return "Offset.Unspecified";
    L7:
        return "Offset(" + D5.b.R(d(r22)) + ", " + D5.b.R(e(r22)) + ')';
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof C1243c) == false) goto L10;
        long r22 = ((C1243c) r7).f12873a;
        if (this.f12873a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        return f(this.f12873a);
    }

    public final String toString() {
        return k(this.f12873a);
    }
}
