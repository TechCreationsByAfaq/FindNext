package A3;

/* loaded from: classes.dex */
public enum f extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final f f259a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final f f260b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final f f261c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f262d = null;

    static {
        f r32 = new f("QUERY", 0);
        f259a = r32;
        f r42 = new f("DOCUMENTS", 1);
        f260b = r42;
        f r52 = new f("TARGETTYPE_NOT_SET", 2);
        f261c = r52;
        f262d = new f[]{r32, r42, r52};
    }

    public static f valueOf(String r12) {
        return (f) Enum.valueOf(f.class, r12);
    }

    public static f[] values() {
        return (f[]) f262d.clone();
    }
}
