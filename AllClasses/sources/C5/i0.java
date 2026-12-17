package c5;

/* loaded from: classes.dex */
public enum i0 extends Enum {

    /* renamed from: c, reason: collision with root package name */
    public static final i0 f9962c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f9963d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final i0 f9964e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final i0 f9965f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final i0 f9966l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final i0 f9967m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final i0 f9968n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final i0 f9969o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final i0 f9970p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final i0 f9971q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final i0 f9972r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final i0 f9973s = null;

    /* renamed from: t, reason: collision with root package name */
    public static final i0 f9974t = null;

    /* renamed from: u, reason: collision with root package name */
    public static final i0 f9975u = null;

    /* renamed from: v, reason: collision with root package name */
    public static final i0 f9976v = null;

    /* renamed from: w, reason: collision with root package name */
    public static final i0 f9977w = null;

    /* renamed from: x, reason: collision with root package name */
    public static final i0 f9978x = null;

    /* renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ i0[] f9979y = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f9980a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f9981b;

    static {
        i0 r02 = new i0("OK", 0, 0);
        f9962c = r02;
        i0 r12 = new i0("CANCELLED", 1, 1);
        f9963d = r12;
        i0 r32 = new i0("UNKNOWN", 2, 2);
        f9964e = r32;
        i0 r52 = new i0("INVALID_ARGUMENT", 3, 3);
        f9965f = r52;
        i0 r7 = new i0("DEADLINE_EXCEEDED", 4, 4);
        f9966l = r7;
        i0 r9 = new i0("NOT_FOUND", 5, 5);
        f9967m = r9;
        i0 r11 = new i0("ALREADY_EXISTS", 6, 6);
        f9968n = r11;
        i0 r13 = new i0("PERMISSION_DENIED", 7, 7);
        f9969o = r13;
        i0 r15 = new i0("RESOURCE_EXHAUSTED", 8, 8);
        f9970p = r15;
        i0 r14 = new i0("FAILED_PRECONDITION", 9, 9);
        f9971q = r14;
        i0 r122 = new i0("ABORTED", 10, 10);
        f9972r = r122;
        i0 r10 = new i0("OUT_OF_RANGE", 11, 11);
        f9973s = r10;
        i0 r8 = new i0("UNIMPLEMENTED", 12, 12);
        f9974t = r8;
        i0 r6 = new i0("INTERNAL", 13, 13);
        f9975u = r6;
        i0 r42 = new i0("UNAVAILABLE", 14, 14);
        f9976v = r42;
        i0 r22 = new i0("DATA_LOSS", 15, 15);
        f9977w = r22;
        i0 r62 = new i0("UNAUTHENTICATED", 16, 16);
        f9978x = r62;
        f9979y = new i0[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, r14, r122, r10, r8, r6, r42, r22, r62};
    }

    i0(String r12, int r22, int r32) {
        this.f9980a = r32;
        this.f9981b = Integer.toString(r32).getBytes(X2.b.f7292a);
    }

    public static i0 valueOf(String r12) {
        return (i0) Enum.valueOf(i0.class, r12);
    }

    public static i0[] values() {
        return (i0[]) f9979y.clone();
    }

    public final j0 a() {
        return (j0) j0.f9984d.get(this.f9980a);
    }
}
