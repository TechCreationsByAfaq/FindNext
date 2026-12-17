package T3;

/* loaded from: classes.dex */
public enum e0 extends Enum implements com.google.protobuf.H {

    /* renamed from: b, reason: collision with root package name */
    public static final e0 f6912b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final e0 f6913c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f6914d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final e0 f6915e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final e0 f6916f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final e0 f6917l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ e0[] f6918m = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f6919a;

    static {
        e0 r02 = new e0("OPERATOR_UNSPECIFIED", 0, 0);
        f6912b = r02;
        e0 r12 = new e0("IS_NAN", 1, 2);
        f6913c = r12;
        e0 r32 = new e0("IS_NULL", 2, 3);
        f6914d = r32;
        e0 r6 = new e0("IS_NOT_NAN", 3, 4);
        f6915e = r6;
        e0 r8 = new e0("IS_NOT_NULL", 4, 5);
        f6916f = r8;
        e0 r10 = new e0("UNRECOGNIZED", 5, -1);
        f6917l = r10;
        f6918m = new e0[]{r02, r12, r32, r6, r8, r10};
    }

    e0(String r12, int r22, int r32) {
        this.f6919a = r32;
    }

    public static e0 valueOf(String r12) {
        return (e0) Enum.valueOf(e0.class, r12);
    }

    public static e0[] values() {
        return (e0[]) f6918m.clone();
    }

    @Override // com.google.protobuf.H
    public final int a() {
        if (this == f6917l) goto L7;
        return this.f6919a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
