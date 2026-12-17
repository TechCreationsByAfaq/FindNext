package c5;

/* loaded from: classes.dex */
public enum s0 extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final s0 f10049a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final s0 f10050b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ s0[] f10051c = null;

    static {
        s0 r32 = new s0("FAKE", 0);
        s0 r42 = new s0("MTLS", 1);
        f10049a = r42;
        s0 r52 = new s0("CUSTOM_MANAGERS", 2);
        f10050b = r52;
        f10051c = new s0[]{r32, r42, r52};
    }

    public static s0 valueOf(String r12) {
        return (s0) Enum.valueOf(s0.class, r12);
    }

    public static s0[] values() {
        return (s0[]) f10051c.clone();
    }
}
