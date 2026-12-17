package v3;

/* renamed from: v3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1829e extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1829e f16185a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1829e f16186b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1829e f16187c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1829e f16188d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC1829e[] f16189e = null;

    static {
        EnumC1829e r42 = new EnumC1829e("REMOVED", 0);
        f16185a = r42;
        EnumC1829e r52 = new EnumC1829e("ADDED", 1);
        f16186b = r52;
        EnumC1829e r6 = new EnumC1829e("MODIFIED", 2);
        f16187c = r6;
        EnumC1829e r7 = new EnumC1829e("METADATA", 3);
        f16188d = r7;
        f16189e = new EnumC1829e[]{r42, r52, r6, r7};
    }

    public static EnumC1829e valueOf(String r12) {
        return (EnumC1829e) Enum.valueOf(EnumC1829e.class, r12);
    }

    public static EnumC1829e[] values() {
        return (EnumC1829e[]) f16189e.clone();
    }
}
