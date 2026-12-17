package B3;

/* loaded from: classes.dex */
public enum M extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final M f559a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final M f560b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final M f561c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final M f562d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final M f563e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final M f564f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ M[] f565l = null;

    static {
        M r6 = new M("Initial", 0);
        f559a = r6;
        M r7 = new M("Starting", 1);
        f560b = r7;
        M r8 = new M("Open", 2);
        f561c = r8;
        M r9 = new M("Healthy", 3);
        f562d = r9;
        M r10 = new M("Error", 4);
        f563e = r10;
        M r11 = new M("Backoff", 5);
        f564f = r11;
        f565l = new M[]{r6, r7, r8, r9, r10, r11};
    }

    public static M valueOf(String r12) {
        return (M) Enum.valueOf(M.class, r12);
    }

    public static M[] values() {
        return (M[]) f565l.clone();
    }
}
