package S0;

/* loaded from: classes.dex */
public enum D extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final D f6630a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final D f6631b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final D f6632c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final D f6633d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ D[] f6634e = null;

    static {
        D r42 = new D("StartInput", 0);
        f6630a = r42;
        D r52 = new D("StopInput", 1);
        f6631b = r52;
        D r6 = new D("ShowKeyboard", 2);
        f6632c = r6;
        D r7 = new D("HideKeyboard", 3);
        f6633d = r7;
        f6634e = new D[]{r42, r52, r6, r7};
    }

    public static D valueOf(String r12) {
        return (D) Enum.valueOf(D.class, r12);
    }

    public static D[] values() {
        return (D[]) f6634e.clone();
    }
}
