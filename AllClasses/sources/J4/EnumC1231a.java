package j4;

/* renamed from: j4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1231a extends Enum {

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1231a f12789c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1231a f12790d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1231a f12791e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC1231a f12792f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ EnumC1231a[] f12793l = null;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f12794a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12795b;

    static {
        EnumC1231a r02 = new EnumC1231a("TERMINATOR", 0, new int[]{0, 0, 0}, 0);
        EnumC1231a r22 = new EnumC1231a("NUMERIC", 1, new int[]{10, 12, 14}, 1);
        f12789c = r22;
        EnumC1231a r52 = new EnumC1231a("ALPHANUMERIC", 2, new int[]{9, 11, 13}, 2);
        f12790d = r52;
        EnumC1231a r8 = new EnumC1231a("STRUCTURED_APPEND", 3, new int[]{0, 0, 0}, 3);
        EnumC1231a r10 = new EnumC1231a("BYTE", 4, new int[]{8, 16, 16}, 4);
        f12791e = r10;
        EnumC1231a r14 = new EnumC1231a("ECI", 5, new int[]{0, 0, 0}, 7);
        EnumC1231a r13 = new EnumC1231a("KANJI", 6, new int[]{8, 10, 12}, 8);
        f12792f = r13;
        f12793l = new EnumC1231a[]{r02, r22, r52, r8, r10, r14, r13, new EnumC1231a("FNC1_FIRST_POSITION", 7, new int[]{0, 0, 0}, 5), new EnumC1231a("FNC1_SECOND_POSITION", 8, new int[]{0, 0, 0}, 9), new EnumC1231a("HANZI", 9, new int[]{8, 10, 12}, 13)};
    }

    EnumC1231a(String r12, int r22, int[] r32, int r42) {
        this.f12794a = r32;
        this.f12795b = r42;
    }

    public static EnumC1231a valueOf(String r12) {
        return (EnumC1231a) Enum.valueOf(EnumC1231a.class, r12);
    }

    public static EnumC1231a[] values() {
        return (EnumC1231a[]) f12793l.clone();
    }

    public final int a(C1232b r22) {
        int r23 = r22.f12797a;
        if (r23 > 9) goto L6;
        char r24 = 0;
    L10:
        return this.f12794a[r24];
    L6:
        if (r23 > 26) goto L8;
        r24 = 1;
        goto L10
    L8:
        r24 = 2;
        goto L10
    }
}
