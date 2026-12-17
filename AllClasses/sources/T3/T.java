package T3;

/* loaded from: classes.dex */
public enum T extends Enum implements com.google.protobuf.H {

    /* renamed from: b, reason: collision with root package name */
    public static final T f6893b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final T f6894c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final T f6895d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final T f6896e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final T f6897f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final T f6898l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final T f6899m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final T f6900n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final T f6901o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final T f6902p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final T f6903q = null;

    /* renamed from: r, reason: collision with root package name */
    public static final T f6904r = null;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ T[] f6905s = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f6906a;

    static {
        T r02 = new T("OPERATOR_UNSPECIFIED", 0, 0);
        f6893b = r02;
        T r12 = new T("LESS_THAN", 1, 1);
        f6894c = r12;
        T r32 = new T("LESS_THAN_OR_EQUAL", 2, 2);
        f6895d = r32;
        T r52 = new T("GREATER_THAN", 3, 3);
        f6896e = r52;
        T r7 = new T("GREATER_THAN_OR_EQUAL", 4, 4);
        f6897f = r7;
        T r9 = new T("EQUAL", 5, 5);
        f6898l = r9;
        T r11 = new T("NOT_EQUAL", 6, 6);
        f6899m = r11;
        T r13 = new T("ARRAY_CONTAINS", 7, 7);
        f6900n = r13;
        T r15 = new T("IN", 8, 8);
        f6901o = r15;
        T r14 = new T("ARRAY_CONTAINS_ANY", 9, 9);
        f6902p = r14;
        T r122 = new T("NOT_IN", 10, 10);
        f6903q = r122;
        T r10 = new T("UNRECOGNIZED", 11, -1);
        f6904r = r10;
        f6905s = new T[]{r02, r12, r32, r52, r7, r9, r11, r13, r15, r14, r122, r10};
    }

    T(String r12, int r22, int r32) {
        this.f6906a = r32;
    }

    public static T valueOf(String r12) {
        return (T) Enum.valueOf(T.class, r12);
    }

    public static T[] values() {
        return (T[]) f6905s.clone();
    }

    @Override // com.google.protobuf.H
    public final int a() {
        if (this == f6904r) goto L7;
        return this.f6906a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
