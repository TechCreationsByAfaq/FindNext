package T3;

/* loaded from: classes.dex */
public enum O extends Enum implements com.google.protobuf.H {

    /* renamed from: b, reason: collision with root package name */
    public static final O f6881b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final O f6882c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final O f6883d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final O f6884e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ O[] f6885f = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f6886a;

    static {
        O r02 = new O("OPERATOR_UNSPECIFIED", 0, 0);
        f6881b = r02;
        O r12 = new O("AND", 1, 1);
        f6882c = r12;
        O r32 = new O("OR", 2, 2);
        f6883d = r32;
        O r52 = new O("UNRECOGNIZED", 3, -1);
        f6884e = r52;
        f6885f = new O[]{r02, r12, r32, r52};
    }

    O(String r12, int r22, int r32) {
        this.f6886a = r32;
    }

    public static O valueOf(String r12) {
        return (O) Enum.valueOf(O.class, r12);
    }

    public static O[] values() {
        return (O[]) f6885f.clone();
    }

    @Override // com.google.protobuf.H
    public final int a() {
        if (this == f6884e) goto L7;
        return this.f6886a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
