package h5;

/* renamed from: h5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1144a extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1144a f12241b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1144a f12242c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1144a f12243d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1144a f12244e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1144a f12245f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final EnumC1144a f12246l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final EnumC1144a f12247m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final EnumC1144a f12248n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final EnumC1144a f12249o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final EnumC1144a f12250p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final EnumC1144a f12251q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final EnumC1144a f12252r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ EnumC1144a[] f12253s = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f12254a;

    static {
        EnumC1144a r02 = new EnumC1144a("NO_ERROR", 0, 0);
        f12241b = r02;
        EnumC1144a r12 = new EnumC1144a("PROTOCOL_ERROR", 1, 1);
        f12242c = r12;
        EnumC1144a r32 = new EnumC1144a("INVALID_STREAM", 2, 1);
        EnumC1144a r52 = new EnumC1144a("UNSUPPORTED_VERSION", 3, 1);
        EnumC1144a r7 = new EnumC1144a("STREAM_IN_USE", 4, 1);
        EnumC1144a r9 = new EnumC1144a("STREAM_ALREADY_CLOSED", 5, 1);
        EnumC1144a r11 = new EnumC1144a("INTERNAL_ERROR", 6, 2);
        f12243d = r11;
        EnumC1144a r13 = new EnumC1144a("FLOW_CONTROL_ERROR", 7, 3);
        f12244e = r13;
        EnumC1144a r15 = new EnumC1144a("STREAM_CLOSED", 8, 5);
        f12245f = r15;
        EnumC1144a r8 = new EnumC1144a("FRAME_TOO_LARGE", 9, 6);
        f12246l = r8;
        EnumC1144a r122 = new EnumC1144a("REFUSED_STREAM", 10, 7);
        f12247m = r122;
        EnumC1144a r14 = new EnumC1144a("CANCEL", 11, 8);
        f12248n = r14;
        EnumC1144a r10 = new EnumC1144a("COMPRESSION_ERROR", 12, 9);
        f12249o = r10;
        EnumC1144a r6 = new EnumC1144a("CONNECT_ERROR", 13, 10);
        f12250p = r6;
        EnumC1144a r42 = new EnumC1144a("ENHANCE_YOUR_CALM", 14, 11);
        f12251q = r42;
        EnumC1144a r62 = new EnumC1144a("INADEQUATE_SECURITY", 15, 12);
        f12252r = r62;
        f12253s = new EnumC1144a[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, r8, r122, r14, r10, r6, r42, r62, new EnumC1144a("HTTP_1_1_REQUIRED", 16, 13), new EnumC1144a("INVALID_CREDENTIALS", 17, -1)};
    }

    EnumC1144a(String r12, int r22, int r32) {
        this.f12254a = r32;
    }

    public static EnumC1144a valueOf(String r12) {
        return (EnumC1144a) Enum.valueOf(EnumC1144a.class, r12);
    }

    public static EnumC1144a[] values() {
        return (EnumC1144a[]) f12253s.clone();
    }
}
