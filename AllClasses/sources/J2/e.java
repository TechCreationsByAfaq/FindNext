package j2;

/* loaded from: classes.dex */
public enum e extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final e f12700a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final e f12701b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final e f12702c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e[] f12703d = null;

    static {
        e r32 = new e("NETWORK_UNMETERED", 0);
        f12700a = r32;
        e r42 = new e("DEVICE_IDLE", 1);
        f12701b = r42;
        e r52 = new e("DEVICE_CHARGING", 2);
        f12702c = r52;
        f12703d = new e[]{r32, r42, r52};
    }

    public static e valueOf(String r12) {
        return (e) Enum.valueOf(e.class, r12);
    }

    public static e[] values() {
        return (e[]) f12703d.clone();
    }
}
