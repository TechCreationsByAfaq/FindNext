package k5;

/* renamed from: k5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1269a extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1269a f12966a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC1269a[] f12967b = null;

    static {
        EnumC1269a r32 = new EnumC1269a("BLOCKING", 0);
        EnumC1269a r42 = new EnumC1269a("FUTURE", 1);
        EnumC1269a r52 = new EnumC1269a("ASYNC", 2);
        f12966a = r52;
        f12967b = new EnumC1269a[]{r32, r42, r52};
    }

    public static EnumC1269a valueOf(String r12) {
        return (EnumC1269a) Enum.valueOf(EnumC1269a.class, r12);
    }

    public static EnumC1269a[] values() {
        return (EnumC1269a[]) f12967b.clone();
    }
}
