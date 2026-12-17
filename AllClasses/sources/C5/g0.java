package c5;

/* loaded from: classes.dex */
public enum g0 extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f9956a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final g0 f9957b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ g0[] f9958c = null;

    static {
        g0 r32 = new g0("NONE", 0);
        f9956a = r32;
        g0 r42 = new g0("INTEGRITY", 1);
        g0 r52 = new g0("PRIVACY_AND_INTEGRITY", 2);
        f9957b = r52;
        f9958c = new g0[]{r32, r42, r52};
    }

    public static g0 valueOf(String r12) {
        return (g0) Enum.valueOf(g0.class, r12);
    }

    public static g0[] values() {
        return (g0[]) f9958c.clone();
    }
}
