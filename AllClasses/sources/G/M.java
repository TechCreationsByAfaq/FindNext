package G;

/* loaded from: classes.dex */
public enum M extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final M f2360a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final M f2361b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final M f2362c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ M[] f2363d = null;

    static {
        M r32 = new M("None", 0);
        f2360a = r32;
        M r42 = new M("Selection", 1);
        f2361b = r42;
        M r52 = new M("Cursor", 2);
        f2362c = r52;
        f2363d = new M[]{r32, r42, r52};
    }

    public static M valueOf(String r12) {
        return (M) Enum.valueOf(M.class, r12);
    }

    public static M[] values() {
        return (M[]) f2363d.clone();
    }
}
