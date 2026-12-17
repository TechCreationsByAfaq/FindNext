package c5;

/* renamed from: c5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0823k extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0823k f9998a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0823k f9999b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0823k f10000c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0823k f10001d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0823k f10002e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC0823k[] f10003f = null;

    static {
        EnumC0823k r52 = new EnumC0823k("CONNECTING", 0);
        f9998a = r52;
        EnumC0823k r6 = new EnumC0823k("READY", 1);
        f9999b = r6;
        EnumC0823k r7 = new EnumC0823k("TRANSIENT_FAILURE", 2);
        f10000c = r7;
        EnumC0823k r8 = new EnumC0823k("IDLE", 3);
        f10001d = r8;
        EnumC0823k r9 = new EnumC0823k("SHUTDOWN", 4);
        f10002e = r9;
        f10003f = new EnumC0823k[]{r52, r6, r7, r8, r9};
    }

    public static EnumC0823k valueOf(String r12) {
        return (EnumC0823k) Enum.valueOf(EnumC0823k.class, r12);
    }

    public static EnumC0823k[] values() {
        return (EnumC0823k[]) f10003f.clone();
    }
}
