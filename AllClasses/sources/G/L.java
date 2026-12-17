package G;

/* loaded from: classes.dex */
public enum L extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final L f2356a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final L f2357b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final L f2358c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ L[] f2359d = null;

    static {
        L r32 = new L("Cursor", 0);
        f2356a = r32;
        L r42 = new L("SelectionStart", 1);
        f2357b = r42;
        L r52 = new L("SelectionEnd", 2);
        f2358c = r52;
        f2359d = new L[]{r32, r42, r52};
    }

    public static L valueOf(String r12) {
        return (L) Enum.valueOf(L.class, r12);
    }

    public static L[] values() {
        return (L[]) f2359d.clone();
    }
}
