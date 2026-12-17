package D4;

/* loaded from: classes.dex */
public enum o extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final o f1650a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final o f1651b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final o f1652c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final o f1653d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final o f1654e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final o f1655f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ o[] f1656l = null;

    static {
        o r6 = new o("CENTER", 0);
        f1650a = r6;
        o r7 = new o("ZOOM", 1);
        f1651b = r7;
        o r8 = new o("BEARING", 2);
        f1652c = r8;
        o r9 = new o("PITCH", 3);
        f1653d = r9;
        o r10 = new o("ANCHOR", 4);
        f1654e = r10;
        o r11 = new o("PADDING", 5);
        f1655f = r11;
        f1656l = new o[]{r6, r7, r8, r9, r10, r11};
    }

    public static o valueOf(String r12) {
        return (o) Enum.valueOf(o.class, r12);
    }

    public static o[] values() {
        return (o[]) f1656l.clone();
    }
}
