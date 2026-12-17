package N4;

/* loaded from: classes.dex */
public enum a extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4222a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final a f4223b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final a f4224c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final a f4225d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a[] f4226e = null;

    static {
        a r42 = new a("DoubleTap", 0);
        f4222a = r42;
        a r52 = new a("Scale", 1);
        f4223b = r52;
        a r6 = new a("ScaleQuickZoom", 2);
        f4224c = r6;
        a r7 = new a("Shove", 3);
        f4225d = r7;
        f4226e = new a[]{r42, r52, r6, r7};
    }

    public static a valueOf(String r12) {
        return (a) Enum.valueOf(a.class, r12);
    }

    public static a[] values() {
        return (a[]) f4226e.clone();
    }
}
