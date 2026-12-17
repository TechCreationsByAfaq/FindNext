package J;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final long f3022a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f3023b = 0;

    static {
        f3022a = a(Float.NaN, Float.NaN);
    }

    public static long a(float r42, float r52) {
        long r02 = Float.floatToRawIntBits(r42);
        return (Float.floatToRawIntBits(r52) & 4294967295L) | (r02 << 32);
    }
}
