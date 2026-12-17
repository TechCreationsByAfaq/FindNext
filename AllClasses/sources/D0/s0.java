package D0;

/* loaded from: classes.dex */
public enum s0 extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final s0 f1313a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final s0 f1314b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final s0 f1315c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ s0[] f1316d = null;

    static {
        s0 r32 = new s0("ContinueTraversal", 0);
        f1313a = r32;
        s0 r42 = new s0("SkipSubtreeAndContinueTraversal", 1);
        f1314b = r42;
        s0 r52 = new s0("CancelTraversal", 2);
        f1315c = r52;
        f1316d = new s0[]{r32, r42, r52};
    }

    public static s0 valueOf(String r12) {
        return (s0) Enum.valueOf(s0.class, r12);
    }

    public static s0[] values() {
        return (s0[]) f1316d.clone();
    }
}
