package c5;

/* renamed from: c5.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0836y extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0836y f10057a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0836y f10058b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0836y f10059c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC0836y[] f10060d = null;

    static {
        EnumC0836y r42 = new EnumC0836y("CT_UNKNOWN", 0);
        EnumC0836y r52 = new EnumC0836y("CT_INFO", 1);
        f10057a = r52;
        EnumC0836y r6 = new EnumC0836y("CT_WARNING", 2);
        f10058b = r6;
        EnumC0836y r7 = new EnumC0836y("CT_ERROR", 3);
        f10059c = r7;
        f10060d = new EnumC0836y[]{r42, r52, r6, r7};
    }

    public static EnumC0836y valueOf(String r12) {
        return (EnumC0836y) Enum.valueOf(EnumC0836y.class, r12);
    }

    public static EnumC0836y[] values() {
        return (EnumC0836y[]) f10060d.clone();
    }
}
