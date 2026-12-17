package T3;

/* loaded from: classes.dex */
public enum n0 extends Enum implements com.google.protobuf.H {

    /* renamed from: b, reason: collision with root package name */
    public static final n0 f6920b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final n0 f6921c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f6922d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final n0 f6923e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final n0 f6924f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final n0 f6925l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ n0[] f6926m = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f6927a;

    static {
        n0 r02 = new n0("NO_CHANGE", 0, 0);
        f6920b = r02;
        n0 r12 = new n0("ADD", 1, 1);
        f6921c = r12;
        n0 r32 = new n0("REMOVE", 2, 2);
        f6922d = r32;
        n0 r52 = new n0("CURRENT", 3, 3);
        f6923e = r52;
        n0 r7 = new n0("RESET", 4, 4);
        f6924f = r7;
        n0 r9 = new n0("UNRECOGNIZED", 5, -1);
        f6925l = r9;
        f6926m = new n0[]{r02, r12, r32, r52, r7, r9};
    }

    n0(String r12, int r22, int r32) {
        this.f6927a = r32;
    }

    public static n0 valueOf(String r12) {
        return (n0) Enum.valueOf(n0.class, r12);
    }

    public static n0[] values() {
        return (n0[]) f6926m.clone();
    }

    @Override // com.google.protobuf.H
    public final int a() {
        if (this == f6925l) goto L7;
        return this.f6927a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
