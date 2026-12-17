package Y0;

/* loaded from: classes.dex */
public enum k extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final k f7360a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final k f7361b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ k[] f7362c = null;

    static {
        k r22 = new k("Ltr", 0);
        f7360a = r22;
        k r32 = new k("Rtl", 1);
        f7361b = r32;
        f7362c = new k[]{r22, r32};
    }

    public static k valueOf(String r12) {
        return (k) Enum.valueOf(k.class, r12);
    }

    public static k[] values() {
        return (k[]) f7362c.clone();
    }
}
