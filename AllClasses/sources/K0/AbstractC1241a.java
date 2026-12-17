package k0;

/* renamed from: k0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1241a {

    /* renamed from: a, reason: collision with root package name */
    public static final long f12867a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f12868b = 0;

    static {
        f12867a = v0.c.a(0.0f, 0.0f);
    }

    public static final boolean a(long r02, long r22) {
        if (r02 != r22) goto L5;
        return true;
    L5:
        return false;
    }

    public static final float b(long r12) {
        return Float.intBitsToFloat((int) (r12 >> 32));
    }

    public static final float c(long r22) {
        return Float.intBitsToFloat((int) (r22 & 4294967295L));
    }

    public static String d(long r32) {
        if (b(r32) != c(r32)) goto L6;
        return "CornerRadius.circular(" + D5.b.R(b(r32)) + ')';
    L6:
        return "CornerRadius.elliptical(" + D5.b.R(b(r32)) + ", " + D5.b.R(c(r32)) + ')';
    }
}
