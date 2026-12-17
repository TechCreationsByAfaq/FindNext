package c5;

/* loaded from: classes.dex */
public enum a0 extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final a0 f9922a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final a0 f9923b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final a0 f9924c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a0[] f9925d = null;

    static {
        a0 r52 = new a0("UNARY", 0);
        f9922a = r52;
        a0 r6 = new a0("CLIENT_STREAMING", 1);
        a0 r7 = new a0("SERVER_STREAMING", 2);
        f9923b = r7;
        a0 r8 = new a0("BIDI_STREAMING", 3);
        f9924c = r8;
        f9925d = new a0[]{r52, r6, r7, r8, new a0("UNKNOWN", 4)};
    }

    public static a0 valueOf(String r12) {
        return (a0) Enum.valueOf(a0.class, r12);
    }

    public static a0[] values() {
        return (a0[]) f9925d.clone();
    }
}
