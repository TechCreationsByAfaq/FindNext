package v3;

/* loaded from: classes.dex */
public enum i extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final i f16197b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final i f16198c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final i f16199d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final i f16200e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final i f16201f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final i f16202l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final i f16203m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final i f16204n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final i f16205o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final i f16206p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ i[] f16207q = null;

    /* renamed from: a, reason: collision with root package name */
    public final String f16208a;

    static {
        i r02 = new i("LESS_THAN", 0, "<");
        f16197b = r02;
        i r12 = new i("LESS_THAN_OR_EQUAL", 1, "<=");
        f16198c = r12;
        i r22 = new i("EQUAL", 2, "==");
        f16199d = r22;
        i r42 = new i("NOT_EQUAL", 3, "!=");
        f16200e = r42;
        i r6 = new i("GREATER_THAN", 4, ">");
        f16201f = r6;
        i r8 = new i("GREATER_THAN_OR_EQUAL", 5, ">=");
        f16202l = r8;
        i r10 = new i("ARRAY_CONTAINS", 6, "array_contains");
        f16203m = r10;
        i r122 = new i("ARRAY_CONTAINS_ANY", 7, "array_contains_any");
        f16204n = r122;
        i r14 = new i("IN", 8, "in");
        f16205o = r14;
        i r13 = new i("NOT_IN", 9, "not_in");
        f16206p = r13;
        f16207q = new i[]{r02, r12, r22, r42, r6, r8, r10, r122, r14, r13};
    }

    i(String r12, int r22, String r32) {
        this.f16208a = r32;
    }

    public static i valueOf(String r12) {
        return (i) Enum.valueOf(i.class, r12);
    }

    public static i[] values() {
        return (i[]) f16207q.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f16208a;
    }
}
