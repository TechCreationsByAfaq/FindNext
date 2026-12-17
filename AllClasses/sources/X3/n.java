package x3;

/* loaded from: classes.dex */
public enum n extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final n f16924a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final n f16925b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final n f16926c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final n f16927d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ n[] f16928e = null;

    static {
        n r42 = new n("LISTEN", 0);
        f16924a = r42;
        n r52 = new n("EXISTENCE_FILTER_MISMATCH", 1);
        f16925b = r52;
        n r6 = new n("EXISTENCE_FILTER_MISMATCH_BLOOM", 2);
        f16926c = r6;
        n r7 = new n("LIMBO_RESOLUTION", 3);
        f16927d = r7;
        f16928e = new n[]{r42, r52, r6, r7};
    }

    public static n valueOf(String r12) {
        return (n) Enum.valueOf(n.class, r12);
    }

    public static n[] values() {
        return (n[]) f16928e.clone();
    }
}
