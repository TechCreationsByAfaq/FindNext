package L0;

/* loaded from: classes.dex */
public enum a extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3512a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final a f3513b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a[] f3514c = null;

    static {
        a r32 = new a("On", 0);
        f3512a = r32;
        a r42 = new a("Off", 1);
        f3513b = r42;
        f3514c = new a[]{r32, r42, new a("Indeterminate", 2)};
    }

    public static a valueOf(String r12) {
        return (a) Enum.valueOf(a.class, r12);
    }

    public static a[] values() {
        return (a[]) f3514c.clone();
    }
}
