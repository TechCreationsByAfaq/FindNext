package Q;

/* loaded from: classes.dex */
public enum f extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final f f5676a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final f f5677b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final f f5678c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f5679d = null;

    static {
        f r32 = new f("Focused", 0);
        f5676a = r32;
        f r42 = new f("UnfocusedEmpty", 1);
        f5677b = r42;
        f r52 = new f("UnfocusedNotEmpty", 2);
        f5678c = r52;
        f5679d = new f[]{r32, r42, r52};
    }

    public static f valueOf(String r12) {
        return (f) Enum.valueOf(f.class, r12);
    }

    public static f[] values() {
        return (f[]) f5679d.clone();
    }
}
