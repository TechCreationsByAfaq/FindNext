package C3;

/* loaded from: classes.dex */
public enum f extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final f f915a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final f f916b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final f f917c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final f f918d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final f f919e = null;

    /* renamed from: f, reason: collision with root package name */
    public static final f f920f = null;

    /* renamed from: l, reason: collision with root package name */
    public static final f f921l = null;

    /* renamed from: m, reason: collision with root package name */
    public static final f f922m = null;

    /* renamed from: n, reason: collision with root package name */
    public static final f f923n = null;

    /* renamed from: o, reason: collision with root package name */
    public static final f f924o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ f[] f925p = null;

    static {
        f r11 = new f("ALL", 0);
        f r12 = new f("LISTEN_STREAM_IDLE", 1);
        f915a = r12;
        f r13 = new f("LISTEN_STREAM_CONNECTION_BACKOFF", 2);
        f916b = r13;
        f r14 = new f("WRITE_STREAM_IDLE", 3);
        f917c = r14;
        f r15 = new f("WRITE_STREAM_CONNECTION_BACKOFF", 4);
        f918d = r15;
        f r7 = new f("HEALTH_CHECK_TIMEOUT", 5);
        f919e = r7;
        f r6 = new f("ONLINE_STATE_TIMEOUT", 6);
        f920f = r6;
        f r52 = new f("GARBAGE_COLLECTION", 7);
        f921l = r52;
        f r42 = new f("RETRY_TRANSACTION", 8);
        f922m = r42;
        f r32 = new f("CONNECTIVITY_ATTEMPT_TIMER", 9);
        f923n = r32;
        f r22 = new f("INDEX_BACKFILL", 10);
        f924o = r22;
        f925p = new f[]{r11, r12, r13, r14, r15, r7, r6, r52, r42, r32, r22};
    }

    public static f valueOf(String r12) {
        return (f) Enum.valueOf(f.class, r12);
    }

    public static f[] values() {
        return (f[]) f925p.clone();
    }
}
