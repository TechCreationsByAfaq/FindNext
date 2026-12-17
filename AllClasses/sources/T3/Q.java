package T3;

/* loaded from: classes.dex */
public enum Q extends Enum implements com.google.protobuf.H {

    /* renamed from: b, reason: collision with root package name */
    public static final Q f6887b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final Q f6888c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final Q f6889d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final Q f6890e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ Q[] f6891f = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f6892a;

    static {
        Q r02 = new Q("DIRECTION_UNSPECIFIED", 0, 0);
        f6887b = r02;
        Q r12 = new Q("ASCENDING", 1, 1);
        f6888c = r12;
        Q r32 = new Q("DESCENDING", 2, 2);
        f6889d = r32;
        Q r52 = new Q("UNRECOGNIZED", 3, -1);
        f6890e = r52;
        f6891f = new Q[]{r02, r12, r32, r52};
    }

    Q(String r12, int r22, int r32) {
        this.f6892a = r32;
    }

    public static Q valueOf(String r12) {
        return (Q) Enum.valueOf(Q.class, r12);
    }

    public static Q[] values() {
        return (Q[]) f6891f.clone();
    }

    @Override // com.google.protobuf.H
    public final int a() {
        if (this == f6890e) goto L7;
        return this.f6892a;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
