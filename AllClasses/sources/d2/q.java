package d2;

/* loaded from: classes.dex */
public enum q extends Enum {

    /* renamed from: a, reason: collision with root package name */
    public static final q f11107a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ q[] f11108b = null;

    static {
        q r22 = new q("UNKNOWN", 0);
        q r32 = new q("ANDROID_FIREBASE", 1);
        f11107a = r32;
        f11108b = new q[]{r22, r32};
    }

    public static q valueOf(String r12) {
        return (q) Enum.valueOf(q.class, r12);
    }

    public static q[] values() {
        return (q[]) f11108b.clone();
    }
}
