package f5;

/* loaded from: classes.dex */
public enum o extends Enum {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ o[] f12083b = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f12084a;

    static {
        f12083b = new o[]{new o("HEADER_TABLE_SIZE", 0, 1), new o("ENABLE_PUSH", 1, 2), new o("MAX_CONCURRENT_STREAMS", 2, 4), new o("MAX_FRAME_SIZE", 3, 5), new o("MAX_HEADER_LIST_SIZE", 4, 6), new o("INITIAL_WINDOW_SIZE", 5, 7)};
    }

    o(String r12, int r22, int r32) {
        this.f12084a = r32;
    }

    public static o valueOf(String r12) {
        return (o) Enum.valueOf(o.class, r12);
    }

    public static o[] values() {
        return (o[]) f12083b.clone();
    }
}
