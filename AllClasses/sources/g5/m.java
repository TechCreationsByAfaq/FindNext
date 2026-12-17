package g5;

/* loaded from: classes.dex */
public enum m extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final m f12195b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final m f12196c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final m f12197d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final m f12198e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final m f12199f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ m[] f12200l = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f12201a;

    static {
        m r02 = new m("TLS_1_3", 0, "TLSv1.3");
        f12195b = r02;
        m r12 = new m("TLS_1_2", 1, "TLSv1.2");
        f12196c = r12;
        m r22 = new m("TLS_1_1", 2, "TLSv1.1");
        f12197d = r22;
        m r42 = new m("TLS_1_0", 3, "TLSv1");
        f12198e = r42;
        m r6 = new m("SSL_3_0", 4, "SSLv3");
        f12199f = r6;
        f12200l = new m[]{r02, r12, r22, r42, r6};
    }

    m(String r12, int r22, String r32) {
        this.f12201a = r32;
    }

    public static m valueOf(String r12) {
        return (m) Enum.valueOf(m.class, r12);
    }

    public static m[] values() {
        return (m[]) f12200l.clone();
    }
}
