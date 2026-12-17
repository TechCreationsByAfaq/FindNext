package X0;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final float f7263a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public static final float f7264b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public static final float f7265c = 0.0f;

    static {
        a(0.0f);
        a(0.5f);
        f7263a = 0.5f;
        a(-1.0f);
        f7264b = -1.0f;
        a(1.0f);
        f7265c = 1.0f;
    }

    public static void a(float r12) {
        if (0.0f > r12) goto L8;
        if (r12 > 1.0f) goto L8;
        return;
    L8:
        if (r12 != (-1.0f)) goto L11;
        return;
    L11:
        throw new IllegalStateException("topRatio should be in [0..1] range or -1");
    }
}
