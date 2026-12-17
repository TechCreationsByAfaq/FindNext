package g5;

/* loaded from: classes.dex */
public enum l extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final l f12189b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final l f12190c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final l f12191d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final l f12192e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l[] f12193f = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12194a;

    static {
        l r02 = new l("HTTP_1_0", 0, "http/1.0");
        f12189b = r02;
        l r12 = new l("HTTP_1_1", 1, "http/1.1");
        f12190c = r12;
        l r22 = new l("SPDY_3", 2, "spdy/3.1");
        f12191d = r22;
        l r42 = new l("HTTP_2", 3, "h2");
        f12192e = r42;
        f12193f = new l[]{r02, r12, r22, r42};
    }

    l(String r12, int r22, String r32) {
        this.f12194a = r32;
    }

    public static l valueOf(String r12) {
        return (l) Enum.valueOf(l.class, r12);
    }

    public static l[] values() {
        return (l[]) f12193f.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f12194a;
    }
}
