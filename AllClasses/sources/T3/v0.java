package T3;

/* loaded from: classes.dex */
public enum v0 extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final v0 f6929a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final v0 f6930b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final v0 f6931c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final v0 f6932d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final v0 f6933e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ v0[] f6934f = null;

    static {
        v0 r52 = new v0("UPDATE", 0);
        f6929a = r52;
        v0 r6 = new v0("DELETE", 1);
        f6930b = r6;
        v0 r7 = new v0("VERIFY", 2);
        f6931c = r7;
        v0 r8 = new v0("TRANSFORM", 3);
        f6932d = r8;
        v0 r9 = new v0("OPERATION_NOT_SET", 4);
        f6933e = r9;
        f6934f = new v0[]{r52, r6, r7, r8, r9};
    }

    public static v0 valueOf(String r12) {
        return (v0) Enum.valueOf(v0.class, r12);
    }

    public static v0[] values() {
        return (v0[]) f6934f.clone();
    }
}
