package l0;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: b, reason: collision with root package name */
    public static final long f13035b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f13036c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f13037a;

    static {
        f13035b = (Float.floatToRawIntBits(0.5f) << 32) | (Float.floatToRawIntBits(0.5f) & 4294967295L);
    }

    public /* synthetic */ W(long r12) {
        this.f13037a = r12;
    }

    public static final float a(long r12) {
        return Float.intBitsToFloat((int) (r12 >> 32));
    }

    public static final float b(long r22) {
        return Float.intBitsToFloat((int) (r22 & 4294967295L));
    }

    public static String c(long r22) {
        return "TransformOrigin(packedValue=" + r22 + ')';
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof W) == false) goto L10;
        long r22 = ((W) r7).f13037a;
        if (this.f13037a != r22) goto L11;
        return true;
    L11:
        return false;
    L10:
        return false;
    }

    public final int hashCode() {
        long r12 = this.f13037a;
        return (int) (r12 ^ (r12 >>> 32));
    }

    public final String toString() {
        return c(this.f13037a);
    }
}
